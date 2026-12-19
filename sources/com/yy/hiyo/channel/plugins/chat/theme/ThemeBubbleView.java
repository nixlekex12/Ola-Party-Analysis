package com.yy.hiyo.channel.plugins.chat.theme;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.widget.BaseScrollView;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.channel.base.widget.ScanAnimLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeProgress;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemeBubbleView extends BaseScrollView<String> {
    private final int A;

    @Nullable
    private ObjectAnimator B;
    private final int C;
    private int D;

    @NotNull
    private final kotlin.j E;

    @Nullable
    private String F;
    private int G;

    @Nullable
    private ThemeProgress H;
    private final int j;

    @NotNull
    private final NinePatchImageView k;

    @NotNull
    private final YYImageView l;

    @NotNull
    private final YYImageView m;

    @NotNull
    private final CardView n;

    @NotNull
    private final ScanAnimLayout o;

    @NotNull
    private final YYTextView p;

    @NotNull
    private final RecycleImageView q;

    @NotNull
    private final YYConstraintLayout r;

    @NotNull
    private final YYImageView s;
    private int t;

    @Nullable
    private com.yy.hiyo.channel.plugins.chat.theme.a u;
    private boolean v;
    private final int w;
    private final int x;
    private final int y;
    private final int z;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ThemeBubbleView a;

        public a(ThemeBubbleView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThemeBubbleView.Z(this.a).f0();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ ThemeBubbleView a;

        b(ThemeBubbleView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ThemeBubbleView r3 = this.a;
            ThemeBubbleView.b0(r3, ThemeBubbleView.Y(r3));
            com.yy.weight.extensions.k.Y(ThemeBubbleView.X(this.a));
            com.yy.weight.extensions.k.Y(ThemeBubbleView.W(this.a));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ThemeBubbleView r3 = this.a;
            ThemeBubbleView.b0(r3, ThemeBubbleView.Y(r3));
            com.yy.weight.extensions.k.Y(ThemeBubbleView.X(this.a));
            com.yy.weight.extensions.k.Y(ThemeBubbleView.W(this.a));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            com.yy.weight.extensions.k.Y(ThemeBubbleView.X(this.a));
            com.yy.weight.extensions.k.Y(ThemeBubbleView.W(this.a));
        }
    }

    public ThemeBubbleView(@NotNull Context r3, @NotNull com.yy.appbase.push.pushhiido.a<String> r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3, r4, "");
        this.j = a1.f().m();
        this.v = true;
        this.w = w0.d(38.0f);
        this.x = w0.d(148.0f);
        this.y = w0.d(77.0f);
        this.z = w0.d(14.0f);
        this.A = w0.d(60.0f);
        this.C = w0.d(15.0f);
        this.E = kotlin.k.b(ThemeBubbleView$mAnimatorSets$2.INSTANCE);
        this.G = -1;
        View.inflate(r3, R.layout.layout_theme_room_bubble_view, this);
        View r5 = findViewById(R.id.theme_bubble_progress_root_ly);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.theme_bubble_progress_root_ly)");
        this.r = (YYConstraintLayout) r5;
        View r6 = findViewById(R.id.theme_bubble_webview);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.theme_bubble_webview)");
        this.s = (YYImageView) r6;
        View r7 = findViewById(R.id.theme_room_bubble_bg_iv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.theme_room_bubble_bg_iv)");
        this.k = (NinePatchImageView) r7;
        View r8 = findViewById(R.id.theme_room_bubble_bg_ly);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.theme_room_bubble_bg_ly)");
        this.l = (YYImageView) r8;
        View r9 = findViewById(R.id.theme_room_bubble_progress_iv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.theme_room_bubble_progress_iv)");
        this.m = (YYImageView) r9;
        View r10 = findViewById(R.id.theme_room_bubble_progress_ly);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.theme_room_bubble_progress_ly)");
        this.n = (CardView) r10;
        View r11 = findViewById(R.id.theme_room_bubble_scan_anim_layout);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.theme_…_bubble_scan_anim_layout)");
        ScanAnimLayout r12 = (ScanAnimLayout) r11;
        this.o = r12;
        View r13 = findViewById(R.id.theme_room_bubble_tv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.theme_room_bubble_tv)");
        YYTextView r14 = (YYTextView) r13;
        this.p = r14;
        View r0 = findViewById(R.id.theme_room_bubble_iv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.theme_room_bubble_iv)");
        this.q = (RecycleImageView) r0;
        FontUtils.d(r14, FontUtils.b(FontUtils.FontType.HagoNumber));
        r12.setPaintColorFilter(new LightingColorFilter(16777215, 0));
        com.yy.weight.extensions.k.J(this);
    }

    @SuppressLint({"SetTextI18n"})
    private final void E0(long r4, long r6) {
        int r0 = this.t;
        if (r0 != 1) goto L5;
    L6:
        YYTextView r1 = this.p;
        StringBuilder r2 = new StringBuilder();
        r2.append(r4);
        r2.append('/');
        r2.append(r6);
        r1.setText(r2.toString());
    L7:
        int r3 = getProgressMax();
        int r5 = (int) ((r4 / r6) * r3);
        this.D = r5;
        if (r5 <= r3) goto L10;
        this.D = r3;
    L13:
        H0(this.m, this.D, -1);
        return;
    L10:
        int r7 = this.C;
        if (r5 >= r7) goto L13;
        this.D = r7;
        goto L13
    L5:
        if (r0 != 6) goto L7;
        goto L6
    }

    private final void H0(View r3, int r4, int r5) {
        if ((r3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.width = r4;
        if (r5 < 0) goto L7;
        r1.setMarginStart(r5);
    L7:
        r3.setLayoutParams(r1);
        return;
    }

    public static /* synthetic */ void T(int r0, int r1, ThemeBubbleView r2, ValueAnimator r3) {
        t0(r0, r1, r2, r3);
    }

    public static /* synthetic */ void U(ThemeBubbleView r0, ValueAnimator r1) {
        u0(r0, r1);
    }

    public static /* synthetic */ void V(int r0, int r1, ThemeBubbleView r2, ValueAnimator r3) {
        x0(r0, r1, r2, r3);
    }

    public static final /* synthetic */ YYImageView W(ThemeBubbleView r0) {
        return r0.l;
    }

    public static final /* synthetic */ NinePatchImageView X(ThemeBubbleView r0) {
        return r0.k;
    }

    public static final /* synthetic */ YYConstraintLayout Y(ThemeBubbleView r0) {
        return r0.r;
    }

    public static final /* synthetic */ ScanAnimLayout Z(ThemeBubbleView r0) {
        return r0.o;
    }

    public static final /* synthetic */ void b0(ThemeBubbleView r0, View r1) {
        r0.o0(r1);
    }

    private final void c0() {
        if (this.o.getWidth() > 0) goto L5;
        u.X(new a(this), 1000);
        return;
    L5:
        this.o.f0();
    }

    private final int f0(String r6) {
        if (p1.k(this.F, r6) == true) goto L5;
        boolean r0 = !TextUtils.isEmpty(r6);
        if (this.t != 5) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == r0) goto L12;
        this.v = true;
    L12:
        if (r0 == true) goto L14;
        return 0;
    L14:
        this.t = 5;
        this.F = r6;
        if (r6 == null) goto L17;
        YYImageView r1 = this.s;
        float r3 = 60;
        HgImageLoader.t(r1).l(r6).y(w0.d(r3), w0.d(r3)).m();
    L17:
        return 5;
    L9:
        r2 = false;
        goto L10
    L5:
        return this.t;
    }

    private final void g0() {
        Iterator<T> r0 = getMAnimatorSets().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((AnimatorSet) r0.next()).end();
        goto L4
    L6:
        getMAnimatorSets().clear();
    }

    private final ArrayList<AnimatorSet> getMAnimatorSets() {
        return (ArrayList) this.E.getValue();
    }

    private final int getProgressMax() {
        if (getWidth() <= this.z) goto L5;
        int r0 = getWidth();
    L7:
        return r0 - this.z;
    L5:
        r0 = getViewWidth();
        goto L7
    }

    private final int getViewWidth() {
        if (this.t == 5) goto L5;
        int r0 = (int) (Layout.getDesiredWidth(this.p.getText().toString(), 0, this.p.getText().length(), this.p.getPaint()) + this.w);
        int r1 = this.y;
        if (r0 < r1) goto L12;
        r1 = this.x;
        if (r0 > r1) goto L12;
        return r0;
    L12:
        return r1;
    L5:
        return this.A;
    }

    private final int h0(View r2) {
        if ((r2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return ((ViewGroup.MarginLayoutParams) r3).getMarginStart();
    L6:
        return 0;
    }

    private final void i0(List<? extends Animator> r3) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.playTogether(r3);
        r0.start();     // Catch: Exception -> L5
    L7:
        getMAnimatorSets().add(r0);
        return;
    L5:
        e = move-exception;
        m.e("BaseScrollView", e);
        goto L7
    }

    private final boolean m0(int r4, List<ThemeLevel> r5) {
        if (r5 == null) goto L12;
        Iterator<T> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        Integer r1 = ((ThemeLevel) r6.next()).lv;
        Intrinsics.checkNotNullExpressionValue(r1, "it.lv");
        if (r1.intValue() <= r4) goto L6;
        return false;
    L10:
        return true;
    L12:
        return false;
    }

    private final void o0(View r3) {
        if ((r3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.width = -2;
        r3.setLayoutParams(r1);
        return;
    }

    private final void p0(int r9, boolean r10) {
        if (r9 != this.t) goto L5;
        return;
    L5:
        this.t = r9;
        if (r9 != 4) goto L9;
        com.yy.base.imageloader.g.Z(R.drawable.bg_theme_room_bubble_timer, this.k, com.yy.base.imageloader.d.a());
        this.l.setBackgroundResource(R.drawable.bg_80240002_20dp);
        this.p.setTextSize(12.0f);
        com.yy.weight.extensions.k.E(this.n);
        this.o.g0();
        v0();
        return;
    L9:
        if (r9 == 5) goto L30;
        ThemeProgress r0 = this.H;
        if (r0 == null) goto L15;
        Intrinsics.e(r0);
        if (TextUtils.isEmpty(r0.bg_img) == true) goto L15;
        NinePatchImageView.a r1 = NinePatchImageView.m;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        NinePatchImageView r3 = this.k;
        ThemeProgress r4 = this.H;
        Intrinsics.e(r4);
        String r5 = r4.bg_img;
        Intrinsics.checkNotNullExpressionValue(r5, "mConfig!!.bg_img");
        NinePatchImageView.a.b(r1, r2, r3, r5, 0, 8, null);
    L16:
        this.l.setBackgroundResource(R.drawable.bg_80000000_20dp);
        z0();
        this.p.setTextSize(10.0f);
        if (r9 != 3) goto L20;
        this.p.setText(x0.k(R.string.chat_room_theme_level_top));
    L20:
        if (r9 != 1) goto L22;
    L24:
        com.yy.weight.extensions.k.Y(this.n);
        if (r9 != 1) goto L32;
        if (r10 == false) goto L33;
        c0();
        return;
    L33:
        return;
    L32:
        return;
    L22:
        if (r9 == 6) goto L24;
        com.yy.weight.extensions.k.E(this.n);
        this.o.g0();
        return;
    L15:
        com.yy.base.imageloader.g.Z(R.drawable.bg_theme_room_bubble_progress, this.k, com.yy.base.imageloader.d.a());
        goto L16
    }

    static /* synthetic */ void q0(ThemeBubbleView r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.p0(r1, r2);
    }

    private final void r0() {
        g0();
        final int r0 = getViewWidth();
        if (this.v == false) goto L9;
        this.v = false;
        int r1 = (this.j - r0) - w0.d(10.0f);
        com.yy.hiyo.channel.plugins.chat.theme.a r3 = this.u;
        if (r3 == null) goto L7;
        int r4 = r3.a();
    L8:
        b1(r1, r4);
        goto L9
    L7:
        r4 = 300;
    L9:
        final int r2 = h0(this);
        com.yy.weight.extensions.k.E(this.k);
        com.yy.weight.extensions.k.E(this.l);
        ObjectAnimator r5 = com.yy.base.ani.g.a(this.q, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(400);
        Intrinsics.checkNotNullExpressionValue(r5, "ofFloat(mIconIV, View.AL…        .setDuration(400)");
        com.yy.base.ani.a.c(r5, this, "");
        ValueAnimator r8 = com.yy.base.ani.h.ofInt(new int[]{0, r0}).setDuration(300);
        com.yy.base.ani.a.c(r8, this, "");
        r8.setStartDelay(100);
        r8.addUpdateListener(new d(r2, r0, this));
        r8.addListener(new b(this));
        this.p.setAlpha(0.0f);
        ObjectAnimator r6 = com.yy.base.ani.g.a(this.p, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(200);
        Intrinsics.checkNotNullExpressionValue(r6, "ofFloat(mTextView, View.…        .setDuration(200)");
        r6.setStartDelay(200);
        ValueAnimator r7 = null;
        if (this.t != 1) goto L15;
        int r12 = this.D;
        if (r12 <= 0) goto L15;
        r7 = com.yy.base.ani.h.ofInt(new int[]{0, r12}).setDuration(300);
        com.yy.base.ani.a.c(r7, this, "");
        r7.setStartDelay(400);
        r7.addUpdateListener(new e(this));
    L15:
        if (r7 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue(r8, "anim2");
        List<? extends Animator> r9 = r.r(new Animator[]{r5, r8, r6, r7});
    L18:
        i0(r9);
        return;
    L17:
        r9 = r.r(new ValueAnimator[]{r5, r8, r6});
        goto L18
    }

    private static final void t0(int r1, int r2, ThemeBubbleView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "animation");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r1 <= 0) goto L5;
        int r7 = (r1 + r2) - r6;
    L6:
        if (r6 <= 0) goto L9;
        r3.H0(r3.r, r6, r7);
        return;
    L9:
        return;
    L5:
        r7 = -1;
        goto L6
    }

    private static final void u0(ThemeBubbleView r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "animation");
        YYImageView r0 = r2.m;
        Object r4 = r3.getAnimatedValue();
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        r2.H0(r0, ((Integer) r4).intValue(), -1);
    }

    private final void v0() {
        if (this.B != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.k, View.ALPHA, new float[]{0.6f, 1.0f, 0.6f});
        r0.setDuration(500);
        r0.setRepeatMode(1);
        r0.setRepeatCount(-1);
        this.B = r0;
    L5:
        ObjectAnimator r1 = this.B;
        Intrinsics.e(r1);
        r1.end();
        r1.start();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("BaseScrollView", e);
    }

    private final void w0() {
        g0();
        final int r0 = getViewWidth();
        if (this.v == false) goto L9;
        this.v = false;
        int r1 = (this.j - r0) - w0.d(10.0f);
        com.yy.hiyo.channel.plugins.chat.theme.a r3 = this.u;
        if (r3 == null) goto L7;
        int r4 = r3.a();
    L8:
        b1(r1, r4);
        goto L9
    L7:
        r4 = 300;
    L9:
        final int r2 = h0(this);
        ValueAnimator r5 = com.yy.base.ani.h.ofInt(new int[]{0, r0}).setDuration(300);
        com.yy.base.ani.a.c(r5, this, "");
        r5.addUpdateListener(new c(r2, r0, this));
        i0(r.r(new ValueAnimator[]{r5}));
    }

    private static final void x0(int r1, int r2, ThemeBubbleView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "animation");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r1 <= 0) goto L5;
        int r7 = (r1 + r2) - r6;
    L6:
        if (r6 <= 0) goto L9;
        r3.H0(r3.s, r6, r7);
        return;
    L9:
        return;
    L5:
        r7 = -1;
        goto L6
    }

    private final void z0() {
        ObjectAnimator r0 = this.B;
        if (r0 == null) goto L6;
        r0.end();
        return;
    }

    public final void A0(@NotNull ThemeOpenTask r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.weight.extensions.k.Y(this.r);
        com.yy.weight.extensions.k.E(this.s);
        Integer r0 = r5.theme_id;
        int r1 = this.G;
        if (r0 != null) goto L6;
    L7:
        Integer r2 = r5.theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "data.theme_id");
        this.G = r2.intValue();
    L8:
        p0(6, false);
        Long r3 = r5.cur_val;
        Intrinsics.checkNotNullExpressionValue(r3, "data.cur_val");
        long r4 = r3.longValue();
        Long r6 = r5.target_val;
        Intrinsics.checkNotNullExpressionValue(r6, "data.target_val");
        E0(r4, r6.longValue());
        return;
    L6:
        if (r0.intValue() == r1) goto L8;
        goto L7
    }

    public final void B0(boolean r5, @NotNull UpgradeData r6, @Nullable List<ThemeLevel> r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        int r9 = f0(r8);
        int r0 = 2;
        boolean r1 = false;
        if (r9 != 5) goto L7;
        q0(this, r9, false, 2, null);
        com.yy.weight.extensions.k.E(this.r);
        com.yy.weight.extensions.k.Y(this.s);
        return;
    L7:
        if (r5 == false) goto L9;
        r0 = 4;
    L18:
        com.yy.weight.extensions.k.Y(this.r);
        com.yy.weight.extensions.k.E(this.s);
        Integer r2 = r6.theme_id;
        int r3 = this.G;
        if (r2 != null) goto L22;
    L23:
        Integer r4 = r6.theme_id;
        Intrinsics.checkNotNullExpressionValue(r4, "data.theme_id");
        this.G = r4.intValue();
        if (r7 == null) goto L26;
        int r10 = r7.size();
    L27:
        if (r10 <= 1) goto L29;
        r1 = true;
    L29:
        p0(r0, r1);
        if (r5 == false) goto L32;
        Long r11 = r6.left_time;
        Intrinsics.checkNotNullExpressionValue(r11, "data.left_time");
        F0(r11.longValue());
        return;
    L32:
        Long r12 = r6.cur_val;
        Intrinsics.checkNotNullExpressionValue(r12, "data.cur_val");
        long r13 = r12.longValue();
        Long r14 = r6.target_val;
        Intrinsics.checkNotNullExpressionValue(r14, "data.target_val");
        E0(r13, r14.longValue());
        return;
    L26:
        r10 = 0;
        goto L27
    L22:
        if (r2.intValue() == r3) goto L29;
    L9:
        if (r7 == null) goto L11;
        int r15 = r7.size();
    L12:
        if (r15 == 1) goto L18;
        Integer r16 = r6.cur_lv;
        Intrinsics.checkNotNullExpressionValue(r16, "data.cur_lv");
        if (m0(r16.intValue(), r7) == false) goto L17;
        r0 = 3;
        goto L18
    L17:
        r0 = 1;
        goto L18
    L11:
        r15 = 0;
        goto L12
    }

    public final void F0(long r3) {
        if (this.t != 5) goto L5;
        return;
    L5:
        if (this.p.getVisibility() != 8) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == true) goto L17;
        int r1 = this.t;
        if (r1 != 4) goto L12;
    L14:
        this.p.setText(k.a.a(r3));
        return;
    L12:
        if (r1 == 2) goto L14;
        return;
    L17:
        return;
    L7:
        r0 = false;
        goto L8
    }

    public final void G0(@NotNull ThemeProgress r9) {
        Intrinsics.checkNotNullParameter(r9, "config");
        if (this.t != 5) goto L5;
        return;
    L5:
        ThemeProgress r0 = this.H;
        if (r0 == null) goto L12;
        if (r0 == null) goto L9;
        Integer r1 = r0.theme_id;
    L11:
        if (Intrinsics.c(r1, r9.theme_id) == false) goto L12;
        return;
    L9:
        r1 = null;
    L12:
        com.yy.base.imageloader.g.D(this.q, r9.icon, 28, 28, R.drawable.icon_theme_room_bubble);
        if (TextUtils.isEmpty(r9.bg_img) == true) goto L16;
        NinePatchImageView.a r2 = NinePatchImageView.m;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        NinePatchImageView r4 = this.k;
        String r5 = r9.bg_img;
        Intrinsics.checkNotNullExpressionValue(r5, "config.bg_img");
        NinePatchImageView.a.b(r2, r3, r4, r5, 0, 8, null);
    L16:
        if (TextUtils.isEmpty(r9.color_before) == false) goto L18;
    L23:
        this.H = r9;
        return;
    L18:
        if (TextUtils.isEmpty(r9.color_after) == true) goto L23;
        this.m.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{com.yy.base.utils.i.e(r9.color_before), com.yy.base.utils.i.e(r9.color_before), com.yy.base.utils.i.e(r9.color_after)}));     // Catch: Exception -> L22
    L22:
        m.d("BaseScrollView", "updateViewStyleByConfig error", new Object[0]);
        goto L23
    }

    public final void d0() {
        if (this.o.d0() == true) goto L5;
        return;
    L5:
        this.o.g0();
    }

    @Override // com.yy.hiyo.channel.base.widget.BaseScrollView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final boolean j0() {
        if (this.t != 6) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean k0() {
        if (this.t != 4) goto L5;
        return true;
    L5:
        return false;
    }

    public final void n0() {
        this.G = -1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.t != 4) goto L6;
        v0();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g0();
        z0();
    }

    public final void setOnBubbleListener(@Nullable com.yy.hiyo.channel.plugins.chat.theme.a r1) {
        this.u = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r2) {
        int r0 = getVisibility();
        super.setVisibility(r2);
        if (r2 != 0) goto L9;
        if (r0 == 0) goto L9;
        if (this.t != 5) goto L8;
        w0();
        return;
    L8:
        r0();
        return;
    L9:
        if (r2 == 0) goto L14;
        this.G = -1;
        return;
    }
}
