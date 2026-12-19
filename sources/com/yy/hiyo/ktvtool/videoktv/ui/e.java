package com.yy.hiyo.ktvtool.videoktv.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.databinding.o;
import com.yy.hiyo.ktvtool.videoktv.VideoKTVMode$Type;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends com.yy.hiyo.ktvtool.videoktv.ui.c implements View.OnTouchListener {

    @NotNull
    private static final b u = null;
    private int i;
    private int j;
    private int k;
    private boolean l;

    @Nullable
    private a m;

    @NotNull
    private ViewGroup n;
    private FrameLayout o;

    @NotNull
    private final View p;

    @NotNull
    private final View q;
    private boolean r;

    @NotNull
    private final o s;

    @NotNull
    private final Runnable t;

    public interface a {

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.videoktv.ui.e$a$a, reason: collision with other inner class name */
        public static final class C2014a {
            public static void a(@NotNull a r0) {
            }

            public static void b(@NotNull a r0) {
            }

            public static void c(@NotNull a r0, int r1) {
            }

            public static void d(@NotNull a r0) {
            }

            public static void e(@NotNull a r0, int r1) {
            }
        }

        void a(int r1);

        void b();

        void c();

        void d();

        void e(int r1);
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;

        c(SVGADynamicEntity r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r3) {
            if (r3 == null) goto L5;
            this.a.n(r3, "img_14");
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ View b;

        public d(e r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a r0 = e.H3(this.a);
            if (r0 == null) goto L6;
            r0.e(this.b.getTop());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.videoktv.ui.e$e, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2015e implements Runnable {
        final /* synthetic */ e a;

        public RunnableC2015e(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a r0 = e.H3(this.a);
            if (r0 == null) goto L6;
            r0.d();
            return;
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        f(String r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (r4 == null) goto L5;
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            e.J3(this.b, this.a + x1.j(75), r0);
            e.D3(this.b).h.setImageDrawable(new com.opensource.svgaplayer.h(r4, r0));
            e.D3(this.b).h.A();
            return;
        }
    }

    static {
        u = new b(null);
    }

    public e(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        o r6 = o.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Rad…MiniViewBinding::inflate)");
        this.s = r6;
        r6.g.setShowLineCount(1);
        r6.g.setExceedLineCount(1);
        if (e0.i() == false) goto L10;
        r6.g.E();
    L11:
        r6.g.setAlphaAnimaScrollLyric(true);
        r6.g.setUpLineSpacing(0);
        r6.g.setCurrentColor(Color.parseColor("#fed77a"));
        r6.g.setLrcCurrentTextSize(w0.d(15.0f));
        r6.g.setNormalColor(-1);
        r6.g.setLrcNormalTextSize(w0.d(15.0f));
        r6.g.setLrcPadding(0.0f);
        View r7 = findViewById(R.id.miniSvga);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.miniSvga)");
        this.p = r7;
        View r8 = findViewById(R.id.ktvImage);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.ktvImage)");
        this.q = r8;
        N3();
        this.n = this;
        this.t = new com.yy.hiyo.ktvtool.videoktv.ui.d(this);
        return;
    L10:
        r6.g.D();
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r6 = o.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void C3(e r0) {
        Q3(r0);
    }

    public static final /* synthetic */ o D3(e r0) {
        return r0.s;
    }

    public static final /* synthetic */ a H3(e r0) {
        return r0.m;
    }

    public static final /* synthetic */ void J3(e r0, String r1, SVGADynamicEntity r2) {
        r0.M3(r1, r2);
    }

    private final boolean L3(MotionEvent r4) {
        Rect r0 = new Rect();
        this.p.getHitRect(r0);
        if (r0.contains((int) r4.getX(), (int) r4.getY()) == false) goto L5;
        return true;
    L5:
        this.q.getHitRect(r0);
        if (r0.contains((int) r4.getX(), (int) r4.getY()) == false) goto L8;
        return true;
    L8:
        return false;
    }

    private final void M3(String r3, SVGADynamicEntity r4) {
        com.yy.base.imageloader.g.H(getContext(), r3, new c(r4));
    }

    private final void N3() {
        int r0 = this.i;
        switch(r0) {
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            case 10: goto L5;
            case 11: goto L5;
            case 12: goto L5;
            case 13: goto L5;
            default: goto L4;
        };
    L4:
        T3();
        return;
    L5:
        S3(r0);
    }

    private final void O3(int r2, int r3, int r4, int r5) {
        if ((this.n.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L8;
        ViewGroup.LayoutParams r6 = this.n.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r6;
        r7.setMarginStart(r2);
        r7.topMargin = r4;
        r7.setMarginEnd(r3);
        this.n.setLayoutParams(r7);
        a r8 = this.m;
        if (r8 == null) goto L9;
        r8.a((this.n.getBottom() - w0.d(15)) - (getMeasuredHeight() / 2));
        return;
    L9:
        return;
    }

    private static final void Q3(e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.s.b.setVisibility(8);
        r2.s.i.setVisibility(8);
        r2.s.j.setVisibility(0);
    }

    private final void R3() {
        this.s.b.setVisibility(0);
        this.s.i.setVisibility(0);
        u.X(this.t, 2500);
    }

    private final void S3(int r4) {
        this.s.h.setVisibility(8);
        this.s.d.setVisibility(8);
        this.s.k.setVisibility(0);
        this.s.c.setVisibility(0);
        this.s.g.setVisibility(0);
        this.s.b.setVisibility(8);
        this.s.i.setVisibility(8);
        this.s.j.setVisibility(8);
        if (w3(r4) == false) goto L5;
        this.s.g.setVisibility(8);
        R3();
        return;
    L5:
        u.Z(this.t);
        this.s.b.setVisibility(8);
        this.s.i.setVisibility(8);
        this.s.j.setVisibility(8);
    }

    private final void T3() {
        this.s.h.setVisibility(0);
        this.s.d.setVisibility(0);
        this.s.k.setVisibility(8);
        this.s.c.setVisibility(8);
        this.s.g.setVisibility(8);
        this.s.b.setVisibility(8);
        this.s.i.setVisibility(8);
        this.s.j.setVisibility(8);
    }

    public final void K3(boolean r4) {
        m.l("RadioKTVMiniView", "enableTouchMove:" + r4, new Object[0]);
        if (r4 == false) goto L5;
        this.n.setOnTouchListener(this);
        return;
    L5:
        this.n.setOnTouchListener(null);
    }

    public final void P3(boolean r4, @Nullable String r5) {
        this.r = r4;
        if (r4 == false) goto L5;
        this.s.d.setVisibility(8);
        this.s.h.setVisibility(0);
        DyResLoader r6 = DyResLoader.a;
        YYSvgaImageView r0 = this.s.h;
        com.yy.hiyo.dyres.inner.d r1 = com.yy.hiyo.ktvtool.a.k;
        Intrinsics.checkNotNullExpressionValue(r1, "radio_ktv_mini");
        r6.k(r0, r1, new f(r5, this));
        return;
    L5:
        this.s.d.setVisibility(0);
        this.s.h.setVisibility(4);
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r == false) goto L6;
        m.l("RadioKTVMiniView", "restart animation", new Object[0]);
        this.s.h.A();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s.h.I();
        y3();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NotNull View r12, @NotNull MotionEvent r13) {
        Intrinsics.checkNotNullParameter(r12, "view");
        Intrinsics.checkNotNullParameter(r13, "event");
        int r0 = r13.getAction() & 255;
        if (r0 == 0) goto L58;
        if (r0 == 1) goto L48;
        if (r0 == 2) goto L9;
        B3();
    L8:
        requestDisallowInterceptTouchEvent(false);
    L62:
        return true;
    L9:
        int r1 = ((int) r13.getRawX()) - this.j;
        int r3 = ((int) r13.getRawY()) - this.k;
        int r4 = r12.getLeft() + r1;
        int r5 = r12.getTop() + r3;
        FrameLayout r6 = this.o;
        FrameLayout r7 = null;
        if (r6 != null) goto L12;
        Intrinsics.x("mContainer");
        r6 = null;
    L12:
        int r8 = (r6.getHeight() - r5) - getHeight();
        FrameLayout r9 = this.o;
        if (r9 != null) goto L15;
        Intrinsics.x("mContainer");
        r9 = null;
    L15:
        int r10 = (r9.getWidth() - r4) - getWidth();
        if (Math.abs(r1) <= ViewConfiguration.getTouchSlop()) goto L18;
    L19:
        this.l = true;
    L21:
        if (this.l == false) goto L46;
        if (r4 >= 0) goto L24;
        if (r5 < 0) goto L46;
    L24:
        if (r4 >= 0) goto L29;
        FrameLayout r2 = this.o;
        if (r2 != null) goto L28;
        Intrinsics.x("mContainer");
        r2 = null;
    L28:
        r10 = r2.getWidth() - getWidth();
    L29:
        if (r5 >= 0) goto L34;
        FrameLayout r11 = this.o;
        if (r11 != null) goto L33;
        Intrinsics.x("mContainer");
        r11 = null;
    L33:
        r8 = r11.getHeight() - getHeight();
        r5 = 0;
    L34:
        if (r10 >= 0) goto L39;
        FrameLayout r14 = this.o;
        if (r14 != null) goto L38;
        Intrinsics.x("mContainer");
        r14 = null;
    L38:
        r14.getWidth();
        getWidth();
    L39:
        if (r8 >= 0) goto L45;
        FrameLayout r15 = this.o;
        if (r15 != null) goto L43;
        Intrinsics.x("mContainer");
    L44:
        r5 = r7.getHeight() - getHeight();
        r8 = 0;
        goto L45
    L43:
        r7 = r15;
    L45:
        O3(0, 0, r5, r8);
    L46:
        this.j = (int) r13.getRawX();
        this.k = (int) r13.getRawY();
        r12.postInvalidate();
        goto L62
    L18:
        if (Math.abs(r3) <= ViewConfiguration.getTouchSlop()) goto L21;
    L48:
        if (this.l == true) goto L50;
        u.X(new d(this, r12), 0);
    L50:
        a r16 = this.m;
        if (r16 == null) goto L54;
        r16.c();
    L54:
        if (this.l == true) goto L8;
        if (L3(r13) == false) goto L8;
        u.X(new RunnableC2015e(this), 0);
        goto L8
    L58:
        y3();
        a r17 = this.m;
        if (r17 == null) goto L61;
        r17.b();
    L61:
        this.j = (int) r13.getRawX();
        this.k = (int) r13.getRawY();
        this.l = false;
        requestDisallowInterceptTouchEvent(L3(r13));
        goto L62
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.VideoKTVPanelManager.b
    public void r2(int r7) {
        if ((this.n.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if (r7 != (-1)) goto L7;
        return;
    L7:
        if (r7 >= 0) goto L9;
        r7 = 0;
    L9:
        int r1 = this.n.getLeft();
        FrameLayout r2 = this.o;
        FrameLayout r3 = null;
        if (r2 != null) goto L12;
        Intrinsics.x("mContainer");
        r2 = null;
    L12:
        int r4 = (r2.getWidth() - this.n.getLeft()) - getWidth();
        if (r1 >= 0) goto L18;
        FrameLayout r5 = this.o;
        if (r5 != null) goto L17;
        Intrinsics.x("mContainer");
        r5 = null;
    L17:
        r4 = r5.getWidth() - getWidth();
        r1 = 0;
    L18:
        if (r4 >= 0) goto L24;
        FrameLayout r6 = this.o;
        if (r6 != null) goto L22;
        Intrinsics.x("mContainer");
    L23:
        r1 = r3.getWidth() - getWidth();
        r4 = 0;
        goto L24
    L22:
        r3 = r6;
    L24:
        O3(r1, r4, r7, 0);
    }

    public final void setClickListener(@Nullable a r1) {
        this.m = r1;
    }

    public final void setParentContrainer(@NotNull FrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "layout");
        this.o = r2;
    }

    public final void setSongInfo(@Nullable KTVRoomSongInfo r6) {
        if (r6 == null) goto L5;
        com.yy.base.imageloader.g.Q(this.s.b, r6.getAvatar() + x1.s(75));
        this.s.i.setText(x0.l(R.string.tip_multi_video_ktv_mini_view, new Object[]{r6.getNick()}));
        this.s.j.setText(r6.getSongName() + " - " + r6.getOriginalSinger());
        return;
    }

    public final void setType(@VideoKTVMode$Type int r2) {
        if (this.i != r2) goto L5;
        return;
    L5:
        this.i = r2;
        N3();
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c
    public void u3() {
        a r0 = this.m;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c
    public void z3(@NotNull com.yy.hiyo.ktvtool.videoktv.a r5) {
        Intrinsics.checkNotNullParameter(r5, "location");
        if (r5.b() == true) goto L5;
    L7:
        StringBuilder r0 = new StringBuilder();
        r0.append("resumeLocation ");
        r0.append(r5);
        r0.append(", ");
        r0.append(this.n.getLayoutParams());
        r0.append(",topMargin ");
        ViewGroup.LayoutParams r6 = this.n.getLayoutParams();
        Integer r2 = null;
        if ((r6 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r6;
    L11:
        if (r7 == null) goto L13;
        r2 = Integer.valueOf(r7.topMargin);
    L13:
        r0.append(r2);
        m.b("RadioKTVMiniView", r0.toString(), new Object[0]);
        return;
    L10:
        r7 = null;
        goto L11
    L5:
        if ((this.n.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        ViewGroup.LayoutParams r1 = this.n.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r1).topMargin = (r5.a() - (this.n.getMeasuredHeight() / 2)) + (w0.d(30) / 2);
        requestLayout();
        invalidate();
        goto L7
    }
}
