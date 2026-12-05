package com.fib.ecny.runenv.service.impl.template;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fib.ecny.runenv.service.ContractTemplateService;
import com.fib.ecny.runenv.storage.entity.ContractTemplate;
import com.fib.ecny.runenv.storage.entity.ContractTemplateMapper;
import org.springframework.stereotype.Service;

@Service
public class ContractTemplateServiceImpl extends ServiceImpl<ContractTemplateMapper,ContractTemplate> implements ContractTemplateService {
}
