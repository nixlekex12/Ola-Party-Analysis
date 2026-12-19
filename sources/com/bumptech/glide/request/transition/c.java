package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public class c implements g<Drawable> {
    private final int a;
    private final boolean b;
    private d c;

    public static class a {
        private final int a;
        private boolean b;

        public a() {
            this(300);
        }

        public a(int r1) {
            this.a = r1;
        }

        public c a() {
            return new c(this.a, this.b);
        }

        public a b(boolean r1) {
            this.b = r1;
            return this;
        }
    }

    protected c(int r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    private f<Drawable> b() {
        if (this.c != null) goto L6;
        this.c = new d(this.a, this.b);
    L6:
        return this.c;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<Drawable> a(DataSource r1, boolean r2) {
        if (r1 != DataSource.MEMORY_CACHE) goto L6;
        return e.b();
    L6:
        return b();
    }
}
