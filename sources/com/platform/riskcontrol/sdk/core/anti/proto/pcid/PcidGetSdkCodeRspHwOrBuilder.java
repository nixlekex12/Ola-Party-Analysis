package com.platform.riskcontrol.sdk.core.anti.proto.pcid;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface PcidGetSdkCodeRspHwOrBuilder extends n0 {
    ByteString getCode();

    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    String getTraceid();

    ByteString getTraceidBytes();

    long getUid();

    boolean hasCode();

    boolean hasTraceid();

    boolean hasUid();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
