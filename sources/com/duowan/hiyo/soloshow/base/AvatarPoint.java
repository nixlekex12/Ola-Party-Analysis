package com.duowan.hiyo.soloshow.base;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class AvatarPoint {
    private final float left;
    private final float top;

    public AvatarPoint(float r1, float r2) {
        this.left = r1;
        this.top = r2;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }
}
