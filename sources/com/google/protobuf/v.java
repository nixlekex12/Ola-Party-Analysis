package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
class v implements l0 {
    private static final v instance = null;

    static {
        instance = new v();
    }

    private v() {
    }

    public static v getInstance() {
        return instance;
    }

    @Override // com.google.protobuf.l0
    public boolean isSupported(Class<?> r2) {
        return GeneratedMessageLite.class.isAssignableFrom(r2);
    }

    @Override // com.google.protobuf.l0
    public k0 messageInfoFor(Class<?> r5) {
        if (GeneratedMessageLite.class.isAssignableFrom(r5) == false) goto L10;
        return (k0) GeneratedMessageLite.getDefaultInstance(r5.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for " + r5.getName(), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: " + r5.getName());
    }
}
