package com.yy.game.gamerecom.ui.v2.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> extends BaseItemBinder.ViewHolder<T> {

    @Nullable
    private AnimatorSet b;

    @NotNull
    private final C0963a c;

    /* JADX INFO: renamed from: com.yy.game.gamerecom.ui.v2.viewholder.a$a, reason: collision with other inner class name */
    public static final class C0963a extends AnimatorListenerAdapter {
        final /* synthetic */ a<T> a;

        C0963a(a<T> r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            AnimatorSet r3 = this.a.s();
            if (r3 == null) goto L6;
            r3.start();
            return;
        }
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.c = new C0963a(this);
    }

    public static /* synthetic */ void v(a r1, boolean r2, boolean r3, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 1) == 0) goto L7;
        r2 = false;
    L7:
        if ((r4 & 2) == 0) goto L9;
        r3 = false;
    L9:
        r1.u(r2, r3);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStart");
    }

    @Nullable
    protected final AnimatorSet s() {
        return this.b;
    }

    public void t() {
        w();
    }

    public final void u(boolean r2, boolean r3) {
        if (r2 == false) goto L9;
        AnimatorSet r4 = com.yy.game.gamerecom.ui.a.a.b(this.itemView);
        this.b = r4;
        if (r4 == null) goto L6;
        r4.addListener(this.c);
    L6:
        AnimatorSet r5 = this.b;
        if (r5 == null) goto L9;
        r5.start();
    L9:
        if (r3 == false) goto L12;
        com.yy.weight.press.a.a(this.itemView);
        return;
    }

    protected final void w() {
        com.yy.weight.press.a.c(this.itemView);
        AnimatorSet r0 = this.b;
        if (r0 == null) goto L5;
        r0.removeListener(this.c);
    L5:
        AnimatorSet r1 = this.b;
        if (r1 == null) goto L8;
        r1.cancel();
    L8:
        this.b = null;
    }
}
