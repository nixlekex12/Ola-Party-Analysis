package com.tencent.monet.api.data;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetGLTexturePacket extends MonetPacket {

    @IntRange
    private int mFramebufferId;

    @IntRange
    private int mTextureId;

    public MonetGLTexturePacket(@IntRange int r2, @IntRange int r3, @NonNull MonetPacketDescriptor r4) {
        this.mWidth = r4.width();
        this.mHeight = r4.height();
        this.mFormat = r4.format();
        this.mTextureId = r2;
        this.mFramebufferId = r3;
    }

    public MonetGLTexturePacket(@IntRange int r2, @NonNull MonetPacketDescriptor r3) {
        this.mWidth = r3.width();
        this.mHeight = r3.height();
        this.mFormat = r3.format();
        this.mTextureId = r2;
    }

    public int fboId() {
        int r0 = this.mFramebufferId;
        if (r0 == 0) goto L6;
        return r0;
    L6:
        throw new IllegalAccessException("frameBufferId is invalid!");
    }

    @Override // com.tencent.monet.api.data.MonetPacket
    public int packetType() {
        return 1;
    }

    public int textureId() {
        return this.mTextureId;
    }
}
