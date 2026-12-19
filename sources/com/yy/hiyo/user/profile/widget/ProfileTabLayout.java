package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.w0;
import com.yy.weight.tablayout.PageSlidingTabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileTabLayout extends PageSlidingTabLayout {
    private Typeface A;

    @Nullable
    private Paint r;

    @NotNull
    private int[] s;

    @NotNull
    private int[] t;
    private final int u;
    private final int v;
    private final float w;
    private int x;
    private int y;
    private int z;

    public static final class a extends PageSlidingTabLayout.c {

        @NotNull
        private String b;

        public a(@Nullable String r2, @Nullable String r3) {
            this.b = "";
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            this.b = r3;
            if (r2 != null) goto L8;
            r2 = "";
        L8:
            b(r2);
        }

        public /* synthetic */ a(String r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r2 = "";
        L6:
            if ((r4 & 2) == 0) goto L8;
            r3 = "";
        L8:
            this(r2, r3);
        }

        @NotNull
        public final String c() {
            return this.b;
        }
    }

    public ProfileTabLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.s = new int[2];
        this.t = new int[2];
        int r4 = w0.d(20.0f);
        this.u = r4;
        this.v = w0.d(3.0f);
        this.w = (r4 * 1.0f) / 2;
        this.x = -16777216;
        this.y = -16777216;
        this.z = -4330;
        this.A = Typeface.create("sans-serif-medium", 0);
        setWillNotDraw(false);
        Paint r5 = new Paint(1);
        this.r = r5;
        Intrinsics.e(r5);
        r5.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint r6 = this.r;
        Intrinsics.e(r6);
        r6.setColor(this.z);
        setBackgroundColor(Color.parseColor("#ffffff"));
    }

    public ProfileTabLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.s = new int[2];
        this.t = new int[2];
        int r5 = w0.d(20.0f);
        this.u = r5;
        this.v = w0.d(3.0f);
        this.w = (r5 * 1.0f) / 2;
        this.x = -16777216;
        this.y = -16777216;
        this.z = -4330;
        this.A = Typeface.create("sans-serif-medium", 0);
        setWillNotDraw(false);
        Paint r6 = new Paint(1);
        this.r = r6;
        Intrinsics.e(r6);
        r6.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint r7 = this.r;
        Intrinsics.e(r7);
        r7.setColor(this.z);
        setBackgroundColor(Color.parseColor("#ffffff"));
    }

    private final int getFirstMargin() {
        return w0.d(5.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a j(CharSequence r9) {
        String r0 = null;
        Object[] r1 = 0;
        if (r9 == null) goto L5;
        List r2 = kotlin.text.h.J0(r9, new String[]{"-"}, false, 0, 6, null);
    L6:
        if (r2 == null) goto L12;
        if (r2.size() <= 1) goto L12;
        return new a((String) r2.get(0), (String) r2.get(1));
    L12:
        return new a((String) r9, r0, 2, r1 == true ? 1 : 0);
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.weight.tablayout.PageSlidingTabLayout
    @NotNull
    public View e(int r7, boolean r8) {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.profile_page_tab_layout, null);
        Intrinsics.checkNotNullExpressionValue(r0, "from(context).inflate(R.…le_page_tab_layout, null)");
        TextView r1 = (TextView) r0.findViewById(R.id.tv_title);
        TextView r2 = (TextView) r0.findViewById(R.id.tvCount);
        r1.setTypeface(this.A);
        View r3 = r0.findViewById(R.id.left_space);
        if ((!getMDataList().isEmpty()) == false) goto L9;
        PageSlidingTabLayout.c r9 = getMDataList().get(r7);
        r1.setText(r9.a());
        r2.setVisibility(8);
        if ((r9 instanceof a) == false) goto L9;
        a r10 = (a) r9;
        if (CommonExtensionsKt.h(r10.c()) == null) goto L9;
        r2.setText(r10.c());
        r2.setVisibility(0);
    L9:
        if (r8 == false) goto L11;
        r3.setVisibility(0);
        r1.setTextColor(this.x);
        float r11 = 18.0f;
    L12:
        r1.setTextSize(r11);
        return r0;
    L11:
        r1.setTextColor(this.y);
        r11 = 14.0f;
        goto L12
    }

    @Override // com.yy.weight.tablayout.PageSlidingTabLayout
    public void f() {
        ViewPager r0 = getMViewPager();
        if (r0 == null) goto L12;
        PagerAdapter r1 = r0.getAdapter();
        if (r1 == null) goto L13;
        ArrayList r2 = new ArrayList();
        int r3 = 0;
        int r4 = r1.getCount();
    L7:
        if (r3 >= r4) goto L9;
        r2.add(j(r1.getPageTitle(r3)));
        r3 = r3 + 1;
        goto L7
    L9:
        setData(r2);
        setCurrentTab(r0.getCurrentItem());
        i();
        return;
    L13:
        return;
    }

    @Override // com.yy.weight.tablayout.PageSlidingTabLayout
    public void i() {
        int r0 = getMTabCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        LinearLayout r3 = getMTabsContainer();
        Intrinsics.e(r3);
        View r4 = r3.getChildAt(r2);
        TextView r5 = (TextView) r4.findViewById(R.id.tv_title);
        TextView r6 = (TextView) r4.findViewById(R.id.tvCount);
        r5.setTypeface(this.A);
        if (r2 != getMCurrentSelectPosition()) goto L7;
        r5.setTextColor(this.x);
        r6.setTextColor(this.x);
        r5.setTextSize(18.0f);
        r5.getPaint().setFakeBoldText(true);
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r5.setTextColor(this.y);
        r6.setTextColor(this.y);
        r5.setTextSize(14.0f);
        r5.getPaint().setFakeBoldText(false);
        goto L8
    }

    public final void k() {
        LinearLayout r0 = getMTabsContainer();
        Intrinsics.e(r0);
        int r1 = r0.getChildCount();
        Rect[] r2 = new Rect[r1];
        LinearLayout r3 = getMTabsContainer();
        Intrinsics.e(r3);
        int r4 = r3.getChildCount();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        Rect r7 = new Rect();
        LinearLayout r8 = getMTabsContainer();
        Intrinsics.e(r8);
        r7.left = r8.getChildAt(r6).getLeft();
        LinearLayout r9 = getMTabsContainer();
        Intrinsics.e(r9);
        r7.right = r9.getChildAt(r6).getRight();
        r2[r6] = r7;
        r6 = r6 + 1;
        goto L3
    L5:
        this.s = new int[r1];
        int r10 = 0;
    L6:
        if (r10 >= r1) goto L15;
        int[] r11 = this.s;
        if (r10 != 0) goto L10;
        Rect r12 = r2[r10];
        Intrinsics.e(r12);
        r11[r10] = (int) ((((r12.right - getFirstMargin()) / 2) + getFirstMargin()) - this.w);
    L11:
        if (r10 != 0) goto L13;
        int r13 = getFirstMargin();
    L14:
        int[] r14 = this.s;
        Rect r15 = r2[r10];
        Intrinsics.e(r15);
        int r16 = r15.left + r13;
        Rect r17 = r2[r10];
        Intrinsics.e(r17);
        r14[r10] = (int) ((r16 + ((r17.width() - r13) / 2)) - this.w);
        r10 = r10 + 1;
        goto L6
    L13:
        r13 = 0;
        goto L14
    L10:
        Rect r18 = r2[r10];
        Intrinsics.e(r18);
        int r19 = r18.right;
        Rect r20 = r2[r10];
        Intrinsics.e(r20);
        int r21 = (r19 - r20.left) / 2;
        Rect r22 = r2[r10];
        Intrinsics.e(r22);
        r11[r10] = (int) ((r21 + r22.left) - this.w);
        goto L11
    L15:
        int[] r23 = this.s;
        this.t = new int[r23.length];
        List r24 = kotlin.collections.j.X(r23);
        int r25 = r24.size();
    L16:
        if (r5 >= r25) goto L21;
        if (r5 == (r24.size() - 1)) goto L20;
        this.t[r5] = ((Number) r24.get(r5 + 1)).intValue() - ((Number) r24.get(r5)).intValue();
    L20:
        r5 = r5 + 1;
        goto L16
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r8) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
        super.onDraw(r8);
        if (this.t.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        int r1 = (int) (this.s[getMScrollPosition()] + (this.t[getMScrollPosition()] * (-getMPositionOffset())));
        float r3 = w0.d(45.0f);
        float r4 = r1 + this.u;
        float r5 = w0.d(45.0f) + w0.d(3.0f);
        Paint r6 = this.r;
        Intrinsics.e(r6);
        r8.drawRect(r1, r3, r4, r5, r6);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        k();
    }
}
