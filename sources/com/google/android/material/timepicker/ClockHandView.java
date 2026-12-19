package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class ClockHandView extends View {
    private boolean animatingOnTouchUp;
    private final float centerDotRadius;
    private boolean changedDuringTouch;
    private int circleRadius;
    private double degRad;
    private float downX;
    private float downY;
    private boolean isInTapRegion;
    private final List<OnRotateListener> listeners;
    private OnActionUpListener onActionUpListener;
    private float originalDeg;
    private final Paint paint;
    private ValueAnimator rotationAnimator;
    private int scaledTouchSlop;
    private final RectF selectorBox;
    private final int selectorRadius;

    @Px
    private final int selectorStrokeWidth;

    public interface OnActionUpListener {
        void onActionUp(@FloatRange float r1, boolean r2);
    }

    public interface OnRotateListener {
        void onRotate(@FloatRange float r1, boolean r2);
    }

    public ClockHandView(Context r2) {
        this(r2, null);
    }

    public ClockHandView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.materialClockStyle);
    }

    public ClockHandView(Context r6, @Nullable AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.listeners = new ArrayList();
        Paint r0 = new Paint();
        this.paint = r0;
        this.selectorBox = new RectF();
        TypedArray r9 = r6.obtainStyledAttributes(r7, new int[]{R.attr.clockHandColor, R.attr.materialCircleRadius, R.attr.selectorSize}, r8, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.circleRadius = r9.getDimensionPixelSize(1, 0);
        this.selectorRadius = r9.getDimensionPixelSize(2, 0);
        Resources r3 = getResources();
        this.selectorStrokeWidth = r3.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.centerDotRadius = r3.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int r1 = r9.getColor(0, 0);
        r0.setAntiAlias(true);
        r0.setColor(r1);
        setHandRotation(0.0f);
        this.scaledTouchSlop = ViewConfiguration.get(r6).getScaledTouchSlop();
        ViewCompat.J0(this, 2);
        r9.recycle();
    }

    static /* synthetic */ void access$000(ClockHandView r0, float r1, boolean r2) {
        r0.setHandRotationInternal(r1, r2);
    }

    private void drawSelector(Canvas r11) {
        int r0 = getHeight() / 2;
        int r1 = getWidth() / 2;
        float r8 = r1;
        float r2 = (this.circleRadius * ((float) Math.cos(this.degRad))) + r8;
        float r9 = r0;
        float r3 = (this.circleRadius * ((float) Math.sin(this.degRad))) + r9;
        this.paint.setStrokeWidth(0.0f);
        r11.drawCircle(r2, r3, this.selectorRadius, this.paint);
        double r4 = Math.sin(this.degRad);
        double r5 = Math.cos(this.degRad);
        double r6 = this.circleRadius - this.selectorRadius;
        this.paint.setStrokeWidth(this.selectorStrokeWidth);
        r11.drawLine(r8, r9, r1 + ((int) (r5 * r6)), r0 + ((int) (r6 * r4)), this.paint);
        r11.drawCircle(r8, r9, this.centerDotRadius, this.paint);
    }

    private int getDegreesFromXY(float r5, float r6) {
        int r7 = ((int) Math.toDegrees(Math.atan2(r6 - (getHeight() / 2), r5 - (getWidth() / 2)))) + 90;
        if (r7 < 0) goto L5;
        return r7;
    L5:
        return r7 + 360;
    }

    private Pair<Float, Float> getValuesForAnimation(float r5) {
        float r0 = getHandRotation();
        if (Math.abs(r0 - r5) <= 180.0f) goto L15;
        if (r0 <= 180.0f) goto L10;
        if (r5 >= 180.0f) goto L10;
        r5 = r5 + 360.0f;
    L10:
        if (r0 >= 180.0f) goto L15;
        if (r5 <= 180.0f) goto L15;
        r0 = r0 + 360.0f;
    L15:
        return new Pair(Float.valueOf(r0), Float.valueOf(r5));
    }

    private boolean handleTouchInput(float r3, float r4, boolean r5, boolean r6, boolean r7) {
        float r8 = getDegreesFromXY(r3, r4);
        boolean r0 = false;
        if (getHandRotation() == r8) goto L5;
        boolean r9 = true;
    L6:
        if (r6 == false) goto L9;
        if (r9 == false) goto L9;
        return true;
    L9:
        if (r9 == true) goto L13;
        if (r5 == true) goto L13;
        return false;
    L13:
        if (r7 == true) goto L15;
    L17:
        setHandRotation(r8, r0);
        return true;
    L15:
        if (this.animatingOnTouchUp == false) goto L17;
        r0 = true;
        goto L17
    L5:
        r9 = false;
        goto L6
    }

    private void setHandRotationInternal(@FloatRange float r8, boolean r9) {
        float r10 = r8 % 360.0f;
        this.originalDeg = r10;
        this.degRad = Math.toRadians(r10 - 90.0f);
        int r0 = getHeight() / 2;
        float r1 = (getWidth() / 2) + (this.circleRadius * ((float) Math.cos(this.degRad)));
        float r2 = r0 + (this.circleRadius * ((float) Math.sin(this.degRad)));
        RectF r3 = this.selectorBox;
        int r4 = this.selectorRadius;
        r3.set(r1 - r4, r2 - r4, r1 + r4, r2 + r4);
        Iterator<OnRotateListener> r5 = this.listeners.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onRotate(r10, r9);
        goto L4
    L6:
        invalidate();
    }

    public void addOnRotateListener(OnRotateListener r2) {
        this.listeners.add(r2);
    }

    public RectF getCurrentSelectorBox() {
        return this.selectorBox;
    }

    @FloatRange
    public float getHandRotation() {
        return this.originalDeg;
    }

    public int getSelectorRadius() {
        return this.selectorRadius;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
        drawSelector(r1);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        setHandRotation(getHandRotation());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent r11) {
        int r0 = r11.getActionMasked();
        float r7 = r11.getX();
        float r12 = r11.getY();
        if (r0 == 0) goto L18;
        if (r0 != 1) goto L6;
    L9:
        int r2 = (int) (r7 - this.downX);
        int r3 = (int) (r12 - this.downY);
        if (((r2 * r2) + (r3 * r3)) <= this.scaledTouchSlop) goto L12;
        boolean r4 = true;
    L13:
        this.isInTapRegion = r4;
        boolean r5 = this.changedDuringTouch;
        if (r0 != 1) goto L16;
        boolean r1 = true;
    L17:
        boolean r6 = r5;
    L8:
        boolean r8 = false;
    L19:
        boolean r9 = handleTouchInput(r7, r12, r6, r8, r1) | this.changedDuringTouch;
        this.changedDuringTouch = r9;
        if (r9 == false) goto L25;
        if (r1 == false) goto L25;
        OnActionUpListener r10 = this.onActionUpListener;
        if (r10 == null) goto L25;
        r10.onActionUp(getDegreesFromXY(r7, r12), this.isInTapRegion);
    L25:
        return true;
    L16:
        r1 = false;
        goto L17
    L12:
        r4 = false;
        goto L13
    L6:
        if (r0 == 2) goto L9;
        r1 = false;
        r6 = false;
        goto L8
    L18:
        this.downX = r7;
        this.downY = r12;
        this.isInTapRegion = true;
        this.changedDuringTouch = false;
        r1 = false;
        r6 = false;
        r8 = true;
        goto L19
    }

    public void setAnimateOnTouchUp(boolean r1) {
        this.animatingOnTouchUp = r1;
    }

    public void setCircleRadius(@Dimension int r1) {
        this.circleRadius = r1;
        invalidate();
    }

    public void setHandRotation(@FloatRange float r2) {
        setHandRotation(r2, false);
    }

    public void setHandRotation(@FloatRange float r3, boolean r4) {
        ValueAnimator r0 = this.rotationAnimator;
        if (r0 == null) goto L6;
        r0.cancel();
    L6:
        if (r4 == true) goto L9;
        setHandRotationInternal(r3, false);
        return;
    L9:
        Pair<Float, Float> r5 = getValuesForAnimation(r3);
        ValueAnimator r6 = ValueAnimator.ofFloat(new float[]{((Float) r5.first).floatValue(), ((Float) r5.second).floatValue()});
        this.rotationAnimator = r6;
        r6.setDuration(200);
        this.rotationAnimator.addUpdateListener(new AnonymousClass1(this));
        this.rotationAnimator.addListener(new AnonymousClass2(this));
        this.rotationAnimator.start();
    }

    public void setOnActionUpListener(OnActionUpListener r1) {
        this.onActionUpListener = r1;
    }
}
