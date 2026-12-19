package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.applovin.impl.r3;
import com.applovin.sdk.AppLovinSdkUtils;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinStarRatingView extends View {
    private static final Paint emptyStarPaint = null;
    private static final Paint filledStarPaint = null;
    private final float interStarsSpacingDp;
    private final float paddingDp;
    private float sideLength;
    private final Double starRating;

    static {
        emptyStarPaint = new Paint(1);
        filledStarPaint = new Paint(1);
    }

    public AppLovinStarRatingView(Double r2, Context r3) {
        super(r3);
        this.starRating = r2;
        this.paddingDp = AppLovinSdkUtils.dpToPx(r3, 2);
        this.interStarsSpacingDp = AppLovinSdkUtils.dpToPx(r3, 2);
        setupPaints();
    }

    private void drawEmptyStars(Canvas r2, Path r3) {
        r2.drawPath(r3, emptyStarPaint);
    }

    private void drawFilledStars(Canvas r10, Path r11) {
        if (this.starRating.doubleValue() != 0.0d) goto L5;
        return;
    L5:
        float r0 = (float) roundUpToNearestHalfInt(this.starRating.doubleValue());
        float r2 = r0 / 5.0f;
        float r1 = (float) (((double) this.paddingDp) + (Math.ceil(r0 - 1.0f) * ((double) this.interStarsSpacingDp)));
        r10.clipPath(r11);
        r10.drawRect(new RectF(0.0f, 0.0f, r1 + ((r2 * 5.0f) * this.sideLength), getHeight()), filledStarPaint);
    }

    private Path getCombinedPathForAllStarsWithSide(float r9) {
        PointF r0 = new PointF(0.0f, this.paddingDp);
        float r1 = r0.x + this.paddingDp;
        Path r2 = new Path();
        int r3 = 0;
    L4:
        if (r3 >= 5) goto L6;
        float r5 = r0.y;
        Path r4 = getStarPath(new RectF(r1, r5, r1 + r9, r5 + r9));
        r1 = r1 + (this.interStarsSpacingDp + r9);
        r2.addPath(r4);
        r3 = r3 + 1;
        goto L4
    L6:
        return r2;
    }

    private static float getDistanceBetweenPoints(PointF r4, PointF r5) {
        return (float) Math.sqrt(Math.pow(r4.x - r5.x, 2.0d) + Math.pow(r4.y - r5.y, 2.0d));
    }

    private static PointF getMidpointBetweenPoints(PointF r8, PointF r9) {
        float r0 = r9.x - r8.x;
        float r10 = r9.y - r8.y;
        return new PointF((float) (((double) r8.x) + (((double) r0) * 0.5d)), (float) (((double) r8.y) + (((double) r10) * 0.5d)));
    }

    private Path getStarPath(RectF r9) {
        PointF r0 = new PointF(r9.centerX(), r9.centerY());
        List<PointF> r10 = getStarPointsOnACircle(r0, (float) (((double) r9.width()) * 0.5d), 4.712389f);
        int r1 = 0;
        PointF r2 = r10.get(0);
        PointF r3 = getMidpointBetweenPoints(r2, r10.get(1));
        List<PointF> r4 = getStarPointsOnACircle(r0, getDistanceBetweenPoints(r0, r3) - ((float) (((double) getDistanceBetweenPoints(r2, r3)) / Math.tan(0.9424778f))), 5.340708f);
        Path r5 = new Path();
        r5.moveTo(r2.x, r2.y);
    L4:
        if (r1 >= 5) goto L6;
        PointF r6 = r10.get(r1);
        PointF r7 = r4.get(r1);
        r5.lineTo(r6.x, r6.y);
        r5.lineTo(r7.x, r7.y);
        r1 = r1 + 1;
        goto L4
    L6:
        r5.close();
        return r5;
    }

    private List<PointF> getStarPointsOnACircle(PointF r13, float r14, float r15) {
        float r2 = 6.2831855f / 5;
        ArrayList r1 = new ArrayList(5);
        int r3 = 0;
    L3:
        if (r3 >= 5) goto L5;
        double r6 = r14;
        double r8 = r15;
        r1.add(new PointF((float) (((double) r13.x) + (Math.cos(r8) * r6)), (float) (((double) r13.y) + (r6 * Math.sin(r8)))));
        r15 = r15 + r2;
        r3 = r3 + 1;
        goto L3
    L5:
        return r1;
    }

    private double getTotalHorizontalSpacing() {
        return (this.paddingDp * 2.0f) + (this.interStarsSpacingDp * 4.0f);
    }

    private double roundUpToNearestHalfInt(double r3) {
        return Math.ceil(r3 * 2.0d) / 2.0d;
    }

    private void setupPaints() {
        Paint r0 = emptyStarPaint;
        r0.setColor(r3.a(R.color.applovin_sdk_starColor, getContext()));
        r0.setStyle(Paint.Style.STROKE);
        r0.setStrokeWidth(0.5f);
        Paint r1 = filledStarPaint;
        r1.setColor(r3.a(R.color.applovin_sdk_starColor, getContext()));
        r1.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        if (this.starRating != null) goto L5;
        return;
    L5:
        float r0 = (float) Math.min((((double) getWidth()) - getTotalHorizontalSpacing()) / 5.0d, getHeight() - (this.paddingDp * 2.0f));
        this.sideLength = r0;
        if (r0 > 0.0f) goto L8;
        return;
    L8:
        Path r1 = getCombinedPathForAllStarsWithSide(r0);
        drawEmptyStars(r7, r1);
        drawFilledStars(r7, r1);
    }
}
