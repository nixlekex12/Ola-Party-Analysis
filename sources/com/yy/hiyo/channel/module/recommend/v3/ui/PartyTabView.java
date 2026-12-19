package com.yy.hiyo.channel.module.recommend.v3.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.u;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.appbase.unifyconfig.config.kb;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.ChannelListLocalStatHelper;
import com.yy.hiyo.channel.module.recommend.base.bean.a0;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.databinding.d2;
import com.yy.hiyo.channel.module.recommend.v2.common.d0;
import com.yy.hiyo.channel.module.recommend.v2.common.p0;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import com.yy.hiyo.channel.module.recommend.v2.main.ChannelListPresenter;
import com.yy.hiyo.channel.module.recommend.v2.main.e0;
import com.yy.hiyo.channel.module.recommend.v2.widget.PartyMatchView;
import com.yy.hiyo.channel.recommend.ChannelInviteMgr;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class PartyTabView extends CommonStatusLayout implements com.yy.appbase.common.event.d, com.yy.hiyo.channel.module.recommend.v3.base.b {

    @NotNull
    private static final e G = null;

    @Nullable
    private static HashMap<String, com.yy.appbase.recommend.bean.p> H;

    @NotNull
    private final k A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private i C;

    @NotNull
    private final kotlin.j D;

    @Nullable
    private u<com.yy.hiyo.channel.module.recommend.v6.a> E;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v2.widget.b F;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final com.yy.appbase.recommend.bean.r b;

    @NotNull
    private final d2 c;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.p> d;
    private boolean f;

    @NotNull
    private final e0 g;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v3.ui.g h;
    private boolean i;

    @NotNull
    private final ChannelListPresenter j;
    private boolean k;
    private long l;
    private long m;

    @Nullable
    private com.yy.appbase.recommend.bean.p n;
    private int o;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v3.base.a p;

    @Nullable
    private h q;
    private long r;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.v6.a s;

    @NotNull
    private final kotlin.j t;
    private boolean u;

    @Nullable
    private g v;
    private boolean w;
    private boolean x;
    private long y;
    private boolean z;

    public static final class a implements AdaptiveSlidingTabLayout.b {
        final /* synthetic */ PartyTabView a;

        a(PartyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.b
        public void a(int r3) {
            boolean r0 = false;
            if (r3 >= 0) goto L5;
        L7:
            if (r0 == false) goto L12;
            com.yy.appbase.recommend.bean.p r4 = (com.yy.appbase.recommend.bean.p) PartyTabView.Kc(this.a).get(r3);
            RoomTrack.INSTANCE.reportChannelListTabClick(r4.q());
            if (PartyTabView.Ec(this.a) == null) goto L13;
            ChannelListLocalStatHelper.a.o(r4.q());
            return;
        L13:
            return;
        L12:
            return;
        L5:
            if (r3 >= PartyTabView.Kc(this.a).size()) goto L7;
            r0 = true;
            goto L7
        }
    }

    public static final class b implements AdaptiveSlidingTabLayout.c {
        final /* synthetic */ PartyTabView a;

        b(PartyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void b(int r4) {
            if (((com.yy.appbase.recommend.bean.p) PartyTabView.Kc(this.a).get(r4)).r() == false) goto L12;
            List<String> r0 = ((com.yy.appbase.recommend.bean.p) PartyTabView.Kc(this.a).get(r4)).m();
            if (r0 != null) goto L7;
        L9:
            boolean r1 = false;
        L10:
            if (r1 == false) goto L12;
            PartyTabView.bd(this.a, r4);
            return;
        L7:
            if ((!r0.isEmpty()) != true) goto L9;
            r1 = true;
        L12:
            com.yy.appbase.recommend.base.a.C0758a.g(this.a, null, false, 1, null);
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void c(int r5) {
            boolean r0 = false;
            if (r5 >= 0) goto L5;
        L7:
            if (r0 == false) goto L10;
            com.yy.appbase.recommend.bean.p r6 = (com.yy.appbase.recommend.bean.p) PartyTabView.Kc(this.a).get(r5);
            RoomTrack.INSTANCE.reportChannelTabClick(String.valueOf(r6.p()), String.valueOf(r6.k()), r6.e());
            return;
        L10:
            return;
        L5:
            if (r5 >= PartyTabView.Kc(this.a).size()) goto L7;
            r0 = true;
            goto L7
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ PartyTabView a;

        c(PartyTabView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(PartyTabView r0, int r1) {
            b(r0, r1);
        }

        private static final void b(PartyTabView r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PartyTabView.bd(r1, r2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(final int r5) {
            PartyTabView r0 = this.a;
            if (PartyTabView.Ec(r0) == null) goto L5;
            boolean r1 = true;
        L6:
            PartyTabView.Uc(r0, r5, r1);
            if (PartyTabView.Sc(this.a) == true) goto L9;
        L15:
            com.yy.appbase.recommend.bean.p r6 = PartyTabView.Ec(this.a);
            if (r6 == null) goto L19;
            PartyTabView.Vc(this.a, r6);
            return;
        L19:
            return;
        L9:
            if (PartyTabView.Tc(this.a) == true) goto L15;
            if (TabDataRepository.a.c(TabDataRepository.p, (com.yy.appbase.recommend.bean.p) PartyTabView.Kc(this.a).get(r5), null, 2, null).s() == true) goto L13;
            long r2 = 1000;
        L14:
            final PartyTabView r3 = this.a;
            com.yy.base.taskexecutor.u.X(new o(r3, r5), r2);
            goto L15
        L13:
            r2 = 0;
            goto L14
        L5:
            r1 = false;
            goto L6
        }
    }

    public static final class d extends q {
        d() {
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.ui.q, com.scwang.smartrefresh.layout.listener.c
        public void g2(@Nullable com.scwang.smartrefresh.layout.api.f r1, boolean r2) {
            super.g2(r1, r2);
        }
    }

    private static final class e {
        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface f {
        void a();

        void b(int r1, int r2);
    }

    public static final class g implements Runnable {

        @NotNull
        private final com.yy.hiyo.channel.module.recommend.v2.base.a a;

        public g(@NotNull com.yy.hiyo.channel.module.recommend.v2.base.a r2) {
            Intrinsics.checkNotNullParameter(r2, "tabPage");
            this.a = r2;
        }

        @NotNull
        public final com.yy.hiyo.channel.module.recommend.v2.base.a a() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.shown();
        }
    }

    public interface h {
        void a(@NotNull com.yy.appbase.recommend.bean.p r1, @Nullable com.yy.appbase.recommend.bean.p r2);
    }

    public static final class i {
        private boolean a;
        private boolean b;

        public i() {
            this.a = true;
        }

        public final boolean a() {
            if (this.a == true) goto L7;
            return true;
        L7:
            return this.b;
        }
    }

    public static final class j implements f {
        final /* synthetic */ PartyTabView a;

        j(PartyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.ui.PartyTabView.f
        public void a() {
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.ui.PartyTabView.f
        public void b(int r2, int r3) {
            com.yy.hiyo.channel.module.recommend.v2.widget.b r0 = PartyTabView.Ic(this.a);
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }
    }

    public static final class k implements com.yy.hiyo.channel.module.recommend.base.covermedia.d {
        final /* synthetic */ PartyTabView a;

        k(PartyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.base.covermedia.d
        public void a(@NotNull com.yy.appbase.nation.a r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            d0 r0 = new d0(r4.a());
            r0.c(Intrinsics.c("more_btn", r4.a()));
            com.yy.appbase.common.event.b r5 = PartyTabView.Oc(this.a).getEventHandler();
            if (r5 == null) goto L5;
            com.yy.appbase.common.event.b.a.a(r5, r0, null, 2, null);
        L5:
            RoomTrack.INSTANCE.reportClickNationIcon(r0.a());
        }
    }

    public static final class l implements com.yy.appbase.common.c {
        final /* synthetic */ PartyTabView a;

        l(PartyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            PartyTabView.ad(this.a, true);
            PartyTabView.Bc(this.a);
        }
    }

    static {
        G = new e(null);
    }

    public PartyTabView(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull com.yy.appbase.recommend.bean.r r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "topTab");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        d2 r8 = d2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…yTabViewBinding::inflate)");
        this.c = r8;
        this.d = new ArrayList();
        e0 r9 = new e0(this.a, false, this.b.d());
        this.g = r9;
        ChannelListPresenter r0 = (ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class);
        this.j = r0;
        this.o = -1;
        this.t = kotlin.k.b(new PartyTabView$thisEventHandlerProvider$2(this));
        this.u = true;
        this.A = new k(this);
        this.B = kotlin.k.b(new PartyTabView$globalFlagsListWindow$2(this));
        this.C = new i();
        this.D = kotlin.k.b(new PartyTabView$mBinder$2(this));
        r8.c.setAdapter(r9);
        r8.c.f(false);
        AdaptiveSlidingTabLayout r10 = r8.b;
        YYViewPager r1 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.channelViewPager");
        r10.setupViewPager(r1);
        r8.b.setTabChangeListener(new a(this));
        r8.b.setTabClickListener(new b(this));
        r8.c.addOnPageChangeListener(new c(this));
        setRequestCallback(new com.yy.hiyo.channel.module.recommend.v3.ui.k(this));
        setNoDataCallback(new com.yy.hiyo.channel.module.recommend.v3.ui.l(this));
        u<com.yy.hiyo.channel.module.recommend.v6.a> r11 = new m(this);
        this.E = r11;
        r0.mf().j(this.a.G2(), r11);
        r8.d.T(new n(this));
        r8.d.S(new d());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r12 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r8 = d2.b(r12, this);
        goto L7
    }

    private static final void Ac(PartyTabView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.vd();
    }

    public static final /* synthetic */ void Bc(PartyTabView r0) {
        r0.dd();
    }

    private static final void Bd(PartyTabView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.x == false) goto L6;
        r1.vd();
        return;
    }

    public static final /* synthetic */ ChannelListPresenter Cc(PartyTabView r0) {
        return r0.j;
    }

    private final void Cd(int r2, boolean r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 < this.g.getCount()) goto L6;
        return;
    L6:
        if (r2 == this.c.b.getCurTabIdx()) goto L9;
        this.c.b.i(r2, r3);
    L9:
        if (this.n != null) goto L14;
        sd(r2, false);
        return;
    }

    private final void Dd(int r12) {
        if (r12 < this.d.size()) goto L5;
        return;
    L5:
        if (this.d.get(r12).r() == false) goto L71;
        List<String> r0 = this.d.get(r12).m();
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L72;
        com.yy.hiyo.channel.module.recommend.v2.base.a r2 = this.g.b(this.o);
        if (r2 == null) goto L16;
        r2.wa(true);
    L16:
        ArrayList r4 = new ArrayList();
        List<String> r3 = this.d.get(r12).m();
        if (r3 == null) goto L24;
        Iterator<T> r5 = r3.iterator();
    L20:
        if (r5.hasNext() == false) goto L24;
        com.yy.appbase.nation.a r6 = GlobalNationManager.h(GlobalNationManager.a, (String) r5.next(), null, 2, null);
        if (r6 == null) goto L20;
        r4.add(r6);
    L24:
        ArrayList r7 = new ArrayList();
        List<String> r8 = this.d.get(r12).h();
        if (r8 == null) goto L32;
        Iterator<T> r9 = r8.iterator();
    L28:
        if (r9.hasNext() == false) goto L32;
        com.yy.appbase.nation.a r10 = GlobalNationManager.h(GlobalNationManager.a, (String) r9.next(), null, 2, null);
        if (r10 == null) goto L28;
        r7.add(r10);
    L32:
        getGlobalFlagsListWindow().f(r4, this.d.get(r12).g(), r7, this.d.get(r12).k(), true, qd());
        getGlobalFlagsListWindow().showAsDropDown(this.c.b);
        List<?> r13 = getGlobalFlagsListWindow().b().s();
        if (r13 != null) goto L35;
    L38:
        boolean r14 = true;
    L39:
        if (r14 == true) goto L52;
        StringBuilder r15 = new StringBuilder();
        int r11 = getGlobalFlagsListWindow().b().s().size();
        List<?> r16 = getGlobalFlagsListWindow().b().s();
        Intrinsics.checkNotNullExpressionValue(r16, "globalFlagsListWindow.adapter.items");
        Iterator<T> r17 = r16.iterator();
        int r18 = 0;
    L42:
        if (r17.hasNext() == false) goto L51;
        Object r19 = r17.next();
        int r20 = r18 + 1;
        if (r18 >= 0) goto L47;
        kotlin.collections.r.v();
    L47:
        if (r18 != (r11 - 1)) goto L49;
        r15.append(r19);
    L50:
        r18 = r20;
        goto L42
    L49:
        StringBuilder r21 = new StringBuilder();
        r21.append(r19);
        r21.append(',');
        r15.append(r21.toString());
        goto L50
    L51:
        RoomTrack.INSTANCE.reportShowTabNationList(r15.toString());
    L52:
        com.yy.hiyo.channel.module.recommend.v3.ui.g r110 = this.h;
        if (r110 == null) goto L55;
        r110.e(true);
    L55:
        d1.u("fist_fold_guide" + this.b.d(), false);
        return;
    L35:
        if (r13.isEmpty() == true) goto L38;
        r14 = false;
        goto L39
    L72:
        return;
    L9:
        if ((!r0.isEmpty()) != true) goto L11;
        r1 = true;
        goto L12
    }

    public static final /* synthetic */ com.yy.appbase.recommend.bean.p Ec(PartyTabView r0) {
        return r0.n;
    }

    public static final /* synthetic */ int Fc(PartyTabView r0) {
        return r0.o;
    }

    private final void Fd(final List<com.yy.appbase.recommend.bean.p> r13) {
        if (r13 != null) goto L4;
        r13 = kotlin.collections.r.m();
    L4:
        this.d.clear();
        this.d.addAll(r13);
        this.g.c(r13);
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r13.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        com.yy.appbase.recommend.bean.p r4 = (com.yy.appbase.recommend.bean.p) r1.next();
        com.yy.hiyo.channel.module.recommend.v3.ui.a.C1491a r3 = com.yy.hiyo.channel.module.recommend.v3.ui.a.g;
        r0.add(new com.yy.hiyo.channel.module.recommend.v3.ui.a(r4, r3.c(r4.q()), com.yy.hiyo.channel.module.recommend.v3.ui.a.C1491a.b(r3, r4.q(), 0, 2, null), 0.0f, 0.0f, 0, 56, null));
        goto L6
    L8:
        com.yy.hiyo.channel.module.recommend.v3.ui.g r2 = new com.yy.hiyo.channel.module.recommend.v3.ui.g(r0, qd());
        this.h = r2;
        AdaptiveSlidingTabLayout r5 = this.c.b;
        Intrinsics.e(r2);
        r5.setTabAdapter(r2);
        if (this.d.size() > 1) goto L11;
        AdaptiveSlidingTabLayout r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.channelSlidingTabs");
        com.yy.weight.extensions.k.E(r6);
    L13:
        if (r13.isEmpty() == false) goto L15;
        showNoData();
        return;
    L15:
        hideAllStatus();
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.recommend.v3.ui.h(this, r13));
        return;
    L11:
        AdaptiveSlidingTabLayout r7 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.channelSlidingTabs");
        com.yy.weight.extensions.k.Y(r7);
        goto L13
    }

    private static final void Gd(PartyTabView r8, List r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$tabs");
        com.yy.appbase.recommend.bean.r r0 = r8.b;
        Boolean r2 = null;
        if (r0 != null) goto L5;
    L19:
        String r1 = null;
        com.yy.appbase.recommend.bean.p r3 = null;
    L20:
        int r10 = r8.hd(r9, r8.s, r3);
        if (r10 >= 0) goto L23;
        r10 = 0;
    L23:
        if (r3 == null) goto L28;
        if (r1 == null) goto L28;
        HashMap<String, com.yy.appbase.recommend.bean.p> r4 = H;
        if (r4 == null) goto L28;
        com.yy.appbase.recommend.bean.p r5 = r4.remove(r1);
    L28:
        com.yy.hiyo.channel.module.recommend.v6.a r6 = r8.s;
        if (r6 == null) goto L32;
        r2 = r6.e();
    L32:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L34;
        return;
    L34:
        com.yy.hiyo.channel.module.recommend.v6.a r7 = r8.s;
        if (r7 == null) goto L38;
        r7.f(Boolean.TRUE);
    L38:
        r8.Cd(r10, false);
        return;
    L5:
        if (H == null) goto L19;
        r1 = r8.id(r0);
        HashMap<String, com.yy.appbase.recommend.bean.p> r11 = H;
        if (r11 == null) goto L9;
        r3 = r11.get(r1);
    L10:
        Object[] r12 = new Object[3];
        if (r3 == null) goto L13;
        String r13 = r3.l();
    L14:
        r12[0] = r13;
        if (r3 == null) goto L17;
        Long r14 = Long.valueOf(r3.k());
    L18:
        r12[1] = r14;
        r12[2] = r8.b.b();
        com.yy.base.logger.m.l("PartyTabView", "lastSelectTab:%s,%s, TopTab:%s", r12);
        goto L20
    L17:
        r14 = null;
        goto L18
    L13:
        r13 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.v2.widget.b Ic(PartyTabView r0) {
        return r0.F;
    }

    public static final /* synthetic */ k Jc(PartyTabView r0) {
        return r0.A;
    }

    public static final /* synthetic */ List Kc(PartyTabView r0) {
        return r0.d;
    }

    public static final /* synthetic */ e0 Mc(PartyTabView r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.v3.ui.g Nc(PartyTabView r0) {
        return r0.h;
    }

    public static final /* synthetic */ CommonEventHandlerProvider Oc(PartyTabView r0) {
        return r0.getThisEventHandlerProvider();
    }

    public static final /* synthetic */ boolean Sc(PartyTabView r0) {
        return r0.kd();
    }

    public static final /* synthetic */ boolean Tc(PartyTabView r0) {
        return r0.qd();
    }

    public static final /* synthetic */ void Uc(PartyTabView r0, int r1, boolean r2) {
        r0.sd(r1, r2);
    }

    public static final /* synthetic */ void Vc(PartyTabView r0, com.yy.appbase.recommend.bean.p r1) {
        r0.xd(r1);
    }

    public static final /* synthetic */ void Yc(PartyTabView r0, boolean r1) {
        r0.z = r1;
    }

    public static final /* synthetic */ void ad(PartyTabView r0, boolean r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void bd(PartyTabView r0, int r1) {
        r0.Dd(r1);
    }

    private final void cd(i r2) {
        if (r2.a() == true) goto L5;
        return;
    L5:
        if (this.i == false) goto L9;
        rd(r2);
        return;
    }

    private final void dd() {
        if (this.u == false) goto L6;
        this.c.d.w();
        cd(this.C);
        return;
    }

    private final void ed() {
        com.yy.hiyo.channel.module.recommend.v2.base.a r0 = this.g.b(this.o);
        g r1 = this.v;
        if (r1 != null) goto L5;
    L7:
        if (r0 == null) goto L9;
        r0.hide();
    L9:
        com.yy.hiyo.channel.module.recommend.v2.widget.b r2 = this.F;
        if (r2 == null) goto L17;
        if (r0 == null) goto L15;
        com.yy.appbase.recommend.bean.p r3 = r0.getTab();
        if (r3 == null) goto L15;
        int r4 = r3.q();
    L16:
        r2.a(r4);
    L15:
        r4 = 0;
    L17:
        SwordHelper.detachViewLevelAndOverDraw(this);
        return;
    L5:
        if (Intrinsics.c(r1.a(), r0) == false) goto L7;
        com.yy.base.taskexecutor.u.Y(r1);
        this.v = null;
        goto L7
    }

    public static /* synthetic */ void gc(PartyTabView r0, int r1) {
        uc(r0, r1);
    }

    private final void gd(boolean r4) {
        com.yy.hiyo.channel.module.recommend.v2.base.a r0 = this.g.b(this.o);
        if (r0 == null) goto L5;
        r0.show();
    L5:
        g r1 = this.v;
        if (r1 == null) goto L8;
        com.yy.base.taskexecutor.u.Y(r1);
    L8:
        if (r4 == false) goto L11;
        if (r0 == null) goto L11;
        g r5 = new g(r0);
        com.yy.base.taskexecutor.u.X(r5, 300);
        this.v = r5;
    L13:
        this.j.uf(new j(this));
        com.yy.hiyo.channel.module.recommend.v2.widget.b r6 = this.F;
        if (r6 == null) goto L21;
        if (r0 == null) goto L19;
        com.yy.appbase.recommend.bean.p r2 = r0.getTab();
        if (r2 == null) goto L19;
        int r3 = r2.q();
    L20:
        r6.e(r3);
    L19:
        r3 = 0;
    L21:
        com.yy.appbase.recommend.bean.p r7 = this.n;
        if (r7 == null) goto L25;
        SwordHelper.checkViewLevelAndOverDraw(this, r7.l());
        return;
    L25:
        return;
    L11:
        if (r0 == null) goto L13;
        r0.shown();
        goto L13
    }

    private final com.yy.hiyo.channel.module.recommend.base.covermedia.a getGlobalFlagsListWindow() {
        return (com.yy.hiyo.channel.module.recommend.base.covermedia.a) this.B.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.D.getValue();
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.t.getValue();
    }

    public static /* synthetic */ void hc(PartyTabView r0, com.scwang.smartrefresh.layout.api.i r1) {
        Ac(r0, r1);
    }

    private final int hd(List<com.yy.appbase.recommend.bean.p> r12, com.yy.hiyo.channel.module.recommend.v6.a r13, com.yy.appbase.recommend.bean.p r14) {
        boolean r1 = true;
        int r2 = 0;
        if (r13 == null) goto L36;
        int r3 = this.d.size();
        int r4 = r13.a();
        if (r4 < 0) goto L8;
        if (r4 >= r3) goto L8;
        boolean r5 = true;
    L9:
        if (r5 == false) goto L13;
        return r13.a();
    L13:
        if (r13.d() < 0) goto L36;
        Iterator<com.yy.appbase.recommend.bean.p> r6 = r12.iterator();
        int r7 = 0;
    L16:
        if (r6.hasNext() == false) goto L28;
        com.yy.appbase.recommend.bean.p r8 = r6.next();
        if (r8.q() == r13.d()) goto L20;
    L24:
        boolean r9 = false;
    L25:
        if (r9 == true) goto L29;
        r7 = r7 + 1;
    L29:
        if (r7 >= 0) goto L31;
    L33:
        boolean r15 = false;
    L34:
        if (r15 == false) goto L36;
        return r7;
    L31:
        if (r7 >= this.d.size()) goto L33;
        r15 = true;
        goto L34
    L20:
        if (r13.b() != (-1)) goto L22;
    L23:
        r9 = true;
        goto L25
    L22:
        if (r8.k() != r13.b()) goto L24;
    L28:
        r7 = -1;
    L8:
        r5 = false;
    L36:
        if (r14 == null) goto L57;
        Iterator<com.yy.appbase.recommend.bean.p> r16 = r12.iterator();
        int r10 = 0;
    L39:
        if (r16.hasNext() == false) goto L49;
        com.yy.appbase.recommend.bean.p r11 = r16.next();
        if (r11.q() == r14.q()) goto L43;
    L45:
        boolean r17 = false;
    L46:
        if (r17 == true) goto L50;
        r10 = r10 + 1;
    L50:
        if (r10 >= 0) goto L52;
    L54:
        r1 = false;
    L55:
        if (r1 == false) goto L70;
        return r10;
    L70:
        Iterator<com.yy.appbase.recommend.bean.p> r18 = r12.iterator();
    L72:
        if (r18.hasNext() == false) goto L86;
        if (r18.next().f() == true) goto L77;
        r2 = r2 + 1;
        goto L72
    L77:
        return r2;
    L86:
        return -1;
    L52:
        if (r10 >= this.d.size()) goto L54;
    L43:
        if (r11.k() != r14.k()) goto L45;
        r17 = true;
        goto L46
    L49:
        r10 = -1;
        goto L50
    L57:
        int r19 = d1.l("key_default_channel_list_tab", -1);
        Iterator<com.yy.appbase.recommend.bean.p> r110 = r12.iterator();
        int r20 = 0;
    L59:
        if (r110.hasNext() == false) goto L67;
        if (r110.next().q() != r19) goto L63;
        boolean r21 = true;
    L64:
        if (r21 == true) goto L68;
        r20 = r20 + 1;
    L68:
        if (r20 == (-1)) goto L70;
        return r20;
    L63:
        r21 = false;
        goto L64
    L67:
        r20 = -1;
        goto L68
    }

    private final String id(com.yy.appbase.recommend.bean.r r3) {
        return r3.d() + '_' + r3.b() + ')';
    }

    public static /* synthetic */ void jc(PartyTabView r0) {
        Bd(r0);
    }

    private final boolean kd() {
        return d1.g("fist_fold_guide" + this.b.d(), true);
    }

    public static /* synthetic */ void lc(PartyTabView r0) {
        pd(r0);
    }

    public static /* synthetic */ void mc(PartyTabView r0) {
        wc(r0);
    }

    private final void od() {
        com.yy.appbase.recommend.bean.p r0 = this.n;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L18;
        com.yy.appbase.recommend.bean.p r3 = this.n;
        if (r3 != null) goto L12;
    L14:
        boolean r4 = false;
    L15:
        if (r4 == true) goto L18;
        return;
    L12:
        if (r3.q() != 12) goto L14;
        r4 = true;
    L18:
        if (this.c.f.f() == false) goto L20;
        return;
    L20:
        boolean r5 = !com.yy.base.env.a.e();
        if (r5 == false) goto L23;
    L27:
        if (r5 == false) goto L39;
        List<MatchGameItemBean> r6 = ((com.yy.hiyo.match_game.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.match_game.base.service.a.class)).V();
        if (r6 != null) goto L31;
    L34:
        if (r1 == false) goto L36;
        return;
    L36:
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        PartyMatchView r8 = new PartyMatchView(r7);
        this.F = r8;
        this.c.f.c(r8);
        ViewGroup.LayoutParams r9 = r8.getLayoutParams();
        if (r9 == null) goto L39;
        r9.height = CommonExtensionsKt.d(40).intValue();
        goto L39
    L31:
        if (r6.isEmpty() == true) goto L34;
        r1 = false;
    L39:
        com.yy.hiyo.channel.module.recommend.v2.widget.b r10 = this.F;
        if (r10 == null) goto L42;
        r10.setPresenter(this.j);
    L42:
        com.yy.hiyo.channel.module.recommend.v2.widget.b r11 = this.F;
        if (r11 == null) goto L49;
        com.yy.appbase.recommend.bean.p r12 = this.n;
        if (r12 == null) goto L47;
        int r13 = r12.q();
    L48:
        r11.e(r13);
        goto L49
    L47:
        r13 = 0;
    L49:
        if (r5 == true) goto L51;
        return;
    L51:
        if (d1.g("key_has_shown_social_match_guide", false) == true) goto L56;
        postDelayed(new com.yy.hiyo.channel.module.recommend.v3.ui.j(this), 2000);
        return;
    L56:
        return;
    L23:
        if (this.j.pf().a() == true) goto L25;
        return;
    L25:
        if (kb.c.a() == false) goto L27;
        return;
    L5:
        if (r0.q() != 1) goto L7;
        r2 = true;
        goto L8
    }

    public static /* synthetic */ void pc(PartyTabView r0, List r1) {
        Gd(r0, r1);
    }

    private static final void pd(PartyTabView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.recommend.v2.widget.b r0 = r2.F;
        if (r0 == null) goto L6;
        Context r3 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        r0.d(r3);
        return;
    }

    public static /* synthetic */ void qc(PartyTabView r0, com.yy.hiyo.channel.module.recommend.v6.a r1) {
        xc(r0, r1);
    }

    private final boolean qd() {
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.O.getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.b.d() != 1) goto L7;
        return true;
    }

    private final void rd(i r1) {
        hideAllStatus();
    }

    private final void sd(int r4, boolean r5) {
        boolean r0 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.appbase.recommend.bean.p r1 = this.d.get(r4);
        if (Intrinsics.c(r1, this.n) == false) goto L12;
        return;
    L12:
        wd();
        ed();
        h r2 = this.q;
        if (r2 == null) goto L15;
        r2.a(r1, this.n);
    L15:
        this.n = r1;
        this.o = r4;
        this.r = System.currentTimeMillis();
        if (this.w == false) goto L18;
        gd(r5);
    L18:
        od();
        return;
    L5:
        if (r4 >= this.g.getCount()) goto L7;
        r0 = true;
        goto L7
    }

    private static final void uc(PartyTabView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.recommend.base.a.C0758a.e(r2, false, 1, null);
    }

    private final void vd() {
        int r0 = this.c.b.getCurTabIdx();
        this.u = false;
        com.yy.hiyo.channel.module.recommend.v2.base.a r1 = this.g.b(r0);
        if (r1 == null) goto L5;
        r1.a9(false, new l(this));
    L5:
        com.yy.hiyo.channel.module.recommend.v3.base.a r2 = this.p;
        if (r2 == null) goto L9;
        r2.xb();
        return;
    }

    private static final void wc(PartyTabView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.recommend.base.a.C0758a.e(r3, false, 1, null);
    }

    private final void wd() {
        com.yy.appbase.recommend.bean.p r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.r <= 0) goto L9;
        long r9 = System.currentTimeMillis() - this.r;
        RoomTrack.INSTANCE.reportChannelListShow(r0.k(), r0.q(), r9);
        return;
    }

    private static final void xc(PartyTabView r3, com.yy.hiyo.channel.module.recommend.v6.a r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.c() != (-1)) goto L7;
    L9:
        r3.s = r4;
        boolean r0 = true;
        if ((!r3.d.isEmpty()) == false) goto L25;
        int r5 = r3.hd(r3.d, r3.s, null);
        if (r5 >= 0) goto L14;
    L16:
        r0 = false;
    L17:
        if (r0 == false) goto L26;
        com.yy.hiyo.channel.module.recommend.v6.a r1 = r3.s;
        if (r1 == null) goto L22;
        r1.f(Boolean.TRUE);
    L22:
        r3.Cd(r5, false);
        return;
    L26:
        return;
    L14:
        if (r5 >= r3.d.size()) goto L16;
    L25:
        return;
    L7:
        if (r4.c() == r3.b.d()) goto L9;
    }

    private final void xd(com.yy.appbase.recommend.bean.p r4) {
        if (this.b.d() != 1) goto L5;
        String r5 = String.valueOf(r4.k());
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_class_tab_click").p("channel_class_type", r5));
        return;
    L5:
        r5 = String.valueOf(r4.q());
        goto L6
    }

    private final void yd(List<com.yy.appbase.recommend.bean.p> r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        int r3 = r6.size();
    L11:
        if (r1 >= r3) goto L17;
        if (r1 == r6.size()) goto L15;
        StringBuilder r4 = new StringBuilder();
        r4.append(r6.get(r1).q());
        r4.append('#');
        r0.append(r4.toString());
    L16:
        r1 = r1 + 1;
        goto L11
    L15:
        r0.append(r6.get(r1).q());
    L17:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_class_tab_show").p("channel_class_type", r0.toString()));
        return;
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final void zd() {
        this.x = true;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.module.recommend.v3.ui.i(this), 1500);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void destroy() {
        if (this.f == false) goto L5;
        return;
    L5:
        Object[] r0 = new Object[3];
        com.yy.appbase.recommend.bean.r r2 = this.b;
        Long r3 = null;
        if (r2 == null) goto L8;
        String r4 = r2.b();
    L9:
        r0[0] = r4;
        com.yy.appbase.recommend.bean.p r1 = this.n;
        if (r1 == null) goto L12;
        String r5 = r1.l();
    L13:
        r0[1] = r5;
        com.yy.appbase.recommend.bean.p r6 = this.n;
        if (r6 == null) goto L16;
        r3 = Long.valueOf(r6.k());
    L16:
        r0[2] = r3;
        com.yy.base.logger.m.l("PartyTabView", "lastSelectTab destroy curTopTab:%s, curTab:%s,%s", r0);
        if (this.b != null) goto L19;
    L30:
        this.f = true;
        u<com.yy.hiyo.channel.module.recommend.v6.a> r7 = this.E;
        if (r7 == null) goto L33;
        this.j.mf().o(r7);
    L33:
        this.g.destroy();
        if (d1.l("playtableakopt", 1) != 1) goto L39;
        com.yy.hiyo.channel.module.recommend.v3.ui.g r8 = this.h;
        if (r8 == null) goto L40;
        r8.d();
        return;
    L40:
        return;
    L39:
        return;
    L19:
        if (this.n == null) goto L30;
        if (com.yy.base.utils.g.e() == true) goto L25;
        if (d1.l("playtabrecyclelast", 1) != 1) goto L30;
    L25:
        if (H != null) goto L27;
        H = new HashMap();
    L27:
        HashMap<String, com.yy.appbase.recommend.bean.p> r9 = H;
        if (r9 == null) goto L30;
        String r10 = id(this.b);
        com.yy.appbase.recommend.bean.p r11 = this.n;
        Intrinsics.e(r11);
        com.yy.appbase.recommend.bean.p r12 = r9.put(r10, r11);
        goto L30
    L12:
        r5 = null;
        goto L13
    L8:
        r4 = null;
        goto L9
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.base.b
    @NotNull
    public String getName() {
        return this.b.b();
    }

    @Nullable
    public final h getTabChangedListener() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.base.b
    public int getType() {
        return this.b.d();
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r7, @Nullable Map<String, ? extends Object> r8) {
        Intrinsics.checkNotNullParameter(r7, "event");
        if ((r7 instanceof com.yy.hiyo.channel.module.recommend.v2.common.i) == false) goto L10;
        com.yy.hiyo.channel.module.recommend.v2.common.i r9 = (com.yy.hiyo.channel.module.recommend.v2.common.i) r7;
        p0 r0 = new p0(r9.b());
        com.yy.hiyo.channel.module.recommend.base.bean.h r3 = com.yy.hiyo.channel.module.recommend.v3.data.a.a.c().f();
        if (r3 == null) goto L7;
        r0.e(r3);
        a0 r4 = new a0();
        r4.e(-1);
        r4.f(0);
        r4.d(r3.a().indexOf(r9.b()));
        r0.f(r4);
    L7:
        this.j.lf().ne(r0, r8);
        return true;
    L10:
        if ((r7 instanceof d0) == false) goto L28;
        d0 r10 = (d0) r7;
        if (r10.b() == false) goto L14;
        getGlobalFlagsListWindow().a();
    L27:
        return true;
    L14:
        int r11 = this.c.b.getCurTabIdx();
        com.yy.hiyo.channel.module.recommend.v2.base.a r12 = this.g.b(r11);
        if (r12 == null) goto L17;
        r12.s0(r10.a());
    L17:
        AdaptiveSlidingTabLayout.a r13 = this.c.b.getAdapter();
        if (r13 == null) goto L20;
        r13.s0(r10.a());
    L20:
        getGlobalFlagsListWindow().dismiss();
        if (qd() == true) goto L27;
        StringBuilder r14 = new StringBuilder();
        r14.append("default_country_code");
        com.yy.appbase.recommend.bean.p r1 = this.n;
        if (r1 == null) goto L25;
        Long r2 = Long.valueOf(r1.k());
    L26:
        r14.append(r2);
        d1.y(r14.toString(), r10.a());
        goto L27
    L25:
        r2 = null;
        goto L26
    L28:
        return false;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r4) {
        int r0 = this.d.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        if (this.d.get(r1).q() == r4) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        com.yy.hiyo.channel.module.recommend.v2.base.a r5 = this.g.b(r1);
        if (r5 == null) goto L14;
        r5.loadMore();
        return;
    L14:
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(long r6) {
        int r0 = this.d.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        if (this.d.get(r1).k() == r6) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        com.yy.hiyo.channel.module.recommend.v2.base.a r7 = this.g.b(r1);
        if (r7 == null) goto L14;
        r7.loadMore();
        return;
    L14:
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r5) {
        com.yy.base.logger.m.l("PartyTabView", this.b.b() + " onAttach isReAttach=" + r5, new Object[0]);
        if (r5 == false) goto L5;
        return;
    L5:
        if (this.y != 0) goto L9;
        this.y = System.currentTimeMillis();
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onDetach() {
        com.yy.base.logger.m.l("PartyTabView", this.b.b() + " onDetach", new Object[0]);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        com.yy.base.logger.m.l("PartyTabView", this.b.b() + " onPageHide", new Object[0]);
        this.w = false;
        this.l = System.currentTimeMillis();
        wd();
        ed();
        if (this.z == false) goto L6;
        getGlobalFlagsListWindow().dismiss();
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        com.yy.base.logger.m.l("PartyTabView", this.b.b() + " onPageShow", new Object[0]);
        boolean r0 = true;
        this.w = true;
        long r2 = System.currentTimeMillis();
        long r4 = this.l;
        if (r4 > 0) goto L5;
    L7:
        boolean r5 = false;
    L8:
        this.l = 0;
        gd(false);
        long r8 = this.y;
        if (r8 > 0) goto L11;
    L13:
        r0 = r5;
    L14:
        if (r0 == false) goto L16;
        zd();
    L16:
        this.y = -1;
        this.r = System.currentTimeMillis();
        this.m = System.currentTimeMillis();
        return;
    L11:
        if ((r2 - r8) <= com.yy.hiyo.channel.module.recommend.common.a.a.a(this.b.d())) goto L13;
    L5:
        if ((r2 - r4) <= com.yy.hiyo.channel.module.recommend.common.a.a.a(this.b.d())) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        boolean r1 = false;
        com.yy.base.logger.m.l("PartyTabView", this.b.b() + " onPageShown", new Object[0]);
        this.i = true;
        if (this.k == true) goto L5;
        Fd(this.b.c());
        yd(this.b.c());
        this.k = true;
    L5:
        cd(this.C);
        com.yy.hiyo.channel.module.recommend.v2.base.a r2 = this.g.b(this.o);
        if (r2 == null) goto L8;
        com.yy.appbase.recommend.bean.c r3 = r2.getFirstChannel();
    L9:
        ChannelInviteMgr.a.f(r3);
        if (this.b.d() != 0) goto L19;
        com.yy.appbase.recommend.bean.p r4 = this.n;
        if (r4 != null) goto L14;
    L16:
        if (r1 == false) goto L27;
        RoomTrack.INSTANCE.reportChannelShow();
    L27:
        od();
        return;
    L14:
        if (r4.q() != 1) goto L16;
        r1 = true;
        goto L16
    L19:
        if (this.b.d() != 1) goto L27;
        com.yy.appbase.recommend.bean.p r5 = this.n;
        if (r5 != null) goto L23;
    L25:
        if (r1 == false) goto L27;
        RoomTrack.INSTANCE.reportLiveShow();
        goto L27
    L23:
        if (r5.q() != 5) goto L25;
        r1 = true;
        goto L25
    L8:
        r3 = null;
        goto L9
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        com.yy.hiyo.channel.module.recommend.v3.base.b.a.a(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r1) {
        this.x = false;
        Fd(this.b.c());
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshDataFromCache() {
        if ((!this.d.isEmpty()) == true) goto L5;
        return;
    L5:
        if (this.u == false) goto L9;
        this.x = false;
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        vd();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        com.yy.hiyo.channel.module.recommend.v2.base.a r0 = this.g.b(this.o);
        if (r0 == null) goto L6;
        r0.scrollTopRefresh(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.base.b
    public void setFollowCallback(@NotNull com.yy.hiyo.channel.module.recommend.v3.base.a r2) {
        Intrinsics.checkNotNullParameter(r2, "iFollowCallback");
        this.p = r2;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        com.yy.hiyo.channel.module.recommend.v3.base.b.a.b(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        com.yy.hiyo.channel.module.recommend.v3.base.b.a.c(this, r1);
    }

    public final void setTabChangedListener(@Nullable h r1) {
        this.q = r1;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        com.yy.hiyo.channel.module.recommend.v3.base.b.a.d(this, r1);
    }
}
