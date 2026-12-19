package com.tencent.monet.api.data;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class MonetImagePacket extends MonetPacket {
    private byte[] mDataBuffer;

    public MonetImagePacket(@IntRange int r1, @IntRange int r2, int r3, @NonNull byte[] r4) {
        this.mDataBuffer = (byte[]) r4.clone();
        this.mFormat = r3;
        this.mWidth = r1;
        this.mHeight = r2;
    }

    @Override // com.tencent.monet.api.data.MonetPacket
    public int packetType() {
        return 2;
    }

    @Nullable
    public byte[] readData() {
        return this.mDataBuffer;
    }
}
