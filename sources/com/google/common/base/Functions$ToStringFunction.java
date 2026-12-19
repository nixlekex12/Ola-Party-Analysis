package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
final enum Functions$ToStringFunction extends Enum<Functions$ToStringFunction> implements g<Object, String> {
    private static final /* synthetic */ Functions$ToStringFunction[] $VALUES = null;
    public static final Functions$ToStringFunction INSTANCE = null;

    private static /* synthetic */ Functions$ToStringFunction[] $values() {
        return new Functions$ToStringFunction[]{INSTANCE};
    }

    static {
        INSTANCE = new Functions$ToStringFunction("INSTANCE", 0);
        $VALUES = $values();
    }

    private Functions$ToStringFunction(String r1, int r2) {
        super(r1, r2);
    }

    public static Functions$ToStringFunction valueOf(String r1) {
        return (Functions$ToStringFunction) Enum.valueOf(Functions$ToStringFunction.class, r1);
    }

    public static Functions$ToStringFunction[] values() {
        return (Functions$ToStringFunction[]) $VALUES.clone();
    }

    @Override // com.google.common.base.g
    public /* bridge */ /* synthetic */ String apply(Object r1) {
        return apply2(r1);
    }

    @Override // com.google.common.base.g
    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public String apply2(Object r1) {
        o.p(r1);
        return r1.toString();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }
}
