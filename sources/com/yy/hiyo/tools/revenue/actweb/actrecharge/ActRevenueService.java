package com.yy.hiyo.tools.revenue.actweb.actrecharge;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.d;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.bean.ActRevenueData;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ActRevenueService implements com.yy.hiyo.wallet.base.b, t {

    @NotNull
    private static final a d = null;
    private long a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final j c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.pay.callback.a<List<? extends CouponBean>> {
        final /* synthetic */ ActRevenueService a;

        b(ActRevenueService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(List<? extends CouponBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<? extends CouponBean> r1) {
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, @Nullable String r4) {
            ActRevenueService.c(this.a, 0);
        }
    }

    static {
        d = new a(null);
    }

    public ActRevenueService() {
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r0;
        z.i().p(e.s, this);
        z.i().p(e.r, this);
        r0.d(((m) ServiceManagerProxy.getService(m.class)).Sf());
        this.c = k.b(ActRevenueService$moduleData$2.INSTANCE);
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0, ActRevenueService r1, ActivityActionList r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void c(ActRevenueService r0, long r1) {
        r0.a = r1;
    }

    private static final void e(com.yy.base.callback.a r1, ActRevenueService r2, ActivityActionList r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L5;
        r1.onResponse(r3);
    L5:
        ActRevenueData r4 = r2.d();
        if (r3 == null) goto L8;
        List<ActivityAction> r5 = r3.list;
    L9:
        r4.setActWebData(r2.f(r5));
        return;
    L8:
        r5 = null;
        goto L9
    }

    private final List<com.yy.hiyo.wallet.base.bean.c> f(List<? extends ActivityAction> r10) {
        ArrayList r0 = new ArrayList();
        if (r10 == null) goto L18;
        Iterator<? extends ActivityAction> r11 = r10.iterator();
    L6:
        if (r11.hasNext() == false) goto L18;
        ActivityAction r1 = r11.next();
        if (TextUtils.isEmpty(r1.tabIcon) == true) goto L12;
        String r2 = r1.tabIcon;
    L10:
        String r8 = r2;
        int r4 = r1.originType;
        String r5 = r1.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r5, "activityAction.linkUrl");
        ActivityAction.LinkShowType r6 = r1.linkType;
        Intrinsics.checkNotNullExpressionValue(r6, "activityAction.linkType");
        Boolean r3 = r1.disableTab;
        Intrinsics.checkNotNullExpressionValue(r3, "activityAction.disableTab");
        com.yy.hiyo.channel.cbase.tools.actweb.data.a r7 = new com.yy.hiyo.channel.cbase.tools.actweb.data.a(r4, r5, r6, r3.booleanValue(), r8);
        String r9 = r1.title;
        Intrinsics.checkNotNullExpressionValue(r9, "activityAction.title");
        r7.h(r9);
        r0.add(r7);
        goto L6
    L12:
        if (r1.pictureType == ActivityAction.PictureType.IMAGE) goto L14;
    L16:
        r2 = r1.lowEndUrl;
        goto L10
    L14:
        if (TextUtils.isEmpty(r1.iconUrl) == true) goto L16;
        r2 = r1.iconUrl;
    L18:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.b
    public void LF() {
        if (tj() == false) goto L6;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r0 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        v.r().e(d.z, r0);
        return;
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return d();
    }

    @Override // com.yy.hiyo.wallet.base.b
    public void O1(@Nullable String r2, @Nullable com.yy.hiyo.wallet.base.action.c r3, @Nullable com.yy.base.callback.a<GiftPanelAction> r4, boolean r5) {
        if (tj() == false) goto L5;
        com.yy.hiyo.wallet.base.b.a.a(this, false, 1, null);
        return;
    L5:
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).O1(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.b
    public void PC(@Nullable String r4, @Nullable com.yy.hiyo.wallet.base.action.c r5, @Nullable final com.yy.base.callback.a<ActivityActionList> r6) {
        boolean r1 = tj();
        com.yy.hiyo.wallet.base.e r0 = (com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class);
        if (r1 == false) goto L5;
        r0.Ob(r4, r5, 43, new com.yy.hiyo.tools.revenue.actweb.actrecharge.a(r6, this));
        return;
    L5:
        r0.Ob(r4, r5, 4, r6);
    }

    @NotNull
    public ActRevenueData d() {
        return (ActRevenueData) this.c.getValue();
    }

    @Override // com.yy.hiyo.wallet.base.b
    public void gD(@NotNull ActivityAction r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (tj() == false) goto L5;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r0 = new com.yy.hiyo.channel.cbase.tools.actweb.data.b();
        r0.c(String.valueOf(r3.originType));
        String r4 = r3.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r4, "data.linkUrl");
        r0.d(r4);
        v.r().e(d.z, r0);
        return;
    L5:
        com.yy.hiyo.wallet.base.action.a.a().b(r3);
    }

    @Override // com.yy.hiyo.wallet.base.b
    public void md(boolean r19) {
        long r3 = System.currentTimeMillis();
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.l("ActRevenueService", "reqData return login isRefresh " + com.yy.appbase.account.b.n(), new Object[0]);
        return;
    L6:
        List<CouponBean> r5 = ((m) ServiceManagerProxy.getService(m.class)).Sf().getCouponList();
        boolean r6 = true;
        if (r5 == null) goto L21;
        ArrayList r11 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L10:
        if (r7.hasNext() == false) goto L23;
        Object r12 = r7.next();
        CouponBean r13 = (CouponBean) r12;
        if (r13.couponType != 3) goto L18;
        long r14 = r13.validEndTime;
        if (r14 <= 0) goto L18;
        if (r14 > com.yy.hiyo.im.base.t.a()) goto L18;
        boolean r15 = true;
    L19:
        if (r15 == false) goto L10;
        r11.add(r12);
    L18:
        r15 = false;
    L23:
        if (g.f == false) goto L25;
        long r8 = 300000;
    L27:
        if ((r3 - this.a) > r8) goto L36;
        if (r11 != null) goto L30;
    L33:
        boolean r9 = true;
    L34:
        if (r9 == false) goto L36;
        if (r19 == true) goto L36;
        return;
    L30:
        if (r11.isEmpty() == true) goto L33;
        r9 = false;
    L36:
        StringBuilder r10 = new StringBuilder();
        r10.append("reqCoupData cur ");
        r10.append(r3);
        r10.append(" isNullOrEmpty ");
        if (r11 != null) goto L39;
    L42:
        r10.append(r6);
        r10.append(" force ");
        r10.append(r19);
        com.yy.base.logger.m.l("ActRevenueService", r10.toString(), new Object[0]);
        this.a = r3;
        ((m) ServiceManagerProxy.getService(m.class)).Yo(false, new b(this));
        return;
    L39:
        if (r11.isEmpty() == true) goto L42;
        r6 = false;
        goto L42
    L25:
        r8 = 600000;
        goto L27
    L21:
        r11 = null;
        goto L23
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L15;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L15;
        return;
    L11:
        if (r5.a != e.s) goto L13;
    L15:
        d().reset();
        this.a = 0;
        return;
    L5:
        if (r5.a != e.r) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.wallet.base.b
    public boolean tj() {
        ABConfig<i> r0 = com.yy.appbase.abtest.newab.d.s0;
        if (r0.matchD() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }
}
