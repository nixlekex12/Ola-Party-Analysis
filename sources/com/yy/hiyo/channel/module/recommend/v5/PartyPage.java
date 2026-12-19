package com.yy.hiyo.channel.module.recommend.v5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.m;
import com.yy.appbase.common.n;
import com.yy.appbase.recommend.bean.r;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.channel.base.bean.l;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.module.recommend.base.p;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.databinding.j2;
import com.yy.hiyo.channel.module.recommend.v2.data.DataFetcher;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import com.yy.hiyo.channel.module.recommend.v2.main.ChannelListPresenter;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class PartyPage extends CommonStatusLayout implements com.yy.hiyo.channel.module.recommend.v3.base.a {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final j2 c;

    @NotNull
    private List<com.yy.hiyo.channel.module.recommend.v3.base.b> d;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v3.base.b f;
    private boolean g;

    @Nullable
    private ChannelListPresenter h;
    private int i;

    @Nullable
    private u<m<List<r>>> j;

    @Nullable
    private u<com.yy.hiyo.channel.module.recommend.v6.b> k;
    private boolean l;

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ PartyPage a;

        a(PartyPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            PartyPage.xc(this.a, r2);
        }
    }

    public static final class b implements com.yy.weight.tablayout.e {
        final /* synthetic */ PartyPage a;

        b(PartyPage r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r4) {
            com.yy.hiyo.channel.module.recommend.v3.base.b r5 = PartyPage.uc(this.a);
            if (r5 == null) goto L6;
            com.yy.appbase.recommend.base.a.C0758a.g(r5, null, false, 1, null);
            return;
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r1) {
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ PartyPage a;

        public c(PartyPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.channel.module.recommend.v3.base.b r0 = PartyPage.uc(this.a);
            if (r0 == null) goto L6;
            r0.onPageShown();
            return;
        }
    }

    public PartyPage(@NotNull Context r4, @NotNull com.yy.hiyo.mvp.base.h r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        j2 r9 = j2.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, PagePartyBinding::inflate)");
        this.c = r9;
        this.d = new ArrayList();
        this.h = (ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class);
        this.i = -1;
        PageSpeedMonitor r10 = PageSpeedMonitor.a;
        r10.b("party");
        setNavIconVisible(false);
        com.yy.hiyo.channel.module.recommend.v3.base.b r11 = this.f;
        if (r11 == null) goto L10;
        r11.setFollowCallback(this);
    L10:
        Fc();
        Vc();
        Bc();
        if (this.k != null) goto L14;
        this.k = new com.yy.hiyo.channel.module.recommend.v5.a(this);
    L14:
        if (this.k == null) goto L20;
        ChannelListPresenter r12 = this.h;
        if (r12 == null) goto L20;
        t<com.yy.hiyo.channel.module.recommend.v6.b> r13 = r12.nf();
        if (r13 == null) goto L20;
        com.yy.hiyo.mvp.base.i r0 = this.a.G2();
        u<com.yy.hiyo.channel.module.recommend.v6.b> r1 = this.k;
        Intrinsics.e(r1);
        r13.j(r0, r1);
    L20:
        r10.a("party");
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r14 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r9 = j2.b(r14, this);
        goto L7
    }

    private final void Bc() {
        setRequestCallback(new com.yy.hiyo.channel.module.recommend.v5.b(this));
        setNoDataCallback(new com.yy.hiyo.channel.module.recommend.v5.c(this));
    }

    private static final void Cc(PartyPage r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.refreshData();
    }

    private static final void Ec(PartyPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.refreshData();
    }

    private final void Fc() {
        showLoading();
        this.c.b.f(false);
        this.c.b.addOnPageChangeListener(new a(this));
        this.c.c.getBinding().c.setOnTabSelectListener(new b(this));
        if (this.j != null) goto L6;
        final WeakReference r0 = new WeakReference(this);
        this.j = new d(r0);
    L6:
        if (this.j == null) goto L9;
        LiveData<m<List<r>>> r1 = com.yy.hiyo.channel.module.recommend.v6.f.a.a();
        com.yy.hiyo.mvp.base.i r2 = this.a.G2();
        u<m<List<r>>> r3 = this.j;
        Intrinsics.e(r3);
        r1.j(r2, r3);
        return;
    }

    private static final void Ic(WeakReference r1, m r2) {
        Intrinsics.checkNotNullParameter(r1, "$partyPageWeak");
        PartyPage r3 = (PartyPage) r1.get();
        if (r3 == null) goto L6;
        r3.Oc(r2);
        return;
    }

    private final void Jc() {
        com.yy.base.logger.m.l("PartyPageTAG", "loadFollowers", new Object[0]);
        p.a.a(com.yy.hiyo.channel.module.recommend.v3.data.a.a, null, false, 2, null);
    }

    private final void Kc() {
        com.yy.hiyo.channel.module.recommend.v3.base.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.onPageHide();
        return;
    }

    private final void Mc() {
        com.yy.hiyo.channel.module.recommend.v3.base.b r0 = this.f;
        if (r0 == null) goto L5;
        r0.onPageShow();
    L5:
        com.yy.base.taskexecutor.u.X(new c(this), 0);
    }

    private final void Nc(int r3) {
        if (this.i != r3) goto L5;
        return;
    L5:
        boolean r0 = false;
        if (r3 >= 0) goto L8;
    L10:
        if (r0 == true) goto L12;
        return;
    L12:
        Kc();
        this.i = r3;
        com.yy.hiyo.channel.module.recommend.v3.base.b r4 = this.d.get(r3);
        this.f = r4;
        if (r4 == null) goto L15;
        r4.setFollowCallback(this);
    L15:
        Mc();
        return;
    L8:
        if (r3 >= this.d.size()) goto L10;
        r0 = true;
        goto L10
    }

    private final void Oc(final m<List<r>> r4) {
        this.i = -1;
        Runnable r0 = new e(this, r4);
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r5 instanceof l) == false) goto L5;
        l r6 = (l) r5;
    L6:
        boolean r1 = true;
        if (r6 == null) goto L13;
        ChannelCommonConfig r7 = r6.c();
        if (r7 == null) goto L13;
        if (r7.getDelayInitPartyPage() != true) goto L13;
    L14:
        if (r1 == false) goto L16;
        com.yy.base.taskexecutor.u.W(r0);
        return;
    L16:
        r0.run();
        return;
    L13:
        r1 = false;
        goto L14
    L5:
        r6 = null;
        goto L6
    }

    private static final void Sc(PartyPage r7, m r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r7.l == false) goto L6;
        return;
    L6:
        if ((r8 instanceof n) == false) goto L34;
        n r9 = (n) r8;
        if ((!((Collection) r9.a()).isEmpty()) == false) goto L32;
        Iterator r0 = ((List) r9.a()).iterator();
        int r4 = 0;
    L11:
        if (r0.hasNext() == false) goto L16;
        if (((r) r0.next()).a() == true) goto L17;
        r4 = r4 + 1;
    L17:
        com.yy.base.logger.m.l("PartyPageTAG", "getTopTabs success!", new Object[0]);
        r7.hideAllStatus();
        Iterable r10 = (Iterable) r9.a();
        ArrayList r1 = new ArrayList();
        Iterator r11 = r10.iterator();
    L19:
        if (r11.hasNext() == false) goto L26;
        Object r2 = r11.next();
        if (((r) r2).d() != r7.b) goto L23;
        boolean r5 = true;
    L24:
        if (r5 == false) goto L19;
        r1.add(r2);
        goto L19
    L23:
        r5 = false;
        goto L24
    L26:
        ArrayList r12 = new ArrayList();
        r7.d = r12;
        r12.addAll(com.yy.hiyo.channel.module.recommend.v6.f.a.n(r7.a, r1));
        r7.c.b.setAdapter(new com.yy.hiyo.channel.module.recommend.v6.c(r7.d));
        r7.c.c.getBinding().c.setViewPager(r7.c.b);
        if ((!r7.d.isEmpty()) == false) goto L30;
        r7.Tc(r4, false);
        r7.Nc(r4);
    L30:
        if (((c0) ServiceManagerProxy.c().U(c0.class)).qI() == false) goto L45;
        v.r().b(com.yy.hiyo.channel.module.recommend.common.b.h, 5);
        return;
    L45:
        return;
    L16:
        r4 = -1;
        goto L17
    L32:
        com.yy.base.logger.m.l("PartyPageTAG", "getTopTabs empty!", new Object[0]);
    L36:
        r7.showNoData();
        return;
    L34:
        if ((r8 instanceof com.yy.appbase.common.l) == false) goto L36;
        StringBuilder r3 = new StringBuilder();
        r3.append("getTopTabs error! code[");
        com.yy.appbase.common.l r13 = (com.yy.appbase.common.l) r8;
        r3.append(r13.a());
        r3.append("] msg[");
        r3.append(r13.b());
        r3.append(']');
        com.yy.base.logger.m.l("PartyPageTAG", r3.toString(), new Object[0]);
        r7.showError();
    }

    private final void Tc(int r3, boolean r4) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        if (r3 == this.i) goto L13;
        this.c.c.getBinding().c.v(r3, r4);
        return;
    L13:
        return;
    L5:
        if (r3 >= this.d.size()) goto L7;
        r0 = true;
        goto L7
    }

    private final void Uc() {
        getContext();
    }

    private final void Vc() {
        RecycleImageView r0 = this.c.c.getBinding().f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.topBar.binding.partyIcon");
        k.E(r0);
        DataFetcher.a.t(new PartyPage$updateEntry$1(this));
    }

    public static /* synthetic */ void gc(WeakReference r0, m r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void hc(PartyPage r0) {
        Ec(r0);
    }

    public static /* synthetic */ void jc(PartyPage r0, com.yy.hiyo.channel.module.recommend.v6.b r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void lc(PartyPage r0, m r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void mc(PartyPage r0, int r1) {
        Cc(r0, r1);
    }

    private static final void pc(PartyPage r1, com.yy.hiyo.channel.module.recommend.v6.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r2.a();
        int r3 = r1.b;
        return;
    }

    public static final /* synthetic */ j2 qc(PartyPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.v3.base.b uc(PartyPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ int wc(PartyPage r0) {
        return r0.i;
    }

    public static final /* synthetic */ void xc(PartyPage r0, int r1) {
        r0.Nc(r1);
    }

    public final void Ac(long r3) {
        int r0 = this.d.size();
        int r1 = this.i;
        if (r0 <= r1) goto L7;
        if (r1 < 0) goto L8;
        this.d.get(r1).loadMore(r3);
        return;
    L8:
        return;
    }

    public final void destroy() {
        com.yy.base.logger.m.l("PartyPageTAG", "destroy", new Object[0]);
        this.l = true;
        List<com.yy.hiyo.channel.module.recommend.v3.base.b> r0 = this.d;
        if (r0 == null) goto L11;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        com.yy.hiyo.channel.module.recommend.v3.base.b r2 = (com.yy.hiyo.channel.module.recommend.v3.base.b) r1.next();
        if (r2 == null) goto L6;
        r2.destroy();
    L11:
        if (this.j == null) goto L17;
        LiveData<m<List<r>>> r3 = com.yy.hiyo.channel.module.recommend.v6.f.a.a();
        if (r3 == null) goto L15;
        u<m<List<r>>> r4 = this.j;
        Intrinsics.e(r4);
        r3.o(r4);
    L15:
        this.j = null;
    L17:
        if (this.k == null) goto L23;
        ChannelListPresenter r5 = this.h;
        if (r5 == null) goto L23;
        t<com.yy.hiyo.channel.module.recommend.v6.b> r6 = r5.nf();
        if (r6 == null) goto L23;
        u<com.yy.hiyo.channel.module.recommend.v6.b> r7 = this.k;
        Intrinsics.e(r7);
        r6.o(r7);
    L23:
        this.c.b.setAdapter(null);
        List<com.yy.hiyo.channel.module.recommend.v3.base.b> r8 = this.d;
        if (r8 == null) goto L26;
        r8.clear();
    L26:
        com.yy.hiyo.channel.module.recommend.v3.base.b r9 = this.f;
        if (r9 == null) goto L29;
        r9.destroy();
    L29:
        this.h = null;
        this.f = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        super.dispatchDraw(r3);
        PageSpeedMonitor.a.d("party", false);
    }

    @Nullable
    public com.yy.hiyo.channel.module.recommend.base.bean.h getFollowerData() {
        return com.yy.hiyo.channel.module.recommend.v3.data.a.a.c().f();
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != a0.M) goto L10;
        RoomTrack r3 = RoomTrack.INSTANCE;
        com.yy.hiyo.channel.module.recommend.v3.base.b r0 = this.f;
        if (r0 == null) goto L7;
        int r1 = r0.getType();
    L8:
        r3.reportRoomCreateClick(String.valueOf(r1));
        return;
    L7:
        r1 = 0;
        goto L8
    }

    public final void onAttach(boolean r4) {
        com.yy.base.logger.m.l("PartyPageTAG", "onAttach", new Object[0]);
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.channel.module.recommend.v3.base.b) r0.next()).onAttach(r4);
        goto L4
    L6:
        if (r4 == true) goto L8;
        Jc();
    L8:
        z.i().p(a0.M, this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.logger.m.l("PartyPageTAG", "onDetachedFromWindow", new Object[0]);
    }

    public final void onPageHide() {
        com.yy.base.logger.m.l("PartyPageTAG", "onPageHide", new Object[0]);
        Kc();
        this.g = false;
    }

    public final void onPageShow() {
        com.yy.base.logger.m.l("PartyPageTAG", "onPageShow", new Object[0]);
        com.yy.hiyo.channel.module.recommend.base.c.a.e();
        this.g = true;
        Mc();
    }

    public final void onPageShown() {
        Uc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        com.yy.base.logger.m.l("PartyPageTAG", "onWindowInvisible()", new Object[0]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        com.yy.base.logger.m.l("PartyPageTAG", "onWindowRealVisible()", new Object[0]);
    }

    public final void refreshData() {
        com.yy.base.logger.m.l("PartyPageTAG", com.yy.appbase.account.b.n() + " refresh Data", new Object[0]);
        if (isShowLoading() == true) goto L5;
        showLoading();
    L5:
        com.yy.hiyo.channel.module.recommend.v6.f r0 = com.yy.hiyo.channel.module.recommend.v6.f.a;
        r0.l();
        r0.x();
        TabDataRepository.p.a();
    }

    public final void refreshDataFromCache() {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.channel.module.recommend.v3.base.b) r0.next()).refreshDataFromCache();
        goto L4
    }

    public final void setNavIconVisible(boolean r1) {
        if (r1 == false) goto L6;
        YYImageView r2 = this.c.c.getBinding().d;
        if (r2 == null) goto L10;
        k.Y(r2);
        return;
    L10:
        return;
    L6:
        YYImageView r3 = this.c.c.getBinding().d;
        if (r3 == null) goto L12;
        k.E(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.base.a
    public void xb() {
        Jc();
    }
}
