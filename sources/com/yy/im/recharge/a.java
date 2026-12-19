package com.yy.im.recharge;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.v;
import com.yy.hiyo.wallet.base.m;
import com.yy.im.chatim.OfficialModule;
import com.yy.im.module.room.data.OfficialGamePushInfo;
import com.yy.im.module.room.i;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends l implements com.yy.im.module.room.callback.c {
    private long a;

    @Nullable
    private RechargeAccountWindow b;

    @Nullable
    private OfficialModule c;

    @Nullable
    private com.yy.im.recharge.base.c d;

    @Nullable
    private com.yy.im.recharge.tab.c f;

    @Nullable
    private com.yy.im.recharge.paylevel.b g;

    /* JADX INFO: renamed from: com.yy.im.recharge.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2631a implements Runnable {
        final /* synthetic */ ImMessageDBBean a;

        public RunnableC2631a(ImMessageDBBean r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((m) ServiceManagerProxy.getService(m.class)).f1(this.a.getOrderId(), null);
        }
    }

    @SourceDebugExtension
    public static final class b implements j.l<ImMessageDBBean> {
        final /* synthetic */ i a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;
        final /* synthetic */ j d;

        b(i r1, String r2, a r3, j r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void b(List r0, j r1) {
            c(r0, r1);
        }

        private static final void c(List r1, j r2) {
            Intrinsics.checkNotNullParameter(r1, "$itemsNeedUpdateDb");
            if (r1.size() <= 0) goto L6;
            r2.V(r1, true);
            return;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<ImMessageDBBean> r8) {
            ArrayList r0 = new ArrayList();
            if (r8 != null) goto L5;
        L29:
            this.a.r8(r0);
            return;
        L5:
            if (r8.size() <= 0) goto L29;
            ArrayList<ImMessageDBBean> r9 = ((com.yy.hiyo.im.session.base.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.c.class)).hq(r8);
            boolean r1 = false;
            final ArrayList r2 = new ArrayList();
            Iterator<ImMessageDBBean> r10 = r9.iterator();
        L9:
            if (r10.hasNext() == false) goto L28;
            ImMessageDBBean r3 = r10.next();
            Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
            boolean r5 = true;
            if (r3.isRead() == true) goto L14;
            r3.setRead(true);
            r1 = true;
        L14:
            if (r3.getSessionId() != null) goto L16;
        L25:
            if (r1 == false) goto L27;
            r2.add(r3);
        L27:
            a.tO(this.c, r3);
            goto L9
        L16:
            if (Intrinsics.c(r3.getSessionId(), this.b) == false) goto L25;
            if (r3.getStatus() != 2) goto L20;
            r3.setStatus(1);
        L22:
            if (r3.getMsgType() != 20) goto L24;
            r3.setExtObj((OfficialGamePushInfo) com.yy.base.utils.json.a.j(r3.getReserve3(), OfficialGamePushInfo.class));
        L24:
            r0.add(new com.yy.im.model.a(r3));
            r1 = r5;
            goto L25
        L20:
            r5 = r1;
            goto L22
        L28:
            final j r11 = this.d;
            u.q(new com.yy.im.recharge.b(r2, r11));
            Collections.sort(r0, com.yy.im.model.a.d());
            goto L29
        }
    }

    public a(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        z.i().p(com.yy.im.msg.b.F, this);
        z.i().p(q.r, this);
        z.i().p(q.f, this);
    }

    private final void initPresenter() {
        if (this.d != null) goto L5;
        this.d = new com.yy.im.recharge.base.c();
    L5:
        RechargeAccountWindow r0 = this.b;
        YYPlaceHolderView r1 = null;
        if (r0 == null) goto L8;
        RechargeAccountPage r2 = r0.getPager();
    L9:
        if (r2 == null) goto L25;
        com.yy.im.recharge.base.c r3 = this.d;
        if (r3 == null) goto L26;
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        RechargeAccountWindow r5 = this.b;
        if (r5 == null) goto L17;
        RechargeAccountPage r6 = r5.getPager();
        if (r6 == null) goto L17;
        YYPlaceHolderView r7 = r6.getMTabHolder();
    L18:
        this.f = new com.yy.im.recharge.tab.c(r4, r7, r3, this.b);
        Context r8 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r8, "mContext");
        RechargeAccountWindow r9 = this.b;
        if (r9 == null) goto L23;
        RechargeAccountPage r10 = r9.getPager();
        if (r10 == null) goto L23;
        r1 = r10.getMBannerHolder();
    L23:
        this.g = new com.yy.im.recharge.paylevel.b(r8, r1, r3);
        return;
    L17:
        r7 = null;
        goto L18
    L26:
        return;
    L25:
        return;
    L8:
        r2 = null;
        goto L9
    }

    private final void showWindow() {
        RechargeAccountWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        this.c = new OfficialModule(this, new d(this, false));
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        long r7 = this.a;
        OfficialModule r1 = this.c;
        Intrinsics.e(r1);
        RechargeAccountWindow r2 = new RechargeAccountWindow(r4, this, this, r7, r1.b());
        this.b = r2;
        this.mWindowMgr.r(r2, true);
        initPresenter();
    }

    public static final /* synthetic */ void tO(a r0, ImMessageDBBean r1) {
        r0.uO(r1);
    }

    private final void uO(ImMessageDBBean r3) {
        if (vO(r3) == true) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        u.S(new RunnableC2631a(r3));
        return;
    L7:
        ((m) ServiceManagerProxy.getService(m.class)).f1(r3.getOrderId(), null);
    }

    private final boolean vO(ImMessageDBBean r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getOrderState() != 2) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(r4.getOrderId()) == false) goto L10;
        return false;
    L10:
        if (p1.V(r4.getReserve2()) != 2) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // com.yy.im.module.room.callback.c
    public void Aj(@Nullable Long r1) {
        com.yy.im.module.room.utils.c.f(r1);
    }

    @Override // com.yy.im.module.room.callback.c
    public void Fq(@Nullable String r1, @Nullable String r2) {
        com.yy.im.module.room.utils.c.h(r1, r2);
    }

    @Override // com.yy.im.module.room.callback.c
    public void Gq() {
    }

    @Override // com.yy.im.module.room.callback.c
    public void Io(@Nullable View r1, @Nullable com.yy.im.model.a r2) {
    }

    @Override // com.yy.im.module.room.callback.c
    public void L9(@Nullable View r3) {
        RechargeAccountWindow r4 = this.b;
        if (r4 == null) goto L6;
        this.mWindowMgr.p(true, r4);
        this.b = null;
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void OL(@Nullable String r3, @Nullable i r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        j r0 = ((o) getServiceManager().U(o.class)).Pk(ImMessageDBBean.class);
        if (r0 != null) goto L8;
        r4.r8(r.m());
        return;
    L8:
        r0.F(new b(r4, r3, this, r0));
    }

    @Override // com.yy.im.module.room.callback.c
    public void Sr() {
    }

    @Override // com.yy.im.module.room.callback.c
    @Nullable
    public List<com.yy.hiyo.im.base.data.c> Th() {
        RechargeAccountWindow r0 = this.b;
        if (r0 == null) goto L7;
        RechargeAccountPage r1 = r0.getPager();
        if (r1 == null) goto L7;
        return r1.getMsgData();
    L7:
        return null;
    }

    @Override // com.yy.im.module.room.callback.c
    public void bz(@Nullable View r1, @Nullable com.yy.im.model.a r2) {
        com.yy.im.module.room.utils.c.c(r1, r2);
    }

    @Override // com.yy.im.module.room.callback.c
    public void c5(@Nullable String r1) {
        com.yy.im.module.room.utils.c.j(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        if (r4 == null) goto L4;
        Bundle r0 = r4.getData();
    L5:
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
        if (r4 != null) goto L12;
    L14:
        if (r1 == false) goto L17;
        showWindow();
        return;
    L17:
        return;
    L12:
        if (r4.what != com.yy.appbase.a.n) goto L14;
        r1 = true;
        goto L14
    L7:
        if (r0.containsKey("target_uid") == false) goto L9;
        this.a = r0.getLong("target_uid");
        goto L9
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.im.module.room.callback.c
    public void kv() {
        com.yy.im.module.room.utils.c.g();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        if (r6 == null) goto L39;
        int r0 = r6.a;
        if (r0 != com.yy.im.msg.b.F) goto L11;
        RechargeAccountWindow r7 = this.b;
        if (r7 == null) goto L40;
        RechargeAccountPage r8 = r7.getPager();
        if (r8 == null) goto L41;
        r8.pc();
        return;
    L41:
        return;
    L40:
        return;
    L11:
        if (r0 != q.r) goto L24;
        Object r9 = r6.b;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        ImMessageDBBean r10 = (ImMessageDBBean) r9;
        if (r10 != null) goto L15;
        return;
    L15:
        if (this.b != null) goto L17;
        return;
    L17:
        if (r10.getToUserId() != this.a) goto L45;
        RechargeAccountWindow r1 = this.b;
        if (r1 == null) goto L46;
        RechargeAccountPage r2 = r1.getPager();
        if (r2 == null) goto L47;
        r2.uc(r10);
        return;
    L47:
        return;
    L46:
        return;
    L45:
        return;
    L24:
        if (r0 != q.f) goto L49;
        Object r11 = r6.b;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        ImMessageDBBean r12 = (ImMessageDBBean) r11;
        if (r12 != null) goto L28;
        return;
    L28:
        if (this.b != null) goto L30;
        return;
    L30:
        if (r12.getSessionId() != null) goto L32;
        return;
    L32:
        if (Intrinsics.c(r12.getSessionId(), v.e(com.yy.appbase.account.b.n(), this.a)) == false) goto L53;
        RechargeAccountWindow r3 = this.b;
        if (r3 == null) goto L54;
        RechargeAccountPage r4 = r3.getPager();
        if (r4 == null) goto L55;
        r4.qc(r12);
        return;
    L55:
        return;
    L54:
        return;
    L53:
        return;
    L49:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        OfficialModule r0 = this.c;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        if (r2 == null) goto L10;
        com.yy.im.recharge.base.c r1 = this.d;
        if (r1 == null) goto L11;
        r1.onWindowAttach(r2);
        return;
    L11:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        OfficialModule r0 = this.c;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        if (r3 == null) goto L9;
        com.yy.im.recharge.base.c r1 = this.d;
        if (r1 == null) goto L9;
        r1.onWindowDetach(r3);
    L9:
        this.d = null;
        this.f = null;
        this.g = null;
        this.c = null;
        if (this.b != r3) goto L13;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r5) {
        super.onWindowHidden(r5);
        OfficialModule r0 = this.c;
        if (r0 == null) goto L5;
        r0.f();
    L5:
        z.i().l(y.b(q.h, Long.valueOf(this.a)));
        if (r5 == null) goto L11;
        com.yy.im.recharge.base.c r1 = this.d;
        if (r1 == null) goto L12;
        r1.onWindowHidden(r5);
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r5) {
        super.onWindowShown(r5);
        OfficialModule r0 = this.c;
        if (r0 == null) goto L5;
        r0.g();
    L5:
        z.i().l(y.b(q.g, Long.valueOf(this.a)));
        if (r5 == null) goto L11;
        com.yy.im.recharge.base.c r1 = this.d;
        if (r1 == null) goto L12;
        r1.onWindowShown(r5);
        return;
    L12:
        return;
    }

    @Override // com.yy.im.module.room.callback.c
    public void t9() {
    }

    @Override // com.yy.im.module.room.callback.c
    public void vk(@Nullable String r1) {
        com.yy.im.module.room.utils.c.d(r1);
    }
}
