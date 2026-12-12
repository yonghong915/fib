package com.fib.ecny.message.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fib.ecny.common.util.SmartContractAppConfig;
import com.fib.ecny.message.annottion.DcepMessage;
import com.fib.ecny.message.codec.JacksonXmlMessageCodec;
import com.fib.ecny.message.codec.MessageCodec;
import com.fib.ecny.message.dispatch.DcepMessageHandler;
import com.fib.ecny.message.dispatch.HandlerRegistry;
import com.fib.ecny.message.id.DcepIdGenerator;
import com.fib.ecny.message.pipeline.InboundMessagePipeline;
import com.fib.ecny.message.pipeline.OutboundMessagePipeline;
import com.fib.ecny.message.registry.DcepMessageRegistry;
import com.fib.ecny.message.spi.MessageLogStore;
import com.fib.ecny.message.spi.MessageTransport;
import com.fib.ecny.message.spi.SequenceProvider;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.context.annotation.Import;
import org.springframework.core.type.filter.AnnotationTypeFilter;

import java.util.ArrayList;
import java.util.List;

@AutoConfiguration(after = DcepMessageSupportAutoConfiguration.class)
@EnableConfigurationProperties(DcepMessageProperties.class)
@Import(SmartContractAppConfig.class)
@Slf4j
public class DcepMessageAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    public XmlMapper dcepXmlMapper() {
        XmlMapper mapper = new XmlMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);
        return mapper;
    }

    @Bean
    @ConditionalOnMissingBean
    public MessageCodec dcepMessageCodec(XmlMapper xmlMapper) {
        return new JacksonXmlMessageCodec(xmlMapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public Validator dcepMessageValidator() {
        try (ValidatorFactory validatorFactory = Validation.buildDefaultValidatorFactory()) {
            return validatorFactory.getValidator();
        }
    }

    @Bean
    public DcepMessageRegistry dcepMessageRegistry(DcepMessageProperties props) throws CommException {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(DcepMessage.class));
        List<Class<?>> bodyTypes = new ArrayList<>();
        for (String pkg : props.getScanBasePackages().split(",")) {
            for (BeanDefinition bd : scanner.findCandidateComponents(pkg.trim())) {
                try {
                    bodyTypes.add(Class.forName(bd.getBeanClassName()));

                } catch (ClassNotFoundException e) {
                    throw new CommException("加载报文体类型失败{}", bd.getBeanClassName(), e);
                }
            }
        }
        DcepMessageRegistry registry = new DcepMessageRegistry(bodyTypes);
        log.info("DCEP报文注册表已加载{}中报文类型", registry.all().size());
        return registry;
    }

    @Bean
    public HandlerRegistry dcepHandlerRegistry(ObjectProvider<DcepMessageHandler<?>> handlers, DcepMessageRegistry registry) {
        List<DcepMessageHandler<?>> list = new ArrayList<>();
        handlers.forEach(list::add);
        return new HandlerRegistry(list, registry);
    }

    @Bean
    @ConditionalOnBean({SequenceProvider.class, SmartContractAppConfig.class, SeqNoGenerator.class})
    public DcepIdGenerator dcepIdGenerator(SequenceProvider sequenceProvider, SmartContractAppConfig props, SeqNoGenerator seqNoGenerator) {
        return new DcepIdGenerator(sequenceProvider, seqNoGenerator, props.getOrgId(), props.getDcepEnv());
    }

    @Bean
    @ConditionalOnBean({MessageLogStore.class, DcepIdGenerator.class})
    public InboundMessagePipeline inboundMessagePipeline(MessageCodec codec, DcepMessageRegistry registry, HandlerRegistry handlers, Validator validator, MessageLogStore logStore, DcepIdGenerator idGenerator) {
        return new InboundMessagePipeline(codec, registry, handlers, validator, logStore, idGenerator);

    }

    @Bean
    @ConditionalOnBean({MessageLogStore.class, MessageTransport.class, DcepIdGenerator.class})
    public OutboundMessagePipeline outboundMessagePipeline(MessageCodec codec, DcepMessageRegistry registry, Validator validator, MessageLogStore logStore, MessageTransport messageTransport, DcepIdGenerator idGenerator, SmartContractAppConfig props) {
        return new OutboundMessagePipeline(codec, registry, validator, logStore, messageTransport, idGenerator, props.getOrgCode());

    }
}
