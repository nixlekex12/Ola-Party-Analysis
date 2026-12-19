package com.vungle.ads.internal.protos;

import com.google.protobuf.ByteString;
import com.google.protobuf.m0;
import com.google.protobuf.n0;

/* JADX INFO: loaded from: classes4.dex */
public interface e extends n0 {
    String getConnectionType();

    ByteString getConnectionTypeBytes();

    String getConnectionTypeDetail();

    ByteString getConnectionTypeDetailBytes();

    String getCreativeId();

    ByteString getCreativeIdBytes();

    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    String getEventId();

    ByteString getEventIdBytes();

    String getMake();

    ByteString getMakeBytes();

    String getMeta();

    ByteString getMetaBytes();

    String getModel();

    ByteString getModelBytes();

    String getOs();

    ByteString getOsBytes();

    String getOsVersion();

    ByteString getOsVersionBytes();

    String getPlacementReferenceId();

    ByteString getPlacementReferenceIdBytes();

    String getSessionId();

    ByteString getSessionIdBytes();

    Sdk$SDKMetric.SDKMetricType getType();

    int getTypeValue();

    long getValue();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
