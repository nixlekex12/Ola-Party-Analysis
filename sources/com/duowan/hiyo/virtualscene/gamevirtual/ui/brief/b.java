package com.duowan.hiyo.virtualscene.gamevirtual.ui.brief;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.AnticipateInterpolator;
import com.live.party.R;
import com.yy.appbase.callback.f;
import com.yy.appbase.unifyconfig.config.pc;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final List<String> a;
    private int b;

    @Nullable
    private YYTextView c;
    private boolean d;

    @NotNull
    private final Runnable e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.ui.brief.b$b, reason: collision with other inner class name */
    public static final class C0295b extends f {
        final /* synthetic */ b a;

        C0295b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            b r4 = this.a;
            b.g(r4, b.b(r4) + 1);
            if (b.b(this.a) < b.c(this.a).size()) goto L5;
            b.g(this.a, 0);
        L5:
            YYTextView r5 = b.d(this.a);
            if (r5 == null) goto L10;
            r5.setText((CharSequence) b.c(this.a).get(b.b(this.a)));
            return;
        }
    }

    public static final class c extends f {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (b.e(this.a) == true) goto L6;
            u.X(b.f(this.a), 4000);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public b() {
        this.a = new ArrayList();
        this.e = new com.duowan.hiyo.virtualscene.gamevirtual.ui.brief.a(this);
    }

    public static /* synthetic */ void a(b r0) {
        l(r0);
    }

    public static final /* synthetic */ int b(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ List c(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ YYTextView d(b r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean e(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ Runnable f(b r0) {
        return r0.e;
    }

    public static final /* synthetic */ void g(b r0, int r1) {
        r0.b = r1;
    }

    private final void j() {
        YYTextView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        ObjectAnimator r1 = g.b(r0, "alpha", new float[]{1.0f, 0.0f});
        r1.setInterpolator(new AnticipateInterpolator());
        r1.setDuration(300);
        r1.addListener(new C0295b(this));
        ObjectAnimator r2 = g.b(this.c, "alpha", new float[]{0.0f, 1.0f});
        r2.setInterpolator(new AnticipateInterpolator());
        r2.setDuration(300);
        AnimatorSet r3 = com.yy.base.ani.f.a();
        r3.play(r2).after(r1);
        r3.addListener(new c(this));
        r3.start();
    }

    private static final void l(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
    }

    public final void h() {
        m.l("GameBriefManager", "destroyBriefAni", new Object[0]);
        this.d = true;
        u.Z(this.e);
        YYTextView r0 = this.c;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public final void i(@NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gameInfo");
        m.l("GameBriefManager", "getBriefList", new Object[0]);
        this.a.clear();
        List<String> r0 = this.a;
        pc.a r1 = pc.b;
        String r2 = r5.gid;
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.gid");
        String r6 = r5.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r6, "gameInfo.modulerVer");
        r0.addAll(r1.a(r2, r6));
        Iterator<T> r7 = this.a.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        String r3 = (String) r7.next();
        goto L4
    }

    public final void k(@Nullable YYTextView r5) {
        m.l("GameBriefManager", "initBriefView", new Object[0]);
        this.c = r5;
        if (r5 == null) goto L6;
        r5.setAlpha(1.0f);
    L6:
        if (r5 == null) goto L10;
        r5.setVisibility(0);
    L10:
        if (this.a.isEmpty() == false) goto L15;
        if (r5 == null) goto L20;
        r5.setText(x0.k(R.string.tips_default_game_brief));
        return;
    L20:
        return;
    L15:
        if (r5 == null) goto L18;
        r5.setText(this.a.get(this.b));
    L18:
        u.X(this.e, 4000);
    }
}
