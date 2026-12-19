package com.yy.hiyo.channel.plugins.chat.theme.panel;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.e;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends l {

    @NotNull
    private final e0 a;

    @NotNull
    private final View b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYImageView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYSvgaImageView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final YYImageView l;

    @NotNull
    private final YYImageView m;
    private int n;

    public static final class a implements e {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
            if (r1 >= (c.X(this.a) - 2)) goto L5;
            return;
        L5:
            if (c.X(this.a) <= 28) goto L9;
            c.W(this.a).G(25, true);
            return;
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ View a;

        b(View r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            k.Y(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.panel.c$c, reason: collision with other inner class name */
    public static final class C1570c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        C1570c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.d("UpgradePanel", "updateBgResource error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (r2 == null) goto L5;
            c r0 = this.a;
            c.Y(r0, r2.w());
            c.W(r0).A();
            return;
        }
    }

    public c(@NotNull Context r3, @NotNull e0 r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "panelLayer");
        super(r3);
        this.a = r4;
        View r5 = View.inflate(r3, R.layout.panel_theme_room_upgrade, null);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(context, R.layou…theme_room_upgrade, null)");
        this.b = r5;
        setContent(r5);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r6;
        r7.width = -1;
        r7.height = -1;
        r7.addRule(13);
        r5.setLayoutParams(r7);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        View r8 = findViewById(R.id.theme_upgrade_ok_btn);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.theme_upgrade_ok_btn)");
        YYTextView r9 = (YYTextView) r8;
        this.c = r9;
        View r10 = findViewById(R.id.theme_upgrade_pre_lv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.theme_upgrade_pre_lv)");
        this.d = (YYTextView) r10;
        View r11 = findViewById(R.id.theme_upgrade_target_lv);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.theme_upgrade_target_lv)");
        this.g = (YYTextView) r11;
        View r12 = findViewById(R.id.theme_upgrade_target_time_tv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.theme_upgrade_target_time_tv)");
        this.h = (YYTextView) r12;
        View r13 = findViewById(R.id.theme_upgrade_bg_iv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.theme_upgrade_bg_iv)");
        YYSvgaImageView r14 = (YYSvgaImageView) r13;
        this.i = r14;
        View r0 = findViewById(R.id.theme_upgrade_title_tv);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.theme_upgrade_title_tv)");
        this.j = (YYTextView) r0;
        View r1 = findViewById(R.id.theme_upgrade_title_iv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.theme_upgrade_title_iv)");
        this.f = (YYImageView) r1;
        View r2 = findViewById(R.id.theme_upgrade_target_effect_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.theme_upgrade_target_effect_tv)");
        this.k = (YYTextView) r2;
        View r15 = findViewById(R.id.theme_upgrade_target_effect_icon);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.theme_…grade_target_effect_icon)");
        this.l = (YYImageView) r15;
        View r16 = findViewById(R.id.theme_upgrade_target_effect_icon2);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.theme_…rade_target_effect_icon2)");
        this.m = (YYImageView) r16;
        r9.setOnClickListener(new com.yy.hiyo.channel.plugins.chat.theme.panel.b(this));
        r14.setCallback(new a(this));
    }

    public static /* synthetic */ void U(c r0, View r1) {
        V(r0, r1);
    }

    private static final void V(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.jc(r1, false);
    }

    public static final /* synthetic */ YYSvgaImageView W(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ int X(c r0) {
        return r0.n;
    }

    public static final /* synthetic */ void Y(c r0, int r1) {
        r0.n = r1;
    }

    private final void Z(View r2, ObjectAnimator r3) {
        r3.addListener(new b(r2));
    }

    private final void c0() {
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.j, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r1, "ofFloat(mTitleTv, View.A…   .setDuration(DURATION)");
        Z(this.j, r1);
        r1.setStartDelay(280);
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.d, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r2, "ofFloat(mPreLevelTv, Vie…   .setDuration(DURATION)");
        Z(this.d, r2);
        r2.setStartDelay(560);
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.f, View.TRANSLATION_X, new float[]{-CommonExtensionsKt.d(24).floatValue(), 0.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r6, "ofFloat(mAddIv, View.TRA…   .setDuration(DURATION)");
        Z(this.f, r6);
        r6.setStartDelay(840);
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.g, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r7, "ofFloat(mLevelTv, View.A…   .setDuration(DURATION)");
        Z(this.g, r7);
        r7.setStartDelay(1120);
        ObjectAnimator r8 = ObjectAnimator.ofPropertyValuesHolder(this.k, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{CommonExtensionsKt.d(100).floatValue(), 0.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 0.2f, 1.0f})}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r8, "ofPropertyValuesHolder(\n…  ).setDuration(DURATION)");
        Z(this.k, r8);
        r8.setStartDelay(1400);
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.l, View.TRANSLATION_Y, new float[]{CommonExtensionsKt.d(20).floatValue(), 0.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r12, "ofFloat(mEffectIcon1, Vi…   .setDuration(DURATION)");
        Z(this.l, r12);
        r12.setStartDelay(1680);
        ObjectAnimator r4 = ObjectAnimator.ofPropertyValuesHolder(this.h, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{CommonExtensionsKt.d(100).floatValue(), 0.0f}), PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 0.2f, 1.0f})}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r4, "ofPropertyValuesHolder(\n…  ).setDuration(DURATION)");
        Z(this.h, r4);
        r4.setStartDelay(1960);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.m, View.TRANSLATION_Y, new float[]{CommonExtensionsKt.d(20).floatValue(), 0.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r5, "ofFloat(mEffectIcon2, Vi…   .setDuration(DURATION)");
        Z(this.m, r5);
        r5.setStartDelay(2240);
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.c, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(280);
        Intrinsics.checkNotNullExpressionValue(r11, "ofFloat(mOkBtn, View.ALP…   .setDuration(DURATION)");
        Z(this.c, r11);
        r11.setStartDelay(2520);
        AnimatorSet r13 = new AnimatorSet();
        r13.playTogether(new Animator[]{r1, r2, r6, r7, r8, r12, r4, r5, r11});
        r13.start();
    }

    public final void b0(int r5, int r6, long r7) {
        this.d.setText(x0.l(R.string.chat_room_theme_upgraded_level, new Object[]{Integer.valueOf(r5)}));
        this.g.setText(x0.l(R.string.chat_room_theme_upgraded_level, new Object[]{Integer.valueOf(r6)}));
        this.h.setText(x0.l(R.string.chat_room_theme_upgraded_time, new Object[]{Long.valueOf(r7)}));
        c0();
    }

    public final void d0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.n = 0;
        i.l(this.i, r3, new C1570c(this));
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
