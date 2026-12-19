package com.yy.hiyo.bbs.bussiness.musiclist.ui;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.databinding.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class KtvMusicBarrageShowView extends YYFrameLayout {

    @NotNull
    private List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> a;

    @NotNull
    private List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> b;

    @NotNull
    private List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> c;
    private float d;
    private int f;
    private int g;

    @Nullable
    private x0 h;

    @NotNull
    private final LinkedList<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> i;
    private int j;

    @NotNull
    private final ArrayList<com.yy.hiyo.bbs.bussiness.musiclist.ui.b> k;

    @NotNull
    private final a l;
    private boolean m;

    @Nullable
    private Random n;

    @Nullable
    private b o;

    public final class a extends Handler {
        final /* synthetic */ KtvMusicBarrageShowView a;

        public a(KtvMusicBarrageShowView r1) {
            this.a = r1;
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            Object r5 = r4.obj;
            if ((r5 instanceof com.yy.hiyo.bbs.bussiness.musiclist.ui.a) == true) goto L5;
            return;
        L5:
            Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.musiclist.ui.KtvMusicBarrageItem");
            com.yy.hiyo.bbs.bussiness.musiclist.ui.a r6 = (com.yy.hiyo.bbs.bussiness.musiclist.ui.a) r5;
            FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
            if (e0.f() == false) goto L8;
            r0.gravity = 53;
            r0.rightMargin = -r6.f();
        L9:
            r0.topMargin = r6.b().b();
            View r1 = r6.e();
            if (r1 == null) goto L13;
            r1.setVisibility(0);
        L13:
            this.a.addView(r6.e(), r0);
            ObjectAnimator r2 = KtvMusicBarrageShowView.hc(this.a, r6, r6.e());
            r6.g(r2);
            r2.start();
            this.a.getBarrageWaittingList().remove(r6);
            this.a.getBarrageRunningList().add(r6);
            return;
        L8:
            r0.gravity = 51;
            r0.leftMargin = -r6.f();
            goto L9
        }
    }

    public interface b {
        void ts(@NotNull com.yy.hiyo.bbs.bussiness.musiclist.data.a r1);
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ KtvMusicBarrageShowView a;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.musiclist.ui.a b;

        c(KtvMusicBarrageShowView r1, com.yy.hiyo.bbs.bussiness.musiclist.ui.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(KtvMusicBarrageShowView r0, com.yy.hiyo.bbs.bussiness.musiclist.ui.a r1) {
            b(r0, r1);
        }

        private static final void b(KtvMusicBarrageShowView r1, com.yy.hiyo.bbs.bussiness.musiclist.ui.a r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$barrageItem");
            KtvMusicBarrageShowView.jc(r1, r2);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            final KtvMusicBarrageShowView r4 = this.a;
            final com.yy.hiyo.bbs.bussiness.musiclist.ui.a r0 = this.b;
            u.W(new d(r4, r0));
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

    public KtvMusicBarrageShowView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
        Bc();
    }

    public KtvMusicBarrageShowView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = 0.3f;
        this.f = w0.d(10.0f);
        this.g = w0.d(25.0f);
        this.i = new LinkedList();
        this.j = 2;
        this.k = new ArrayList();
        this.l = new a(this);
        Bc();
    }

    private final com.yy.hiyo.bbs.bussiness.musiclist.ui.a Cc(com.yy.hiyo.bbs.bussiness.musiclist.data.a r2) {
        com.yy.hiyo.bbs.bussiness.musiclist.ui.a r0 = this.i.poll();
        if (r0 != null) goto L5;
        r0 = uc();
    L5:
        mc(r0, r2);
        return r0;
    }

    private final int Ec() {
        if (this.n != null) goto L5;
        this.n = new Random();
    L5:
        Random r0 = this.n;
        Intrinsics.e(r0);
        return r0.nextInt(this.j);
    }

    private final void Fc(com.yy.hiyo.bbs.bussiness.musiclist.ui.a r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a() == null) goto L7;
        ObjectAnimator r0 = r3.a();
        Intrinsics.e(r0);
        r0.cancel();
        r3.g(null);
    L7:
        View r1 = r3.e();
        if (r1 == null) goto L11;
        r1.setVisibility(4);
    L11:
        removeView(r3.e());
        this.a.remove(r3);
        this.i.offer(r3);
    }

    public static /* synthetic */ void gc(KtvMusicBarrageShowView r0, com.yy.hiyo.bbs.bussiness.musiclist.data.a r1, View r2) {
        pc(r0, r1, r2);
    }

    public static final /* synthetic */ ObjectAnimator hc(KtvMusicBarrageShowView r0, com.yy.hiyo.bbs.bussiness.musiclist.ui.a r1, View r2) {
        return r0.qc(r1, r2);
    }

    public static final /* synthetic */ void jc(KtvMusicBarrageShowView r0, com.yy.hiyo.bbs.bussiness.musiclist.ui.a r1) {
        r0.Fc(r1);
    }

    private static final void pc(KtvMusicBarrageShowView r0, com.yy.hiyo.bbs.bussiness.musiclist.data.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$barrage");
        b r3 = r0.o;
        if (r3 == null) goto L6;
        r3.ts(r1);
        return;
    }

    private final ObjectAnimator qc(com.yy.hiyo.bbs.bussiness.musiclist.ui.a r8, View r9) {
        int r0 = getWidth() + r8.f();
        if (e0.f() == false) goto L5;
        ObjectAnimator r10 = g.b(r9, "translationX", new float[]{0.0f, -r0});
        String r1 = "ofFloat(view, \"translati…f, (-distance).toFloat())";
    L6:
        Intrinsics.checkNotNullExpressionValue(r10, r1);
        r10.setDuration((int) (r0 / this.d));
        r10.setInterpolator(new LinearInterpolator());
        r10.addListener(new c(this, r8));
        return r10;
    L5:
        r10 = g.b(r9, "translationX", new float[]{0.0f, r0});
        r1 = "ofFloat(view, \"translati…, 0f, distance.toFloat())";
        goto L6
    }

    private final void wc(com.yy.hiyo.bbs.bussiness.musiclist.ui.a r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.bbs.bussiness.musiclist.ui.b r0 = r10.b();
        long r1 = System.currentTimeMillis();
        long r3 = 0;
        if (r1 >= r0.a()) goto L7;
        r3 = r10.b().a() - r1;
    L7:
        long r5 = ((long) (r10.f() / this.d)) + ((long) 150);
        r0.c((r1 + r3) + r5);
        r10.i(r5);
        Message r2 = Message.obtain();
        r2.obj = r10;
        this.l.sendMessageDelayed(r2, r3);
    }

    public final void Ac(int r7) {
        if (r7 <= 0) goto L4;
        this.j = r7;
    L4:
        long r0 = System.currentTimeMillis();
        this.k.clear();
        int r8 = 0;
        int r2 = this.j;
    L5:
        if (r8 >= r2) goto L7;
        com.yy.hiyo.bbs.bussiness.musiclist.ui.b r3 = new com.yy.hiyo.bbs.bussiness.musiclist.ui.b();
        r3.c(r0);
        r3.d((this.g + this.f) * r8);
        this.k.add(r3);
        r8 = r8 + 1;
        goto L5
    L7:
        int r9 = this.g;
        int r1 = this.j;
        setMinimumHeight((r9 * r1) + (this.f * (r1 - 1)));
    }

    protected final void Bc() {
    }

    public final void Ic() {
        Iterator<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.yy.hiyo.bbs.bussiness.musiclist.ui.a r1 = r0.next();
        if (r1.b() == null) goto L4;
        r1.h(xc());
        wc(r1);
        this.b.add(r1);
        goto L4
    L9:
        this.c.clear();
        this.m = false;
    }

    protected final int getBarrageItemHeight() {
        return this.g;
    }

    protected final int getBarragePathSpacing() {
        return this.f;
    }

    @NotNull
    protected final List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> getBarragePausingList() {
        return this.c;
    }

    @NotNull
    protected final List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> getBarrageRunningList() {
        return this.a;
    }

    @NotNull
    protected final List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> getBarrageWaittingList() {
        return this.b;
    }

    protected final float getSpeed() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@Nullable com.yy.hiyo.bbs.bussiness.musiclist.data.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.bbs.bussiness.musiclist.ui.a r4 = Cc(r3);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        Intrinsics.e(r4);
        View r1 = r4.e();
        if (r1 == null) goto L8;
        r1.setLayoutParams(r0);
    L8:
        int r2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View r5 = r4.e();
        if (r5 == null) goto L12;
        r5.measure(r2, r2);
    L12:
        if (r4.e() == null) goto L15;
        View r6 = r4.e();
        Intrinsics.e(r6);
        r4.n(r6.getMeasuredWidth());
        View r7 = r4.e();
        Intrinsics.e(r7);
        r4.j(r7.getMeasuredHeight());
    L15:
        if (this.m == false) goto L17;
        List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> r8 = this.c;
    L18:
        r8.add(r4);
        return;
    L17:
        r4.h(xc());
        wc(r4);
        r8 = this.b;
        goto L18
    }

    protected final void mc(@NotNull com.yy.hiyo.bbs.bussiness.musiclist.ui.a r5, @NotNull final com.yy.hiyo.bbs.bussiness.musiclist.data.a r6) {
        Intrinsics.checkNotNullParameter(r5, "barrageItem");
        Intrinsics.checkNotNullParameter(r6, "barrage");
        com.yy.base.imageloader.g.R(r5.c(), r6.b() + x1.s(75), R.drawable.ico_default_channel_cover);
        Drawable r0 = com.yy.base.utils.x0.e(R.drawable.ic_channel_list_channel_member);
        r0.setBounds(0, 0, w0.d(7.0f), w0.d(7.0f));
        YYTextView r1 = r5.d();
        if (r1 == null) goto L5;
        r1.setCompoundDrawables(r0, null, null, null);
    L5:
        YYTextView r2 = r5.d();
        if (r2 == null) goto L8;
        k.D(r2, FontUtils.FontType.HagoNumber);
    L8:
        YYTextView r3 = r5.d();
        if (r3 == null) goto L12;
        r3.setText(String.valueOf(r6.c()));
    L12:
        View r7 = r5.e();
        if (r7 == null) goto L18;
        YYRelativeLayout r8 = (YYRelativeLayout) r7.findViewById(R.id.ktvMusicBarrageLayout);
        if (r8 == null) goto L19;
        r8.setOnClickListener(new com.yy.hiyo.bbs.bussiness.musiclist.ui.c(this, r6));
        return;
    L19:
        return;
    }

    protected final void setBarrageItemHeight(int r1) {
        this.g = r1;
    }

    protected final void setBarragePathSpacing(int r1) {
        this.f = r1;
    }

    protected final void setBarragePausingList(@NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    protected final void setBarrageRunningList(@NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    protected final void setBarrageWaittingList(@NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.ui.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void setListener(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.o = r2;
    }

    protected final void setSpeed(float r1) {
        this.d = r1;
    }

    @NotNull
    protected final com.yy.hiyo.bbs.bussiness.musiclist.ui.a uc() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        x0 r0 = x0.c(r2);     // Catch: Exception -> L5
    L7:
        this.h = r0;
        YYTextView r3 = null;
        if (r0 == null) goto L10;
        YYRelativeLayout r4 = r0.b();
    L11:
        com.yy.hiyo.bbs.bussiness.musiclist.ui.a r5 = new com.yy.hiyo.bbs.bussiness.musiclist.ui.a();
        r5.m(r4);
        x0 r6 = this.h;
        if (r6 == null) goto L14;
        CircleImageView r7 = r6.c;
    L15:
        r5.k(r7);
        x0 r8 = this.h;
        if (r8 == null) goto L18;
        r3 = r8.d;
    L18:
        r5.l(r3);
        return r5;
    L14:
        r7 = null;
        goto L15
    L10:
        r4 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r9 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r0 = x0.c(r9);
        goto L7
    }

    @NotNull
    protected final com.yy.hiyo.bbs.bussiness.musiclist.ui.b xc() {
        com.yy.hiyo.bbs.bussiness.musiclist.ui.b r0 = this.k.get(Ec());
        Intrinsics.checkNotNullExpressionValue(r0, "barragePathList[randomBarragePath()]");
        return r0;
    }
}
