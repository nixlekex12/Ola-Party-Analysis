package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class x0 {
    private static final x0 INSTANCE = null;
    private final ConcurrentMap<Class<?>, c1<?>> schemaCache;
    private final d1 schemaFactory;

    static {
        INSTANCE = new x0();
    }

    private x0() {
        this.schemaCache = new ConcurrentHashMap();
        this.schemaFactory = new f0();
    }

    public static x0 getInstance() {
        return INSTANCE;
    }

    int getTotalSchemaSize() {
        Iterator<c1<?>> r0 = this.schemaCache.values().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        c1<?> r2 = r0.next();
        if ((r2 instanceof p0) == false) goto L4;
        r1 = r1 + ((p0) r2).getSchemaSize();
        goto L4
    L8:
        return r1;
    }

    <T> boolean isInitialized(T r2) {
        return schemaFor(r2).isInitialized(r2);
    }

    public <T> void makeImmutable(T r2) {
        schemaFor(r2).makeImmutable(r2);
    }

    public <T> void mergeFrom(T r2, b1 r3) throws IOException {
        mergeFrom(r2, r3, o.getEmptyRegistry());
    }

    public <T> void mergeFrom(T r2, b1 r3, o r4) throws IOException {
        schemaFor(r2).mergeFrom(r2, r3, r4);
    }

    public c1<?> registerSchema(Class<?> r2, c1<?> r3) {
        x.checkNotNull(r2, "messageType");
        x.checkNotNull(r3, "schema");
        return this.schemaCache.putIfAbsent(r2, r3);
    }

    @CanIgnoreReturnValue
    public c1<?> registerSchemaOverride(Class<?> r2, c1<?> r3) {
        x.checkNotNull(r2, "messageType");
        x.checkNotNull(r3, "schema");
        return this.schemaCache.put(r2, r3);
    }

    public <T> c1<T> schemaFor(Class<T> r2) {
        x.checkNotNull(r2, "messageType");
        c1<T> r0 = (c1) this.schemaCache.get(r2);
        if (r0 != null) goto L8;
        c1<T> r1 = this.schemaFactory.createSchema(r2);
        c1<T> r3 = (c1<T>) registerSchema(r2, r1);
        if (r3 != null) goto L7;
        return r1;
    L7:
        return r3;
    L8:
        return r0;
    }

    public <T> c1<T> schemaFor(T r1) {
        return schemaFor(r1.getClass());
    }

    public <T> void writeTo(T r2, Writer r3) throws IOException {
        schemaFor(r2).writeTo(r2, r3);
    }
}
