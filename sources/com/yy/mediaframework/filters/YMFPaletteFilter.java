package com.yy.mediaframework.filters;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.yy.mediaframework.model.YYMediaSample;

/* JADX INFO: loaded from: classes8.dex */
public class YMFPaletteFilter extends AbstractYYMediaFilter {
    private Bitmap mColorPaletteBitmap;
    private Canvas mColorPaletteCanvas;
    private boolean mColorPaletteInited;
    private int[] mColors;
    VideoLiveFilterContext mFilterContext;
    private Paint mPaint;
    private RectF mRect;
    private Typeface mTypeface;

    public YMFPaletteFilter(VideoLiveFilterContext r2) {
        this.mColors = new int[]{-16777216, -7829368, -1, -65536, -16711936, -16776961, -256, -16711681, -65281};
        this.mFilterContext = r2;
    }

    private void drawColorPaletteToSample(YYMediaSample r15) {
        if (r15.mTextureTarget == 3553) goto L6;
        return;
    L6:
        if (this.mColorPaletteInited == true) goto L8;
        initColorPaletteTools(r15.mWidth, r15.mHeight);
    L8:
        int r0 = this.mColors.length;
        int r2 = r15.mWidth;
        int r3 = r15.mHeight;
        int r4 = r3 / r0;
        int r5 = (r2 / 2) + 0;
        int r6 = (r3 / r0) / 2;
        int r7 = 0;
        int r8 = 0;
    L9:
        if (r7 >= r0) goto L16;
        this.mPaint.setColor(this.mColors[r7]);
        this.mRect.set(0, r8, r2, r4);
        this.mColorPaletteCanvas.drawRect(this.mRect, this.mPaint);
        int r9 = r7 + 1;
        if (r9 >= r0) goto L13;
        this.mPaint.setColor(this.mColors[r9]);
    L13:
        if (r9 != r0) goto L15;
        this.mPaint.setColor(this.mColors[0]);
    L15:
        this.mColorPaletteCanvas.drawText("0x" + Integer.toHexString(this.mColors[r7]).toUpperCase(), r5, r8 + r6, this.mPaint);
        int r10 = r15.mHeight;
        r8 = r8 + (r10 / r0);
        r4 = r4 + (r10 / r0);
        r7 = r9;
        goto L9
    L16:
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r15.mMasterTextureId);
        GLUtils.texImage2D(3553, 0, this.mColorPaletteBitmap, 0);
    }

    private void initColorPaletteTools(int r2, int r3) {
        if (this.mColorPaletteBitmap != null) goto L6;
        this.mColorPaletteBitmap = Bitmap.createBitmap(r2, r3, Bitmap.Config.ARGB_8888);
    L6:
        if (this.mColorPaletteCanvas != null) goto L9;
        this.mColorPaletteCanvas = new Canvas(this.mColorPaletteBitmap);
    L9:
        if (this.mTypeface != null) goto L12;
        this.mTypeface = Typeface.create("sans", 1);
    L12:
        if (this.mPaint != null) goto L15;
        Paint r4 = new Paint();
        this.mPaint = r4;
        r4.setAntiAlias(true);
        this.mPaint.setTypeface(this.mTypeface);
        this.mPaint.setTextSize(20.0f);
    L15:
        if (this.mRect != null) goto L18;
        this.mRect = new RectF();
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        if (this.mColorPaletteInited == false) goto L9;
        Bitmap r0 = this.mColorPaletteBitmap;
        if (r0 == null) goto L7;
        r0.recycle();
    L7:
        this.mColorPaletteBitmap = null;
        this.mColorPaletteCanvas = null;
        this.mRect = null;
        this.mPaint = null;
        this.mColorPaletteInited = false;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        r1.addRef();
        if (this.mFilterContext.getColorChartLiveEnable() == false) goto L5;
        drawColorPaletteToSample(r1);
    L5:
        deliverToDownStream(r1);
        r1.decRef();
        return false;
    }
}
