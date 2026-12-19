package com.yy.appbase.http;

/* JADX INFO: loaded from: classes5.dex */
public interface INetCustomRespCallback<T> extends INetOriginRespByteArrayHeaderCallback {
    INetRespCallback<T> getOriginCallback();
}
