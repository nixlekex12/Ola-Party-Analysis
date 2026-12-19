package com.platform.riskcontrol.sdk.core.anti.proto.full;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface AntiGetSdkCodeReqHwOrBuilder extends n0 {
    String getBizName();

    ByteString getBizNameBytes();

    String getClientVer();

    ByteString getClientVerBytes();

    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    int getIp();

    String getScene();

    ByteString getSceneBytes();

    long getUid();

    boolean hasBizName();

    boolean hasClientVer();

    boolean hasIp();

    boolean hasScene();

    boolean hasUid();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
