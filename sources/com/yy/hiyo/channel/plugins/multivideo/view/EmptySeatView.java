package com.yy.hiyo.channel.plugins.multivideo.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EmptySeatView extends YYConstraintLayout {

    @Nullable
    private a d;
    private boolean f;
    private boolean g;
    private boolean h;

    @Nullable
    private RecycleImageView i;

    @NotNull
    private final Function0<Unit> j;

    @NotNull
    private final Function0<Unit> k;
    private boolean l;

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.l m;

    public interface a {
        @NotNull
        String a();

        void b();

        void c();
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ EmptySeatView b;

        b(RecycleImageView r1, EmptySeatView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            RecycleImageView r4 = this.a;
            a r0 = EmptySeatView.Q3(this.b);
            if (r0 == null) goto L5;
            String r1 = r0.a();
        L6:
            com.yy.base.imageloader.g.R(r4, r1, R.drawable.icon_avatar_default_female);
            this.a.setAlpha(1.0f);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ EmptySeatView a;

        c(EmptySeatView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(Function0 r0) {
            b(r0);
        }

        private static final void b(Function0 r1) {
            Intrinsics.checkNotNullParameter(r1, "$tmp0");
            r1.invoke();
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            if (EmptySeatView.R3(this.a) == true) goto L6;
            final Function0 r5 = EmptySeatView.P3(this.a);
            com.yy.base.taskexecutor.u.X(new n(r5), 1500);
            return;
        }
    }

    public static final class d extends com.yy.appbase.callback.f {
        final /* synthetic */ EmptySeatView a;

        d(EmptySeatView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(EmptySeatView r0) {
            b(r0);
        }

        private static final void b(EmptySeatView r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.Y3();
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animation");
            if (EmptySeatView.R3(this.a) == true) goto L6;
            final EmptySeatView r5 = this.a;
            com.yy.base.taskexecutor.u.X(new o(r5), 1500);
            return;
        }
    }

    public EmptySeatView(@NotNull Context r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.j = new EmptySeatView$mInviteGuideSec1Run$1(this);
        this.k = new EmptySeatView$mInviteGuideSec2Run$1(this);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.l r8 = com.yy.hiyo.channel.plugins.multivideo.databinding.l.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…mptySeatBinding::inflate)");
        this.m = r8;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        this.g = r5;
        this.h = r6;
        r8.h.setOnClickListener(new g(this));
        r8.l.setOnClickListener(new h(this));
        r8.g.setOnClickListener(new i(this));
        r8.f.setOnClickListener(new j(this));
        r8.k.setOnClickListener(new k(this));
        r8.j.setOnClickListener(new l(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.multivideo.databinding.l.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void B3(EmptySeatView r0, View r1) {
        K3(r0, r1);
    }

    private static final void C3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void D3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void H3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void J3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void K3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void L3(EmptySeatView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    public static final /* synthetic */ void M3(EmptySeatView r0, RecycleImageView r1) {
        r0.T3(r1);
    }

    public static final /* synthetic */ void N3(EmptySeatView r0, RecycleImageView r1) {
        r0.V3(r1);
    }

    public static final /* synthetic */ RecycleImageView O3(EmptySeatView r0) {
        return r0.i;
    }

    public static final /* synthetic */ Function0 P3(EmptySeatView r0) {
        return r0.k;
    }

    public static final /* synthetic */ a Q3(EmptySeatView r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean R3(EmptySeatView r0) {
        return r0.l;
    }

    private final void S3(int r2, boolean r3, boolean r4, boolean r5, boolean r6) {
        if (r6 == true) goto L12;
        if (r5 == true) goto L10;
        if (this.h == true) goto L10;
        if (r3 == true) goto L12;
    L10:
        if (r2 != 2) goto L14;
        this.m.l.setEnabled(false);
    L13:
        this.m.m.setVisibility(8);
        this.m.k.setVisibility(8);
        this.m.j.setVisibility(8);
    L14:
        if (r5 == false) goto L16;
    L17:
        if (r3 == false) goto L21;
        com.yy.base.imageloader.g.P(this.m.g, R.drawable.icon_emptyview_invite);
        this.m.i.setText(x0.k(R.string.btn_empty_seat_invite));
        com.yy.base.imageloader.g.P(this.m.k, R.drawable.icon_emptyview_invite);
        this.m.m.setText(x0.k(R.string.btn_empty_seat_invite));
        return;
    L21:
        return;
    L16:
        if (this.h == true) goto L17;
        return;
    L12:
        this.m.h.setEnabled(false);
        this.m.l.setEnabled(false);
        this.m.i.setVisibility(8);
        this.m.g.setVisibility(8);
        this.m.f.setVisibility(8);
        goto L13
    }

    private final void T3(RecycleImageView r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        ObjectAnimator r3 = com.yy.base.ani.g.b(r11, "scaleX", new float[]{1.0f, 0.0f});
        r3.setInterpolator(new AnticipateInterpolator(3.0f));
        r3.setDuration(350);
        ObjectAnimator r5 = com.yy.base.ani.g.b(r11, "scaleY", new float[]{1.0f, 0.0f});
        r5.setInterpolator(new AnticipateInterpolator(3.0f));
        r5.setDuration(350);
        ObjectAnimator r8 = com.yy.base.ani.g.b(r11, "alpha", new float[]{1.0f, 0.0f});
        r8.setInterpolator(new AnticipateInterpolator());
        r8.setDuration(350);
        r8.addListener(new b(r11, this));
        ObjectAnimator r4 = com.yy.base.ani.g.b(r11, "scaleX", new float[]{0.0f, 1.0f});
        r4.setInterpolator(new OvershootInterpolator(3.0f));
        r4.setDuration(350);
        ObjectAnimator r12 = com.yy.base.ani.g.b(r11, "scaleY", new float[]{0.0f, 1.0f});
        r12.setInterpolator(new OvershootInterpolator(3.0f));
        r12.setDuration(350);
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.play(r3).with(r5).with(r8).before(r4).before(r12);
        r0.addListener(new c(this));
        r0.start();
    }

    private final void V3(RecycleImageView r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        ObjectAnimator r3 = com.yy.base.ani.g.b(r10, "scaleX", new float[]{1.0f, 0.0f});
        r3.setDuration(0);
        ObjectAnimator r7 = com.yy.base.ani.g.b(r10, "scaleY", new float[]{1.0f, 0.0f});
        r7.setDuration(0);
        r10.setImageResource(R.drawable.icon_emptyview_invite);
        ObjectAnimator r4 = com.yy.base.ani.g.b(r10, "scaleX", new float[]{0.0f, 1.0f});
        r4.setInterpolator(new OvershootInterpolator(3.0f));
        r4.setDuration(350);
        ObjectAnimator r5 = com.yy.base.ani.g.b(r10, "scaleY", new float[]{0.0f, 1.0f});
        r5.setInterpolator(new OvershootInterpolator(3.0f));
        r5.setDuration(350);
        ObjectAnimator r11 = com.yy.base.ani.g.b(r10, "alpha", new float[]{0.3f, 1.0f});
        r11.setInterpolator(new OvershootInterpolator());
        r11.setDuration(350);
        AnimatorSet r0 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.play(r3).with(r7).before(r4).before(r5).before(r11);
        r0.addListener(new d(this));
        r0.start();
    }

    private final void W3() {
        this.m.h.setEnabled(true);
        this.m.l.setEnabled(true);
        this.m.i.setVisibility(0);
        this.m.g.setVisibility(0);
        this.m.f.setVisibility(0);
        this.m.m.setVisibility(0);
        this.m.k.setVisibility(0);
        this.m.j.setVisibility(0);
        com.yy.base.imageloader.g.P(this.m.g, R.drawable.icon_emptyview_video);
        this.m.i.setText(x0.k(R.string.btn_empty_seat_click_join));
        com.yy.base.imageloader.g.P(this.m.k, R.drawable.icon_emptyview_video);
        this.m.m.setText(x0.k(R.string.btn_empty_seat_click_join));
        com.yy.hiyo.channel.plugins.multivideo.databinding.l r3 = this.m;
        com.yy.weight.press.c.e(new View[]{r3.f, r3.g, r3.j, r3.k});
    }

    private final void X3() {
        if (this.g == true) goto L7;
        if (this.h == true) goto L7;
    L11:
        a r0 = this.d;
        if (r0 == null) goto L17;
        r0.b();
        return;
    L17:
        return;
    L7:
        if (this.f == false) goto L11;
        a r1 = this.d;
        if (r1 == null) goto L15;
        r1.c();
        return;
    }

    private static final void a4(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void d4(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void e4(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static /* synthetic */ void r3(EmptySeatView r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void s3(Function0 r0) {
        e4(r0);
    }

    public static /* synthetic */ void t3(Function0 r0) {
        a4(r0);
    }

    public static /* synthetic */ void u3(Function0 r0) {
        d4(r0);
    }

    public static /* synthetic */ void v3(EmptySeatView r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void w3(EmptySeatView r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void y3(EmptySeatView r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void z3(EmptySeatView r0, View r1) {
        C3(r0, r1);
    }

    public final void Y3() {
        if (this.m.h.getVisibility() != 0) goto L7;
        CircleImageView r0 = this.m.g;
    L5:
        this.i = r0;
    L10:
        if (this.i != null) goto L12;
        return;
    L12:
        if (this.l == true) goto L16;
        final Function0<Unit> r1 = this.j;
        com.yy.base.taskexecutor.u.W(new m(r1));
        return;
    L16:
        return;
    L7:
        if (this.m.l.getVisibility() != 0) goto L10;
        r0 = this.m.k;
        goto L5
    }

    public final void c4() {
        this.l = true;
        final Function0<Unit> r0 = this.j;
        com.yy.base.taskexecutor.u.Y(new e(r0));
        final Function0<Unit> r1 = this.k;
        com.yy.base.taskexecutor.u.Y(new f(r1));
    }

    public final void destroy() {
        this.d = null;
    }

    public final void f4(@NotNull List<com.yy.hiyo.voice.base.bean.i> r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r12, "layoutInfo");
        this.f = false;
        Iterator<com.yy.hiyo.voice.base.bean.i> r14 = r12.iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r14.hasNext() == false) goto L17;
        com.yy.hiyo.voice.base.bean.i r3 = r14.next();
        if (r3.b() != 1) goto L8;
    L9:
        r2 = r2 + 1;
    L11:
        if (r3.d() == 0) goto L14;
        r1 = r1 + 1;
    L14:
        if (r3.d() != com.yy.appbase.account.b.n()) goto L4;
        this.f = true;
        goto L4
    L8:
        if (r3.b() != 3) goto L11;
    L17:
        if (r1 < 6) goto L19;
        boolean r10 = true;
    L20:
        YYConstraintLayout r4 = this.m.h;
        if (r2 == 0) goto L26;
        r4.setVisibility(8);
        YYConstraintLayout r5 = this.m.l;
        if (r2 == 1) goto L25;
        r5.setVisibility(8);
        this.m.n.setVisibility(0);
        this.m.b.setVisibility(0);
    L28:
        int r6 = 2 - Math.min(r2, 2);
        W3();
        S3(r6, this.f, r13, this.g, r10);
        return;
    L25:
        r5.setVisibility(0);
        this.m.n.setVisibility(0);
    L27:
        this.m.b.setVisibility(8);
        goto L28
    L26:
        r4.setVisibility(0);
        this.m.l.setVisibility(0);
        this.m.n.setVisibility(8);
        goto L27
    L19:
        r10 = false;
        goto L20
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnEmptySeatViewListener(@Nullable a r1) {
        this.d = r1;
    }
}
