package com.duowan.hiyo.dress.innner.business.shopcart;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressTopToastLayout extends YYFrameLayout {

    @Nullable
    private AnimatorSet a;

    @Nullable
    private ObjectAnimator b;

    @Nullable
    private Runnable c;

    @NotNull
    private final t d;

    @Nullable
    private Function0<Unit> f;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ DressTopToastLayout a;

        a(DressTopToastLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DressTopToastLayout.jc(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.lySuccessToast");
            com.yy.weight.extensions.k.E(r3);
            Function0<Unit> r4 = this.a.getOnToastEnd();
            if (r4 == null) goto L6;
            r4.invoke();
            return;
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ DressTopToastLayout a;

        b(DressTopToastLayout r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(DressTopToastLayout r0) {
            b(r0);
        }

        private static final void b(DressTopToastLayout r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            DressTopToastLayout.gc(r1);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (DressTopToastLayout.hc(this.a) != null) goto L6;
            final DressTopToastLayout r4 = this.a;
            DressTopToastLayout.lc(r4, new g(r4));
            u.X(DressTopToastLayout.hc(this.a), 2000);
            return;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DressTopToastLayout.jc(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.lySuccessToast");
            com.yy.weight.extensions.k.Y(r3);
        }
    }

    @JvmOverloads
    public DressTopToastLayout(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t r7 = t.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Dre…TopToastBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = t.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ DressTopToastLayout(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void gc(DressTopToastLayout r0) {
        r0.mc();
    }

    public static final /* synthetic */ Runnable hc(DressTopToastLayout r0) {
        return r0.c;
    }

    public static final /* synthetic */ t jc(DressTopToastLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ void lc(DressTopToastLayout r0, Runnable r1) {
        r0.c = r1;
    }

    private final void mc() {
        if (this.b != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.d.b, View.ALPHA, new float[]{1.0f, 0.0f}).setDuration(500);
        this.b = r0;
        Intrinsics.e(r0);
        r0.addListener(new a(this));
        com.yy.base.ani.a.c(this.b, this.d.b, "");
    L5:
        ObjectAnimator r1 = this.b;
        Intrinsics.e(r1);
        if (r1.isStarted() == true) goto L12;
        Runnable r2 = this.c;
        if (r2 == null) goto L10;
        u.Y(r2);
        this.c = null;
    L10:
        ObjectAnimator r3 = this.b;
        Intrinsics.e(r3);
        r3.start();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnToastEnd() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void pc(boolean r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        this.d.d.setText(r9);
        YYImageView r10 = this.d.c;
        if (r8 == false) goto L5;
        int r11 = R.drawable.icon_toast_green;
    L6:
        r10.setImageResource(r11);
        if (this.a != null) goto L9;
        ObjectAnimator r12 = com.yy.base.ani.g.a(this.d.b, View.TRANSLATION_Y, new float[]{-w0.d(54.0f), 0.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r12, "ofFloat(\n               …       ).setDuration(500)");
        r12.addListener(new b(this));
        ObjectAnimator r13 = com.yy.base.ani.g.a(this.d.b, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r13, "ofFloat(viewBinding.lySu…        .setDuration(500)");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.a = r1;
        com.yy.base.ani.a.c(r1, this.d.b, "");
        AnimatorSet r2 = this.a;
        Intrinsics.e(r2);
        r2.playTogether(new Animator[]{r12, r13});
    L9:
        AnimatorSet r14 = this.a;
        Intrinsics.e(r14);
        if (r14.isStarted() == true) goto L12;
    L13:
        ObjectAnimator r15 = this.b;
        if (r15 == null) goto L16;
        Boolean r16 = Boolean.valueOf(r15.isStarted());
    L18:
        if (com.yy.appbase.extension.a.a(r16) == false) goto L22;
        ObjectAnimator r17 = this.b;
        if (r17 == null) goto L22;
        r17.end();
    L22:
        AnimatorSet r18 = this.a;
        Intrinsics.e(r18);
        r18.start();
        return;
    L16:
        r16 = null;
        goto L18
    L12:
        if (this.c == null) goto L13;
        return;
    L5:
        r11 = R.drawable.dress_toast_top_error_icon;
        goto L6
    }

    public final void setOnToastEnd(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }
}
