package com.vungle.ads.internal.protos;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.i;
import com.google.protobuf.o;
import com.google.protobuf.v0;
import com.google.protobuf.x;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Sdk$SDKErrorBatch extends GeneratedMessageLite<Sdk$SDKErrorBatch, a> implements c {
    private static final Sdk$SDKErrorBatch DEFAULT_INSTANCE = null;
    private static volatile v0<Sdk$SDKErrorBatch> PARSER;
    private x.i<Sdk$SDKError> errors_;

    public static final class a extends GeneratedMessageLite.b<Sdk$SDKErrorBatch, a> implements c {
        private a() {
            super(Sdk$SDKErrorBatch.access$000());
        }

        /* synthetic */ a(com.vungle.ads.internal.protos.a r1) {
            this();
        }

        public a addAllErrors(Iterable<? extends Sdk$SDKError> r2) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$400((Sdk$SDKErrorBatch) this.instance, r2);
            return this;
        }

        public a addErrors(int r2, Sdk$SDKError.a r3) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$300((Sdk$SDKErrorBatch) this.instance, r2, r3.build());
            return this;
        }

        public a addErrors(int r2, Sdk$SDKError r3) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$300((Sdk$SDKErrorBatch) this.instance, r2, r3);
            return this;
        }

        public a addErrors(Sdk$SDKError.a r2) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$200((Sdk$SDKErrorBatch) this.instance, r2.build());
            return this;
        }

        public a addErrors(Sdk$SDKError r2) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$200((Sdk$SDKErrorBatch) this.instance, r2);
            return this;
        }

        public a clearErrors() {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$500((Sdk$SDKErrorBatch) this.instance);
            return this;
        }

        @Override // com.vungle.ads.internal.protos.c
        public Sdk$SDKError getErrors(int r2) {
            return ((Sdk$SDKErrorBatch) this.instance).getErrors(r2);
        }

        @Override // com.vungle.ads.internal.protos.c
        public int getErrorsCount() {
            return ((Sdk$SDKErrorBatch) this.instance).getErrorsCount();
        }

        @Override // com.vungle.ads.internal.protos.c
        public List<Sdk$SDKError> getErrorsList() {
            return Collections.unmodifiableList(((Sdk$SDKErrorBatch) this.instance).getErrorsList());
        }

        public a removeErrors(int r2) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$600((Sdk$SDKErrorBatch) this.instance, r2);
            return this;
        }

        public a setErrors(int r2, Sdk$SDKError.a r3) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$100((Sdk$SDKErrorBatch) this.instance, r2, r3.build());
            return this;
        }

        public a setErrors(int r2, Sdk$SDKError r3) {
            copyOnWrite();
            Sdk$SDKErrorBatch.access$100((Sdk$SDKErrorBatch) this.instance, r2, r3);
            return this;
        }
    }

    static {
        Sdk$SDKErrorBatch r0 = new Sdk$SDKErrorBatch();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(Sdk$SDKErrorBatch.class, r0);
    }

    private Sdk$SDKErrorBatch() {
        this.errors_ = GeneratedMessageLite.emptyProtobufList();
    }

    static /* synthetic */ Sdk$SDKErrorBatch access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(Sdk$SDKErrorBatch r0, int r1, Sdk$SDKError r2) {
        r0.setErrors(r1, r2);
    }

    static /* synthetic */ void access$200(Sdk$SDKErrorBatch r0, Sdk$SDKError r1) {
        r0.addErrors(r1);
    }

    static /* synthetic */ void access$300(Sdk$SDKErrorBatch r0, int r1, Sdk$SDKError r2) {
        r0.addErrors(r1, r2);
    }

    static /* synthetic */ void access$400(Sdk$SDKErrorBatch r0, Iterable r1) {
        r0.addAllErrors(r1);
    }

    static /* synthetic */ void access$500(Sdk$SDKErrorBatch r0) {
        r0.clearErrors();
    }

    static /* synthetic */ void access$600(Sdk$SDKErrorBatch r0, int r1) {
        r0.removeErrors(r1);
    }

    private void addAllErrors(Iterable<? extends Sdk$SDKError> r2) {
        ensureErrorsIsMutable();
        com.google.protobuf.a.addAll(r2, this.errors_);
    }

    private void addErrors(int r2, Sdk$SDKError r3) {
        r3.getClass();
        ensureErrorsIsMutable();
        this.errors_.add(r2, r3);
    }

    private void addErrors(Sdk$SDKError r2) {
        r2.getClass();
        ensureErrorsIsMutable();
        this.errors_.add(r2);
    }

    private void clearErrors() {
        this.errors_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureErrorsIsMutable() {
        x.i<Sdk$SDKError> r0 = this.errors_;
        if (r0.isModifiable() == true) goto L6;
        this.errors_ = GeneratedMessageLite.mutableCopy(r0);
        return;
    }

    public static Sdk$SDKErrorBatch getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static a newBuilder(Sdk$SDKErrorBatch r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static Sdk$SDKErrorBatch parseDelimitedFrom(InputStream r1) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKErrorBatch parseFrom(i r1) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseFrom(i r1, o r2) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKErrorBatch parseFrom(InputStream r1) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseFrom(InputStream r1, o r2) throws IOException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static Sdk$SDKErrorBatch parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static Sdk$SDKErrorBatch parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (Sdk$SDKErrorBatch) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<Sdk$SDKErrorBatch> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeErrors(int r2) {
        ensureErrorsIsMutable();
        this.errors_.remove(r2);
    }

    private void setErrors(int r2, Sdk$SDKError r3) {
        r3.getClass();
        ensureErrorsIsMutable();
        this.errors_.set(r2, r3);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r2, Object r3, Object r4) {
        com.vungle.ads.internal.protos.a r5 = null;
        switch(com.vungle.ads.internal.protos.a.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r2.ordinal()]) {
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return null;
    L9:
        v0<Sdk$SDKErrorBatch> r6 = PARSER;
        if (r6 == null) goto L12;
    L21:
        return r6;
    L12:
        monitor-enter(Sdk$SDKErrorBatch.class);
        r6 = PARSER;     // Catch: Throwable -> L18
        if (r6 != null) goto L16;
        r6 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L18
        PARSER = r6;     // Catch: Throwable -> L18
    L16:
        monitor-exit(Sdk$SDKErrorBatch.class);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        throw new UnsupportedOperationException();
    L8:
        return (byte) 1;
    L23:
        return DEFAULT_INSTANCE;
    L25:
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"errors_", Sdk$SDKError.class});
    L27:
        return new a(r5);
    L29:
        return new Sdk$SDKErrorBatch();
    }

    @Override // com.vungle.ads.internal.protos.c
    public Sdk$SDKError getErrors(int r2) {
        return this.errors_.get(r2);
    }

    @Override // com.vungle.ads.internal.protos.c
    public int getErrorsCount() {
        return this.errors_.size();
    }

    @Override // com.vungle.ads.internal.protos.c
    public List<Sdk$SDKError> getErrorsList() {
        return this.errors_;
    }

    public d getErrorsOrBuilder(int r2) {
        return this.errors_.get(r2);
    }

    public List<? extends d> getErrorsOrBuilderList() {
        return this.errors_;
    }
}
