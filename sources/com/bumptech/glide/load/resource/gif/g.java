package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.resource.gif.gifdecoder.GifDecoder;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g {
    private final GifDecoder a;
    private final Handler b;
    private final List<b> c;
    final com.bumptech.glide.i d;
    private final com.bumptech.glide.load.engine.bitmap_recycle.d e;
    private boolean f;
    private boolean g;
    private boolean h;
    private com.bumptech.glide.h<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private com.bumptech.glide.load.i<Bitmap> n;
    private a o;

    @Nullable
    private d p;
    private int q;
    private int r;
    private int s;

    @VisibleForTesting
    static class a extends com.bumptech.glide.request.target.c<Bitmap> {
        private final Handler d;
        final int f;
        private final long g;
        private Bitmap h;

        a(Handler r1, int r2, long r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        Bitmap c() {
            return this.h;
        }

        @Override // com.bumptech.glide.request.target.k
        public void d(@Nullable Drawable r1) {
            this.h = null;
        }

        @Override // com.bumptech.glide.request.target.k
        public /* bridge */ /* synthetic */ void e(@NonNull Object r1, @Nullable com.bumptech.glide.request.transition.f r2) {
            f((Bitmap) r1, r2);
        }

        public void f(@NonNull Bitmap r3, @Nullable com.bumptech.glide.request.transition.f<? super Bitmap> r4) {
            this.h = r3;
            Message r5 = this.d.obtainMessage(1, this);
            this.d.sendMessageAtTime(r5, this.g);
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != 1) goto L7;
            a r4 = (a) r3.obj;
            this.a.m(r4);
            return true;
        L7:
            if (r0 != 2) goto L11;
            a r5 = (a) r3.obj;
            this.a.d.o(r5);
            return false;
        L11:
            return false;
        }
    }

    @VisibleForTesting
    interface d {
        void a();
    }

    g(com.bumptech.glide.c r9, GifDecoder r10, int r11, int r12, com.bumptech.glide.load.i<Bitmap> r13, Bitmap r14) {
        this(r9.g(), com.bumptech.glide.c.x(r9.i()), r10, null, i(com.bumptech.glide.c.x(r9.i()), r11, r12), r13, r14);
    }

    g(com.bumptech.glide.load.engine.bitmap_recycle.d r2, com.bumptech.glide.i r3, GifDecoder r4, Handler r5, com.bumptech.glide.h<Bitmap> r6, com.bumptech.glide.load.i<Bitmap> r7, Bitmap r8) {
        this.c = new ArrayList();
        this.d = r3;
        if (r5 != null) goto L5;
        r5 = new Handler(Looper.getMainLooper(), new c(this));
    L5:
        this.e = r2;
        this.b = r5;
        this.i = r6;
        this.a = r4;
        o(r7, r8);
    }

    private static com.bumptech.glide.load.c g() {
        return new com.bumptech.glide.signature.d(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.h<Bitmap> i(com.bumptech.glide.i r2, int r3, int r4) {
        return r2.f().s0(com.bumptech.glide.request.i.s0(com.bumptech.glide.load.engine.h.b).q0(true).k0(true).Z(r3, r4));
    }

    private void l() {
        if (this.f == true) goto L5;
        return;
    L5:
        if (this.g == false) goto L8;
        return;
    L8:
        if (this.h == true) goto L10;
    L14:
        a r0 = this.o;
        if (r0 == null) goto L18;
        this.o = null;
        m(r0);
        return;
    L18:
        this.g = true;
        int r1 = this.a.a();
        long r2 = SystemClock.uptimeMillis() + ((long) r1);
        this.a.advance();
        this.l = new a(this.b, this.a.d(), r2);
        this.i.s0(com.bumptech.glide.request.i.t0(g())).I0(this.a).A0(this.l);
        return;
    L10:
        if (this.o != null) goto L12;
        boolean r3 = true;
    L13:
        l.a(r3, "Pending target must be null when starting from the first frame");
        this.a.c();
        this.h = false;
        goto L14
    L12:
        r3 = false;
        goto L13
    }

    private void n() {
        Bitmap r0 = this.m;
        if (r0 == null) goto L6;
        this.e.b(r0);
        this.m = null;
        return;
    }

    private void p() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        this.k = false;
        l();
    }

    private void q() {
        this.f = false;
    }

    void a() {
        this.c.clear();
        n();
        q();
        a r0 = this.j;
        if (r0 == null) goto L5;
        this.d.o(r0);
        this.j = null;
    L5:
        a r1 = this.l;
        if (r1 == null) goto L8;
        this.d.o(r1);
        this.l = null;
    L8:
        a r2 = this.o;
        if (r2 == null) goto L11;
        this.d.o(r2);
        this.o = null;
    L11:
        this.a.clear();
        this.k = true;
    }

    ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a r0 = this.j;
        if (r0 == null) goto L6;
        return r0.c();
    L6:
        return this.m;
    }

    int d() {
        a r0 = this.j;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.f;
    }

    Bitmap e() {
        return this.m;
    }

    int f() {
        return this.a.f();
    }

    int h() {
        return this.s;
    }

    int j() {
        return this.a.e() + this.q;
    }

    int k() {
        return this.r;
    }

    @VisibleForTesting
    void m(a r4) {
        d r0 = this.p;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.g = false;
        if (this.k == false) goto L10;
        this.b.obtainMessage(2, r4).sendToTarget();
        return;
    L10:
        if (this.f == true) goto L17;
        if (this.h == false) goto L14;
        this.b.obtainMessage(2, r4).sendToTarget();
        return;
    L14:
        this.o = r4;
        return;
    L17:
        if (r4.c() == null) goto L23;
        n();
        a r1 = this.j;
        this.j = r4;
        int r5 = this.c.size() - 1;
    L19:
        if (r5 < 0) goto L21;
        this.c.get(r5).a();
        r5 = r5 - 1;
        goto L19
    L21:
        if (r1 == null) goto L23;
        this.b.obtainMessage(2, r1).sendToTarget();
    L23:
        l();
    }

    void o(com.bumptech.glide.load.i<Bitmap> r3, Bitmap r4) {
        this.n = (com.bumptech.glide.load.i) l.d(r3);
        this.m = (Bitmap) l.d(r4);
        this.i = this.i.s0(new com.bumptech.glide.request.i().l0(r3));
        this.q = m.k(r4);
        this.r = r4.getWidth();
        this.s = r4.getHeight();
    }

    void r(b r3) {
        if (this.k == true) goto L13;
        if (this.c.contains(r3) == true) goto L11;
        boolean r0 = this.c.isEmpty();
        this.c.add(r3);
        if (r0 == false) goto L14;
        p();
        return;
    L14:
        return;
    L11:
        throw new IllegalStateException("Cannot subscribe twice in a row");
    L13:
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    void s(b r2) {
        this.c.remove(r2);
        if (this.c.isEmpty() == false) goto L6;
        q();
        return;
    }
}
