package com.yy.hiyo.record.common.mtv.component;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.mtv.musiclib.history.MusicLibHistoryPresenter;
import com.yy.hiyo.record.common.mtv.musiclib.rank.MusicLibRankingPresenter;
import com.yy.hiyo.record.common.mtv.musiclib.singer.MusicLibSingersPresenter;
import com.yy.hiyo.record.common.mtv.presenter.MtvMusiclPresenter;
import com.yy.hiyo.record.data.MusicInfo;
import com.yy.hiyo.record.record.frame.FrameMainPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class x extends com.yy.hiyo.record.common.mtv.component.a implements j.a, com.yy.hiyo.record.common.music.b, com.yy.hiyo.record.common.mtv.musiclib.a {

    @NotNull
    public static final a G = null;

    @NotNull
    private final me.drakeet.multitype.f A;

    @Nullable
    private MusicInfo B;

    @NotNull
    private final String C;

    @Nullable
    private MusicLibSingersPresenter D;

    @Nullable
    private MusicLibRankingPresenter E;

    @Nullable
    private MusicLibHistoryPresenter F;

    @Nullable
    private ViewStub k;

    @Nullable
    private View l;

    @Nullable
    private MtvMusiclPresenter m;

    @Nullable
    private View n;

    @Nullable
    private SmartRefreshLayout o;

    @Nullable
    private RecyclerView p;

    @Nullable
    private CommonStatusLayout q;

    @Nullable
    private View r;

    @Nullable
    private View s;

    @Nullable
    private View t;

    @Nullable
    private View u;

    @Nullable
    private View v;

    @Nullable
    private View w;

    @Nullable
    private com.yy.hiyo.record.common.mtv.musiclib.widget.c x;

    @Nullable
    private MtvMusiclPresenter.c y;

    @NotNull
    private List<MusicInfo> z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<MusicInfo, j> {
        final /* synthetic */ x b;

        b(x r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((j) r1, (MusicInfo) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, MusicInfo r2) {
            q((j) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull j r2, @NotNull MusicInfo r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected j r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_mtv_song_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…out.layout_mtv_song_item)");
            return new j(r5, this.b);
        }
    }

    public static final class c extends RecyclerView.l {
        private final int a;
        private final int b;

        c() {
            this.a = w0.d(5.0f);
            this.b = w0.d(10.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.b;
            r2.set(r6, 0, r6, this.a);
        }
    }

    static {
        G = new a(null);
    }

    public x() {
        ArrayList r0 = new ArrayList();
        this.z = r0;
        this.A = new me.drakeet.multitype.f(r0);
        this.C = "MTV";
    }

    public static /* synthetic */ void A(View r0) {
        b0(r0);
    }

    public static /* synthetic */ void B(x r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void C(x r0, View r1) {
        e0(r0, r1);
    }

    public static /* synthetic */ void D(x r0, com.scwang.smartrefresh.layout.api.i r1) {
        l0(r0, r1);
    }

    public static /* synthetic */ void E(x r0, int r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void F(x r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void G(x r0, MtvMusiclPresenter.c r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void H(x r0, int r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void I(x r0, View r1) {
        a0(r0, r1);
    }

    public static /* synthetic */ void J(x r0, View r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void K(x r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void L(x r0, View r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ void M(x r0, int r1) {
        g0(r0, r1);
    }

    private final void N() {
        if (this.F != null) goto L5;
        Context r1 = d();
        Intrinsics.e(r1);
        MtvMusiclPresenter r2 = this.m;
        Intrinsics.e(r2);
        this.F = new MusicLibHistoryPresenter(r1, r2.nf());
    L5:
        MusicLibHistoryPresenter r0 = this.F;
        Intrinsics.e(r0);
        o0(r0);
        com.yy.hiyo.videorecord.utils.a.a.i();
    }

    private final void O() {
        if (this.E != null) goto L5;
        Context r1 = d();
        Intrinsics.e(r1);
        MtvMusiclPresenter r2 = this.m;
        Intrinsics.e(r2);
        this.E = new MusicLibRankingPresenter(r1, r2.nf());
    L5:
        MusicLibRankingPresenter r0 = this.E;
        Intrinsics.e(r0);
        o0(r0);
        com.yy.hiyo.videorecord.utils.a.a.o();
    }

    private final void P() {
        if (this.D != null) goto L5;
        Context r1 = d();
        Intrinsics.e(r1);
        MtvMusiclPresenter r2 = this.m;
        Intrinsics.e(r2);
        this.D = new MusicLibSingersPresenter(r1, r2.nf());
    L5:
        MusicLibSingersPresenter r0 = this.D;
        Intrinsics.e(r0);
        o0(r0);
        com.yy.hiyo.videorecord.utils.a.a.q();
    }

    private final int Q(String r5) {
        Iterator<MusicInfo> r0 = this.z.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r2 = r1 + 1;
        if (Intrinsics.c(r0.next().getSongId(), r5) == true) goto L7;
        r1 = r2;
        goto L4
    L7:
        return r1;
    L9:
        return -1;
    }

    private final void T() {
        if (this.l == null) goto L6;
        com.yy.hiyo.record.common.music.b0 r0 = com.yy.hiyo.record.common.music.b0.a;
        r0.C();
        r0.F(this);
        View r1 = this.l;
        Intrinsics.e(r1);
        r1.setVisibility(8);
        return;
    }

    private final void U() {
        this.A.w(MusicInfo.class, new b(this));
        RecyclerView r0 = this.p;
        Intrinsics.e(r0);
        LinearLayoutManager r1 = new LinearLayoutManager(d());
        r1.setOrientation(1);
        r0.setLayoutManager(r1);
        RecyclerView r2 = this.p;
        Intrinsics.e(r2);
        r2.addItemDecoration(new c());
        RecyclerView r3 = this.p;
        Intrinsics.e(r3);
        r3.setAdapter(this.A);
    }

    private final void V() {
        MtvMusiclPresenter r0 = this.m;
        Intrinsics.e(r0);
        com.yy.appbase.safelivedata.a<MtvMusiclPresenter.c> r1 = r0.qf();
        com.yy.hiyo.mvp.base.x.a r2 = com.yy.hiyo.mvp.base.x.c;
        View r3 = this.l;
        Intrinsics.e(r3);
        r1.j(r2.a(r3), new n(this));
    }

    private static final void W(x r1, MtvMusiclPresenter.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y = r2;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.j0(r2);
    }

    private final void X() {
        ViewStub r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.l != null) goto L8;
        Intrinsics.e(r0);
        this.l = r0.inflate();
        V();
    L8:
        if (this.n != null) goto L11;
        View r1 = this.l;
        Intrinsics.e(r1);
        View r2 = r1.findViewById(R.id.closeMusicBtn);
        this.n = r2;
        Intrinsics.e(r2);
        r2.setOnClickListener(new q(this));
    L11:
        if (this.o != null) goto L14;
        View r3 = this.l;
        Intrinsics.e(r3);
        this.o = (SmartRefreshLayout) r3.findViewById(R.id.srl_refresh);
        k0();
    L14:
        if (this.p != null) goto L17;
        View r4 = this.l;
        Intrinsics.e(r4);
        this.p = (RecyclerView) r4.findViewById(R.id.rv_list);
        U();
    L17:
        if (this.q != null) goto L20;
        View r5 = this.l;
        Intrinsics.e(r5);
        CommonStatusLayout r6 = (CommonStatusLayout) r5.findViewById(R.id.csl_status);
        this.q = r6;
        Intrinsics.e(r6);
        r6.setOnStatusClickListener(new r(this));
    L20:
        if (this.r != null) goto L23;
        View r7 = this.l;
        Intrinsics.e(r7);
        View r8 = r7.findViewById(R.id.ll_search);
        this.r = r8;
        Intrinsics.e(r8);
        r8.setOnClickListener(new s(this));
    L23:
        if (this.s != null) goto L26;
        View r9 = this.l;
        Intrinsics.e(r9);
        View r10 = r9.findViewById(R.id.iv_upload);
        this.s = r10;
        Intrinsics.e(r10);
        r10.setOnClickListener(new t());
    L26:
        if (this.t != null) goto L29;
        View r11 = this.l;
        Intrinsics.e(r11);
        View r12 = r11.findViewById(R.id.iv_help);
        this.t = r12;
        Intrinsics.e(r12);
        r12.setOnClickListener(new u(this));
    L29:
        if (this.u != null) goto L32;
        View r13 = this.l;
        Intrinsics.e(r13);
        View r14 = r13.findViewById(R.id.tv_tab_singer);
        this.u = r14;
        Intrinsics.e(r14);
        r14.setOnClickListener(new v(this));
    L32:
        if (this.v != null) goto L35;
        View r15 = this.l;
        Intrinsics.e(r15);
        View r16 = r15.findViewById(R.id.tv_tab_bank);
        this.v = r16;
        Intrinsics.e(r16);
        r16.setOnClickListener(new w(this));
    L35:
        if (this.w != null) goto L37;
        View r17 = this.l;
        Intrinsics.e(r17);
        View r18 = r17.findViewById(R.id.tv_tab_history);
        this.w = r18;
        Intrinsics.e(r18);
        r18.setOnClickListener(new l(this));
    L37:
        View r19 = this.l;
        Intrinsics.e(r19);
        r19.setVisibility(0);
    }

    private static final void Y(x r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.mvp.base.h r4 = r2.i();
        Intrinsics.e(r4);
        ((FrameMainPresenter) r4.getPresenter(FrameMainPresenter.class)).ef().n(4L);
    }

    private static final void Z(x r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.y = null;
        CommonStatusLayout r4 = r2.q;
        Intrinsics.e(r4);
        r4.showLoading();
        MtvMusiclPresenter r5 = r2.m;
        Intrinsics.e(r5);
        r5.vf(r2.C, 0);
    }

    private static final void a0(x r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MtvMusiclPresenter r0 = r3.m;
        Intrinsics.e(r0);
        com.yy.hiyo.record.common.mtv.musiclib.data.a r1 = r0.nf();
        Intrinsics.e(r1);
        com.yy.hiyo.record.common.mtv.musiclib.search.j r5 = new com.yy.hiyo.record.common.mtv.musiclib.search.j(r1, r3, 8);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.L, r5);
        com.yy.hiyo.videorecord.utils.a.a.p("2");
    }

    private static final void b0(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_UPLOAD_SONG_WINDOW);
    }

    private static final void c0(x r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    private static final void d0(x r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P();
    }

    private static final void e0(x r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.O();
    }

    private static final void f0(x r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N();
    }

    private static final void g0(x r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A.notifyItemChanged(r2, "FRESH");
    }

    private static final void h0(x r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A.notifyItemChanged(r2, "FRESH");
    }

    private static final void i0(x r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.A.notifyItemChanged(r2, "FRESH");
    }

    private final void j0(MtvMusiclPresenter.c r5) {
        boolean r1 = false;
        com.yy.base.logger.m.l("MtvMusicSelectComponent", "proPageData  " + r5.e(), new Object[0]);
        if (this.o != null) goto L6;
        return;
    L6:
        if (r5.e() == false) goto L23;
        boolean r0 = r5.b();
        CommonStatusLayout r2 = this.q;
        if (r2 == null) goto L11;
        r2.hideAllStatus();
    L11:
        if (r5.a() == false) goto L18;
        SmartRefreshLayout r3 = this.o;
        Intrinsics.e(r3);
        r3.w();
        this.z.clear();
        if (com.yy.base.utils.r.f(r5.c()) == true) goto L17;
        List<MusicInfo> r4 = this.z;
        List<MusicInfo> r6 = r5.c();
        Intrinsics.e(r6);
        r4.addAll(r6);
        if (r0 == false) goto L17;
        SmartRefreshLayout r7 = this.o;
        Intrinsics.e(r7);
        r7.Q(false);
    L17:
        this.A.notifyDataSetChanged();
    L21:
        r1 = r0;
    L29:
        if (r1 == true) goto L32;
        SmartRefreshLayout r8 = this.o;
        Intrinsics.e(r8);
        r8.v();
        return;
    L32:
        return;
    L18:
        SmartRefreshLayout r9 = this.o;
        Intrinsics.e(r9);
        r9.r();
        if (com.yy.base.utils.r.f(r5.c()) == true) goto L21;
        int r10 = this.z.size();
        List<MusicInfo> r11 = this.z;
        List<MusicInfo> r12 = r5.c();
        Intrinsics.e(r12);
        r11.addAll(r12);
        me.drakeet.multitype.f r13 = this.A;
        List<MusicInfo> r14 = r5.c();
        Intrinsics.e(r14);
        r13.notifyItemRangeInserted(r10, r14.size());
        goto L21
    L23:
        if (r5.a() == false) goto L28;
        CommonStatusLayout r15 = this.q;
        if (r15 == null) goto L27;
        r15.showError();
    L27:
        SmartRefreshLayout r16 = this.o;
        Intrinsics.e(r16);
        r16.w();
        goto L29
    L28:
        SmartRefreshLayout r17 = this.o;
        Intrinsics.e(r17);
        r17.r();
        goto L29
    }

    private final void k0() {
        SmartRefreshLayout r0 = this.o;
        Intrinsics.e(r0);
        r0.L(false);
        SmartRefreshLayout r1 = this.o;
        Intrinsics.e(r1);
        r1.R(new m(this));
    }

    private static final void l0(x r5, com.scwang.smartrefresh.layout.api.i r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "refreshLayout");
        MtvMusiclPresenter.c r0 = r5.y;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.d() <= 0) goto L7;
        MtvMusiclPresenter r7 = r5.m;
        Intrinsics.e(r7);
        String r1 = r5.C;
        MtvMusiclPresenter.c r8 = r5.y;
        Intrinsics.e(r8);
        r7.vf(r1, r8.d());
        return;
    L7:
        r6.b();
        r6.e(false);
    }

    private final void m0() {
        com.yy.hiyo.record.common.music.b0.a.w(this);
        X();
        com.yy.hiyo.videorecord.utils.a r0 = com.yy.hiyo.videorecord.utils.a.a;
        r0.f("MTV_song_show");
        if (this.z.isEmpty() == false) goto L5;
        this.y = null;
        CommonStatusLayout r1 = this.q;
        Intrinsics.e(r1);
        r1.showLoading();
        MtvMusiclPresenter r2 = this.m;
        Intrinsics.e(r2);
        r2.vf(this.C, 0);
    L5:
        r0.n("1");
    }

    private final void n0() {
        if (this.x != null) goto L5;
        this.x = new com.yy.hiyo.record.common.mtv.musiclib.widget.c();
    L5:
        com.yy.hiyo.mvp.base.h r0 = i();
        Intrinsics.e(r0);
        DefaultWindow r1 = ((FrameMainPresenter) r0.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r1 == null) goto L11;
        com.yy.framework.core.ui.dialog.frame.h r2 = r1.getDialogLinkManager();
        if (r2 == null) goto L12;
        r2.x(this.x);
        return;
    L12:
        return;
    }

    private final void o0(com.yy.hiyo.record.common.mtv.musiclib.panel.a r5) {
        com.yy.hiyo.mvp.base.h r0 = i();
        Intrinsics.e(r0);
        DefaultWindow r1 = ((FrameMainPresenter) r0.getPresenter(FrameMainPresenter.class)).getWindow();
        if (r1 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.record.common.music.b0.a.C();
        xa();
        com.yy.hiyo.mvp.base.h r2 = i();
        Intrinsics.e(r2);
        com.yy.hiyo.mvp.base.h r3 = i();
        Intrinsics.e(r3);
        new com.yy.hiyo.record.common.mtv.musiclib.panel.b(r2, r3.getContext(), r5).x(r1);
    }

    private final void p0(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        com.yy.hiyo.record.common.music.b0.a.C();
        this.B = null;
        String r4 = r3.getSongId();
        Intrinsics.e(r4);
        int r5 = Q(r4);
        if (r5 < 0) goto L6;
        this.A.notifyItemChanged(r5, "FRESH");
        return;
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        MusicInfo r0 = this.B;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setPlayState(2);
        MusicInfo r1 = this.B;
        Intrinsics.e(r1);
        r1.setRequested(true);
        MusicInfo r2 = this.B;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = Q(r3);
        if (r4 < 0) goto L9;
        com.yy.base.taskexecutor.u.W(new o(this, r4));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void N9() {
    }

    @Nullable
    public final View R() {
        return this.n;
    }

    @Nullable
    public final View S() {
        return this.r;
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void b(long r4) {
        if (r4 == 8) goto L6;
        T();
        return;
    }

    @Override // com.yy.hiyo.record.common.component.a
    @NotNull
    public String f() {
        return "MtvMusicSelectComponent";
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        MusicInfo r0 = this.B;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        r0.setPlayState(3);
        MusicInfo r1 = this.B;
        Intrinsics.e(r1);
        r1.setRequested(false);
        com.yy.hiyo.record.common.music.b0.a.C();
        MusicInfo r2 = this.B;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = Q(r3);
        if (r4 < 0) goto L7;
        com.yy.base.taskexecutor.u.W(new k(this, r4));
    L7:
        this.B = null;
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.a
    public void l(@NotNull MusicInfo r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "song");
        com.yy.base.logger.m.l("MtvMusicSelectComponent", "sleect song mtv " + r3, new Object[0]);
        MtvMusiclPresenter r5 = this.m;
        if (r5 == null) goto L6;
        r5.xf(r3);
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.component.j.a
    public void m(@NotNull MusicInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "song");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.record.common.music.b0.a.C();
        xa();
        MtvMusiclPresenter r0 = this.m;
        Intrinsics.e(r0);
        r0.xf(r6);
        if (Intrinsics.c(g(), "6") == false) goto L11;
        com.yy.hiyo.videorecord.utils.b r1 = com.yy.hiyo.videorecord.utils.b.a;
        Pair[] r2 = new Pair[1];
        String r7 = r6.getSongName();
        if (r7 != null) goto L10;
        r7 = "";
    L10:
        r2[0] = new Pair("song_name", r7);
        r1.b("group_caraoke_songs_click", kotlin.collections.r.r(r2));
        return;
    L11:
        com.yy.hiyo.videorecord.utils.a.a.f("MTV_song_click");
    }

    @Override // com.yy.hiyo.record.common.mtv.component.j.a
    public void n(@NotNull MusicInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "song");
        if (com.yy.base.utils.r.e(r9.getAudioUrl()) == false) goto L9;
        if (com.yy.base.env.l.E() == false) goto L35;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    L35:
        return;
    L9:
        if (r9.getPlayState() != 3) goto L33;
        String r0 = r9.getSongId();
        MusicInfo r2 = this.B;
        if (r2 == null) goto L13;
        String r3 = r2.getSongId();
    L15:
        if (Intrinsics.c(r0, r3) == true) goto L33;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L21;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L21:
        MusicInfo r1 = this.B;
        if (r1 == null) goto L24;
        Intrinsics.e(r1);
        p0(r1);
    L24:
        this.B = r9;
        r9.setPlayState(1);
        r9.setRequested(true);
        if (w1.j0(r9.getDownloadLocalUrl()) == false) goto L27;
        r9.setLocalPath(r9.getDownloadLocalUrl());
        com.yy.hiyo.record.common.music.b0 r4 = com.yy.hiyo.record.common.music.b0.a;
        String r5 = r9.getLocalPath();
    L28:
        r4.u(r5);
        String r6 = r9.getSongId();
        Intrinsics.e(r6);
        int r7 = Q(r6);
        if (r7 < 0) goto L31;
        this.A.notifyItemChanged(r7, "FRESH");
    L32:
        com.yy.hiyo.videorecord.utils.a.a.f("music_pg_listen");
        return;
    L31:
        this.B = null;
        r9.setPlayState(3);
        r9.setRequested(false);
        goto L32
    L27:
        r4 = com.yy.hiyo.record.common.music.b0.a;
        r5 = r9.getAudioUrl();
        goto L28
    L13:
        r3 = null;
    L33:
        p0(r9);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void o() {
        ViewGroup r0 = h();
        if (r0 == null) goto L5;
        ViewStub r1 = (ViewStub) r0.findViewById(R.id.mtv_song_viewstub);
    L6:
        this.k = r1;
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void p() {
        com.yy.hiyo.mvp.base.h r0 = i();
        Intrinsics.e(r0);
        this.m = (MtvMusiclPresenter) r0.getPresenter(MtvMusiclPresenter.class);
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void t() {
        T();
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void v() {
        T();
    }

    @Override // com.yy.hiyo.record.common.component.a
    public void w() {
        m0();
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        MusicInfo r0 = this.B;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        r0.setPlayState(3);
        MusicInfo r1 = this.B;
        Intrinsics.e(r1);
        r1.setRequested(false);
        com.yy.hiyo.record.common.music.b0.a.C();
        MusicInfo r2 = this.B;
        Intrinsics.e(r2);
        String r3 = r2.getSongId();
        Intrinsics.e(r3);
        final int r4 = Q(r3);
        if (r4 < 0) goto L7;
        com.yy.base.taskexecutor.u.W(new p(this, r4));
    L7:
        this.B = null;
        return;
    }

    @Override // com.yy.hiyo.record.common.component.k
    public void ya() {
    }
}
