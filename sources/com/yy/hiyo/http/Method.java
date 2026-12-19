package com.yy.hiyo.http;

/* JADX INFO: loaded from: classes8.dex */
public final enum Method extends Enum<Method> {
    private static final /* synthetic */ Method[] $VALUES = null;
    public static final Method GET = null;
    public static final Method POST = null;

    private static final /* synthetic */ Method[] $values() {
        return new Method[]{POST, GET};
    }

    static {
        POST = new Method("POST", 0);
        GET = new Method("GET", 1);
        $VALUES = $values();
    }

    private Method(String r1, int r2) {
        super(r1, r2);
    }

    public static Method valueOf(String r1) {
        return (Method) Enum.valueOf(Method.class, r1);
    }

    public static Method[] values() {
        return (Method[]) $VALUES.clone();
    }
}
