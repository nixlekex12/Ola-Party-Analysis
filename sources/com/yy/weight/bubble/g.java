package com.yy.weight.bubble;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.PopupWindow;
import com.live.party.R;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.a0;
import com.yy.framework.core.ui.r;
import com.yy.framework.core.ui.z;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"RtlHardcoded"})
public class g extends PopupWindow {
    private int a;
    private int b;
    private BubbleStyle c;
    private long d;
    private int e;
    private a0 f;
    private DefaultWindow g;
    private Handler h;
    private Runnable i;

    class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dismiss();
        }
    }

    class b implements a0 {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            z.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            z.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            z.d(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.a0
        public void h(AbstractWindow r3) {
            if (g.a(this.a) != null) goto L5;
            return;
        L5:
            if (g.a(this.a) != r3) goto L9;
            com.yy.base.logger.m.l("BubblePopupWindow", "WindowMonitor onHidden %s", new Object[]{r3.getName()});
            this.a.dismiss();
            return;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            z.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            z.f(this, r1);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BubbleStyle.ArrowDirection.values().length];
            a = r0;
            r0[BubbleStyle.ArrowDirection.Up.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[BubbleStyle.ArrowDirection.Down.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[BubbleStyle.ArrowDirection.Left.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[BubbleStyle.ArrowDirection.Right.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private class e {
        BubbleStyle.ArrowDirection a;
        BubbleStyle.ArrowPosPolicy b;
        int c;
        int d;
        int e;
        int f;
        int g;
        final /* synthetic */ g h;

        private e(g r1) {
            this.h = r1;
        }

        /* synthetic */ e(g r1, h r2) {
            this(r1);
        }
    }

    public g(View r3, BubbleStyle r4) {
        super(r3, -2, -2);
        this.a = w0.d(2.0f);
        this.b = 0;
        this.d = 0;
        this.e = 0;
        this.h = new Handler(Looper.getMainLooper());
        this.i = new a(this);
        if (r4 == null) goto L7;
        this.c = r4;
        setBackgroundDrawable(new ColorDrawable(0));
        m(true);
        l(true);
        return;
    L7:
        throw new NullPointerException("Bubble can not be null");
    }

    static /* bridge */ /* synthetic */ DefaultWindow a(g r0) {
        return r0.g;
    }

    private void b() {
        if (this.f == null) goto L6;
        com.yy.base.logger.m.l("BubblePopupWindow", "error ! addWindowMonitor already add WindowMonitor", new Object[0]);
        return;
    L6:
        b r0 = new b(this);
        this.f = r0;
        r.addGlobalMonitor(r0);
    }

    private static int c(BubbleStyle.ArrowDirection r1) {
        int r2 = d.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        return R.style.AnimationArrowUp;
    L5:
        if (r2 != 2) goto L7;
        return R.style.AnimationArrowDown;
    L7:
        if (r2 != 3) goto L9;
        return R.style.AnimationArrowLeft;
    L9:
        if (r2 == 4) goto L12;
        return R.style.AnimationArrowNone;
    L12:
        return R.style.AnimationArrowRight;
    }

    private static int d(View r0) {
        return SystemUtils.j(m.b(r0));
    }

    private static void e(int r8, int r9, int r10, Rect r11, int r12, int r13, RelativePos r14, int r15, int r16, int r17, e r18) {
        BubbleStyle.ArrowDirection r0 = r14.a();
        r18.a = r0;
        r18.c = c(r0);
        r18.e = 0;
        g(r8, r11, r12, r14, r15, r17, r18);
        f(r8, r11, r14, r15, r17, r18);
        h(r9, r10, r11, r14, r16, r18);
        int r1 = d.a[r18.a.ordinal()];
        if (r1 != 1) goto L5;
    L17:
        BubbleStyle.ArrowPosPolicy r2 = r14.b();
    L18:
        r18.b = r2;
        return;
    L5:
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L10;
        if (r1 == 4) goto L10;
    L9:
        r2 = BubbleStyle.ArrowPosPolicy.TargetCenter;
    L10:
        int r3 = r14.d();
        if (r3 == 0) goto L9;
        if (r3 == 3) goto L16;
        if (r3 != 4) goto L9;
        r2 = BubbleStyle.ArrowPosPolicy.SelfEnd;
        goto L18
    L16:
        r2 = BubbleStyle.ArrowPosPolicy.SelfBegin;
        goto L18
    }

    private static void f(int r2, Rect r3, RelativePos r4, int r5, int r6, e r7) {
        int r8 = r4.c();
        if (r8 != 0) goto L5;
        r6 = r6 * 2;
    L19:
        r7.d = r2 - r6;
        return;
    L5:
        if (r8 == 1) goto L16;
        if (r8 != 2) goto L8;
        int r9 = r3.right;
    L15:
        int r10 = r2 - r9;
    L17:
        r2 = r10 - r5;
        goto L19
    L8:
        if (r8 != 3) goto L10;
        r9 = r3.left;
        goto L15
    L10:
        if (r8 != 4) goto L21;
        r10 = r3.right;
        goto L17
    L21:
        return;
    L16:
        r10 = r3.left;
        goto L17
    }

    private static void g(int r2, Rect r3, int r4, RelativePos r5, int r6, int r7, e r8) {
        int r9 = r5.c();
        if (r9 != 0) goto L5;
        int r10 = (r4 / 2) + r7;
        if (r3.centerX() >= r10) goto L22;
        int r11 = r8.e | 3;
    L20:
        r8.e = r11;
        r8.f = r7;
        return;
    L22:
        if ((r2 - r3.centerX()) >= r10) goto L24;
        r11 = r8.e | 5;
        goto L20
    L24:
        r8.e = 0;
        r8.f = r3.centerX() - (r2 / 2);
        return;
    L5:
        if (r9 == 1) goto L14;
        if (r9 == 2) goto L13;
        if (r9 != 3) goto L9;
        r8.e |= 3;
        int r12 = r3.left;
    L16:
        r8.f = r12 + r6;
        return;
    L9:
        if (r9 != 4) goto L28;
        r8.e |= 5;
        int r13 = r3.right;
    L15:
        r12 = r2 - r13;
        goto L16
    L28:
        return;
    L13:
        r8.e |= 3;
        r12 = r3.right;
        goto L16
    L14:
        r8.e |= 5;
        r13 = r3.left;
        goto L15
    }

    private static void h(int r2, int r3, Rect r4, RelativePos r5, int r6, e r7) {
        int r8 = r5.d();
        if (r8 != 0) goto L5;
        r7.e |= 16;
        r7.g = (r4.centerY() - (r3 / 2)) - (r2 / 2);
        return;
    L5:
        if (r8 == 1) goto L15;
        if (r8 != 2) goto L8;
        r7.e |= 48;
        int r9 = r4.bottom;
    L17:
        r7.g = r9 + r6;
        return;
    L8:
        if (r8 != 3) goto L10;
        r7.e |= 48;
        r9 = r4.top;
        goto L17
    L10:
        if (r8 != 4) goto L21;
        r7.e |= 80;
        int r10 = r2 + r3;
        int r11 = r4.bottom;
    L16:
        r9 = r10 - r11;
        goto L17
    L21:
        return;
    L15:
        r7.e |= 80;
        r10 = a1.f().i();
        r11 = r4.top;
        goto L16
    }

    private static Rect i(View r6) {
        int[] r0 = new int[2];
        r6.getLocationInWindow(r0);
        int r2 = r0[0];
        return new Rect(r2, r0[1], r6.getWidth() + r2, r0[1] + r6.getHeight());
    }

    private boolean j() {
        DefaultWindow r0 = this.g;
        if (r0 != null) goto L5;
    L8:
        dismiss();
        if (this.g == null) goto L11;
        b();
    L11:
        return false;
    L5:
        if (r0.getCurWindowShow() == true) goto L8;
        com.yy.base.logger.m.l("BubblePopupWindow", "showArrowTo error return currentWindow %s", new Object[]{this.g.getName()});
        return true;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        this.h.removeCallbacks(this.i);
        r.removeGlobalMonitor(this.f);
        this.f = null;
        super.dismiss();
    }

    public void k(long r4) {
        this.h.removeCallbacks(this.i);
        this.d = r4;
        if (r4 <= 0) goto L6;
        this.h.postDelayed(this.i, r4);
        return;
    }

    public void l(boolean r2) {
        View r0 = getContentView();
        if (r2 == false) goto L5;
        c r3 = new c(this);
    L6:
        r0.setOnClickListener(r3);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public void m(boolean r1) {
        setOutsideTouchable(r1);
        setFocusable(r1);
    }

    public void n(DefaultWindow r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.l("BubblePopupWindow", "error ! addWindowMonitor window is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("BubblePopupWindow", "setCurrentWindow %s", new Object[]{r5.getName()});
        this.g = r5;
    }

    public void o(int r1) {
        this.e = r1;
    }

    public void p(int r1) {
        this.a = r1;
    }

    public void q(View r2, BubbleStyle.ArrowDirection r3) {
        r(r2, r3, 0);
    }

    public void r(View r5, BubbleStyle.ArrowDirection r6, int r7) {
        int r8 = d.a[r6.ordinal()];
        if (r8 == 1) goto L13;
        if (r8 != 2) goto L6;
        RelativePos r9 = new RelativePos(0, 1);
    L14:
        s(r5, r9, r7, r7);
        return;
    L6:
        if (r8 != 3) goto L8;
        r9 = new RelativePos(2, 0);
        goto L14
    L8:
        if (r8 == 4) goto L10;
        r9 = new RelativePos(0, 0);
        goto L14
    L10:
        r9 = new RelativePos(1, 0);
        goto L14
    L13:
        r9 = new RelativePos(0, 2);
        goto L14
    }

    public void s(View r16, RelativePos r17, int r18, int r19) {
        if (j() == false) goto L5;
        return;
    L5:
        int r3 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int r4 = Resources.getSystem().getDisplayMetrics().heightPixels;
        int r5 = d(r16);
        Rect r6 = i(r16);
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(r3 - (this.a * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r4 - (this.a * 2), Integer.MIN_VALUE));
        int r2 = getContentView().getMeasuredWidth();
        int r8 = getContentView().getMeasuredHeight();
        e r14 = new e(this, null);
        e(r3, r4, r5, r6, r2, r8, r17, r18, r19, this.a, r14);
        setWidth(-2);
        setHeight(-2);
        int r7 = this.e;
        if (r7 != 0) goto L9;
        r7 = r14.c;
    L9:
        setAnimationStyle(r7);
        int r9 = r14.d;
        if (r2 <= r9) goto L12;
        setWidth(r9);
    L12:
        this.c.setArrowDirection(r14.a);
        this.c.setArrowPosPolicy(r14.b);
        this.c.setArrowTo(r16);
        this.c.setArrowPosDelta(this.b);
        showAtLocation(r16, r14.e, r14.f, r14.g);
        long r1 = this.d;
        if (r1 <= 0) goto L16;
        k(r1);
        return;
    }

    public void t(View r16, RelativePos r17, int r18, int r19, boolean r20) {
        if (j() == false) goto L5;
        return;
    L5:
        int r3 = Resources.getSystem().getDisplayMetrics().widthPixels;
        int r4 = Resources.getSystem().getDisplayMetrics().heightPixels;
        if (r20 == false) goto L8;
        int r5 = 0;
    L9:
        Rect r6 = i(r16);
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(r3 - (this.a * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r4 - (this.a * 2), Integer.MIN_VALUE));
        int r2 = getContentView().getMeasuredWidth();
        int r8 = getContentView().getMeasuredHeight();
        e r14 = new e(this, null);
        e(r3, r4, r5, r6, r2, r8, r17, r18, r19, this.a, r14);
        setWidth(-2);
        setHeight(-2);
        int r7 = this.e;
        if (r7 != 0) goto L13;
        r7 = r14.c;
    L13:
        setAnimationStyle(r7);
        int r9 = r14.d;
        if (r2 <= r9) goto L16;
        setWidth(r9);
    L16:
        this.c.setArrowDirection(r14.a);
        this.c.setArrowPosPolicy(r14.b);
        this.c.setArrowTo(r16);
        this.c.setArrowPosDelta(this.b);
        int r10 = r14.e;
        if (r18 != 0) goto L19;
        int r11 = r14.f;
    L20:
        showAtLocation(r16, r10, r11, r14.g);
        long r1 = this.d;
        if (r1 <= 0) goto L24;
        k(r1);
        return;
    L24:
        return;
    L19:
        r11 = r18;
        goto L20
    L8:
        r5 = d(r16);
        goto L9
    }
}
