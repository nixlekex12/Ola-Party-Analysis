package com.platform.riskcontrol.sdk.core.anti.proto.full;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.i;
import com.google.protobuf.o;
import com.google.protobuf.v0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class AntiVerifySdkResultRspHw extends GeneratedMessageLite<AntiVerifySdkResultRspHw, Builder> implements AntiVerifySdkResultRspHwOrBuilder {
    private static final AntiVerifySdkResultRspHw DEFAULT_INSTANCE = null;
    private static volatile v0<AntiVerifySdkResultRspHw> PARSER;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private ByteString pcid_;
    private int res_;
    private String traceid_;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHw$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = null;

        static {
            int[] r0 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = r0;
            r0[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Builder extends GeneratedMessageLite.b<AntiVerifySdkResultRspHw, Builder> implements AntiVerifySdkResultRspHwOrBuilder {
        private Builder() {
            super(AntiVerifySdkResultRspHw.access$000());
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearPcid() {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$400((AntiVerifySdkResultRspHw) this.instance);
            return this;
        }

        public Builder clearRes() {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$200((AntiVerifySdkResultRspHw) this.instance);
            return this;
        }

        public Builder clearTraceid() {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$600((AntiVerifySdkResultRspHw) this.instance);
            return this;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public ByteString getPcid() {
            return ((AntiVerifySdkResultRspHw) this.instance).getPcid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public int getRes() {
            return ((AntiVerifySdkResultRspHw) this.instance).getRes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public String getTraceid() {
            return ((AntiVerifySdkResultRspHw) this.instance).getTraceid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public ByteString getTraceidBytes() {
            return ((AntiVerifySdkResultRspHw) this.instance).getTraceidBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public boolean hasPcid() {
            return ((AntiVerifySdkResultRspHw) this.instance).hasPcid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public boolean hasRes() {
            return ((AntiVerifySdkResultRspHw) this.instance).hasRes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
        public boolean hasTraceid() {
            return ((AntiVerifySdkResultRspHw) this.instance).hasTraceid();
        }

        public Builder setPcid(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$300((AntiVerifySdkResultRspHw) this.instance, r2);
            return this;
        }

        public Builder setRes(int r2) {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$100((AntiVerifySdkResultRspHw) this.instance, r2);
            return this;
        }

        public Builder setTraceid(String r2) {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$500((AntiVerifySdkResultRspHw) this.instance, r2);
            return this;
        }

        public Builder setTraceidBytes(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultRspHw.access$700((AntiVerifySdkResultRspHw) this.instance, r2);
            return this;
        }
    }

    static {
        AntiVerifySdkResultRspHw r0 = new AntiVerifySdkResultRspHw();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(AntiVerifySdkResultRspHw.class, r0);
    }

    private AntiVerifySdkResultRspHw() {
        this.memoizedIsInitialized = 2;
        this.pcid_ = ByteString.EMPTY;
        this.traceid_ = "";
    }

    static /* synthetic */ AntiVerifySdkResultRspHw access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(AntiVerifySdkResultRspHw r0, int r1) {
        r0.setRes(r1);
    }

    static /* synthetic */ void access$200(AntiVerifySdkResultRspHw r0) {
        r0.clearRes();
    }

    static /* synthetic */ void access$300(AntiVerifySdkResultRspHw r0, ByteString r1) {
        r0.setPcid(r1);
    }

    static /* synthetic */ void access$400(AntiVerifySdkResultRspHw r0) {
        r0.clearPcid();
    }

    static /* synthetic */ void access$500(AntiVerifySdkResultRspHw r0, String r1) {
        r0.setTraceid(r1);
    }

    static /* synthetic */ void access$600(AntiVerifySdkResultRspHw r0) {
        r0.clearTraceid();
    }

    static /* synthetic */ void access$700(AntiVerifySdkResultRspHw r0, ByteString r1) {
        r0.setTraceidBytes(r1);
    }

    private void clearPcid() {
        this.bitField0_ &= -3;
        this.pcid_ = getDefaultInstance().getPcid();
    }

    private void clearRes() {
        this.bitField0_ &= -2;
        this.res_ = 0;
    }

    private void clearTraceid() {
        this.bitField0_ &= -5;
        this.traceid_ = getDefaultInstance().getTraceid();
    }

    public static AntiVerifySdkResultRspHw getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AntiVerifySdkResultRspHw r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static AntiVerifySdkResultRspHw parseDelimitedFrom(InputStream r1) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultRspHw parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultRspHw parseFrom(i r1) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseFrom(i r1, o r2) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultRspHw parseFrom(InputStream r1) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseFrom(InputStream r1, o r2) throws IOException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultRspHw parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultRspHw parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultRspHw parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<AntiVerifySdkResultRspHw> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setPcid(ByteString r2) {
        r2.getClass();
        this.bitField0_ |= 2;
        this.pcid_ = r2;
    }

    private void setRes(int r2) {
        this.bitField0_ |= 1;
        this.res_ = r2;
    }

    private void setTraceid(String r2) {
        r2.getClass();
        this.bitField0_ |= 4;
        this.traceid_ = r2;
    }

    private void setTraceidBytes(ByteString r1) {
        this.traceid_ = r1.toStringUtf8();
        this.bitField0_ |= 4;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
        int r6 = 1;
        AnonymousClass1 r1 = null;
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[r3.ordinal()]) {
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        if (r4 != null) goto L8;
        r6 = 0;
    L8:
        this.memoizedIsInitialized = (byte) r6;
        return null;
    L12:
        v0<AntiVerifySdkResultRspHw> r7 = PARSER;
        if (r7 == null) goto L15;
    L24:
        return r7;
    L15:
        monitor-enter(AntiVerifySdkResultRspHw.class);
        r7 = PARSER;     // Catch: Throwable -> L21
        if (r7 != null) goto L19;
        r7 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r7;     // Catch: Throwable -> L21
    L19:
        monitor-exit(AntiVerifySdkResultRspHw.class);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L5:
        throw new UnsupportedOperationException();
    L11:
        return Byte.valueOf(this.memoizedIsInitialized);
    L26:
        return DEFAULT_INSTANCE;
    L28:
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᔋ\u0000\u0002ည\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "res_", "pcid_", "traceid_"});
    L30:
        return new Builder(r1);
    L32:
        return new AntiVerifySdkResultRspHw();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public ByteString getPcid() {
        return this.pcid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public int getRes() {
        return this.res_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public String getTraceid() {
        return this.traceid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public ByteString getTraceidBytes() {
        return ByteString.copyFromUtf8(this.traceid_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public boolean hasPcid() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public boolean hasRes() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultRspHwOrBuilder
    public boolean hasTraceid() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
