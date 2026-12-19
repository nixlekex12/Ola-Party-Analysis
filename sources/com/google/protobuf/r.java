package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class r {
    private static final p<?> FULL_SCHEMA = null;
    private static final p<?> LITE_SCHEMA = null;

    static {
        LITE_SCHEMA = new q();
        FULL_SCHEMA = loadSchemaForFullRuntime();
    }

    r() {
    }

    static p<?> full() {
        p<?> r0 = FULL_SCHEMA;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static p<?> lite() {
        return LITE_SCHEMA;
    }

    private static p<?> loadSchemaForFullRuntime() {
        return (p) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L4:
        return null;
    }
}
