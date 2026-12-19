package com.yy.videoplayer.utils;

import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class m {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public m() {
        this.e = 64;
        this.f = 64;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "mViewX = %d, mViewY = %d, mViewWidth = %d, mViewHeight = %d, mVideoWidth = %d, mVideoHeight = %d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f)});
    }
}
