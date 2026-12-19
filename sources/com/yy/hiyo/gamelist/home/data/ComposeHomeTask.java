package com.yy.hiyo.gamelist.home.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ComposeHomeTask implements com.yy.framework.core.t {

    @NotNull
    private final d0<Boolean> a;

    @NotNull
    private final d0<u> b;

    @NotNull
    private final b<u> c;

    @NotNull
    private final d0<u> d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ComposeHomeTask a;

        public a(ComposeHomeTask r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ComposeHomeTask.e(this.a) == false) goto L5;
            ComposeHomeTask.b(this.a).f(Boolean.TRUE);
            return;
        L5:
            ComposeHomeTask.a(this.a);
        }
    }

    public ComposeHomeTask() {
        d0<Boolean> r0 = new d0();
        this.a = r0;
        d0<u> r1 = new d0();
        this.b = r1;
        b<u> r2 = new b();
        this.c = r2;
        this.d = r2;
        r2.g(r0, new AnonymousClass1(this));
        r2.g(r1, new AnonymousClass2(this));
        if (h() == false) goto L5;
        r0.f(Boolean.TRUE);
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    public static final /* synthetic */ void a(ComposeHomeTask r0) {
        r0.f();
    }

    public static final /* synthetic */ d0 b(ComposeHomeTask r0) {
        return r0.a;
    }

    public static final /* synthetic */ b c(ComposeHomeTask r0) {
        return r0.c;
    }

    public static final /* synthetic */ d0 d(ComposeHomeTask r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean e(ComposeHomeTask r0) {
        return r0.h();
    }

    private final void f() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.g, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
    }

    private final boolean h() {
        if (com.yy.base.env.l.P == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.base.g.o == true) goto L8;
        return false;
    }

    @NotNull
    public final d0<u> g() {
        return this.d;
    }

    public final void i(@Nullable u r2) {
        this.b.f(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        int r5 = r4.a;
        boolean r1 = false;
        if (r5 != com.yy.framework.core.e.g) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
    L10:
        boolean r2 = true;
    L15:
        if (r2 == false) goto L18;
    L16:
        boolean r3 = true;
    L21:
        if (r3 == false) goto L24;
    L22:
        r1 = true;
    L26:
        if (r1 == true) goto L28;
        return;
    L28:
        if (com.yy.appbase.extension.a.a(this.a.a()) == true) goto L32;
        this.a.f(Boolean.TRUE);
        return;
    L32:
        return;
    L24:
        if (r5 != com.yy.framework.core.e.j) goto L26;
    L18:
        if (r5 == com.yy.framework.core.e.i) goto L16;
        r3 = false;
        goto L21
    L12:
        if (r5 == com.yy.framework.core.a0.w) goto L10;
        r2 = false;
        goto L15
    L6:
        if (r5 == com.yy.framework.core.e.h) goto L4;
        r0 = false;
        goto L9
    }
}
