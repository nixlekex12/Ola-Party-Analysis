package com.duowan.hiyo.dress.innner.business.page.service;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.base.bean.d;
import com.duowan.hiyo.dress.innner.business.page.DressPageHandle;
import com.duowan.hiyo.dress.innner.service.DressMallData;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.e;
import com.duowan.hiyo.dress.innner.service.o;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPageService implements c {

    @Nullable
    private DressPageHandle a;

    public DressPageService() {
    }

    public static final /* synthetic */ void n(DressPageService r0, DressPageHandle r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ DressPageHandle p(DressPageService r0) {
        return r0.a;
    }

    private final void q(DressPageHandle r4) {
        m.l("FTDressPageService", "destroyPageHandle page finish " + r4.G0(), new Object[0]);
        if (Intrinsics.c(r4, this.a) == false) goto L5;
        DownloadPauseManager.a.g(PauseStrategy.DRESS_MALL);
        this.a = null;
    L5:
        v.r().a(com.yy.appbase.a.d.W0);
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void Iv(@NotNull List<? extends MallBaseItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "items");
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.Iv(r2);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void S4(boolean r6) {
        d r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud();
        String r1 = r0.a().a();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = r0.a().b();
        if (r3 == null) goto L10;
        r2 = r3;
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L12;
    L14:
        Message r4 = Message.obtain();
        Bundle r5 = new Bundle();
        if (TextUtils.isEmpty(r2) == true) goto L18;
        r5.putString("gid", r2);
        r5.putString("gameId", r2);
    L18:
        if (TextUtils.isEmpty(r1) == true) goto L28;
        r5.putString("roomId", r1);
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L24;
        l r8 = (l) r7.U(l.class);
        if (r8 == null) goto L24;
        j r9 = r8.tm(r1);
    L25:
        if (r9 == null) goto L28;
        r5.putInt("plugin_type", r9.R2().yf().mode);
        r5.putBoolean("is_on_seat", r9.T2().W8());
    L24:
        r9 = null;
    L28:
        if (r6 == false) goto L30;
        int r10 = 1016;
    L31:
        r5.putInt("fromType", r10);
        r5.putInt("recharge_dialog_act_type", 2);
        r5.putBoolean("crystal_tab", true);
        r4.setData(r5);
        r4.what = com.yy.appbase.a.a;
        v.r().v(r4);
        return;
    L30:
        r10 = 1015;
        goto L31
    L12:
        if (TextUtils.isEmpty(r2) == false) goto L14;
        m.l("FTDressPageService", "showRecharge cid/gid is empty!", new Object[0]);
        goto L14
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void Y4() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.Y4();
        return;
    }

    public final boolean Yc() {
        DressPageHandle r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.K0();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void b() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void c(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void d() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e1(@Nullable DressCustomizationOperationInfo r2) {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.e1(r2);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void f() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void gn() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.gn();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void h(@NotNull Function2<? super Boolean, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.h(r2);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void i() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void kG() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.kG();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void l() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void nc(@NotNull List<CommodityItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (Yc() == false) goto L8;
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L9;
        r0.nc(r2);
        return;
    L9:
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void oH(@NotNull DressUpListInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.k1(r2.getGender());
        return;
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.dresspage.c rd(@NotNull com.duowan.hiyo.dress.base.dresspage.a r7, @NotNull com.duowan.hiyo.dress.base.dresspage.b r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r8, "appHandle");
        Object[] r0 = new Object[2];
        r0[0] = r7;
        DressPageHandle r2 = this.a;
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.hashCode());
    L6:
        r0[1] = r3;
        m.l("FTDressPageService", "createDressPageHandle %s, dressPageHandle: %d", r0);
        DressPageHandle r1 = this.a;
        if (r1 == null) goto L20;
        if (r1 == null) goto L12;
        com.duowan.hiyo.dress.base.dresspage.a r4 = r1.G0();
        if (r4 == null) goto L12;
        String r5 = r4.b();
    L14:
        if (Intrinsics.c(r5, r7.b()) == false) goto L20;
        String r6 = "why last no finish and create again, " + r7;
        m.d("FTDressPageService", r6, new Object[0]);
        if (g.f == false) goto L20;
        throw new IllegalStateException(r6);
    L12:
        r5 = null;
    L20:
        DressPageHandle r9 = this.a;
        if (r9 == null) goto L23;
        m.l("FTDressPageService", "createDressPageHandle close last " + r9.G0(), new Object[0]);
        r9.onDestroy();
        q(r9);
    L23:
        DownloadPauseManager.a.b(PauseStrategy.DRESS_MALL);
        this.a = new DressPageHandle(r7, r8, new DressPageService$createDressPageHandle$2(this));
        ((o) ServiceManagerProxy.getService(o.class)).cm(null);
        DressPageHandle r10 = this.a;
        Intrinsics.e(r10);
        return r10;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void reset() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.reset();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void rollback() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.rollback();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public boolean s0(@NotNull com.duowan.hiyo.dress.base.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, "params");
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.c1(r4);
    L6:
        return false;
    L5:
        m.d("FTDressPageService", "scrollToDressMallTab dressPageHandle is null", new Object[0]);
        goto L6
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void td(@NotNull final List<e> r8) {
        Intrinsics.checkNotNullParameter(r8, "list");
        final LinkedHashSet r1 = new LinkedHashSet();
        DressMallData r2 = ((o) ServiceManagerProxy.getService(o.class)).M().dressMallOf(com.yy.appbase.account.b.n());
        Iterator<T> r3 = r8.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        int r4 = ((e) r3.next()).a().getIdKey().a();
        if (r2.mallData(r4).getMallTabs().isEmpty() == false) goto L4;
        r1.add(Integer.valueOf(r4));
        goto L4
    L9:
        if ((!r1.isEmpty()) == false) goto L14;
        Iterator r5 = r1.iterator();
    L12:
        if (r5.hasNext() == false) goto L25;
        ((o) ServiceManagerProxy.getService(o.class)).mf(((Number) r5.next()).intValue(), false, new DressPageService$wearList$2$1(r1, this, r8));
        goto L12
    L25:
        return;
    L14:
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L24;
        r0.td(r8);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void wg(@Nullable final com.yy.appbase.callback.b<UserInfoKS> r4) {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L5;
        r0.b1(new DressPageService$save$1(r4, this));
        return;
    L5:
        if (r4 == null) goto L9;
        r4.W8(-1, "dressPageHandle == null.", new Object[0]);
        return;
    }

    public final void y0() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.y0();
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.c
    public void yu() {
        DressPageHandle r0 = this.a;
        if (r0 == null) goto L6;
        r0.yu();
        return;
    }
}
