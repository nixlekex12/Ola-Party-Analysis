package com.bumptech.glide.load.resource;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.i;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements i<T> {
    private static final i<?> b = null;

    static {
        b = new b();
    }

    private b() {
    }

    @NonNull
    public static <T> b<T> c() {
        return (b) b;
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public t<T> a(@NonNull Context r1, @NonNull t<T> r2, int r3, int r4) {
        return r2;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r1) {
    }
}
