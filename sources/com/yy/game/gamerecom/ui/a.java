package com.yy.game.gamerecom.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final C0959a a = null;

    /* JADX INFO: renamed from: com.yy.game.gamerecom.ui.a$a, reason: collision with other inner class name */
    public static final class C0959a {
        private C0959a() {
        }

        public /* synthetic */ C0959a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable View r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            ObjectAnimator r0 = g.b(r6, View.SCALE_X.getName(), new float[]{1.0f, 0.9f, 1.0f});
            ObjectAnimator r1 = g.b(r6, View.SCALE_Y.getName(), new float[]{1.0f, 0.9f, 1.0f});
            r0.setRepeatCount(-1);
            r1.setRepeatCount(-1);
            AnimatorSet r2 = f.a();
            com.yy.base.ani.a.c(r2, r6, "");
            r2.setDuration(1000);
            r2.playTogether(new Animator[]{r0, r1});
            r2.start();
        }

        @Nullable
        public final AnimatorSet b(@Nullable View r12) {
            if (r12 != null) goto L5;
            return null;
        L5:
            ObjectAnimator r0 = g.a(r12, View.SCALE_X, new float[]{1.0f, 0.95f});
            ObjectAnimator r2 = g.a(r12, View.SCALE_Y, new float[]{1.0f, 0.95f});
            AnimatorSet r3 = f.a();
            r3.setDuration(400);
            r3.playTogether(new Animator[]{r0, r2});
            com.yy.base.ani.a.c(r3, r12, "");
            ObjectAnimator r4 = g.a(r12, View.SCALE_X, new float[]{0.95f, 1.0f});
            ObjectAnimator r6 = g.a(r12, View.SCALE_Y, new float[]{0.95f, 1.0f});
            AnimatorSet r7 = f.a();
            r7.setDuration(700);
            r7.playTogether(new Animator[]{r4, r6});
            com.yy.base.ani.a.c(r7, r12, "");
            ObjectAnimator r5 = g.a(r12, View.SCALE_X, new float[]{1.0f, 1.0f});
            ObjectAnimator r8 = g.a(r12, View.SCALE_Y, new float[]{1.0f, 1.0f});
            AnimatorSet r9 = f.a();
            r9.setDuration(1000);
            r9.playTogether(new Animator[]{r5, r8});
            com.yy.base.ani.a.c(r9, r12, "");
            AnimatorSet r10 = f.a();
            r10.playSequentially(new Animator[]{r3, r7, r9});
            com.yy.base.ani.a.c(r10, r12, "");
            return r10;
        }
    }

    static {
        a = new C0959a(null);
    }
}
