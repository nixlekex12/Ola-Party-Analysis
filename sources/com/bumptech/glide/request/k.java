package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class k implements RequestCoordinator, e {

    @Nullable
    private final RequestCoordinator a;
    private final Object b;
    private volatile e c;
    private volatile e d;

    @GuardedBy
    private RequestCoordinator.RequestState e;

    @GuardedBy
    private RequestCoordinator.RequestState f;

    @GuardedBy
    private boolean g;

    public k(Object r2, @Nullable RequestCoordinator r3) {
        RequestCoordinator.RequestState r0 = RequestCoordinator.RequestState.CLEARED;
        this.e = r0;
        this.f = r0;
        this.b = r2;
        this.a = r3;
    }

    @GuardedBy
    private boolean k() {
        RequestCoordinator r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.j(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean l() {
        RequestCoordinator r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.d(this) == true) goto L8;
        return false;
    }

    @GuardedBy
    private boolean m() {
        RequestCoordinator r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.f(this) == true) goto L8;
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.e
    public boolean a() {
        Object r0 = this.b;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.d.a() == false) goto L7;
    L10:
        boolean r1 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r1;
    L7:
        if (this.c.a() == true) goto L10;
        r1 = false;
        goto L11
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e != RequestCoordinator.RequestState.SUCCESS) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void c(e r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.d) == false) goto L9;
        this.f = RequestCoordinator.RequestState.SUCCESS;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L9:
        this.e = RequestCoordinator.RequestState.SUCCESS;     // Catch: Throwable -> L17
        RequestCoordinator r4 = this.a;     // Catch: Throwable -> L17
        if (r4 == null) goto L13;
        r4.c(this);     // Catch: Throwable -> L17
    L13:
        if (this.f.isComplete() == true) goto L15;
        this.d.clear();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.g = false;     // Catch: Throwable -> L8
        RequestCoordinator.RequestState r1 = RequestCoordinator.RequestState.CLEARED;     // Catch: Throwable -> L8
        this.e = r1;     // Catch: Throwable -> L8
        this.f = r1;     // Catch: Throwable -> L8
        this.d.clear();     // Catch: Throwable -> L8
        this.c.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean d(e r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (l() == true) goto L7;
    L11:
        boolean r4 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r4;
    L7:
        if (r3.equals(this.c) == false) goto L11;
        if (a() == true) goto L11;
        r4 = true;
        goto L12
    }

    @Override // com.bumptech.glide.request.e
    public void e() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.g = true;     // Catch: Throwable -> L23
    L20:
        th = move-exception;
        this.g = false;     // Catch: Throwable -> L23
        throw th;     // Catch: Throwable -> L23
    L8:
        if (this.e == RequestCoordinator.RequestState.SUCCESS) goto L13;
        RequestCoordinator.RequestState r2 = this.f;     // Catch: Throwable -> L20
        RequestCoordinator.RequestState r3 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L20
        if (r2 == r3) goto L13;
        this.f = r3;     // Catch: Throwable -> L20
        this.d.e();     // Catch: Throwable -> L20
    L13:
        if (this.g == false) goto L17;
        RequestCoordinator.RequestState r4 = this.e;     // Catch: Throwable -> L20
        RequestCoordinator.RequestState r5 = RequestCoordinator.RequestState.RUNNING;     // Catch: Throwable -> L20
        if (r4 == r5) goto L17;
        this.e = r5;     // Catch: Throwable -> L20
        this.c.e();     // Catch: Throwable -> L20
    L17:
        this.g = false;     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean f(e r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (m() == true) goto L7;
    L11:
        boolean r4 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r4;
    L7:
        if (r3.equals(this.c) == false) goto L9;
    L10:
        r4 = true;
        goto L12
    L9:
        if (this.e == RequestCoordinator.RequestState.SUCCESS) goto L11;
        goto L10
    }

    @Override // com.bumptech.glide.request.e
    public boolean g() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e != RequestCoordinator.RequestState.CLEARED) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        Object r0 = this.b;
        monitor-enter(r0);
        RequestCoordinator r1 = this.a;     // Catch: Throwable -> L10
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
        if ((r4 instanceof k) == false) goto L20;
        k r5 = (k) r4;
        if (this.c != null) goto L10;
        if (r5.c == null) goto L12;
        return false;
    L12:
        if (this.d != null) goto L17;
        if (r5.d != null) goto L23;
    L18:
        return true;
    L23:
        return false;
    L17:
        if (this.d.h(r5.d) == true) goto L18;
        return false;
    L10:
        if (this.c.h(r5.c) == true) goto L12;
        return false;
    L20:
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void i(e r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.c) == true) goto L9;
        this.f = RequestCoordinator.RequestState.FAILED;     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L9:
        this.e = RequestCoordinator.RequestState.FAILED;     // Catch: Throwable -> L14
        RequestCoordinator r4 = this.a;     // Catch: Throwable -> L14
        if (r4 == null) goto L12;
        r4.i(this);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e != RequestCoordinator.RequestState.RUNNING) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean j(e r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (k() == true) goto L7;
    L11:
        boolean r4 = false;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r4;
    L7:
        if (r3.equals(this.c) == false) goto L11;
        if (this.e == RequestCoordinator.RequestState.PAUSED) goto L11;
        r4 = true;
        goto L12
    }

    public void n(e r1, e r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        Object r0 = this.b;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.f.isComplete() == true) goto L8;
        this.f = RequestCoordinator.RequestState.PAUSED;     // Catch: Throwable -> L12
        this.d.pause();     // Catch: Throwable -> L12
    L8:
        if (this.e.isComplete() == true) goto L10;
        this.e = RequestCoordinator.RequestState.PAUSED;     // Catch: Throwable -> L12
        this.c.pause();     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
    }
}
