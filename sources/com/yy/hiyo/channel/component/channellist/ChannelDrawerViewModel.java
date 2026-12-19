package com.yy.hiyo.channel.component.channellist;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelDrawerViewModel extends BasePresenter<ChannelDrawerContext> implements com.yy.hiyo.channel.cbase.widget.d, g {

    @NotNull
    public static final a n = null;

    @SuppressLint({"StaticFieldLeak"})
    private DrawerContext a;

    @SuppressLint({"StaticFieldLeak"})
    private DrawerLayout b;
    private boolean c;
    private boolean d;

    @NotNull
    private final Set<com.yy.base.callback.a<Integer>> f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> g;

    @Nullable
    private com.yy.hiyo.channel.component.channellist.template.manager.a h;
    private final int i;
    private final int j;

    @Nullable
    private ValueAnimator k;

    @Nullable
    private com.yy.hiyo.highlight.a l;

    @NotNull
    private final j m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ Ref$LongRef a;
        final /* synthetic */ Ref$ObjectRef<MotionEvent> b;
        final /* synthetic */ float c;
        final /* synthetic */ int d;
        final /* synthetic */ ChannelDrawerViewModel f;

        b(Ref$LongRef r1, Ref$ObjectRef<MotionEvent> r2, float r3, int r4, ChannelDrawerViewModel r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.MotionEvent] */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r10) {
            Intrinsics.checkNotNullParameter(r10, "p0");
            this.a.element = SystemClock.uptimeMillis();
            Ref$ObjectRef<MotionEvent> r11 = this.b;
            long r3 = this.a.element;
            r11.element = MotionEvent.obtain(r3, r3, 1, this.c, this.d, 0);
            DrawerLayout r12 = ChannelDrawerViewModel.cf(this.f);
            if (r12 != null) goto L5;
            Intrinsics.x("mDrawerLayout");
            r12 = null;
        L5:
            r12.onTouchEvent(this.b.element);
            this.b.element.recycle();
            com.yy.hiyo.highlight.a r13 = ChannelDrawerViewModel.ef(this.f);
            if (r13 == null) goto L8;
            r13.a();
        L8:
            ChannelDrawerViewModel.gf(this.f, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }
    }

    static {
        n = new a(null);
    }

    public ChannelDrawerViewModel() {
        this.c = true;
        this.f = new LinkedHashSet();
        this.g = new com.yy.appbase.safelivedata.a();
        this.i = w0.d(40.0f);
        this.j = w0.d(30.0f);
        this.m = k.b(new ChannelDrawerViewModel$drawerListener$2(this));
    }

    public static /* synthetic */ void Xe(Ref$LongRef r0, Ref$ObjectRef r1, float r2, int r3, ChannelDrawerViewModel r4, ValueAnimator r5) {
        qf(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void Ye(ChannelDrawerViewModel r0, int r1) {
        r0.m752if(r1);
    }

    public static final /* synthetic */ boolean Ze(ChannelDrawerViewModel r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean af(ChannelDrawerViewModel r0) {
        return r0.d;
    }

    public static final /* synthetic */ DrawerContext bf(ChannelDrawerViewModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ DrawerLayout cf(ChannelDrawerViewModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.channellist.template.manager.a df(ChannelDrawerViewModel r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.highlight.a ef(ChannelDrawerViewModel r0) {
        return r0.l;
    }

    public static final /* synthetic */ void ff(ChannelDrawerViewModel r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void gf(ChannelDrawerViewModel r0, com.yy.hiyo.highlight.a r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void hf(ChannelDrawerViewModel r0) {
        r0.pf();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m752if(int r4) {
        Iterator<T> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.base.callback.a) r0.next()).onResponse(Integer.valueOf(r4));
        goto L4
    L6:
        jf().q(Integer.valueOf(r4));
    }

    private final ChannelDrawerViewModel$drawerListener$2.a kf() {
        return (ChannelDrawerViewModel$drawerListener$2.a) this.m.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.view.MotionEvent] */
    private final void pf() {
        final float r0 = a1.f().m();
        final int r10 = a1.f().e() / 2;
        final Ref$LongRef r11 = new Ref$LongRef();
        r11.element = SystemClock.uptimeMillis();
        final Ref$ObjectRef r12 = new Ref$ObjectRef();
        long r3 = r11.element;
        r12.element = MotionEvent.obtain(r3, r3, 0, r0, r10, 0);
        DrawerLayout r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r1 = null;
    L5:
        r1.onTouchEvent((MotionEvent) r12.element);
        ((MotionEvent) r12.element).recycle();
        int r4 = this.i;
        int r2 = this.j;
        ValueAnimator r8 = ValueAnimator.ofInt(new int[]{0, r4, r2, r4, r2, r4, r2});
        r8.removeAllUpdateListeners();
        r8.setInterpolator(new LinearInterpolator());
        r8.addUpdateListener(new f(r11, r12, r0, r10, this));
        r8.setDuration(3000);
        r8.setRepeatCount(0);
        r8.addListener(new b(r11, r12, r0, r10, this));
        r8.start();
        this.k = r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, android.view.MotionEvent] */
    private static final void qf(Ref$LongRef r8, Ref$ObjectRef r9, float r10, int r11, ChannelDrawerViewModel r12, ValueAnimator r13) {
        Intrinsics.checkNotNullParameter(r8, "$time");
        Intrinsics.checkNotNullParameter(r9, "$event");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r13, "anim");
        Object r14 = r13.getAnimatedValue();
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.Int");
        int r15 = ((Integer) r14).intValue();
        long r2 = SystemClock.uptimeMillis();
        r8.element = r2;
        r9.element = MotionEvent.obtain(r2, r2, 2, r10 - r15, r11, 0);
        DrawerLayout r16 = r12.b;
        if (r16 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r16 = null;
    L5:
        r16.onTouchEvent((MotionEvent) r9.element);
        ((MotionEvent) r9.element).recycle();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Jb() {
        DrawerLayout r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r0 = null;
    L5:
        r0.setDrawerLockMode(1);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public /* bridge */ /* synthetic */ LiveData P2() {
        return jf();
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Te(@NotNull com.yy.base.callback.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void W1(@NotNull com.yy.base.callback.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void Z3() {
        DrawerLayout r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r0 = null;
    L5:
        r0.setDrawerLockMode(0);
    }

    @Override // com.yy.hiyo.channel.component.channellist.g
    public void db() {
        j5(false);
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void j5(boolean r5) {
        DrawerLayout r0 = this.b;
        DrawerLayout r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mDrawerLayout");
        r0 = null;
    L6:
        if (r0.isDrawerOpen(8388613) == false) goto L13;
        DrawerLayout r2 = this.b;
        if (r2 != null) goto L10;
        Intrinsics.x("mDrawerLayout");
    L11:
        r1.closeDrawer(8388613, r5);
        return;
    L10:
        r1 = r2;
        goto L11
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> jf() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.channellist.g
    public void ka(int r2) {
        DrawerLayout r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r0 = null;
    L5:
        r0.closeDrawer(r2);
    }

    public void lf(@NotNull ChannelDrawerContext r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.onInit(r5);
        String r1 = r5.g().e();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel.channelId");
        Context r2 = r5.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        DrawerContext r0 = new DrawerContext(r1, (FragmentActivity) r2);
        this.a = r0;
        r5.o(r0);
        com.yy.hiyo.channel.component.channellist.template.manager.a r3 = new com.yy.hiyo.channel.component.channellist.template.manager.a(r5);
        this.h = r3;
        r3.g(this);
    }

    public final void mf(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        com.yy.hiyo.channel.component.channellist.template.manager.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    public final void nf(@NotNull DrawerLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "drawerLayout");
        this.b = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r2 = null;
    L5:
        r2.addDrawerListener(kf());
        if (getMvpContext().l() == false) goto L9;
        Jb();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        DrawerContext r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("innerViewLifeCycle");
        r0 = null;
    L5:
        r0.onDestroy();
        DrawerLayout r1 = this.b;
        if (r1 != null) goto L8;
        Intrinsics.x("mDrawerLayout");
        r1 = null;
    L8:
        r1.removeDrawerListener(kf());
        com.yy.hiyo.channel.component.channellist.template.manager.a r2 = this.h;
        if (r2 == null) goto L11;
        r2.b();
    L11:
        com.yy.hiyo.highlight.a r3 = this.l;
        if (r3 == null) goto L14;
        r3.a();
    L14:
        this.l = null;
    }

    public final void onDrawerOpen() {
        com.yy.hiyo.channel.component.channellist.template.manager.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        lf((ChannelDrawerContext) r1);
    }

    public final void t0() {
        Integer r0 = jf().f();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.intValue() != 1) goto L11;
        com.yy.hiyo.channel.component.channellist.template.manager.a r1 = this.h;
        if (r1 == null) goto L12;
        r1.e();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.widget.d
    public void z7(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "bannerIds");
        DrawerLayout r0 = this.b;
        DrawerLayout r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("mDrawerLayout");
        r0 = null;
    L6:
        if (r0.isDrawerOpen(8388613) == false) goto L9;
        return;
    L9:
        if (r6.length() <= 0) goto L11;
        boolean r2 = true;
    L12:
        this.d = r2;
        DrawerLayout r3 = this.b;
        if (r3 != null) goto L15;
        Intrinsics.x("mDrawerLayout");
    L16:
        r1.openDrawer(8388613);
        this.c = false;
        com.yy.hiyo.channel.component.channellist.template.manager.a r4 = this.h;
        if (r4 == null) goto L20;
        r4.h(r6);
        return;
    L20:
        return;
    L15:
        r1 = r3;
        goto L16
    L11:
        r2 = false;
        goto L12
    }
}
