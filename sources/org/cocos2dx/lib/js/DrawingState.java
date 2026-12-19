package org.cocos2dx.lib.js;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes12.dex */
public class DrawingState {
    public Path clippingPath;
    public Matrix clippingTransform;
    public int direction;
    public DrawingStyle fillStyle;
    public String fontName;
    public float fontSize;
    public float globalAlpha;
    public PorterDuff.Mode globalCompositeOperationMode;
    public String globalCompositeOperationStr;
    public boolean imageSmoothingEnabled;
    public boolean isBoldFont;
    public boolean isOriginClipPath;
    public Paint.Cap lineCap;
    public String lineCapStr;
    public float lineDashOffset;
    public Paint.Join lineJoin;
    public String lineJoinStr;
    public Path linePath;
    public float lineWidth;
    public float miterLimit;
    public float shadowBlur;
    public int shadowColor;
    public float shadowOffsetX;
    public float shadowOffsetY;
    public DrawingStyle strokeStyle;
    public int textAlign;
    public String textAlignStr;
    public int textBaseline;
    public String textBaselineStr;
    public Matrix transform;

    public DrawingState() {
        this.linePath = new Path();
        this.transform = new Matrix();
        this.clippingTransform = null;
        this.isOriginClipPath = false;
        this.strokeStyle = new DrawingStyle();
        this.fillStyle = new DrawingStyle();
        this.globalAlpha = 1.0f;
        this.lineWidth = 1.0f;
        this.lineCap = Paint.Cap.BUTT;
        this.lineJoin = Paint.Join.MITER;
        this.miterLimit = 10.0f;
        this.lineDashOffset = 0.0f;
        this.shadowOffsetX = 0.0f;
        this.shadowOffsetY = 0.0f;
        this.shadowBlur = 0.0f;
        this.shadowColor = 0;
        this.globalCompositeOperationMode = PorterDuff.Mode.SRC_OVER;
        this.fontName = "sans-serif";
        this.fontSize = 10.0f;
        this.isBoldFont = false;
        this.textAlign = 0;
        this.textBaseline = 3;
        this.direction = 2;
        this.imageSmoothingEnabled = true;
        this.lineJoinStr = "miter";
        this.lineCapStr = "butt";
        this.textAlignStr = "start";
        this.textBaselineStr = "alphabetic";
        this.globalCompositeOperationStr = "source-over";
    }

    public DrawingState(DrawingState r4) {
        this.linePath = new Path();
        this.transform = new Matrix();
        this.clippingTransform = null;
        this.isOriginClipPath = false;
        this.strokeStyle = new DrawingStyle();
        this.fillStyle = new DrawingStyle();
        this.globalAlpha = 1.0f;
        this.lineWidth = 1.0f;
        this.lineCap = Paint.Cap.BUTT;
        this.lineJoin = Paint.Join.MITER;
        this.miterLimit = 10.0f;
        this.lineDashOffset = 0.0f;
        this.shadowOffsetX = 0.0f;
        this.shadowOffsetY = 0.0f;
        this.shadowBlur = 0.0f;
        this.shadowColor = 0;
        this.globalCompositeOperationMode = PorterDuff.Mode.SRC_OVER;
        this.fontName = "sans-serif";
        this.fontSize = 10.0f;
        this.isBoldFont = false;
        this.textAlign = 0;
        this.textBaseline = 3;
        this.direction = 2;
        this.imageSmoothingEnabled = true;
        this.lineJoinStr = "miter";
        this.lineCapStr = "butt";
        this.textAlignStr = "start";
        this.textBaselineStr = "alphabetic";
        this.globalCompositeOperationStr = "source-over";
        if (r4.linePath == null) goto L5;
        this.linePath = new Path(r4.linePath);
    L5:
        this.transform = new Matrix(r4.transform);
        if (r4.clippingPath == null) goto L9;
        this.clippingPath = new Path(r4.clippingPath);
    L9:
        if (r4.clippingTransform == null) goto L11;
        this.clippingTransform = new Matrix(r4.clippingTransform);
    L11:
        this.isOriginClipPath = false;
        this.strokeStyle = new DrawingStyle(r4.strokeStyle);
        this.fillStyle = new DrawingStyle(r4.fillStyle);
        this.globalAlpha = r4.globalAlpha;
        this.lineWidth = r4.lineWidth;
        this.lineCap = r4.lineCap;
        this.lineJoin = r4.lineJoin;
        this.miterLimit = r4.miterLimit;
        this.lineDashOffset = r4.lineDashOffset;
        this.shadowOffsetX = r4.shadowOffsetX;
        this.shadowOffsetY = r4.shadowOffsetY;
        this.shadowBlur = r4.shadowBlur;
        this.shadowColor = r4.shadowColor;
        this.globalCompositeOperationMode = r4.globalCompositeOperationMode;
        this.fontName = r4.fontName;
        this.fontSize = r4.fontSize;
        this.isBoldFont = r4.isBoldFont;
        this.textAlign = r4.textAlign;
        this.textBaseline = r4.textBaseline;
        this.direction = r4.direction;
        this.imageSmoothingEnabled = r4.imageSmoothingEnabled;
    }

    public void reset() {
        this.linePath.reset();
        this.transform.reset();
        this.clippingPath = null;
        this.clippingTransform = null;
        this.isOriginClipPath = false;
        this.strokeStyle.reset();
        this.fillStyle.reset();
        this.globalAlpha = 1.0f;
        this.lineWidth = 1.0f;
        this.lineCap = Paint.Cap.BUTT;
        this.lineJoin = Paint.Join.MITER;
        this.miterLimit = 10.0f;
        this.lineDashOffset = 0.0f;
        this.shadowOffsetX = 0.0f;
        this.shadowOffsetY = 0.0f;
        this.shadowBlur = 0.0f;
        this.shadowColor = 0;
        this.globalCompositeOperationMode = PorterDuff.Mode.SRC_OVER;
        this.fontName = "sans-serif";
        this.fontSize = 10.0f;
        this.isBoldFont = false;
        this.textAlign = 0;
        this.textBaseline = 3;
        this.direction = 2;
        this.imageSmoothingEnabled = true;
    }
}
