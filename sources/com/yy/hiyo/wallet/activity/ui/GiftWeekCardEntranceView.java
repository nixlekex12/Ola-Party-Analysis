package com.yy.hiyo.wallet.activity.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftWeekCardEntranceView extends ActivityIconView {
    private int n;
    private int o;

    @Nullable
    private YYLinearLayout p;

    @Nullable
    private YYTextView q;

    @NotNull
    private final b r;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.PictureType.values().length];
            r0[ActivityAction.PictureType.SVGA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ActivityAction.PictureType.IMAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ GiftWeekCardEntranceView a;

        b(GiftWeekCardEntranceView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = GiftWeekCardEntranceView.xc(this.a) - GiftWeekCardEntranceView.Ac(this.a);
            int r1 = GiftWeekCardEntranceView.wc(this.a) - r0;
            GiftWeekCardEntranceView r2 = this.a;
            if (r1 <= 0) goto L9;
            String r3 = GiftWeekCardEntranceView.uc(r2, r1);
            YYTextView r4 = GiftWeekCardEntranceView.Bc(this.a);
            if (r4 == null) goto L8;
            r4.setText(r3);
        L8:
            this.a.postDelayed(this, 1000);
            return;
        L9:
            YYTextView r5 = GiftWeekCardEntranceView.Bc(r2);
            if (r5 == null) goto L19;
            ActivityAction r6 = this.a.getData();
            if (r6 == null) goto L15;
            String r7 = r6.title;
        L16:
            r5.setText(r7);
            return;
        L15:
            r7 = null;
            goto L16
        }
    }

    public GiftWeekCardEntranceView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.r = new b(this);
    }

    public GiftWeekCardEntranceView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.r = new b(this);
    }

    public GiftWeekCardEntranceView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.r = new b(this);
    }

    public static final /* synthetic */ int Ac(GiftWeekCardEntranceView r0) {
        return r0.o;
    }

    public static final /* synthetic */ YYTextView Bc(GiftWeekCardEntranceView r0) {
        return r0.q;
    }

    private final String Cc(int r9) {
        if (r9 <= 3600) goto L5;
        int r5 = r9 / BuildConfig.VERSION_CODE;
        StringBuilder r6 = new StringBuilder();
        d0 r7 = d0.a;
        String r8 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r5)}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        r6.append(r8);
        r6.append(':');
        String r10 = r6.toString();
    L6:
        int r11 = (r9 % BuildConfig.VERSION_CODE) / 60;
        StringBuilder r12 = new StringBuilder();
        r12.append(r10);
        d0 r13 = d0.a;
        String r14 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r12.append(r14);
        r12.append(':');
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r9 % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r12.append(r15);
        return r12.toString();
    L5:
        r10 = "";
        goto L6
    }

    private final int getCurTime() {
        if (s1.k() != 0) goto L5;
        long r0 = System.currentTimeMillis();
    L7:
        return (int) (r0 / ((long) 1000));
    L5:
        r0 = s1.k();
        goto L7
    }

    public static final /* synthetic */ String uc(GiftWeekCardEntranceView r0, int r1) {
        return r0.Cc(r1);
    }

    public static final /* synthetic */ int wc(GiftWeekCardEntranceView r0) {
        return r0.n;
    }

    public static final /* synthetic */ int xc(GiftWeekCardEntranceView r0) {
        return r0.getCurTime();
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    protected int getLayoutId() {
        return R.layout.layout_gift_week_card_entrance;
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    public void jc(@Nullable AttributeSet r1) {
        super.jc(r1);
        setBackgroundResource(R.drawable.icon_bg_gift_week_entrance);
        this.q = (YYTextView) findViewById(R.id.tv_title);
        this.p = (YYLinearLayout) findViewById(R.id.ll_title);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.r);
    }

    @Override // com.yy.hiyo.wallet.activity.ui.ActivityIconView
    public void setData(@Nullable ActivityAction r9) {
        super.setData(r9);
        removeCallbacks(this.r);
        if (r9 == null) goto L5;
        int r1 = r9.countdownRemainSeconds;
    L6:
        this.n = r1;
        this.o = getCurTime();
        this.f.setVisibility(8);
        if (r9 != null) goto L9;
        return;
    L9:
        if (this.q == null) goto L41;
        YYLinearLayout r2 = this.p;
        if (r2 != null) goto L13;
        return;
    L13:
        if (this.n <= 0) goto L16;
        Intrinsics.e(r2);
        r2.setVisibility(0);
        post(this.r);
    L19:
        ActivityAction.PictureType r3 = r9.pictureType;
        if (r3 != null) goto L22;
        int r4 = -1;
    L24:
        if (r4 == 1) goto L34;
        if (r4 == 2) goto L28;
        this.c.setVisibility(8);
        this.b.setVisibility(8);
        return;
    L28:
        if (r9.height > 0) goto L30;
    L32:
        this.b.setVisibility(0);
        return;
    L30:
        if (r9.width <= 0) goto L32;
        ViewGroup.LayoutParams r5 = this.b.getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5;
        r6.height = w0.d(r9.height / 2);
        r6.width = w0.d(r9.width / 2);
        this.b.setLayoutParams(r6);
        YYTextView r10 = this.q;
        Intrinsics.e(r10);
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        Intrinsics.f(r11, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r12 = (LinearLayout.LayoutParams) r11;
        r12.leftMargin = r6.width + w0.d(2.0f);
        YYTextView r7 = this.q;
        Intrinsics.e(r7);
        r7.setLayoutParams(r12);
        goto L32
    L34:
        if (r9.height > 0) goto L36;
    L38:
        this.c.setVisibility(0);
        return;
    L36:
        if (r9.width <= 0) goto L38;
        ViewGroup.LayoutParams r8 = this.c.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) r8;
        r13.height = w0.d(r9.height / 2);
        r13.width = w0.d(r9.width / 2);
        this.c.setLayoutParams(r13);
        YYTextView r14 = this.q;
        Intrinsics.e(r14);
        ViewGroup.LayoutParams r15 = r14.getLayoutParams();
        Intrinsics.f(r15, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r16 = (LinearLayout.LayoutParams) r15;
        r16.leftMargin = r13.width + w0.d(2.0f);
        YYTextView r17 = this.q;
        Intrinsics.e(r17);
        r17.setLayoutParams(r16);
        goto L38
    L22:
        r4 = a.a[r3.ordinal()];
        goto L24
    L16:
        if (p1.E(r9.title) == true) goto L18;
        YYTextView r18 = this.q;
        Intrinsics.e(r18);
        r18.setText(r9.title);
        YYLinearLayout r19 = this.p;
        Intrinsics.e(r19);
        r19.setVisibility(0);
        goto L19
    L18:
        YYLinearLayout r20 = this.p;
        Intrinsics.e(r20);
        r20.setVisibility(8);
        goto L19
    L41:
        return;
    L5:
        r1 = 0;
        goto L6
    }
}
