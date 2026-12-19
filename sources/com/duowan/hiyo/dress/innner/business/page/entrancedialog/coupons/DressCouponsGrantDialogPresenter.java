package com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons;

import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.CouponItem;
import net.ihago.money.api.dressup.RecvCouponsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponsGrantDialogPresenter extends com.duowan.hiyo.dress.innner.business.page.entrancedialog.a {

    @Nullable
    private h d;

    @Nullable
    private DressCouponsGrantDialog e;

    public DressCouponsGrantDialogPresenter(@Nullable h r2, @NotNull MutualTaskQueue r3, @NotNull com.yy.hiyo.channel.cbase.guide.queue.d r4) {
        Intrinsics.checkNotNullParameter(r3, "taskQueue");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        super(r3, r4);
        this.d = r2;
    }

    public static final /* synthetic */ void e(DressCouponsGrantDialogPresenter r0, List r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ void f(DressCouponsGrantDialogPresenter r0, List r1) {
        r0.i(r1);
    }

    private final void g(List<CouponItem> r9) {
        if (r9.isEmpty() == false) goto L6;
        b();
        return;
    L6:
        com.duowan.hiyo.dress.innner.business.coupons.data.d.a.a((com.duowan.hiyo.dress.innner.business.coupons.data.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.data.d.class), r9, DressCouponState.VALID, new DressCouponsGrantDialogPresenter$handleReceiveCoupons$1(this), null, 8, null);
    }

    private final void h() {
        RecvCouponsReq r0 = new RecvCouponsReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.dressup.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.dressup.a) ((l) r2)).q(r0).a().a(new DressCouponsGrantDialogPresenter$reqCoupons$1(this)).a(new DressCouponsGrantDialogPresenter$reqCoupons$2(this));
    }

    private final void i(List<? extends DressCouponItem> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("showDialog dialog: ");
        if (this.e != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(", list: ");
        r0.append(r4.size());
        m.l("FTDressCouponsDialogP", r0.toString(), new Object[0]);
        if (this.e == null) goto L9;
        return;
    L9:
        if (r4.isEmpty() == true) goto L20;
        DressCouponsGrantDialog r2 = new DressCouponsGrantDialog(r4);
        this.e = r2;
        Intrinsics.e(r2);
        r2.l(new DressCouponsGrantDialogPresenter$showDialog$1(this));
        h r5 = this.d;
        if (r5 == null) goto L14;
        r5.A(this.e);
        Unit r6 = Unit.a;
    L15:
        if (r6 != null) goto L19;
        b();
        return;
    L19:
        return;
    L14:
        r6 = null;
        goto L15
    L20:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        h();
        return true;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
        a();
        if (this.e == null) goto L8;
        h r0 = this.d;
        if (r0 == null) goto L9;
        r0.a();
        return;
    L9:
        return;
    }
}
