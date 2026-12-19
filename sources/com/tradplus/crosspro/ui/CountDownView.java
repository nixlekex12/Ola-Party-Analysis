package com.tradplus.crosspro.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class CountDownView extends View {
    private int mBgColor;
    private String mCountDownTimeText;
    private Rect mCountDownTimeTextBounds;
    private int mDuration;
    private Paint.FontMetrics mFontMetrics;
    private int mHeight;
    private Paint mPaint;
    private Paint mPaintBg;
    private Paint mPaintText;
    private int mRadis;
    private RectF mRectF;
    private float mSweepAngle;
    private float mTextSize;
    private float mTextWidth;
    private float mThick;
    private int mUnderRingColor;
    private int mUpProgressColor;
    private int mWidth;

    public CountDownView(Context r2) {
        this(r2, null);
    }

    public CountDownView(Context r1, AttributeSet r2) {
        super(r1, r2);
        init(r1);
    }

    private void init(Context r4) {
        this.mThick = TypedValue.applyDimension(1, 2.0f, r4.getResources().getDisplayMetrics());
        this.mTextSize = TypedValue.applyDimension(2, 13.0f, r4.getResources().getDisplayMetrics());
        this.mBgColor = Color.parseColor("#cc505050");
        this.mUnderRingColor = Color.parseColor("#505050");
        this.mUpProgressColor = -1;
        Paint r5 = new Paint();
        this.mPaint = r5;
        r5.setAntiAlias(true);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mThick);
        Paint r6 = new Paint(this.mPaint);
        this.mPaintBg = r6;
        r6.setColor(this.mBgColor);
        this.mPaintBg.setStyle(Paint.Style.FILL);
        Paint r7 = new Paint();
        this.mPaintText = r7;
        r7.setAntiAlias(true);
        this.mPaintText.setTextSize(this.mTextSize);
        this.mPaintText.setColor(this.mUpProgressColor);
        this.mRectF = new RectF();
        this.mCountDownTimeTextBounds = new Rect();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r9) {
        super.onDraw(r9);
        r9.drawCircle(this.mRectF.centerX(), this.mRectF.centerY(), this.mRadis, this.mPaintBg);
        this.mPaint.setColor(this.mUnderRingColor);
        r9.drawArc(this.mRectF, 0.0f, 360.0f, false, this.mPaint);
        this.mPaint.setColor(this.mUpProgressColor);
        r9.drawArc(this.mRectF, -90.0f, this.mSweepAngle, false, this.mPaint);
        if (TextUtils.isEmpty(this.mCountDownTimeText) == true) goto L6;
        Paint r0 = this.mPaintText;
        String r1 = this.mCountDownTimeText;
        r0.getTextBounds(r1, 0, r1.length(), this.mCountDownTimeTextBounds);
        this.mTextWidth = this.mPaintText.measureText(this.mCountDownTimeText);
        this.mFontMetrics = this.mPaintText.getFontMetrics();
        String r2 = this.mCountDownTimeText;
        float r3 = this.mRectF.centerX() - (this.mTextWidth / 2.0f);
        float r4 = this.mRectF.centerY();
        Paint.FontMetrics r5 = this.mFontMetrics;
        float r6 = r5.bottom;
        r9.drawText(r2, r3, r4 + (((r6 - r5.top) / 2.0f) - r6), this.mPaintText);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        this.mWidth = r2;
        this.mHeight = r3;
        float r6 = this.mThick * 0.5f;
        float r0 = 0.0f + r6;
        this.mRectF.set(r0, r0, r2 - r6, r3 - r6);
        this.mRadis = ((int) this.mRectF.width()) >> 1;
    }

    public void refresh(int r6) {
        this.mSweepAngle = ((r6 * 1.0f) / this.mDuration) * 360.0f;
        this.mCountDownTimeText = ((int) Math.ceil(((double) (this.mDuration - r6)) / 1000.0d)) + "";
        invalidate();
    }

    public void setDuration(int r2) {
        this.mDuration = r2;
        this.mCountDownTimeText = (r2 / 1000) + "";
    }

    public void setDuration(String r1) {
        this.mCountDownTimeText = r1;
    }
}
