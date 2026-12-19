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
public final class PcidGetSdkCodeReqHw extends GeneratedMessageLite<PcidGetSdkCodeReqHw, Builder> implements PcidGetSdkCodeReqHwOrBuilder {
    private static final PcidGetSdkCodeReqHw DEFAULT_INSTANCE = null;
    private static volatile v0<PcidGetSdkCodeReqHw> PARSER;
    private int bitField0_;
    private String bizName_;
    private String clientVer_;
    private int ip_;
    private byte memoizedIsInitialized;
    private String scene_;
    private long uid_;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHw$1, reason: invalid class name */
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

    public static final class Builder extends GeneratedMessageLite.b<PcidGetSdkCodeReqHw, Builder> implements PcidGetSdkCodeReqHwOrBuilder {
        private Builder() {
            super(PcidGetSdkCodeReqHw.access$000());
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearBizName() {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$200((PcidGetSdkCodeReqHw) this.instance);
            return this;
        }

        public Builder clearClientVer() {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$900((PcidGetSdkCodeReqHw) this.instance);
            return this;
        }

        public Builder clearIp() {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$700((PcidGetSdkCodeReqHw) this.instance);
            return this;
        }

        public Builder clearScene() {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$1200((PcidGetSdkCodeReqHw) this.instance);
            return this;
        }

        public Builder clearUid() {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$500((PcidGetSdkCodeReqHw) this.instance);
            return this;
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public String getBizName() {
            return ((PcidGetSdkCodeReqHw) this.instance).getBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public ByteString getBizNameBytes() {
            return ((PcidGetSdkCodeReqHw) this.instance).getBizNameBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public String getClientVer() {
            return ((PcidGetSdkCodeReqHw) this.instance).getClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public ByteString getClientVerBytes() {
            return ((PcidGetSdkCodeReqHw) this.instance).getClientVerBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public int getIp() {
            return ((PcidGetSdkCodeReqHw) this.instance).getIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public String getScene() {
            return ((PcidGetSdkCodeReqHw) this.instance).getScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public ByteString getSceneBytes() {
            return ((PcidGetSdkCodeReqHw) this.instance).getSceneBytes();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public long getUid() {
            return ((PcidGetSdkCodeReqHw) this.instance).getUid();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public boolean hasBizName() {
            return ((PcidGetSdkCodeReqHw) this.instance).hasBizName();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public boolean hasClientVer() {
            return ((PcidGetSdkCodeReqHw) this.instance).hasClientVer();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public boolean hasIp() {
            return ((PcidGetSdkCodeReqHw) this.instance).hasIp();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public boolean hasScene() {
            return ((PcidGetSdkCodeReqHw) this.instance).hasScene();
        }

        @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
        public boolean hasUid() {
            return ((PcidGetSdkCodeReqHw) this.instance).hasUid();
        }

        public Builder setBizName(String r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$100((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setBizNameBytes(ByteString r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$300((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setClientVer(String r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$800((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setClientVerBytes(ByteString r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$1000((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setIp(int r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$600((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setScene(String r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$1100((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setSceneBytes(ByteString r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$1300((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }

        public Builder setUid(long r2) {
            copyOnWrite();
            PcidGetSdkCodeReqHw.access$400((PcidGetSdkCodeReqHw) this.instance, r2);
            return this;
        }
    }

    static {
        PcidGetSdkCodeReqHw r0 = new PcidGetSdkCodeReqHw();
        DEFAULT_INSTANCE = r0;
        GeneratedMessageLite.registerDefaultInstance(PcidGetSdkCodeReqHw.class, r0);
    }

    private PcidGetSdkCodeReqHw() {
        this.memoizedIsInitialized = 2;
        this.bizName_ = "";
        this.clientVer_ = "";
        this.scene_ = "";
    }

    static /* synthetic */ PcidGetSdkCodeReqHw access$000() {
        return DEFAULT_INSTANCE;
    }

    static /* synthetic */ void access$100(PcidGetSdkCodeReqHw r0, String r1) {
        r0.setBizName(r1);
    }

    static /* synthetic */ void access$1000(PcidGetSdkCodeReqHw r0, ByteString r1) {
        r0.setClientVerBytes(r1);
    }

    static /* synthetic */ void access$1100(PcidGetSdkCodeReqHw r0, String r1) {
        r0.setScene(r1);
    }

    static /* synthetic */ void access$1200(PcidGetSdkCodeReqHw r0) {
        r0.clearScene();
    }

    static /* synthetic */ void access$1300(PcidGetSdkCodeReqHw r0, ByteString r1) {
        r0.setSceneBytes(r1);
    }

    static /* synthetic */ void access$200(PcidGetSdkCodeReqHw r0) {
        r0.clearBizName();
    }

    static /* synthetic */ void access$300(PcidGetSdkCodeReqHw r0, ByteString r1) {
        r0.setBizNameBytes(r1);
    }

    static /* synthetic */ void access$400(PcidGetSdkCodeReqHw r0, long r1) {
        r0.setUid(r1);
    }

    static /* synthetic */ void access$500(PcidGetSdkCodeReqHw r0) {
        r0.clearUid();
    }

    static /* synthetic */ void access$600(PcidGetSdkCodeReqHw r0, int r1) {
        r0.setIp(r1);
    }

    static /* synthetic */ void access$700(PcidGetSdkCodeReqHw r0) {
        r0.clearIp();
    }

    static /* synthetic */ void access$800(PcidGetSdkCodeReqHw r0, String r1) {
        r0.setClientVer(r1);
    }

    static /* synthetic */ void access$900(PcidGetSdkCodeReqHw r0) {
        r0.clearClientVer();
    }

    private void clearBizName() {
        this.bitField0_ &= -2;
        this.bizName_ = getDefaultInstance().getBizName();
    }

    private void clearClientVer() {
        this.bitField0_ &= -9;
        this.clientVer_ = getDefaultInstance().getClientVer();
    }

    private void clearIp() {
        this.bitField0_ &= -5;
        this.ip_ = 0;
    }

    private void clearScene() {
        this.bitField0_ &= -17;
        this.scene_ = getDefaultInstance().getScene();
    }

    private void clearUid() {
        this.bitField0_ &= -3;
        this.uid_ = 0;
    }

    public static PcidGetSdkCodeReqHw getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PcidGetSdkCodeReqHw r1) {
        return DEFAULT_INSTANCE.createBuilder(r1);
    }

    public static PcidGetSdkCodeReqHw parseDelimitedFrom(InputStream r1) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseDelimitedFrom(InputStream r1, o r2) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static PcidGetSdkCodeReqHw parseFrom(ByteString r1) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseFrom(ByteString r1, o r2) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static PcidGetSdkCodeReqHw parseFrom(i r1) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseFrom(i r1, o r2) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static PcidGetSdkCodeReqHw parseFrom(InputStream r1) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseFrom(InputStream r1, o r2) throws IOException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static PcidGetSdkCodeReqHw parseFrom(ByteBuffer r1) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseFrom(ByteBuffer r1, o r2) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static PcidGetSdkCodeReqHw parseFrom(byte[] r1) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1);
    }

    public static PcidGetSdkCodeReqHw parseFrom(byte[] r1, o r2) throws InvalidProtocolBufferException {
        return (PcidGetSdkCodeReqHw) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r1, r2);
    }

    public static v0<PcidGetSdkCodeReqHw> parser() {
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
        this.bitField0_ |= 8;
        this.clientVer_ = r2;
    }

    private void setClientVerBytes(ByteString r1) {
        this.clientVer_ = r1.toStringUtf8();
        this.bitField0_ |= 8;
    }

    private void setIp(int r2) {
        this.bitField0_ |= 4;
        this.ip_ = r2;
    }

    private void setScene(String r2) {
        r2.getClass();
        this.bitField0_ |= 16;
        this.scene_ = r2;
    }

    private void setSceneBytes(ByteString r1) {
        this.scene_ = r1.toStringUtf8();
        this.bitField0_ |= 16;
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
        v0<PcidGetSdkCodeReqHw> r7 = PARSER;
        if (r7 == null) goto L15;
    L24:
        return r7;
    L15:
        monitor-enter(PcidGetSdkCodeReqHw.class);
        r7 = PARSER;     // Catch: Throwable -> L21
        if (r7 != null) goto L19;
        r7 = new GeneratedMessageLite.c(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r7;     // Catch: Throwable -> L21
    L19:
        monitor-exit(PcidGetSdkCodeReqHw.class);     // Catch: Throwable -> L21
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
        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0003\u0001ᔈ\u0000\u0002ᔃ\u0001\u0003ᔋ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"bitField0_", "bizName_", "uid_", "ip_", "clientVer_", "scene_"});
    L30:
        return new Builder(r1);
    L32:
        return new PcidGetSdkCodeReqHw();
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public String getBizName() {
        return this.bizName_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public ByteString getBizNameBytes() {
        return ByteString.copyFromUtf8(this.bizName_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public String getClientVer() {
        return this.clientVer_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public ByteString getClientVerBytes() {
        return ByteString.copyFromUtf8(this.clientVer_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public int getIp() {
        return this.ip_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public String getScene() {
        return this.scene_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public ByteString getSceneBytes() {
        return ByteString.copyFromUtf8(this.scene_);
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public long getUid() {
        return this.uid_;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public boolean hasBizName() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public boolean hasClientVer() {
        if ((this.bitField0_ & 8) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public boolean hasIp() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public boolean hasScene() {
        if ((this.bitField0_ & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.platform.riskcontrol.sdk.core.anti.proto.pcid.PcidGetSdkCodeReqHwOrBuilder
    public boolean hasUid() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
