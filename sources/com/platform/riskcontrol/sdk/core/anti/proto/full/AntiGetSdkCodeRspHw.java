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
public final class AntiGetSdkCodeRspHw extends GeneratedMessageLite<AntiGetSdkCodeRspHw, Builder> implements AntiGetSdkCodeRspHwOrBuilder {
    private static final AntiGetSdkCodeRspHw DEFAULT_INSTANCE = null;
    private static volatile v0<AntiGetSdkCodeRspHw> PARSER;
    private int bitField0_;
    private ByteString code_;
    private byte memoizedIsInitialized;
    private String traceid_;
    private long uid_;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHw$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.b<AntiGetSdkCodeRspHw, Builder> implements AntiGetSdkCodeRspHwOrBuilder {
        private Builder() {
            super(AntiGetSdkCodeRspHw.access$000());
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearCode() {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$400((AntiGetSdkCodeRspHw) this.instance);
            return this;
        }

        public Builder clearTraceid() {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$600((AntiGetSdkCodeRspHw) this.instance);
            return this;
        }

        public Builder clearUid() {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$200((AntiGetSdkCodeRspHw) this.instance);
            return this;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public ByteString getCode() {
            return ((AntiGetSdkCodeRspHw) this.instance).getCode();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public String getTraceid() {
            return ((AntiGetSdkCodeRspHw) this.instance).getTraceid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public ByteString getTraceidBytes() {
            return ((AntiGetSdkCodeRspHw) this.instance).getTraceidBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public long getUid() {
            return ((AntiGetSdkCodeRspHw) this.instance).getUid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public boolean hasCode() {
            return ((AntiGetSdkCodeRspHw) this.instance).hasCode();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public boolean hasTraceid() {
            return ((AntiGetSdkCodeRspHw) this.instance).hasTraceid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
        public boolean hasUid() {
            return ((AntiGetSdkCodeRspHw) this.instance).hasUid();
        }

        public Builder setCode(ByteString r2) {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$300((AntiGetSdkCodeRspHw) this.instance, r2);
            return this;
        }

        public Builder setTraceid(String r2) {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$500((AntiGetSdkCodeRspHw) this.instance, r2);
            return this;
        }

        public Builder setTraceidBytes(ByteString r2) {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$700((AntiGetSdkCodeRspHw) this.instance, r2);
            return this;
        }

        public Builder setUid(long r2) {
            copyOnWrite();
            AntiGetSdkCodeRspHw.access$100((AntiGetSdkCodeRspHw) this.instance, r2);
            return this;
        }
    }

    static {
        AntiGetSdkCodeRspHw r0 = new AntiGetSdkCodeRspHw();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(AntiGetSdkCodeRspHw.class, r0);
    }

    private AntiGetSdkCodeRspHw() {
        this.memoizedIsInitialized = 2;
        this.code_ = ByteString.EMPTY;
        this.traceid_ = "";
    }

    static /* synthetic */ AntiGetSdkCodeRspHw access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(AntiGetSdkCodeRspHw r0, long r1) {
        r0.setUid(r1);
    }

    static /* synthetic */ void access$200(AntiGetSdkCodeRspHw r0) {
        r0.clearUid();
    }

    static /* synthetic */ void access$300(AntiGetSdkCodeRspHw r0, ByteString r1) {
        r0.setCode(r1);
    }

    static /* synthetic */ void access$400(AntiGetSdkCodeRspHw r0) {
        r0.clearCode();
    }

    static /* synthetic */ void access$500(AntiGetSdkCodeRspHw r0, String r1) {
        r0.setTraceid(r1);
    }

    static /* synthetic */ void access$600(AntiGetSdkCodeRspHw r0) {
        r0.clearTraceid();
    }

    static /* synthetic */ void access$700(AntiGetSdkCodeRspHw r0, ByteString r1) {
        r0.setTraceidBytes(r1);
    }

    private void clearCode() {
        this.bitField0_ &= -3;
        this.code_ = getDefaultInstance().getCode();
    }

    private void clearTraceid() {
        this.bitField0_ &= -5;
        this.traceid_ = getDefaultInstance().getTraceid();
    }

    private void clearUid() {
        this.bitField0_ &= -2;
        this.uid_ = 0;
    }

    public static AntiGetSdkCodeRspHw getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AntiGetSdkCodeRspHw r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static AntiGetSdkCodeRspHw parseDelimitedFrom(InputStream r1) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetSdkCodeRspHw parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetSdkCodeRspHw parseFrom(i r1) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseFrom(i r1, o r2) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetSdkCodeRspHw parseFrom(InputStream r1) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseFrom(InputStream r1, o r2) throws IOException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetSdkCodeRspHw parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetSdkCodeRspHw parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetSdkCodeRspHw parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetSdkCodeRspHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<AntiGetSdkCodeRspHw> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setCode(ByteString r2) {
        r2.getClass();
        this.bitField0_ |= 2;
        this.code_ = r2;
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

    private void setUid(long r2) {
        this.bitField0_ |= 1;
        this.uid_ = r2;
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
        v0<AntiGetSdkCodeRspHw> r7 = PARSER;
        if (r7 == null) goto L15;
    L24:
        return r7;
    L15:
        monitor-enter(AntiGetSdkCodeRspHw.class);
        r7 = PARSER;     // Catch: Throwable -> L21
        if (r7 != null) goto L19;
        r7 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r7;     // Catch: Throwable -> L21
    L19:
        monitor-exit(AntiGetSdkCodeRspHw.class);     // Catch: Throwable -> L21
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0002\u0001ᔃ\u0000\u0002ᔊ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "uid_", "code_", "traceid_"});
    L30:
        return new Builder(r1);
    L32:
        return new AntiGetSdkCodeRspHw();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public ByteString getCode() {
        return this.code_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public String getTraceid() {
        return this.traceid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public ByteString getTraceidBytes() {
        return ByteString.copyFromUtf8(this.traceid_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public long getUid() {
        return this.uid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public boolean hasCode() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public boolean hasTraceid() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiGetSdkCodeRspHwOrBuilder
    public boolean hasUid() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }
}
