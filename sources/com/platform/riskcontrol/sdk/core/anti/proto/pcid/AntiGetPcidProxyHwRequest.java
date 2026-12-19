package com.platform.riskcontrol.sdk.core.anti.proto.pcid;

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
public final class AntiGetPcidProxyHwRequest extends GeneratedMessageLite<AntiGetPcidProxyHwRequest, Builder> implements AntiGetPcidProxyHwRequestOrBuilder {
    private static final AntiGetPcidProxyHwRequest DEFAULT_INSTANCE = null;
    private static volatile v0<AntiGetPcidProxyHwRequest> PARSER;
    private int bitField0_;
    private String bizName_;
    private String clientVer_;
    private int ip_;
    private byte memoizedIsInitialized;
    private String scene_;
    private ByteString sdkData_;
    private long uid_;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequest$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.b<AntiGetPcidProxyHwRequest, Builder> implements AntiGetPcidProxyHwRequestOrBuilder {
        private Builder() {
            super(AntiGetPcidProxyHwRequest.access$000());
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearBizName() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$200((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        public Builder clearClientVer() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1400((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        public Builder clearIp() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1000((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        public Builder clearScene() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$500((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        public Builder clearSdkData() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1200((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        public Builder clearUid() {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$800((AntiGetPcidProxyHwRequest) this.instance);
            return this;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public String getBizName() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public ByteString getBizNameBytes() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getBizNameBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public String getClientVer() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public ByteString getClientVerBytes() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getClientVerBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public int getIp() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public String getScene() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public ByteString getSceneBytes() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getSceneBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public ByteString getSdkData() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getSdkData();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public long getUid() {
            return ((AntiGetPcidProxyHwRequest) this.instance).getUid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasBizName() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasClientVer() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasIp() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasScene() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasSdkData() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasSdkData();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
        public boolean hasUid() {
            return ((AntiGetPcidProxyHwRequest) this.instance).hasUid();
        }

        public Builder setBizName(String r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$100((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setBizNameBytes(ByteString r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$300((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setClientVer(String r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1300((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setClientVerBytes(ByteString r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1500((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setIp(int r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$900((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setScene(String r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$400((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setSceneBytes(ByteString r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$600((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setSdkData(ByteString r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$1100((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }

        public Builder setUid(long r2) {
            copyOnWrite();
            AntiGetPcidProxyHwRequest.access$700((AntiGetPcidProxyHwRequest) this.instance, r2);
            return this;
        }
    }

    static {
        AntiGetPcidProxyHwRequest r0 = new AntiGetPcidProxyHwRequest();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(AntiGetPcidProxyHwRequest.class, r0);
    }

    private AntiGetPcidProxyHwRequest() {
        this.memoizedIsInitialized = 2;
        this.bizName_ = "";
        this.scene_ = "";
        this.sdkData_ = ByteString.EMPTY;
        this.clientVer_ = "";
    }

    static /* synthetic */ AntiGetPcidProxyHwRequest access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(AntiGetPcidProxyHwRequest r0, String r1) {
        r0.setBizName(r1);
    }

    static /* synthetic */ void access$1000(AntiGetPcidProxyHwRequest r0) {
        r0.clearIp();
    }

    static /* synthetic */ void access$1100(AntiGetPcidProxyHwRequest r0, ByteString r1) {
        r0.setSdkData(r1);
    }

    static /* synthetic */ void access$1200(AntiGetPcidProxyHwRequest r0) {
        r0.clearSdkData();
    }

    static /* synthetic */ void access$1300(AntiGetPcidProxyHwRequest r0, String r1) {
        r0.setClientVer(r1);
    }

    static /* synthetic */ void access$1400(AntiGetPcidProxyHwRequest r0) {
        r0.clearClientVer();
    }

    static /* synthetic */ void access$1500(AntiGetPcidProxyHwRequest r0, ByteString r1) {
        r0.setClientVerBytes(r1);
    }

    static /* synthetic */ void access$200(AntiGetPcidProxyHwRequest r0) {
        r0.clearBizName();
    }

    static /* synthetic */ void access$300(AntiGetPcidProxyHwRequest r0, ByteString r1) {
        r0.setBizNameBytes(r1);
    }

    static /* synthetic */ void access$400(AntiGetPcidProxyHwRequest r0, String r1) {
        r0.setScene(r1);
    }

    static /* synthetic */ void access$500(AntiGetPcidProxyHwRequest r0) {
        r0.clearScene();
    }

    static /* synthetic */ void access$600(AntiGetPcidProxyHwRequest r0, ByteString r1) {
        r0.setSceneBytes(r1);
    }

    static /* synthetic */ void access$700(AntiGetPcidProxyHwRequest r0, long r1) {
        r0.setUid(r1);
    }

    static /* synthetic */ void access$800(AntiGetPcidProxyHwRequest r0) {
        r0.clearUid();
    }

    static /* synthetic */ void access$900(AntiGetPcidProxyHwRequest r0, int r1) {
        r0.setIp(r1);
    }

    private void clearBizName() {
        this.bitField0_ &= -2;
        this.bizName_ = getDefaultInstance().getBizName();
    }

    private void clearClientVer() {
        this.bitField0_ &= -33;
        this.clientVer_ = getDefaultInstance().getClientVer();
    }

    private void clearIp() {
        this.bitField0_ &= -9;
        this.ip_ = 0;
    }

    private void clearScene() {
        this.bitField0_ &= -3;
        this.scene_ = getDefaultInstance().getScene();
    }

    private void clearSdkData() {
        this.bitField0_ &= -17;
        this.sdkData_ = getDefaultInstance().getSdkData();
    }

    private void clearUid() {
        this.bitField0_ &= -5;
        this.uid_ = 0;
    }

    public static AntiGetPcidProxyHwRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AntiGetPcidProxyHwRequest r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static AntiGetPcidProxyHwRequest parseDelimitedFrom(InputStream r1) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(i r1) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(i r1, o r2) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(InputStream r1) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(InputStream r1, o r2) throws IOException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static AntiGetPcidProxyHwRequest parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (AntiGetPcidProxyHwRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<AntiGetPcidProxyHwRequest> parser() {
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
        this.bitField0_ |= 32;
        this.clientVer_ = r2;
    }

    private void setClientVerBytes(ByteString r1) {
        this.clientVer_ = r1.toStringUtf8();
        this.bitField0_ |= 32;
    }

    private void setIp(int r2) {
        this.bitField0_ |= 8;
        this.ip_ = r2;
    }

    private void setScene(String r2) {
        r2.getClass();
        this.bitField0_ |= 2;
        this.scene_ = r2;
    }

    private void setSceneBytes(ByteString r1) {
        this.scene_ = r1.toStringUtf8();
        this.bitField0_ |= 2;
    }

    private void setSdkData(ByteString r2) {
        r2.getClass();
        this.bitField0_ |= 16;
        this.sdkData_ = r2;
    }

    private void setUid(long r2) {
        this.bitField0_ |= 4;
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
        v0<AntiGetPcidProxyHwRequest> r7 = PARSER;
        if (r7 == null) goto L15;
    L24:
        return r7;
    L15:
        monitor-enter(AntiGetPcidProxyHwRequest.class);
        r7 = PARSER;     // Catch: Throwable -> L21
        if (r7 != null) goto L19;
        r7 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r7;     // Catch: Throwable -> L21
    L19:
        monitor-exit(AntiGetPcidProxyHwRequest.class);     // Catch: Throwable -> L21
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0005\u0001ᔈ\u0000\u0002ᔈ\u0001\u0003ᔃ\u0002\u0004ᔋ\u0003\u0005ᔊ\u0004\u0006ဈ\u0005", new Object[]{"bitField0_", "bizName_", "scene_", "uid_", "ip_", "sdkData_", "clientVer_"});
    L30:
        return new Builder(r1);
    L32:
        return new AntiGetPcidProxyHwRequest();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public String getBizName() {
        return this.bizName_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public ByteString getBizNameBytes() {
        return ByteString.copyFromUtf8(this.bizName_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public String getClientVer() {
        return this.clientVer_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public ByteString getClientVerBytes() {
        return ByteString.copyFromUtf8(this.clientVer_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public int getIp() {
        return this.ip_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public String getScene() {
        return this.scene_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public ByteString getSceneBytes() {
        return ByteString.copyFromUtf8(this.scene_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public ByteString getSdkData() {
        return this.sdkData_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public long getUid() {
        return this.uid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasBizName() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasClientVer() {
        if ((this.bitField0_ & 32) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasIp() {
        if ((this.bitField0_ & 8) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasScene() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasSdkData() {
        if ((this.bitField0_ & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.AntiGetPcidProxyHwRequestOrBuilder
    public boolean hasUid() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
