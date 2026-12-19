package com.platform.riskcontrol.sdk.core.anti.proto.full;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface AntiVerifySdkResultRspHwOrBuilder extends n0 {
    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    ByteString getPcid();

    int getRes();

    String getTraceid();

    ByteString getTraceidBytes();

    boolean hasPcid();

    boolean hasRes();

    boolean hasTraceid();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
