package com.yy.mediaservice.rtc.bean;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {
    private int a;

    @Nullable
    private byte[] b;

    @Nullable
    private float[] c;

    public a() {
        this.a = -1;
    }

    @Nullable
    public final byte[] a() {
        return this.b;
    }

    @Nullable
    public final float[] b() {
        return this.c;
    }

    public final void c(@Nullable byte[] r1) {
        this.b = r1;
    }

    public final void d(@Nullable float[] r1) {
        this.c = r1;
    }
}
