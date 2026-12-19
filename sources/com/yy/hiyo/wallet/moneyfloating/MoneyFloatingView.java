package com.yy.hiyo.wallet.moneyfloating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.util.n;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.weight.CircleProgressView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MoneyFloatingView extends BaseMoneyFloatingView implements View.OnTouchListener {

    @Nullable
    private n.a j;
    private int k;
    private int l;
    private boolean m;
    private int n;

    @Nullable
    private com.yy.hiyo.wallet.moneyfloating.a o;

    @Nullable
    private RecycleImageView p;

    public static final class a extends n.a {
        final /* synthetic */ MoneyFloatingView k;

        a(MoneyFloatingView r1) {
            this.k = r1;
            super(r1);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r4, int r5) {
            if (r4 == false) goto L14;
            MoneyFloatingView.T(this.k, r5);
            MoneyFloatingView r6 = this.k;
            if ((r6.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L16;
            ViewGroup.LayoutParams r7 = r6.getLayoutParams();
            Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
            if (r6.getParent() == null) goto L17;
            Object r0 = r6.getParent();
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.View");
            int r1 = ((View) r0).getHeight() - r6.getBottom();
            if (r1 < w0.d(90.0f)) goto L10;
            return;
        L10:
            if (e0.i() == false) goto L12;
            MoneyFloatingView r2 = this.k;
            int r3 = r8.getMarginStart();
        L13:
            r2.b1(r3, r8.topMargin - (w0.d(90.0f) - r1));
            return;
        L12:
            r2 = this.k;
            r3 = r8.leftMargin;
            goto L13
        L17:
            return;
        L16:
            return;
        L14:
            MoneyFloatingView.T(this.k, 0);
        }
    }

    @JvmOverloads
    public MoneyFloatingView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MoneyFloatingView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        W();
        setOnTouchListener(this);
        X();
    }

    public /* synthetic */ MoneyFloatingView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void T(MoneyFloatingView r0, int r1) {
        r0.n = r1;
    }

    private final void U() {
        n.c(this, this.j);
        com.yy.hiyo.channel.base.bean.bean.b r0 = getMMsgItem();
        if (r0 == null) goto L9;
        com.yy.hiyo.wallet.moneyfloating.a r1 = this.o;
        if (r1 == null) goto L7;
        r1.b(r0);
    L7:
        com.yy.hiyo.wallet.moneyfloating.hiido.a.a.b(r0.h());
        return;
    }

    private final void V() {
        com.yy.hiyo.channel.base.bean.bean.b r0 = getMMsgItem();
        if (r0 == null) goto L9;
        com.yy.hiyo.wallet.moneyfloating.a r1 = this.o;
        if (r1 == null) goto L7;
        r1.a(r0);
    L7:
        com.yy.hiyo.wallet.moneyfloating.hiido.a.a.e(r0.h());
        return;
    }

    private final void X() {
        a r0 = new a(this);
        this.j = r0;
        n.d(this, r0);
    }

    public final void W() {
        View.inflate(getContext(), R.layout.money_floating_window, this);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        setTransitionSvga((SVGAImageView) findViewById(R.id.transitionSvga));
        setBgIv((CircleImageView) findViewById(R.id.bgIv));
        setBodyIv((CircleImageView) findViewById(R.id.bodyIv));
        setBodySvga((SVGAImageView) findViewById(R.id.bodySvga));
        setProgressView((CircleProgressView) findViewById(R.id.progressView));
        this.p = (RecycleImageView) findViewById(R.id.closeIv);
    }

    public final void b1(int r3, int r4) {
        if ((getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.setMarginStart(r3);
        r1.topMargin = r4;
        setLayoutParams(r1);
        return;
    }

    @Override // com.yy.hiyo.wallet.moneyfloating.BaseMoneyFloatingView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@NotNull View r9, @NotNull MotionEvent r10) {
        Intrinsics.checkNotNullParameter(r9, "view");
        Intrinsics.checkNotNullParameter(r10, "event");
        int r0 = r10.getAction() & 255;
        int r3 = 0;
        if (r0 == 0) goto L61;
        if (r0 == 1) goto L41;
        if (r0 != 2) goto L64;
        int r1 = ((int) r10.getRawX()) - this.k;
        int r5 = ((int) r10.getRawY()) - this.l;
        int r6 = r9.getLeft() + r1;
        int r11 = r9.getTop() + r5;
        if (com.yy.base.g.f == false) goto L12;
        m.l("BaseMoneyFloatingView", "action_move dx=%d, dy=%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r5)});
    L12:
        if (Math.abs(r1) <= ViewConfiguration.getTouchSlop()) goto L14;
    L15:
        this.m = true;
    L16:
        int r2 = (w0.j(getContext()) - getWidth()) - c.a();
        int r4 = c.a();
        int r7 = ((w0.g(getContext()) - this.n) - getHeight()) - w0.d(56.0f);
        if (e0.i() == false) goto L26;
        int r8 = (w0.j(getContext()) - getWidth()) - r6;
        if (r4 > r8) goto L22;
        if (r8 > r2) goto L22;
        r3 = 1;
    L22:
        if (r3 == 0) goto L39;
        if (r11 < 0) goto L39;
        if (r11 > r7) goto L39;
        b1(r8, r11);
    L39:
        this.k = (int) r10.getRawX();
        this.l = (int) r10.getRawY();
        goto L64
    L26:
        if (r6 >= 0) goto L28;
        if (r11 < 0) goto L39;
    L28:
        if (r6 <= r2) goto L30;
        r6 = r2;
    L30:
        if (r11 <= r7) goto L32;
        r11 = r7;
    L32:
        if (r6 < r4) goto L35;
        r4 = r6;
    L35:
        if (r11 < 0) goto L38;
        r3 = r11;
    L38:
        b1(r4, r3);
        goto L39
    L14:
        if (Math.abs(r5) <= ViewConfiguration.getTouchSlop()) goto L16;
    L64:
        return true;
    L41:
        if (com.yy.base.g.f == false) goto L44;
        m.l("BaseMoneyFloatingView", "action_up", new Object[0]);
    L44:
        if (this.m == true) goto L64;
        if (e0.i() == false) goto L53;
        float r12 = r10.getX();
        RecycleImageView r13 = this.p;
        if (r13 == null) goto L51;
        r3 = r13.getWidth();
    L51:
        if (r12 <= r3) goto L59;
    L58:
        V();
    L59:
        U();
        goto L64
    L53:
        float r14 = r10.getX();
        CircleImageView r15 = getBgIv();
        if (r15 == null) goto L57;
        r3 = r15.getWidth();
    L57:
        if (r14 > r3) goto L59;
    L61:
        if (com.yy.base.g.f == false) goto L63;
        m.l("BaseMoneyFloatingView", "action_down", new Object[0]);
    L63:
        this.k = (int) r10.getRawX();
        this.l = (int) r10.getRawY();
        this.m = false;
        goto L64
    }

    public final void setFloatingWindowListener(@NotNull com.yy.hiyo.wallet.moneyfloating.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.o = r2;
    }
}
