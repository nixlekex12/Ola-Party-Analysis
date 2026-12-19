package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.databinding.t;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.partygame.PartyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i extends com.yy.hiyo.gamelist.home.adapter.module.b<PartyGameModuleData> {

    @NotNull
    private static final b p = null;

    @NotNull
    private YYViewPager g;

    @NotNull
    private final p h;
    private int i;

    @NotNull
    private final t j;

    @NotNull
    private final YYLinearLayout k;

    @NotNull
    private final View l;

    @Nullable
    private ObjectAnimator m;
    private long n;
    private int o;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ i a;
        final /* synthetic */ RelativeLayout.LayoutParams b;

        a(i r1, RelativeLayout.LayoutParams r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.base.logger.m.l("PartyGameModuleHolder", "onPageSelected pos = " + r4, new Object[0]);
            i.T(this.a).e(i.U(this.a));
            i.Z(this.a, r4);
            RelativeLayout.LayoutParams r0 = this.b;
            if (r4 != 0) goto L5;
            int r1 = com.yy.appbase.f.r;
        L6:
            r0.setMarginStart(r1);
            if (r4 != (i.T(this.a).getCount() - 1)) goto L9;
            RelativeLayout.LayoutParams r2 = this.b;
            int r3 = com.yy.appbase.f.r;
        L10:
            r2.setMarginEnd(r3);
            i.V(this.a).setLayoutParams(this.b);
            i.W(this.a, r4);
            i r5 = this.a;
            i.X(r5, i.U(r5));
            return;
        L9:
            r2 = this.b;
            r3 = com.yy.appbase.f.c;
            goto L10
        L5:
            r1 = com.yy.appbase.f.c;
            goto L6
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements p.a {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.p.a
        public void a() {
            i.Y(this.a);
        }
    }

    static {
        p = new b(null);
    }

    public i(@NotNull ModuleContainer r8) {
        Intrinsics.checkNotNullParameter(r8, "itemLayout");
        super(r8);
        this.h = new p();
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemLayout.context");
        com.yy.appbase.unifyconfig.config.data.e.b r2 = null;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L5
        t r0 = t.c(r4, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(itemLayou…eRefreshBinding::inflate)");
        this.j = r0;
        YYLinearLayout r3 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        this.k = r3;
        View r5 = LayoutInflater.from(r8.getContext()).inflate(R.layout.home_party_game_module_content_layout, r8, false);
        Intrinsics.checkNotNullExpressionValue(r5, "from(itemLayout.context)…ayout, itemLayout, false)");
        this.l = r5;
        this.n = Long.MAX_VALUE;
        int r6 = 60;
        this.o = 60;
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_GAME_CONFIG);
        if ((r7 instanceof com.yy.appbase.unifyconfig.config.data.e) == false) goto L10;
        com.yy.appbase.unifyconfig.config.data.e r9 = (com.yy.appbase.unifyconfig.config.data.e) r7;
    L11:
        if (r9 == null) goto L13;
        r2 = r9.a();
    L13:
        if (r2 == null) goto L15;
        r6 = r2.b();
    L15:
        this.o = r6;
        r8.setModuleContentView(r5);
        View r10 = r5.findViewById(R.id.viewPager);
        Intrinsics.checkNotNullExpressionValue(r10, "mContentLayout.findViewById(R.id.viewPager)");
        YYViewPager r11 = (YYViewPager) r10;
        this.g = r11;
        r11.setAdapter(this.h);
        this.g.setOffscreenPageLimit(3);
        this.g.setPageMargin(com.yy.appbase.f.a);
        ViewGroup.LayoutParams r12 = this.g.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        j0(false);
        this.g.addOnPageChangeListener(new a(this, (RelativeLayout.LayoutParams) r12));
        r3.setOnClickListener(new e(this));
        return;
    L10:
        r9 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r13 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r0 = t.c(r13, null, false);
        goto L7
    }

    public static /* synthetic */ void N(i r0, Boolean r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void O(Boolean r0) {
        c0(r0);
    }

    public static /* synthetic */ void P(i r0) {
        d0(r0);
    }

    public static /* synthetic */ void Q(i r0, Boolean r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void R(i r0, View r1) {
        S(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.gamelist.base.bean.d, com.yy.hiyo.gamelist.home.adapter.item.AItemData] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void S(final i r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.k0();
        PartyGameModuleData r6 = (PartyGameModuleData) r4.w();
        if (r6 == null) goto L6;
        r6.clickAction = "refresh";
    L6:
        com.yy.hiyo.gamelist.home.statistics.h.f.x(r4.w());
        if (r4.a0() == false) goto L11;
        com.yy.hiyo.gamelist.home.adapter.module.partygame.c r7 = r4.h.d(r4.i);
        if (r7 == null) goto L11;
        com.yy.hiyo.gamelist.home.adapter.module.partygame.c.a.a(r7, new f(), false, 2, null);
    L11:
        u.X(new g(r4), 1000);
    }

    public static final /* synthetic */ p T(i r0) {
        return r0.h;
    }

    public static final /* synthetic */ int U(i r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYViewPager V(i r0) {
        return r0.g;
    }

    public static final /* synthetic */ void W(i r0, int r1) {
        r0.f0(r1);
    }

    public static final /* synthetic */ void X(i r0, int r1) {
        r0.h0(r1);
    }

    public static final /* synthetic */ void Y(i r0) {
        r0.i0();
    }

    public static final /* synthetic */ void Z(i r0, int r1) {
        r0.i = r1;
    }

    private final boolean a0() {
        long r0 = SystemClock.elapsedRealtime();
        if (r0 > this.n) goto L6;
    L4:
        this.n = SystemClock.elapsedRealtime();
        return true;
    L6:
        com.yy.base.logger.m.l("PartyGameModuleHolder", "checkRefresh", new Object[0]);
        if ((r0 - this.n) <= (this.o * 1000)) goto L4;
        com.yy.base.logger.m.l("PartyGameModuleHolder", "checkRefresh force refresh", new Object[0]);
        com.yy.hiyo.gamelist.home.adapter.module.partygame.c r1 = this.h.d(this.i);
        if (r1 == null) goto L11;
        r1.l9(new h(this), true);
    L11:
        return false;
    }

    private static final void b0(i r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.n = SystemClock.elapsedRealtime();
    }

    private static final void c0(Boolean r2) {
        com.yy.base.logger.m.l("PartyGameModuleHolder", "refresh finish res = " + r2, new Object[0]);
    }

    private static final void d0(i r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l0();
    }

    private final void f0(int r5) {
        com.yy.hiyo.gamelist.home.adapter.module.partygame.c r0 = this.h.d(r5);
        boolean r1 = false;
        com.yy.base.logger.m.l("PartyGameModuleHolder", "onSelectPage  position = " + r5 + " page = " + r0, new Object[0]);
        if (r0 != null) goto L5;
    L7:
        j0(r1);
        if (r0 == null) goto L10;
        r0.setShowListCallback(new d(this));
    L10:
        if (r0 == null) goto L13;
        r0.show();
        return;
    L13:
        return;
    L5:
        if (r0.q6() != true) goto L7;
        r1 = true;
        goto L7
    }

    private static final void g0(i r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.j0(r2.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h0(int r3) {
        List<AItemData> r0 = ((PartyGameModuleData) w()).itemList;
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= r0.size()) goto L9;
        com.yy.hiyo.gamelist.home.statistics.h.f.A(r.e(r0.get(r3)));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i0() {
        if (com.yy.base.utils.r.e(((PartyGameModuleData) w()).getGid()) == false) goto L5;
        f0(this.i);
        return;
    L5:
        com.yy.base.logger.m.l("PartyGameModuleHolder", "selectCurrentIem gid = " + ((PartyGameModuleData) w()).getGid(), new Object[0]);
    }

    private final void j0(boolean r1) {
        if (r1 == false) goto L4;
        com.yy.weight.extensions.k.Y(this.k);
        return;
    L4:
        com.yy.weight.extensions.k.E(this.k);
    }

    private final void k0() {
        ObjectAnimator r0 = this.m;
        if (r0 == null) goto L13;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == false) goto L13;
        com.yy.base.logger.m.l("PartyGameModuleHolder", "startRotationAnim isRunning", new Object[0]);
        return;
    L7:
        if (r0.isRunning() != true) goto L9;
    L13:
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.j.b, "rotation", new float[]{0.0f, 360.0f});
        this.m = r2;
        if (r2 == null) goto L17;
        r2.setDuration(500);
        r2.setInterpolator(new LinearInterpolator());
        r2.start();
        return;
    }

    private final void l0() {
        ObjectAnimator r0 = this.m;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        this.m = null;
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        e0((PartyGameModuleData) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        int r0 = 0;
        com.yy.base.logger.m.l("PartyGameModuleHolder", "startAnimation", new Object[0]);
        super.F();
        if (com.yy.base.utils.r.e(((PartyGameModuleData) w()).getGid()) == true) goto L17;
        Iterator<T> r1 = this.h.c().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        Object r2 = r1.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L10;
        r.v();
    L10:
        AItemData r4 = (AItemData) r2;
        if ((r4 instanceof PartyGameItemData) == false) goto L15;
        if (Intrinsics.c(((PartyGameItemData) r4).getGid(), ((PartyGameModuleData) w()).getGid()) == false) goto L15;
        this.g.setCurrentItem(r0);
    L15:
        r0 = r3;
        goto L6
    L16:
        ((PartyGameModuleData) w()).setGid(null);
    L17:
        this.h.h();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        this.h.i();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        e0((PartyGameModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
    }

    protected void e0(@NotNull PartyGameModuleData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.L(r3);
        this.h.f(r3.itemList);
        com.yy.base.logger.m.l("PartyGameModuleHolder", "onBindView", new Object[0]);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        a0();
        h0(this.i);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewAttach() {
        super.onViewAttach();
        J().A0(this.k);
        if (this.h.d(this.i) != null) goto L5;
        com.yy.base.logger.m.l("PartyGameModuleHolder", "onViewAttach mCurrentIndex" + this.i + " page is null", new Object[0]);
        this.h.g(new c(this));
        return;
    L5:
        com.yy.base.logger.m.l("PartyGameModuleHolder", "onViewAttach mCurrentIndex" + this.i + " page is ready", new Object[0]);
        i0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void onViewDetach() {
        super.onViewDetach();
        this.h.e(this.i);
    }
}
