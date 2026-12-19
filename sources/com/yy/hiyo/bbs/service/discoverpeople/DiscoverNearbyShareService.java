package com.yy.hiyo.bbs.service.discoverpeople;

import androidx.annotation.MainThread;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverNearbyShareModuleData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.base.srv.strategy.GetSharedUsersReq;
import net.ihago.base.srv.strategy.GetSharedUsersRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class DiscoverNearbyShareService implements com.yy.hiyo.bbs.base.service.e {

    @NotNull
    private final DiscoverNearbyShareModuleData a;

    @NotNull
    private final a b;

    public DiscoverNearbyShareService() {
        this.a = new DiscoverNearbyShareModuleData();
        this.b = new a();
    }

    public static /* synthetic */ void b(DiscoverNearbyShareService r0, List r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(Function0 r0, Throwable r1) {
        n(r0, r1);
    }

    public static /* synthetic */ List d(DiscoverNearbyShareService r0, GetSharedUsersRes r1) {
        return h(r0, r1);
    }

    public static /* synthetic */ void e(Function1 r0, List r1) {
        l(r0, r1);
    }

    private static final List h(DiscoverNearbyShareService r1, GetSharedUsersRes r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r3 = r1.b;
        Intrinsics.checkNotNullExpressionValue(r2, "shareUserRes");
        return r3.e(r2);
    }

    private static final void i(DiscoverNearbyShareService r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f().getNearbyShareList().d(r2);
    }

    private static final void l(Function1 r1, List r2) {
        if (r1 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue(r2, "discoverUsers");
        r1.invoke(r2);
        return;
    }

    private static final void n(Function0 r0, Throwable r1) {
        if (r0 == null) goto L5;
        r0.invoke();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.e
    @MainThread
    public void Rh(@MainThread @Nullable final Function1<? super List<Object>, Unit> r7, @MainThread @Nullable final Function0<Unit> r8) {
        GetSharedUsersReq.Builder r0 = new GetSharedUsersReq.Builder().user_type(Integer.valueOf(EDiscoverType.DiscoverNearby.getValue()));
        com.yy.location.e r2 = com.yy.location.d.f(true);
        float r3 = 0.0f;
        if (r2 == null) goto L5;
        float r4 = (float) r2.e();
    L6:
        GetSharedUsersReq.Builder r1 = r0.lat(Float.valueOf(r4));
        com.yy.location.e r5 = com.yy.location.d.f(true);
        if (r5 == null) goto L9;
        r3 = (float) r5.f();
    L9:
        com.yy.base.taskexecutor.job.a r6 = com.yy.base.taskexecutor.job.a.e(r1.lng(Float.valueOf(r3)).build());
        Intrinsics.checkNotNullExpressionValue(r6, "just(\n            GetSha…       .build()\n        )");
        com.yy.base.taskexecutor.job.d.c(r6, DiscoverNearbyShareService$refresh$1.INSTANCE).j().f(new b(this)).i().c(new c(this)).h(new d(r7), new e(r8));
        return;
    L5:
        r4 = 0.0f;
        goto L6
    }

    @NotNull
    public DiscoverNearbyShareModuleData f() {
        return this.a;
    }
}
