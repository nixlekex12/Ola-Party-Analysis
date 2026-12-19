package com.bumptech.glide.util.pool;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    static /* synthetic */ class a {
    }

    private static class b extends c {
        private volatile boolean a;

        b() {
            super(null);
        }

        @Override // com.bumptech.glide.util.pool.c
        public void b(boolean r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.util.pool.c
        public void c() {
            if (this.a == true) goto L6;
            return;
        L6:
            throw new IllegalStateException("Already released");
        }
    }

    private c() {
    }

    /* synthetic */ c(a r1) {
        this();
    }

    @NonNull
    public static c a() {
        return new b();
    }

    abstract void b(boolean r1);

    public abstract void c();
}
