package com.duowan.hiyo.dress.innner.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public abstract class a implements n, t {
    private boolean a;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.service.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC0279a implements Runnable {
        final /* synthetic */ a a;

        public RunnableC0279a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(com.yy.framework.core.e.q, this.a);
        }
    }

    public a() {
        u.X(new RunnableC0279a(this), 100);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.q) goto L6;
        b(com.yy.appbase.account.b.n(), this.a);
        return;
    L6:
        if (r4 != com.yy.framework.core.e.r) goto L10;
        this.a = true;
        return;
    }
}
