package com.yy.hiyo.gamelist.home.adapter.module.coingradegame;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.coingradegame.CoinGradeItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CoinGradeModuleViewHolder extends com.yy.hiyo.gamelist.home.adapter.module.b<CoinGradeModuleData> implements com.yy.hiyo.gamelist.home.adapter.module.e {
    private int A;
    private boolean B;

    @NotNull
    private final j g;
    private final YYImageView h;
    private final YYImageView i;
    private final YYTextView j;
    private final YYTextView k;
    private final Group l;
    private final Group m;
    private final YYLinearLayout n;
    private final YYRecyclerView o;
    private final View p;
    private final View q;
    private final YYRecyclerView r;

    @Nullable
    private CoinWorthView s;

    @NotNull
    private final com.yy.base.event.kvo.helper.a t;

    @NotNull
    private final List<CoinGradeActivityItemData> u;

    @NotNull
    private List<CoinGradeItemData> v;

    @NotNull
    private List<CoinGradeInfo> w;

    @NotNull
    private final j x;
    private long y;

    @Nullable
    private CoinGradeInfo z;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = (r4.getChildAdapterPosition(r3) + 1) % 3;
            if (r6 != 1) goto L7;
            r2.left = com.scwang.smartrefresh.layout.util.b.b(15.0f);
            int r7 = com.scwang.smartrefresh.layout.util.b.b(2.0f);
        L5:
            r2.right = r7;
        L11:
            r2.bottom = com.scwang.smartrefresh.layout.util.b.b(15.0f);
            return;
        L7:
            if (r6 != 2) goto L9;
            r2.left = com.scwang.smartrefresh.layout.util.b.b(8.5f);
            r7 = com.scwang.smartrefresh.layout.util.b.b(8.5f);
            goto L5
        L9:
            if (r6 != 0) goto L11;
            r2.left = com.scwang.smartrefresh.layout.util.b.b(2.0f);
            r7 = com.scwang.smartrefresh.layout.util.b.b(15.0f);
            goto L5
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.left = com.scwang.smartrefresh.layout.util.b.b(10.0f);
        }
    }

    public static final class c extends BaseItemBinder<CoinGradeActivityItemData, d> {
        final /* synthetic */ CoinGradeModuleViewHolder b;

        c(CoinGradeModuleViewHolder r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(CoinGradeModuleViewHolder r0, CoinGradeActivityItemData r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(CoinGradeModuleViewHolder r0, CoinGradeActivityItemData r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            CoinGradeModuleViewHolder.T(r0).d(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((d) r1, (CoinGradeActivityItemData) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, CoinGradeActivityItemData r2) {
            r((d) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull d r8, @NotNull final CoinGradeActivityItemData r9) {
            Intrinsics.checkNotNullParameter(r8, "holder");
            Intrinsics.checkNotNullParameter(r9, "item");
            super.l(r8, r9);
            m.l("CoinGradeModuleViewHolder", "onBindViewHolder rvActivities: " + r9, new Object[0]);
            com.yy.base.imageloader.g.Q(r8.s(), CommonExtensionsKt.C(r9.bannerUrl, 82, 0, false, 6, null));
            r8.t().setText(r9.name);
            RoundImageView r10 = r8.s();
            final CoinGradeModuleViewHolder r0 = this.b;
            r10.setOnClickListener(new e(r0, r9));
        }

        @NotNull
        protected d t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            m.l("CoinGradeModuleViewHolder", "onCreateViewHolder rvActivities", new Object[0]);
            View r7 = r5.inflate(R.layout.item_coin_grade_activity, r6, false);
            Intrinsics.checkNotNullExpressionValue(r7, "view");
            return new d(r7);
        }
    }

    private static final class d extends BaseItemBinder.ViewHolder<CoinGradeActivityItemData> {

        @NotNull
        private final RoundImageView b;

        @NotNull
        private final YYTextView c;

        public d(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.riv_cover);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.riv_cover)");
            this.b = (RoundImageView) r0;
            View r4 = r3.findViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_name)");
            this.c = (YYTextView) r4;
        }

        @NotNull
        public final RoundImageView s() {
            return this.b;
        }

        @NotNull
        public final YYTextView t() {
            return this.c;
        }
    }

    public CoinGradeModuleViewHolder(@NotNull final ModuleContainer r12) {
        Intrinsics.checkNotNullParameter(r12, "itemView");
        super(r12);
        this.g = k.b(new CoinGradeModuleViewHolder$contentView$2(r12));
        this.h = (YYImageView) V().findViewById(R.id.iv_coin_left);
        this.i = (YYImageView) V().findViewById(R.id.iv_coin_right);
        this.j = (YYTextView) V().findViewById(R.id.tv_grade_name_left);
        this.k = (YYTextView) V().findViewById(R.id.tv_grade_name_right);
        this.l = (Group) V().findViewById(R.id.group_left);
        this.m = (Group) V().findViewById(R.id.group_right);
        this.n = (YYLinearLayout) V().findViewById(R.id.ll_activity);
        YYRecyclerView r0 = (YYRecyclerView) V().findViewById(R.id.rv_coin_activities);
        this.o = r0;
        View r1 = V().findViewById(R.id.view_left_tab);
        this.p = r1;
        View r2 = V().findViewById(R.id.view_right_tab);
        this.q = r2;
        YYRecyclerView r3 = (YYRecyclerView) V().findViewById(R.id.rv_coin_games);
        this.r = r3;
        com.yy.base.event.kvo.helper.a r4 = new com.yy.base.event.kvo.helper.a(this);
        this.t = r4;
        ArrayList r5 = new ArrayList();
        this.u = r5;
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = k.b(CoinGradeModuleViewHolder$clickRoute$2.INSTANCE);
        this.A = -1;
        r12.setCallback(new com.yy.hiyo.gamelist.home.adapter.module.coingradegame.b());
        r3.setLayoutManager(new GridLayoutManager(r12.getContext(), 3, 1, false));
        r3.addItemDecoration(new a());
        r3.setAdapter(new com.yy.hiyo.gamelist.home.adapter.b(r3));
        r0.setLayoutManager(new LinearLayoutManager(r12.getContext(), 0, false));
        r0.addItemDecoration(new b());
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        r6.w(CoinGradeActivityItemData.class, new c(this));
        r6.y(r5);
        r0.setAdapter(r6);
        r1.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.coingradegame.c(this));
        r2.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.coingradegame.d(this));
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        com.yy.hiyo.coins.base.g r8 = (com.yy.hiyo.coins.base.g) r7.U(com.yy.hiyo.coins.base.g.class);
        if (r8 == null) goto L7;
        GameCoinStateData r9 = r8.CL();
    L8:
        r4.d(r9);
        r12.setModuleContentView(V());
        return;
    L7:
        r9 = null;
        goto L8
    }

    public static /* synthetic */ void N(CoinGradeModuleViewHolder r0, View r1) {
        S(r0, r1);
    }

    public static /* synthetic */ boolean O() {
        return Q();
    }

    public static /* synthetic */ void P(CoinGradeModuleViewHolder r0, View r1) {
        R(r0, r1);
    }

    private static final boolean Q() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void R(CoinGradeModuleViewHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.B = true;
        r2.A = 0;
        CoinGradeModuleData r0 = (CoinGradeModuleData) r2.w();
        if (r.f(((CoinGradeModuleData) r2.w()).getCoinGradeList()) == true) goto L5;
        CoinGradeInfo r4 = ((CoinGradeModuleData) r2.w()).getCoinGradeList().get(0);
    L6:
        r0.setSelectedCoinGrade(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void S(CoinGradeModuleViewHolder r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.B = true;
        r3.A = 1;
        CoinGradeModuleData r0 = (CoinGradeModuleData) r3.w();
        if (r.t(((CoinGradeModuleData) r3.w()).getCoinGradeList()) < 2) goto L5;
        CoinGradeInfo r5 = ((CoinGradeModuleData) r3.w()).getCoinGradeList().get(1);
    L6:
        r0.setSelectedCoinGrade(r5);
        return;
    L5:
        r5 = null;
        goto L6
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.route.a T(CoinGradeModuleViewHolder r0) {
        return r0.U();
    }

    private final com.yy.hiyo.gamelist.home.route.a U() {
        return (com.yy.hiyo.gamelist.home.route.a) this.x.getValue();
    }

    private final View V() {
        return (View) this.g.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X() {
        m.l("CoinGradeModuleViewHolder", "selectCoinGrade, selectedCoinGrade=" + ((CoinGradeModuleData) w()).getSelectedCoinGrade(), new Object[0]);
        Iterator<T> r0 = this.v.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((CoinGradeItemData) r0.next()).setCoinGradeInfo(this.z);
        goto L4
    L6:
        RecyclerView.Adapter r1 = this.r.getAdapter();
        if (r1 == null) goto L11;
        r1.notifyDataSetChanged();
        return;
    }

    private final void Y(boolean r3) {
        if (r3 == false) goto L5;
        Group r4 = this.l;
        Intrinsics.checkNotNullExpressionValue(r4, "groupLeft");
        com.yy.weight.extensions.k.Y(r4);
        Group r5 = this.m;
        Intrinsics.checkNotNullExpressionValue(r5, "groupRight");
        com.yy.weight.extensions.k.E(r5);
    L6:
        X();
        return;
    L5:
        Group r6 = this.l;
        Intrinsics.checkNotNullExpressionValue(r6, "groupLeft");
        com.yy.weight.extensions.k.E(r6);
        Group r7 = this.m;
        Intrinsics.checkNotNullExpressionValue(r7, "groupRight");
        com.yy.weight.extensions.k.Y(r7);
        goto L6
    }

    private final void Z(CoinGradeModuleData r4) {
        this.u.clear();
        this.v.clear();
        if (r.f(r4.itemList) == true) goto L15;
        Iterator<AItemData> r5 = r4.itemList.iterator();
    L6:
        if (r5.hasNext() == false) goto L15;
        AItemData r0 = r5.next();
        if ((r0 instanceof CoinGradeItemData) == true) goto L9;
        if ((r0 instanceof CoinGradeActivityItemData) == false) goto L6;
        List r1 = this.u;
    L10:
        r1.add(r0);
        goto L6
    L9:
        r1 = this.v;
    L15:
        if (r.f(this.v) == false) goto L17;
        YYRecyclerView r6 = this.r;
        Intrinsics.checkNotNullExpressionValue(r6, "rvGames");
        com.yy.weight.extensions.k.E(r6);
    L18:
        StringBuilder r7 = new StringBuilder();
        r7.append("setCoinGradeItems, activities.size=");
        r7.append(this.u.size());
        r7.append(", ");
        List<CoinGradeActivityItemData> r2 = this.u;
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r8 = r2.iterator();
    L20:
        if (r8.hasNext() == false) goto L22;
        r3.add(((CoinGradeActivityItemData) r8.next()).toString());
        goto L20
    L22:
        r7.append(r3);
        m.l("CoinGradeModuleViewHolder", r7.toString(), new Object[0]);
        if (r.f(this.u) == false) goto L25;
        YYLinearLayout r9 = this.n;
        Intrinsics.checkNotNullExpressionValue(r9, "llActivity");
        com.yy.weight.extensions.k.E(r9);
        return;
    L25:
        YYLinearLayout r10 = this.n;
        Intrinsics.checkNotNullExpressionValue(r10, "llActivity");
        com.yy.weight.extensions.k.Y(r10);
        RecyclerView.Adapter r11 = this.o.getAdapter();
        Intrinsics.e(r11);
        r11.notifyDataSetChanged();
        return;
    L17:
        YYRecyclerView r12 = this.r;
        Intrinsics.checkNotNullExpressionValue(r12, "rvGames");
        com.yy.weight.extensions.k.Y(r12);
        RecyclerView.Adapter r13 = this.r.getAdapter();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        ((com.yy.hiyo.gamelist.home.adapter.b) r13).setData(this.v);
        goto L18
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a0() {
        boolean r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL().isInit;
        boolean r2 = true;
        if (w() != 0) goto L5;
    L8:
        boolean r1 = false;
    L9:
        boolean r4 = com.yy.appbase.account.a.a().getBoolean("key_coin_has_changed", false);
        if (r1 == false) goto L13;
        if (r4 == true) goto L13;
    L14:
        m.l("CoinGradeModuleViewHolder", "onInitChanged,isInit=" + r0 + ",canShowAward=" + r1 + ",hasCoinChanged=" + r4, new Object[0]);
        J().setCoinAwardVisibility(r2);
        ModuleContainer r3 = J();
        if (r2 == false) goto L17;
        r3.v0();
        return;
    L17:
        r3.A0(this.s);
        return;
    L13:
        r2 = false;
        goto L14
    L5:
        if (((CoinGradeModuleData) w()).isGold == false) goto L8;
        if (r0 == true) goto L8;
        r1 = true;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b0() {
        if (this.B == true) goto L36;
        CoinGradeModuleData r0 = (CoinGradeModuleData) w();
        if (r0 == null) goto L29;
        List<CoinGradeInfo> r1 = r0.getCoinGradeList();
        if (r1 == null) goto L29;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L29;
        Object r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L14;
        kotlin.collections.r.v();
    L14:
        CoinGradeInfo r6 = (CoinGradeInfo) r4;
        if (this.z != null) goto L18;
    L16:
        this.A = r2;
        this.z = r6;
    L27:
        r2 = r5;
        goto L10
    L18:
        if (this.y < r6.getThreshold()) goto L22;
        int r7 = r6.getThreshold();
        CoinGradeInfo r8 = this.z;
        Intrinsics.e(r8);
        if (r7 > r8.getThreshold()) goto L16;
    L22:
        long r9 = this.y;
        CoinGradeInfo r10 = this.z;
        Intrinsics.e(r10);
        if (r9 >= r10.getThreshold()) goto L27;
        if (this.y < r6.getThreshold()) goto L27;
    L29:
        if (this.A < 0) goto L37;
        ((CoinGradeModuleData) w()).setSelectedCoinGrade(this.z);
        return;
    L37:
        return;
    }

    private final void c0(YYImageView r3, int r4) {
        if (r4 != GoldCoinGradeType.GOLD_COIN_GRADE_LOWER.getValue()) goto L5;
        r3.setImageResource(R.drawable.icon_coin_grade_primary);
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
        float r0 = 20.0f;
    L6:
        r5.width = com.scwang.smartrefresh.layout.util.b.b(r0);
        r5.height = com.scwang.smartrefresh.layout.util.b.b(r0);
        r3.setLayoutParams(r5);
        return;
    L5:
        r3.setImageResource(R.drawable.icon_coin_grade_senior);
        r5 = r3.getLayoutParams();
        r0 = 26.0f;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d0(CoinGradeInfo r8) {
        CoinGradeModuleData r0 = (CoinGradeModuleData) w();
        boolean r1 = true;
        if (r0 == null) goto L22;
        List<CoinGradeInfo> r2 = r0.getCoinGradeList();
        if (r2 == null) goto L22;
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L8:
        if (r3.hasNext() == false) goto L22;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        CoinGradeInfo r7 = (CoinGradeInfo) r5;
        if (r8 != null) goto L15;
    L17:
        boolean r9 = false;
    L18:
        if (r9 == false) goto L20;
        this.A = r4;
    L20:
        r4 = r6;
        goto L8
    L15:
        if (r8.getGradType() != r7.getGradType()) goto L17;
        r9 = true;
    L22:
        if (this.A == 0) goto L25;
        r1 = false;
    L25:
        Y(r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        W((CoinGradeModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        RecyclerView.Adapter r0 = this.r.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        ((com.yy.hiyo.gamelist.home.adapter.b) r0).e(this.r);
        CoinWorthView r1 = this.s;
        if (r1 == null) goto L6;
        r1.C();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        RecyclerView.Adapter r0 = this.r.getAdapter();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        ((com.yy.hiyo.gamelist.home.adapter.b) r0).l(this.r, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        W((CoinGradeModuleData) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void W(@NotNull CoinGradeModuleData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.L(r7);
        this.t.d(r7);
        if (r7.isGold == true) goto L5;
        return;
    L5:
        if (r.f(r7.getCoinGradeList()) == true) goto L38;
        this.w = r7.getCoinGradeList();
        int r1 = 0;
        Iterator<T> r0 = r7.getCoinGradeList().iterator();
    L8:
        if (r0.hasNext() == false) goto L21;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        CoinGradeInfo r4 = (CoinGradeInfo) r2;
        if (r4.getGradType() == GoldCoinGradeType.GOLD_COIN_GRADE_NONE.getValue()) goto L19;
        if (r1 != 0) goto L17;
        this.j.setText(r4.getDesc());
        YYImageView r5 = this.h;
        String r6 = "ivTabIconLeft";
    L18:
        Intrinsics.checkNotNullExpressionValue(r5, r6);
        c0(r5, r4.getGradType());
        goto L19
    L17:
        this.k.setText(r4.getDesc());
        r5 = this.i;
        r6 = "ivTabIconRight";
    L19:
        r1 = r3;
        goto L8
    L21:
        if (this.s != null) goto L23;
        Context r8 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.context");
        this.s = new CoinWorthView(r8);
        J().A0(this.s);
    L23:
        Z(r7);
        if (this.z != null) goto L26;
    L31:
        b0();
        return;
    L26:
        if (Intrinsics.c(((CoinGradeModuleData) w()).getSelectedCoinGrade(), this.z) == true) goto L31;
        ((CoinGradeModuleData) w()).setSelectedCoinGrade(this.z);
        Iterator<T> r9 = this.v.iterator();
    L29:
        if (r9.hasNext() == false) goto L31;
        ((CoinGradeItemData) r9.next()).setCoinGradeInfo(this.z);
        goto L29
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    @NotNull
    public RecyclerView getRecyclerView() {
        YYRecyclerView r0 = this.r;
        Intrinsics.checkNotNullExpressionValue(r0, "rvGames");
        return r0;
    }

    @KvoMethodAnnotation(name = "gameCoinCount", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onGameCoinCountChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Long r4 = (Long) r3.o();
        if (r4 != null) goto L5;
        long r0 = 0;
    L6:
        this.y = r0;
        b0();
        a0();
        return;
    L5:
        r0 = r4.longValue();
        goto L6
    }

    @KvoMethodAnnotation(name = "isInit", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onInitChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        a0();
    }

    @KvoMethodAnnotation(name = "kvo_selected_coin_grade", sourceClass = CoinGradeModuleData.class, thread = 1)
    public final void onSelectedCoinGradeChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        CoinGradeInfo r0 = (CoinGradeInfo) r2.o();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2.i() == true) goto L9;
        this.z = r0;
        d0(r0);
        return;
    }
}
