package com.yy.hiyo.newhome.homgdialog.activity;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.entry.IconEntry;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    public static final C2191a g = null;

    @NotNull
    private final com.yy.hiyo.newhome.databinding.a d;
    private boolean f;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.activity.a$a, reason: collision with other inner class name */
    public static final class C2191a {
        private C2191a() {
        }

        public /* synthetic */ C2191a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ a a;
        final /* synthetic */ View b;

        b(a r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            super.onAnimationEnd(r4);
            m.l("HomeActEntryView", "startHideAnim end", new Object[0]);
            a.r3(this.a, false);
            k.E(this.b);
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ a a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;

        c(a r1, View r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.t3(this.b, this.c + 1);
        }
    }

    public static final class d extends com.yy.appbase.callback.f {
        final /* synthetic */ a a;
        final /* synthetic */ View b;

        d(a r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.t3(this.b, 0);
        }
    }

    static {
        g = new C2191a(null);
    }

    public a(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.newhome.databinding.a r7 = com.yy.hiyo.newhome.databinding.a.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ntryViewBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.newhome.databinding.a.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ void r3(a r0, boolean r1) {
        r0.f = r1;
    }

    private final void s3(View r7) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{1.0f, 1.2f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(r7, "alpha", new float[]{1.0f, 0.0f});
        r2.play(r3).with(r1).with(r4);
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new b(this, r7));
        r0.start();
    }

    private final void u3(View r7) {
        if (this.f == false) goto L6;
        m.l("HomeActEntryView", "startShowAnim isAnim " + this.f, new Object[0]);
        return;
    L6:
        this.f = true;
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r7, "");
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, r7, "");
        r2.setDuration(400);
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r3 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{0.0f, 1.2f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{0.0f, 1.2f, 1.0f});
        r2.play(r3).with(r1).with(com.yy.base.ani.g.b(r7, "alpha", new float[]{0.0f, 1.0f}));
        Intrinsics.e(r0);
        r0.play(r2);
        r0.addListener(new d(this, r7));
        r0.start();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull IconEntry r6) {
        Intrinsics.checkNotNullParameter(r6, "homeIcon");
        float r2 = 30;
        com.yy.base.imageloader.g.C(this.d.b, r6.multi_icon, w0.d(r2), w0.d(r2));
        if (CommonExtensionsKt.k(r6.icon) == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(com.yy.appbase.account.a.a().getString("key_home_last_click_icon", ""), r6.icon) == true) goto L9;
        com.yy.base.imageloader.g.C(this.d.c, r6.icon, w0.d(r2), w0.d(r2));
        RecycleImageView r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.newActIcon");
        k.Y(r7);
        RecycleImageView r8 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.newActIcon");
        u3(r8);
        return;
    }

    public final void t3(@NotNull View r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        if (r6 < 4) goto L6;
        s3(r5);
        return;
    L6:
        m.l("HomeActEntryView", "startRepeatScaleAnim repeatCount " + r6, new Object[0]);
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, r5, "");
        r0.setDuration(400);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r2 = com.yy.base.ani.g.b(r5, "scaleX", new float[]{1.0f, 1.2f, 1.0f});
        r0.play(r2).with(com.yy.base.ani.g.b(r5, "scaleY", new float[]{1.0f, 1.2f, 1.0f}));
        r0.addListener(new c(this, r5, r6));
        r0.setStartDelay(1600);
        r0.start();
    }
}
