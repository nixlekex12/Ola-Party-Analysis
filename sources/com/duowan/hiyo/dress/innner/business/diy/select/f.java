package com.duowan.hiyo.dress.innner.business.diy.select;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f extends k implements com.duowan.hiyo.dress.innner.business.diy.callback.d {

    @Nullable
    private DiySelectWindow a;

    @Nullable
    private com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> b;

    public f(@Nullable m r1) {
        super(r1);
    }

    private final void checkHideNavBar() {
        AbstractWindow r0 = this.mWindowMgr.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.equals(r0.getName(), "ChannelWindow") == false) goto L11;
        DiySelectWindow r1 = this.a;
        if (r1 == null) goto L12;
        r1.checkHideNavBar(r0.isNeedHideNavigationBar());
        return;
    L12:
        return;
    }

    private final void tO() {
        if (this.a != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        DiySelectWindow r0 = new DiySelectWindow(r1, this);
        this.a = r0;
        this.mWindowMgr.r(r0, false);
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).Ly(false);
        checkHideNavBar();
    L5:
        DiySelectWindow r2 = this.a;
        if (r2 == null) goto L8;
        r2.cb();
    L8:
        com.duowan.hiyo.dress.innner.business.hiido.a.a.o();
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.d
    public void gx(@NotNull CommodityItem r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.duowan.hiyo.dress.innner.business.hiido.a.a.m(String.valueOf(r4.getIdKey().b()));
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().setSelectCommodityItem(r4);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.appbase.callback.b) == false) goto L11;
        com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> r6 = (com.yy.appbase.callback.b) r5;
    L12:
        this.b = r6;
        tO();
        return;
    L11:
        r6 = null;
        goto L12
    L14:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.X) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.d
    public void onHidden() {
        this.mWindowMgr.p(false, this.a);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.a = null;
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().setSelectCommodityItem(null);
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.d
    public void z() {
        com.duowan.hiyo.dress.innner.business.hiido.a.a.n();
        CommodityItem r0 = ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getSelectCommodityItem();
        if (r0 == null) goto L11;
        com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> r1 = this.b;
        if (r1 == null) goto L8;
        if (r1 == null) goto L9;
        r1.O1(r0.getIdKey(), new Object[0]);
    L9:
        this.mWindowMgr.p(false, this.a);
        return;
    L8:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "game/openDiyPanel?&commodity_type=" + r0.getIdKey().a() + "&commodity_id=" + r0.getIdKey().b());
        goto L9
    }
}
