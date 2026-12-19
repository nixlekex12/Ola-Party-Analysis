package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class y0 implements com.yy.hiyo.bbs.base.service.i, com.yy.framework.core.t {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ y0 a;

        public a(y0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this.a);
        }
    }

    public y0() {
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    public static /* synthetic */ void b(com.yy.appbase.service.home.a r0) {
        c(r0);
    }

    private static final void c(com.yy.appbase.service.home.a r0) {
        m1.a.c();
    }

    @Override // com.yy.hiyo.bbs.base.service.i
    public void Ry(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L6;
        r4.d(com.yy.appbase.service.home.a.class, new x0());
        return;
    }

    public void Xq() {
        w0.a.f();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.r) goto L6;
        Xq();
        return;
    }
}
