package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class n {
    static final Class<?> EXTENSION_REGISTRY_CLASS = null;
    static final String FULL_REGISTRY_CLASS_NAME = "com.google.protobuf.ExtensionRegistry";

    static {
        EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();
    }

    n() {
    }

    public static o create() {
        o r0 = invokeSubclassFactory("newInstance");
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new o();
    }

    public static o createEmpty() {
        o r0 = invokeSubclassFactory("getEmptyRegistry");
        if (r0 == null) goto L6;
        return r0;
    L6:
        return o.EMPTY_REGISTRY_LITE;
    }

    private static final o invokeSubclassFactory(String r4) {
        Class<?> r0 = EXTENSION_REGISTRY_CLASS;
        if (r0 != null) goto L9;
        return null;
    L9:
        return (o) r0.getDeclaredMethod(r4, new Class[0]).invoke(null, new Object[0]);
    L8:
        return null;
    }

    static boolean isFullRegistry(o r1) {
        Class<?> r0 = EXTENSION_REGISTRY_CLASS;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isAssignableFrom(r1.getClass()) == false) goto L7;
        return true;
    }

    static Class<?> reflectExtensionRegistry() {
        return Class.forName(FULL_REGISTRY_CLASS_NAME);
    L4:
        return null;
    }
}
