package com.yy.hiyo.channel.module.recommend.v2.more;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.base.bean.a0;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.base.bean.k0;
import com.yy.hiyo.channel.module.recommend.base.bean.n0;
import com.yy.hiyo.channel.module.recommend.base.bean.u;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.databinding.e2;
import com.yy.hiyo.channel.module.recommend.databinding.w;
import com.yy.hiyo.channel.module.recommend.v2.common.b0;
import com.yy.hiyo.channel.module.recommend.v2.main.c0;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.RadioLiveChannelVH;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.l2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.m2;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.n1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.q;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.u1;
import com.yy.hiyo.channel.module.recommend.v2.viewholder.x2;
import com.yy.hiyo.channel.module.recommend.v2.widget.NationFilterView;
import com.yy.hiyo.channel.module.recommend.v6.viewholder.h0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelListMoreWindow extends LifecycleWindow implements com.yy.appbase.common.event.d, com.yy.appbase.common.helper.c {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.n c;

    @NotNull
    private final o d;

    @NotNull
    private final w f;

    @Nullable
    private e2 g;

    @NotNull
    private final List<Object> h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final ChannelListMorePresenter j;
    private boolean k;

    @Nullable
    private com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c> l;

    @NotNull
    private final com.yy.appbase.common.helper.f m;
    private boolean n;

    @Nullable
    private com.yy.appbase.nation.a o;

    @NotNull
    private final com.yy.appbase.common.event.b p;

    @NotNull
    private final Map<Integer, c0> q;

    @NotNull
    private final kotlin.j r;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ ChannelListMoreWindow a;

        a(ChannelListMoreWindow r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            return ChannelListMoreWindow.Vc(this.a, r2);
        }
    }

    public static final class b extends RecyclerView.l {
        private final int a;
        private final int b;
        private final int c;
        final /* synthetic */ ChannelListMoreWindow d;

        b(ChannelListMoreWindow r1) {
            this.d = r1;
            this.a = w0.d(5.0f);
            this.b = w0.d(10.0f);
            this.c = w0.d(15.0f);
        }

        private final int b(int r1, int r2) {
            return this.b;
        }

        private final int d(int r4) {
            boolean r0 = true;
            if (r4 == 0) goto L8;
            if (r4 == 1) goto L7;
        L5:
            r0 = false;
            goto L8
        L7:
            if (ChannelListMoreWindow.Vc(this.d, 0) == 2) goto L5;
        L8:
            if (r0 == true) goto L10;
            return 0;
        L10:
            return this.c;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            int r8 = r6.getChildAdapterPosition(r5);
            ViewGroup.LayoutParams r9 = r5.getLayoutParams();
            Intrinsics.f(r9, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.LayoutParams r10 = (GridLayoutManager.LayoutParams) r9;
            int r11 = d(r8);
            int r0 = b(r8, r10.c());
            if ((this.d.getGroup() instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L6;
            r4.set(0, 0, 0, 0);
            return;
        L6:
            if (ChannelListMoreWindow.Vc(this.d, r8) != 1) goto L18;
            boolean r12 = e0.i();
            int r13 = r10.c();
            if (r12 == false) goto L13;
            if (r13 == 0) goto L12;
            if (r13 != 1) goto L22;
        L16:
            int r14 = this.c;
            int r15 = this.a;
        L17:
            r4.set(r14, r11, r15, r0);
            return;
        L22:
            return;
        L12:
            r14 = this.a;
            r15 = this.c;
            goto L17
        L13:
            if (r13 == 0) goto L16;
            if (r13 == 1) goto L12;
            return;
        L18:
            r4.set(0, r11, 0, r0);
        }
    }

    public static final class c implements com.yy.hiyo.channel.module.recommend.v2.widget.f {
        final /* synthetic */ ChannelListMoreWindow a;

        c(ChannelListMoreWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.v2.widget.f
        public void a(@NotNull com.yy.appbase.nation.a r3) {
            Intrinsics.checkNotNullParameter(r3, "nation");
            ChannelListMoreWindow r0 = this.a;
            if (Intrinsics.c(r3, NationFilterView.k.b()) == false) goto L5;
            r3 = null;
        L5:
            ChannelListMoreWindow.dd(r0, r3);
            ChannelListMoreWindow.cd(this.a);
            ChannelListMoreWindow.Yc(this.a).h.showLoading();
            RoomTrack r4 = RoomTrack.INSTANCE;
            com.yy.appbase.nation.a r1 = ChannelListMoreWindow.ad(this.a);
            if (r1 == null) goto L9;
            String r2 = r1.a();
            if (r2 == null) goto L9;
        L10:
            r4.reportNationFilterClick(r2);
            return;
        L9:
            r2 = "all";
            goto L10
        }
    }

    public ChannelListMoreWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r7, @NotNull o r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "group");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r8, "ChannelListMoreWindow");
        this.c = r7;
        this.d = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = false;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        w r11 = w.c(r3, r9, r4);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…reWindowBinding::inflate)");
        this.f = r11;
        ArrayList r12 = new ArrayList();
        this.h = r12;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(r12);
        this.i = r0;
        ChannelListMorePresenter r13 = (ChannelListMorePresenter) r6.getPresenter(ChannelListMorePresenter.class);
        this.j = r13;
        com.yy.appbase.common.helper.f r14 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.m = r14;
        this.n = true;
        this.p = r13.Ze();
        this.q = new LinkedHashMap();
        this.r = kotlin.k.b(new ChannelListMoreWindow$thisEventHandlerProvider$2(this));
        setEnableSwipeGesture(true);
        r13.af(this.c);
        com.yy.hiyo.channel.module.recommend.base.bean.n r15 = this.c;
        if ((r15 instanceof k0) == false) goto L17;
        this.o = GlobalNationManager.h(GlobalNationManager.a, ((k0) r15).q(), null, 2, null);
    L17:
        r11.g.T(new h(this));
        r11.g.R(new i(this));
        YYRecyclerView r16 = r11.j;
        GridLayoutManager r2 = new GridLayoutManager(getContext(), 2);
        r2.t(new a(this));
        r16.setLayoutManager(r2);
        od();
        sd();
        r11.j.setAdapter(r0);
        r11.j.addItemDecoration(new b(this));
        r11.d.setOnClickListener(new j());
        r11.l.setText(this.c.d());
        r11.h.setRequestCallback(new k(this));
        r11.h.setNoDataCallback(new l(this));
        r14.d(this);
        YYRecyclerView r17 = r11.j;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.rvList");
        r14.m(r17);
        vd();
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r18 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r18, "from(context)");
        if (r9 == null) goto L13;
        r1 = true;
    L13:
        r11 = w.c(r18, r9, r1);
        goto L14
    }

    public static /* synthetic */ void Ac(ChannelListMoreWindow r0, List r1) {
        kd(r0, r1);
    }

    public static /* synthetic */ void Bc(ChannelListMoreWindow r0, int r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Cc(ChannelListMoreWindow r0) {
        Uc(r0);
    }

    public static /* synthetic */ void Ec(View r0) {
        Sc(r0);
    }

    public static /* synthetic */ void Fc(ChannelListMoreWindow r0, com.yy.appbase.common.m r1) {
        rd(r0, r1);
    }

    public static /* synthetic */ void Ic(ChannelListMoreWindow r0, com.yy.appbase.common.m r1) {
        qd(r0, r1);
    }

    public static /* synthetic */ void Jc(ChannelListMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void Kc(ChannelListMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Mc(ChannelListMoreWindow r0, View r1) {
        wd(r0, r1);
    }

    private static final void Nc(ChannelListMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Oc(ChannelListMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Sc(View r1) {
        v.r().a(com.yy.hiyo.channel.module.recommend.v2.more.c.c);
    }

    private static final void Tc(ChannelListMoreWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
        r0.f.h.showLoading();
    }

    private static final void Uc(ChannelListMoreWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
        r1.f.h.showLoading();
    }

    public static final /* synthetic */ int Vc(ChannelListMoreWindow r0, int r1) {
        return r0.ed(r1);
    }

    public static final /* synthetic */ w Yc(ChannelListMoreWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.appbase.nation.a ad(ChannelListMoreWindow r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b bd(ChannelListMoreWindow r0) {
        return r0.p;
    }

    public static final /* synthetic */ void cd(ChannelListMoreWindow r0) {
        r0.i();
    }

    public static final /* synthetic */ void dd(ChannelListMoreWindow r0, com.yy.appbase.nation.a r1) {
        r0.o = r1;
    }

    private final int ed(int r3) {
        if (r3 >= 0) goto L4;
        return 0;
    L4:
        if (r3 <= r.o(this.h)) goto L7;
        return 0;
    L7:
        if ((this.c instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L10;
        return 2;
    L10:
        if ((this.h.get(r3) instanceof n0) == true) goto L16;
        return 1;
    L16:
        return 2;
    }

    private final a0 gd(com.yy.appbase.recommend.bean.c r3) {
        a0 r0 = new a0();
        int r4 = this.h.indexOf(r3);
        c0 r1 = hd(r4);
        r0.e(r4);
        r0.f(r1.b());
        r0.d(r1.a());
        return r0;
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.r.getValue();
    }

    private final void i() {
        com.yy.hiyo.channel.module.recommend.v2.data.a r0 = this.j.Ye();
        if (r0 == null) goto L12;
        com.yy.appbase.nation.a r1 = this.o;
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r3 = r0.f(r2);
        if (r3 == null) goto L13;
        r3.j(getMvpContext().G2(), new g(this));
        return;
    L13:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void id() {
        com.yy.hiyo.channel.module.recommend.v2.data.a r0 = this.j.Ye();
        if ((r0 instanceof com.yy.hiyo.channel.module.recommend.v2.data.j) == false) goto L5;
        com.yy.hiyo.channel.module.recommend.v2.data.j r1 = (com.yy.hiyo.channel.module.recommend.v2.data.j) r0;
    L6:
        if (r1 == null) goto L10;
        t<List<String>> r2 = r1.j();
        if (r2 == null) goto L10;
        r2.j(getMvpContext(), new m(this));
    L10:
        this.f.m.setSelectedNationChangedListener(new c(this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void kd(ChannelListMoreWindow r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L7:
        r2.f.m.setVisibility(8);
    L8:
        r2.o = null;
        return;
    L5:
        if ((!r3.isEmpty()) == false) goto L7;
        r2.f.m.setData(GlobalNationManager.a.i(r3));
        r2.f.m.setVisibility(0);
        r2.f.k.setMaxHeight(w0.d(NationFilterView.k.a() * 10.0f));
        goto L8
    }

    private final void od() {
        com.yy.hiyo.channel.module.recommend.base.bean.n r0 = this.c;
        if ((r0 instanceof u) == false) goto L6;
    L4:
        id();
        return;
    L6:
        if ((r0 instanceof x0) == true) goto L4;
        this.f.m.setVisibility(8);
    }

    private static final void pd(ChannelListMoreWindow r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        boolean r3 = false;
    L6:
        r1.f.g.K(r3);
        r1.f.g.Q(!r3);
        return;
    L5:
        r3 = r2.booleanValue();
        goto L6
    }

    private static final void qd(ChannelListMoreWindow r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.f.g.r();
        r4.f.h.hideAllStatus();
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L6;
        r4.yd((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a());
        return;
    L6:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L8;
        return;
    L8:
        if (com.yy.base.g.f == false) goto L13;
        Context r0 = r4.getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append("group ");
        r1.append(r4.c.d());
        r1.append(" request load more error, code:");
        com.yy.appbase.common.l r6 = (com.yy.appbase.common.l) r5;
        r1.append(r6.a());
        r1.append(", msg:");
        r1.append(r6.b());
        ToastUtils.q(r0, r1.toString(), 0);
        return;
    }

    private static final void rd(ChannelListMoreWindow r4, com.yy.appbase.common.m r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.f.g.w();
        if ((r5 instanceof com.yy.appbase.common.n) == false) goto L9;
        if (r4.k == false) goto L7;
        r4.f.h.hideAllStatus();
        r4.yd((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a());
        return;
    L7:
        r4.l = (com.yy.appbase.common.k) ((com.yy.appbase.common.n) r5).a();
        return;
    L9:
        if ((r5 instanceof com.yy.appbase.common.l) == true) goto L11;
        return;
    L11:
        if (com.yy.base.g.f == false) goto L13;
        Context r0 = r4.getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append("group ");
        r1.append(r4.c.d());
        r1.append(" request refresh error, code:");
        com.yy.appbase.common.l r6 = (com.yy.appbase.common.l) r5;
        r1.append(r6.a());
        r1.append(", msg:");
        r1.append(r6.b());
        ToastUtils.q(r0, r1.toString(), 0);
    L13:
        r4.f.h.hideAllStatus();
    }

    private final void sd() {
        com.yy.hiyo.channel.module.recommend.base.bean.n r4 = this.c;
        if ((r4 instanceof d1) == false) goto L7;
        this.i.w(n0.class, u1.g.a(getThisEventHandlerProvider()));
        this.i.w(com.yy.appbase.recommend.bean.d.class, l2.u.a(getThisEventHandlerProvider()));
        me.drakeet.multitype.f r0 = this.i;
        me.drakeet.multitype.d r1 = m2.s.a(getThisEventHandlerProvider());
    L5:
        r0.w(com.yy.appbase.recommend.bean.g.class, r1);
        return;
    L7:
        if ((r4 instanceof x0) == false) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L14;
        this.i.w(y0.class, n1.h.a(getThisEventHandlerProvider()));
    L12:
        r0 = this.i;
        r1 = com.yy.hiyo.channel.module.recommend.v2.viewholder.k.q.a(getThisEventHandlerProvider());
        goto L5
    L14:
        if ((r4 instanceof k0) == false) goto L17;
        this.i.w(y0.class, RadioLiveChannelVH.l.a(getThisEventHandlerProvider()));
        this.i.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.g.s.a(getThisEventHandlerProvider()));
        return;
    L17:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L21;
        me.drakeet.multitype.f r2 = this.i;
        me.drakeet.multitype.d r3 = h0.f.a(getThisEventHandlerProvider());
    L19:
        r2.w(com.yy.appbase.recommend.bean.c.class, r3);
        return;
    L21:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e) == false) goto L24;
        r0 = this.i;
        r1 = q.q.a(getThisEventHandlerProvider());
        goto L5
    L24:
        if ((r4 instanceof i1) == false) goto L26;
        r2 = this.i;
        r3 = x2.n.a(getThisEventHandlerProvider());
        goto L19
    L26:
        this.i.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.g.s.a(getThisEventHandlerProvider()));
        goto L12
    L9:
        r5 = r4 instanceof u;
        goto L10
    }

    private final void vd() {
        if (this.c.i() == true) goto L5;
        return;
    L5:
        if (this.g != null) goto L7;
        this.f.i.setOnInflateListener(new n(this));
        this.f.i.inflate();
    L7:
        e2 r0 = this.g;
        if (r0 == null) goto L12;
        YYLinearLayout r1 = r0.b();
        if (r1 == null) goto L12;
        r1.setOnClickListener(new e(this));
    L12:
        e2 r2 = this.g;
        if (r2 == null) goto L15;
        YYTextView r3 = r2.c;
    L16:
        if (r3 == null) goto L21;
        r3.setText(getResources().getString(R.string.title_join_the_topic, new Object[]{this.c.d()}));
        return;
    L21:
        return;
    L15:
        r3 = null;
        goto L16
    }

    public static /* synthetic */ void wc(ChannelListMoreWindow r0, ViewStub r1, View r2) {
        xd(r0, r1, r2);
    }

    private static final void wd(ChannelListMoreWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Message r4 = new Message();
        r4.what = com.yy.hiyo.channel.module.recommend.common.b.f;
        r4.obj = Long.valueOf(r2.c.c());
        v.r().v(r4);
    }

    public static /* synthetic */ void xc(ChannelListMoreWindow r0, Boolean r1) {
        pd(r0, r1);
    }

    private static final void xd(ChannelListMoreWindow r0, ViewStub r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g = e2.a(r2);
    }

    private final void yd(com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c> r4) {
        if ((r4 instanceof com.yy.appbase.common.j) == false) goto L8;
        this.m.r();
        this.h.clear();
        this.h.addAll(r4.a());
        this.i.notifyDataSetChanged();
        if (this.h.isEmpty() == false) goto L11;
        this.f.h.showNoData();
        return;
    L11:
        return;
    L8:
        if ((r4 instanceof com.yy.appbase.common.a) == false) goto L13;
        int r0 = this.h.size();
        this.h.addAll(r4.a());
        this.i.notifyItemRangeInserted(r0, r4.a().size());
        return;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.h.size()) goto L13;
        Object r5 = this.h.get(r3);
        if ((r5 instanceof com.yy.appbase.recommend.bean.c) == false) goto L12;
        com.yy.appbase.common.event.b r6 = this.p;
        b0 r0 = new b0((com.yy.appbase.recommend.bean.c) r5);
        r0.d(this.j.Xe());
        r0.e(gd(r0.a()));
        com.yy.appbase.common.event.b.a.a(r6, r0, null, 2, null);
        return;
    L12:
        return;
    }

    @NotNull
    public final o getCallback() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n getGroup() {
        return this.c;
    }

    public final void h() {
        com.yy.hiyo.channel.module.recommend.v2.data.a r0 = this.j.Ye();
        if (r0 == null) goto L12;
        com.yy.appbase.nation.a r1 = this.o;
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r3 = r0.e(r2);
        if (r3 == null) goto L13;
        r3.j(getMvpContext().G2(), new f(this));
        return;
    L13:
        return;
    L7:
        r2 = null;
        goto L8
    }

    @NotNull
    public final c0 hd(int r6) {
        c0 r0 = this.q.get(Integer.valueOf(r6));
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = ed(r6);
        if (r6 <= 0) goto L14;
        c0 r2 = hd(r6 - 1);
        if (r2.a() == 0) goto L10;
    L13:
        c0 r3 = new c0(r2.b() + 1, 0, r1);
    L15:
        this.q.put(Integer.valueOf(r6), r3);
        return r3;
    L10:
        if (r2.c() != 1) goto L13;
        if (r1 != 1) goto L13;
        r3 = new c0(r2.b(), 1, r1);
        goto L15
    L14:
        r3 = new c0(0, 0, r1);
        goto L15
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r2, @Nullable Map<String, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2 instanceof com.yy.appbase.recommend.common.c) == false) goto L6;
        com.yy.hiyo.channel.module.recommend.v2.common.a0 r0 = new com.yy.hiyo.channel.module.recommend.v2.common.a0(((com.yy.appbase.recommend.common.c) r2).a());
        r0.e(this.j.Xe());
        r0.f(gd(r0.a()));
        this.p.ne(r0, r3);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.hiyo.channel.module.recommend.v2.data.a r0 = this.j.Ye();
        if (r0 == null) goto L7;
        t<Boolean> r1 = r0.b();
        if (r1 == null) goto L7;
        r1.j(getMvpContext().G2(), new d(this));
    L7:
        i();
        this.f.h.showLoading();
        RoomTrack.INSTANCE.reportMoreListShow(com.yy.hiyo.channel.module.recommend.v2.main.b0.a.d(this.c));
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        getMvpContext().onDestroy();
        this.m.j();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.m.u();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.m.t();
        this.k = true;
        com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c> r0 = this.l;
        if (r0 == null) goto L5;
        this.f.h.hideAllStatus();
        yd(r0);
    L5:
        this.l = null;
    }

    public final void setCreateAble(boolean r1) {
        this.n = r1;
    }
}
