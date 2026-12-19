package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class r implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final a a;

    @Nullable
    private SVGAImageView b;

    @Nullable
    private View c;

    @Nullable
    private YYRelativeLayout d;

    public interface a {
        void a();
    }

    public r(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void a(r r0, View r1) {
        d(r0, r1);
    }

    private final View b() {
        return this.c;
    }

    private final SVGAImageView c() {
        return this.b;
    }

    private static final void d(r r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void e(@Nullable int[] r19, @NotNull Runnable r20) {
        Intrinsics.checkNotNullParameter(r20, "dismissCallback");
        View r3 = b();
        SVGAImageView r4 = c();
        int[] r6 = new int[2];
        if (r4 == null) goto L5;
        r4.getLocationOnScreen(r6);
    L5:
        if (r4 == null) goto L23;
        if (r3 == null) goto L23;
        if (r19 == null) goto L23;
        if (r4.getParent() != null) goto L11;
    L19:
        YYRelativeLayout r0 = this.d;
        if (r0 == null) goto L22;
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(r4.getWidth(), r4.getHeight());
        r10.addRule(14);
        int r11 = r6[1];
        SVGAImageView r12 = this.b;
        Intrinsics.e(r12);
        r10.topMargin = (r11 - SystemUtils.m(r12.getContext())) - w0.d(6.0f);
        Unit r13 = Unit.a;
        r0.addView(r4, r10);
    L22:
        r4.A();
        ObjectAnimator r1 = com.yy.base.ani.g.a(r3, View.ALPHA, new float[]{1.0f, 0.0f});
        r1.setDuration(500);
        r1.start();
        float r14 = w0.d(22.0f) / w0.d(100.0f);
        ObjectAnimator r2 = com.yy.base.ani.g.b(r4, View.TRANSLATION_X.getName(), new float[]{0.0f, ((r19[0] + (w0.d(22.0f) / 2)) - r6[0]) - (w0.d(100.0f) / 2)});
        r2.setDuration(500);
        ObjectAnimator r7 = com.yy.base.ani.g.b(r4, View.TRANSLATION_Y.getName(), new float[]{0.0f, ((r19[1] + (w0.d(22.0f) / 2)) - r6[1]) - (w0.d(100.0f) / 2)});
        r7.setDuration(500);
        ObjectAnimator r15 = com.yy.base.ani.g.a(r4, View.SCALE_X, new float[]{1.0f, r14});
        r15.setDuration(500);
        ObjectAnimator r5 = com.yy.base.ani.g.a(r4, View.SCALE_Y, new float[]{1.0f, r14});
        r5.setDuration(500);
        AnimatorSet r16 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r16, r3, "");
        r16.setDuration(500);
        r16.playTogether(new Animator[]{r2, r7, r15, r5});
        r16.start();
        u.X(r20, 500);
        return;
    L11:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r8 = r4.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r8).removeView(r4);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L23:
        r20.run();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r15) {
        if (r15 == null) goto L29;
        Window r0 = r15.getWindow();
        if (r0 == null) goto L6;
        r0.setBackgroundDrawableResource(R.color.transparent);
    L6:
        Window r1 = r15.getWindow();
        if (r1 == null) goto L9;
        WindowManager.LayoutParams r2 = r1.getAttributes();
    L11:
        if (r2 == null) goto L14;
        r2.width = -1;
    L14:
        if (r2 == null) goto L17;
        r2.height = -1;
    L17:
        if (r2 == null) goto L20;
        r2.alpha = 1.0f;
    L20:
        if (r2 == null) goto L23;
        r2.dimAmount = 0.0f;
    L23:
        Window r3 = r15.getWindow();
        if (r3 == null) goto L27;
        r3.setAttributes(r2);
    L27:
        YYRelativeLayout r4 = new YYRelativeLayout(r15.getContext());
        YYRelativeLayout r5 = new YYRelativeLayout(r15.getContext());
        r5.setBackgroundColor(x0.b(com.live.party.R.color.color_4d000000));
        YYRelativeLayout r6 = new YYRelativeLayout(r15.getContext());
        r6.setBackground(x0.e(com.live.party.R.drawable.dialog_background));
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(w0.d(275.0f), -2);
        r7.addRule(13);
        int r8 = w0.d(43.0f);
        r7.setMargins(r8, 0, r8, 0);
        r7.setMarginStart(r8);
        r7.setMarginEnd(r8);
        Unit r9 = Unit.a;
        r5.addView(r6, r7);
        r4.addView(r5, new RelativeLayout.LayoutParams(-1, -1));
        YYRelativeLayout r10 = new YYRelativeLayout(r15.getContext());
        r4.addView(r10, new RelativeLayout.LayoutParams(-1, -1));
        YYSvgaImageView r11 = new YYSvgaImageView(r15.getContext());
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(w0.d(100.0f), w0.d(100.0f));
        r12.addRule(14);
        r12.setMargins(0, w0.d(6.0f), 0, 0);
        r6.addView(r11, r12);
        r11.setId(View.generateViewId());
        YYSvgaImageView r13 = new YYSvgaImageView(r15.getContext());
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(w0.d(100.0f), w0.d(100.0f));
        r14.addRule(14);
        r14.setMargins(0, w0.d(6.0f), 0, 0);
        r6.addView(r13, r14);
        r13.setId(View.generateViewId());
        YYTextView r16 = new YYTextView(r15.getContext());
        r16.setTextColor(x0.b(com.live.party.R.color.common_text));
        r16.setTextSize(17.0f);
        r16.setTextAlignment(4);
        r16.setGravity(17);
        r16.setId(View.generateViewId());
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(-1, -2);
        r17.addRule(14);
        r17.addRule(3, r13.getId());
        r17.setMargins(0, w0.d(10.0f), 0, 0);
        r6.addView(r16, r17);
        YYButton r18 = new YYButton(r15.getContext());
        r18.setTextColor(x0.b(com.live.party.R.color.white));
        r18.setTextSize(16.0f);
        r18.setTextAlignment(4);
        r18.setGravity(17);
        r18.setBackground(x0.e(com.live.party.R.drawable.selector_yellow_corner_24));
        r18.setId(View.generateViewId());
        r18.setOnClickListener(new q(this));
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(w0.d(177.0f), w0.d(38.0f));
        r19.addRule(14);
        r19.addRule(3, r16.getId());
        r19.setMargins(0, w0.d(10.0f), 0, w0.d(30.0f));
        r6.addView(r18, r19);
        r15.setContentView(r4);
        r15.setCanceledOnTouchOutside(false);
        r15.setCancelable(false);
        DyResLoader r110 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r20 = com.yy.hiyo.channel.base.h.g;
        Intrinsics.checkNotNullExpressionValue(r20, "ludo_matching");
        r110.m(r11, r20, true);
        r16.setText(x0.k(com.live.party.R.string.title_match_players));
        r18.setText(x0.k(com.live.party.R.string.ok));
        this.b = r11;
        this.c = r5;
        this.d = r10;
        return;
    L9:
        r2 = null;
        goto L11
    }
}
