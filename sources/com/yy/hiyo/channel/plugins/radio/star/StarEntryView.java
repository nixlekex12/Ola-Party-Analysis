package com.yy.hiyo.channel.plugins.radio.star;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.radio.databinding.t;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StarEntryView extends YYLinearLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private static final a c = null;

    @NotNull
    private final t a;
    private boolean b;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public StarEntryView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public StarEntryView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t r8 = t.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Rad…tarEntryBinding::inflate)");
        this.a = r8;
        YYTextView r9 = r8.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tipsText");
        com.yy.weight.extensions.k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = t.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ StarEntryView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ t A(StarEntryView r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean B(StarEntryView r0) {
        return r0.b;
    }

    public static final /* synthetic */ void C(StarEntryView r0, Function0 r1) {
        r0.L(r1);
    }

    public static final /* synthetic */ void D(StarEntryView r0, StarEntryVM r1) {
        r0.N(r1);
    }

    private static final void E(StarEntryView r1, StarEntryVM r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$vm");
        com.yy.weight.extensions.k.Y(r1);
        r1.M(new StarEntryView$setViewModel$1$1(r2, r1));
    }

    private static final void F(StarEntryVM r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$vm");
        r0.qf();
    }

    private final void H(int r5, final Function0<Unit> r6) {
        m.l("FTChannel.Star.StarEntryView", "startChangeTipsWidthAnim " + this.b + ", " + r5, new Object[0]);
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        ValueAnimator r7 = com.yy.base.ani.h.ofInt(new int[]{this.a.c.getMeasuredWidth(), r5});
        r7.addUpdateListener(new f(this, r6));
        com.yy.base.ani.a.c(r7, this.a.c, "");
        r7.start();
    }

    private static final void J(StarEntryView r3, final Function0 r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r5, "it");
        ViewGroup.LayoutParams r0 = r3.a.c.getLayoutParams();
        Object r1 = r5.getAnimatedValue();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Int");
        r0.width = ((Integer) r1).intValue();
        YYLinearLayout r2 = r3.a.c;
        r2.setLayoutParams(r2.getLayoutParams());
        if (r5.getAnimatedFraction() != 1.0f) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L9;
        r3.b = false;
        r3.post(new i(r4));
        return;
    L9:
        return;
    L5:
        r6 = false;
        goto L6
    }

    private static final void K(Function0 r0) {
        if (r0 == null) goto L5;
        r0.invoke();
        return;
    }

    private final void L(final Function0<Unit> r2) {
        H(0, new StarEntryView$startCollapseAnim$1(r2));
    }

    private final void M(Function0<Unit> r3) {
        int r0 = ((int) this.a.d.getPaint().measureText(x0.k(R.string.short_tips_radio_star_reward_entry_tips))) + CommonExtensionsKt.d(32).intValue();
        H(Math.max(CommonExtensionsKt.d(100).intValue(), r0), r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "sidebar_enter_room_guide_show"));
    }

    private final void N(StarEntryVM r3) {
        com.yy.weight.extensions.k.Y(this);
        L(new StarEntryView$startUpgradeAnim$1(this, r3));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "sidebar_win_points_guide_show"));
    }

    public static /* synthetic */ void r(StarEntryVM r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void s(Function0 r0) {
        K(r0);
    }

    public static /* synthetic */ void u(StarEntryView r0, Function0 r1, ValueAnimator r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void z(StarEntryView r0, StarEntryVM r1) {
        E(r0, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.b = false;
        setOnClickListener(null);
        com.yy.weight.extensions.k.E(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setViewModel(@NotNull final StarEntryVM r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        postDelayed(n.f(r4, new g(this, r4)), 1000);
        setOnClickListener(new h(r4));
    }
}
