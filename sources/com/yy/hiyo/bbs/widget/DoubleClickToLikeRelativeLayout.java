package com.yy.hiyo.bbs.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DoubleClickToLikeRelativeLayout extends YYRelativeLayout {

    @NotNull
    public static final a t = null;
    private final int a;

    @Nullable
    private b b;
    private float c;
    private float d;

    @Nullable
    private BasePostInfo f;
    private float g;
    private float h;
    private float i;
    private float j;
    private int k;
    private boolean l;

    @NotNull
    private final GestureDetector m;

    @SuppressLint({"HandlerLeak"})
    @NotNull
    private final Handler n;
    private boolean o;

    @Nullable
    private MotionEvent p;
    private long q;
    private long r;
    private int s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void onDoubleClick();
    }

    public static final class c extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ DoubleClickToLikeRelativeLayout a;

        c(DoubleClickToLikeRelativeLayout r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
        L8:
            z.i().l(y.a(a1.a.o()));
            this.a.setMAnimCenterX(r3.getX());
            this.a.setMAnimCenterY(r3.getY());
            this.a.T();
            b r4 = this.a.getMOnClickBack();
            if (r4 == null) goto L11;
            r4.onDoubleClick();
        L11:
            com.yy.hiyo.bbs.base.f.a.i(this.a.getContext());
            return true;
        L5:
            if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L8;
            new com.yy.hiyo.bbs.bussiness.family.c(this.a.getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
            return false;
        }
    }

    public static final class d extends Handler {
        final /* synthetic */ DoubleClickToLikeRelativeLayout a;

        d(DoubleClickToLikeRelativeLayout r1) {
            this.a = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            super.handleMessage(r2);
            if (r2.what != 1) goto L6;
            DoubleClickToLikeRelativeLayout.S(this.a);
            return;
        }
    }

    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;

        public static final class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ SVGAImageView a;

            a(SVGAImageView r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                this.a.I();
                this.a.setVisibility(8);
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        e(SVGAImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r2) {
            this.a.setVisibility(8);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r2) {
            this.a.setLoops(1);
            this.a.A();
            SVGAImageView r3 = this.a;
            r3.setCallback(new a(r3));
        }
    }

    static {
        t = new a(null);
    }

    @JvmOverloads
    public DoubleClickToLikeRelativeLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3);
        this.a = ViewConfiguration.getDoubleTapTimeout();
        this.g = 240.0f;
        this.k = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.m = new GestureDetector(getContext(), new c(this));
        this.n = new d(this);
    }

    public /* synthetic */ DoubleClickToLikeRelativeLayout(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void S(DoubleClickToLikeRelativeLayout r0) {
        r0.W();
    }

    private final void U(SVGAImageView r3, float r4) {
        if (r4 > (getWidth() / 2)) goto L5;
        com.yy.hiyo.dyres.inner.d r5 = e1.q;
    L6:
        DyResLoader r0 = DyResLoader.a;
        Intrinsics.checkNotNullExpressionValue(r5, "animKey");
        r0.k(r3, r5, new e(r3));
        return;
    L5:
        r5 = e1.n;
        goto L6
    }

    private final void V() {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = getChildAt(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "getChildAt(index)");
        if ((r2 instanceof SVGAImageView) == false) goto L7;
        ((SVGAImageView) r2).J(true);
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private final void W() {
        super.dispatchTouchEvent(this.p);
    }

    public final void T() {
        SVGAImageView r0 = new YYSvgaImageView(getContext());
        int r1 = kotlin.ranges.l.f(w0.d(this.g), getWidth());
        int r2 = kotlin.ranges.l.f(w0.d(this.g), getHeight());
        r0.setLayoutParams(new RelativeLayout.LayoutParams(r1, r2));
        r0.setX(this.c - (r1 / 2));
        r0.setY(this.d - (r2 / 2));
        addView(r0);
        U(r0, this.c);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r12) {
        Intrinsics.checkNotNullParameter(r12, "ev");
        int r0 = r12.getAction() & 255;
        if (r0 == 0) goto L7;
        if (r0 != 2) goto L16;
        this.i = this.j;
        float r6 = r12.getX();
        this.j = r6;
        this.h += r6 - this.i;
    L16:
        if (this.o == false) goto L19;
        this.n.removeMessages(1);
        return true;
    L19:
        this.o = this.m.onTouchEvent(r12);
        if (r0 != 1) goto L22;
        MotionEvent r1 = this.p;
        if (r1 == null) goto L26;
        r1.recycle();
    L26:
        this.p = MotionEvent.obtain(r12);
        this.n.removeMessages(1);
        if (Math.abs(this.h) < this.k) goto L30;
        this.n.sendEmptyMessageDelayed(1, 0);
    L32:
        this.h = 0.0f;
        return false;
    L30:
        if (this.s >= 2) goto L32;
        this.n.sendEmptyMessageDelayed(1, (long) (this.a * 0.6f));
        goto L32
    L22:
        return super.dispatchTouchEvent(r12);
    L7:
        this.o = false;
        this.j = r12.getX();
        long r7 = this.q;
        if (r7 != 0) goto L11;
        this.q = System.currentTimeMillis();
    L10:
        this.s++;
        goto L16
    L11:
        this.r = r7;
        long r8 = System.currentTimeMillis();
        this.q = r8;
        if ((r8 - this.r) <= this.a) goto L10;
        this.s = 0;
        this.r = 0;
        this.q = 0;
        goto L16
    }

    public final float getMAnimCenterX() {
        return this.c;
    }

    public final float getMAnimCenterY() {
        return this.d;
    }

    @Nullable
    public final BasePostInfo getMData() {
        return this.f;
    }

    public final boolean getMIsPlayAnim() {
        return this.l;
    }

    @Nullable
    public final b getMOnClickBack() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        V();
    }

    public final void setMAnimCenterX(float r1) {
        this.c = r1;
    }

    public final void setMAnimCenterY(float r1) {
        this.d = r1;
    }

    public final void setMData(@Nullable BasePostInfo r1) {
        this.f = r1;
    }

    public final void setMIsPlayAnim(boolean r1) {
        this.l = r1;
    }

    public final void setMOnClickBack(@Nullable b r1) {
        this.b = r1;
    }
}
