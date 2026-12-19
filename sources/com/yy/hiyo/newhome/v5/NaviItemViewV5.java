package com.yy.hiyo.newhome.v5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.hiyo.hgimage.HgImageLoader;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.BoringTextView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import java.util.Iterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NaviItemViewV5 extends YYConstraintLayout {

    @NotNull
    private String d;
    private int f;

    @NotNull
    private final com.yy.hiyo.newhome.databinding.b g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @SourceDebugExtension
    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ NaviItemViewV5 a;
        final /* synthetic */ String b;
        final /* synthetic */ NaviItemV5 c;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.NaviItemViewV5$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2201a implements Runnable {
            final /* synthetic */ NaviItemViewV5 a;
            final /* synthetic */ NaviItemV5 b;
            final /* synthetic */ String c;

            public RunnableC2201a(NaviItemViewV5 r1, NaviItemV5 r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                NaviItemViewV5.u3(this.a, this.b, this.c);
            }
        }

        a(NaviItemViewV5 r1, String r2, NaviItemV5 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r6) {
            com.yy.base.logger.m.c(NaviItemViewV5.t3(this.a), "onSvgaUpdate onFailed retrySvgaCount " + NaviItemViewV5.s3(this.a) + ", " + this.b, r6, new Object[0]);
            if (NaviItemViewV5.s3(this.a) >= 5) goto L5;
            NaviItemViewV5 r7 = this.a;
            NaviItemViewV5.v3(r7, NaviItemViewV5.s3(r7) + 1);
            u.X(new RunnableC2201a(this.a, this.c, this.b), ((long) NaviItemViewV5.s3(this.a)) * 500);
            return;
        L5:
            com.yy.base.logger.m.w(NaviItemViewV5.t3(this.a), "onSvgaUpdate onFailed, use default svga", new Object[0]);
            NaviItemViewV5 r8 = this.a;
            NaviItemV5 r0 = this.c;
            NaviItemV5 r1 = NaviData.e.a().get(this.c.getType());
            if (r1 == null) goto L8;
            String r2 = r1.getSvga();
        L9:
            if (r2 != null) goto L11;
            r2 = "";
        L11:
            NaviItemViewV5.u3(r8, r0, r2);
            return;
        L8:
            r2 = null;
            goto L9
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r3) {
            com.yy.base.logger.m.l(NaviItemViewV5.t3(this.a), "onSvgaUpdate onFinished " + this.b, new Object[0]);
            NaviItemViewV5 r4 = this.a;
            NaviItemV5 r0 = this.c;
            NaviItemViewV5.w3(r4, r0, r0.getSelected());
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.newhome.hiido.a.a.c();
        }
    }

    @JvmOverloads
    public NaviItemViewV5(@NotNull final Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = "HomeV5.NaviItemViewV5";
        com.yy.hiyo.newhome.databinding.b r4 = com.yy.hiyo.newhome.databinding.b.b(LayoutInflater.from(r2), this);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(LayoutInflater.from(context), this)");
        this.g = r4;
        this.h = kotlin.k.b(new NaviItemViewV5$redDotView$2(r2, this));
        this.i = new com.yy.base.event.kvo.helper.a(this);
        setOptimizationLevel(269);
        if (com.yy.base.env.l.H() == false) goto L6;
        BoringTextView r5 = r4.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.titleText");
        com.yy.weight.extensions.k.E(r5);
        return;
    }

    private final void B3(NaviItemV5 r6, boolean r7) {
        if (r6.getSvga().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L14;
        double r3 = 0.0d;
        YYSvgaImageView r8 = this.g.c;
        if (r7 == true) goto L10;
        r8.H(0.0d, false);
    L19:
        this.g.d.setSelected(r7);
        return;
    L10:
        if (h.a() == false) goto L12;
        r3 = 100.0d;
    L12:
        r8.H(r3, !h.a());
        h.b(false);
        goto L19
    L14:
        YYSvgaImageView r1 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.svgaView");
        NaviItemV5.b r9 = r6.getIcons();
        if (r7 == false) goto L17;
        String r10 = r9.b();
    L18:
        HgImageLoader.t(r1).l(r10).m();
        goto L19
    L17:
        r10 = r9.a();
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    private final YYTextView getRedDotView() {
        return (YYTextView) this.h.getValue();
    }

    @KvoMethodAnnotation(name = "redDotCount", sourceClass = IHomeTabModule.RedDotData.class, thread = 1)
    @SuppressLint({"SetTextI18n"})
    private final void onRedDotChanged(com.yy.base.event.kvo.b r8) {
        Integer r0 = (Integer) r8.o();
        if (r0 != null) goto L5;
        r0 = -1;
    L5:
        int r1 = r0.intValue();
        com.yy.base.logger.m.l(this.d, "onRedDotChanged count " + r1, new Object[0]);
        if (r1 != 0) goto L8;
        com.yy.weight.extensions.k.Y(getRedDotView());
        float r2 = 6;
        getRedDotView().getLayoutParams().width = w0.d(r2);
        getRedDotView().getLayoutParams().height = w0.d(r2);
        getRedDotView().setText("");
        getRedDotView().setPadding(0, w0.d(1), 0, 0);
        Integer r9 = 24;
        z3(w0.d(24), w0.d(r9.floatValue()));
        return;
    L8:
        if (r1 <= 0) goto L19;
        com.yy.weight.extensions.k.Y(getRedDotView());
        if (r1 >= 10) goto L12;
        float r5 = 16;
        getRedDotView().getLayoutParams().width = w0.d(r5);
        getRedDotView().getLayoutParams().height = w0.d(r5);
        getRedDotView().setPadding(0, w0.d(1), 0, 0);
    L13:
        int r10 = ((IHomeTabModule.RedDotData) r8.t()).getMaxCount();
        YYTextView r3 = getRedDotView();
        if (r1 > r10) goto L16;
        String r11 = String.valueOf(r1);
    L17:
        r3.setText(r11);
        z3(w0.d(20), w0.d(16));
        return;
    L16:
        StringBuilder r4 = new StringBuilder();
        r4.append(r10);
        r4.append('+');
        r11 = r4.toString();
        goto L17
    L12:
        float r6 = 4;
        getRedDotView().setPadding(w0.d(r6), w0.d(1), w0.d(r6), 0);
        getRedDotView().getLayoutParams().width = -2;
        getRedDotView().getLayoutParams().height = w0.d(16);
        goto L13
    L19:
        if (this.g.b.f() == false) goto L24;
        com.yy.weight.extensions.k.E(getRedDotView());
        return;
    }

    @KvoMethodAnnotation(name = "selected", sourceClass = NaviItemV5.class)
    private final void onSelectUpdate(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this, r2));
    }

    @KvoMethodAnnotation(name = "svga", sourceClass = NaviItemV5.class)
    private final void onSvgaChanged(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new C40331(r2, this));
    }

    @KvoMethodAnnotation(name = "title", sourceClass = NaviItemV5.class)
    private final void onTitleChanged(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new C40341(this, r2));
    }

    public static final /* synthetic */ com.yy.hiyo.newhome.databinding.b r3(NaviItemViewV5 r0) {
        return r0.g;
    }

    public static final /* synthetic */ int s3(NaviItemViewV5 r0) {
        return r0.f;
    }

    public static final /* synthetic */ String t3(NaviItemViewV5 r0) {
        return r0.d;
    }

    public static final /* synthetic */ void u3(NaviItemViewV5 r0, NaviItemV5 r1, String r2) {
        r0.y3(r1, r2);
    }

    public static final /* synthetic */ void v3(NaviItemViewV5 r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void w3(NaviItemViewV5 r0, NaviItemV5 r1, boolean r2) {
        r0.B3(r1, r2);
    }

    private final void y3(NaviItemV5 r4, String r5) {
        com.yy.base.logger.m.l(this.d, "onSvgaUpdate " + r5, new Object[0]);
        com.yy.framework.core.ui.svga.i.g(this.g.c, r5, new a(this, r5, r4));
    }

    private final void z3(int r8, int r9) {
        androidx.constraintlayout.widget.b r6 = new androidx.constraintlayout.widget.b();
        r6.l(this);
        r6.o(R.id.redDotHolder, 6, R.id.svgaView, 6, r8);
        r6.o(R.id.redDotHolder, 4, R.id.svgaView, 4, r9);
        r6.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull NaviItemV5 r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        this.d += '.' + r5.getType();
        this.i.d(r5);
        ColorStateList r0 = r5.getTitleColor();
        if (r0 == null) goto L5;
        this.g.d.setTextColor(r0);
    L5:
        Iterator<T> r1 = ((d) ServiceManagerProxy.getService(d.class)).M().getNaviModules().iterator();
    L7:
        if (r1.hasNext() == false) goto L14;
        Object r2 = r1.next();
        if (((IHomeTabModule) r2).getTabStatus().getNaviType() != r5.getType()) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L7;
    L15:
        IHomeTabModule r4 = (IHomeTabModule) r2;
        if (r4 == null) goto L23;
        IHomeTabModule.TabStatus r6 = r4.getTabStatus();
        if (r6 == null) goto L23;
        IHomeTabModule.RedDotData r7 = r6.getRedDotData();
        if (r7 == null) goto L23;
        this.i.d(r7);
    L23:
        if (r5.getType() != HomeNaviType.DISCOVER) goto L31;
        u.X(new b(), 5000);
        return;
    L31:
        return;
    L11:
        r3 = false;
        goto L12
    L14:
        r2 = null;
        goto L15
    }
}
