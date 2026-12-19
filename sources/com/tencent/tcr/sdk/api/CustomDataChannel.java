package com.tencent.tcr.sdk.api;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface CustomDataChannel {

    public interface Observer {
        void onConnected(int r1);

        void onError(int r1, int r2, String r3);

        void onMessage(int r1, ByteBuffer r2);
    }

    void close();

    boolean send(ByteBuffer r1);
}
