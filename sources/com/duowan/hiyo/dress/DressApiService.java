package com.duowan.hiyo.dress;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.DressMonitor;
import com.duowan.hiyo.dress.innner.business.page.guide.DressSaveGuidePresenter;
import com.duowan.hiyo.dress.innner.business.page.service.DressPageService;
import com.duowan.hiyo.dress.innner.business.send.services.DressSendService;
import com.duowan.hiyo.dress.innner.resource.DressResourceManager;
import com.duowan.hiyo.dress.innner.service.DressDataService;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.GetConfigRes;
import net.ihago.money.api.dressup.RefreshTabNotify;
import net.ihago.money.api.dressup.UserDressing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressApiService implements com.duowan.hiyo.dress.base.b {

    @NotNull
    public static final a q = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private Stack<com.duowan.hiyo.dress.base.bean.d> b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final List<Function1<DressUpListInfo, Unit>> k;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c l;

    @Nullable
    private GetConfigRes m;

    @Nullable
    private Function1<? super Integer, Unit> n;

    @NotNull
    private Function0<Unit> o;

    @Nullable
    private DressSaveGuidePresenter p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ DressApiService a;

        b(DressApiService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 0;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r3) {
            Intrinsics.checkNotNullParameter(r3, "task");
            if (DressApiService.n(this.a) != null) goto L5;
            return;
        L5:
            if (DressApiService.h(this.a) == null) goto L9;
            DressApiService r4 = this.a;
            GetConfigRes r0 = DressApiService.n(r4);
            Intrinsics.e(r0);
            Function1 r1 = DressApiService.h(this.a);
            Intrinsics.e(r1);
            DressApiService.y(r4, r0, r1);
            return;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.k();
        }
    }

    static {
        q = new a(null);
    }

    public DressApiService(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = new Stack();
        this.c = kotlin.k.b(DressApiService$pageService$2.INSTANCE);
        this.d = kotlin.k.b(DressApiService$dataService$2.INSTANCE);
        this.f = kotlin.k.b(DressApiService$sendService$2.INSTANCE);
        this.g = kotlin.k.b(DressApiService$collectService$2.INSTANCE);
        this.h = kotlin.k.b(DressApiService$makeUpService$2.INSTANCE);
        this.i = kotlin.k.b(new DressApiService$dialogLinkManager$2(this));
        this.j = kotlin.k.b(new DressApiService$userDressChangedNotify$2(this));
        this.k = new ArrayList();
        this.o = new DressApiService$timeoutRunnable$1(this);
    }

    private final void A(final String r3, final Function2<? super Integer, ? super Integer, Unit> r4) {
        D().i0(r3, new DressApiService$fetchConfig$1(this, r4, r3));
    }

    private final com.duowan.hiyo.dress.base.c C() {
        return (com.duowan.hiyo.dress.base.c) this.g.getValue();
    }

    private final DressDataService D() {
        return (DressDataService) this.d.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h E() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.i.getValue();
    }

    private final DressPageService H() {
        return (DressPageService) this.c.getValue();
    }

    private final DressSendService J() {
        return (DressSendService) this.f.getValue();
    }

    private final DressApiService$userDressChangedNotify$2.a K() {
        return (DressApiService$userDressChangedNotify$2.a) this.j.getValue();
    }

    private final void N(final UserDressing r4) {
        D().E(r.e(r4), new DressApiService$notifyUserDressChanged$1(this, r4));
    }

    private final void O(final List<DressUpItem> r9, final Function1<? super Map<DressUpItem, CommodityItem>, Unit> r10) {
        if (r9.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        final LinkedHashMap r1 = new LinkedHashMap();
        Iterator<T> r2 = r9.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        DressUpItem r3 = (DressUpItem) r2.next();
        r0.add(new com.duowan.hiyo.virtualmall.resource.a(r3.getId(), r3.getCategory()));
        r1.put(r3, null);
        goto L7
    L9:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r0, false, new DressApiService$obtainCommodityInfo$2(r10, r1, r9), new DressApiService$obtainCommodityInfo$3(r10, r1, r9));
    }

    private final void R(RefreshTabNotify r8) {
        com.yy.base.logger.m.l("FTDressApiService", "refreshMallTab " + r8.categories, new Object[0]);
        List<Integer> r9 = r8.categories;
        Intrinsics.checkNotNullExpressionValue(r9, "refreshTab.categories");
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Integer r0 = (Integer) r10.next();
        DressDataService r1 = D();
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        com.duowan.hiyo.dress.innner.service.o.a.c(r1, r0.intValue(), false, null, 6, null);
        goto L4
    }

    private final void S(String r3, final int r4, final Function2<? super Integer, ? super Integer, Unit> r5) {
        D().q0(r3, r4, new DressApiService$setGender$1(r5, r4));
    }

    private final void T(GetConfigRes r4, final Function1<? super Integer, Unit> r5) {
        final Function0<Unit> r0 = this.o;
        com.yy.base.taskexecutor.u.Z(new com.duowan.hiyo.dress.b(r0));
        com.yy.hiyo.channel.guide.callback.c r1 = this.l;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L11;
        com.yy.base.logger.m.l("FTDressApiService", "showGenderDialog return", new Object[0]);
        this.m = r4;
        this.n = r5;
        final Function0<Unit> r6 = this.o;
        com.yy.base.taskexecutor.u.X(new c(r6), 20000);
        return;
    L11:
        Context r3 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "env.context");
        final com.duowan.hiyo.dress.innner.business.page.dialog.d r7 = new com.duowan.hiyo.dress.innner.business.page.dialog.d.a(r3).k(R.string.dress_change_gender_complete, new d()).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r7.B(r4);
        r7.l(new e(r7, r5));
        E().x(r7);
        com.duowan.hiyo.dress.innner.a.a.c();
        return;
    L5:
        if (r1.a() != true) goto L7;
        goto L7
    }

    private static final void W(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void X(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void Y(View r0) {
    }

    private static final void Z(com.duowan.hiyo.dress.innner.business.page.dialog.d r0, Function1 r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "$callback");
        int r3 = r0.y();
        r1.invoke(Integer.valueOf(r3));
        com.duowan.hiyo.dress.innner.a.a.b(r3);
    }

    public static /* synthetic */ void b(Function0 r0) {
        X(r0);
    }

    public static /* synthetic */ void c(com.duowan.hiyo.dress.innner.business.page.dialog.d r0, Function1 r1, DialogInterface r2) {
        Z(r0, r1, r2);
    }

    public static /* synthetic */ void d(View r0) {
        Y(r0);
    }

    public static /* synthetic */ void e(Function0 r0) {
        W(r0);
    }

    public static final /* synthetic */ void f(DressApiService r0, String r1, Function2 r2) {
        r0.A(r1, r2);
    }

    public static final /* synthetic */ Function1 h(DressApiService r0) {
        return r0.n;
    }

    public static final /* synthetic */ List i(DressApiService r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.framework.core.m l(DressApiService r0) {
        return r0.a;
    }

    public static final /* synthetic */ GetConfigRes n(DressApiService r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c p(DressApiService r0) {
        return r0.l;
    }

    public static final /* synthetic */ void q(DressApiService r0, UserDressing r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ void s(DressApiService r0, RefreshTabNotify r1) {
        r0.R(r1);
    }

    public static final /* synthetic */ void t(DressApiService r0, Function1 r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void u(DressApiService r0, String r1, int r2, Function2 r3) {
        r0.S(r1, r2, r3);
    }

    public static final /* synthetic */ void v(DressApiService r0, GetConfigRes r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void x(DressApiService r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void y(DressApiService r0, GetConfigRes r1, Function1 r2) {
        r0.T(r1, r2);
    }

    private final void z(final UserInfoKS r3, final String r4, final Function2<? super Integer, ? super Integer, Unit> r5) {
        D().cm(new DressApiService$check$1(r3, this, r4, r5));
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void Bp(@NotNull List<DressUpItem> r2, @NotNull Function1<? super Map<DressUpItem, CommodityItem>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "dressList");
        Intrinsics.checkNotNullParameter(r3, "callback");
        O(r2, r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void FF(int r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r6, "resource");
        com.yy.base.logger.m.d("FTDressApiService", "dressResourceFail code: " + r4 + ", msg: " + r5 + ", resource: " + r6, new Object[0]);
        if (r4 != 404) goto L5;
        DressResourceManager.a.s(r6);
    L5:
        DressMonitor.INSTANCE.dressResourceFail(r4, r6, r5);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void Fx(final long r9, @NotNull final com.yy.base.callback.a<Long> r11) {
        Intrinsics.checkNotNullParameter(r11, "callback");
        ArrayList r3 = new ArrayList();
        r3.add(Long.valueOf(r9));
        com.duowan.hiyo.dress.base.b.a.a(this, "", r3, false, new DressApiService$hasMount$1(r11, r9), 4, null);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void Iy(@NotNull Function1<? super DressUpListInfo, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        if (this.k.isEmpty() == false) goto L5;
        com.yy.hiyo.proto.r.o().B(K());
    L5:
        this.k.add(r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void PN(long r2, int r4, @NotNull com.yy.base.callback.a<com.duowan.hiyo.dress.base.bean.j> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        D().PN(r2, r4, r5);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void QN() {
        DressSaveGuidePresenter r0 = this.p;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        this.p = null;
    }

    @Override // com.duowan.hiyo.dress.base.b
    @NotNull
    public DressResourceInfo X7(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        return DressResourceManager.a.B(r2);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void Xz(@NotNull String r2, @NotNull List<Long> r3, boolean r4, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpListInfo>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "uids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        D().Xz(r2, r3, r4, r5);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public boolean Yc() {
        return H().Yc();
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void aD(@NotNull String r4, @Nullable final Function2<? super Integer, ? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("FTDressApiService", "checkGender cid " + r4, new Object[0]);
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        this.l = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new b(this));
        z(r0, r4, new DressApiService$checkGender$2(r5, this));
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void bc(@Nullable Function2<? super Integer, ? super String, Unit> r1) {
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void c2(@NotNull com.duowan.hiyo.dress.base.bean.b r2, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.bean.c, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        D().c2(r2, r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void e1(@Nullable DressCustomizationOperationInfo r2) {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).e1(r2);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void gw(@NotNull com.duowan.hiyo.dress.base.bean.g r4) {
        Intrinsics.checkNotNullParameter(r4, "params");
        if (((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Yc() == true) goto L5;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "game/openDressPanel?category=" + r4.b() + "&tabId=" + r4.k() + "&secondTabId=" + r4.g() + "&dressId=" + r4.d() + "&isMeTab=" + r4.m() + "&isWear=" + r4.n() + "&isAllTab=" + r4.l() + "&source=" + r4.h() + "&actId=" + r4.a() + "&suitList=" + r4.i());
        return;
    L5:
        s0(r4);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void ht(long r1, @NotNull com.yy.base.callback.a<com.duowan.hiyo.dress.base.bean.j> r3) {
        com.duowan.hiyo.dress.base.b.a.b(this, r1, r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void hw(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        com.yy.base.logger.m.l("FTDressApiService", "onGameDestroy sessionId: " + r5, new Object[0]);
        if (this.b.isEmpty() == false) goto L5;
    L10:
        D().K().removeAllCacheExcludeMyself();
        J().Ux();
        C().Ux();
        return;
    L5:
        if (Intrinsics.c(this.b.pop().b(), r5) == false) goto L10;
        if ((!this.b.isEmpty()) == false) goto L10;
        com.yy.base.logger.m.l("FTDressApiService", "onGameDestroy gameStack isNotEmpty, return", new Object[0]);
    }

    @Override // com.duowan.hiyo.dress.base.b
    @NotNull
    public List<DressResourceInfo> l2(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "urls");
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(X7((String) r4.next()));
        goto L4
    L6:
        return r0;
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void nh(@NotNull final Function1<? super DressUpListInfo, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        r.H(this.k, new DressApiService$removeDressChangedListener$1(r3));
        if (this.k.isEmpty() == false) goto L6;
        com.yy.hiyo.proto.r.o().S(K());
        return;
    }

    @Override // com.duowan.hiyo.dress.base.b
    @NotNull
    public com.duowan.hiyo.dress.base.dresspage.c rd(@NotNull com.duowan.hiyo.dress.base.dresspage.a r2, @NotNull com.duowan.hiyo.dress.base.dresspage.b r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "appHandle");
        return H().rd(r2, r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void rr(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r2, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super List<DressUpInfo>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "idKeys");
        Intrinsics.checkNotNullParameter(r3, "callback");
        D().rr(r2, r3);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public boolean s0(@NotNull com.duowan.hiyo.dress.base.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
        return ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).s0(r2);
    }

    @Override // com.duowan.hiyo.dress.base.b
    @NotNull
    public com.duowan.hiyo.dress.base.bean.e sN() {
        return ud().a();
    }

    @Override // com.duowan.hiyo.dress.base.b
    @NotNull
    public com.duowan.hiyo.dress.base.bean.d ud() {
        if (this.b.isEmpty() == false) goto L6;
        com.yy.base.logger.m.d("FTDressApiService", "getCurrentDressGameInfo gameStack empty!", new Object[0]);
        boolean r0 = com.yy.base.g.a;
        return new com.duowan.hiyo.dress.base.bean.d("", new com.duowan.hiyo.dress.base.bean.e());
    L6:
        com.duowan.hiyo.dress.base.bean.d r1 = this.b.peek();
        Intrinsics.checkNotNullExpressionValue(r1, "gameStack.peek()");
        return r1;
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void uf() {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).b();
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void va(@NotNull Context r8, @NotNull String r9, @NotNull String r10, @NotNull Function1<? super Integer, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "cid");
        Intrinsics.checkNotNullParameter(r10, "gid");
        Intrinsics.checkNotNullParameter(r11, "dismissListener");
        if (this.p != null) goto L5;
        this.p = new DressSaveGuidePresenter();
    L5:
        DressSaveGuidePresenter r1 = this.p;
        Intrinsics.e(r1);
        r1.h(r8, r9, r10, "3", r11);
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void y0() {
        H().y0();
    }

    @Override // com.duowan.hiyo.dress.base.b
    public void yv(@NotNull String r5, @NotNull com.duowan.hiyo.dress.base.bean.e r6) {
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("FTDressApiService", "onGameLoad sessionId: " + r5 + ", gid: " + r6.b(), new Object[0]);
        if (this.b.isEmpty() == false) goto L6;
        D().A();
        D().k0(null);
        J().cs();
        C().cs();
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L8;
        this.b.push(new com.duowan.hiyo.dress.base.bean.d(r5, r6));
        return;
    L8:
        com.yy.base.logger.m.d("FTDressApiService", "onGameLoad sessionId is empty!", new Object[0]);
    }
}
