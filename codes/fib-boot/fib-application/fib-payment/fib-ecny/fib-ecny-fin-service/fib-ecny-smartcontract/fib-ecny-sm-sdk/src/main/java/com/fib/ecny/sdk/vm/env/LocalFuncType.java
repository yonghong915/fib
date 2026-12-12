package com.fib.ecny.sdk.vm.env;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@Getter
public enum LocalFuncType {
    ENV_GET_INPUT_DATA("env_get_input_data", 0, new FuncType(new ValueType[]{ValueType.I32, ValueType.I32, ValueType.I32}, new ValueType[0]), LocalFunc::envGetInputData);

    private final String funcName;
    private final Integer funcIndex;
    private final FuncType funcType;
    private final LocalFunc.Func func;

    private static Map<Integer, LocalFuncType> funcTypeMap = new HashMap<>();

    public static LocalFuncType fromFuncIndex(int funcIndex) {
        return funcTypeMap.getOrDefault(funcIndex, null);
    }

    static {
        for (LocalFuncType localFuncType : values()) {
            funcTypeMap.put(localFuncType.getFuncIndex(), localFuncType);
        }
    }
}