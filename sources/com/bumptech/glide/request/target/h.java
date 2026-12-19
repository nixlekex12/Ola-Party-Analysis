package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class h<Z> extends c<Z> {
    private static final Handler f = null;
    private final com.bumptech.glide.i d;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            if (r3.what != 1) goto L6;
            ((h) r3.obj).c();
            return true;
        L6:
            return false;
        }
    }

    static {
        f = new Handler(Looper.getMainLooper(), new a());
    }

    private h(com.bumptech.glide.i r1, int r2, int r3) {
        super(r2, r3);
        this.d = r1;
    }

    public static <Z> h<Z> f(com.bumptech.glide.i r1, int r2, int r3) {
        return new h(r1, r2, r3);
    }

    void c() {
        this.d.o(this);
    }

    @Override // com.bumptech.glide.request.target.k
    public void d(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.request.target.k
    public void e(@NonNull Z r1, @Nullable com.bumptech.glide.request.transition.f<? super Z> r2) {
        com.bumptech.glide.request.e r3 = a();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.b() == false) goto L9;
        f.obtainMessage(1, this).sendToTarget();
        return;
    }
}
