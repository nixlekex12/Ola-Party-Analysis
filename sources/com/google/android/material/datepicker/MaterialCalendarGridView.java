package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import com.live.party.R;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class MaterialCalendarGridView extends GridView {
    private final Calendar dayCompute;
    private final boolean nestedScrollable;

    public MaterialCalendarGridView(Context r2) {
        this(r2, null);
    }

    public MaterialCalendarGridView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MaterialCalendarGridView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.dayCompute = UtcDates.getUtcCalendar();
        if (MaterialDatePicker.isFullscreen(getContext()) == false) goto L5;
        setNextFocusLeftId(R.id.cancel_button);
        setNextFocusRightId(R.id.confirm_button);
    L5:
        this.nestedScrollable = MaterialDatePicker.isNestedScrollable(getContext());
        ViewCompat.x0(this, new AnonymousClass1(this));
    }

    private void gainFocus(int r2, Rect r3) {
        if (r2 != 33) goto L7;
        int r4 = getAdapter().lastPositionInMonth();
    L5:
        setSelection(r4);
        return;
    L7:
        if (r2 != 130) goto L9;
        r4 = getAdapter().firstPositionInMonth();
        goto L5
    L9:
        super.onFocusChanged(true, r2, r3);
    }

    private static int horizontalMidPoint(@NonNull View r1) {
        return r1.getLeft() + (r1.getWidth() / 2);
    }

    private static boolean skipMonth(@Nullable Long r4, @Nullable Long r5, @Nullable Long r6, @Nullable Long r7) {
        if (r4 == null) goto L15;
        if (r5 == null) goto L16;
        if (r6 == null) goto L17;
        if (r7 != null) goto L9;
        return true;
    L9:
        if (r6.longValue() <= r5.longValue()) goto L11;
        return true;
    L11:
        if (r7.longValue() < r4.longValue()) goto L20;
        return false;
    L20:
        return true;
    L17:
        return true;
    L16:
        return true;
    L15:
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public /* bridge */ /* synthetic */ Adapter getAdapter() {
        return getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public /* bridge */ /* synthetic */ ListAdapter getAdapter() {
        return getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    public MonthAdapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(@NonNull Canvas r26) {
        MaterialCalendarGridView r0 = this;
        super.onDraw(r26);
        MonthAdapter r1 = getAdapter();
        DateSelector<?> r2 = r1.dateSelector;
        CalendarStyle r3 = r1.calendarStyle;
        Long r4 = r1.getItem(r1.firstPositionInMonth());
        Long r5 = r1.getItem(r1.lastPositionInMonth());
        Iterator<androidx.core.util.d<Long, Long>> r6 = r2.getSelectedRanges().iterator();
    L4:
        if (r6.hasNext() == false) goto L52;
        androidx.core.util.d<Long, Long> r7 = r6.next();
        Long r8 = r7.a;
        if (r8 == null) goto L51;
        if (r7.b == null) goto L4;
        long r9 = r8.longValue();
        long r10 = r7.b.longValue();
        if (skipMonth(r4, r5, Long.valueOf(r9), Long.valueOf(r10)) == true) goto L4;
        boolean r11 = ViewUtils.isLayoutRtl(this);
        if (r9 >= r4.longValue()) goto L22;
        int r12 = r1.firstPositionInMonth();
        if (r1.isFirstInRow(r12) == false) goto L18;
        int r13 = 0;
    L24:
        if (r10 <= r5.longValue()) goto L32;
        int r14 = Math.min(r1.lastPositionInMonth(), getChildCount() - 1);
        if (r1.isLastInRow(r14) == false) goto L28;
        int r15 = getWidth();
    L33:
        int r16 = (int) r1.getItemId(r12);
        int r17 = (int) r1.getItemId(r14);
    L34:
        if (r16 > r17) goto L51;
        int r18 = getNumColumns() * r16;
        int r19 = (getNumColumns() + r18) - 1;
        View r110 = r0.getChildAt(r18);
        int r111 = r110.getTop() + r3.day.getTopInset();
        int r20 = r110.getBottom() - r3.day.getBottomInset();
        if (r11 == true) goto L43;
        if (r18 <= r12) goto L39;
        int r112 = 0;
    L40:
        if (r14 <= r19) goto L42;
        int r113 = getWidth();
    L50:
        r26.drawRect(r112, r111, r113, r20, r3.rangeFill);
        r16 = r16 + 1;
        r0 = this;
        r1 = r1;
        goto L34
    L42:
        r113 = r15;
        goto L50
    L39:
        r112 = r13;
        goto L40
    L43:
        if (r14 <= r19) goto L45;
        int r114 = 0;
    L46:
        if (r18 <= r12) goto L48;
        int r115 = getWidth();
    L49:
        int r24 = r114;
        r113 = r115;
        r112 = r24;
        goto L50
    L48:
        r115 = r13;
        goto L49
    L45:
        r114 = r15;
        goto L46
    L28:
        View r116 = r0.getChildAt(r14);
        if (r11 == true) goto L31;
        r15 = r116.getRight();
        goto L33
    L31:
        r15 = r116.getLeft();
        goto L33
    L32:
        r0.dayCompute.setTimeInMillis(r10);
        r14 = r1.dayToPosition(r0.dayCompute.get(5));
        r15 = horizontalMidPoint(r0.getChildAt(r14));
        goto L33
    L18:
        View r21 = r0.getChildAt(r12 - 1);
        if (r11 == true) goto L21;
        r13 = r21.getRight();
        goto L24
    L21:
        r13 = r21.getLeft();
        goto L24
    L22:
        r0.dayCompute.setTimeInMillis(r9);
        r12 = r1.dayToPosition(r0.dayCompute.get(5));
        r13 = horizontalMidPoint(r0.getChildAt(r12));
    L51:
        r0 = this;
        goto L4
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        if (r1 == false) goto L4;
        gainFocus(r2, r3);
        return;
    L4:
        super.onFocusChanged(false, r2, r3);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r4, KeyEvent r5) {
        if (super.onKeyDown(r4, r5) == true) goto L6;
        return false;
    L6:
        if (getSelectedItemPosition() != (-1)) goto L8;
    L15:
        return true;
    L8:
        if (getSelectedItemPosition() >= getAdapter().firstPositionInMonth()) goto L15;
        if (19 != r4) goto L14;
        setSelection(getAdapter().firstPositionInMonth());
        return true;
    L14:
        return false;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int r2, int r3) {
        if (this.nestedScrollable == false) goto L5;
        super.onMeasure(r2, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        ViewGroup.LayoutParams r4 = getLayoutParams();
        r4.height = getMeasuredHeight();
        return;
    L5:
        super.onMeasure(r2, r3);
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter r1) {
        setAdapter((ListAdapter) r1);
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public final void setAdapter(ListAdapter r4) {
        if ((r4 instanceof MonthAdapter) == false) goto L7;
        super.setAdapter(r4);
        return;
    L7:
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()}));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int r2) {
        if (r2 >= getAdapter().firstPositionInMonth()) goto L5;
        r2 = getAdapter().firstPositionInMonth();
    L5:
        super.setSelection(r2);
    }
}
