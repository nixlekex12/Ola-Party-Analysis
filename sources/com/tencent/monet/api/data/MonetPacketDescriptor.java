package com.tencent.monet.api.data;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class MonetPacketDescriptor {
    private int mFormat;

    @IntRange
    private int mHeight;

    @IntRange
    private int mWidth;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MonetDataFormat {
    }

    public MonetPacketDescriptor(@IntRange int r1, @IntRange int r2, int r3) {
        this.mWidth = r1;
        this.mHeight = r2;
        this.mFormat = r3;
    }

    public int format() {
        return this.mFormat;
    }

    public int height() {
        return this.mHeight;
    }

    public int width() {
        return this.mWidth;
    }
}
