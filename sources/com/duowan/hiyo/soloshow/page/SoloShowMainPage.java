package com.duowan.hiyo.soloshow.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class SoloShowMainPage extends YYFrameLayout {

    @NotNull
    private final com.duowan.hiyo.soloshow.base.g a;

    @NotNull
    private final String b;

    @Nullable
    private final com.duowan.hiyo.soloshow.base.d c;

    @Nullable
    private com.duowan.hiyo.virtualscene.c d;
    private boolean f;
    private boolean g;
    private boolean h;

    @Nullable
    private me.drakeet.multitype.f i;
    private boolean j;
    private boolean k;

    @Nullable
    private com.duowan.hiyo.soloshow.bean.a l;

    @Nullable
    private com.duowan.hiyo.soloshow.page.a m;

    @NotNull
    private final SoloshowNewLoadingView n;

    @NotNull
    private final SoloShowPage o;

    @NotNull
    private final kotlin.j p;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ SoloShowMainPage a;

        a(SoloShowMainPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            int r8 = r6.getChildAdapterPosition(r5);
            me.drakeet.multitype.f r9 = SoloShowMainPage.pc(this.a);
            if (r9 == null) goto L5;
            Integer r10 = Integer.valueOf(r9.getItemCount());
        L6:
            int r11 = CommonExtensionsKt.o(r10) - 1;
            if (r11 > 0) goto L9;
            return;
        L9:
            int r2 = 0;
            if ((r8 % 2) == 0) goto L12;
        L14:
            int r0 = CommonExtensionsKt.d(7).intValue();
            int r1 = 0;
        L15:
            if (r8 > 1) goto L17;
            r2 = CommonExtensionsKt.d(70).intValue();
        L17:
            if (r8 != r11) goto L19;
        L22:
            int r12 = 40;
        L23:
            r4.set(r0, r2, r1, CommonExtensionsKt.d(Integer.valueOf(r12)).intValue());
            return;
        L19:
            if (r8 == (r11 - 1)) goto L22;
            r12 = 15;
            goto L23
        L12:
            if (e0.f() == false) goto L14;
            r1 = CommonExtensionsKt.d(7).intValue();
            r0 = 0;
            goto L15
        L5:
            r10 = null;
            goto L6
        }
    }

    public static final class b implements com.duowan.hiyo.soloshow.page.a {
        final /* synthetic */ SoloShowMainPage a;

        b(SoloShowMainPage r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.page.a
        public void a() {
            SoloShowMainPage.Jc(this.a, true);
            SoloShowMainPage.wc(this.a);
            if (SoloShowMainPage.Bc(this.a) == false) goto L5;
            return;
        L5:
            if (SoloShowMainPage.Cc(this.a) == true) goto L7;
            return;
        L7:
            if (SoloShowMainPage.Ac(this.a) == false) goto L12;
            SoloShowMainPage.jc(this.a, false);
            return;
        }

        @Override // com.duowan.hiyo.soloshow.page.a
        public void b(boolean r3) {
            if (SoloShowMainPage.Ac(this.a) == false) goto L9;
            SoloShowMainPage r0 = this.a;
            if (r3 == false) goto L7;
            SoloShowMainPage.Ec(r0);
            r0 = this.a;
            boolean r1 = false;
        L8:
            SoloShowMainPage.Kc(r0, r1);
            goto L9
        L7:
            r1 = true;
        L9:
            SoloShowMainPage.jc(this.a, r3);
        }

        @Override // com.duowan.hiyo.soloshow.base.d
        public void d() {
            com.duowan.hiyo.soloshow.base.d r0 = SoloShowMainPage.uc(this.a);
            if (r0 == null) goto L6;
            r0.d();
            return;
        }

        @Override // com.duowan.hiyo.soloshow.page.a
        public void showLoading() {
            SoloShowMainPage.xc(this.a);
        }
    }

    public SoloShowMainPage(@NotNull Context r3, @NotNull com.duowan.hiyo.soloshow.base.g r4, @NotNull String r5, @Nullable com.duowan.hiyo.soloshow.base.d r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "soloParam");
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        super(r3);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.h = true;
        this.m = new b(this);
        this.n = new SoloshowNewLoadingView(getContext());
        this.o = new SoloShowPage(r3, r4, r5, this.m);
        this.p = kotlin.k.b(new SoloShowMainPage$mDressRecommendBinding$2(this));
        String r7 = ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).zg(r4);
        if (p1.k(r7, "openFashionShow") == false) goto L5;
    L8:
        boolean r8 = true;
    L9:
        if (r8 == true) goto L11;
    L21:
        this.k = true;
        Mc(false);
        return;
    L11:
        if (r4.b() != SoloShowEntrance.ProfilePage) goto L13;
    L20:
        setBackgroundResource(R.drawable.bg_solo_show_pure_color);
        Vc();
        return;
    L13:
        if (r4.b() == SoloShowEntrance.GameTab) goto L20;
        if (r4.b() == SoloShowEntrance.GameResult) goto L20;
        if (r4.b() == SoloShowEntrance.ProfileCard_2D) goto L20;
        if (r4.b() != SoloShowEntrance.ProfileCard_3D) goto L21;
    L5:
        if (p1.k(r7, "openAssetsShow") == true) goto L8;
        r8 = false;
        goto L9
    }

    public static final /* synthetic */ boolean Ac(SoloShowMainPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean Bc(SoloShowMainPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean Cc(SoloShowMainPage r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Ec(SoloShowMainPage r0) {
        r0.ad();
    }

    public static final /* synthetic */ void Fc(SoloShowMainPage r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Ic(SoloShowMainPage r0, com.duowan.hiyo.soloshow.bean.a r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Jc(SoloShowMainPage r0, boolean r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Kc(SoloShowMainPage r0, boolean r1) {
        r0.setScrollFlags(r1);
    }

    private final void Mc(boolean r4) {
        if (r4 == false) goto L7;
        if (getMDressRecommendBinding().i.f() == true) goto L10;
        getMDressRecommendBinding().i.c(this.o);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recommand_avatar_expose"));
    L10:
        if (this.n.getParent() != null) goto L12;
        return;
    L12:
        if (this.n.getVisibility() != 0) goto L16;
        this.n.bringToFront();
        return;
    L16:
        return;
    L7:
        if (this.o.getParent() != null) goto L10;
        addView(this.o, 0, new FrameLayout.LayoutParams(-1, -1));
        goto L10
    }

    private final void Nc(List<com.duowan.hiyo.soloshow.bean.b> r5) {
        Mc(true);
        this.g = true;
        CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(r5);
        Yc();
        getMDressRecommendBinding().g.setLayoutManager(new GridLayoutManager(getContext(), 2));
        getMDressRecommendBinding().g.addItemDecoration(new a(this));
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        this.i = r6;
        Intrinsics.e(r6);
        r6.w(com.duowan.hiyo.soloshow.bean.b.class, new SoloShowMainPage$addDressRecommendList$2$1(this));
        r6.y(r0);
        getMDressRecommendBinding().g.setAdapter(this.i);
        if (this.j == false) goto L6;
        Oc(false);
        return;
    }

    private final void Oc(boolean r4) {
        if (this.g == true) goto L5;
        return;
    L5:
        if (r4 == false) goto L9;
        com.duowan.hiyo.virtualscene.c r5 = this.d;
        if (r5 == null) goto L14;
        long r0 = this.o.getUid();
        int r2 = 0;
    L12:
        r5.f(r0, r2);
        return;
    L14:
        return;
    L9:
        r5 = this.d;
        if (r5 == null) goto L15;
        r0 = this.o.getUid();
        r2 = 1;
        goto L12
    }

    private final void Tc() {
        if (this.j == true) goto L5;
        return;
    L5:
        if (this.k == true) goto L8;
        return;
    L8:
        if (this.n.getParent() == null) goto L12;
        ViewParent r0 = this.n.getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(this.n);
        return;
    }

    private final void Uc() {
        if (this.n.getParent() != null) goto L6;
        addView(this.n, new FrameLayout.LayoutParams(-2, -2, 17));
        return;
    }

    private final void Vc() {
        this.k = false;
        Uc();
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).DG(new SoloShowMainPage$loadDressRecommendList$1(this));
    }

    private final void Yc() {
        int r0 = a1.f().j();
        CollapsingToolbarLayout r1 = getMDressRecommendBinding().f;
        Intrinsics.checkNotNullExpressionValue(r1, "mDressRecommendBinding.collapsingToolbarLayout");
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L11;
        r2.width = r0;
        r2.height = (r0 * 637) / 360;
        r1.setLayoutParams(r2);
        if (getHeight() <= r0) goto L7;
        int r3 = getHeight();
    L8:
        this.o.u4((r0 * 567) / 360, r0, r3);
        return;
    L7:
        r3 = a1.f().i();
        goto L8
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void ad() {
        ViewGroup.LayoutParams r0 = getMDressRecommendBinding().b.getLayoutParams();
        AppBarLayout.Behavior r2 = null;
        if ((r0 instanceof CoordinatorLayout.d) == false) goto L5;
        CoordinatorLayout.d r1 = (CoordinatorLayout.d) r0;
    L6:
        if (r1 == null) goto L8;
        CoordinatorLayout.Behavior r3 = r1.f();
    L10:
        if ((r3 instanceof AppBarLayout.Behavior) == false) goto L12;
        r2 = (AppBarLayout.Behavior) r3;
    L12:
        if (r2 == null) goto L15;
        r2.setTopAndBottomOffset(0);
        return;
    L15:
        return;
    L8:
        r3 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    private final void bd() {
        int r0 = a1.f().j();
        if (getHeight() <= r0) goto L5;
        int r1 = getHeight();
    L6:
        CollapsingToolbarLayout r2 = getMDressRecommendBinding().f;
        Intrinsics.checkNotNullExpressionValue(r2, "mDressRecommendBinding.collapsingToolbarLayout");
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 == null) goto L11;
        r3.width = r0;
        r3.height = r1;
        r2.setLayoutParams(r3);
        this.o.j4(r0, r1);
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L5:
        r1 = a1.f().i();
        goto L6
    }

    public static final /* synthetic */ void gc(SoloShowMainPage r0, boolean r1) {
        r0.Mc(r1);
    }

    private final com.duowan.hiyo.soloshow.databinding.b getMDressRecommendBinding() {
        return (com.duowan.hiyo.soloshow.databinding.b) this.p.getValue();
    }

    public static final /* synthetic */ void hc(SoloShowMainPage r0, List r1) {
        r0.Nc(r1);
    }

    public static final /* synthetic */ void jc(SoloShowMainPage r0, boolean r1) {
        r0.Oc(r1);
    }

    public static final /* synthetic */ boolean lc(SoloShowMainPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.duowan.hiyo.soloshow.bean.a mc(SoloShowMainPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ me.drakeet.multitype.f pc(SoloShowMainPage r0) {
        return r0.i;
    }

    public static final /* synthetic */ SoloShowPage qc(SoloShowMainPage r0) {
        return r0.o;
    }

    private final void setScrollFlags(boolean r5) {
        this.h = r5;
        int r1 = 0;
        View r0 = getMDressRecommendBinding().b.getChildAt(0);
        if (r0 != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        if ((r2 instanceof AppBarLayout.LayoutParams) == false) goto L8;
        AppBarLayout.LayoutParams r3 = (AppBarLayout.LayoutParams) r2;
    L9:
        if (r3 == null) goto L14;
        if (r5 == false) goto L12;
        r1 = 3;
    L12:
        r3.setScrollFlags(r1);
        r0.setLayoutParams(r3);
    L14:
        if (r5 == false) goto L16;
        com.duowan.hiyo.soloshow.databinding.b r6 = getMDressRecommendBinding();
        YYRecyclerView r4 = r6.g;
        Intrinsics.checkNotNullExpressionValue(r4, "dressRecommendRv");
        com.yy.weight.extensions.k.Y(r4);
        YYTextView r7 = r6.h;
        Intrinsics.checkNotNullExpressionValue(r7, "dressRecommendTv");
        com.yy.weight.extensions.k.Y(r7);
        Yc();
        return;
    L16:
        com.duowan.hiyo.soloshow.databinding.b r8 = getMDressRecommendBinding();
        YYRecyclerView r9 = r8.g;
        Intrinsics.checkNotNullExpressionValue(r9, "dressRecommendRv");
        com.yy.weight.extensions.k.E(r9);
        YYTextView r10 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r10, "dressRecommendTv");
        com.yy.weight.extensions.k.E(r10);
        bd();
        return;
    L8:
        r3 = null;
        goto L9
    }

    public static final /* synthetic */ com.duowan.hiyo.soloshow.base.d uc(SoloShowMainPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void wc(SoloShowMainPage r0) {
        r0.Tc();
    }

    public static final /* synthetic */ void xc(SoloShowMainPage r0) {
        r0.Uc();
    }

    public final void Sc() {
        this.o.Y3();
    }

    @NotNull
    public final ViewGroup getGameContainer() {
        return this.o.getGameContainer();
    }

    @Nullable
    public final com.duowan.hiyo.virtualscene.c getMBehavior() {
        return this.d;
    }

    @NotNull
    public final String getSessionId() {
        return this.b;
    }

    @NotNull
    public final com.duowan.hiyo.soloshow.base.g getSoloParam() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        m.l("SoloShowMainPage", "onDestroy", new Object[0]);
        this.f = true;
        com.duowan.hiyo.soloshow.bean.a r1 = this.l;
        if (r1 == null) goto L6;
        r1.c(false);
    L6:
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).sA(this.l);
        this.o.onDestroy();
        this.m = null;
        this.d = null;
        if (getParent() != null) goto L9;
        return;
    L9:
        if ((getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r0 = getParent();     // Catch: Exception -> L12
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L22;
        throw e;
    L22:
        return;
    }

    public final void setBehavior(@Nullable com.duowan.hiyo.virtualscene.c r2) {
        this.d = r2;
        this.o.setBehavior(r2);
    }

    public final void setMBehavior(@Nullable com.duowan.hiyo.virtualscene.c r1) {
        this.d = r1;
    }

    public final void setPageType(@NotNull SoloShowType r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        SoloShowPage.n4(this.o, r4, null, 2, null);
    }
}
