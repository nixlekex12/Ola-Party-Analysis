package com.platform.riskcontrol.sdk.core.anti.proto.pcid;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface AntiGetPcidProxyHwResponseOrBuilder extends n0 {
    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    ByteString getPcid();

    String getTraceid();

    ByteString getTraceidBytes();

    boolean hasPcid();

    boolean hasTraceid();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
