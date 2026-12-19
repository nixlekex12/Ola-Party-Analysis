package com.yy.hiyo.ktvtool.videoktv.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.ktvtool.databinding.p;
import com.yy.hiyo.ktvtool.videoktv.VideoKTVMode$Type;
import com.yy.hiyo.ktvtool.videoktv.base.widget.DotLoadingView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g extends c implements View.OnTouchListener {

    @NotNull
    private static final b x = null;
    private int i;
    private int j;
    private boolean k;

    @NotNull
    private ViewGroup l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    @Nullable
    private a r;
    private boolean s;
    private final int t;

    @NotNull
    private final p u;

    @NotNull
    private final Runnable v;
    private FrameLayout w;

    public interface a {

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.videoktv.ui.g$a$a, reason: collision with other inner class name */
        public static final class C2016a {
            public static void a(@NotNull a r0, int r1) {
            }
        }

        void H();

        void a(int r1);

        void b();

        void c();

        void d();

        void e();

        void f();

        void g(int r1);

        void h();

        void i();

        void w1();
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        x = new b(null);
    }

    public g(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.n = true;
        this.p = true;
        this.t = ViewConfiguration.get(r5).getScaledTouchSlop();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        p r7 = p.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Rad…nnelViewBinding::inflate)");
        this.u = r7;
        r7.r.setShowLineCount(2);
        r7.r.setExceedLineCount(1);
        if (e0.i() == false) goto L10;
        r7.r.E();
    L11:
        r7.r.setUpLineSpacing(0);
        r7.r.setCurrentColor(i.e("#fed77a"));
        r7.r.setLrcCurrentTextSize(w0.d(15));
        r7.r.setNormalColor(-1);
        r7.r.setLrcNormalTextSize(w0.d(12));
        r7.r.setLrcPadding(0.0f);
        r7.r.setAlphaAnimaScrollLyric(true);
        K3();
        this.l = this;
        setOnTouchListener(this);
        this.v = new f(this);
        return;
    L10:
        r7.r.D();
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void C3(g r0) {
        H3(r0);
    }

    private final void D3() {
        if (this.s == true) goto L5;
        return;
    L5:
        u.Z(this.v);
        u.X(this.v, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    private static final void H3(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r0 = r1.r;
        if (r0 == null) goto L6;
        r0.g(r1.getTop());
        return;
    }

    private final void J3(View r6, int r7, int r8) {
        int r0 = r6.getLeft() + r7;
        int r9 = r6.getTop() + r8;
        FrameLayout r10 = this.w;
        FrameLayout r1 = null;
        if (r10 != null) goto L5;
        Intrinsics.x("mContainer");
        r10 = null;
    L5:
        int r11 = (r10.getHeight() - r9) - getHeight();
        FrameLayout r3 = this.w;
        if (r3 != null) goto L8;
        Intrinsics.x("mContainer");
        r3 = null;
    L8:
        int r4 = (r3.getWidth() - r0) - getWidth();
        if (r0 >= 0) goto L11;
        if (r9 >= 0) goto L11;
        return;
    L11:
        int r5 = 0;
        if (r0 >= 0) goto L17;
        FrameLayout r2 = this.w;
        if (r2 != null) goto L16;
        Intrinsics.x("mContainer");
        r2 = null;
    L16:
        r4 = r2.getWidth() - getWidth();
        r0 = 0;
    L17:
        if (r9 >= 0) goto L22;
        FrameLayout r12 = this.w;
        if (r12 != null) goto L21;
        Intrinsics.x("mContainer");
        r12 = null;
    L21:
        r11 = r12.getHeight() - getHeight();
        r9 = 0;
    L22:
        if (r4 >= 0) goto L27;
        FrameLayout r13 = this.w;
        if (r13 != null) goto L26;
        Intrinsics.x("mContainer");
        r13 = null;
    L26:
        r0 = r13.getWidth() - getWidth();
        r4 = 0;
    L27:
        if (r11 >= 0) goto L33;
        FrameLayout r14 = this.w;
        if (r14 != null) goto L31;
        Intrinsics.x("mContainer");
    L32:
        r9 = r1.getHeight() - getHeight();
    L34:
        L3(r0, r4, r9, r5);
        r6.postInvalidate();
        return;
    L31:
        r1 = r14;
        goto L32
    L33:
        r5 = r11;
        goto L34
    }

    private final void K3() {
        int r0 = this.m;
        switch(r0) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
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
        this.u.r.setVisibility(8);
        O3(false);
        P3(this.n);
        r0 = this.m;
    L5:
        Q3(r0);
        return;
    L6:
        this.u.r.setVisibility(8);
        O3(true);
        P3(this.n);
        S3(false);
        M3(false);
        this.u.v.setVisibility(0);
        return;
    L7:
        this.u.r.setVisibility(0);
        O3(true);
        P3(this.n);
        S3(true);
        M3(false);
    L9:
        this.u.v.setVisibility(8);
        return;
    L8:
        this.u.r.setVisibility(8);
        O3(true);
        P3(this.n);
        S3(true);
        M3(true);
        goto L9
    L10:
        this.u.r.setVisibility(0);
        O3(false);
        P3(this.n);
        S3(false);
        M3(false);
        return;
    L11:
        this.u.r.setVisibility(8);
        O3(false);
        P3(this.n);
        S3(false);
        M3(true);
    }

    private final void M3(boolean r5) {
        YYLinearLayout r0 = this.u.p;
        int r1 = 0;
        if (r5 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        DotLoadingView r2 = this.u.q;
        if (r5 == true) goto L10;
        r1 = 8;
    L10:
        r2.setVisibility(r1);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    private final void O3(boolean r5) {
        YYLinearLayout r0 = this.u.i;
        int r1 = 0;
        if (r5 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        YYImageView r2 = this.u.b;
        if (r5 == true) goto L9;
    L11:
        r1 = 8;
    L12:
        r2.setVisibility(r1);
        return;
    L9:
        if (this.o == false) goto L11;
    L5:
        r3 = 8;
        goto L6
    }

    private final void P3(boolean r2) {
        YYImageView r0 = this.u.c;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    private final void Q3(int r9) {
        YYView r0 = this.u.g;
        if (r9 <= 9) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        YYImageView r1 = this.u.n;
        if (r9 <= 9) goto L9;
        int r5 = 0;
    L10:
        r1.setVisibility(r5);
        YYTextView r2 = this.u.u;
        if (r9 <= 9) goto L13;
        int r6 = 0;
    L14:
        r2.setVisibility(r6);
        YYTextView r3 = this.u.s;
        boolean r7 = true;
        if (6 > r9) goto L18;
        if (r9 >= 10) goto L18;
        boolean r8 = true;
    L19:
        if (r8 == false) goto L21;
        int r10 = 0;
    L22:
        r3.setVisibility(r10);
        YYImageView r11 = this.u.f;
        if (r9 < 10) goto L25;
        int r12 = 0;
    L26:
        r11.setVisibility(r12);
        YYImageView r13 = this.u.d;
        if (r9 < 12) goto L29;
        int r14 = 0;
    L30:
        r13.setVisibility(r14);
        YYImageView r15 = this.u.j;
        if (6 <= r9) goto L33;
    L35:
        r7 = false;
    L36:
        if (r7 == false) goto L38;
        int r16 = 0;
    L39:
        r15.setVisibility(r16);
        this.u.c.setVisibility(0);
        YYImageView r17 = this.u.b;
        if (r9 <= 11) goto L42;
        int r18 = 0;
    L43:
        r17.setVisibility(r18);
        this.u.v.setVisibility(8);
        YYLinearLayout r19 = this.u.p;
        if (w3(r9) == false) goto L46;
        int r20 = 0;
    L47:
        r19.setVisibility(r20);
        KTVLyricView r21 = this.u.r;
        if (w3(r9) == true) goto L50;
        int r22 = 0;
    L51:
        r21.setVisibility(r22);
        this.u.h.setVisibility(8);
        RoundImageView r23 = this.u.l;
        if (w3(r9) == false) goto L54;
        int r24 = 0;
    L55:
        r23.setVisibility(r24);
        YYTextView r25 = this.u.t;
        if (w3(r9) == false) goto L58;
        int r26 = 0;
    L59:
        r25.setVisibility(r26);
        if (r9 == 7) goto L66;
        if (r9 == 9) goto L66;
        if (r9 == 11) goto L66;
        if (r9 == 13) goto L66;
        this.u.q.setVisibility(8);
        return;
    L66:
        this.u.q.setVisibility(0);
        return;
    L58:
        r26 = 8;
        goto L59
    L54:
        r24 = 8;
        goto L55
    L50:
        r22 = 8;
        goto L51
    L46:
        r20 = 8;
        goto L47
    L42:
        r18 = 8;
        goto L43
    L38:
        r16 = 8;
        goto L39
    L33:
        if (r9 >= 14) goto L35;
    L29:
        r14 = 8;
        goto L30
    L25:
        r12 = 8;
        goto L26
    L21:
        r10 = 8;
    L18:
        r8 = false;
        goto L19
    L13:
        r6 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    private final void S3(boolean r5) {
        YYView r0 = this.u.g;
        int r1 = 0;
        if (r5 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        YYImageView r2 = this.u.n;
        if (r5 == false) goto L9;
        int r4 = 0;
    L10:
        r2.setVisibility(r4);
        YYTextView r6 = this.u.u;
        if (r5 == false) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        YYImageView r8 = this.u.j;
        if (r5 == false) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        YYImageView r10 = this.u.h;
        if (r5 == true) goto L22;
        r1 = 8;
    L22:
        r10.setVisibility(r1);
        this.u.f.setVisibility(8);
        this.u.d.setVisibility(8);
        this.u.l.setVisibility(8);
        this.u.t.setVisibility(8);
        this.u.s.setVisibility(8);
        return;
    L17:
        r9 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r4 = 8;
        goto L10
    L5:
        r3 = 8;
        goto L6
    }

    private final boolean T3(float r4, float r5, View r6) {
        if (r6.getVisibility() != 8) goto L6;
        return false;
    L6:
        if (r4 >= r6.getX()) goto L8;
    L15:
        return false;
    L8:
        if (r4 > (r6.getX() + r6.getWidth())) goto L15;
        if (r5 < r6.getY()) goto L15;
        if (r5 > (r6.getY() + r6.getHeight())) goto L15;
        return true;
    }

    public final void L3(int r3, int r4, int r5, int r6) {
        if ((this.l.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L8;
        ViewGroup.LayoutParams r0 = this.l.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.setMarginStart(r3);
        r1.topMargin = r5;
        r1.setMarginEnd(r4);
        r1.bottomMargin = r6;
        requestLayout();
        a r7 = this.r;
        if (r7 == null) goto L9;
        r7.a(this.l.getTop() + (this.l.getMeasuredHeight() / 2));
        return;
    L9:
        return;
    }

    public final void N3() {
        D3();
    }

    public final void R3(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = R.drawable.ic_radio_ktv_play;
    L5:
        this.u.n.setImageResource(r3);
        return;
    L4:
        r3 = R.drawable.ic_radio_ktv_pause;
        goto L5
    }

    @NotNull
    public final p getBinding() {
        return this.u;
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.u.q.C();
        u.Z(this.v);
        y3();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        if (View.MeasureSpec.getSize(r4) >= getMinimumHeight()) goto L5;
        r4 = View.MeasureSpec.makeMeasureSpec(getMinimumHeight(), View.MeasureSpec.getMode(r4));
    L5:
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NotNull View r7, @NotNull MotionEvent r8) {
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter(r8, "event");
        int r0 = r8.getAction() & 255;
        if (r0 == 0) goto L77;
        if (r0 != 1) goto L6;
        D3();
        if (this.k == true) goto L73;
        float r1 = r8.getX();
        float r3 = r8.getY();
        YYView r4 = this.u.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnPlay");
        if (T3(r1, r3, r4) == false) goto L38;
        int r2 = this.m;
        if (r2 != 4) goto L32;
    L35:
        a r5 = this.r;
        if (r5 == null) goto L38;
        r5.H();
        goto L38
    L32:
        if (r2 == 10) goto L35;
        if (r2 == 12) goto L35;
    L38:
        float r6 = r8.getX();
        float r9 = r8.getY();
        YYImageView r10 = this.u.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.btnSetting");
        if (T3(r6, r9, r10) == false) goto L43;
        a r11 = this.r;
        if (r11 == null) goto L43;
        r11.e();
    L43:
        float r12 = r8.getX();
        float r13 = r8.getY();
        YYLinearLayout r14 = this.u.i;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.btnSing");
        if (T3(r12, r13, r14) == false) goto L48;
        a r15 = this.r;
        if (r15 == null) goto L48;
        r15.h();
    L48:
        float r16 = r8.getX();
        float r17 = r8.getY();
        YYImageView r18 = this.u.j;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.btnSongList");
        if (T3(r16, r17, r18) == false) goto L53;
        a r19 = this.r;
        if (r19 == null) goto L53;
        r19.i();
    L53:
        float r20 = r8.getX();
        float r21 = r8.getY();
        YYImageView r22 = this.u.c;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.btnMini");
        if (T3(r20, r21, r22) == false) goto L58;
        a r23 = this.r;
        if (r23 == null) goto L58;
        r23.g((this.u.c.getTop() + r7.getTop()) - w0.d(16));
    L58:
        float r24 = r8.getX();
        float r25 = r8.getY();
        YYImageView r26 = this.u.b;
        Intrinsics.checkNotNullExpressionValue(r26, "binding.btnCancel");
        if (T3(r24, r25, r26) == false) goto L63;
        a r27 = this.r;
        if (r27 == null) goto L63;
        r27.f();
    L63:
        float r28 = r8.getX();
        float r29 = r8.getY();
        YYImageView r30 = this.u.d;
        Intrinsics.checkNotNullExpressionValue(r30, "binding.btnMuteMic");
        if (T3(r28, r29, r30) == false) goto L68;
        a r31 = this.r;
        if (r31 == null) goto L68;
        r31.d();
    L68:
        float r32 = r8.getX();
        float r33 = r8.getY();
        YYImageView r34 = this.u.f;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.btnNext");
        if (T3(r32, r33, r34) == false) goto L74;
        a r35 = this.r;
        if (r35 == null) goto L74;
        r35.w1();
    L74:
        a r36 = this.r;
        if (r36 != null) goto L76;
    L8:
        requestDisallowInterceptTouchEvent(false);
    L81:
        return true;
    L76:
        r36.c();
        goto L8
    L73:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.w0();
        goto L74
    L6:
        if (r0 == 2) goto L9;
        B3();
        goto L8
    L9:
        int r37 = ((int) r8.getRawX()) - this.i;
        int r38 = ((int) r8.getRawY()) - this.j;
        if (this.k == true) goto L17;
        if (Math.abs(r38) <= this.t) goto L17;
        if (Math.abs(r38) <= Math.abs(r37)) goto L17;
        this.k = true;
        requestDisallowInterceptTouchEvent(true);
    L17:
        if (this.k == true) goto L22;
        if (Math.abs(r37) <= this.t) goto L22;
        requestDisallowInterceptTouchEvent(false);
    L22:
        if (Math.abs(r38) <= Math.abs(r37)) goto L24;
        J3(r7, r37, r38);
    L24:
        this.i = (int) r8.getRawX();
        this.j = (int) r8.getRawY();
        goto L81
    L77:
        y3();
        a r39 = this.r;
        if (r39 == null) goto L80;
        r39.b();
    L80:
        this.i = (int) r8.getRawX();
        this.j = (int) r8.getRawY();
        this.k = false;
        requestDisallowInterceptTouchEvent(true);
        goto L81
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.VideoKTVPanelManager.b
    public void r2(int r9) {
        if ((this.l.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return;
    L5:
        if (r9 == (-1)) goto L37;
        ViewGroup.LayoutParams r0 = this.l.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        int r2 = 0;
        if (r9 >= 0) goto L9;
        r9 = 0;
    L9:
        FrameLayout r3 = this.w;
        FrameLayout r4 = null;
        if (r3 != null) goto L12;
        Intrinsics.x("mContainer");
        r3 = null;
    L12:
        int r5 = (r3.getHeight() - r9) - getHeight();
        if (r5 > 0) goto L18;
        FrameLayout r10 = this.w;
        if (r10 != null) goto L17;
        Intrinsics.x("mContainer");
        r10 = null;
    L17:
        r9 = r10.getHeight() - getHeight();
        r5 = 0;
    L18:
        int r6 = this.l.getLeft();
        FrameLayout r7 = this.w;
        if (r7 != null) goto L21;
        Intrinsics.x("mContainer");
        r7 = null;
    L21:
        int r8 = (r7.getWidth() - this.l.getLeft()) - getWidth();
        if (r6 >= 0) goto L27;
        FrameLayout r11 = this.w;
        if (r11 != null) goto L26;
        Intrinsics.x("mContainer");
        r11 = null;
    L26:
        r8 = r11.getWidth() - getWidth();
        r6 = 0;
    L27:
        if (r8 >= 0) goto L33;
        FrameLayout r12 = this.w;
        if (r12 != null) goto L31;
        Intrinsics.x("mContainer");
    L32:
        r6 = r4.getWidth() - getWidth();
    L34:
        r1.setMarginStart(r6);
        r1.topMargin = r9;
        r1.setMarginEnd(r2);
        r1.bottomMargin = r5;
        this.l.setLayoutParams(r1);
        return;
    L31:
        r4 = r12;
        goto L32
    L33:
        r2 = r8;
        goto L34
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public final void setAutoMini(boolean r1) {
        this.s = r1;
    }

    public final void setBtnBgColor(@DrawableRes int r2) {
        this.u.g.setBackgroundResource(r2);
        this.u.h.setBackgroundResource(r2);
        this.u.i.setBackgroundResource(r2);
        this.u.j.setBackgroundResource(r2);
        this.u.c.setBackgroundResource(r2);
        this.u.b.setBackgroundResource(r2);
        this.u.d.setBackgroundResource(r2);
        this.u.f.setBackgroundResource(r2);
        this.u.s.setBackgroundResource(r2);
    }

    public final void setCanCancel(boolean r1) {
        this.o = r1;
        K3();
    }

    public final void setCanMini(boolean r1) {
        this.n = r1;
        K3();
    }

    public final void setCanMute(boolean r1) {
        this.q = r1;
        K3();
    }

    public final void setCanSetting(boolean r1) {
        this.p = r1;
        K3();
    }

    public final void setClickListener(@Nullable a r1) {
        this.r = r1;
    }

    @Override // android.view.View
    public void setLayoutParams(@Nullable ViewGroup.LayoutParams r4) {
        super.setLayoutParams(r4);
        StringBuilder r0 = new StringBuilder();
        r0.append("setLayoutParams ");
        Integer r1 = null;
        if (r4 == null) goto L5;
        Integer r2 = Integer.valueOf(r4.width);
    L6:
        r0.append(r2);
        r0.append(" x ");
        if (r4 == null) goto L9;
        r1 = Integer.valueOf(r4.height);
    L9:
        r0.append(r1);
        m.b("VideoKTVPanelView", r0.toString(), new Object[0]);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void setLyricCenter(boolean r5) {
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        r0.l(this);
        if (r5 == false) goto L5;
        r0.n(R.id.llSongInfoBox, 2, 0, 2);
        r0.n(R.id.loadingView, 2, 0, 2);
        this.u.r.C();
    L6:
        r0.d(this);
        return;
    L5:
        r0.j(R.id.llSongInfoBox, 2);
        r0.j(R.id.loadingView, 2);
        this.u.r.D();
        goto L6
    }

    public final void setParentContainer(@NotNull FrameLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "layout");
        this.w = r2;
    }

    public final void setType(@VideoKTVMode$Type int r2) {
        if (this.m != r2) goto L5;
        return;
    L5:
        this.m = r2;
        K3();
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c
    public void u3() {
        a r0 = this.r;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.videoktv.ui.c
    public void z3(@NotNull com.yy.hiyo.ktvtool.videoktv.a r4) {
        Intrinsics.checkNotNullParameter(r4, "location");
        if (r4.b() == true) goto L5;
    L7:
        StringBuilder r0 = new StringBuilder();
        r0.append("resumeLocation ");
        r0.append(r4);
        r0.append(", ");
        r0.append(getLayoutParams());
        r0.append(", topMargin ");
        ViewGroup.LayoutParams r5 = getLayoutParams();
        Integer r2 = null;
        if ((r5 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r5;
    L11:
        if (r6 == null) goto L13;
        r2 = Integer.valueOf(r6.topMargin);
    L13:
        r0.append(r2);
        m.b("VideoKTVPanelView", r0.toString(), new Object[0]);
        return;
    L10:
        r6 = null;
        goto L11
    L5:
        if ((getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        ViewGroup.LayoutParams r1 = getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) r1).topMargin = r4.a() - (this.l.getMeasuredHeight() / 2);
        requestLayout();
        invalidate();
        goto L7
    }
}
