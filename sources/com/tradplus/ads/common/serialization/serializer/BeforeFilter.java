package com.tradplus.ads.common.serialization.serializer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BeforeFilter implements SerializeFilter {
    private static final Character COMMA = null;
    private static final ThreadLocal<Character> seperatorLocal = null;
    private static final ThreadLocal<JSONSerializer> serializerLocal = null;

    static {
        serializerLocal = new ThreadLocal();
        seperatorLocal = new ThreadLocal();
        COMMA = ',';
    }

    public BeforeFilter() {
    }

    final char writeBefore(JSONSerializer r3, Object r4, char r5) {
        ThreadLocal<JSONSerializer> r0 = serializerLocal;
        JSONSerializer r1 = r0.get();
        r0.set(r3);
        ThreadLocal<Character> r6 = seperatorLocal;
        r6.set(Character.valueOf(r5));
        writeBefore(r4);
        r0.set(r1);
        return r6.get().charValue();
    }

    public abstract void writeBefore(Object r1);

    protected final void writeKeyValue(String r5, Object r6) {
        JSONSerializer r0 = serializerLocal.get();
        ThreadLocal<Character> r1 = seperatorLocal;
        char r2 = r1.get().charValue();
        boolean r3 = r0.references.containsKey(r6);
        r0.writeKeyValue(r2, r5, r6);
        if (r3 == true) goto L6;
        r0.references.remove(r6);
    L6:
        if (r2 == ',') goto L9;
        r1.set(COMMA);
        return;
    }
}
