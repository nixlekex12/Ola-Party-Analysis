package com.yy.hiyo.growth.panel;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends YYLinearLayout {

    @NotNull
    private final YYTextView a;

    @NotNull
    private final CircleImageView b;

    @Nullable
    private Animator c;

    @Nullable
    private Animator d;

    /* JADX INFO: renamed from: com.yy.hiyo.growth.panel.a$a, reason: collision with other inner class name */
    public static final class C1940a implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        C1940a(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.s(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.s(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    private final void r() {
        Animator r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        Animator r1 = this.c;
        if (r1 == null) goto L8;
        r1.cancel();
    L8:
        ObjectAnimator r2 = g.b(this, "alpha", new float[]{1.0f, 0.0f});
        r2.addListener(new C1940a(this));
        r2.setDuration(500);
        r2.start();
        this.d = r2;
    }

    public static /* synthetic */ void u(a r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.s(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        Animator r1 = this.d;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }

    public final void s(boolean r3) {
        if (r3 == false) goto L13;
        Animator r4 = this.d;
        boolean r0 = true;
        if (r4 != null) goto L6;
    L8:
        r0 = false;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        r();
        return;
    L6:
        if (r4.isStarted() != true) goto L8;
    L13:
        if ((getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r5 = getParent();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r5).removeView(this);
        return;
    }

    public final void setAvatar(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        com.yy.base.imageloader.g.R(this.b, r3 + x1.q(22, 22), R.drawable.icon_default_photo);
    }

    public final void setPanelClickListener(@Nullable View.OnClickListener r2) {
        this.a.setOnClickListener(r2);
    }
}
