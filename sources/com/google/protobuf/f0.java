package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class f0 implements d1 {
    private static final l0 EMPTY_FACTORY = null;
    private final l0 messageInfoFactory;

    class a implements l0 {
        a() {
        }

        @Override // com.google.protobuf.l0
        public boolean isSupported(Class<?> r1) {
            return false;
        }

        @Override // com.google.protobuf.l0
        public k0 messageInfoFor(Class<?> r2) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    private static class b implements l0 {
        private l0[] factories;

        b(l0... r1) {
            this.factories = r1;
        }

        @Override // com.google.protobuf.l0
        public boolean isSupported(Class<?> r6) {
            l0[] r0 = this.factories;
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L9;
            if (r0[r3].isSupported(r6) == true) goto L6;
            r3 = r3 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        @Override // com.google.protobuf.l0
        public k0 messageInfoFor(Class<?> r6) {
            l0[] r0 = this.factories;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L10;
            l0 r3 = r0[r2];
            if (r3.isSupported(r6) == true) goto L7;
            r2 = r2 + 1;
            goto L3
        L7:
            return r3.messageInfoFor(r6);
        L10:
            throw new UnsupportedOperationException("No factory is available for message type: " + r6.getName());
        }
    }

    static {
        EMPTY_FACTORY = new a();
    }

    public f0() {
        this(getDefaultMessageInfoFactory());
    }

    private f0(l0 r2) {
        this.messageInfoFactory = (l0) x.checkNotNull(r2, "messageInfoFactory");
    }

    private static l0 getDefaultMessageInfoFactory() {
        return new b(new l0[]{v.getInstance(), getDescriptorMessageInfoFactory()});
    }

    private static l0 getDescriptorMessageInfoFactory() {
        return (l0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
    L5:
        return EMPTY_FACTORY;
    }

    private static boolean isProto2(k0 r1) {
        if (r1.getSyntax() != ProtoSyntax.PROTO2) goto L5;
        return true;
    L5:
        return false;
    }

    private static <T> c1<T> newSchema(Class<T> r8, k0 r9) {
        if (GeneratedMessageLite.class.isAssignableFrom(r8) == false) goto L10;
        if (isProto2(r9) == false) goto L8;
        return p0.newSchema(r8, r9, t0.lite(), d0.lite(), e1.unknownFieldSetLiteSchema(), r.lite(), j0.lite());
    L8:
        return p0.newSchema(r8, r9, t0.lite(), d0.lite(), e1.unknownFieldSetLiteSchema(), null, j0.lite());
    L10:
        if (isProto2(r9) == false) goto L13;
        return p0.newSchema(r8, r9, t0.full(), d0.full(), e1.proto2UnknownFieldSetSchema(), r.full(), j0.full());
    L13:
        return p0.newSchema(r8, r9, t0.full(), d0.full(), e1.proto3UnknownFieldSetSchema(), null, j0.full());
    }

    @Override // com.google.protobuf.d1
    public <T> c1<T> createSchema(Class<T> r3) {
        e1.requireGeneratedMessage(r3);
        k0 r0 = this.messageInfoFactory.messageInfoFor(r3);
        if (r0.isMessageSetWireFormat() == false) goto L11;
        if (GeneratedMessageLite.class.isAssignableFrom(r3) == false) goto L9;
        i1<?, ?> r4 = e1.unknownFieldSetLiteSchema();
        p<?> r1 = r.lite();
    L8:
        return q0.newSchema(r4, r1, r0.getDefaultInstance());
    L9:
        r4 = e1.proto2UnknownFieldSetSchema();
        r1 = r.full();
        goto L8
    L11:
        return newSchema(r3, r0);
    }
}
