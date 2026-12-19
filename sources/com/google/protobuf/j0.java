package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class j0 {
    private static final h0 FULL_SCHEMA = null;
    private static final h0 LITE_SCHEMA = null;

    static {
        FULL_SCHEMA = loadSchemaForFullRuntime();
        LITE_SCHEMA = new i0();
    }

    j0() {
    }

    static h0 full() {
        return FULL_SCHEMA;
    }

    static h0 lite() {
        return LITE_SCHEMA;
    }

    private static h0 loadSchemaForFullRuntime() {
        return (h0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L4:
        return null;
    }
}
