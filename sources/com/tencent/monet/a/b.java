package com.tencent.monet.a;

import android.annotation.TargetApi;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class b {
    private EGLDisplay a;
    private EGLContext b;
    private EGLConfig c;
    private EGLSurface d;

    public b(@NonNull EGLDisplay r2, @NonNull EGLContext r3, @NonNull EGLConfig r4) {
        this.d = null;
        this.c = r4;
        this.b = r3;
        this.a = r2;
    }

    public EGLConfig a() {
        return this.c;
    }

    public void b(EGLSurface r1) {
        this.d = r1;
    }

    public EGLContext c() {
        return this.b;
    }

    public EGLDisplay d() {
        return this.a;
    }

    public EGLSurface e() {
        return this.d;
    }
}
