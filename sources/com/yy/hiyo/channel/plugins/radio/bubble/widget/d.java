package com.yy.hiyo.channel.plugins.radio.bubble.widget;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.touchbubble.BubbleInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends YYFrameLayout implements View.OnClickListener, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    public static final a g = null;

    @Nullable
    private SVGAImageView a;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.bubble.a b;
    private boolean c;
    private final double d;

    @Nullable
    private YYFrameLayout f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public d(@Nullable Context r5, @Nullable com.yy.hiyo.channel.plugins.radio.bubble.a r6) {
        super(r5);
        this.d = ((double) a1.f().e()) * 0.5d;
        setOnClickListener(this);
        this.b = r6;
    }

    private final Point getBubbleLocation() {
        if (getParent() != null) goto L6;
        return null;
    L6:
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        int r1 = ((ViewGroup) r0).getMeasuredWidth();
        int r2 = com.yy.appbase.f.f;
        ViewParent r3 = getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        return new Point(r1 - r2, ((ViewGroup) r3).getMeasuredHeight() - r2);
    }

    public static /* synthetic */ void jc(d r0, BubbleInfo r1, boolean r2, com.yy.appbase.callback.f r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        r0.hc(r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.b = null;
    }

    public final void gc(@Nullable BubbleInfo r7) {
        jc(this, r7, true, null, 4, null);
    }

    @Nullable
    public final YYFrameLayout getMAnimLayout() {
        return this.f;
    }

    public final boolean getMStatusBarTranslucent() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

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
    public final void hc(@Nullable BubbleInfo r8, boolean r9, @Nullable com.yy.appbase.callback.f r10) {
        com.yy.hiyo.channel.plugins.radio.bubble.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.od();
    L5:
        if (r8 == null) goto L25;
        YYFrameLayout r1 = this.f;
        if (r1 == null) goto L9;
        int r2 = r1.getMeasuredWidth();
    L10:
        if (r2 > 0) goto L12;
        return;
    L12:
        Point r3 = getBubbleLocation();
        if (r3 != null) goto L15;
        return;
    L15:
        if (r9 == false) goto L17;
        com.yy.hiyo.channel.plugins.radio.bubble.widget.a r11 = c.v.a(getContext(), r10);
    L18:
        YYFrameLayout r12 = this.f;
        if (r12 == null) goto L21;
        Intrinsics.f(r11, "null cannot be cast to non-null type android.view.View");
        r12.addView(r11);
    L21:
        PointF r13 = new PointF(r3.x, r3.y - com.yy.appbase.f.c);
        PointF r4 = new PointF(r3.x, (float) (((double) r3.y) - this.d));
        String r14 = r8.icon_url;
        Intrinsics.checkNotNullExpressionValue(r14, "it.icon_url");
        r11.b(r14, r13, r4, this.c);
        SVGAImageView r15 = this.a;
        if (r15 == null) goto L26;
        r15.A();
        return;
    L26:
        return;
    L17:
        r11 = f.r.a(getContext(), r10);
        goto L18
    L9:
        r2 = 0;
        goto L10
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        com.yy.hiyo.channel.plugins.radio.bubble.a r2 = this.b;
        if (r2 == null) goto L6;
        r2.j8();
        return;
    }

    public final void setCallback(@Nullable com.yy.hiyo.channel.plugins.radio.bubble.a r1) {
        this.b = r1;
    }

    public final void setMAnimLayout(@Nullable YYFrameLayout r1) {
        this.f = r1;
    }

    public final void setMStatusBarTranslucent(boolean r1) {
        this.c = r1;
    }
}
