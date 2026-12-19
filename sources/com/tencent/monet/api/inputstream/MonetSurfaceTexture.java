package com.tencent.monet.api.inputstream;

import android.graphics.SurfaceTexture;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.e.b;

/* JADX INFO: loaded from: classes4.dex */
public class MonetSurfaceTexture extends SurfaceTexture {

    @IntRange
    private int mHeight;
    private String mRichMediaParams;
    private MonetTextureCropInfo mTextureCropInfo;

    @IntRange
    private int mWidth;

    public MonetSurfaceTexture(@IntRange int r3) {
        super(r3);
        b.f("MonetSurfaceTexture", "create TPMonetSurfaceTexture, tex = " + r3);
    }

    public int height() {
        return this.mHeight;
    }

    public void height(@IntRange int r1) {
        this.mHeight = r1;
    }

    @Nullable
    public String richMediaParams() {
        return this.mRichMediaParams;
    }

    public void richMediaParams(@NonNull String r1) {
        this.mRichMediaParams = r1;
    }

    public MonetTextureCropInfo textureCropInfo() {
        return this.mTextureCropInfo;
    }

    public void textureCropInfo(MonetTextureCropInfo r1) {
        this.mTextureCropInfo = r1;
    }

    public int width() {
        return this.mWidth;
    }

    public void width(@IntRange int r1) {
        this.mWidth = r1;
    }
}
