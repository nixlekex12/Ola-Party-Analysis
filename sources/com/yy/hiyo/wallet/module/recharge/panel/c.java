package com.yy.hiyo.wallet.module.recharge.panel;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.toast.GlobalLayoutToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends k implements a, com.yy.hiyo.wallet.base.revenue.pay.c {

    @Nullable
    private RechargeWebWindow a;

    @Nullable
    private Point b;

    @Nullable
    private IComGameCallAppCallBack c;
    private int d;

    @NotNull
    private String f;
    private int g;
    private boolean h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    public c(@Nullable m r2) {
        super(r2);
        this.f = "";
        this.i = "";
        this.j = "";
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        com.yy.hiyo.wallet.base.m r4 = (com.yy.hiyo.wallet.base.m) r3.U(com.yy.hiyo.wallet.base.m.class);
        if (r4 == null) goto L9;
        r4.fa(this);
        return;
    L9:
        return;
    }

    private final void checkHideNavBar() {
        AbstractWindow r0 = this.mWindowMgr.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.equals(r0.getName(), "ChannelWindow") == false) goto L11;
        RechargeWebWindow r1 = this.a;
        if (r1 == null) goto L12;
        r1.checkHideNavBar(r0.isNeedHideNavigationBar());
        return;
    L12:
        return;
    }

    private final String tO(String r5) {
        HashMap r0 = new HashMap(3);
        r0.put("source", "2");
        r0.put(RemoteMessageConst.FROM, "" + this.d);
        r0.put("pid", this.j);
        r0.put("packagename", "com.live.party");
        if (p1.E(this.i) == true) goto L6;
        r0.put("actId", this.i);
    L6:
        if (this.g <= 0) goto L8;
        r0.put("plugin", "" + this.g);
        r0.put("inSeat", "" + this.h);
        r0.put("roomGid", this.f);
    L8:
        String r6 = t1.b(r5, r0);
        Intrinsics.checkNotNullExpressionValue(r6, "addParams(url, param)");
        return r6;
    }

    private final void uO() {
        GlobalLayoutToastUtils.a.b(x0.k(R.string.short_tips_recharge_success), 5000);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.panel.a
    @NotNull
    public String getUri() {
        String r0 = d1.p("key_crystal_url" + com.yy.appbase.account.b.n(), "");
        Intrinsics.checkNotNullExpressionValue(r0, "crystalUrl");
        return tO(r0);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        boolean r0 = true;
        if (r7 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L27;
        Bundle r1 = r7.getData();
        this.d = 1007;
        String r3 = r1.getString("gid", "");
        Intrinsics.checkNotNullExpressionValue(r3, "bundle.getString(PayConstant.Key.gid, \"\")");
        this.f = r3;
        this.g = r1.getInt("plugin_type");
        this.h = r1.getBoolean("is_on_seat");
        String r4 = r1.getString("actId", "");
        Intrinsics.checkNotNullExpressionValue(r4, "bundle.getString(PayConstant.Key.actId, \"\")");
        this.i = r4;
        Object r5 = r7.getData().get("point_x");
        IComGameCallAppCallBack r6 = null;
        if ((r5 instanceof Integer) == false) goto L12;
        Integer r8 = (Integer) r5;
    L13:
        if (r8 == null) goto L15;
        int r9 = r8.intValue();
    L16:
        Object r10 = r7.getData().get("point_y");
        if ((r10 instanceof Integer) == false) goto L19;
        Integer r11 = (Integer) r10;
    L20:
        if (r11 == null) goto L22;
        int r12 = r11.intValue();
    L23:
        this.b = new Point(r9, r12);
        Object r13 = r7.obj;
        if ((r13 instanceof IComGameCallAppCallBack) == false) goto L26;
        r6 = (IComGameCallAppCallBack) r13;
    L26:
        this.c = r6;
        Context r14 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r14, "mContext");
        this.a = new RechargeWebWindow(r14, this, this);
        checkHideNavBar();
        this.mWindowMgr.r(this.a, false);
        return;
    L22:
        r12 = 0;
        goto L23
    L19:
        r11 = null;
        goto L20
    L15:
        r9 = 0;
        goto L16
    L12:
        r8 = null;
        goto L13
    L27:
        if (r7 != null) goto L29;
    L31:
        r0 = false;
    L32:
        if (r0 == false) goto L36;
        y1();
        return;
    L36:
        return;
    L29:
        if (r7.what != com.yy.appbase.a.d) goto L31;
    L5:
        if (r7.what != com.yy.appbase.a.c) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.wallet.base.revenue.pay.c
    public void mM(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
        uO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r4, @Nullable KeyEvent r5) {
        if (AbstractWindow.isHaveKeyDownEvent() == false) goto L24;
        RechargeWebWindow r0 = this.a;
        boolean r1 = false;
        if (r0 != null) goto L7;
    L9:
        boolean r2 = false;
    L10:
        if (r2 == false) goto L13;
        return true;
    L13:
        if (r4 != 4) goto L24;
        if (r5 != null) goto L16;
    L18:
        if (r1 == false) goto L24;
        if (r5.getAction() != 1) goto L24;
        y1();
        return true;
    L16:
        if (r5.getRepeatCount() != 0) goto L18;
        r1 = true;
        goto L18
    L7:
        if (r0.uc(r4, r5) != true) goto L9;
        r2 = true;
    L24:
        return super.onWindowKeyEvent(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.panel.a
    public void y1() {
        RechargeWebWindow r0 = this.a;
        if (r0 == null) goto L8;
        this.mWindowMgr.p(false, r0);
        IComGameCallAppCallBack r3 = this.c;
        if (r3 == null) goto L9;
        IComGameCallAppCallBack.DefaultImpls.notifyGame$default(r3, "", AppNotifyGameDefine.NotifyRechargeWindowClose, 0, 4, null);
        return;
    L9:
        return;
    }
}
