package com.yy.mediaservice;

import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class h implements v {

    @NotNull
    private final CopyOnWriteArrayList<x0> a;

    @NotNull
    private Status b;

    public h() {
        this.a = new CopyOnWriteArrayList();
        this.b = Status.STATUS_NONE;
    }

    public void b(@NotNull x0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.add(r2);
    }

    @NotNull
    protected final Status c() {
        return this.b;
    }

    @NotNull
    public Status d() {
        return this.b;
    }

    @NotNull
    public abstract StreamType e();

    protected final void f() {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((x0) r0.next()).a(this.b, e());
        goto L4
    }

    protected final void g(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "added");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((x0) r0.next()).b(r4, e());
        goto L4
    }

    protected final void h(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "removed");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((x0) r0.next()).c(r4, e());
        goto L4
    }

    public void i(@NotNull x0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.remove(r2);
    }

    protected final void j(@NotNull Status r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public void k() {
        this.a.clear();
        Status r0 = this.b;
        Status r1 = Status.STATUS_STOP;
        if (r0 == r1) goto L6;
        this.b = r1;
        f();
        return;
    }
}
