package com.yy.im.module.room.game;

import android.animation.ValueAnimator;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final c b = null;

    @Nullable
    private static ValueAnimator c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ View b;
        final /* synthetic */ View c;

        public a(String r1, View r2, View r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Intrinsics.c(e.a().a(), this.a) == true) goto L5;
            return;
        L5:
            if (h.C(e.a().a()) == false) goto L7;
            return;
        L7:
            if (e.a().b() == false) goto L37;
            ValueAnimator r0 = e.b();
            if (r0 == null) goto L12;
            Boolean r1 = Boolean.valueOf(r0.isRunning());
        L14:
            if (com.yy.appbase.extension.a.a(r1) == true) goto L38;
            this.b.setBackgroundResource(R.drawable.bg_im_game_frame);
            if (e.b() != null) goto L19;
            e.c(com.yy.base.ani.h.ofFloat(new float[]{1.0f, 1.1f, 1.0f}));
        L19:
            ValueAnimator r2 = e.b();
            if (r2 == null) goto L23;
            r2.setDuration(1500);
        L23:
            ValueAnimator r3 = e.b();
            if (r3 == null) goto L27;
            r3.setRepeatCount(-1);
        L27:
            ValueAnimator r4 = e.b();
            if (r4 == null) goto L30;
            r4.addUpdateListener(new b(this.c));
        L30:
            com.yy.base.ani.a.c(e.b(), this.c, "");
            ValueAnimator r5 = e.b();
            if (r5 == null) goto L36;
            r5.start();
            return;
        L36:
            return;
        L38:
            return;
        L12:
            r1 = null;
            goto L14
        }
    }

    static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ View a;

        b(View r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NotNull ValueAnimator r4) {
            Intrinsics.checkNotNullParameter(r4, "it");
            View r0 = this.a;
            Object r1 = r4.getAnimatedValue();
            Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Float");
            r0.setScaleX(((Float) r1).floatValue());
            View r2 = this.a;
            Object r5 = r4.getAnimatedValue();
            Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Float");
            r2.setScaleY(((Float) r5).floatValue());
        }
    }

    static {
        a = new e();
        b = ((com.yy.im.module.room.game.b) ServiceManagerProxy.getService(com.yy.im.module.room.game.b.class)).M().getEnterParams();
    }

    private e() {
    }

    public static final /* synthetic */ c a() {
        return b;
    }

    public static final /* synthetic */ ValueAnimator b() {
        return c;
    }

    public static final /* synthetic */ void c(ValueAnimator r0) {
        c = r0;
    }

    public final void d(@NotNull String r2, @NotNull View r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "frameView");
        Intrinsics.checkNotNullParameter(r4, "scaleView");
        u.X(new a(r2, r3, r4), 500);
    }

    public final void e(@NotNull String r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "frameView");
        c r0 = b;
        if (Intrinsics.c(r0.a(), r3) == false) goto L9;
        r0.c("");
        r0.d(false);
        r4.setBackgroundResource(0);
        ValueAnimator r5 = c;
        if (r5 == null) goto L7;
        r5.cancel();
    L7:
        c = null;
        return;
    }
}
