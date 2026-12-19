package com.yy.hiyo.channel.module.recommend.miniradio.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GuideView extends YYFrameLayout implements View.OnClickListener {

    @Nullable
    private YYTextView a;

    @Nullable
    private YYTextView b;

    @NotNull
    private final ArrayList<RectF> c;

    @Nullable
    private Paint d;

    @Nullable
    private Path f;

    @Nullable
    private Path g;

    @Nullable
    private a h;

    @NotNull
    private final Runnable i;

    public interface a {
        void onHide();
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ GuideView a;

        b(GuideView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(GuideView r0) {
            b(r0);
        }

        private static final void b(GuideView r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            ViewParent r0 = r2.getParent();
            if ((r0 instanceof ViewGroup) == false) goto L5;
            ViewGroup r1 = (ViewGroup) r0;
        L6:
            if (r1 == null) goto L9;
            r1.removeView(r2);
            return;
        L9:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.setVisibility(8);
            if ((this.a.getParent() instanceof ViewGroup) == false) goto L6;
            final GuideView r3 = this.a;
            u.W(new com.yy.hiyo.channel.module.recommend.miniradio.view.b(r3));
            return;
        }
    }

    public GuideView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.c = new ArrayList();
        this.i = new com.yy.hiyo.channel.module.recommend.miniradio.view.a(this);
        createView(r2);
    }

    public GuideView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.c = new ArrayList();
        this.i = new com.yy.hiyo.channel.module.recommend.miniradio.view.a(this);
        createView(r2);
    }

    private final void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_miniradio_guide_channel, this, true);
        setOnClickListener(this);
        this.a = (YYTextView) findViewById(R.id.tv_change_guide);
        this.b = (YYTextView) findViewById(R.id.tv_chat_guide);
    }

    public static /* synthetic */ void gc(GuideView r0) {
        jc(r0);
    }

    private final void hc() {
        ObjectAnimator r0 = g.b(this, "alpha", new float[]{1.0f, 0.0f});
        r0.setDuration(200);
        r0.start();
        a r1 = this.h;
        if (r1 == null) goto L5;
        r1.onHide();
    L5:
        r0.addListener(new b(this));
    }

    private static final void jc(GuideView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r8) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
        if (this.d != null) goto L5;
    L29:
        super.dispatchDraw(r8);
        return;
    L5:
        if (this.f == null) goto L29;
        if (r.f(this.c) == true) goto L29;
        Path r0 = this.f;
        if (r0 == null) goto L11;
        r0.rewind();
    L11:
        Path r1 = this.g;
        if (r1 == null) goto L14;
        r1.rewind();
    L14:
        Path r2 = this.g;
        if (r2 == null) goto L17;
        r2.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), Path.Direction.CW);
    L17:
        Iterator<RectF> r3 = this.c.iterator();
    L19:
        if (r3.hasNext() == false) goto L23;
        RectF r4 = r3.next();
        Path r5 = this.f;
        if (r5 == null) goto L19;
        r5.addRoundRect(r4, w0.d(3.0f), w0.d(3.0f), Path.Direction.CW);
        goto L19
    L23:
        Path r6 = this.g;
        if (r6 == null) goto L28;
        Path r7 = this.f;
        if (r7 == null) goto L28;
        r7.op(r6, Path.Op.REVERSE_DIFFERENCE);
    L28:
        Path r9 = this.f;
        Intrinsics.e(r9);
        Paint r10 = this.d;
        Intrinsics.e(r10);
        r8.drawPath(r9, r10);
        goto L29
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void lc(@NotNull View... r15) {
        Intrinsics.checkNotNullParameter(r15, "views");
        int[] r1 = new int[2];
        getLocationInWindow(r1);
        this.c.clear();
        int r2 = r15.length;
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L27;
        View r7 = r15[r4];
        if (r7 == null) goto L26;
        int[] r8 = new int[2];
        r7.getLocationInWindow(r8);
        int r9 = Math.max(0, (r8[0] - r1[0]) + r7.getPaddingLeft());
        int r10 = Math.max(0, (r8[1] - r1[1]) + r7.getPaddingTop());
        RectF r11 = new RectF(r9, r10, r9 + ((r7.getWidth() - r7.getPaddingLeft()) - r7.getPaddingRight()), r10 + ((r7.getHeight() - r7.getPaddingTop()) - r7.getPaddingBottom()));
        this.c.add(r11);
        FrameLayout.LayoutParams r12 = null;
        if (r4 != 0) goto L11;
        YYTextView r13 = this.a;
    L14:
        if (r13 == null) goto L26;
        ViewGroup.LayoutParams r14 = r13.getLayoutParams();
        if ((r14 instanceof FrameLayout.LayoutParams) == false) goto L19;
        r12 = (FrameLayout.LayoutParams) r14;
    L19:
        if (r12 == null) goto L22;
        r12.leftMargin = Math.max(0, ((int) (r11.left + ((r11.width() - r13.getWidth()) / 2))) - r1[0]);
    L22:
        if (r12 == null) goto L25;
        r12.topMargin = Math.max(0, ((int) ((r11.top - r13.getHeight()) - w0.d(1.0f))) - r1[1]);
    L25:
        r13.setLayoutParams(r12);
        float r5 = r13.getTranslationX();
        ObjectAnimator r6 = g.a(r13, View.TRANSLATION_Y, new float[]{r5, -w0.d(16.0f), r5});
        r6.setDuration(2000);
        r6.setRepeatCount(-1);
        r6.setInterpolator(new LinearInterpolator());
        r6.start();
        goto L26
    L11:
        if (1 != r4) goto L13;
        r13 = this.b;
        goto L14
    L13:
        r13 = null;
    L26:
        r4 = r4 + 1;
        goto L4
    L27:
        Paint r16 = new Paint();
        this.d = r16;
        r16.setAntiAlias(true);
        Paint r17 = this.d;
        if (r17 == null) goto L31;
        r17.setColor(Color.argb(TJ.FLAG_FORCESSE3, 0, 0, 0));
    L31:
        Paint r18 = this.d;
        if (r18 == null) goto L35;
        r18.setStyle(Paint.Style.FILL);
    L35:
        this.f = new Path();
        this.g = new Path();
        setAlpha(1.0f);
        setVisibility(0);
        invalidate();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "v");
        if (r2 != this) goto L6;
        u.Z(this.i);
        hc();
        return;
    }

    public final void setOnHideViewListener(@Nullable a r1) {
        this.h = r1;
    }
}
