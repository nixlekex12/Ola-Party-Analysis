package com.platform.riskcontrol.sdk.core.anti.proto.full;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface AntiVerifySdkResultReqHwOrBuilder extends n0 {
    String getBizName();

    ByteString getBizNameBytes();

    String getClientVer();

    ByteString getClientVerBytes();

    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    int getIp();

    ByteString getResult();

    String getScene();

    ByteString getSceneBytes();

    ByteString getToken();

    int getTokenType();

    long getUid();

    boolean hasBizName();

    boolean hasClientVer();

    boolean hasIp();

    boolean hasResult();

    boolean hasScene();

    boolean hasToken();

    boolean hasTokenType();

    boolean hasUid();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
