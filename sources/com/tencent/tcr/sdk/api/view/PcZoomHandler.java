package com.tencent.tcr.sdk.api.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.component.utils.d;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class PcZoomHandler implements View.OnTouchListener {
    private float downX1;
    private float downX2;
    private float downY1;
    private float downY2;
    private float mMaxScale;
    private float mMinScale;
    private boolean mNeedPivoted;
    private Rect mPinchOffset;
    private boolean mPressSecondFinger;
    private float mSpacing;
    private boolean mStartScaled;
    private final PcTouchListener mTouchHandler;
    private View mView;
    private ZoomListener mZoomListener;

    public interface ZoomListener {
        void onPivot(float r1, float r2);

        void onZoom(float r1);
    }

    public PcZoomHandler(PcTouchListener r3) {
        this.mMinScale = 1.0f;
        this.mMaxScale = 5.0f;
        this.mPressSecondFinger = false;
        this.downX1 = 0.0f;
        this.downX2 = 0.0f;
        this.downY1 = 0.0f;
        this.downY2 = 0.0f;
        this.mNeedPivoted = false;
        this.mStartScaled = false;
        this.mPinchOffset = new Rect();
        this.mTouchHandler = r3;
    }

    private void doScalingView(@NonNull View r7, @NonNull MotionEvent r8) {
        int r0 = r8.getAction() & 255;
        if (r0 != 1) goto L5;
        this.downX1 = 0.0f;
        this.downY1 = 0.0f;
        this.downX2 = 0.0f;
        this.downY2 = 0.0f;
    L20:
        resetPressState();
        return;
    L5:
        if (r0 == 2) goto L17;
        boolean r3 = false;
        if (r0 != 5) goto L9;
        this.mPressSecondFinger = true;
        this.mSpacing = getSpacing(r8);
        this.downX1 = r8.getX(0);
        this.downX2 = r8.getX(1);
        this.downY1 = r8.getY(0);
        this.downY2 = r8.getY(1);
        if (Math.abs(r7.getScaleX() - 1.0f) >= 1.0E-4d) goto L14;
        r3 = true;
    L14:
        if (r3 == false) goto L23;
        this.mNeedPivoted = true;
        return;
    L23:
        return;
    L9:
        if (r0 == 6) goto L20;
        d.a("PcZoomHandler", String.format(Locale.ENGLISH, "do not handle doScalingView for event:%s", new Object[]{r8}));
        return;
    L17:
        if (this.mPressSecondFinger == false) goto L25;
        this.mTouchHandler.resetTouch();
        doingPivot(r7, r8);
        return;
    }

    private void doingPivot(@NonNull View r11, MotionEvent r12) {
        float r0 = getSpacing(r12) - this.mSpacing;
        float r1 = r0 / r11.getWidth();
        if (r0 < 0.0f) goto L5;
    L7:
        float r2 = r1 + r11.getScaleX();
        if (r0 <= 100.0f) goto L10;
        boolean r5 = true;
    L12:
        if (r0 < (-100.0f)) goto L14;
    L18:
        boolean r3 = false;
    L19:
        if (r5 == true) goto L21;
        if (r3 == true) goto L21;
    L23:
        if (this.mStartScaled == false) goto L30;
        if (this.mNeedPivoted == false) goto L28;
        if (r0 <= 100.0f) goto L28;
        setPivot(r11, (r12.getX(0) + r12.getX(1)) / 2.0f, (r12.getY(0) + r12.getY(1)) / 2.0f);
        this.mNeedPivoted = false;
    L28:
        setScale(r11, Math.min(Math.max(r2, this.mMinScale), this.mMaxScale));
        return;
    L30:
        if (r11.getScaleX() <= 1.0f) goto L34;
        setSelfPivot(r11, -((((r12.getX(0) + r12.getX(1)) - this.downX1) - this.downX2) / 2.0f), -((((r12.getY(0) + r12.getY(1)) - this.downY1) - this.downY2) / 2.0f));
        return;
    L34:
        return;
    L21:
        this.mStartScaled = true;
        goto L23
    L14:
        if (r11.getScaleX() <= 1.1d) goto L18;
        if (r11.getScaleY() <= 1.1d) goto L18;
        r3 = true;
        goto L19
    L10:
        r5 = false;
        goto L12
    L5:
        if (Math.abs(r1) <= 0.01f) goto L7;
        r1 = (float) (((double) r1) * 1.5d);
        goto L7
    }

    private float getSpacing(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r2;
        float r6 = r3 - r4;
        return (float) Math.sqrt((r5 * r5) + (r6 * r6));
    }

    private float getSpacing(@NonNull MotionEvent r5) {
        return getSpacing(r5.getX(0), r5.getX(1), r5.getY(0), r5.getY(1));
    }

    private void resetPressState() {
        if (this.mPressSecondFinger == false) goto L5;
        this.mTouchHandler.resetTouch();
        this.mStartScaled = false;
    L5:
        this.mPressSecondFinger = false;
    }

    private void setPivot(@NonNull View r1, float r2, float r3) {
        r1.setPivotX(r2);
        r1.setPivotY(r3);
        ZoomListener r4 = this.mZoomListener;
        if (r4 == null) goto L6;
        r4.onPivot(r2, r3);
        return;
    }

    private void setScale(@Nullable View r1, float r2) {
        if (r1 == null) goto L4;
        r1.setScaleX(r2);
        r1.setScaleY(r2);
    L4:
        ZoomListener r3 = this.mZoomListener;
        if (r3 == null) goto L8;
        r3.onZoom(r2);
        return;
    }

    private void setSelfPivot(@NonNull View r7, float r8, float r9) {
        float r0 = r7.getPivotX() + r8;
        float r10 = r7.getPivotY() + r9;
        int r11 = r7.getWidth() + this.mPinchOffset.right;
        int r1 = r7.getHeight();
        Rect r2 = this.mPinchOffset;
        int r3 = r1 + r2.bottom;
        if (r0 >= 0.0f) goto L8;
        if (r10 >= 0.0f) goto L8;
        r0 = Math.max(-r2.left, r0);
        r10 = Math.max(-this.mPinchOffset.top, r10);
    L27:
        if (r0 == r7.getPivotX()) goto L29;
    L30:
        setPivot(r7, r0, r10);
        return;
    L29:
        if (r10 != r7.getPivotY()) goto L30;
        return;
    L8:
        if (r0 > 0.0f) goto L10;
    L14:
        if (r0 < 0.0f) goto L16;
    L20:
        float r12 = r11;
        if (r0 <= r12) goto L23;
        r0 = r12;
    L23:
        float r13 = r3;
        if (r10 <= r13) goto L27;
    L25:
        r10 = r13;
        goto L27
    L16:
        if (r10 <= 0.0f) goto L20;
        r0 = Math.min(Math.max(-r2.left, r0), 0.0f);
        r13 = r3;
        if (r10 <= r13) goto L27;
    L10:
        if (r10 >= 0.0f) goto L14;
        r10 = Math.max(-r2.top, r10);
        float r14 = r11;
        if (r0 <= r14) goto L27;
        r0 = r14;
        goto L27
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r3, MotionEvent r4) {
        if (r4.getPointerCount() <= 1) goto L6;
        doScalingView(r3, r4);
        this.mView = r3;
        return true;
    L6:
        return false;
    }

    public void resetZoom() {
        Rect r0 = this.mPinchOffset;
        setZoomOffset(new Rect());
        setScale(this.mView, 1.0f);
        this.mPinchOffset = r0;
    }

    public void setZoomListener(ZoomListener r1) {
        this.mZoomListener = r1;
    }

    public void setZoomOffset(Rect r1) {
        this.mPinchOffset = r1;
    }

    public void setZoomRatio(float r3, float r4) {
        if (r3 > 0.0f) goto L5;
    L7:
        d.g("PcZoomHandler", "scaling range[" + r3 + "," + r4 + "]");
        return;
    L5:
        if (r4 <= 1.0f) goto L7;
        this.mMinScale = r3;
        this.mMaxScale = r4;
        goto L7
    }
}
