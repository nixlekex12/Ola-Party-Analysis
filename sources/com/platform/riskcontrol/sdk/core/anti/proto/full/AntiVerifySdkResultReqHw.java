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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class AntiVerifySdkResultReqHw extends GeneratedMessageLite<AntiVerifySdkResultReqHw, Builder> implements AntiVerifySdkResultReqHwOrBuilder {
    private static final AntiVerifySdkResultReqHw DEFAULT_INSTANCE = null;
    private static volatile v0<AntiVerifySdkResultReqHw> PARSER;
    private int bitField0_;
    private String bizName_;
    private String clientVer_;
    private int ip_;
    private byte memoizedIsInitialized;
    private ByteString result_;
    private String scene_;
    private int tokenType_;
    private ByteString token_;
    private long uid_;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHw$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.b<AntiVerifySdkResultReqHw, Builder> implements AntiVerifySdkResultReqHwOrBuilder {
        private Builder() {
            super(AntiVerifySdkResultReqHw.access$000());
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearBizName() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$200((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearClientVer() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1800((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearIp() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$700((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearResult() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$900((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearScene() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1500((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearToken() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1300((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearTokenType() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1100((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        public Builder clearUid() {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$500((AntiVerifySdkResultReqHw) this.instance);
            return this;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public String getBizName() {
            return ((AntiVerifySdkResultReqHw) this.instance).getBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public ByteString getBizNameBytes() {
            return ((AntiVerifySdkResultReqHw) this.instance).getBizNameBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public String getClientVer() {
            return ((AntiVerifySdkResultReqHw) this.instance).getClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public ByteString getClientVerBytes() {
            return ((AntiVerifySdkResultReqHw) this.instance).getClientVerBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public int getIp() {
            return ((AntiVerifySdkResultReqHw) this.instance).getIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public ByteString getResult() {
            return ((AntiVerifySdkResultReqHw) this.instance).getResult();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public String getScene() {
            return ((AntiVerifySdkResultReqHw) this.instance).getScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public ByteString getSceneBytes() {
            return ((AntiVerifySdkResultReqHw) this.instance).getSceneBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public ByteString getToken() {
            return ((AntiVerifySdkResultReqHw) this.instance).getToken();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public int getTokenType() {
            return ((AntiVerifySdkResultReqHw) this.instance).getTokenType();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public long getUid() {
            return ((AntiVerifySdkResultReqHw) this.instance).getUid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasBizName() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasClientVer() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasIp() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasResult() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasResult();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasScene() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasToken() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasToken();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasTokenType() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasTokenType();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
        public boolean hasUid() {
            return ((AntiVerifySdkResultReqHw) this.instance).hasUid();
        }

        public Builder setBizName(String r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$100((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setBizNameBytes(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$300((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setClientVer(String r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1700((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setClientVerBytes(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1900((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setIp(int r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$600((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setResult(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$800((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setScene(String r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1400((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setSceneBytes(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1600((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setToken(ByteString r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1200((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setTokenType(int r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$1000((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }

        public Builder setUid(long r2) {
            copyOnWrite();
            AntiVerifySdkResultReqHw.access$400((AntiVerifySdkResultReqHw) this.instance, r2);
            return this;
        }
    }

    static {
        AntiVerifySdkResultReqHw r0 = new AntiVerifySdkResultReqHw();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(AntiVerifySdkResultReqHw.class, r0);
    }

    private AntiVerifySdkResultReqHw() {
        this.memoizedIsInitialized = 2;
        this.bizName_ = "";
        ByteString r1 = ByteString.EMPTY;
        this.result_ = r1;
        this.token_ = r1;
        this.scene_ = "";
        this.clientVer_ = "";
    }

    static /* synthetic */ AntiVerifySdkResultReqHw access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(AntiVerifySdkResultReqHw r0, String r1) {
        r0.setBizName(r1);
    }

    static /* synthetic */ void access$1000(AntiVerifySdkResultReqHw r0, int r1) {
        r0.setTokenType(r1);
    }

    static /* synthetic */ void access$1100(AntiVerifySdkResultReqHw r0) {
        r0.clearTokenType();
    }

    static /* synthetic */ void access$1200(AntiVerifySdkResultReqHw r0, ByteString r1) {
        r0.setToken(r1);
    }

    static /* synthetic */ void access$1300(AntiVerifySdkResultReqHw r0) {
        r0.clearToken();
    }

    static /* synthetic */ void access$1400(AntiVerifySdkResultReqHw r0, String r1) {
        r0.setScene(r1);
    }

    static /* synthetic */ void access$1500(AntiVerifySdkResultReqHw r0) {
        r0.clearScene();
    }

    static /* synthetic */ void access$1600(AntiVerifySdkResultReqHw r0, ByteString r1) {
        r0.setSceneBytes(r1);
    }

    static /* synthetic */ void access$1700(AntiVerifySdkResultReqHw r0, String r1) {
        r0.setClientVer(r1);
    }

    static /* synthetic */ void access$1800(AntiVerifySdkResultReqHw r0) {
        r0.clearClientVer();
    }

    static /* synthetic */ void access$1900(AntiVerifySdkResultReqHw r0, ByteString r1) {
        r0.setClientVerBytes(r1);
    }

    static /* synthetic */ void access$200(AntiVerifySdkResultReqHw r0) {
        r0.clearBizName();
    }

    static /* synthetic */ void access$300(AntiVerifySdkResultReqHw r0, ByteString r1) {
        r0.setBizNameBytes(r1);
    }

    static /* synthetic */ void access$400(AntiVerifySdkResultReqHw r0, long r1) {
        r0.setUid(r1);
    }

    static /* synthetic */ void access$500(AntiVerifySdkResultReqHw r0) {
        r0.clearUid();
    }

    static /* synthetic */ void access$600(AntiVerifySdkResultReqHw r0, int r1) {
        r0.setIp(r1);
    }

    static /* synthetic */ void access$700(AntiVerifySdkResultReqHw r0) {
        r0.clearIp();
    }

    static /* synthetic */ void access$800(AntiVerifySdkResultReqHw r0, ByteString r1) {
        r0.setResult(r1);
    }

    static /* synthetic */ void access$900(AntiVerifySdkResultReqHw r0) {
        r0.clearResult();
    }

    private void clearBizName() {
        this.bitField0_ &= -2;
        this.bizName_ = getDefaultInstance().getBizName();
    }

    private void clearClientVer() {
        this.bitField0_ &= -129;
        this.clientVer_ = getDefaultInstance().getClientVer();
    }

    private void clearIp() {
        this.bitField0_ &= -5;
        this.ip_ = 0;
    }

    private void clearResult() {
        this.bitField0_ &= -9;
        this.result_ = getDefaultInstance().getResult();
    }

    private void clearScene() {
        this.bitField0_ &= -65;
        this.scene_ = getDefaultInstance().getScene();
    }

    private void clearToken() {
        this.bitField0_ &= -33;
        this.token_ = getDefaultInstance().getToken();
    }

    private void clearTokenType() {
        this.bitField0_ &= -17;
        this.tokenType_ = 0;
    }

    private void clearUid() {
        this.bitField0_ &= -3;
        this.uid_ = 0;
    }

    public static AntiVerifySdkResultReqHw getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AntiVerifySdkResultReqHw r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static AntiVerifySdkResultReqHw parseDelimitedFrom(InputStream r1) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultReqHw parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultReqHw parseFrom(i r1) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseFrom(i r1, o r2) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultReqHw parseFrom(InputStream r1) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseFrom(InputStream r1, o r2) throws IOException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultReqHw parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiVerifySdkResultReqHw parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiVerifySdkResultReqHw parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (AntiVerifySdkResultReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<AntiVerifySdkResultReqHw> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setBizName(String r2) {
        r2.getClass();
        this.bitField0_ |= 1;
        this.bizName_ = r2;
    }

    private void setBizNameBytes(ByteString r1) {
        this.bizName_ = r1.toStringUtf8();
        this.bitField0_ |= 1;
    }

    private void setClientVer(String r2) {
        r2.getClass();
        this.bitField0_ |= TJ.FLAG_FORCESSE3;
        this.clientVer_ = r2;
    }

    private void setClientVerBytes(ByteString r1) {
        this.clientVer_ = r1.toStringUtf8();
        this.bitField0_ |= TJ.FLAG_FORCESSE3;
    }

    private void setIp(int r2) {
        this.bitField0_ |= 4;
        this.ip_ = r2;
    }

    private void setResult(ByteString r2) {
        r2.getClass();
        this.bitField0_ |= 8;
        this.result_ = r2;
    }

    private void setScene(String r2) {
        r2.getClass();
        this.bitField0_ |= 64;
        this.scene_ = r2;
    }

    private void setSceneBytes(ByteString r1) {
        this.scene_ = r1.toStringUtf8();
        this.bitField0_ |= 64;
    }

    private void setToken(ByteString r2) {
        r2.getClass();
        this.bitField0_ |= 32;
        this.token_ = r2;
    }

    private void setTokenType(int r2) {
        this.bitField0_ |= 16;
        this.tokenType_ = r2;
    }

    private void setUid(long r2) {
        this.bitField0_ |= 2;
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
        v0<AntiVerifySdkResultReqHw> r7 = PARSER;
        if (r7 == null) goto L15;
    L24:
        return r7;
    L15:
        monitor-enter(AntiVerifySdkResultReqHw.class);
        r7 = PARSER;     // Catch: Throwable -> L21
        if (r7 != null) goto L19;
        r7 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r7;     // Catch: Throwable -> L21
    L19:
        monitor-exit(AntiVerifySdkResultReqHw.class);     // Catch: Throwable -> L21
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0006\u0001ᔈ\u0000\u0002ᔃ\u0001\u0003ᔋ\u0002\u0004ᔊ\u0003\u0005ᔋ\u0004\u0006ᔊ\u0005\u0007ဈ\u0006\bဈ\u0007", new Object[]{"bitField0_", "bizName_", "uid_", "ip_", "result_", "tokenType_", "token_", "scene_", "clientVer_"});
    L30:
        return new Builder(r1);
    L32:
        return new AntiVerifySdkResultReqHw();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public String getBizName() {
        return this.bizName_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public ByteString getBizNameBytes() {
        return ByteString.copyFromUtf8(this.bizName_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public String getClientVer() {
        return this.clientVer_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public ByteString getClientVerBytes() {
        return ByteString.copyFromUtf8(this.clientVer_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public int getIp() {
        return this.ip_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public ByteString getResult() {
        return this.result_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public String getScene() {
        return this.scene_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public ByteString getSceneBytes() {
        return ByteString.copyFromUtf8(this.scene_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public ByteString getToken() {
        return this.token_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public int getTokenType() {
        return this.tokenType_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public long getUid() {
        return this.uid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasBizName() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasClientVer() {
        if ((this.bitField0_ & TJ.FLAG_FORCESSE3) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasIp() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasResult() {
        if ((this.bitField0_ & 8) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasScene() {
        if ((this.bitField0_ & 64) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasToken() {
        if ((this.bitField0_ & 32) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasTokenType() {
        if ((this.bitField0_ & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.full.AntiVerifySdkResultReqHwOrBuilder
    public boolean hasUid() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
