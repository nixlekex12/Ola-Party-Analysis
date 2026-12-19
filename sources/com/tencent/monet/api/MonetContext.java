package com.tencent.monet.api;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.tencent.monet.a.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MonetContext {
    private b mGLContext;
    private Looper mGLLooper;

    protected MonetContext(@NonNull Looper r1, @NonNull b r2) {
        this.mGLContext = r2;
        this.mGLLooper = r1;
    }

    public b context() {
        return this.mGLContext;
    }

    public Looper looper() {
        return this.mGLLooper;
    }
}
