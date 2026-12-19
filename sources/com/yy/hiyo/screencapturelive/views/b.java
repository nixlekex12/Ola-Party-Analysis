package com.yy.hiyo.screencapturelive.views;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends YYFrameLayout implements View.OnTouchListener {

    @NotNull
    public static final a m = null;

    @NotNull
    private final com.yy.hiyo.screencapturelive.views.a a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private YYTextView c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public b(@NotNull Context r2, @NotNull com.yy.hiyo.screencapturelive.views.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        View.inflate(r2, R.layout.layout_float_live_function, this);
        this.b = (RecycleImageView) findViewById(R.id.iv_fun);
        this.c = (YYTextView) findViewById(R.id.tv_fun);
        setOnTouchListener(this);
    }

    public final void gc(boolean r2) {
        if (r2 == false) goto L11;
        RecycleImageView r3 = this.b;
        if (r3 == null) goto L7;
        r3.setBackground(x0.e(R.drawable.bg_live_pause));
    L7:
        YYTextView r4 = this.c;
        if (r4 == null) goto L21;
        int r0 = R.string.title_pause_shooting;
    L19:
        r4.setText(x0.k(r0));
        return;
    L21:
        return;
    L11:
        RecycleImageView r5 = this.b;
        if (r5 == null) goto L15;
        r5.setBackground(x0.e(R.drawable.icon_start_live));
    L15:
        r4 = this.c;
        if (r4 == null) goto L22;
        r0 = R.string.title_keep_shooting;
        goto L19
    }

    @NotNull
    public final com.yy.hiyo.screencapturelive.views.a getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View r6, @Nullable MotionEvent r7) {
        if (r7 == null) goto L4;
        Integer r8 = Integer.valueOf(r7.getAction());
    L6:
        if (r8 == null) goto L12;
        if (r8.intValue() != 0) goto L12;
        com.yy.base.logger.m.l("GameFloatWinView", "onTouch ACTION_DOWN", new Object[0]);
        this.d = (int) r7.getRawX();
        int r9 = (int) r7.getRawY();
        this.f = r9;
        this.k = this.d;
        this.l = r9;
    L33:
        return false;
    L12:
        if (r8 == null) goto L24;
        if (r8.intValue() != 2) goto L24;
        this.g = (int) r7.getRawX();
        int r10 = (int) r7.getRawY();
        this.h = r10;
        int r11 = this.g - this.d;
        this.i = r11;
        this.j = r10 - this.f;
        if (Math.abs(r11) < 10) goto L19;
    L20:
        this.d = this.g;
        this.f = this.h;
        if ((getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L33;
        ViewGroup.LayoutParams r12 = getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r1 = ((WindowManager.LayoutParams) r0).x + this.i;
        ((WindowManager.LayoutParams) r12).x = r1;
        ViewGroup.LayoutParams r13 = getLayoutParams();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        ViewGroup.LayoutParams r2 = getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r14 = ((WindowManager.LayoutParams) r2).y + this.j;
        ((WindowManager.LayoutParams) r13).y = r14;
        Object r15 = getContext().getSystemService("window");
        Intrinsics.f(r15, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r15).updateViewLayout(this, getLayoutParams());
        goto L33
    L19:
        if (Math.abs(this.j) < 10) goto L33;
    L24:
        if (r8 == null) goto L33;
        if (r8.intValue() != 1) goto L33;
        com.yy.base.logger.m.l("GameFloatWinView", "onTouch ACTION_UP", new Object[0]);
        if (Math.abs(((int) r7.getRawX()) - this.k) >= 10) goto L33;
        if (Math.abs(((int) r7.getRawY()) - this.l) >= 10) goto L33;
        this.a.onClick();
        goto L33
    L4:
        r8 = null;
        goto L6
    }
}
