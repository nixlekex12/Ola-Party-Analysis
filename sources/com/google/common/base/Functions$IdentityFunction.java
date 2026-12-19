package com.google.common.base;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
final enum Functions$IdentityFunction extends Enum<Functions$IdentityFunction> implements g<Object, Object> {
    private static final /* synthetic */ Functions$IdentityFunction[] $VALUES = null;
    public static final Functions$IdentityFunction INSTANCE = null;

    private static /* synthetic */ Functions$IdentityFunction[] $values() {
        return new Functions$IdentityFunction[]{INSTANCE};
    }

    static {
        INSTANCE = new Functions$IdentityFunction("INSTANCE", 0);
        $VALUES = $values();
    }

    private Functions$IdentityFunction(String r1, int r2) {
        super(r1, r2);
    }

    public static Functions$IdentityFunction valueOf(String r1) {
        return (Functions$IdentityFunction) Enum.valueOf(Functions$IdentityFunction.class, r1);
    }

    public static Functions$IdentityFunction[] values() {
        return (Functions$IdentityFunction[]) $VALUES.clone();
    }

    @Override // com.google.common.base.g
    @CheckForNull
    public Object apply(@CheckForNull Object r1) {
        return r1;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
