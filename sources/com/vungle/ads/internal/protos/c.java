package com.vungle.ads.internal.protos;

import com.google.protobuf.m0;
import com.google.protobuf.n0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends n0 {
    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    Sdk$SDKError getErrors(int r1);

    int getErrorsCount();

    List<Sdk$SDKError> getErrorsList();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
