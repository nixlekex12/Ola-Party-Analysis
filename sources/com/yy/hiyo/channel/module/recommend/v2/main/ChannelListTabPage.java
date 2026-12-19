package com.yy.hiyo.channel.module.recommend.v2.main;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.databinding.f0;
import com.yy.hiyo.channel.module.recommend.multivideo.MultiVideoMatchDialog;
import com.yy.hiyo.channel.module.recommend.v2.common.g0;
import com.yy.hiyo.channel.module.recommend.v2.common.k0;
import com.yy.hiyo.channel.module.recommend.v2.common.l0;
import com.yy.hiyo.channel.module.recommend.v2.common.m0;
import com.yy.hiyo.channel.module.recommend.v2.common.n0;
import com.yy.hiyo.channel.module.recommend.v2.common.o0;
import com.yy.hiyo.channel.module.recommend.v2.common.p0;
import com.yy.hiyo.channel.module.recommend.v2.common.q0;
import com.yy.hiyo.channel.module.recommend.v2.common.r0;
import com.yy.hiyo.channel.module.recommend.v2.common.s0;
import com.yy.hiyo.channel.module.recommend.v2.common.v0;
import com.yy.hiyo.channel.module.recommend.v2.common.y0;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.b1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.d2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.t2;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH;
import com.yy.hiyo.channel.module.recommend.videoguide.GuideHandlerManager;
import com.yy.hiyo.newchannellist.h0;
import com.yy.webservice.WebEnvSettings;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelListTabPage extends com.yy.architecture.a implements com.yy.hiyo.channel.module.recommend.v2.base.a, com.yy.appbase.common.event.d, com.yy.appbase.common.helper.c, com.yy.appbase.common.helper.g.b, com.yy.appbase.common.helper.g.c {

    @NotNull
    private static final b K = null;

    @NotNull
    private static final AtomicInteger L = null;
    private boolean A;

    @Nullable
    private GuideHandlerManager B;

    @NotNull
    private final Runnable C;
    private boolean D;

    @NotNull
    private final kotlin.j E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final Runnable G;

    @NotNull
    private final Runnable H;

    @Nullable
    private Runnable I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f950J;
    private final int a;

    @NotNull
    private final f0 b;

    @Nullable
    private com.yy.hiyo.mvp.base.w c;

    @NotNull
    private final List<Object> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @Nullable
    private com.yy.appbase.recommend.bean.p g;

    @Nullable
    private TabDataRepository h;

    @Nullable
    private com.yy.appbase.common.event.b i;

    @NotNull
    private final com.yy.appbase.common.helper.f j;
    private boolean k;

    @Nullable
    private com.yy.appbase.common.k<Object> l;
    private boolean m;
    private int n;

    @NotNull
    private com.yy.appbase.common.helper.g o;
    private int p;

    @Nullable
    private String q;

    @Nullable
    private String r;

    @Nullable
    private Long s;
    private boolean t;
    private long u;
    private int v;

    @Nullable
    private Runnable w;

    @Nullable
    private ChannelListPresenter x;

    @Nullable
    private MultiVideoToastPresenter y;

    @Nullable
    private PartyToastPresenter z;

    public static final class a extends RecyclerView.q {

        @NotNull
        private com.yy.hiyo.channel.module.recommend.v2.common.t a;
        final /* synthetic */ ChannelListTabPage b;

        a(ChannelListTabPage r1) {
            this.b = r1;
            this.a = new com.yy.hiyo.channel.module.recommend.v2.common.t();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            ChannelListTabPage r5 = this.b;
            if (r4 != 0) goto L7;
            ChannelListTabPage.pd(r5);
            if (this.b.k8() == false) goto L9;
            com.yy.base.taskexecutor.u.Y(ChannelListTabPage.Vc(this.b));
            com.yy.base.taskexecutor.u.X(ChannelListTabPage.Vc(this.b), 1000);
            return;
        L9:
            return;
        L7:
            com.yy.base.taskexecutor.u.Y(ChannelListTabPage.Vc(r5));
            ChannelListTabPage.id(this.b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
            this.a.c(r3);
            this.a.d(r4);
            com.yy.appbase.common.event.b r5 = ChannelListTabPage.ad(this.b);
            if (r5 == null) goto L6;
            com.yy.appbase.common.event.b.a.a(r5, this.a, null, 2, null);
            return;
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements GuideHandlerManager.b {
        final /* synthetic */ ChannelListTabPage a;

        c(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.videoguide.GuideHandlerManager.b
        public void a() {
            com.yy.base.taskexecutor.u.Z(ChannelListTabPage.cd(this.a));
        }
    }

    public static final class d implements com.yy.appbase.common.c {
        final /* synthetic */ ChannelListTabPage a;
        final /* synthetic */ DeepLinkChannelParam b;

        d(ChannelListTabPage r1, DeepLinkChannelParam r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            ChannelListTabPage.ed(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ ChannelListTabPage a;

        public e(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelListTabPage.dd(this.a);
        }
    }

    @SourceDebugExtension
    public static final class f implements com.yy.hiyo.newchannellist.v5.listui.n {
        final /* synthetic */ com.yy.appbase.recommend.bean.p a;
        final /* synthetic */ ChannelListTabPage b;

        f(com.yy.appbase.recommend.bean.p r1, ChannelListTabPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.newchannellist.v5.listui.n
        public void f2(@NotNull com.yy.hiyo.newchannellist.l r4, int r5, @NotNull Map<String, String> r6) {
            Intrinsics.checkNotNullParameter(r4, "item");
            Intrinsics.checkNotNullParameter(r6, "hiidoExtra");
            if ((r4 instanceof h0) == false) goto L5;
            StringBuilder r7 = new StringBuilder();
            r7.append("onItemClick uri: ");
            h0 r8 = (h0) r4;
            r7.append(r8.G());
            com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r7.toString(), new Object[0]);
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(r8.G());
            return;
        L5:
            Object r9 = r4.p();
            if ((r9 instanceof com.yy.appbase.recommend.bean.c) == false) goto L8;
            com.yy.appbase.recommend.bean.c r10 = (com.yy.appbase.recommend.bean.c) r9;
        L9:
            if (r10 == null) goto L15;
            com.yy.appbase.recommend.bean.p r11 = this.a;
            ChannelListTabPage r1 = this.b;
            l0 r2 = new l0(r10);
            r2.e(r11);
            r2.d(ChannelListTabPage.Sc(r1, r4));
            com.yy.appbase.common.event.b r12 = ChannelListTabPage.ad(r1);
            if (r12 == null) goto L16;
            com.yy.appbase.common.event.b.a.a(r12, r2, null, 2, null);
            return;
        L16:
            return;
        L15:
            return;
        L8:
            r10 = null;
            goto L9
        }
    }

    public static final class g implements androidx.lifecycle.u<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> {
        final /* synthetic */ Ref$ObjectRef<WeakReference<ChannelListTabPage>> a;

        g(Ref$ObjectRef<WeakReference<ChannelListTabPage>> r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r2) {
            ChannelListTabPage r0 = this.a.element.get();
            if (r0 == null) goto L6;
            ChannelListTabPage.gd(r0, r2);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r1) {
            a(r1);
        }
    }

    public static final class h implements MultiVideoMatchDialog.b {
        final /* synthetic */ ChannelListTabPage a;

        h(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.multivideo.MultiVideoMatchDialog.b
        public void a(int r3) {
            com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "multiVideoMatch onFail code = " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.module.recommend.multivideo.MultiVideoMatchDialog.b
        public void onSuccess(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "cid");
            com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "multiVideoMatch onSuccess cid = " + r4, new Object[0]);
            com.yy.appbase.common.event.b r0 = ChannelListTabPage.ad(this.a);
            if (r0 == null) goto L6;
            com.yy.appbase.common.event.b.a.a(r0, new v0(r4, ChannelListTabPage.Tc(this.a)), null, 2, null);
            return;
        }
    }

    public static final class i implements androidx.lifecycle.u<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> {
        final /* synthetic */ ChannelListTabPage a;
        final /* synthetic */ LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> b;

        i(ChannelListTabPage r1, LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r2) {
            ChannelListTabPage.hd(this.a, r2);
            LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r3 = this.b;
            if (r3 == null) goto L6;
            r3.o(this);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ ChannelListTabPage a;

        public j(ChannelListTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getData().isEmpty() == false) goto L6;
            this.a.showLoading();
            return;
        }
    }

    public static final class k implements com.yy.appbase.ui.widget.h.f {
        final /* synthetic */ ChannelListTabPage a;
        final /* synthetic */ com.yy.appbase.recommend.bean.c b;

        k(ChannelListTabPage r1, com.yy.appbase.recommend.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public void a() {
            RoomTrack.INSTANCE.reportRoomListGuideOutsideClose();
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public /* synthetic */ void b() {
            com.yy.appbase.ui.widget.j.a(this);
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public void c(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "highLightView");
            com.yy.appbase.common.event.d.a.a(this.a, new com.yy.appbase.recommend.common.c(this.b), null, 2, null);
        }

        @Override // com.yy.appbase.ui.widget.h.f
        public void d() {
            RoomTrack.INSTANCE.reportRoomListGuideTimeoutClose();
        }
    }

    static {
        K = new b(null);
        L = new AtomicInteger(0);
    }

    public ChannelListTabPage(@NotNull Context r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        this.a = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f0 r10 = f0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Cha…tTabPageBinding::inflate)");
        this.b = r10;
        ArrayList r0 = new ArrayList();
        this.d = r0;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r0);
        this.f = r2;
        this.j = new com.yy.appbase.common.helper.f(0, 1, null);
        this.o = new com.yy.appbase.common.helper.g();
        this.p = -1;
        this.t = true;
        this.v = -1;
        this.A = true;
        this.C = new l(this);
        this.E = kotlin.k.b(new ChannelListTabPage$thisEventHandlerProvider$2(this));
        this.F = kotlin.k.b(new ChannelListTabPage$viewManager$2(this));
        this.G = new m(this);
        this.H = new n(this);
        setForeground(ContextCompat.getDrawable(r7, R.drawable.fg_black_for_dimming));
        getForeground().setAlpha(0);
        ChannelListViewManager r11 = getViewManager();
        YYRecyclerView r3 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rvList");
        r11.n(r3, r2);
        r10.b.T(new o(this));
        r10.b.R(new p(this));
        r10.c.addOnScrollListener(new a(this));
        com.yy.framework.core.v.r().e(com.yy.hiyo.channel.module.recommend.base.b.g, r10.c);
        r10.d.setOnClickListener(new q(this));
        setRequestCallback(new com.yy.hiyo.channel.module.recommend.v2.main.c(this));
        setNoDataCallback(new com.yy.hiyo.channel.module.recommend.v2.main.d(this));
        setLoadingTopMargin(w0.d(120.0f));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = f0.b(r12, this);
        goto L7
    }

    public static /* synthetic */ void Ac(ChannelListTabPage r0, View r1) {
        Mc(r0, r1);
    }

    private final void Ae() {
        RecyclerView.m r0 = this.b.c.getLayoutManager();
        if ((r0 instanceof GridLayoutManager) == false) goto L5;
        GridLayoutManager r1 = (GridLayoutManager) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.f.getItemCount() <= 0) goto L29;
        int r2 = 0;
        int r3 = this.f.getItemCount();
    L11:
        if (r2 >= r3) goto L30;
        RecyclerView.a0 r4 = this.b.c.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof BaseAnimatableVH) == false) goto L15;
        BaseAnimatableVH r5 = (BaseAnimatableVH) r4;
    L16:
        if (r5 == null) goto L18;
        r5.E();
    L18:
        Object r6 = this.b.c.findViewHolderForAdapterPosition(r2);
        if ((r6 instanceof com.yy.hiyo.channel.module.recommend.v6.viewholder.b) == false) goto L21;
        com.yy.hiyo.channel.module.recommend.v6.viewholder.b r7 = (com.yy.hiyo.channel.module.recommend.v6.viewholder.b) r6;
    L22:
        if (r7 == null) goto L24;
        r7.f();
    L24:
        r2 = r2 + 1;
        goto L11
    L21:
        r7 = null;
        goto L22
    L15:
        r5 = null;
        goto L16
    L30:
        return;
    L29:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void Bc(ChannelListTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Kc(r0, r1);
    }

    private final com.yy.hiyo.channel.module.recommend.base.bean.a0 Bd(Object r4) {
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r0 = new com.yy.hiyo.channel.module.recommend.base.bean.a0();
        int r5 = this.d.indexOf(r4);
        boolean r1 = false;
        if (r5 >= 0) goto L5;
    L7:
        if (r1 == false) goto L9;
        c0 r2 = getViewManager().l(r5);
        r0.e(r5);
        r0.f(r2.b());
        int r6 = r2.a();
    L10:
        r0.d(r6);
        return r0;
    L9:
        r6 = -1;
        r0.e(-1);
        r0.f(-1);
        goto L10
    L5:
        if (r5 > kotlin.collections.r.o(this.d)) goto L7;
        r1 = true;
        goto L7
    }

    private final List<Object> Be(com.yy.appbase.common.k<Object> r5) {
        List<Object> r6 = r5.a();
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L17;
        Object r1 = r7.next();
        if ((r1 instanceof com.yy.appbase.recommend.bean.c) == false) goto L11;
        com.yy.appbase.recommend.bean.c r2 = (com.yy.appbase.recommend.bean.c) r1;
        if (r2.getListItem() == null) goto L11;
        r1 = r2.getListItem();
    L15:
        if (r1 == null) goto L4;
        r0.add(r1);
    L11:
        if ((r1 instanceof com.yy.appbase.recommend.bean.a) == false) goto L15;
        com.yy.appbase.recommend.bean.a r3 = (com.yy.appbase.recommend.bean.a) r1;
        if (r3.b() == null) goto L15;
        r1 = r3.b();
        goto L15
    L17:
        return r0;
    }

    public static /* synthetic */ void Cc(Ref$ObjectRef r0, Boolean r1) {
        Ld(r0, r1);
    }

    private final void Cd() {
        hideAllStatus();
        SmartRefreshLayout r0 = this.b.b;
        if (r0 == null) goto L6;
        r0.w();
        return;
    }

    private final com.yy.appbase.recommend.bean.c Dd(int r3) {
        Object r4 = kotlin.collections.r.k0(this.d, r3);
        if ((r4 instanceof com.yy.appbase.recommend.bean.c) == false) goto L7;
        return (com.yy.appbase.recommend.bean.c) r4;
    L7:
        if ((r4 instanceof com.yy.hiyo.newchannellist.l) == false) goto L12;
        Object r5 = ((com.yy.hiyo.newchannellist.l) r4).p();
        if ((r5 instanceof com.yy.appbase.recommend.bean.c) == true) goto L11;
        return null;
    L11:
        return (com.yy.appbase.recommend.bean.c) r5;
    L12:
        return null;
    }

    private final void De(com.yy.appbase.common.k<Object> r7, boolean r8) {
        if ((r7 instanceof com.yy.appbase.common.j) == false) goto L15;
        this.j.r();
        if (r7.a().isEmpty() == false) goto L7;
        this.b.b.setVisibility(8);
        showNoData();
    L8:
        getViewManager().k();
        this.d.clear();
        this.d.addAll(Be(r7));
        this.f.notifyDataSetChanged();
        if (getRadioGuideHandlerManager() == null) goto L33;
        com.yy.base.taskexecutor.u.Z(this.C);
        long r2 = 5000;
        if (com.yy.base.g.e != 3) goto L13;
        r2 = 3000;
    L13:
        com.yy.base.taskexecutor.u.X(this.C, r2);
    L33:
        boolean r0 = true;
        this.A = true;
        if (r8 == true) goto L36;
    L41:
        com.yy.appbase.recommend.bean.p r9 = this.g;
        if (r9 != null) goto L44;
    L46:
        r0 = false;
    L47:
        if (r0 == true) goto L49;
    L54:
        Long r10 = this.s;
        if (r10 == null) goto L57;
        qd(Long.valueOf(r10.longValue()));
    L57:
        this.t = false;
        return;
    L49:
        if (Intrinsics.c(this.q, "guide") == false) goto L52;
        se();
        goto L54
    L52:
        if (Intrinsics.c(this.q, "guide_quick_join") == false) goto L54;
        we();
        goto L54
    L44:
        if (this.p != r9.q()) goto L46;
    L36:
        if (r7.b() == true) goto L41;
        Runnable r11 = this.I;
        if (r11 == null) goto L40;
        removeCallbacks(r11);
    L40:
        Runnable r12 = new com.yy.hiyo.channel.module.recommend.v2.main.k(this);
        this.I = r12;
        postDelayed(r12, 2000);
        goto L41
    L7:
        this.b.b.setVisibility(0);
        goto L8
    L15:
        if ((r7 instanceof com.yy.appbase.common.a) == false) goto L33;
        int r1 = this.d.size();
        int r3 = zd();
        if (com.yy.base.utils.r.f(r7.a()) == false) goto L19;
        Object r4 = null;
    L20:
        List<Object> r5 = Be(r7);
        if (r3 != (-1)) goto L23;
    L25:
        this.d.addAll(r5);
    L26:
        int r6 = kotlin.collections.r.o(this.d);
        if (r1 > r6) goto L32;
        int r13 = r1;
    L29:
        getViewManager().s(r13);
        if (r13 == r6) goto L32;
        r13 = r13 + 1;
    L32:
        this.f.notifyItemRangeInserted(r1, r5.size());
        goto L33
    L23:
        if ((r4 instanceof t0) == true) goto L25;
        this.d.addAll(r3, r5);
        r1 = r3;
        goto L26
    L19:
        r4 = r7.a().get(0);
        goto L20
    }

    public static /* synthetic */ void Ec(ChannelListTabPage r0, int r1) {
        Nc(r0, r1);
    }

    static /* synthetic */ void Ee(ChannelListTabPage r0, com.yy.appbase.common.k r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.De(r1, r2);
    }

    public static /* synthetic */ void Fc(Ref$ObjectRef r0, Boolean r1) {
        Md(r0, r1);
    }

    private final String Fd(String r4) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L15;
        StringBuilder r1 = new StringBuilder();
        r1.append("default_country_code");
        com.yy.appbase.recommend.bean.p r2 = this.g;
        if (r2 == null) goto L12;
        Long r3 = Long.valueOf(r2.k());
    L13:
        r1.append(r3);
        return d1.p(r1.toString(), r4);
    L12:
        r3 = null;
        goto L13
    L15:
        return r4;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    private static final void Fe(ChannelListTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.k == false) goto L6;
        ToastUtils.m(r2.getContext(), R.string.tips_load_finish, 0);
        return;
    }

    private final com.yy.appbase.recommend.bean.c Gd(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.d.size()) goto L6;
        return null;
    L6:
        return Dd(r2);
    }

    public static /* synthetic */ void Ic(ChannelListTabPage r0, Ref$IntRef r1) {
        ue(r0, r1);
    }

    private static final void Ie(ChannelListTabPage r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.b.c.getScrollState() != 0) goto L22;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r2 = r1.T0();
    L10:
        if (r2 == null) goto L20;
        return;
    L20:
        GuideHandlerManager r4 = r3.getRadioGuideHandlerManager();     // Catch: Throwable -> L17
        if (r4 == null) goto L23;
        r4.i(r3.b.c, 0);     // Catch: Throwable -> L17
        return;
    L23:
        return;
    L17:
        th = move-exception;
        com.yy.base.logger.m.c("FTChannelNewListChannelListTabPage", "onScrollStateChanged", th, new Object[0]);
        return;
    L9:
        r2 = null;
        goto L10
    }

    private static final void Jc(ChannelListTabPage r8, com.scwang.smartrefresh.layout.api.i r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "it");
        ie(r8, null, false, null, 0, 15, null);
    }

    private static final void Kc(ChannelListTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private final void Kd(DeepLinkChannelParam r13) {
        Long r1 = null;
        if (this.m == true) goto L10;
        StringBuilder r14 = new StringBuilder();
        r14.append("handleDeeplink ");
        com.yy.appbase.recommend.bean.p r0 = this.g;
        if (r0 == null) goto L7;
        r1 = Long.valueOf(r0.k());
    L7:
        r14.append(r1);
        r14.append(", hash: ");
        r14.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r14.toString(), new Object[0]);
        return;
    L10:
        if (Ud(r13) == false) goto L22;
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "isValidObserver DeepLink，type=" + r13.getOperationType() + "}, tabId=" + r13.getTargetChannelTabId(), new Object[0]);
        if (r13.isShowFinger() == false) goto L15;
        this.p = r13.getTargetChannelTab();
    L15:
        if (r13.isNeedRefreshData() == false) goto L20;
        Runnable r2 = this.w;
        if (r2 == null) goto L19;
        com.yy.base.taskexecutor.u.Y(r2);
    L19:
        ie(this, new d(this, r13), false, null, r13.getAnchorTypeId(), 6, null);
    L21:
        r13.setDeal(true);
        return;
    L20:
        Xd(r13);
        goto L21
    L22:
        StringBuilder r15 = new StringBuilder();
        r15.append("isValidObserver false ");
        com.yy.appbase.recommend.bean.p r3 = this.g;
        if (r3 == null) goto L25;
        r1 = Long.valueOf(r3.k());
    L25:
        r15.append(r1);
        r15.append(", hash: %d");
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r15.toString(), new Object[]{Integer.valueOf(hashCode())});
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Ld(Ref$ObjectRef r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$channelListTabPageWeak");
        if (r2 != null) goto L5;
        boolean r3 = false;
    L6:
        ChannelListTabPage r4 = (ChannelListTabPage) ((WeakReference) r1.element).get();
        if (r4 == null) goto L11;
        f0 r5 = r4.b;
        if (r5 == null) goto L11;
        SmartRefreshLayout r6 = r5.b;
    L12:
        if (r6 == null) goto L16;
        r6.K(r3);
        return;
    L16:
        return;
    L11:
        r6 = null;
        goto L12
    L5:
        r3 = r2.booleanValue();
        goto L6
    }

    private static final void Mc(ChannelListTabPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.i;
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.z(), null, 2, null);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Md(Ref$ObjectRef r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$channelListTabPageWeak");
        if (r2 != null) goto L5;
        boolean r3 = false;
    L6:
        ChannelListTabPage r4 = (ChannelListTabPage) ((WeakReference) r1.element).get();
        if (r4 == null) goto L10;
        r4.Zd(r3);
        return;
    L10:
        return;
    L5:
        r3 = r2.booleanValue();
        goto L6
    }

    private static final void Nc(ChannelListTabPage r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        r7.showLoading();
        ie(r7, null, false, null, 0, 15, null);
    }

    private static final void Oc(ChannelListTabPage r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.showLoading();
        ie(r8, null, false, null, 0, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Od(Ref$ObjectRef r1, DeepLinkChannelParam r2) {
        Intrinsics.checkNotNullParameter(r1, "$channelListTabPageWeak");
        ChannelListTabPage r3 = (ChannelListTabPage) ((WeakReference) r1.element).get();
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.Kd(r2);
        return;
    }

    private final void Pd() {
        if (this.w != null) goto L5;
        this.w = new com.yy.hiyo.channel.module.recommend.v2.main.h(this);
    L5:
        com.yy.base.taskexecutor.u.W(this.w);
    }

    private static final void Qd(ChannelListTabPage r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        ie(r8, null, true, null, 0, 13, null);
        r8.w = null;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.base.bean.a0 Sc(ChannelListTabPage r0, Object r1) {
        return r0.Bd(r1);
    }

    private static final void Sd(ChannelListTabPage r3, com.yy.appbase.common.event.a r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$event");
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L13;
        com.yy.hiyo.channel.module.recommend.v2.common.l r6 = (com.yy.hiyo.channel.module.recommend.v2.common.l) r4;
        int r0 = r3.d.indexOf(r6.a());
        if (r0 >= 0) goto L7;
        return;
    L7:
        if (r0 > kotlin.collections.r.o(r3.d)) goto L19;
        com.yy.appbase.common.n r7 = (com.yy.appbase.common.n) r5;
        if ((!((Collection) r7.a()).isEmpty()) == false) goto L11;
        r6.a().a().clear();
        r6.a().a().addAll((Collection) r7.a());
    L11:
        r3.f.notifyItemChanged(r0);
        return;
    L19:
        return;
    L13:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L15;
        return;
    L15:
        if (com.yy.base.g.f == false) goto L22;
        Context r8 = r3.getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append("group friends(id=");
        r1.append(((com.yy.hiyo.channel.module.recommend.v2.common.l) r4).a().c());
        r1.append(") refresh error, code:");
        com.yy.appbase.common.l r9 = (com.yy.appbase.common.l) r5;
        r1.append(r9.a());
        r1.append(", msg:");
        r1.append(r9.b());
        ToastUtils.q(r8, r1.toString(), 0);
        return;
    }

    public static final /* synthetic */ com.yy.appbase.recommend.bean.p Tc(ChannelListTabPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ ChannelListPresenter Uc(ChannelListTabPage r0) {
        return r0.x;
    }

    private final boolean Ud(DeepLinkChannelParam r9) {
        if (r9.isDeal() == true) goto L19;
        com.yy.appbase.recommend.bean.p r0 = this.g;
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == false) goto L19;
        com.yy.appbase.recommend.bean.p r2 = this.g;
        if (r2 != null) goto L14;
    L16:
        boolean r3 = false;
    L17:
        if (r3 == false) goto L19;
        boolean r4 = true;
    L21:
        if (r9.getTargetChannelTabId() == (-1)) goto L33;
        if (r4 == false) goto L31;
        com.yy.appbase.recommend.bean.p r5 = this.g;
        if (r5 != null) goto L26;
    L28:
        boolean r10 = false;
    L29:
        if (r10 == false) goto L31;
        return true;
    L26:
        if (r5.k() != r9.getTargetChannelTabId()) goto L28;
        r10 = true;
    L31:
        return false;
    L33:
        com.yy.appbase.recommend.bean.p r11 = this.g;
        if (r11 != null) goto L36;
    L38:
        boolean r12 = false;
    L39:
        if (r12 == false) goto L51;
        if (r4 == false) goto L49;
        com.yy.appbase.recommend.bean.p r13 = this.g;
        if (r13 != null) goto L44;
    L46:
        boolean r14 = false;
    L47:
        if (r14 == false) goto L49;
        return true;
    L44:
        if (r13.n() != 0) goto L46;
        r14 = true;
    L49:
        return false;
    L51:
        return r4;
    L36:
        if (r11.p() != 1) goto L38;
        r12 = true;
        goto L39
    L14:
        if (r2.q() != r9.getTargetChannelTab()) goto L16;
        r3 = true;
        goto L17
    L7:
        if (r0.p() != r9.getTargetChannelTopBar()) goto L9;
        r1 = true;
    L19:
        r4 = false;
        goto L21
    }

    public static final /* synthetic */ Runnable Vc(ChannelListTabPage r0) {
        return r0.G;
    }

    private static final void Vd(ChannelListTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.de();
    }

    private static final void Wd(ChannelListTabPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.appbase.recommend.bean.p r0 = r1.g;
        if (r0 == null) goto L8;
        MultiVideoToastPresenter r2 = r1.y;
        if (r2 == null) goto L9;
        Intrinsics.e(r0);
        r2.showToast(r0.q());
        return;
    L9:
        return;
    }

    private final void Xd(DeepLinkChannelParam r10) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.c0.class)).f6();
        String r0 = r10.getOperationType();
        if (r0 == null) goto L53;
        int r1 = r0.hashCode();
        if (r1 == 3506395) goto L39;
        boolean r3 = true;
        if (r1 == 98712316) goto L23;
        if (r1 == 1345044831) goto L12;
        return;
    L12:
        if (r0.equals("guide_quick_join") == false) goto L62;
        com.yy.appbase.recommend.bean.p r2 = this.g;
        if (r2 != null) goto L17;
    L19:
        r3 = false;
    L20:
        if (r3 == false) goto L54;
        this.q = "guide_quick_join";
        this.r = r10.getQuickJoinGid();
        we();
        return;
    L54:
        return;
    L17:
        if (this.p != r2.q()) goto L19;
    L62:
        return;
    L23:
        if (r0.equals("guide") == false) goto L63;
        Long r4 = r10.getRecommendUid();
        if (r4 == null) goto L30;
        long r5 = r4.longValue();
        if (r5 <= 0) goto L30;
        this.u = r5;
    L30:
        this.v = r10.getGuideIdx();
        com.yy.appbase.recommend.bean.p r11 = this.g;
        if (r11 != null) goto L33;
    L35:
        r3 = false;
    L36:
        if (r3 == false) goto L56;
        this.q = "guide";
        se();
        return;
    L56:
        return;
    L33:
        if (this.p != r11.q()) goto L35;
    L63:
        return;
    L39:
        if (r0.equals("room") == true) goto L42;
        return;
    L42:
        if (r10.getRecommendUid() == null) goto L44;
    L51:
        qd(r10.getRecommendUid());
        return;
    L44:
        if (r10.getRoomIndex() < 0) goto L51;
        if (r10.getJumpUrl() != null) goto L48;
        rd(r10.getRoomIndex());
        return;
    L48:
        com.yy.appbase.recommend.bean.c r6 = Gd(r10.getRoomIndex());
        if (r6 == null) goto L59;
        String r12 = t1.a(r10.getJumpUrl(), RemoteMessageConst.Notification.CHANNEL_ID, r6.getId());
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r12);
        return;
    L59:
        return;
    }

    public static final /* synthetic */ int Yc(ChannelListTabPage r0) {
        return r0.a;
    }

    private final void Zd(boolean r5) {
        int r0 = this.d.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        Object r2 = this.d.get(r1);
        if ((r2 instanceof t0) == false) goto L9;
        t0 r3 = (t0) r2;
        if (r3.r() != 0) goto L9;
        r3.s(r5);
        this.f.notifyItemChanged(r1);
        return;
    L9:
        r1 = r1 + 1;
        goto L3
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b ad(ChannelListTabPage r0) {
        return r0.i;
    }

    public static final /* synthetic */ CommonEventHandlerProvider bd(ChannelListTabPage r0) {
        return r0.getThisEventHandlerProvider();
    }

    private final void be(com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r8) {
        if ((r8 instanceof com.yy.appbase.common.n) == false) goto L6;
        this.t = false;
        Cd();
        De((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r8).a(), true);
    L17:
        this.b.c.scrollToPosition(0);
        this.b.b.scrollTo(0, 0);
        return;
    L6:
        if ((r8 instanceof com.yy.appbase.common.l) == false) goto L17;
        if (com.yy.base.g.f == false) goto L14;
        Context r0 = getContext();
        StringBuilder r4 = new StringBuilder();
        r4.append("tab ");
        com.yy.appbase.recommend.bean.p r5 = this.g;
        if (r5 == null) goto L12;
        String r6 = r5.l();
    L13:
        r4.append(r6);
        r4.append(" request refresh error, code:");
        com.yy.appbase.common.l r9 = (com.yy.appbase.common.l) r8;
        r4.append(r9.a());
        r4.append(", msg:");
        r4.append(r9.b());
        ToastUtils.q(r0, r4.toString(), 0);
        goto L14
    L12:
        r6 = null;
    L14:
        this.A = true;
        Cd();
        if (this.f.getItemCount() >= 1) goto L17;
        Ee(this, new com.yy.appbase.common.j(kotlin.collections.r.m(), false, 2, null), false, 2, null);
        showError();
        goto L17
    }

    public static final /* synthetic */ Runnable cd(ChannelListTabPage r0) {
        return r0.C;
    }

    private final void ce(com.yy.appbase.common.m<com.yy.appbase.common.k<Object>> r5) {
        hideAllStatus();
        this.b.b.r();
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L6;
        De((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a(), true);
        return;
    L6:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L8;
        return;
    L8:
        if (com.yy.base.g.f == false) goto L17;
        Context r0 = getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append("tab ");
        com.yy.appbase.recommend.bean.p r2 = this.g;
        if (r2 == null) goto L12;
        String r3 = r2.l();
    L13:
        r1.append(r3);
        r1.append(" request load more error, code:");
        com.yy.appbase.common.l r6 = (com.yy.appbase.common.l) r5;
        r1.append(r6.a());
        r1.append(", msg:");
        r1.append(r6.b());
        ToastUtils.q(r0, r1.toString(), 0);
        return;
    L12:
        r3 = null;
        goto L13
    }

    public static final /* synthetic */ void dd(ChannelListTabPage r0) {
        r0.Pd();
    }

    private final void de() {
        this.b.d.setShowMode(true);
    }

    public static final /* synthetic */ void ed(ChannelListTabPage r0, DeepLinkChannelParam r1) {
        r0.Xd(r1);
    }

    private final void ee() {
        this.b.d.setShowMode(false);
    }

    private final void fe() {
        this.b.d.hide();
    }

    public static /* synthetic */ void gc(ChannelListTabPage r0) {
        Oc(r0);
    }

    public static final /* synthetic */ void gd(ChannelListTabPage r0, com.yy.appbase.common.m r1) {
        r0.be(r1);
    }

    private final void ge() {
        this.b.d.show();
    }

    private static /* synthetic */ void getFingerGuideType$annotations() {
    }

    private final com.yy.hiyo.mvp.base.w getLifecycleHolder() {
        com.yy.hiyo.mvp.base.w r0 = this.c;
        if (r0 != null) goto L6;
        com.yy.hiyo.mvp.base.w r1 = new com.yy.hiyo.mvp.base.w();
        this.c = r1;
        return r1;
    L6:
        return r0;
    }

    private final GuideHandlerManager getRadioGuideHandlerManager() {
        com.yy.appbase.g.a.a();
        com.yy.appbase.recommend.bean.p r0 = this.g;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
    L27:
        return null;
    L10:
        if (com.yy.base.g.e == 1) goto L27;
        ABConfig<com.yy.appbase.abtest.i> r3 = com.yy.appbase.abtest.newab.d.R;
        if (r3.getTest() == null) goto L27;
        if (Intrinsics.c(r3.getTest(), com.yy.appbase.abtest.newab.a.i) == true) goto L27;
        com.yy.appbase.recommend.bean.p r4 = this.g;
        if (r4 != null) goto L18;
    L20:
        if (r1 == false) goto L27;
        if (this.B != null) goto L29;
        GuideHandlerManager r5 = new GuideHandlerManager(new c(this));
        this.B = r5;
        com.yy.hiyo.channel.module.recommend.videoguide.e r6 = r5.f(this);
        if (r6 == null) goto L29;
        this.b.c.addOnScrollListener(r6);
    L29:
        return this.B;
    L18:
        if (r4.p() != 1) goto L20;
        r1 = true;
        goto L20
    L5:
        if (r0.f() != true) goto L7;
        r2 = true;
        goto L8
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.E.getValue();
    }

    private final ChannelListViewManager getViewManager() {
        return (ChannelListViewManager) this.F.getValue();
    }

    private final void h() {
        boolean r1 = true;
        this.n++;
        TabDataRepository r0 = this.h;
        if (r0 == null) goto L7;
        androidx.lifecycle.t<Boolean> r2 = r0.y();
        if (r2 == null) goto L7;
        boolean r3 = Intrinsics.c(r2.f(), Boolean.TRUE);
    L8:
        if (r3 == false) goto L17;
        com.yy.appbase.recommend.bean.p r4 = this.g;
        if (r4 != null) goto L12;
    L14:
        r1 = false;
    L15:
        oe(r1);
        return;
    L12:
        if (r4.d() != ECategory.ERecommend.getValue()) goto L14;
    L17:
        return;
    L7:
        r3 = false;
        goto L8
    }

    public static /* synthetic */ void hc(ChannelListTabPage r0) {
        Wd(r0);
    }

    public static final /* synthetic */ void hd(ChannelListTabPage r0, com.yy.appbase.common.m r1) {
        r0.ce(r1);
    }

    private final void he(com.yy.appbase.common.c r7, boolean r8, String r9, int r10) {
        String r3 = Fd(r9);
        this.n = 0;
        this.b.b.J(true);
        ChannelListPresenter r11 = this.x;
        String r0 = "";
        if (r11 == null) goto L14;
        androidx.lifecycle.t<DeepLinkChannelParam> r12 = r11.kf();
        if (r12 == null) goto L14;
        DeepLinkChannelParam r13 = r12.f();
        if (r13 == null) goto L14;
        if (r13.getLightGuideRoom() == false) goto L14;
        String r14 = r13.getQuickJoinGid();
        if (r14 == null) goto L14;
        r0 = r14;
    L14:
        String r2 = r0;
        TabDataRepository r15 = this.h;
        if ((r15 instanceof com.yy.hiyo.channel.module.recommend.partymaster.f) == false) goto L17;
        com.yy.hiyo.channel.module.recommend.partymaster.f r16 = (com.yy.hiyo.channel.module.recommend.partymaster.f) r15;
    L18:
        if (r16 == null) goto L20;
        r16.L();
    L20:
        TabDataRepository r1 = this.h;
        if (r1 == null) goto L23;
        r1.G(r8, r2, r3, r10, r7);
    L23:
        com.yy.appbase.recommend.bean.p r17 = this.g;
        if (r17 == null) goto L27;
        PageSpeedMonitor.a.e("party_" + r17.p() + '_' + r17.n());
        return;
    L27:
        return;
    L17:
        r16 = null;
        goto L18
    }

    public static final /* synthetic */ void id(ChannelListTabPage r0) {
        r0.ee();
    }

    static /* synthetic */ void ie(ChannelListTabPage r1, com.yy.appbase.common.c r2, boolean r3, String r4, int r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = null;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = -1;
    L14:
        r1.he(r2, r3, r4, r5);
    }

    public static /* synthetic */ void jc(Ref$ObjectRef r0, DeepLinkChannelParam r1) {
        Od(r0, r1);
    }

    public static final /* synthetic */ void kd(ChannelListTabPage r0, String r1) {
        r0.r = r1;
    }

    public static /* synthetic */ void lc(ChannelListTabPage r0, int r1) {
        xe(r0, r1);
    }

    public static /* synthetic */ void mc(ChannelListTabPage r0) {
        Ie(r0);
    }

    public static final /* synthetic */ void od(ChannelListTabPage r0, int r1) {
        r0.p = r1;
    }

    private final void oe(boolean r3) {
        TabDataRepository r4 = this.h;
        if (r4 == null) goto L5;
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r5 = r4.F();
    L6:
        i r0 = new i(this, r5);
        if (r5 == null) goto L10;
        r5.j(getLifecycleHolder().b(), r0);
        return;
    L10:
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static /* synthetic */ void pc(ChannelListTabPage r0, com.yy.appbase.common.event.a r1, com.yy.appbase.common.m r2) {
        Sd(r0, r1, r2);
    }

    public static final /* synthetic */ void pd(ChannelListTabPage r0) {
        r0.ze();
    }

    static /* synthetic */ void pe(ChannelListTabPage r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.oe(r1);
    }

    public static /* synthetic */ void qc(ChannelListTabPage r0) {
        Qd(r0);
    }

    private final void qd(Long r6) {
        this.s = -1L;
        int r0 = -1;
        if (r6 == null) goto L7;
        long r1 = r6.longValue();
        if (r1 <= 0) goto L7;
        this.s = Long.valueOf(r1);
        r0 = sd(r1);
    L7:
        if (r0 >= 0) goto L9;
        r0 = vd();
    L9:
        rd(r0);
    }

    private final void rd(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.d.size()) goto L11;
        com.yy.appbase.recommend.bean.c r4 = Dd(r3);
        if (r4 != null) goto L8;
        return;
    L8:
        com.yy.appbase.common.event.d.a.a(this, new com.yy.appbase.recommend.common.c(r4), null, 2, null);
        this.s = null;
        return;
    }

    private final void re() {
        RecyclerView.m r0 = this.b.c.getLayoutManager();
        if ((r0 instanceof GridLayoutManager) == false) goto L5;
        GridLayoutManager r1 = (GridLayoutManager) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.f.getItemCount() <= 0) goto L23;
        int r2 = 0;
        int r3 = this.f.getItemCount();
    L11:
        if (r2 >= r3) goto L24;
        Object r4 = this.b.c.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.v6.viewholder.b) == false) goto L15;
        com.yy.hiyo.channel.module.recommend.v6.viewholder.b r5 = (com.yy.hiyo.channel.module.recommend.v6.viewholder.b) r4;
    L16:
        if (r5 == null) goto L18;
        r5.j();
    L18:
        r2 = r2 + 1;
        goto L11
    L15:
        r5 = null;
        goto L16
    L24:
        return;
    L23:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final int sd(long r7) {
        Iterator<T> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if ((r2 instanceof com.yy.appbase.recommend.bean.c) == false) goto L13;
        if (((com.yy.appbase.recommend.bean.c) r2).getOwnerUid() != r7) goto L13;
        return r1;
    L13:
        r1 = r3;
        goto L4
    L14:
        return -1;
    }

    private final void se() {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = vd();
        long r1 = this.u;
        if (r1 <= 0) goto L8;
        int r2 = sd(r1);
        if (r2 < 0) goto L7;
        r0.element = r2;
    L7:
        this.u = 0;
    L12:
        if (r0.element >= 0) goto L14;
        return;
    L14:
        this.p = -1;
        RecyclerView.m r3 = this.b.c.getLayoutManager();
        if ((r3 instanceof GridLayoutManager) == false) goto L17;
        GridLayoutManager r4 = (GridLayoutManager) r3;
    L18:
        if (r4 == null) goto L20;
        r4.scrollToPositionWithOffset(r0.element, 0);
    L20:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.module.recommend.v2.main.b(this, r0), 1000);
        return;
    L17:
        r4 = null;
        goto L18
    L8:
        int r5 = this.v;
        if (r5 < 0) goto L12;
        r0.element = r5;
        goto L12
    }

    public static /* synthetic */ void uc(ChannelListTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Jc(r0, r1);
    }

    private static final void ue(ChannelListTabPage r7, Ref$IntRef r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$guidePosition");
        RecyclerView.a0 r0 = r7.b.c.findViewHolderForAdapterPosition(r8.element);
        if (r0 == null) goto L9;
        View r2 = r0.itemView;
        Intrinsics.checkNotNullExpressionValue(r2, "viewHolder.itemView");
        com.yy.appbase.recommend.bean.c r9 = r7.Dd(r8.element);
        if (r9 != null) goto L7;
        return;
    L7:
        com.yy.appbase.ui.widget.h r1 = com.yy.appbase.ui.widget.h.g0(r7.getContext()).w(5000).v(w0.d(5.0f)).t(new k(r7, r9)).s();
        r7.addView(r1, -1, -1);
        r1.j0(r2, 0, 0, 0, 0);
        return;
    }

    private final int vd() {
        Iterator<T> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if ((r2 instanceof com.yy.appbase.recommend.bean.c) == true) goto L14;
        if ((r2 instanceof com.yy.hiyo.newchannellist.l) == true) goto L14;
        r1 = r3;
    L14:
        return r1;
    L15:
        return -1;
    }

    public static /* synthetic */ void wc(ChannelListTabPage r0) {
        Vd(r0);
    }

    private final int wd() {
        Iterator<T> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if ((r2 instanceof u0) == true) goto L10;
        r1 = r3;
        goto L4
    L10:
        return r1;
    L12:
        return -1;
    }

    private final void we() {
        final int r0 = wd();
        if (r0 >= 0) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.module.recommend.v2.main.i(this, r0), 1000);
    }

    public static /* synthetic */ void xc(ChannelListTabPage r0) {
        Fe(r0);
    }

    private final com.yy.hiyo.channel.module.recommend.base.bean.a0 xd(com.yy.hiyo.channel.module.recommend.base.bean.h r4, com.yy.hiyo.channel.module.recommend.base.bean.i r5) {
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r0 = new com.yy.hiyo.channel.module.recommend.base.bean.a0();
        int r1 = this.d.indexOf(r4);
        int r2 = getViewManager().j(r1);
        r0.e(r1);
        r0.f(r2 / 2);
        r0.d(r4.a().indexOf(r5));
        return r0;
    }

    private static final void xe(final ChannelListTabPage r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RecyclerView.a0 r4 = r2.b.c.findViewHolderForAdapterPosition(r3);
        if ((r4 instanceof d2) == false) goto L6;
        ((d2) r4).E(r2.r, new ChannelListTabPage$showQuickJoinGuide$1$1(r2));
        return;
    }

    private final com.yy.hiyo.channel.module.recommend.base.bean.a0 yd(com.yy.hiyo.channel.module.recommend.base.bean.n r4, com.yy.appbase.recommend.bean.c r5) {
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r0 = new com.yy.hiyo.channel.module.recommend.base.bean.a0();
        int r1 = this.d.indexOf(r4);
        c0 r2 = getViewManager().l(r1);
        r0.e(r1);
        r0.f(r2.b());
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d1) == false) goto L11;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r3 = (com.yy.hiyo.channel.module.recommend.base.bean.d1) r4;
        if (r3.s() == null) goto L11;
        if (Intrinsics.c(r5, r3.s()) == false) goto L10;
        int r6 = 0;
    L12:
        r0.d(r6);
        return r0;
    L10:
        r6 = r4.a().indexOf(r5) + 1;
    L11:
        r6 = r4.a().indexOf(r5);
        goto L12
    }

    private final int zd() {
        if (com.yy.base.utils.r.f(this.d) == true) goto L10;
        int r0 = 0;
        int r1 = this.d.size();
    L5:
        if (r0 >= r1) goto L10;
        if ((this.d.get(r0) instanceof t0) == true) goto L14;
        r0 = r0 + 1;
        goto L5
    L14:
        return r0;
    L10:
        return -1;
    }

    private final void ze() {
        com.yy.appbase.recommend.bean.p r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        RecyclerView.m r2 = this.b.c.getLayoutManager();
        BaseAnimatableVH r4 = null;
        if ((r2 instanceof GridLayoutManager) == false) goto L13;
        GridLayoutManager r3 = (GridLayoutManager) r2;
    L14:
        if (r3 != null) goto L16;
        return;
    L16:
        if (this.f.getItemCount() <= 0) goto L64;
        int r5 = this.f.getItemCount();
        int r6 = 0;
    L19:
        if (r6 >= r5) goto L27;
        RecyclerView.a0 r7 = this.b.c.findViewHolderForAdapterPosition(r6);
        if ((r7 instanceof BaseAnimatableVH) == false) goto L23;
        BaseAnimatableVH r8 = (BaseAnimatableVH) r7;
    L24:
        if (r8 == null) goto L26;
        r8.E();
    L26:
        r6 = r6 + 1;
        goto L19
    L23:
        r8 = null;
        goto L24
    L27:
        int r9 = r3.findFirstCompletelyVisibleItemPosition();
        int r10 = r3.findLastCompletelyVisibleItemPosition();
        if (r9 < 0) goto L41;
        if (r10 < 0) goto L41;
        if (r10 < r9) goto L41;
        if (r9 > r10) goto L41;
        int r11 = r9;
    L33:
        if (r11 >= 0) goto L35;
    L39:
        if (r11 == r10) goto L41;
        r11 = r11 + 1;
        goto L33
    L35:
        if (r11 >= com.yy.base.utils.r.t(this.d)) goto L39;
        if ((this.b.c.findViewHolderForAdapterPosition(r11) instanceof BaseAnimatableVH) == false) goto L39;
        boolean r12 = true;
    L42:
        if (r12 == false) goto L60;
        int r13 = new Random().nextInt((r10 - r9) + 1) + r9;
        if (r13 >= 0) goto L46;
        return;
    L46:
        if (r13 >= com.yy.base.utils.r.t(this.d)) goto L62;
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "select " + r13, new Object[0]);
        RecyclerView.a0 r14 = this.b.c.findViewHolderForAdapterPosition(r13);
        if ((r14 instanceof BaseAnimatableVH) == false) goto L50;
        r4 = (BaseAnimatableVH) r14;
    L50:
        if (r4 == null) goto L52;
        r4.C();
        return;
    L52:
        ze();
        return;
    L62:
        return;
    L60:
        return;
    L41:
        r12 = false;
        goto L42
    L64:
        return;
    L13:
        r3 = null;
        goto L14
    L5:
        if (r0.q() != 2) goto L7;
        r1 = true;
        goto L8
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.ref.WeakReference] */
    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void Ba(@NotNull com.yy.appbase.recommend.bean.p r8, @NotNull com.yy.hiyo.mvp.base.h r9) {
        Intrinsics.checkNotNullParameter(r8, "tab");
        Intrinsics.checkNotNullParameter(r9, "mvpContext");
        ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).cf().a(this.f, r8.k(), r8.d(), new f(r8, this));
        boolean r0 = false;
        this.m = false;
        com.yy.hiyo.mvp.base.w r1 = this.c;
        if (r1 == null) goto L5;
        r1.a();
    L5:
        com.yy.hiyo.mvp.base.w r2 = new com.yy.hiyo.mvp.base.w();
        this.c = r2;
        r2.c();
        this.g = r8;
        StringBuilder r3 = new StringBuilder();
        r3.append("init:");
        com.yy.appbase.recommend.bean.p r4 = this.g;
        if (r4 == null) goto L8;
        Long r5 = Long.valueOf(r4.k());
    L9:
        r3.append(r5);
        r3.append(", hash:");
        r3.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r3.toString(), new Object[0]);
        this.x = (ChannelListPresenter) r9.getPresenter(ChannelListPresenter.class);
        TabDataRepository r10 = TabDataRepository.p.b(r8, getRadioGuideHandlerManager());
        this.y = (MultiVideoToastPresenter) r9.getPresenter(MultiVideoToastPresenter.class);
        this.z = (PartyToastPresenter) r9.getPresenter(PartyToastPresenter.class);
        final Ref$ObjectRef r11 = new Ref$ObjectRef();
        r11.element = new WeakReference(this);
        r10.y().j(getLifecycleHolder().b(), new com.yy.hiyo.channel.module.recommend.v2.main.e(r11));
        r10.p().j(getLifecycleHolder().b(), new com.yy.hiyo.channel.module.recommend.v2.main.f(r11));
        this.h = r10;
        ChannelListPresenter r6 = this.x;
        Intrinsics.e(r6);
        this.i = r6.lf();
        this.d.clear();
        this.b.b.setVisibility(8);
        this.t = true;
        this.m = true;
        TabDataRepository r7 = this.h;
        if (r7 == null) goto L15;
        androidx.lifecycle.t<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r12 = r7.r();
        if (r12 == null) goto L15;
        r12.j(getLifecycleHolder().b(), new g(r11));
    L15:
        if (r10.s() == false) goto L17;
    L20:
        ChannelListPresenter r13 = this.x;
        Intrinsics.e(r13);
        r13.kf().j(getLifecycleHolder().b(), new com.yy.hiyo.channel.module.recommend.v2.main.g(r11));
        this.j.d(this);
        com.yy.appbase.common.helper.g r14 = this.o;
        YYRecyclerView r15 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.rvList");
        r14.g(r15);
        this.o.i(this);
        com.yy.appbase.recommend.bean.p r16 = this.g;
        if (r16 != null) goto L23;
    L25:
        if (r0 == false) goto L27;
        this.o.h(this);
    L27:
        com.yy.appbase.common.helper.f r17 = this.j;
        YYRecyclerView r18 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.rvList");
        r17.m(r18);
        return;
    L23:
        if (r16.q() != 12) goto L25;
        r0 = true;
        goto L25
    L17:
        if (L.getAndIncrement() != 0) goto L19;
        Pd();
        goto L20
    L19:
        com.yy.base.taskexecutor.u.X(new e(this), 1000);
        goto L20
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r13, @NotNull com.yy.appbase.common.helper.i r14) {
        Intrinsics.checkNotNullParameter(r14, "info");
        if (r13 >= 0) goto L5;
        return;
    L5:
        if (r13 >= this.d.size()) goto L154;
        Object r0 = this.d.get(r13);
        if ((r0 instanceof com.yy.appbase.recommend.bean.e) == false) goto L14;
        com.yy.appbase.common.event.b r15 = this.i;
        if (r15 == null) goto L139;
        n0 r1 = new n0((com.yy.appbase.recommend.bean.e) r0);
        r1.d(this.g);
        r1.c(Bd(r1.a()));
        r1.e(r14);
        com.yy.appbase.common.event.a r2 = r1;
    L12:
        com.yy.appbase.common.event.b.a.a(r15, r2, null, 2, null);
        return;
    L139:
        return;
    L14:
        if ((r0 instanceof com.yy.appbase.recommend.bean.c) == false) goto L22;
        com.yy.appbase.recommend.bean.p r16 = this.g;
        if (r16 == null) goto L18;
        ChannelSuppressor.a.e(r16.p(), ((com.yy.appbase.recommend.bean.c) r0).getId());
    L18:
        r15 = this.i;
        if (r15 == null) goto L141;
        o0 r3 = new o0((com.yy.appbase.recommend.bean.c) r0);
        r3.f(this.g);
        r3.e(Bd(r3.a()));
        r3.g(r14);
        r2 = r3;
        goto L12
    L141:
        return;
    L22:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d1) == false) goto L43;
        RecyclerView.a0 r17 = this.b.c.findViewHolderForAdapterPosition(r13);
        if ((r17 instanceof t2) == false) goto L26;
        t2 r18 = (t2) r17;
    L27:
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r4 = ((com.yy.hiyo.channel.module.recommend.base.bean.d1) r0).s();
        if (r4 == null) goto L38;
        com.yy.appbase.common.event.b r5 = this.i;
        if (r5 == null) goto L38;
        s0 r6 = new s0(r4);
        r6.h(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.n r7 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r0;
        r6.f(r7);
        r6.g(yd(r7, r6.a()));
        if (r18 == null) goto L36;
        View r19 = r18.G();
        if (r19 == null) goto L36;
        com.yy.appbase.common.helper.i r8 = new com.yy.appbase.common.helper.i();
        r8.c(r19.getMeasuredHeight());
        com.yy.appbase.common.helper.h r9 = com.yy.appbase.common.helper.h.a;
        YYRecyclerView r10 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.rvList");
        r8.d(r9.c(r19, r10));
    L37:
        r6.i(r8);
        com.yy.appbase.common.event.b.a.a(r5, r6, null, 2, null);
    L36:
        r8 = new com.yy.appbase.common.helper.i();
    L38:
        com.yy.appbase.common.event.b r110 = this.i;
        if (r110 == null) goto L41;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r11 = new com.yy.hiyo.channel.module.recommend.v2.common.u0(r0);
        r11.f(this.g);
        r11.e(Bd(r0));
        r11.g(r14);
        com.yy.appbase.common.event.b.a.a(r110, r11, null, 2, null);
    L41:
        RoomTrack.INSTANCE.reportSameCityModuleShow();
        return;
    L26:
        r18 = null;
        goto L27
    L43:
        if ((r0 instanceof x0) == false) goto L45;
        boolean r12 = true;
    L46:
        int r20 = 0;
        if (r12 == false) goto L74;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.bean.Group");
        com.yy.hiyo.channel.module.recommend.base.bean.n r21 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r0;
        Object r111 = this.b.c.findViewHolderForAdapterPosition(r13);
        if ((r111 instanceof b1) == false) goto L51;
        b1 r112 = (b1) r111;
    L52:
        if (r112 == null) goto L69;
        Iterator<T> r22 = r21.a().iterator();
    L55:
        if (r22.hasNext() == false) goto L69;
        Object r23 = r22.next();
        int r24 = r20 + 1;
        if (r20 >= 0) goto L59;
        kotlin.collections.r.v();
    L59:
        com.yy.appbase.recommend.bean.c r25 = (com.yy.appbase.recommend.bean.c) r23;
        if (r20 >= r112.getItemCount()) goto L68;
        com.yy.appbase.common.event.b r26 = this.i;
        if (r26 == null) goto L68;
        s0 r27 = new s0(r25);
        r27.h(this.g);
        r27.f(r21);
        r27.g(yd(r21, r25));
        View r28 = r112.k(r20);
        if (r28 == null) goto L66;
        com.yy.appbase.common.helper.i r29 = new com.yy.appbase.common.helper.i();
        r29.c(r28.getMeasuredHeight());
        com.yy.appbase.common.helper.h r113 = com.yy.appbase.common.helper.h.a;
        YYRecyclerView r114 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r114, "binding.rvList");
        r29.d(r113.c(r28, r114));
    L67:
        r27.i(r29);
        com.yy.appbase.common.event.b.a.a(r26, r27, null, 2, null);
        goto L68
    L66:
        r29 = new com.yy.appbase.common.helper.i();
    L68:
        r20 = r24;
    L69:
        r15 = this.i;
        if (r15 == null) goto L143;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r30 = new com.yy.hiyo.channel.module.recommend.v2.common.u0(r21);
        Object r31 = r21;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r32 = r30;
    L72:
        r32.f(this.g);
        r32.e(Bd(r31));
        r32.g(r14);
        r2 = r32;
        goto L12
    L143:
        return;
    L51:
        r112 = null;
        goto L52
    L74:
        if ((r0 instanceof t0) == false) goto L91;
        Iterator<T> r115 = ((t0) r0).a().iterator();
    L77:
        if (r115.hasNext() == false) goto L87;
        Object r116 = r115.next();
        int r33 = r20 + 1;
        if (r20 >= 0) goto L81;
        kotlin.collections.r.v();
    L81:
        com.yy.appbase.recommend.bean.c r117 = (com.yy.appbase.recommend.bean.c) r116;
        if (r20 >= 3) goto L86;
        com.yy.appbase.common.event.b r34 = this.i;
        if (r34 == null) goto L86;
        s0 r35 = new s0(r117);
        r35.h(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.n r36 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r0;
        r35.f(r36);
        r35.g(yd(r36, r117));
        com.yy.appbase.common.event.b.a.a(r34, r35, null, 2, null);
    L86:
        r20 = r33;
        goto L77
    L87:
        com.yy.appbase.common.event.b r118 = this.i;
        if (r118 == null) goto L144;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r119 = new com.yy.hiyo.channel.module.recommend.v2.common.u0(r0);
        r119.f(this.g);
        r119.e(Bd(r0));
        com.yy.appbase.common.event.a r120 = r119;
    L103:
        com.yy.appbase.common.event.b.a.a(r118, r120, null, 2, null);
        return;
    L144:
        return;
    L91:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.h) == false) goto L99;
        com.yy.appbase.common.event.b r121 = this.i;
        if (r121 == null) goto L95;
        com.yy.appbase.common.event.b.a.a(r121, new com.yy.hiyo.channel.module.recommend.v2.common.h((com.yy.hiyo.channel.module.recommend.base.bean.h) r0), null, 2, null);
    L95:
        r15 = this.i;
        if (r15 == null) goto L145;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r37 = new com.yy.hiyo.channel.module.recommend.v2.common.u0(r0);
        r31 = r0;
        r32 = r37;
        goto L72
    L145:
        return;
    L99:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.s0) == false) goto L105;
        r118 = this.i;
        if (r118 == null) goto L146;
        r120 = new g0();
        goto L103
    L146:
        return;
    L105:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.b0) == false) goto L110;
        r118 = this.i;
        if (r118 == null) goto L148;
        r120 = new com.yy.hiyo.channel.module.recommend.v2.common.u();
        goto L103
    L148:
        return;
    L110:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.g) == false) goto L118;
        com.yy.hiyo.channel.module.recommend.v2.common.g r122 = new com.yy.hiyo.channel.module.recommend.v2.common.g();
        com.yy.appbase.recommend.bean.p r123 = this.g;
        if (r123 == null) goto L114;
        r20 = r123.q();
    L114:
        r122.b(r20);
        com.yy.appbase.common.event.b r124 = this.i;
        if (r124 == null) goto L149;
        com.yy.appbase.common.event.b.a.a(r124, r122, null, 2, null);
        return;
    L149:
        return;
    L118:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.g0) == false) goto L123;
        r118 = this.i;
        if (r118 == null) goto L151;
        r120 = new com.yy.hiyo.channel.module.recommend.v2.common.d(Bd(r0));
        goto L103
    L151:
        return;
    L123:
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d0) == false) goto L127;
        r118 = this.i;
        if (r118 == null) goto L152;
        com.yy.hiyo.channel.module.recommend.v2.common.x r125 = new com.yy.hiyo.channel.module.recommend.v2.common.x((com.yy.hiyo.channel.module.recommend.base.bean.d0) r0);
        r125.f(this.g);
        r125.e(Bd(r0));
        r125.g(r125.d());
        r120 = r125;
        goto L103
    L152:
        return;
    L127:
        r15 = this.i;
        if (r15 == null) goto L153;
        com.yy.hiyo.channel.module.recommend.v2.common.u0 r38 = new com.yy.hiyo.channel.module.recommend.v2.common.u0(r0);
        r31 = r0;
        r32 = r38;
        goto L72
    L153:
        return;
    L45:
        r12 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.o0;
        goto L46
    }

    @Override // com.yy.appbase.common.helper.g.b
    public void O2(int r4) {
        ChannelListPresenter r0 = this.x;
        boolean r1 = true;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.module.recommend.v2.data.n r2 = r0.pf();
        if (r2 == null) goto L9;
        if (r2.a() != true) goto L9;
    L10:
        if (r1 == false) goto L12;
        return;
    L12:
        if (r4 >= 0) goto L14;
        return;
    L14:
        if (r4 < this.d.size()) goto L17;
        return;
    L17:
        if ((this.d.get(r4) instanceof com.yy.hiyo.channel.module.recommend.base.bean.i0) == false) goto L21;
        ge();
        return;
    L21:
        return;
    L9:
        r1 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void a9(boolean r8, @Nullable com.yy.appbase.common.c r9) {
        if (this.A == true) goto L9;
        Cd();
        if (r9 == null) goto L20;
        r9.onFinish();
        return;
    L20:
        return;
    L9:
        if (this.d.isEmpty() == false) goto L11;
        showLoading();
    L11:
        ie(this, r9, false, null, 0, 14, null);
        RoomTrack r10 = RoomTrack.INSTANCE;
        com.yy.appbase.recommend.bean.p r11 = this.g;
        Object r0 = "";
        if (r11 == null) goto L14;
        Object r12 = Integer.valueOf(r11.p());
    L15:
        String r13 = String.valueOf(r12);
        com.yy.appbase.recommend.bean.p r1 = this.g;
        if (r1 == null) goto L18;
        r0 = Long.valueOf(r1.k());
    L18:
        r10.reportChannelListRefresh(r13, String.valueOf(r0));
        return;
    L14:
        r12 = "";
        goto L15
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void clear() {
        StringBuilder r0 = new StringBuilder();
        r0.append("clear:");
        com.yy.appbase.recommend.bean.p r1 = this.g;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.k());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r0.toString(), new Object[0]);
        this.l = null;
        this.k = false;
        this.j.j();
        this.o.d();
        this.d.clear();
        this.f.notifyDataSetChanged();
        this.g = null;
        this.B = null;
        this.h = null;
        this.i = null;
        com.yy.hiyo.mvp.base.w r3 = this.c;
        if (r3 == null) goto L9;
        r3.d();
    L9:
        com.yy.hiyo.mvp.base.w r4 = this.c;
        if (r4 == null) goto L12;
        r4.a();
    L12:
        this.c = null;
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void destroy() {
        Long r0 = null;
        this.B = null;
        StringBuilder r1 = new StringBuilder();
        r1.append("destroy:");
        com.yy.appbase.recommend.bean.p r2 = this.g;
        if (r2 == null) goto L5;
        r0 = Long.valueOf(r2.k());
    L5:
        r1.append(r0);
        r1.append(", hash:");
        r1.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r1.toString(), new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.G);
        com.yy.hiyo.mvp.base.w r3 = getLifecycleHolder();
        if (r3 == null) goto L9;
        r3.a();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r4) {
        Intrinsics.checkNotNullParameter(r4, "canvas");
        super.dispatchDraw(r4);
        com.yy.appbase.recommend.bean.p r5 = this.g;
        if (r5 == null) goto L6;
        PageSpeedMonitor.a.c("party_" + r5.p() + '_' + r5.n());
        return;
    }

    @NotNull
    public final me.drakeet.multitype.f getAdapter() {
        return this.f;
    }

    @NotNull
    public final List<Object> getData() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.c getFirstChannel() {
        Object r0 = kotlin.collections.r.j0(this.d);
        if ((r0 instanceof com.yy.appbase.recommend.bean.c) == true) goto L7;
        return null;
    L7:
        return (com.yy.appbase.recommend.bean.c) r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.p getTab() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.common.helper.g.c
    public void ha() {
        long r0 = SystemClock.elapsedRealtime();
        if ((r0 - this.f950J) <= 2000) goto L6;
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "onPreloadNextPage", new Object[0]);
        h();
        this.f950J = r0;
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void hide() {
        StringBuilder r0 = new StringBuilder();
        r0.append("hide:");
        com.yy.appbase.recommend.bean.p r1 = this.g;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.k());
    L6:
        r0.append(r2);
        r0.append(", hash:");
        r0.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r0.toString(), new Object[0]);
        com.yy.base.taskexecutor.u.Y(this.H);
        this.k = false;
        this.m = false;
        this.j.u();
        com.yy.base.taskexecutor.u.Z(this.C);
        GuideHandlerManager r3 = getRadioGuideHandlerManager();
        if (r3 == null) goto L9;
        r3.j(8);
    L9:
        Ae();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull final com.yy.appbase.common.event.a r9, @Nullable Map<String, ? extends Object> r10) {
        Intrinsics.checkNotNullParameter(r9, "event");
        if ((r9 instanceof com.yy.appbase.recommend.common.c) == false) goto L15;
        com.yy.appbase.recommend.bean.p r0 = this.g;
        if (r0 == null) goto L7;
        ChannelSuppressor.a.b(r0.p(), ((com.yy.appbase.recommend.common.c) r9).a().getId());
    L7:
        com.yy.appbase.recommend.common.c r11 = (com.yy.appbase.recommend.common.c) r9;
        l0 r1 = new l0(r11.a());
        r1.e(this.g);
        r1.d(Bd(r1.a()));
        GuideHandlerManager r2 = getRadioGuideHandlerManager();
        if (r2 == null) goto L10;
        r2.h(r11.a());
    L10:
        com.yy.appbase.common.event.b r12 = this.i;
        if (r12 == null) goto L13;
        r12.ne(r1, r10);
    L13:
        return true;
    L15:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.m) == false) goto L24;
        com.yy.hiyo.channel.module.recommend.v2.common.m r13 = (com.yy.hiyo.channel.module.recommend.v2.common.m) r9;
        r0 r3 = new r0(r13.a());
        r3.g(this.g);
        r3.e(r13.b());
        com.yy.hiyo.channel.module.recommend.base.bean.n r14 = r3.b();
        if (r14 == null) goto L19;
        r3.f(yd(r14, r3.a()));
    L19:
        com.yy.appbase.common.event.b r15 = this.i;
        if (r15 == null) goto L22;
        r15.ne(r3, r10);
    L22:
        return true;
    L24:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.i) == false) goto L33;
        com.yy.hiyo.channel.module.recommend.v2.common.i r16 = (com.yy.hiyo.channel.module.recommend.v2.common.i) r9;
        p0 r4 = new p0(r16.b());
        r4.g(this.g);
        r4.e(r16.a());
        com.yy.hiyo.channel.module.recommend.base.bean.h r17 = r4.a();
        if (r17 == null) goto L28;
        r4.f(xd(r17, r4.b()));
    L28:
        com.yy.appbase.common.event.b r18 = this.i;
        if (r18 == null) goto L31;
        r18.ne(r4, r10);
    L31:
        return true;
    L33:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.e) == false) goto L38;
        m0 r5 = new m0(((com.yy.hiyo.channel.module.recommend.v2.common.e) r9).a());
        r5.c(this.g);
        com.yy.appbase.common.event.b r19 = this.i;
        if (r19 == null) goto L37;
        r19.ne(r5, r10);
    L37:
        return true;
    L38:
        int r6 = 0;
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.r) == false) goto L48;
        com.yy.hiyo.channel.module.recommend.v2.common.r r20 = (com.yy.hiyo.channel.module.recommend.v2.common.r) r9;
        com.yy.hiyo.channel.module.recommend.v2.common.t0 r7 = new com.yy.hiyo.channel.module.recommend.v2.common.t0(r20.a());
        r7.e(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.n r8 = r20.a();
        com.yy.appbase.recommend.bean.p r21 = this.g;
        if (r21 == null) goto L43;
        r6 = r21.q();
    L43:
        r8.n(r6);
        r7.d(Bd(r20.a()));
        com.yy.appbase.common.event.b r22 = this.i;
        if (r22 == null) goto L46;
        r22.ne(r7, r10);
    L46:
        return true;
    L48:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.l) == false) goto L56;
        TabDataRepository r110 = this.h;
        if (r110 == null) goto L54;
        LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.c>>> r111 = r110.E(((com.yy.hiyo.channel.module.recommend.v2.common.l) r9).a());
        if (r111 == null) goto L54;
        r111.j(getLifecycleHolder().b(), new com.yy.hiyo.channel.module.recommend.v2.main.j(this, r9));
    L54:
        return true;
    L56:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.n) == false) goto L65;
        com.yy.hiyo.channel.module.recommend.v2.common.n r23 = (com.yy.hiyo.channel.module.recommend.v2.common.n) r9;
        s0 r24 = new s0(r23.a());
        r24.h(this.g);
        r24.f(r23.b());
        com.yy.hiyo.channel.module.recommend.base.bean.n r25 = r24.b();
        if (r25 == null) goto L60;
        r24.g(yd(r25, r24.a()));
    L60:
        r24.i(r23.c());
        com.yy.appbase.common.event.b r26 = this.i;
        if (r26 == null) goto L63;
        r26.ne(r24, r10);
    L63:
        return true;
    L65:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.j) == false) goto L74;
        q0 r27 = new q0(((com.yy.hiyo.channel.module.recommend.v2.common.j) r9).a());
        r27.f(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.h r28 = r27.a();
        if (r28 == null) goto L69;
        r27.e(xd(r28, r27.b()));
    L69:
        com.yy.appbase.common.event.b r29 = this.i;
        if (r29 == null) goto L72;
        r29.ne(r27, r10);
    L72:
        return true;
    L74:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.v) == false) goto L78;
        pe(this, false, 1, null);
        return true;
    L78:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.h) == false) goto L83;
        com.yy.appbase.common.event.b r30 = this.i;
        if (r30 == null) goto L142;
        r30.ne(r9, r10);
    L142:
        return false;
    L83:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.y) == false) goto L85;
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", "OnMatchBtnClick = " + r9, new Object[0]);
        Context r31 = getContext();
        Intrinsics.checkNotNullExpressionValue(r31, "context");
        com.yy.hiyo.channel.module.recommend.v2.common.y r32 = (com.yy.hiyo.channel.module.recommend.v2.common.y) r9;
        new MultiVideoMatchDialog(r31, new h(this)).j(r32.a());
        RoomTrack.INSTANCE.reportVideoMatchClick(r32.a());
        goto L142
    L85:
        int r33 = -1;
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.w0) == false) goto L92;
        WebEnvSettings r34 = new WebEnvSettings();
        r34.url = UriProvider.e1();
        r34.isFullScreen = true;
        r34.isShowBackBtn = true;
        r34.webViewBackgroundColor = -1;
        r34.usePageTitle = true;
        r34.hidePushToast = true;
        com.yy.appbase.service.h0 r112 = (com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class);
        if (r112 == null) goto L90;
        r112.loadUrl(r34);
    L90:
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.l));
        goto L142
    L92:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.g) == false) goto L99;
        com.yy.hiyo.channel.module.recommend.v2.common.g r35 = (com.yy.hiyo.channel.module.recommend.v2.common.g) r9;
        com.yy.appbase.recommend.bean.p r113 = this.g;
        if (r113 == null) goto L96;
        int r114 = r113.q();
    L97:
        r35.b(r114);
        goto L142
    L96:
        r114 = 0;
        goto L97
    L99:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.f) == false) goto L102;
        com.yy.hiyo.channel.module.recommend.v2.common.f r36 = (com.yy.hiyo.channel.module.recommend.v2.common.f) r9;
        r36.e(this.g);
        r36.d(Bd(r36.a()));
        goto L142
    L102:
        if ((r9 instanceof y0) == false) goto L105;
        y0 r37 = (y0) r9;
        r37.e(this.g);
        r37.d(Bd(r37.a()));
        goto L142
    L105:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.x0) == false) goto L108;
        com.yy.hiyo.channel.module.recommend.v2.common.x0 r38 = (com.yy.hiyo.channel.module.recommend.v2.common.x0) r9;
        r38.e(this.g);
        r38.d(Bd(r38.a()));
        goto L142
    L108:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.i0) == false) goto L113;
        com.yy.hiyo.channel.module.recommend.v2.common.i0 r39 = (com.yy.hiyo.channel.module.recommend.v2.common.i0) r9;
        r39.e(this.g);
        Object r115 = r39.a();
        if (r115 == null) goto L142;
        r39.d(Bd(r115));
        goto L142
    L113:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.h0) == false) goto L118;
        com.yy.hiyo.channel.module.recommend.v2.common.h0 r40 = (com.yy.hiyo.channel.module.recommend.v2.common.h0) r9;
        r40.f(this.g);
        Object r116 = r40.a();
        if (r116 == null) goto L142;
        r40.e(Bd(r116));
        goto L142
    L118:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.s) == false) goto L121;
        com.yy.hiyo.channel.module.recommend.v2.common.s r41 = (com.yy.hiyo.channel.module.recommend.v2.common.s) r9;
        r41.e(this.g);
        r41.d(Bd(r41.a()));
        goto L142
    L121:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.o) == false) goto L126;
        com.yy.hiyo.channel.module.recommend.v2.common.o r42 = (com.yy.hiyo.channel.module.recommend.v2.common.o) r9;
        r42.f(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.n r117 = r42.a();
        if (r117 == null) goto L142;
        r42.e(Bd(r117));
        goto L142
    L126:
        if ((r9 instanceof com.yy.appbase.recommend.common.a) == false) goto L135;
        com.yy.appbase.common.event.b r118 = this.i;
        if (r118 == null) goto L133;
        com.yy.appbase.recommend.common.a r43 = (com.yy.appbase.recommend.common.a) r9;
        com.yy.appbase.recommend.bean.b r44 = r43.c();
        com.yy.appbase.recommend.bean.p r45 = this.g;
        Object r46 = r43.a();
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r47 = new com.yy.hiyo.channel.module.recommend.base.bean.a0();
        r47.e(r43.b());
        Object r48 = r43.a();
        if (r48 == null) goto L132;
        r33 = Integer.valueOf(Bd(r48).c()).intValue();
    L132:
        r47.f(r33);
        r47.d(r43.b());
        Unit r49 = Unit.a;
        com.yy.appbase.common.event.b.a.a(r118, new k0(r44, r45, r46, r47), null, 2, null);
    L133:
        return true;
    L135:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.c) == false) goto L138;
        com.yy.hiyo.channel.module.recommend.v2.common.c r50 = (com.yy.hiyo.channel.module.recommend.v2.common.c) r9;
        r50.g(Bd(r50.a()));
        goto L142
    L138:
        if ((r9 instanceof com.yy.hiyo.channel.module.recommend.v2.common.w) == false) goto L142;
        com.yy.hiyo.channel.module.recommend.v2.common.w r51 = (com.yy.hiyo.channel.module.recommend.v2.common.w) r9;
        r51.g(this.g);
        com.yy.hiyo.channel.module.recommend.base.bean.n r119 = r51.a();
        if (r119 == null) goto L142;
        r51.f(Bd(r119));
        goto L142
    }

    public final boolean k8() {
        return this.D;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void loadMore() {
        h();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void s0(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "countryCode");
        com.yy.appbase.recommend.bean.p r0 = this.g;
        if (r0 == null) goto L6;
        r0.v(r9);
    L6:
        ie(this, null, false, r9, 0, 11, null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        YYRecyclerView r5 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.rvList");
        Function1<Boolean, Unit> r0 = new AnonymousClass1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        RecyclerView.m r6 = this.b.c.getLayoutManager();
        if ((r6 instanceof GridLayoutManager) == false) goto L9;
        GridLayoutManager r7 = (GridLayoutManager) r6;
    L10:
        if (r7 == null) goto L12;
        int r8 = r7.findFirstVisibleItemPosition();
    L14:
        if (r8 < 2) goto L17;
        r5 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.rvList");
        r0 = new AnonymousClass2(r3);
        goto L5
    L17:
        return;
    L12:
        r8 = -1;
        goto L14
    L9:
        r7 = null;
        goto L10
    }

    public final void setMultiVideo(boolean r1) {
        this.D = r1;
        if (r1 == false) goto L6;
        this.b.d.u3();
        return;
    }

    public final void setRefreshEnable(boolean r2) {
        this.b.b.L(r2);
        if (r2 == true) goto L6;
        this.b.b.N(0.0f);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void show() {
        StringBuilder r0 = new StringBuilder();
        r0.append("show:");
        com.yy.appbase.recommend.bean.p r1 = this.g;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.k());
    L6:
        r0.append(r2);
        r0.append(", hash:");
        r0.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r0.toString(), new Object[0]);
        this.k = true;
        if (this.t == false) goto L9;
        com.yy.base.taskexecutor.u.X(new j(this), 2000);
    L9:
        this.j.t();
        com.yy.appbase.recommend.bean.p r3 = this.g;
        if (r3 != null) goto L12;
    L22:
        re();
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.n0, this.g);
        return;
    L12:
        if (r3.q() == 12) goto L16;
        MultiVideoToastPresenter r4 = this.y;
        if (r4 == null) goto L16;
        r4.Ze(r3.q());
    L16:
        com.yy.base.taskexecutor.u.X(this.H, 3000);
        PartyToastPresenter r5 = this.z;
        if (r5 == null) goto L19;
        r5.showToast(r3.q());
    L19:
        RoomTrack.INSTANCE.reportChannelPgShow(String.valueOf(r3.p()), String.valueOf(r3.k()), r3.e());
        GuideHandlerManager r6 = getRadioGuideHandlerManager();
        if (r6 == null) goto L22;
        r6.j(0);
        goto L22
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void shown() {
        StringBuilder r0 = new StringBuilder();
        r0.append("shown:");
        com.yy.appbase.recommend.bean.p r1 = this.g;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.k());
    L6:
        r0.append(r2);
        r0.append(", hash:");
        r0.append(hashCode());
        com.yy.base.logger.m.l("FTChannelNewListChannelListTabPage", r0.toString(), new Object[0]);
        this.m = true;
        if (this.l == null) goto L9;
        hideAllStatus();
        this.b.b.w();
        com.yy.appbase.common.k<Object> r3 = this.l;
        Intrinsics.e(r3);
        Ee(this, r3, false, 2, null);
        this.l = null;
    L9:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.O0, this.b.c));
        ChannelListPresenter r4 = this.x;
        if (r4 == null) goto L17;
        androidx.lifecycle.t<DeepLinkChannelParam> r5 = r4.kf();
        if (r5 == null) goto L18;
        DeepLinkChannelParam r6 = r5.f();
        if (r6 == null) goto L19;
        Kd(r6);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void wa(boolean r2) {
        Drawable r0 = getForeground();
        if (r2 == false) goto L5;
        int r3 = 127;
    L6:
        r0.setAlpha(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.appbase.common.helper.g.b
    public void z3(int r4) {
        ChannelListPresenter r0 = this.x;
        boolean r1 = true;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.module.recommend.v2.data.n r2 = r0.pf();
        if (r2 == null) goto L9;
        if (r2.a() != true) goto L9;
    L10:
        if (r1 == false) goto L12;
        return;
    L12:
        if (r4 >= 0) goto L14;
        return;
    L14:
        if (r4 < this.d.size()) goto L17;
        return;
    L17:
        if ((this.d.get(r4) instanceof com.yy.hiyo.channel.module.recommend.base.bean.i0) == false) goto L21;
        fe();
        return;
    L21:
        return;
    L9:
        r1 = false;
        goto L10
    }
}
