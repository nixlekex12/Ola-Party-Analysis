package com.duowan.hiyo.dress.innner.service.mount;

import android.content.Context;
import com.duowan.hiyo.dress.innner.business.hiido.e;
import com.duowan.hiyo.dress.innner.business.page.dialog.ReplaceMountSureDialog;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.account.b;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.inshow.GetWearingInshowReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressMountDataService implements a {

    @NotNull
    private final m a;

    @Nullable
    private h b;

    public DressMountDataService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
    }

    public static final /* synthetic */ h b(DressMountDataService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void c(DressMountDataService r0, h r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void d(DressMountDataService r0, Function1 r1) {
        r0.f(r1);
    }

    private final void e(long r2, final Function1<? super Integer, Unit> r4) {
        GetWearingInshowReq r3 = new GetWearingInshowReq.Builder().uid(Long.valueOf(r2)).build();
        net.ihago.money.api.inshow.a r5 = (net.ihago.money.api.inshow.a) p0.a.a(net.ihago.money.api.inshow.a.class);
        Intrinsics.checkNotNullExpressionValue(r3, HiAnalyticsConstant.Direction.REQUEST);
        r5.a(r3).a().a(new DressMountDataService$get2DInShow$1(r4)).a(new DressMountDataService$get2DInShow$2(r4));
    }

    private final void f(final Function1<? super Boolean, Unit> r4) {
        h r0 = this.b;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        return;
    L11:
        if (this.b != null) goto L13;
        this.b = new h(this.a.getContext());
    L13:
        Context r2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "env.context");
        ReplaceMountSureDialog r3 = new ReplaceMountSureDialog(r2);
        r3.d(new DressMountDataService$showSureDialog$dialog$1$1(this, r4));
        h r5 = this.b;
        Intrinsics.e(r5);
        r5.x(r3);
        e.a.x0();
        return;
    L5:
        if (r0.m() != true) goto L7;
        goto L7
    }

    @Override // com.duowan.hiyo.dress.innner.service.mount.a
    public void eC(@NotNull final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        e(b.n(), new DressMountDataService$check2DInShow$1(r4, this));
    }
}
