package com.yy.transvod.net;

/* JADX INFO: loaded from: classes10.dex */
public interface NetRequestClientFactory {
    NetRequestClient onCreateClient();

    void onDestroyClient(NetRequestClient r1);
}
