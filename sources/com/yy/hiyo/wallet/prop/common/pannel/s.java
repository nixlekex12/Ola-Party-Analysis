package com.yy.hiyo.wallet.prop.common.pannel;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.f9;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.GameDialogType;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import com.yy.hiyo.wallet.base.bean.ActRevenueData;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftDesResponse;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.IShowGiftInterceptor;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import com.yy.hiyo.wallet.prop.common.pannel.adapter.GiftItemViewType;
import com.yy.hiyo.wallet.prop.gift.ui.diy.DiyGiftPresenter;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoRes;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import net.ihago.money.api.rechargepage.RechargeScene;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class s implements com.yy.hiyo.wallet.prop.common.pannel.b, z {
    private com.yy.hiyo.wallet.prop.common.pannel.bean.e A;
    private boolean B;
    private final DiyGiftPresenter C;
    private com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g D;
    private SVGAImageView E;
    private String F;
    private boolean G;
    private com.yy.hiyo.wallet.base.b H;
    private final com.yy.base.event.kvo.helper.a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.hiyo.wallet.prop.service.a f1004J;
    private com.yy.framework.core.ui.dialog.frame.h K;
    private final com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> L;
    private final com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> M;
    private final com.yy.hiyo.wallet.base.revenue.gift.event.e<List<String>> N;
    private final x O;
    private final com.yy.hiyo.wallet.base.revenue.pay.c P;
    public GiftPanelData a;
    private int b;
    private com.yy.hiyo.wallet.base.action.c c;
    private ActivityAction d;
    private final List<ActivityAction> f;
    private final y g;
    private final com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a h;
    private final com.yy.hiyo.wallet.prop.gift.model.a i;
    private final IShowGiftInterceptor j;
    private String k;
    private final List<String> l;
    private String m;
    private long n;
    private boolean o;
    private long p;
    private Map<Integer, GiftItemInfo> q;
    private com.yy.hiyo.wallet.prop.gift.data.bean.b r;
    private final com.yy.hiyo.wallet.prop.common.pannel.c s;
    private com.yy.hiyo.wallet.prop.gift.ui.activitygift.greetingcard.a t;
    private com.yy.hiyo.wallet.base.e.a u;
    private final GiftReceiverHeaderManager v;
    private final com.yy.hiyo.channel.common.a w;
    private final com.yy.hiyo.channel.common.a x;
    private boolean y;
    private long z;

    class a implements com.yy.hiyo.wallet.base.e.a {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public void E3(List<com.yy.hiyo.wallet.base.action.b<GiftPanelAction>> r5) {
            com.yy.hiyo.wallet.base.action.b r0 = ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Uk(r5, this.a.getRoomId(), s.U(this.a), 0);
            com.yy.base.logger.m.l("_GiftPanelPresenter", "onGiftActivityUpdate list size %d, item %s", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(r5)), r0});
            s r6 = this.a;
            if (r0 == null) goto L5;
            GiftPanelAction r1 = (GiftPanelAction) r0.d;
        L6:
            s.K(r6, r1);
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void ce(List r1) {
            com.yy.hiyo.wallet.base.d.c(this, r1);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void k3(List r1) {
            com.yy.hiyo.wallet.base.d.a(this, r1);
        }

        @Override // com.yy.hiyo.wallet.base.e.a
        public /* synthetic */ void x4(List r1) {
            com.yy.hiyo.wallet.base.d.d(this, r1);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ s b;

        b(s r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            com.yy.hiyo.wallet.base.revenue.gift.event.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            if (r2 != 20997) goto L5;
            s.L(this.b);
        L5:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r0 = this.a;
            if (r0 == null) goto L9;
            r0.onFailed(r2, r3);
            return;
        }
    }

    class c implements com.yy.hiyo.wallet.ad.m.b {
        final /* synthetic */ s a;

        c(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.ad.m.b
        public void a() {
            s.M(this.a).a();
            com.yy.hiyo.wallet.prop.gift.statis.a.c();
            GiftPanelData r0 = this.a.a;
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.getGiftAdData().getGiftAdWatchNum() >= this.a.a.getGiftAdData().getGiftAdWatchLimitNum()) goto L8;
            ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).AD(zc.c.a());
            return;
        L8:
            ToastUtils.n(s.T(this.a).getDialogContext(), x0.k(R.string.tip_limit_gift_decs_ad));
        }

        @Override // com.yy.hiyo.wallet.ad.m.b
        public void c() {
            s.M(this.a).a();
        }
    }

    class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> {
        final /* synthetic */ s a;

        d(s r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.k r4) {
            Object[] r0 = new Object[1];
            if (r4 == null) goto L5;
            int r2 = r4.b().size();
        L6:
            r0[0] = Integer.valueOf(r2);
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "mLoadGiftCallbak, onSucceed : %d", r0);
            if (r4 == null) goto L9;
            this.a.a.setMGiftList(new CopyOnWriteArrayList(r4.b()));
            this.a.a.setMGiftTabList(r4.a().a());
        L9:
            this.a.g();
            s.E(this.a);
            return;
        L5:
            r2 = 0;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.gift.bean.k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "mLoadGiftCallbak, onFailed : %s", new Object[]{r3});
            s.G(this.a);
        }
    }

    class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ s a;

        e(s r1) {
            this.a = r1;
        }

        public void a(List<GiftItemInfo> r3) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "mLoadPackageCallback, onSucceed size: %d", new Object[]{Integer.valueOf(r3.size())});
            this.a.g();
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "mLoadPackageCallback, onFailed : %s", new Object[]{r3});
        }
    }

    class f implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<String>> {
        final /* synthetic */ s a;

        f(s r1) {
            this.a = r1;
        }

        public void a(List<String> r5) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "sho list : %s", new Object[]{r5});
            if (s.N(this.a, r5) == false) goto L6;
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "refresh white", new Object[0]);
            s.O(this.a).clear();
            s.O(this.a).addAll(r5);
            this.a.g();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<String> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "refresh white list, onFailed code: %s", new Object[]{Integer.valueOf(r2)});
        }
    }

    class g extends com.yy.appbase.callback.g {
        final /* synthetic */ s a;

        g(s r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            super.onFinished();
            if (s.P(this.a) == null) goto L6;
            s.P(this.a).I();
            return;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onPause() {
            super.onPause();
            if (s.P(this.a) == null) goto L6;
            s.P(this.a).I();
            return;
        }
    }

    class h implements x {
        final /* synthetic */ s a;

        h(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void a(int r2, @Nullable com.yy.hiyo.proto.callback.k<GetGiftDescriptionRes> r3) {
            s.S(this.a).q(r2, r3);
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void b() {
            com.yy.hiyo.wallet.prop.gift.statis.a.x(this.a.getRoomId(), s.R(this.a));
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void c(int r4, @Nullable com.yy.appbase.callback.b<GiftDesResponse> r5) {
            ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).VB(r4, this.a.getRoomId(), 0, r5);
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public int d() {
            com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.a.getMSelectedGift();
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.o();
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void e(@Nullable GiftItemInfo r10, @Nullable String r11, int r12) {
            if (r10 == null) goto L5;
            com.yy.hiyo.wallet.prop.gift.statis.a.z(this.a.getRoomId(), String.valueOf(r10.getPropsId()), r11, r12, s.Q(this.a), s.R(this.a), r10.isHasActJumpText());
            return;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void f(int r1, int r2) {
            if (s.T(this.a) == null) goto L6;
            s.T(this.a).Ha(r1);
            return;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void g(@Nullable GiftItemInfo r10, @Nullable String r11, int r12) {
            if (r10 == null) goto L5;
            com.yy.hiyo.wallet.prop.gift.statis.a.y(this.a.getRoomId(), String.valueOf(r10.getPropsId()), r11, r12, s.Q(this.a), s.R(this.a), r10.isHasActJumpText());
            return;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.x
        public void h(int r2, @Nullable com.yy.hiyo.proto.callback.k<GetPeriodPoolInfoRes> r3) {
            s.S(this.a).r(r2, r3);
        }
    }

    class i implements com.yy.hiyo.wallet.base.revenue.pay.c {
        final /* synthetic */ s a;

        i(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.pay.c
        public void mM(com.yy.hiyo.wallet.base.pay.bean.c r4) {
            com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "mPayCallback, onSucceed : %s", new Object[]{r4});
            if (com.yy.base.utils.r.e(this.a.getRoomId()) == true) goto L6;
            ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).jr(this.a.getRoomId(), s.U(this.a), true);
            return;
        }
    }

    class j implements com.yy.hiyo.wallet.base.revenue.gift.event.e<LongSparseArray<com.yy.hiyo.wallet.prop.gift.data.bean.a>> {
        final /* synthetic */ List a;
        final /* synthetic */ s b;

        j(s r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(j r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            s.J(this.b);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(LongSparseArray<com.yy.hiyo.wallet.prop.gift.data.bean.a> r1) {
            d(r1);
        }

        public void d(LongSparseArray<com.yy.hiyo.wallet.prop.gift.data.bean.a> r13) {
            HashMap r0 = new HashMap();
            r0.putAll(s.H(this.b));
            s.I(this.b, new HashMap());
            Iterator r1 = this.a.iterator();
            boolean r3 = false;
        L4:
            if (r1.hasNext() == false) goto L19;
            GiftItemInfo r4 = (GiftItemInfo) r1.next();
            com.yy.hiyo.wallet.prop.gift.data.bean.a r5 = r13.get(r4.getPropsId());
            if (r5 == null) goto L4;
            GiftItemInfo r6 = (GiftItemInfo) r0.get(Integer.valueOf(r5.b() - 1));
            if (r6 != null) goto L10;
        L12:
            boolean r7 = false;
        L13:
            if (r3 == false) goto L15;
        L18:
            r4.setVisible(r5.c());
            s.H(this.b).put(Integer.valueOf(r5.b() - 1), r4);
            goto L4
        L15:
            if (r5.c() != r4.isVisible()) goto L17;
            if (r7 == true) goto L18;
        L17:
            r3 = true;
            goto L18
        L10:
            if (r6.getPropsId() != r5.a()) goto L12;
            r7 = true;
            goto L13
        L19:
            if (r3 == false) goto L27;
            com.yy.base.taskexecutor.u.q(new t(this));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    class k implements Runnable {
        final /* synthetic */ s a;

        k(s r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.game.service.bean.g r0 = new com.yy.hiyo.game.service.bean.g();
            r0.l(s.R(this.a));
            r0.p(GameDialogType.AppUpgrade);
            ((com.yy.hiyo.game.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.g.class)).J9(r0, null);
        }
    }

    class l implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ Dialog a;
        final /* synthetic */ s b;

        l(s r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            this.a.dismiss();
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
            if (r1 == 20978) goto L6;
            this.a.dismiss();
            return;
        }
    }

    public s(GiftPanelData r9, com.yy.hiyo.wallet.prop.common.pannel.c r10, @NonNull y r11, IShowGiftInterceptor r12, int r13, com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a r14, @androidx.annotation.Nullable DiyGiftPresenter r15) {
        this.f = new ArrayList();
        this.k = "";
        this.l = new ArrayList();
        this.m = "";
        this.o = true;
        this.p = 0;
        this.q = new HashMap();
        GiftReceiverHeaderManager r4 = new GiftReceiverHeaderManager(this);
        this.v = r4;
        this.w = new com.yy.hiyo.channel.common.a(10, "gift_act_tab_key");
        this.x = new com.yy.hiyo.channel.common.a(20, "gift_report_key");
        this.y = false;
        this.z = 0;
        this.B = false;
        this.D = null;
        this.F = "";
        this.G = true;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.I = r0;
        this.L = new d(this);
        this.M = new e(this);
        this.N = new f(this);
        h r1 = new h(this);
        this.O = r1;
        i r3 = new i(this);
        this.P = r3;
        this.a = r9;
        this.s = r10;
        this.g = r11;
        this.j = r12;
        com.yy.hiyo.wallet.prop.gift.model.a r16 = new com.yy.hiyo.wallet.prop.gift.model.a(r9);
        this.i = r16;
        this.h = r14;
        this.C = r15;
        if (r15 == null) goto L5;
        r15.Y(h0());
    L5:
        r4.t(r10.v9(r13), r13, false);
        r10.setPresenter(this);
        r10.setGiftDecsCallback(r1);
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).fa(r3);
        com.yy.hiyo.wallet.base.b r17 = (com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class);
        this.H = r17;
        if (r17 != null) goto L8;
    L10:
        r0.d(this.a);
        r16.g(zc.c.a(), r9, null);
        return;
    L8:
        if (r17.tj() == false) goto L10;
        r0.d(this.H.M());
        goto L10
    }

    public static /* synthetic */ void A(s r0, GiftPanelAction r1) {
        r0.a1(r1);
    }

    private void A0(Map<String, List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> r6) {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getMSelectedGift();
        if (c0(r6, r0) == true) goto L5;
        com.yy.base.logger.m.l("_GiftPanelPresenter", "checkIsWrongDefault:" + r0, new Object[0]);
        r0 = null;
    L5:
        l1(null);
        if (this.a.getMH5SelectPropId() <= 0) goto L21;
        int r1 = this.a.getMH5SelectPropId();
        if (this.y == false) goto L10;
        String r4 = "packet";
    L12:
        if (o0(r1, r4) == false) goto L14;
        return;
    L14:
        int r2 = this.a.getMH5SelectPropId();
        if (this.y == false) goto L17;
        String r5 = "0";
    L19:
        if (o0(r2, r5) == false) goto L25;
        return;
    L25:
        if (r0 == null) goto L27;
        return;
    L27:
        if (s0(r6, "0") == true) goto L40;
        Iterator<GiftExpandInfo.GiftPanelTabInfo> r3 = getData().getALlGiftTabList().iterator();
    L30:
        if (r3.hasNext() == false) goto L34;
        if (s0(r6, r3.next().getTabId()) == false) goto L30;
        return;
    L34:
        s0(r6, "packet");
        return;
    L40:
        return;
    L17:
        r5 = "packet";
        goto L19
    L10:
        r4 = "0";
        goto L12
    L21:
        if (r0 == null) goto L25;
        if (o0(r0.o(), r0.p()) == false) goto L25;
    }

    public static /* synthetic */ void B(String r0) {
        T0(r0);
    }

    public static /* synthetic */ void C(s r0, com.yy.hiyo.wallet.prop.common.pannel.bean.c r1) {
        r0.X0(r1);
    }

    public static /* synthetic */ void D(s r0, GiftItemInfo r1, com.yy.hiyo.wallet.prop.common.pannel.bean.c r2, Dialog r3, String r4) {
        r0.Y0(r1, r2, r3, r4);
    }

    private void D0() {
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 == null) goto L6;
        r0.hideLoading();
        return;
    }

    static /* synthetic */ void E(s r0) {
        r0.D0();
    }

    private void F0(List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r6) {
        if (r6 != null) goto L4;
        r6 = new ArrayList();
    L4:
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r0 = ((com.yy.hiyo.wallet.base.q) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.q.class)).Cm(getRoomId());
        if (r0 == null) goto L31;
        com.yy.hiyo.wallet.base.action.c r1 = this.c;
        if (r1 == null) goto L32;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.b r2 = r0.c(new com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c(r1.f(), this.m));
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.d() == false) goto L34;
        JSONObject r3 = com.yy.base.utils.json.a.e();
        r3.put("background_res_id", R.drawable.selector_item_red_gift_bg);     // Catch: JSONException -> L15
    L17:
        GiftItemInfo r4 = new GiftItemInfo();
        r4.setType(1000);
        r4.setStaticIcon(r2.a());
        r4.setVisible(true);
        r4.setExpand(r3);
        r4.setName(x0.k(R.string.short_tips_lucky_pocket));
        if (r6.size() != 0) goto L20;
    L26:
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r5 = new com.yy.hiyo.wallet.prop.common.pannel.bean.c(r4, "0");
    L27:
        r6.add(r5);
        return;
    L20:
        if (r2.c() == 0) goto L26;
        if ((r6.size() - 1) > r2.b()) goto L25;
        r5 = new com.yy.hiyo.wallet.prop.common.pannel.bean.c(r4, "0");
        goto L27
    L25:
        r6.add(r2.b(), new com.yy.hiyo.wallet.prop.common.pannel.bean.c(r4, "0"));
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("_GiftPanelPresenter", e);
        e.printStackTrace();
        goto L17
    L34:
        return;
    L32:
        return;
    }

    static /* synthetic */ void G(s r0) {
        r0.q1();
    }

    static /* synthetic */ Map H(s r0) {
        return r0.q;
    }

    static /* synthetic */ Map I(s r0, Map r1) {
        r0.q = r1;
        return r1;
    }

    private boolean I0() {
        if ((System.currentTimeMillis() - this.p) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L5;
        this.p = System.currentTimeMillis();
        y r0 = this.g;
        if (r0 != null) goto L9;
    L12:
        this.o = false;
    L14:
        return this.o;
    L9:
        if (r0.h() == null) goto L12;
        if (com.yy.base.utils.r.e(this.g.h().a()) == false) goto L14;
    L5:
        return this.o;
    }

    static /* synthetic */ void J(s r0) {
        r0.h1();
    }

    static /* synthetic */ void K(s r0, GiftPanelAction r1) {
        r0.r1(r1);
    }

    private boolean K0(List<String> r4) {
        if (r4.size() == this.l.size()) goto L5;
        return true;
    L5:
        Iterator<String> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        String r0 = r5.next();
        if (this.l.contains(r0) == true) goto L7;
        return true;
    L11:
        return false;
    }

    static /* synthetic */ void L(s r0) {
        r0.p1();
    }

    private boolean L0() {
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.v.e().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().p() != com.yy.appbase.account.b.n()) goto L4;
        return true;
    L9:
        return false;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h M(s r0) {
        return r0.K;
    }

    private boolean M0(GiftItemInfo r4, List<String> r5) {
        if (r4.getType() == 24) goto L5;
    L8:
        return false;
    L5:
        if (r4.isVisible() == true) goto L8;
        String r6 = String.valueOf(r4.getPropsId());
        r5.add(r6);
        com.yy.base.logger.m.l("_GiftPanelPresenter", "isWhiteGift propId %s", new Object[]{r6});
        return this.l.contains(r6);
    }

    static /* synthetic */ boolean N(s r0, List r1) {
        return r0.K0(r1);
    }

    private /* synthetic */ void N0(GetPropsPartsResult.PropsPart r2, String r3, com.yy.hiyo.wallet.base.revenue.gift.event.e r4) {
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 != null) goto L5;
    L9:
        com.yy.base.logger.m.d("_GiftPanelPresenter", "sendDiyProps error return!", new Object[0]);
        return;
    L5:
        if (r0.getGiftPanelButtonView() == null) goto L9;
        l(getData().getSelectCount(), r2, r3, r4);
    }

    static /* synthetic */ List O(s r0) {
        return r0.l;
    }

    private /* synthetic */ void O0(long r1, ActivityActionList r3) {
        u1(r3);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g P(s r0) {
        return r0.D;
    }

    private /* synthetic */ void P0() {
        f0();
        h1();
        b1();
    }

    static /* synthetic */ long Q(s r2) {
        return r2.n;
    }

    static /* synthetic */ String R(s r0) {
        return r0.m;
    }

    private static /* synthetic */ void R0(String r2) {
        ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.c().U(com.duowan.hiyo.virtualscene.base.d.class)).yB(r2, AppNotifyGameDefine.NotifyTransmitPropInfo);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.gift.model.a S(s r0) {
        return r0.i;
    }

    private /* synthetic */ void S0(com.yy.hiyo.wallet.prop.common.pannel.bean.c r4) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L14
        if (TextUtils.isEmpty(y0()) == true) goto L7;
        String r1 = r4.f().getUrlUnity3d();     // Catch: JSONException -> L14
    L6:
        r0.put(RemoteMessageConst.Notification.URL, r1);     // Catch: JSONException -> L14
        r0.put("propsId", r4.f().getPropsId());     // Catch: JSONException -> L14
        r0.put("giftChannel", this.g.e().getChannelId());     // Catch: JSONException -> L14
        r0.put("currencyType", this.g.e().getCurrencyType());     // Catch: JSONException -> L14
        if (TextUtils.isEmpty(r0.getString(RemoteMessageConst.Notification.URL)) == false) goto L12;
        m1();     // Catch: JSONException -> L14
        return;
    L12:
        final String r5 = r0.toString();     // Catch: JSONException -> L14
        com.yy.base.taskexecutor.u.W(new p(r5));     // Catch: JSONException -> L14
        return;
    L7:
        r1 = r4.f().getUrl3d();     // Catch: JSONException -> L14
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("_GiftPanelPresenter", "notifyGame,e=%s", e, new Object[0]);
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.c T(s r0) {
        return r0.s;
    }

    private static /* synthetic */ void T0(String r2) {
        ((com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.c().U(com.duowan.hiyo.virtualscene.base.d.class)).yB(r2, AppNotifyGameDefine.NotifyTransmitPropPanelInfo);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.action.c U(s r0) {
        return r0.c;
    }

    private static /* synthetic */ void U0(boolean r3) {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("isPanelShow", r3);     // Catch: JSONException -> L4
        final String r4 = r0.toString();     // Catch: JSONException -> L4
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.wallet.prop.common.pannel.i(r4));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("_GiftPanelPresenter", "notifyGame,e=%s", e, new Object[0]);
    }

    private void V(@NonNull Map<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r6, GiftItemInfo r7) {
        Iterator<ActivityAction> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        ActivityAction r1 = r0.next();
        if (r1.giftIds.contains(String.valueOf(r7.getPropsId())) == false) goto L4;
        String r2 = w0(r1);
        if (r6.containsKey(r2) == true) goto L13;
        ArrayList r3 = new ArrayList();
        if (getData().getMActBannerGiftTabMap().containsKey(r2) == true) goto L12;
        GiftExpandInfo.GiftPanelTabInfo r4 = new GiftExpandInfo.GiftPanelTabInfo();
        r4.setTabId(r2);
        r4.setTabName(r1.title);
        getData().getMActBannerGiftTabMap().put(r2, r4);
    L12:
        r6.put(r2, r3);
    L13:
        i0(r6, r7, r2);
        goto L4
    }

    private void W(@androidx.annotation.Nullable com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2, com.yy.hiyo.wallet.base.revenue.prop.bean.e r3) {
        r3.p(new b(this, r2));
    }

    private /* synthetic */ void W0(List r1) {
        w1(r1);
    }

    private void X(@NonNull Map<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r4, GiftItemInfo r5) {
        String r0 = r5.getTabId();
        if (r4.containsKey(r0) == false) goto L5;
    L13:
        i0(r4, r5, r0);
        V(r4, r5);
        return;
    L5:
        if ("0".equals(r0) == true) goto L10;
        if (C0(r0) == false) goto L10;
        r4.put(r0, new ArrayList());
    L10:
        if (r4.containsKey("0") == true) goto L12;
        r4.put("0", new ArrayList());
    L12:
        r0 = "0";
        goto L13
    }

    private /* synthetic */ void X0(com.yy.hiyo.wallet.prop.common.pannel.bean.c r1) {
        v1(r1);
    }

    private void Y(@NonNull Map<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r3, GiftItemInfo r4) {
        if (r3.containsKey("packet") == true) goto L5;
        r3.put("packet", new ArrayList());
    L5:
        i0(r3, r4, "packet");
    }

    private /* synthetic */ void Y0(GiftItemInfo r10, com.yy.hiyo.wallet.prop.common.pannel.bean.c r11, Dialog r12, String r13) {
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r8 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(this.v.e(), r10, getData().getMPanelFrom(), this.b, true, r13, new l(this, r12));
        com.yy.hiyo.wallet.prop.common.pannel.bean.e r14 = this.A;
        if (r14 != null) goto L5;
    L7:
        this.g.c(r8);
        this.t = null;
        return;
    L5:
        if (r14.a() != r11) goto L7;
        r8.v(this.A.d());
        r8.t(this.A.b());
        r8.u(this.A.c());
        goto L7
    }

    private void Z(Map<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r6, List<GiftItemInfo> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        Iterator<GiftItemInfo> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L22;
        GiftItemInfo r0 = r8.next();
        if (r0 == null) goto L6;
        if (r0.isForceHidden() == true) goto L6;
        PackageGiftInfo r1 = this.h.d(r0.getPropsId());
        if (r1 == null) goto L21;
        if (r1.getGiftItemInfo() == null) goto L21;
        if (r1.getCount() <= 0) goto L21;
        r0.setCount(r1.getCount());
        r0.setExpireCount(r1.getExpireCount());
        r0.setExpireDate(r1.getExpireDate());
        Y(r6, r0);
        com.yy.base.logger.m.l("_GiftPanelPresenter", "gift pack more then one, giftid: %d, count: %d", new Object[]{Integer.valueOf(r0.getPropsId()), Integer.valueOf(r1.getCount())});
    L21:
        r0.setCount(0);
        r0.setExpireCount(0);
        r0.setExpireDate(0);
        goto L6
    }

    private /* synthetic */ void Z0() {
        y r0 = this.g;
        if (r0 != null) goto L5;
    L13:
        ((com.yy.hiyo.wallet.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.l.class)).Kw(RechargeScene.RechargeSceneGiftPanel);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("_GiftPanelPresenter", e);
        return;
    L5:
        if (r0.p() == null) goto L7;
        this.a.setMGiftList(new CopyOnWriteArrayList(this.g.p()));
    L7:
        g();
        goto L13
    }

    private /* synthetic */ void a1(GiftPanelAction r4) {
        com.yy.base.logger.m.l("_GiftPanelPresenter", "updateActivityEntry roomId %s, roomTag: %s, action %s, view %s", new Object[]{getRoomId(), this.c, r4, this.s});
        getData().setGiftAction(r4);
    }

    private void b1() {
        GiftHandlerParam r0 = this.g.e();
        com.yy.hiyo.wallet.prop.service.a r1 = this.f1004J;
        if (r1 != null) goto L5;
    L8:
        com.yy.hiyo.wallet.prop.service.a r2 = this.f1004J;
        if (r2 == null) goto L11;
        r2.e();
    L11:
        this.f1004J = new com.yy.hiyo.wallet.prop.service.a(r0.getChannelId(), r0.getCurrencyType(), this.a);
        this.g.f(r0.getChannelId(), r0.getCurrencyType(), this.f1004J);
    L12:
        this.f1004J.c();
        return;
    L5:
        if (r1.a() != r0.getChannelId()) goto L8;
        if (this.f1004J.b() == r0.getCurrencyType()) goto L12;
        goto L8
    }

    private boolean c0(Map<String, List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> r5, com.yy.hiyo.wallet.prop.common.pannel.bean.c r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r7 = r5.get(r6.p());
        if (r7 != null) goto L8;
        return false;
    L8:
        if (r7.size() <= 0) goto L23;
        int r1 = r6.j();
        int r2 = r6.m();
        if (r1 < r7.size()) goto L13;
        return false;
    L13:
        if (r2 < r7.get(r1).size()) goto L15;
        return false;
    L15:
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r8 = r7.get(r1).get(r2);
        if (r6.p().equals(r8.p()) == true) goto L19;
        return false;
    L19:
        if (r6.o() != r8.o()) goto L24;
        return true;
    L24:
        return false;
    L23:
        return false;
    }

    private void d1(final com.yy.hiyo.wallet.prop.common.pannel.bean.c r2) {
        if (H0() == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new m(this, r2));
    }

    private void e1(final boolean r2) {
        if (H0() == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.prop.common.pannel.h(r2));
    }

    private void f0() {
        if (com.yy.base.utils.r.f(this.a.getMGiftList()) == true) goto L23;
        HashSet r0 = new HashSet();
        Iterator<GiftItemInfo> r1 = this.a.getMGiftList().iterator();
        ArrayList r2 = new ArrayList();
    L6:
        if (r1.hasNext() == false) goto L13;
        GiftItemInfo r3 = r1.next();
        if (r3.getType() != 22) goto L6;
        if (r0.add(Long.valueOf(r3.getPropsId())) == false) goto L6;
        r2.add(r3);
        this.a.getMGiftList().remove(r3);
        goto L6
    L13:
        if (com.yy.base.utils.r.f(r0) == true) goto L24;
        this.i.m(new ArrayList(r0), new j(this, r2));
        return;
    L24:
        return;
    }

    private void f1(@androidx.annotation.Nullable GetPropsPartsResult.PropsPart r4) {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getMSelectedGift();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.p().equals("packet") == false) goto L7;
        return;
    L7:
        if (r0.d() > 0) goto L9;
        return;
    L9:
        if (r0.t() != 29) goto L13;
        if (r4 != null) goto L12;
        return;
    L12:
        if (r4.getNum() > 0) goto L13;
        return;
    L13:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_packet_gift), 0);
    }

    private boolean g0() {
        int r0 = z0();
        if (r0 != 14) goto L5;
    L6:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_CARD_GIFT_ENTRY_SWITCH);
        if ((r1 instanceof f9) == true) goto L9;
        return true;
    L9:
        if (((f9) r1).a(com.yy.appbase.account.b.v()) == true) goto L11;
        return true;
    L11:
        if (L0() == false) goto L18;
        return false;
    L18:
        return true;
    L5:
        if (r0 == 15) goto L6;
        return true;
    }

    private void g1() {
        if (getData().getTypePageList().isEmpty() == true) goto L17;
        String r0 = getData().getCurrentTabType();
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r1 = getData().getMCachePageSelectGift().get(r0);
        if (r1 != null) goto L7;
        r1 = getData().getTypeFirstGift(r0);
    L7:
        if (r1 != null) goto L9;
    L13:
        com.yy.hiyo.cp.base.a r2 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class);
        if (r2 == null) goto L18;
        r2.fB().setGiftTabId(r0);
        return;
    L18:
        return;
    L9:
        if (this.G == false) goto L11;
        getData().setSelectDefaultGift(true);
        this.G = false;
    L12:
        ue(r1);
        goto L13
    L11:
        getData().setSelectDefaultGift(false);
        goto L12
    }

    private com.yy.hiyo.wallet.prop.gift.ui.diy.d h0() {
        return new n(this);
    }

    @WorkerThread
    private void h1() {
        if (com.yy.base.utils.r.f(this.a.getMGiftList()) == true) goto L103;
        int r1 = 1;
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "handleGiftData, list : %s", new Object[]{Integer.valueOf(this.a.getMGiftList().size())});
        boolean r2 = I0();
        HashMap r5 = new HashMap();
        final ArrayList r6 = new ArrayList();
        getData().getMActBannerGiftTabMap().clear();
        getData().getMCacheAllGiftByPropIdMap().clear();
        n0();
        StringBuilder r7 = new StringBuilder("visible false giftid: ");
        Iterator<GiftItemInfo> r8 = this.a.getMGiftList().iterator();
    L6:
        if (r8.hasNext() == false) goto L36;
        GiftItemInfo r9 = r8.next();
        if (r9 == null) goto L6;
        if (r9.isForceHidden() == true) goto L12;
        IShowGiftInterceptor r12 = this.j;
        if (r12 != null) goto L16;
        IShowGiftInterceptor.Opt r13 = IShowGiftInterceptor.Opt.NONE;
    L18:
        if (r13 == IShowGiftInterceptor.Opt.NONE) goto L21;
        com.yy.base.logger.m.l("_GiftPanelPresenter", "handle by interceptor with result: %s, giftid: %d", new Object[]{r13, Integer.valueOf(r9.getPropsId())});
    L21:
        if ("3".equals(r9.getTabId()) == false) goto L25;
        if (r2 == false) goto L6;
    L25:
        if (r13 == IShowGiftInterceptor.Opt.FORCE_SHOW) goto L26;
        if (r13 == IShowGiftInterceptor.Opt.FORCE_HIDE) goto L6;
        if (r9.isVisible() == true) goto L26;
        if (M0(r9, r6) == true) goto L26;
        r7.append(r9.getPropsId() + ",");
    L26:
        X(r5, r9);
        goto L6
    L16:
        r13 = r12.a(r9);
        goto L18
    L12:
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "handleGiftData, fore hidden , id: %d", new Object[]{Integer.valueOf(r9.getPropsId())});
        goto L6
    L36:
        com.yy.base.logger.m.l("_GiftPanelPresenter", r7.toString(), new Object[0]);
        Z(r5, this.g.w());
        int r3 = 8;
        ArrayList r4 = null;
        HashMap r10 = new HashMap();
        Iterator<Map.Entry<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> r11 = r5.entrySet().iterator();
        int r14 = 0;
    L38:
        if (r11.hasNext() == false) goto L71;
        Map.Entry<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r15 = r11.next();
        r14 = r14 + r1;
        if (r10.containsKey(r15.getKey()) == true) goto L42;
        r10.put(r15.getKey(), new ArrayList(r5.size()));
    L42:
        CopyOnWriteArrayList r16 = new CopyOnWriteArrayList(r15.getValue());
        List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r17 = r10.get(r15.getKey());
        if ("0".equals(r15.getKey()) == true) goto L45;
    L47:
        Iterator<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r18 = r16.iterator();
        int r19 = 0;
        int r110 = 0;
    L49:
        if (r18.hasNext() == false) goto L65;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r20 = r18.next();
        if (getData().getUserNewUI() == false) goto L55;
        if (r19 != 0) goto L59;
        r4 = new ArrayList();
    L54:
        r17.add(r4);
    L59:
        r20.x(r19, r14);
        r20.y(r110);
        r4.add(r20);
        if (r20.v() != GiftItemViewType.BANNER_ITEM) goto L62;
        r19 = r19 + 3;
    L63:
        r3 = 8;
        goto L49
    L62:
        r19 = r19 + 1;
        goto L63
    L55:
        if (r19 != r3) goto L57;
        r110 = r110 + 1;
        r19 = 0;
    L57:
        if (r19 != 0) goto L59;
        r4 = new ArrayList(r3);
        goto L54
    L65:
        if (e0.i() == false) goto L69;
        if (com.yy.base.utils.r.f(r17) == true) goto L69;
        Collections.reverse(r17);
    L69:
        r1 = 1;
        r3 = 8;
        goto L38
    L45:
        if (this.g.s() == 1826) goto L47;
        F0(r16);
        goto L47
    L71:
        if (this.s == null) goto L76;
        this.a.getMCacheAllGiftByTabMap().clear();
        this.a.getMCacheAllGiftByTabMap().putAll(r10);
        A0(r10);
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r21 = this.a.getMSelectedGift();
        if (r21 != null) goto L75;
        com.yy.base.logger.m.d("_GiftPanelPresenter", "error ! mSelectedGift is null", new Object[0]);
        goto L76
    L75:
        com.yy.base.logger.m.l("_GiftPanelPresenter", "getDefaultGift getPropsId %s getName %s", new Object[]{Integer.valueOf(r21.o()), r21.k()});
    L76:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.wallet.prop.common.pannel.f(this, r6));
        return;
    }

    private void i0(@NonNull Map<String, List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r4, GiftItemInfo r5, String r6) {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = new com.yy.hiyo.wallet.prop.common.pannel.bean.c(r5, r6);
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r7 = this.a.getMCacheAllGiftByPropIdMap().get(Integer.valueOf(r0.o()));
        if (r7 != null) goto L5;
        r7 = new CopyOnWriteArrayList();
    L5:
        r7.add(r0);
        this.a.getMCacheAllGiftByPropIdMap().put(Integer.valueOf(r0.o()), r7);
        if (r4.get(r6) == null) goto L9;
        r4.get(r6).add(r0);
        return;
    }

    private void i1(List<String> r6) {
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        if ((System.currentTimeMillis() - this.z) <= 300000) goto L9;
        this.z = System.currentTimeMillis();
        this.i.l(getRoomId(), r6, this.N);
        return;
    }

    private void j0() {
        if (com.yy.base.utils.r.e(getRoomId()) == false) goto L5;
        return;
    L5:
        if (this.c == null) goto L9;
        ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class)).O1(getRoomId(), this.c, new r(this), false);
        return;
    }

    private void j1() {
        if (getData().getRoomMode() != 19) goto L5;
        boolean r0 = true;
    L6:
        String r1 = getData().getCurrentTabType();
        if (r0 == true) goto L9;
        return;
    L9:
        if (p1.k(r1, this.F) == true) goto L13;
        com.yy.hiyo.wallet.prop.gift.statis.a.J(p1.k(r1, "packet"), r1);
        this.F = r1;
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void k0() {
        if (com.yy.base.utils.r.e(getRoomId()) == false) goto L5;
        return;
    L5:
        if (this.c != null) goto L7;
        return;
    L7:
        if (H0() == true) goto L12;
        ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class)).PC(getRoomId(), this.c, new com.yy.hiyo.wallet.prop.common.pannel.e(this));
        return;
    }

    private void l0() {
        if (com.yy.base.utils.r.e(getRoomId()) == false) goto L5;
        return;
    L5:
        if (this.c == null) goto L9;
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).Ob(getRoomId(), this.c, 18, new com.yy.hiyo.wallet.prop.common.pannel.g(this));
        return;
    }

    private void l1(final com.yy.hiyo.wallet.prop.common.pannel.bean.c r2) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        v1(r2);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.wallet.prop.common.pannel.k(this, r2));
    }

    public static /* synthetic */ void m(boolean r0) {
        U0(r0);
    }

    private void m0() {
        if (com.yy.base.utils.r.e(getRoomId()) == false) goto L5;
        return;
    L5:
        if (this.c == null) goto L13;
        final long r0 = System.currentTimeMillis();
        com.yy.hiyo.wallet.base.e r3 = (com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class);
        String r4 = getRoomId();
        com.yy.hiyo.wallet.base.action.c r5 = this.c;
        if (H0() == false) goto L9;
        int r6 = 31;
    L10:
        r3.v4(r4, r5, r6, new q(this, r0), this.B);
        return;
    L9:
        r6 = 20;
        goto L10
    }

    private void m1() {
        com.yy.base.taskexecutor.u.W(new k(this));
    }

    private void n0() {
        if (com.yy.base.utils.r.f(this.a.getMGiftList()) == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.g(this.q) == true) goto L38;
        ArrayList r0 = new ArrayList(this.q.values().size());
        Iterator<Map.Entry<Integer, GiftItemInfo>> r1 = this.q.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.add(Integer.valueOf(r1.next().getValue().getPropsId()));
        goto L8
    L10:
        Iterator<GiftItemInfo> r2 = this.a.getMGiftList().iterator();
        ArrayList r3 = new ArrayList();
    L12:
        if (r2.hasNext() == false) goto L16;
        GiftItemInfo r4 = r2.next();
        if (r0.contains(Integer.valueOf(r4.getPropsId())) == false) goto L12;
        r3.add(r4);
        goto L12
    L16:
        this.a.getMGiftList().removeAll(r3);
        Iterator<Map.Entry<Integer, GiftItemInfo>> r5 = this.q.entrySet().iterator();
    L18:
        if (r5.hasNext() == false) goto L39;
        Map.Entry<Integer, GiftItemInfo> r6 = r5.next();
        if (r6.getKey().intValue() >= this.a.getMGiftList().size()) goto L18;
        if (r6.getKey().intValue() < 0) goto L18;
        this.a.getMGiftList().add(r6.getKey().intValue(), r6.getValue());
        goto L18
    L39:
        return;
    }

    private void n1(final com.yy.hiyo.wallet.prop.common.pannel.bean.c r5) {
        final GiftItemInfo r0 = r5.f();
        if (this.s != null) goto L5;
        return;
    L5:
        if (this.t != null) goto L7;
        this.t = new com.yy.hiyo.wallet.prop.gift.ui.activitygift.greetingcard.a(this.s.getDialogContext(), r0, new com.yy.hiyo.wallet.prop.common.pannel.l(this, r0, r5));
    L7:
        this.t.show();
        this.s.hide();
    }

    public static /* synthetic */ void o(s r0, GiftPanelAction r1) {
        r0.r1(r1);
    }

    private boolean o0(int r9, String r10) {
        List<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r0 = this.a.getMCacheAllGiftByPropIdMap().get(Integer.valueOf(r9));
        if (r0 != null) goto L5;
        return false;
    L5:
        Iterator<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L14;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r3 = r2.next();
        if (r9 != r3.o()) goto L7;
        if (r10.equals(r3.p()) == false) goto L7;
        l1(r3);
        return true;
    L14:
        Iterator<GiftExpandInfo.GiftPanelTabInfo> r11 = getData().getALlGiftTabList().iterator();
    L16:
        if (r11.hasNext() == false) goto L26;
        GiftExpandInfo.GiftPanelTabInfo r4 = r11.next();
        Iterator<com.yy.hiyo.wallet.prop.common.pannel.bean.c> r5 = r0.iterator();
    L19:
        if (r5.hasNext() == false) goto L16;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r6 = r5.next();
        if (r9 != r6.o()) goto L19;
        if (r6.p().equals(r4.getTabId()) == false) goto L19;
        l1(r6);
        return true;
    L26:
        return false;
    }

    public static /* synthetic */ void p(s r0) {
        r0.Z0();
    }

    private void p0() {
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
    }

    private void p1() {
        if (this.s != null) goto L6;
        return;
    L6:
        if (this.K != null) goto L8;
        this.K = new com.yy.framework.core.ui.dialog.frame.h(this.s.getDialogContext());
    L8:
        com.yy.hiyo.wallet.prop.gift.statis.a.d();
        com.yy.hiyo.wallet.ad.m r0 = new com.yy.hiyo.wallet.ad.m.a(this.s.getDialogContext(), new c(this)).n();
        this.K.x(r0);
    }

    private void q1() {
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 == null) goto L6;
        r0.h1();
        return;
    }

    public static /* synthetic */ void r(s r0, ActivityActionList r1) {
        r0.s1(r1);
    }

    private void r1(final GiftPanelAction r2) {
        com.yy.hiyo.wallet.base.b r0 = this.H;
        if (r0 != null) goto L5;
    L7:
        com.yy.base.taskexecutor.u.W(new o(this, r2));
        return;
    L5:
        if (r0.tj() == false) goto L7;
    }

    public static /* synthetic */ void s(s r0, List r1) {
        r0.W0(r1);
    }

    private boolean s0(Map<String, List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>>> r3, String r4) {
        List<List<com.yy.hiyo.wallet.prop.common.pannel.bean.c>> r5 = r3.get(r4);
        if (r5 != null) goto L5;
    L8:
        return false;
    L5:
        if (r5.size() <= 0) goto L8;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r6 = r5.get(0).get(0);
        getData().setSelectDefaultGift(true);
        l1(r6);
        this.A = new com.yy.hiyo.wallet.prop.common.pannel.bean.e(r6, 0, 0, 0);
        return true;
    }

    private void s1(ActivityActionList r4) {
        com.yy.base.logger.m.l("_GiftPanelPresenter", "updateGifAboveActivityEntry roomId %s, roomTag: %s, action %s, view %s", new Object[]{getRoomId(), this.c, r4, this.s});
        if (r4 != null) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(r4.list) == true) goto L13;
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 == null) goto L12;
        r0.H5(r4.list, getRoomId());
        return;
    L12:
        return;
    }

    private void t1(ActivityActionList r5) {
        com.yy.base.logger.m.l("_GiftPanelPresenter", "updateGifDialogEntry roomId %s, roomTag: %s, action %s, view %s", new Object[]{getRoomId(), this.c, r5, this.s});
        if (r5 == null) goto L9;
        List<ActivityAction> r0 = r5.list;
        if (r0 == null) goto L9;
        if (r0.size() <= 0) goto L9;
        ActivityAction r6 = r5.list.get(0);
    L10:
        this.d = r6;
        return;
    L9:
        r6 = null;
        goto L10
    }

    public static /* synthetic */ void u(s r0, long r1, ActivityActionList r3) {
        r0.O0(r1, r3);
    }

    @WorkerThread
    private void u1(ActivityActionList r3) {
        int r0 = this.f.size();
        this.f.clear();
        if (r3 == null) goto L14;
        List<ActivityAction> r1 = r3.list;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.size() <= 0) goto L16;
        this.f.addAll(r3.list);
        if (r0 == 0) goto L11;
        return;
    L11:
        if (this.f.size() <= 0) goto L18;
        com.yy.base.logger.m.l("_GiftPanelPresenter", "updateGifTabEntry handleGiftData", new Object[0]);
        g();
        return;
    L18:
        return;
    L16:
        return;
    }

    public static /* synthetic */ void v(s r0, com.yy.hiyo.wallet.prop.common.pannel.bean.c r1) {
        r0.S0(r1);
    }

    private void v1(com.yy.hiyo.wallet.prop.common.pannel.bean.c r3) {
        this.a.setMSelectedGift(r3);
        if (r3 == null) goto L6;
        this.a.updateCachePageSelectItem(r3);
        ((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.expiration.a.class)).uB(r3.f());
        return;
    }

    public static /* synthetic */ void w(s r0) {
        r0.P0();
    }

    private String w0(ActivityAction r4) {
        return "act_tab" + r4.id;
    }

    @MainThread
    private void w1(List<String> r3) {
        getData().setJumpTabType(x0());
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 == null) goto L5;
        r0.C1();
    L5:
        i1(r3);
        D0();
    }

    public static /* synthetic */ void x(s r0, GetPropsPartsResult.PropsPart r1, String r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        r0.N0(r1, r2, r3);
    }

    private String x0() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getMSelectedGift();
        if (this.a.getMH5SelectPropId() <= 0) goto L8;
        if (r0 == null) goto L8;
        return r0.p();
    L8:
        if (this.f.size() <= 0) goto L18;
        Iterator<ActivityAction> r1 = this.f.iterator();
    L11:
        if (r1.hasNext() == false) goto L18;
        String r2 = w0(r1.next());
        if (this.w.c(r2) == true) goto L11;
        if (getData().getMActBannerGiftTabMap().containsKey(r2) == false) goto L11;
        return r2;
    L18:
        return this.k;
    }

    public static /* synthetic */ void y(String r0) {
        R0(r0);
    }

    private String y0() {
        return this.g.e().getBehavior().getGameId();
    }

    public static /* synthetic */ void z(s r0, ActivityActionList r1) {
        r0.t1(r1);
    }

    public View B0() {
        return this.s.getSendPropView();
    }

    public boolean C0(String r3) {
        Iterator<GiftExpandInfo.GiftPanelTabInfo> r0 = getData().getALlGiftTabList().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r3.equals(r0.next().getTabId()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void D4() {
        com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r0 = this.D;
        if (r0 == null) goto L6;
        r0.x();
        return;
    }

    public void E0(Context r2) {
        YYSvgaImageView r0 = new YYSvgaImageView(r2);
        this.E = r0;
        r0.setCallback(new g(this));
    }

    public boolean H0() {
        if (this.g.e().getBehavior().l() != 19) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void Ka(com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r2) {
        com.yy.hiyo.wallet.prop.common.pannel.ui.holder.g r0 = this.D;
        if (r0 == null) goto L6;
        if (r0 == r2) goto L6;
        r0.x();
        this.D.K();
    L6:
        this.D = r2;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public String O9(String r4) {
        Iterator<GiftExpandInfo.GiftPanelTabInfo> r0 = getData().getALlGiftTabList().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        GiftExpandInfo.GiftPanelTabInfo r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.getTabId() == null) goto L4;
        if (r1.getTabId().equals(r4) == false) goto L4;
        return r1.getTabName();
    L14:
        if ("packet".equals(r4) == true) goto L16;
        int r5 = R.string.tips_gift_panel_default_tab;
    L21:
        return x0.k(r5);
    L16:
        if (getData() != null) goto L18;
        return "";
    L18:
        if (getData().getUserNewUI() == false) goto L33;
        r5 = R.string.tips_gift_panel_parcel_tab;
        goto L21
    L33:
        return "";
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public SVGAImageView R4() {
        return this.E;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public boolean V0() {
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.V0();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a
    public void a() {
        com.yy.base.logger.m.l("_GiftPanelPresenter", "openRecharge", new Object[0]);
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putString("gid", this.m);
        r2.putString("gameId", this.m);
        r2.putString("roomId", getRoomId());
        y r3 = this.g;
        if (r3 == null) goto L5;
        int r4 = r3.s();
        r2.putInt("plugin_type", this.g.e().getBehavior().l());
        r2.putBoolean("is_on_seat", this.g.e().getBehavior().R());
    L7:
        if (z0() != 19) goto L9;
        int r5 = 1005;
        com.yy.hiyo.wallet.pay.stats.a.u(1005);
    L10:
        r2.putInt("fromType", r5);
        r2.putInt("recharge_dialog_act_type", 2);
        if (r4 != 1826) goto L13;
        boolean r6 = true;
    L14:
        r2.putBoolean("crystal_tab", r6);
        ActivityAction r7 = this.d;
        if (r7 != null) goto L17;
    L25:
        r1.setData(r2);
        r1.what = com.yy.appbase.a.a;
        com.yy.framework.core.v.r().v(r1);
        ((com.yy.hiyo.wallet.base.revenue.moneyreport.a) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class)).Ne(ViewType.TYPE_DIAMOND_RECHARGE, "", "", getRoomId());
        return;
    L17:
        if (r7.isH5BigPage == true) goto L25;
        if (z0() == 19) goto L25;
        r2.putSerializable("activity_action", this.d);
        Map<String, String> r8 = this.d.actExtraInfos;
        if (r8 == null) goto L25;
        if (r8.containsKey("selectTab") == false) goto L25;
        String r9 = this.d.actExtraInfos.get("selectTab");
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "index=%s", new Object[]{r9});
        r2.putBoolean("is_select_activity", "1".equals(r9));
        goto L25
    L13:
        r6 = false;
        goto L14
    L9:
        r5 = 3;
        goto L10
    L5:
        r4 = 1805;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void b7(boolean r2, boolean r3, String r4) {
        y r0 = this.g;
        if (r0 == null) goto L9;
        r0.C(r2, r3, r4);
        com.yy.hiyo.wallet.prop.gift.data.bean.b r5 = this.r;
        if (r5 == null) goto L9;
        com.yy.hiyo.wallet.prop.common.pannel.c r6 = this.s;
        if (r6 == null) goto L9;
        r6.I0(r5);
    L9:
        e1(true);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a
    public void c() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getMSelectedGift();
        com.yy.hiyo.wallet.prop.common.pannel.c r1 = this.s;
        if (r1 == null) goto L10;
        if (r0 == null) goto L10;
        DiyGiftPresenter r2 = this.C;
        if (r2 == null) goto L10;
        r2.c0(r1.getPanelContainer(), this.s.getGiftPanelButtonContainer(), this.s.getGiftPanelButtonView(), r0, this.g.e().getChannelId());
        com.yy.hiyo.wallet.prop.gift.statis.a.g(r0.o());
        return;
    L10:
        com.yy.base.logger.m.d("_GiftPanelPresenter", "showDiyGiftEditPanel error!", new Object[0]);
    }

    public void c1(String r2) {
        this.w.a(r2);
        if (p1.k(r2, this.k) == false) goto L6;
        this.k = "";
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public void d(com.yy.hiyo.wallet.prop.gift.data.bean.b r2) {
        com.yy.hiyo.wallet.prop.common.pannel.c r0 = this.s;
        if (r0 != null) goto L5;
    L7:
        this.r = r2;
        return;
    L5:
        if (r0.Q1() == false) goto L7;
        this.s.I0(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public void destroy() {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "destroy isAnimating %b, isShowWithAnim %b", new Object[]{Boolean.valueOf(this.s.isAnimating()), Boolean.valueOf(this.s.V0())});
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).Xi(this.P);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).S7(this.u);
        this.a.setMSelectedGift(null);
        this.v.q();
        com.yy.hiyo.wallet.prop.gift.ui.activitygift.greetingcard.a r0 = this.t;
        if (r0 != null) goto L5;
    L7:
        this.i.s();
        this.s.hide();
        return;
    L5:
        if (r0.isShowing() == false) goto L7;
        this.t.dismiss();
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> e() {
        return this.v.e();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> f() {
        return this.M;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public void g() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.prop.common.pannel.d(this));
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public GiftPanelData getData() {
        return this.a;
    }

    public String getRoomId() {
        return this.a.getRoomId();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> h() {
        return this.L;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public void i(ShowGiftPanelParam r6, String r7) {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "showGiftPanel, param : %s", new Object[]{r6});
        if (this.s != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        this.m = r7;
        this.k = r6.getGiftTab();
        if (this.s.V0() == false) goto L10;
    L17:
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "showGiftPanel, isGiftPanelShow = %s, isAnimating = %s", new Object[]{Boolean.valueOf(this.s.V0()), Boolean.valueOf(this.s.isAnimating())});
        if (r6.getPropId() <= 0) goto L21;
        l1(null);
        this.a.setMH5SelectPropId(r6.getPropId());
        this.y = r6.isSelectPropPacketTab();
        A0(this.a.getMCacheAllGiftByTabMap());
        this.s.x8(x0());
        return;
    L21:
        return;
    L10:
        if (this.s.isAnimating() == true) goto L17;
        this.v.y(r6, r7);
        this.s.showLoading();
        if (r6.getPropId() <= 0) goto L15;
        this.a.setMH5SelectPropId(r6.getPropId());
        this.y = r6.isSelectPropPacketTab();
        l1(null);
    L15:
        this.s.X7(r7, getRoomId(), r6);
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).YC(zc.c.a(), null);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public void j() {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "hideGiftPanel", new Object[0]);
        this.v.s();
        com.yy.hiyo.wallet.prop.common.pannel.c r1 = this.s;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.V0() == true) goto L8;
    L12:
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "hideGiftPanel, isGiftPanelShow = %s, isAnimating = %s", new Object[]{Boolean.valueOf(this.s.V0()), Boolean.valueOf(this.s.isAnimating())});
        return;
    L8:
        if (this.s.isAnimating() == true) goto L12;
        this.a.setMH5SelectPropId(0);
        this.y = false;
        this.s.hide();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.z
    public CopyOnWriteArrayList<GiftItemInfo> k() {
        return this.a.getMGiftList();
    }

    public void k1(GiftHandlerParam r5) {
        this.B = !com.yy.hiyo.wallet.base.action.c.i(r5.getRoomTag(), this.c);
        this.c = r5.getRoomTag();
        this.n = r5.getAnchorUid();
        com.yy.base.logger.m.l("_GiftPanelPresenter", "setRoomInfo roomId %s, roomTag %s forceReqBanner %s", new Object[]{getRoomId(), Integer.valueOf(z0()), Boolean.valueOf(this.B)});
        if (this.u != null) goto L5;
        this.u = new a(this);
    L5:
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.e.class)).o9(this.u);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a
    public void l(int r12, @androidx.annotation.Nullable GetPropsPartsResult.PropsPart r13, @androidx.annotation.Nullable String r14, @androidx.annotation.Nullable com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r15) {
        this.b = r12;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getMSelectedGift();
        com.yy.hiyo.wallet.prop.gift.statis.a.t0();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        return;
    L6:
        if (this.g == null) goto L53;
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "sendGifts,  mSelectedGift : %s,number :%s", new Object[]{r0, Integer.valueOf(r12)});
        if (r0 != null) goto L13;
        Context r16 = com.yy.base.g.b;
        int r17 = R.string.tips_no_select_gift;
    L10:
        ToastUtils.q(r16, x0.k(r17), 0);
        return;
    L13:
        if (this.v.e().size() > 0) goto L16;
        r16 = com.yy.base.g.b;
        r17 = R.string.tips_new_error_send_gift_reciver_empty;
        goto L10
    L16:
        if (this.v.g().size() > 0) goto L18;
    L51:
        r16 = com.yy.base.g.b;
        r17 = R.string.tips_no_user_on_seat;
        goto L10
    L18:
        if (this.v.g().get(0) == null) goto L51;
        if (g0() == true) goto L24;
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "sendGifts can not send to self", new Object[0]);
        r16 = com.yy.base.g.b;
        r17 = R.string.tips_gift_banned_send;
        goto L10
    L24:
        if (r0.t() != 21) goto L26;
    L28:
        boolean r10 = false;
    L30:
        if (r0.t() != 13) goto L32;
        n1(r0);
        return;
    L32:
        f1(r13);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r1 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(this.v.e(), r0.f(), getData().getMPanelFrom(), r12, r10);
        if (r0.t() != 36) goto L35;
        W(r15, r1);
    L35:
        if (r15 == null) goto L37;
        r1.p(r15);
    L37:
        if (r13 == null) goto L40;
        if (r14 == null) goto L40;
        r1.s("" + r13.getPartId());
        r1.q(r14);
    L40:
        com.yy.hiyo.wallet.prop.common.pannel.bean.e r18 = this.A;
        if (r18 == null) goto L46;
        if (r18.a().o() != r0.o()) goto L46;
        r1.v(this.A.d());
        r1.t(this.A.b());
        r1.u(this.A.c());
    L46:
        if (r0.t() != 32) goto L50;
        if (r15 != null) goto L49;
        r1.p(this.g.e().getBehavior().o());
    L49:
        r1.r(this.g.e().getBehavior().n());
    L50:
        this.g.c(r1);
        return;
    L26:
        if (r0.t() == 20) goto L28;
        r10 = true;
        goto L30
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public boolean o4(String r2) {
        if (this.x.c(r2) == false) goto L6;
        return false;
    L6:
        this.x.a(r2);
        return true;
    }

    @KvoMethodAnnotation(name = "kvo_act_revenue", sourceClass = ActRevenueData.class, thread = 1)
    public void onActWebDataUpdate(com.yy.base.event.kvo.b r2) {
        List r3 = (List) r2.o();
        if (r3 != null) goto L5;
    L9:
        GiftPanelData r4 = getData();
        GiftPanelAction r0 = null;
    L10:
        r4.setGiftAction(r0);
        return;
    L5:
        if (r3.isEmpty() == true) goto L9;
        if (this.H == null) goto L9;
        r4 = getData();
        r0 = this.H.M().getRechargeActData();
        goto L10
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void onPanelHidden() {
        getData().setSelectDefaultGift(false);
        getData().getMCacheAllGiftByPropIdMap().clear();
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = getData().getMSelectedGift();
        if (r0 == null) goto L5;
        r0.w(true);
    L5:
        this.v.s();
        y r1 = this.g;
        if (r1 == null) goto L8;
        r1.onPanelHidden();
    L8:
        this.r = null;
        e1(false);
    }

    @KvoMethodAnnotation(name = "kvo_current_tab_pos", sourceClass = GiftPanelData.class, thread = 1)
    public void onTabPosUpdate(com.yy.base.event.kvo.b r1) {
        j1();
        g1();
        c1(getData().getCurrentTabType());
    }

    public View q0() {
        return this.s.getCurrencyView();
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        j0();
        k0();
        ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class)).md(false);
        m0();
        p0();
        l0();
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.prop.common.pannel.j(this));
        getData().setSelectCount(1);
    }

    @androidx.annotation.Nullable
    public View t0() {
        w r0 = getData().getGiftItemPanelList().get(getData().getCurrentTabType());
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getFirstPropView();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void ue(com.yy.hiyo.wallet.prop.common.pannel.bean.c r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.wallet.prop.gift.statis.a.w(getRoomId(), String.valueOf(r7.o()));
        d1(r7);
        boolean r1 = false;
        this.a.setMH5SelectPropId(0);
        this.y = false;
        l1(r7);
        this.A = new com.yy.hiyo.wallet.prop.common.pannel.bean.e(r7, getData().getCurrentGiftTabPos(), getData().getSecondSelectTabPosition(), r7.m());
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "setSelectedGift : %s", new Object[]{Integer.valueOf(r7.o())});
        int r2 = getData().getSelectCount();
        ArrayList<GiftItemInfo.Number> r3 = r7.l();
        if (com.yy.base.utils.r.f(r3) == true) goto L17;
        int r4 = 0;
    L8:
        if (r4 >= r3.size()) goto L15;
        GiftItemInfo.Number r5 = r3.get(r4);
        if (r5 == null) goto L14;
        if (r2 != r5.getNumber()) goto L14;
        com.yy.base.logger.m.l("_GiftPanelPresenter", "onClickGift %s, select: %d", new Object[]{r7, Integer.valueOf(r2)});
        r1 = true;
    L14:
        r4 = r4 + 1;
    L15:
        if (r1 == true) goto L17;
        getData().setSelectCount(1);
    L17:
        getData().refreshSelectGift();
        v9();
    }

    @androidx.annotation.Nullable
    public View v0() {
        return this.s.getFirstReceiverView();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public void v9() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = getData().getMSelectedGift();
        if (r0 == null) goto L6;
        this.v.A(r0.f());
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.b
    public z w9() {
        return this;
    }

    public int z0() {
        return this.a.getRoomMode();
    }
}
