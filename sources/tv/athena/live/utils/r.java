package tv.athena.live.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public class r<T> extends androidx.lifecycle.t<T> {
    private Handler l;
    private final Object m;

    public r() {
        this.m = new Object();
    }

    public static /* synthetic */ void r(r r0, androidx.lifecycle.u r1) {
        r0.v(r1);
    }

    public static /* synthetic */ void s(r r0, androidx.lifecycle.u r1) {
        r0.w(r1);
    }

    public static /* synthetic */ void t(r r0, androidx.lifecycle.n r1) {
        r0.x(r1);
    }

    private Handler u() {
        if (this.l != null) goto L15;
        Object r0 = this.m;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.l != null) goto L9;
        this.l = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return this.l;
    }

    private /* synthetic */ void v(androidx.lifecycle.u r1) {
        k(r1);
    }

    private /* synthetic */ void w(androidx.lifecycle.u r1) {
        o(r1);
    }

    private /* synthetic */ void x(androidx.lifecycle.n r1) {
        p(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LiveData
    public void k(@NonNull final androidx.lifecycle.u<T> r3) {
        if (s.a() == false) goto L5;
        super.k(r3);
        return;
    L5:
        u().post(new q(this, r3));
    }

    @Override // androidx.lifecycle.LiveData
    public void o(@NonNull final androidx.lifecycle.u r3) {
        if (s.a() == false) goto L5;
        super.o(r3);
        return;
    L5:
        u().post(new p(this, r3));
    }

    @Override // androidx.lifecycle.LiveData
    public void p(@NonNull final androidx.lifecycle.n r3) {
        if (s.a() == false) goto L5;
        super.p(r3);
        return;
    L5:
        u().post(new o(this, r3));
    }

    @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
    public void q(T r2) {
        if (s.a() == false) goto L5;
        super.q(r2);
        return;
    L5:
        n(r2);
    }
}
