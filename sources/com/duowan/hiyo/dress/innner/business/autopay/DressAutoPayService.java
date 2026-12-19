package com.duowan.hiyo.dress.innner.business.autopay;

import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualmall.resource.b;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.renew.MgrCloseRenewReq;
import net.ihago.money.api.renew.MgrGetRenewReq;
import net.ihago.money.api.renew.MgrOpenRenewReq;
import net.ihago.money.api.renew.MgrRenew;
import net.ihago.money.api.renew.MgrRenewInfo;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressAutoPayService implements a {

    @NotNull
    private final m a;

    @NotNull
    private final net.ihago.money.api.renew.a b;

    public DressAutoPayService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        p0.a r3 = p0.a;
        Object r4 = net.ihago.money.api.renew.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        this.b = (net.ihago.money.api.renew.a) ((l) r4);
    }

    public static final /* synthetic */ void b(DressAutoPayService r0, List r1, Function1 r2) {
        r0.d(r1, r2);
    }

    private final void c(List<MgrRenew> r9, final Function1<? super List<CommodityItem>, Unit> r10) {
        b r0 = (b) ServiceManagerProxy.getService(b.class);
        ArrayList r1 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L12;
        List<MgrRenewInfo> r2 = ((MgrRenew) r11.next()).renew_infos;
        Intrinsics.checkNotNullExpressionValue(r2, "it.renew_infos");
        ArrayList r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L7:
        if (r4.hasNext() == false) goto L10;
        MgrRenewInfo r5 = (MgrRenewInfo) r4.next();
        r3.add(new c(r5.reward.reward_id.intValue(), r5.reward.reward_type.getValue()));
        goto L7
    L10:
        if (r3.isEmpty() == true) goto L4;
        r1.addAll(r3);
        goto L4
    L12:
        r0.GM(r1, false, new DressAutoPayService$obtainCommodityInfo$2(r10), new DressAutoPayService$obtainCommodityInfo$3(r10));
    }

    private final void d(final List<MgrRenew> r2, final Function1<? super List<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a>, Unit> r3) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        r3.invoke(r.m());
        return;
    L11:
        c(r2, new DressAutoPayService$obtainRenews$1(r2, r3));
        return;
    L4:
        if (r2.isEmpty() == true) goto L7;
        r0 = false;
        goto L8
    }

    @Override // com.duowan.hiyo.dress.innner.business.autopay.a
    public void aj(@NotNull final Reward r4, @NotNull final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "reward");
        Intrinsics.checkNotNullParameter(r5, "callback");
        MgrOpenRenewReq r0 = new MgrOpenRenewReq.Builder().reward(r4).build();
        net.ihago.money.api.renew.a r1 = this.b;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).a().a(new DressAutoPayService$openMgrRenew$1(r5, r4)).a(new DressAutoPayService$openMgrRenew$2(r5));
    }

    @Override // com.duowan.hiyo.dress.innner.business.autopay.a
    public void le(@NotNull final Function1<? super List<com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        MgrGetRenewReq r0 = new MgrGetRenewReq.Builder().build();
        net.ihago.money.api.renew.a r1 = this.b;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.b(r0).a().a(new DressAutoPayService$reqMgrGetRenew$1(this, r4)).a(new DressAutoPayService$reqMgrGetRenew$2(this, r4));
    }

    @Override // com.duowan.hiyo.dress.innner.business.autopay.a
    public void nN(@NotNull final Reward r4, @NotNull final Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "reward");
        Intrinsics.checkNotNullParameter(r5, "callback");
        MgrCloseRenewReq r0 = new MgrCloseRenewReq.Builder().reward(r4).build();
        net.ihago.money.api.renew.a r1 = this.b;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new DressAutoPayService$closeMgrRenew$1(r5, r4)).a(new DressAutoPayService$closeMgrRenew$2(r5));
    }
}
