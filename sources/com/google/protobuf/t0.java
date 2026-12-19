package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class t0 {
    private static final r0 FULL_SCHEMA = null;
    private static final r0 LITE_SCHEMA = null;

    static {
        FULL_SCHEMA = loadSchemaForFullRuntime();
        LITE_SCHEMA = new s0();
    }

    t0() {
    }

    static r0 full() {
        return FULL_SCHEMA;
    }

    static r0 lite() {
        return LITE_SCHEMA;
    }

    private static r0 loadSchemaForFullRuntime() {
        return (r0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L4:
        return null;
    }
}
