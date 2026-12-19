package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements RequestCoordinator, e {
    private final Object a;

    @Nullable
    private final RequestCoordinator b;
    private volatile e c;
    private volatile e d;

    @GuardedBy
    private RequestCoordinator.RequestState e;

    @GuardedBy
    private RequestCoordinator.RequestState f;

    public b(Object r2, @Nullable RequestCoordinator r3) {
        RequestCoordinator.RequestState r0 = RequestCoordinator.RequestState.CLEARED;
        this.e = r0;
        this.f = r0;
        this.a = r2;
        this.b = r3;
    }

    @GuardedBy
    private boolean k(e r3) {
        if (r3.equals(this.c) == false) goto L5;
    L10:
        return true;
    L5:
        if (this.e == RequestCoordinator.RequestState.FAILED) goto L7;
    L9:
        return false;
    L7:
        if (r3.equals(this.d) == false) goto L9;
        goto L9
    }

    @GuardedBy
    private boolean l() {
        RequestCoordinator r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.j(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean m() {
        RequestCoordinator r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.d(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean n() {
        RequestCoordinator r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.f(this) == true) goto L8;
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.e
    public boolean a() {
        Object r0 = this.a;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.c.a() == false) goto L7;
    L10:
        boolean r1 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r1;
    L7:
        if (this.d.a() == true) goto L10;
        r1 = false;
        goto L11
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = this.e;     // Catch: Throwable -> L13
        RequestCoordinator.RequestState r2 = RequestCoordinator.RequestState.SUCCESS;     // Catch: Throwable -> L13
        if (r1 != r2) goto L7;
    L10:
        boolean r3 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r3;
    L7:
        if (this.f == r2) goto L10;
        r3 = false;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(e r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.c) == false) goto L8;
        this.e = RequestCoordinator.RequestState.SUCCESS;     // Catch: Throwable -> L15
    L10:
        RequestCoordinator r4 = this.b;     // Catch: Throwable -> L15
        if (r4 == null) goto L13;
        r4.c(this);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        if (r3.equals(this.d) == false) goto L10;
        this.f = RequestCoordinator.RequestState.SUCCESS;     // Catch: Throwable -> L15
        goto L10
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = RequestCoordinator.RequestState.CLEARED;     // Catch: Throwable -> L9
        this.e = r1;     // Catch: Throwable -> L9
        this.c.clear();     // Catch: Throwable -> L9
        if (this.f == r1) goto L7;
        this.f = r1;     // Catch: Throwable -> L9
        this.d.clear();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(e r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (m() == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r4;
    L7:
        if (k(r3) == false) goto L9;
        r4 = true;
        goto L10
    }

    @Override // com.bumptech.glide.request.e
    public void e() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = this.e;     // Catch: Throwable -> L9
        RequestCoordinator.RequestState r2 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L9
        if (r1 == r2) goto L7;
        this.e = r2;     // Catch: Throwable -> L9
        this.c.e();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(e r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (n() == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r4;
    L7:
        if (k(r3) == false) goto L9;
        r4 = true;
        goto L10
    }

    @Override // com.bumptech.glide.request.e
    public boolean g() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = this.e;     // Catch: Throwable -> L12
        RequestCoordinator.RequestState r2 = RequestCoordinator.RequestState.CLEARED;     // Catch: Throwable -> L12
        if (r1 == r2) goto L7;
    L9:
        boolean r3 = false;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r3;
    L7:
        if (this.f != r2) goto L9;
        r3 = true;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator r1 = this.b;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        RequestCoordinator r2 = r1.getRoot();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    L7:
        r2 = this;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.e
    public boolean h(e r4) {
        if ((r4 instanceof b) == false) goto L10;
        b r5 = (b) r4;
        if (this.c.h(r5.c) == true) goto L7;
        return false;
    L7:
        if (this.d.h(r5.d) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(e r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.d) == true) goto L11;
        this.e = RequestCoordinator.RequestState.FAILED;     // Catch: Throwable -> L16
        RequestCoordinator.RequestState r4 = this.f;     // Catch: Throwable -> L16
        RequestCoordinator.RequestState r1 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L16
        if (r4 == r1) goto L9;
        this.f = r1;     // Catch: Throwable -> L16
        this.d.e();     // Catch: Throwable -> L16
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L11:
        this.f = RequestCoordinator.RequestState.FAILED;     // Catch: Throwable -> L16
        RequestCoordinator r5 = this.b;     // Catch: Throwable -> L16
        if (r5 == null) goto L14;
        r5.i(this);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = this.e;     // Catch: Throwable -> L13
        RequestCoordinator.RequestState r2 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L13
        if (r1 != r2) goto L7;
    L10:
        boolean r3 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r3;
    L7:
        if (this.f == r2) goto L10;
        r3 = false;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean j(e r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (l() == true) goto L7;
    L9:
        boolean r4 = false;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r4;
    L7:
        if (k(r3) == false) goto L9;
        r4 = true;
        goto L10
    }

    public void o(e r1, e r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        Object r0 = this.a;
        monitor-enter(r0);
        RequestCoordinator.RequestState r1 = this.e;     // Catch: Throwable -> L12
        RequestCoordinator.RequestState r2 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L12
        if (r1 != r2) goto L8;
        this.e = RequestCoordinator.RequestState.PAUSED;     // Catch: Throwable -> L12
        this.c.pause();     // Catch: Throwable -> L12
    L8:
        if (this.f != r2) goto L10;
        this.f = RequestCoordinator.RequestState.PAUSED;     // Catch: Throwable -> L12
        this.d.pause();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
