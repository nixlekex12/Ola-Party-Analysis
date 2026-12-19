package com.yy.game.gamemodule.pkgame.tools.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.game.databinding.a0;
import com.yy.game.gamemodule.pkgame.tools.Location;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolAnimView extends FrameLayout {

    @NotNull
    private final a0 a;

    @NotNull
    private Function0<Unit> b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function0 a;

        public a(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkGameToolAnimView a;

        public b(PkGameToolAnimView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PkGameToolAnimView.c(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ PkGameToolAnimView a;

        c(PkGameToolAnimView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void k(com.yy.hiyo.video.base.player.b r0, PkGameToolAnimView r1) {
            l(r0, r1);
        }

        private static final void l(com.yy.hiyo.video.base.player.b r3, PkGameToolAnimView r4) {
            Intrinsics.checkNotNullParameter(r3, "$player");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            m.l("PkGameToolAnimView", "onPlayComplete onEnd", new Object[0]);
            r3.destroy();
            if (r4.getParent() != null) goto L5;
        L13:
            r4.getOnEnd().invoke();
            return;
        L5:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r5 = r4.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull final com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            super.c(r4);
            m.l("PkGameToolAnimView", "onPlayComplete", new Object[0]);
            e3 r0 = ViewCompat.e(PkGameToolAnimView.d(this.a).b()).b(0.0f);
            final PkGameToolAnimView r1 = this.a;
            r0.r(new d(r4, r1)).o();
        }
    }

    @JvmOverloads
    public PkGameToolAnimView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        a0 r7 = a0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Pkg…ToolAnimBinding::inflate)");
        this.a = r7;
        this.b = PkGameToolAnimView$onEnd$1.INSTANCE;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = a0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PkGameToolAnimView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(PkGameToolAnimView r0, RecycleImageView r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(RecycleImageView r0, float r1, PkGameToolAnimView r2) {
        f(r0, r1, r2);
    }

    public static final /* synthetic */ void c(PkGameToolAnimView r0) {
        r0.e();
    }

    public static final /* synthetic */ a0 d(PkGameToolAnimView r0) {
        return r0.a;
    }

    private final void e() {
        float r0 = 20;
        final float r1 = w0.d(r0);
        final RecycleImageView r2 = new RecycleImageView(getContext());
        r2.setAlpha(0.2f);
        r2.setTranslationY(r1);
        r2.setLayoutParams(new LinearLayout.LayoutParams(w0.d(23), w0.d(r0)));
        com.yy.weight.extensions.k.r(r2, R.drawable.pkgame_tool_add_one);
        this.a.c.addView(r2);
        ViewCompat.e(r2).b(1.0f).q(0.0f).r(new com.yy.game.gamemodule.pkgame.tools.ui.b(r2, r1, this)).o();
    }

    private static final void f(final RecycleImageView r2, float r3, final PkGameToolAnimView r4) {
        Intrinsics.checkNotNullParameter(r2, "$countView");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ViewCompat.e(r2).b(0.0f).q(-r3).r(new com.yy.game.gamemodule.pkgame.tools.ui.c(r4, r2)).m(1500).o();
    }

    private static final void g(PkGameToolAnimView r1, RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$countView");
        r1.a.c.removeView(r2);
    }

    private final void i(com.yy.game.gamemodule.pkgame.tools.g r4, String r5, Location r6) {
        m.l("PkGameToolAnimView", "startFirstAnim item:" + r4 + ", position:" + r6, new Object[0]);
        j(r6);
        FrameLayout r7 = this.a.b;
        ViewGroup.LayoutParams r1 = r7.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r2).width = w0.d(r6.getWidth());
        ((ViewGroup.MarginLayoutParams) r2).height = w0.d(r6.getHeight());
        r7.setLayoutParams(r2);
        AlphaVideoPlayer r8 = new AlphaVideoPlayer(null, 1, null);
        r8.O(true);
        r8.P(true);
        FrameLayout r9 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r9, "bind.animContainer");
        r8.G(r9, r5, false, new c(this));
    }

    private final void j(Location r10) {
        m.l("PkGameToolAnimView", "updateAnimLocation " + r10, new Object[0]);
        int r0 = Math.min(w0.i(), w0.f());
        if (r10.getNeedsRTL() == false) goto L5;
        int r1 = r0 - w0.d(r10.getCenterX());
    L7:
        if (e0.i() == false) goto L9;
        r1 = r0 - r1;
    L9:
        androidx.constraintlayout.widget.b r8 = new androidx.constraintlayout.widget.b();
        r8.l(this.a.b());
        r8.o(R.id.centerOfAnim, 6, 0, 6, r1);
        r8.o(R.id.centerOfAnim, 3, 0, 3, w0.d(r10.getCenterY()));
        r8.r(R.id.animContainer, w0.d(r10.getWidth()));
        r8.q(R.id.animContainer, w0.d(r10.getHeight()));
        r8.d(this.a.b());
        return;
    L5:
        r1 = w0.d(r10.getCenterX());
        goto L7
    }

    @NotNull
    public final Function0<Unit> getOnEnd() {
        return this.b;
    }

    public final void h(@NotNull com.yy.game.gamemodule.pkgame.tools.g r5, @NotNull String r6, @NotNull Location r7) {
        Intrinsics.checkNotNullParameter(r5, "item");
        Intrinsics.checkNotNullParameter(r6, "animUrl");
        Intrinsics.checkNotNullParameter(r7, "location");
        m.l("PkGameToolAnimView", "playAnim " + r5 + ", " + r7 + ", animUrl:" + r6, new Object[0]);
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L20;
        m.d("PkGameToolAnimView", "playAnim animUrl is empty, " + r5, new Object[0]);
        if (getParent() != null) goto L10;
    L18:
        u.X(new a(this.b), 0);
        return;
    L10:
        if ((getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r8 = getParent();     // Catch: Exception -> L13
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r8).removeView(this);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L20:
        i(r5, r6, r7);
        if (r5.k() != GamePropType.EGPT_GIFT) goto L26;
        u.X(new b(this), 500);
        return;
    L26:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void setOnEnd(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
