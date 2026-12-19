package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class g1 implements k0 {
    private final int[] checkInitialized;
    private final m0 defaultInstance;
    private final s[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    public static final class a {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List<s> fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public a() {
            this.fields = new ArrayList();
        }

        public a(int r2) {
            this.fields = new ArrayList(r2);
        }

        public g1 build() {
            if (this.wasBuilt == true) goto L11;
            if (this.syntax == null) goto L9;
            this.wasBuilt = true;
            Collections.sort(this.fields);
            return new g1(this.syntax, this.messageSetWireFormat, this.checkInitialized, (s[]) this.fields.toArray(new s[0]), this.defaultInstance);
        L9:
            throw new IllegalStateException("Must specify a proto syntax");
        L11:
            throw new IllegalStateException("Builder can only build once");
        }

        public void withCheckInitialized(int[] r1) {
            this.checkInitialized = r1;
        }

        public void withDefaultInstance(Object r1) {
            this.defaultInstance = r1;
        }

        public void withField(s r2) {
            if (this.wasBuilt == true) goto L7;
            this.fields.add(r2);
            return;
        L7:
            throw new IllegalStateException("Builder can only build once");
        }

        public void withMessageSetWireFormat(boolean r1) {
            this.messageSetWireFormat = r1;
        }

        public void withSyntax(ProtoSyntax r2) {
            this.syntax = (ProtoSyntax) x.checkNotNull(r2, "syntax");
        }
    }

    g1(ProtoSyntax r1, boolean r2, int[] r3, s[] r4, Object r5) {
        this.syntax = r1;
        this.messageSetWireFormat = r2;
        this.checkInitialized = r3;
        this.fields = r4;
        this.defaultInstance = (m0) x.checkNotNull(r5, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public static a newBuilder(int r1) {
        return new a(r1);
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // com.google.protobuf.k0
    public m0 getDefaultInstance() {
        return this.defaultInstance;
    }

    public s[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.k0
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.k0
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }
}
