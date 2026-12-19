package com.google.common.collect;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final enum MultimapBuilder$LinkedListSupplier extends Enum<MultimapBuilder$LinkedListSupplier> implements com.google.common.base.s<List<?>> {
    private static final /* synthetic */ MultimapBuilder$LinkedListSupplier[] $VALUES = null;
    public static final MultimapBuilder$LinkedListSupplier INSTANCE = null;

    private static /* synthetic */ MultimapBuilder$LinkedListSupplier[] $values() {
        return new MultimapBuilder$LinkedListSupplier[]{INSTANCE};
    }

    static {
        INSTANCE = new MultimapBuilder$LinkedListSupplier("INSTANCE", 0);
        $VALUES = $values();
    }

    private MultimapBuilder$LinkedListSupplier(String r1, int r2) {
        super(r1, r2);
    }

    public static <V> com.google.common.base.s<List<V>> instance() {
        return INSTANCE;
    }

    public static MultimapBuilder$LinkedListSupplier valueOf(String r1) {
        return (MultimapBuilder$LinkedListSupplier) Enum.valueOf(MultimapBuilder$LinkedListSupplier.class, r1);
    }

    public static MultimapBuilder$LinkedListSupplier[] values() {
        return (MultimapBuilder$LinkedListSupplier[]) $VALUES.clone();
    }

    @Override // com.google.common.base.s
    public /* bridge */ /* synthetic */ List<?> get() {
        return get2();
    }

    @Override // com.google.common.base.s
    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public List<?> get2() {
        return new LinkedList();
    }
}
