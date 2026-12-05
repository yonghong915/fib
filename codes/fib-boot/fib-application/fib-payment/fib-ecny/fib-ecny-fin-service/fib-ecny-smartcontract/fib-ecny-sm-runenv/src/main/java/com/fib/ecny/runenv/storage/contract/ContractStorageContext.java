package com.fib.ecny.runenv.storage.contract;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.*;

public class ContractStorageContext {
    private final HexFormat HEX = HexFormat.of();

    private enum EntryState {
        CLEAN, NEW, MODIFIED, DELETED
    }

    @AllArgsConstructor
    @Getter
    private static final class Entry {
        private final String id;
        private final byte[] value;
        private EntryState entryState;
    }

    private final Map<String, Entry> data = new HashMap<>();

    public static ContractStorageContext of(List<ContractStorage> rows) {
        ContractStorageContext context = new ContractStorageContext();
        Optional.ofNullable(rows).stream().flatMap(List::stream).forEach(item -> {

        });
        return context;
    }

    public byte[] get(byte[] key) {
        Entry entry = data.get(HEX.formatHex(key));
        return entry.value;
    }

    public void put(byte[] key, byte[] value) {
        Entry entry = data.get(HEX.formatHex(key));
        //entry.value = value;
        data.put(HEX.formatHex(key), entry);

    }

    public void remove(byte[] key) {
        data.remove(HEX.formatHex(key));
    }
}
