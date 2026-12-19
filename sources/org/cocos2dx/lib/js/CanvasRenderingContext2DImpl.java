package org.cocos2dx.lib.js;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.HashMap;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class CanvasRenderingContext2DImpl {
    private static Paint sClearRectPaint;
    private static Paint sDebugRectPaint;
    private static boolean sIsDebugRectEnabled;
    private static HashMap<String, Typeface> sTypefaceCache;
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private DrawingStateManager mDrawingStateManager;
    private Paint mImagePaint;
    private Paint mLinePaint;
    private Shader mOriShapeShader;
    private Shader mOriTextShader;
    private TextPaint mTextPaint;

    public class Point {
        public final /* synthetic */ CanvasRenderingContext2DImpl this$0;
        public float x;
        public float y;

        public Point(CanvasRenderingContext2DImpl r1) {
            this.this$0 = r1;
            this.y = 0.0f;
            this.x = 0.0f;
        }

        public Point(CanvasRenderingContext2DImpl r1, float r2, float r3) {
            this.this$0 = r1;
            this.x = r2;
            this.y = r3;
        }

        public Point(CanvasRenderingContext2DImpl r1, Point r2) {
            this.this$0 = r1;
            this.x = r2.x;
            this.y = r2.y;
        }

        public void set(float r1, float r2) {
            this.x = r1;
            this.y = r2;
        }
    }

    public class Size {
        public float height;
        public final /* synthetic */ CanvasRenderingContext2DImpl this$0;
        public float width;

        public Size(CanvasRenderingContext2DImpl r1) {
            this.this$0 = r1;
            this.width = 0.0f;
            this.height = 0.0f;
        }

        public Size(CanvasRenderingContext2DImpl r1, float r2, float r3) {
            this.this$0 = r1;
            this.width = r2;
            this.height = r3;
        }
    }

    static {
        Paint r0 = new Paint();
        sClearRectPaint = r0;
        r0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        sTypefaceCache = new HashMap();
    }

    private CanvasRenderingContext2DImpl() {
        Canvas r0 = new Canvas();
        this.mCanvas = r0;
        r0.save();
        this.mDrawingStateManager = new DrawingStateManager();
    }

    private void _drawImage(Bitmap r8, int r9, int r10, int r11) {
        this.mCanvas.save();
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        if (r0.clippingPath == null) goto L7;
        Matrix r1 = r0.clippingTransform;
        if (r1 == null) goto L7;
        this.mCanvas.setMatrix(r1);
        this.mCanvas.clipPath(r0.clippingPath);
    L7:
        this.mCanvas.setMatrix(r0.transform);
        if (this.mImagePaint != null) goto L10;
        this.mImagePaint = new Paint();
    L10:
        this.mImagePaint.setXfermode(new PorterDuffXfermode(r0.globalCompositeOperationMode));
        if (r11 != 0) goto L13;
        this.mCanvas.drawBitmap(r8, r9, r10, this.mImagePaint);
    L14:
        this.mCanvas.restore();
        return;
    L13:
        this.mCanvas.drawRect(r9, r10, r9 + this.mBitmap.getWidth(), r10 + this.mBitmap.getHeight(), createPaintByRepetition(r8, r11));
        goto L14
    }

    private void _drawImage(Bitmap r9, int r10, int r11, int r12, int r13, int r14) {
        this.mCanvas.save();
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        if (r0.clippingPath == null) goto L7;
        Matrix r1 = r0.clippingTransform;
        if (r1 == null) goto L7;
        this.mCanvas.setMatrix(r1);
        this.mCanvas.clipPath(r0.clippingPath);
    L7:
        this.mCanvas.setMatrix(r0.transform);
        if (this.mImagePaint != null) goto L10;
        this.mImagePaint = new Paint();
    L10:
        this.mImagePaint.setXfermode(new PorterDuffXfermode(r0.globalCompositeOperationMode));
        if (r14 != 0) goto L13;
        this.mCanvas.drawBitmap(r9, new Rect(0, 0, r9.getWidth(), r9.getHeight()), new Rect(r10, r11, r12 + r10, r13 + r11), this.mImagePaint);
    L14:
        this.mCanvas.restore();
        return;
    L13:
        this.mCanvas.drawRect(r10, r11, r12, r13, createPaintByRepetition(r9, r14));
        goto L14
    }

    private void _drawImage(Bitmap r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        this.mCanvas.save();
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        if (r0.clippingPath == null) goto L7;
        Matrix r1 = r0.clippingTransform;
        if (r1 == null) goto L7;
        this.mCanvas.setMatrix(r1);
        this.mCanvas.clipPath(r0.clippingPath);
    L7:
        this.mCanvas.setMatrix(r0.transform);
        if (this.mImagePaint != null) goto L10;
        this.mImagePaint = new Paint();
    L10:
        this.mImagePaint.setXfermode(new PorterDuffXfermode(r0.globalCompositeOperationMode));
        if (r13 != 0) goto L13;
        this.mCanvas.drawBitmap(r4, new Rect(r5, r6, r7 + r5, r8 + r6), new Rect(r9, r10, r11 + r9, r12 + r10), this.mImagePaint);
    L14:
        this.mCanvas.restore();
        return;
    L13:
        this.mCanvas.drawRect(r9, r10, r9 + r11, r10 + r12, createPaintByRepetition(r4, r13));
        goto L14
    }

    private void arcJNI(float r8, float r9, float r10, float r11, float r12, boolean r13) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        RectF r1 = new RectF(r8 - r10, r9 - r10, r8 + r10, r9 + r10);
        if (r13 == true) goto L5;
        float r14 = r12 - r11;
    L6:
        float r15 = radiansToDegrees(r11) % 360.0f;
        float r16 = radiansToDegrees(r14);
        if (r16 >= 0.0f) goto L9;
        float r17 = Math.max(-360.0f, r16);
    L11:
        if (r17 <= (-360.0f)) goto L17;
        if (r17 >= 360.0f) goto L17;
        r0.linePath.arcTo(r1, r15, r17);
        return;
    L17:
        if (r17 <= 0.0f) goto L19;
        Path.Direction r18 = Path.Direction.CW;
    L20:
        r0.linePath.addCircle(r8, r9, r10, r18);
        return;
    L19:
        r18 = Path.Direction.CCW;
        goto L20
    L9:
        r17 = Math.min(360.0f, r16);
        goto L11
    L5:
        r14 = r11 - r12;
        r11 = r12;
        goto L6
    }

    private void beginPathJNI() {
        this.mDrawingStateManager.getCurrentDrawingState().linePath.reset();
    }

    private void bezierCurveToJNI(float r9, float r10, float r11, float r12, float r13, float r14) {
        this.mDrawingStateManager.getCurrentDrawingState().linePath.cubicTo(r9, r10, r11, r12, r13, r14);
    }

    private void clearRectJNI(float r9, float r10, float r11, float r12) {
        this.mCanvas.setMatrix(this.mDrawingStateManager.getCurrentDrawingState().transform);
        this.mCanvas.drawRect(r9, r10, r9 + r11, r10 + r12, sClearRectPaint);
        drawDebugRect();
    }

    public static void clearTypefaceCache() {
        sTypefaceCache.clear();
    }

    private void clipJNI() {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        Path r1 = r0.linePath;
        if (r1 != null) goto L5;
        r0.clippingPath = null;
        r0.clippingTransform = null;
        boolean r2 = false;
    L6:
        r0.isOriginClipPath = r2;
        return;
    L5:
        r0.clippingPath = r1;
        r0.linePath = new Path(r0.linePath);
        r0.clippingPath.close();
        r0.clippingTransform = r0.transform;
        r2 = true;
        goto L6
    }

    private void closePathJNI() {
        this.mDrawingStateManager.getCurrentDrawingState().linePath.close();
    }

    private static int colorFromARGB(float r2, float r3, float r4, float r5) {
        return (((((int) ((r2 * 255.0f) + 0.5f)) << 24) | (((int) ((r3 * 255.0f) + 0.5f)) << 16)) | (((int) ((r4 * 255.0f) + 0.5f)) << 8)) | ((int) ((r5 * 255.0f) + 0.5f));
    }

    private Point convertDrawPoint(Point r6, String r7) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        Point r1 = new Point(this, r6);
        Size r8 = measureTextReturnSize(r7);
        int r9 = r0.textAlign;
        if (r9 != 1) goto L7;
        float r10 = r1.x;
        float r4 = r8.width / 2.0f;
    L5:
        r1.x = r10 - r4;
    L9:
        int r11 = r0.textBaseline;
        if (r11 != 0) goto L13;
        float r2 = r1.y;
        float r12 = r8.height;
    L12:
        r1.y = r2 + r12;
    L16:
        if (r11 == 3) goto L18;
        r1.y -= this.mTextPaint.getFontMetrics().descent;
    L18:
        return r1;
    L13:
        if (r11 != 1) goto L16;
        r2 = r1.y;
        r12 = r8.height / 2.0f;
        goto L12
    L7:
        if (r9 != 2) goto L9;
        r10 = r1.x;
        r4 = r8.width;
        goto L5
    }

    private Bitmap createBitMapFromByteArray(byte[] r10, int r11, int r12) {
        int r0 = r10.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        int r2 = r1 + 3;
        byte r3 = r10[r2];
        int r4 = r1 + 2;
        r10[r2] = r10[r4];
        int r5 = r1 + 1;
        r10[r4] = r10[r5];
        r10[r5] = r10[r1];
        r10[r1] = r3;
        r1 = r1 + 4;
        goto L3
    L5:
        IntBuffer r13 = ByteBuffer.wrap(r10).order(ByteOrder.BIG_ENDIAN).asIntBuffer();
        int[] r6 = new int[r13.remaining()];
        r13.get(r6);
        Bitmap r14 = Bitmap.createBitmap(r11, r12, Bitmap.Config.ARGB_8888);
        r14.setPixels(r6, 0, r11, 0, 0, r11, r12);
        return r14;
    }

    private Paint createPaintByRepetition(Bitmap r3, int r4) {
        if (r4 != 1) goto L6;
        Shader.TileMode r0 = Shader.TileMode.REPEAT;
        BitmapShader r5 = new BitmapShader(r3, r0, r0);
    L12:
        Paint r6 = new Paint();
        r6.setShader(r5);
        r6.setXfermode(new PorterDuffXfermode(this.mDrawingStateManager.getCurrentDrawingState().globalCompositeOperationMode));
        return r6;
    L6:
        if (r4 != 2) goto L9;
        r5 = new BitmapShader(r3, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
        goto L12
    L9:
        if (r4 != 3) goto L11;
        r5 = new BitmapShader(r3, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT);
        goto L12
    L11:
        Log.w("drawImageJNI", "undefined repetition mode: " + r4);
        Shader.TileMode r1 = Shader.TileMode.CLAMP;
        r5 = new BitmapShader(r3, r1, r1);
        goto L12
    }

    private void createTextPaintIfNeeded() {
        if (this.mTextPaint != null) goto L5;
        TextPaint r0 = new TextPaint();
        this.mTextPaint = r0;
        this.mOriTextShader = r0.getShader();
    L5:
        updateTextPaintInfo();
    }

    private void drawDebugRect() {
        if (sIsDebugRectEnabled == true) goto L6;
        return;
    L6:
        if (sDebugRectPaint != null) goto L9;
        Paint r0 = new Paint();
        sDebugRectPaint = r0;
        r0.setColor(Color.argb(255, 255, 0, 0));
        sDebugRectPaint.setStyle(Paint.Style.STROKE);
        sDebugRectPaint.setStrokeWidth(1.0f);
    L9:
        if (this.mBitmap == null) goto L11;
        this.mCanvas.drawRect(new Rect(0, 0, this.mBitmap.getWidth() - 1, this.mBitmap.getHeight() - 1), sDebugRectPaint);
        return;
    L11:
        Log.e("CanvasContext2D", "drawDebugRect, mBitmap is null");
    }

    private void drawImageJNI(CanvasRenderingContext2DImpl r1, int r2, int r3, int r4) {
        _drawImage(r1.mBitmap, r2, r3, r4);
    }

    private void drawImageJNI(CanvasRenderingContext2DImpl r8, int r9, int r10, int r11, int r12, int r13) {
        _drawImage(r8.mBitmap, r9, r10, r11, r12, r13);
    }

    private void drawImageJNI(CanvasRenderingContext2DImpl r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21) {
        _drawImage(r12.mBitmap, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    private void drawImageJNI(byte[] r4, int r5, int r6, int r7, int r8, int r9) {
        Bitmap r0 = createBitMapFromByteArray(r4, r5, r6);     // Catch: Exception -> L4
        _drawImage(r0, r7, r8, r9);     // Catch: Exception -> L4
        r0.recycle();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("CanvasContext2D", "drawImageJNI: dataLen: " + r4.length + ", width: " + r5 + ", height: " + r6 + ", dx: " + r7 + ", dy: " + r8 + ", repetition: " + r9);
        e.printStackTrace();
    }

    private void drawImageJNI(byte[] r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        Bitmap r16 = createBitMapFromByteArray(r8, r9, r10);
        _drawImage(r16, r11, r12, r13, r14, r15);
        r16.recycle();
    }

    private void drawImageJNI(byte[] r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24) {
        Bitmap r11 = createBitMapFromByteArray(r13, r14, r15);
        _drawImage(r11, r16, r17, r18, r19, r20, r21, r22, r23, r24);
        r11.recycle();
    }

    private void fillJNI() {
        if (this.mLinePaint != null) goto L5;
        Paint r0 = new Paint();
        this.mLinePaint = r0;
        this.mOriShapeShader = r0.getShader();
    L5:
        DrawingState r1 = this.mDrawingStateManager.getCurrentDrawingState();
        this.mCanvas.save();
        r1.fillStyle.apply(this.mLinePaint, r1.globalAlpha, this.mOriShapeShader);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStrokeJoin(r1.lineJoin);
        this.mLinePaint.setStrokeCap(r1.lineCap);
        this.mLinePaint.setStyle(Paint.Style.FILL);
        this.mLinePaint.setXfermode(new PorterDuffXfermode(r1.globalCompositeOperationMode));
        if (r1.clippingPath == null) goto L10;
        Matrix r2 = r1.clippingTransform;
        if (r2 == null) goto L10;
        this.mCanvas.setMatrix(r2);
        this.mCanvas.clipPath(r1.clippingPath);
    L10:
        this.mCanvas.setMatrix(r1.transform);
        Path r3 = r1.clippingPath;
        if (r3 != null) goto L13;
    L15:
        this.mCanvas.drawPath(r1.linePath, this.mLinePaint);
        this.mCanvas.restore();
        return;
    L13:
        if (r1.isOriginClipPath == false) goto L15;
        this.mCanvas.drawPath(r3, this.mLinePaint);
        goto L15
    }

    private void fillRectJNI(float r6, float r7, float r8, float r9) {
        if (this.mLinePaint != null) goto L5;
        Paint r0 = new Paint();
        this.mLinePaint = r0;
        this.mOriShapeShader = r0.getShader();
    L5:
        this.mCanvas.save();
        DrawingState r1 = this.mDrawingStateManager.getCurrentDrawingState();
        r1.fillStyle.apply(this.mLinePaint, r1.globalAlpha, this.mOriShapeShader);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStrokeJoin(r1.lineJoin);
        this.mLinePaint.setStrokeCap(r1.lineCap);
        this.mLinePaint.setStyle(Paint.Style.FILL);
        this.mLinePaint.setXfermode(new PorterDuffXfermode(r1.globalCompositeOperationMode));
        if (r1.clippingPath == null) goto L10;
        Matrix r2 = r1.clippingTransform;
        if (r2 == null) goto L10;
        this.mCanvas.setMatrix(r2);
        this.mCanvas.clipPath(r1.clippingPath);
    L10:
        this.mCanvas.setMatrix(r1.transform);
        Path r3 = new Path();
        r3.moveTo(r6, r7);
        float r10 = r9 + r7;
        r3.lineTo(r6, r10);
        float r11 = r6 + r8;
        r3.lineTo(r11, r10);
        r3.lineTo(r11, r7);
        r3.close();
        this.mCanvas.drawPath(r3, this.mLinePaint);
        this.mCanvas.restore();
    }

    private void fillTextJNI(String r5, float r6, float r7, float r8) {
        createTextPaintIfNeeded();
        DrawingState r9 = this.mDrawingStateManager.getCurrentDrawingState();
        r9.fillStyle.apply(this.mTextPaint, r9.globalAlpha, this.mOriTextShader);
        this.mTextPaint.setStyle(Paint.Style.FILL);
        this.mTextPaint.setXfermode(new PorterDuffXfermode(r9.globalCompositeOperationMode));
        Point r10 = convertDrawPoint(new Point(this, r6, r7), r5);
        float r11 = r10.y;
        if (r9.clippingPath == null) goto L7;
        Matrix r0 = r9.clippingTransform;
        if (r0 == null) goto L7;
        this.mCanvas.setMatrix(r0);
        this.mCanvas.clipPath(r9.clippingPath);
    L7:
        this.mCanvas.setMatrix(r9.transform);
        this.mCanvas.drawText(r5, r10.x, r11, this.mTextPaint);
    }

    private String getFillStyleColorStrJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().fillStyle.getColorStr();
    }

    private float getGlobalAlphaJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().globalAlpha;
    }

    private String getGlobalCompositeOperationJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().globalCompositeOperationStr;
    }

    private String getLineCapJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().lineCapStr;
    }

    private String getLineJoinJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().lineJoinStr;
    }

    private float getLineWidthJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().lineWidth;
    }

    private String getStrokeStyleColorStrJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().strokeStyle.getColorStr();
    }

    private String getTextAlignStrJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().textAlignStr;
    }

    private String getTextBaselineStrJNI() {
        return this.mDrawingStateManager.getCurrentDrawingState().textBaselineStr;
    }

    private void lineToJNI(float r2, float r3) {
        Path r0 = this.mDrawingStateManager.getCurrentDrawingState().linePath;
        if (r0 == null) goto L5;
        r0.lineTo(r2, r3);
        return;
    L5:
        Log.e("CanvasContext2D", "ds.linePath is null");
    }

    private static void loadTypefaceJNI(int r2, String r3, String r4) {
        if (sTypefaceCache.containsKey(r3) == true) goto L21;
        Activity r5 = Cocos2dxHelper.getActivity(r2);     // Catch: Exception -> L16
        Typeface r0 = null;
        if (r4.startsWith("/") == false) goto L8;
        Typeface r6 = Typeface.createFromFile(r4);     // Catch: Exception -> L16
    L7:
        r0 = r6;
    L13:
        if (r0 == null) goto L22;
        sTypefaceCache.put(r3, r0);     // Catch: Exception -> L16
        return;
    L22:
        return;
    L8:
        if (r5 == null) goto L13;
        if (r4.startsWith("@assets/") == false) goto L12;
        r4 = r4.substring(8);     // Catch: Exception -> L16
    L12:
        r6 = Typeface.createFromAsset(r5.getAssets(), r4);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private float measureTextJNI(String r2) {
        createTextPaintIfNeeded();
        return this.mTextPaint.measureText(r2);
    }

    private Size measureTextReturnSize(String r4) {
        createTextPaintIfNeeded();
        Paint.FontMetrics r0 = this.mTextPaint.getFontMetrics();
        return new Size(this, measureTextJNI(r4), r0.descent - r0.ascent);
    }

    private void moveToJNI(float r2, float r3) {
        Path r0 = this.mDrawingStateManager.getCurrentDrawingState().linePath;
        if (r0 == null) goto L5;
        r0.moveTo(r2, r3);
        return;
    L5:
        Log.e("CanvasContext2D", "ds.linePath is null");
    }

    private void putImageDataJNI(byte[] r10, int r11, int r12, int r13, int r14) {
        if (this.mBitmap != null) goto L6;
        Log.e("CanvasContext2D", "putImageDataJNI, mBitmap is null");
        return;
    L6:
        if (r10 != null) goto L9;
        Log.e("CanvasContext2D", "putImageDataJNI, data is null");
        return;
    L9:
        int r0 = r10.length;
        if (r0 != 0) goto L12;
    L19:
        Log.e("CanvasContext2D", "putImageDataJNI, data length should equal width * height * 4");
        return;
    L12:
        if (r0 != ((r11 * r12) * 4)) goto L19;
        int r1 = 0;
    L15:
        if (r1 >= r0) goto L17;
        int r2 = r1 + 3;
        byte r3 = r10[r2];
        int r4 = r1 + 2;
        r10[r2] = r10[r4];
        int r5 = r1 + 1;
        r10[r4] = r10[r5];
        r10[r5] = r10[r1];
        r10[r1] = r3;
        r1 = r1 + 4;
        goto L15
    L17:
        IntBuffer r15 = ByteBuffer.wrap(r10).order(ByteOrder.BIG_ENDIAN).asIntBuffer();
        int[] r6 = new int[r15.remaining()];
        r15.get(r6);
        this.mBitmap.setPixels(r6, 0, r11, r13, r14, r11, r12);
    }

    private void quadraticCurveToJNI(float r2, float r3, float r4, float r5) {
        this.mDrawingStateManager.getCurrentDrawingState().linePath.quadTo(r2, r3, r4, r5);
    }

    private static float radianToDegree(float r4) {
        return (float) (((double) r4) * 57.29577951308232d);
    }

    private float radiansToDegrees(float r2) {
        return r2 * 57.295776f;
    }

    private Object recreateBufferJNI(int r3, int r4) {
        Bitmap r0 = this.mBitmap;
        if (r0 == null) goto L5;
        r0.recycle();
        this.mBitmap = null;
    L5:
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        this.mBitmap = r5;
        this.mCanvas.setBitmap(r5);     // Catch: Throwable -> L8 RuntimeException -> L10 IllegalStateException -> L15
        this.mCanvas.save();     // Catch: Throwable -> L8 RuntimeException -> L10 IllegalStateException -> L15
        drawDebugRect();     // Catch: Throwable -> L8 RuntimeException -> L10 IllegalStateException -> L15
    L20:
        return this.mBitmap;
    L8:
        th = move-exception;
        Bitmap r6 = this.mBitmap;
        if (r6 == null) goto L25;
        r6.recycle();
        this.mBitmap = null;
    L25:
        throw th;
    L10:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L8
        Bitmap r7 = this.mBitmap;
        if (r7 == null) goto L20;
    L19:
        r7.recycle();
        this.mBitmap = null;
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L8
        r7 = this.mBitmap;
        if (r7 == null) goto L20;
        goto L19
    }

    private void rectJNI(float r2, float r3, float r4, float r5) {
        this.mDrawingStateManager.getCurrentDrawingState();
        moveToJNI(r2, r3);
        float r6 = r5 + r3;
        lineToJNI(r2, r6);
        float r7 = r2 + r4;
        lineToJNI(r7, r6);
        lineToJNI(r7, r3);
        closePathJNI();
    }

    private void resetStateJNI() {
        this.mDrawingStateManager.reset();
        if (this.mCanvas != null) goto L5;
    L8:
        this.mTextPaint = null;
        this.mLinePaint = null;
        this.mImagePaint = null;
        this.mOriShapeShader = null;
        this.mOriTextShader = null;
        return;
    L5:
        if (this.mCanvas.getSaveCount() <= 1) goto L7;
        this.mCanvas.restore();
        goto L5
    L7:
        this.mCanvas.save();
        goto L8
    }

    private void restoreContextJNI() {
        this.mCanvas.restore();
        this.mDrawingStateManager.restore();
    }

    private void rotateJNI(float r3) {
        float r4 = radianToDegree(r3);
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.transform.preRotate(r4);
        if (r0.linePath == null) goto L6;
        Matrix r1 = new Matrix();
        r1.preRotate(r4);
        r0.linePath.transform(r1);
        return;
    }

    private void saveContextJNI() {
        this.mDrawingStateManager.save();
        this.mCanvas.save();
    }

    private boolean saveImageToOutputStream(OutputStream r5, String r6, float r7) {
        boolean r2 = false;
        if (this.mBitmap != null) goto L6;
        Log.e("CanvasContext2D", "saveImageToOutputStream, mBitmap is null");
        return false;
    L6:
        boolean r0 = r6.equals("image/png");
        if (r0 == false) goto L9;
    L11:
        boolean r8 = false;
    L12:
        if (r0 == true) goto L14;
        if (r8 == true) goto L14;
        return false;
    L14:
        if (r0 == false) goto L16;
        Bitmap.CompressFormat r9 = Bitmap.CompressFormat.PNG;
    L17:
        if (r0 == false) goto L19;
        int r1 = 100;
    L21:
        if (r7 >= 0.0f) goto L23;
    L29:
        r2 = this.mBitmap.compress(r9, r1, r5);     // Catch: Exception -> L27
        r5.flush();     // Catch: Exception -> L27
        return r2;
    L27:
        Log.e("CanvasContext2D", "saveImageToOutputStream, compress to png failed!");
        return r2;
    L23:
        if (r7 > 1.0f) goto L29;
        r1 = (int) ((r7 * 100.0f) + 0.5f);
        goto L29
    L19:
        r1 = 92;
        goto L21
    L16:
        r9 = Bitmap.CompressFormat.JPEG;
        goto L17
    L9:
        if (r6.equals("image/jpeg") == false) goto L11;
        r8 = true;
        goto L12
    }

    private boolean saveImageToPathJNI(String r6, String r7, float r8) {
        File r1 = new File(r6);
        File r9 = r1.getParentFile();
        if (r9.exists() == true) goto L5;
        boolean r2 = r9.mkdirs();
    L7:
        if (r2 == false) goto L33;
        r2 = false;
        FileOutputStream r10 = null;
        FileOutputStream r4 = new FileOutputStream(r1);     // Catch: Throwable -> L17 FileNotFoundException -> L19
    L43:
        r2 = saveImageToOutputStream(r4, r7, r8);     // Catch: Throwable -> L13 FileNotFoundException -> L15
        r4.close();     // Catch: IOException -> L24
    L39:
    L34:
        return r2;
    L15:
        e = move-exception;
        e = e;
        r10 = r4;
    L35:
        Log.e("CanvasContext2D", "saveImageToPathJNI failed!", e);     // Catch: Throwable -> L25
        if (r10 == null) goto L34;
        r10.close();     // Catch: IOException -> L24
    L25:
        th = move-exception;
        r4 = r10;
        Throwable th = th;
    L27:
        th = th;
        r10 = r4;
    L28:
        if (r10 != null) goto L37;
    L32:
        throw th;
    L37:
        r10.close();     // Catch: IOException -> L31
    L31:
        Log.e("CanvasContext2D", "saveImageToPathJNI, close file output stream failed!");
    L13:
        th = th;
    L24:
        Log.e("CanvasContext2D", "saveImageToPathJNI, close file output stream failed!");
    L19:
        e = e;
    L17:
        th = th;
        goto L28
    L33:
        Log.e("CanvasContext2D", "saveImageToPathJNI: create path (" + r9.getPath() + ") failed!");
        goto L34
    L5:
        r2 = true;
        goto L7
    }

    private void scaleJNI(float r3, float r4) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.transform.preScale(r3, r4);
        if (r0.linePath == null) goto L6;
        Matrix r1 = new Matrix();
        r1.preScale(r3, r4);
        r0.linePath.transform(r1);
        return;
    }

    private static void setDebugRectEnabledJNI(boolean r0) {
        sIsDebugRectEnabled = r0;
    }

    private void setFillStyleJNI(float r2, float r3, float r4, float r5, String r6) {
        this.mDrawingStateManager.getCurrentDrawingState().fillStyle.setColor(colorFromARGB(r5, r2, r3, r4), r6);
    }

    private void setFillStyleJNI(CanvasGradient r2) {
        this.mDrawingStateManager.getCurrentDrawingState().fillStyle.setGradient(r2);
    }

    private void setGlobalAlphaJNI(float r2) {
        this.mDrawingStateManager.getCurrentDrawingState().globalAlpha = r2;
    }

    private void setGlobalCompositeOperationJNI(String r3) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.globalCompositeOperationMode = toCompositeOperationMode(r3);
        r0.globalCompositeOperationStr = r3;
    }

    private void setLineCapJNI(String r3) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.lineCap = toCap(r3);
        r0.lineCapStr = r3;
    }

    private void setLineJoinJNI(String r3) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.lineJoin = toJoin(r3);
        r0.lineJoinStr = r3;
    }

    private void setLineWidthJNI(float r2) {
        this.mDrawingStateManager.getCurrentDrawingState().lineWidth = r2;
    }

    private void setStrokeStyleJNI(float r2, float r3, float r4, float r5, String r6) {
        this.mDrawingStateManager.getCurrentDrawingState().strokeStyle.setColor(colorFromARGB(r5, r2, r3, r4), r6);
    }

    private void setStrokeStyleJNI(CanvasGradient r2) {
        this.mDrawingStateManager.getCurrentDrawingState().strokeStyle.setGradient(r2);
    }

    private void setTextAlignJNI(int r2) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.textAlign = r2;
        r0.textAlignStr = toTextAlignStr(r2);
    }

    private void setTextBaselineJNI(int r2) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.textBaseline = r2;
        r0.textBaselineStr = toTextBaselineStr(r2);
    }

    private void setTransformJNI(float r4, float r5, float r6, float r7, float r8, float r9) {
        Matrix r0 = new Matrix();
        r0.setValues(new float[]{r4, r6, r8, r5, r7, r9, 0.0f, 0.0f, 1.0f});
        this.mDrawingStateManager.getCurrentDrawingState().transform.set(r0);
    }

    private void strokeJNI() {
        if (this.mLinePaint != null) goto L5;
        Paint r0 = new Paint();
        this.mLinePaint = r0;
        this.mOriShapeShader = r0.getShader();
    L5:
        DrawingState r1 = this.mDrawingStateManager.getCurrentDrawingState();
        this.mCanvas.save();
        r1.strokeStyle.apply(this.mLinePaint, r1.globalAlpha, this.mOriShapeShader);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStrokeJoin(r1.lineJoin);
        this.mLinePaint.setStrokeCap(r1.lineCap);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mLinePaint.setStrokeWidth(r1.lineWidth);
        this.mLinePaint.setXfermode(new PorterDuffXfermode(r1.globalCompositeOperationMode));
        if (r1.clippingPath == null) goto L10;
        Matrix r2 = r1.clippingTransform;
        if (r2 == null) goto L10;
        this.mCanvas.setMatrix(r2);
        this.mCanvas.clipPath(r1.clippingPath);
    L10:
        this.mCanvas.setMatrix(r1.transform);
        Path r3 = r1.clippingPath;
        if (r3 != null) goto L13;
    L15:
        this.mCanvas.drawPath(r1.linePath, this.mLinePaint);
        this.mCanvas.restore();
        return;
    L13:
        if (r1.isOriginClipPath == false) goto L15;
        this.mCanvas.drawPath(r3, this.mLinePaint);
        goto L15
    }

    private void strokeRectJNI(float r6, float r7, float r8, float r9) {
        if (this.mLinePaint != null) goto L5;
        Paint r0 = new Paint();
        this.mLinePaint = r0;
        this.mOriShapeShader = r0.getShader();
    L5:
        this.mCanvas.save();
        DrawingState r1 = this.mDrawingStateManager.getCurrentDrawingState();
        r1.strokeStyle.apply(this.mLinePaint, r1.globalAlpha, this.mOriShapeShader);
        this.mLinePaint.setAntiAlias(true);
        this.mLinePaint.setStrokeJoin(r1.lineJoin);
        this.mLinePaint.setStrokeCap(r1.lineCap);
        this.mLinePaint.setStyle(Paint.Style.STROKE);
        this.mLinePaint.setStrokeWidth(r1.lineWidth);
        this.mLinePaint.setXfermode(new PorterDuffXfermode(r1.globalCompositeOperationMode));
        if (r1.clippingPath == null) goto L10;
        Matrix r2 = r1.clippingTransform;
        if (r2 == null) goto L10;
        this.mCanvas.setMatrix(r2);
        this.mCanvas.clipPath(r1.clippingPath);
    L10:
        this.mCanvas.setMatrix(r1.transform);
        Path r3 = new Path();
        r3.moveTo(r6, r7);
        float r10 = r9 + r7;
        r3.lineTo(r6, r10);
        float r11 = r6 + r8;
        r3.lineTo(r11, r10);
        r3.lineTo(r11, r7);
        r3.close();
        this.mCanvas.drawPath(r3, this.mLinePaint);
        this.mCanvas.restore();
    }

    private void strokeTextJNI(String r5, float r6, float r7, float r8) {
        createTextPaintIfNeeded();
        DrawingState r9 = this.mDrawingStateManager.getCurrentDrawingState();
        r9.strokeStyle.apply(this.mTextPaint, r9.globalAlpha, this.mOriTextShader);
        this.mTextPaint.setStyle(Paint.Style.STROKE);
        this.mTextPaint.setStrokeWidth(r9.lineWidth);
        this.mTextPaint.setXfermode(new PorterDuffXfermode(r9.globalCompositeOperationMode));
        if (r9.clippingPath == null) goto L7;
        Matrix r0 = r9.clippingTransform;
        if (r0 == null) goto L7;
        this.mCanvas.setMatrix(r0);
        this.mCanvas.clipPath(r9.clippingPath);
    L7:
        this.mCanvas.setMatrix(r9.transform);
        Point r10 = convertDrawPoint(new Point(this, r6, r7), r5);
        float r11 = r10.y;
        this.mCanvas.drawText(r5, r10.x, r11, this.mTextPaint);
    }

    private static Paint.Cap toCap(String r2) {
        Paint.Cap r0 = Paint.Cap.BUTT;
        if (r2.equals("round") == false) goto L6;
        return Paint.Cap.ROUND;
    L6:
        if (r2.equals("square") == true) goto L8;
        return r0;
    L8:
        return Paint.Cap.SQUARE;
    }

    private static PorterDuff.Mode toCompositeOperationMode(String r3) {
        PorterDuff.Mode r0 = PorterDuff.Mode.SRC_OVER;
        if (r3.equals("source-over") == false) goto L6;
        return PorterDuff.Mode.SRC_OVER;
    L6:
        if (r3.equals("source-in") == false) goto L9;
        return PorterDuff.Mode.SRC_IN;
    L9:
        if (r3.equals("source-out") == false) goto L12;
        return PorterDuff.Mode.SRC_OUT;
    L12:
        if (r3.equals("source-atop") == false) goto L15;
        return PorterDuff.Mode.SRC_ATOP;
    L15:
        if (r3.equals("destination-over") == false) goto L18;
        return PorterDuff.Mode.DST_OVER;
    L18:
        if (r3.equals("destination-in") == false) goto L21;
        return PorterDuff.Mode.DST_IN;
    L21:
        if (r3.equals("destination-out") == false) goto L24;
        return PorterDuff.Mode.DST_OUT;
    L24:
        if (r3.equals("destination-atop") == false) goto L27;
        return PorterDuff.Mode.DST_ATOP;
    L27:
        if (r3.equals("lighter") == false) goto L31;
        String r4 = "toCompositeOperationMode: lighter mode isn't supported!";
    L29:
        Log.w("CanvasContext2D", r4);
        return r0;
    L31:
        if (r3.equals("copy") == false) goto L34;
        r4 = "toCompositeOperationMode: copy mode isn't supported!";
        goto L29
    L34:
        if (r3.equals("xor") == false) goto L37;
        return PorterDuff.Mode.XOR;
    L37:
        if (r3.equals("multiply") == false) goto L40;
        return PorterDuff.Mode.MULTIPLY;
    L40:
        if (r3.equals("screen") == false) goto L43;
        return PorterDuff.Mode.SCREEN;
    L43:
        if (r3.equals("overlay") == false) goto L46;
        return PorterDuff.Mode.OVERLAY;
    L46:
        if (r3.equals("darken") == false) goto L49;
        return PorterDuff.Mode.DARKEN;
    L49:
        if (r3.equals("lighten") == false) goto L52;
        return PorterDuff.Mode.LIGHTEN;
    L52:
        if (r3.equals("color-dodge") == false) goto L55;
        r4 = "toCompositeOperationMode: color-dodge mode isn't supported!";
        goto L29
    L55:
        if (r3.equals("color-burn") == false) goto L58;
        r4 = "toCompositeOperationMode: color-burn mode isn't supported!";
        goto L29
    L58:
        if (r3.equals("hard-light") == false) goto L61;
        r4 = "toCompositeOperationMode: hard-light mode isn't supported!";
        goto L29
    L61:
        if (r3.equals("soft-light") == false) goto L64;
        r4 = "toCompositeOperationMode: soft-light mode isn't supported!";
        goto L29
    L64:
        if (r3.equals("difference") == false) goto L67;
        r4 = "toCompositeOperationMode: difference mode isn't supported!";
        goto L29
    L67:
        if (r3.equals("exclusion") == false) goto L70;
        r4 = "toCompositeOperationMode: exclusion mode isn't supported!";
        goto L29
    L70:
        if (r3.equals("hue") == false) goto L73;
        r4 = "toCompositeOperationMode: hue mode isn't supported!";
        goto L29
    L73:
        if (r3.equals("saturation") == false) goto L76;
        r4 = "toCompositeOperationMode: saturation mode isn't supported!";
        goto L29
    L76:
        if (r3.equals(RemoteMessageConst.Notification.COLOR) == false) goto L79;
        r4 = "toCompositeOperationMode: color mode isn't supported!";
        goto L29
    L79:
        if (r3.equals("luminosity") == false) goto L96;
        r4 = "toCompositeOperationMode: luminosity mode isn't supported!";
        goto L29
    L96:
        return r0;
    }

    private String toDataURLJNI(String r6, float r7) {
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        String r3 = "";
        if (saveImageToOutputStream(r1, r6, r7) == true) goto L5;
    L20:
        r1.close();     // Catch: IOException -> L18
    L19:
        return r3;
    L18:
        Log.e("CanvasContext2D", "toDataURLJNI, close OutputStream failed!");
        goto L19
    L5:
        if (r1.size() <= 0) goto L20;
        String r4 = Base64.encodeToString(r1.toByteArray(), 0);     // Catch: Error -> L12 Throwable -> L14
        if (r6.equals("image/png") == false) goto L10;
        StringBuilder r8 = new StringBuilder();     // Catch: Error -> L12 Throwable -> L14
        r8.append("data:image/png;base64,");     // Catch: Error -> L12 Throwable -> L14
        r8.append(r4);     // Catch: Error -> L12 Throwable -> L14
    L9:
        r3 = r8.toString();     // Catch: Error -> L12 Throwable -> L14
        goto L20
    L10:
        r8 = new StringBuilder();     // Catch: Error -> L12 Throwable -> L14
        r8.append("data:image/jpeg;base64,");     // Catch: Error -> L12 Throwable -> L14
        r8.append(r4);     // Catch: Error -> L12 Throwable -> L14
    L14:
        e = move-exception;
        Log.e("CanvasContext2D", "toDataURLJNI, Base64.encodeToString failed:", e);
        goto L20
    }

    private static Paint.Join toJoin(String r2) {
        Paint.Join r0 = Paint.Join.MITER;
        if (r2.equals("round") == false) goto L6;
        return Paint.Join.ROUND;
    L6:
        if (r2.equals("bevel") == true) goto L8;
        return r0;
    L8:
        return Paint.Join.BEVEL;
    }

    private static String toTextAlignStr(int r1) {
        if (r1 != 1) goto L5;
        return "center";
    L5:
        if (r1 == 2) goto L7;
        return "left";
    L7:
        return "right";
    }

    private static String toTextBaselineStr(int r1) {
        if (r1 != 0) goto L4;
        return "top";
    L4:
        if (r1 != 1) goto L6;
        return "middle";
    L6:
        if (r1 == 2) goto L8;
        return "alphabetic";
    L8:
        return "bottom";
    }

    private void transformJNI(float r4, float r5, float r6, float r7, float r8, float r9) {
        Matrix r0 = new Matrix();
        r0.setValues(new float[]{r4, r6, r8, r5, r7, r9, 0.0f, 0.0f, 1.0f});
        DrawingState r10 = this.mDrawingStateManager.getCurrentDrawingState();
        r10.transform.preConcat(r0);
        Path r11 = r10.linePath;
        if (r11 == null) goto L6;
        r11.transform(r0);
        return;
    }

    private void translateJNI(float r3, float r4) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.transform.preTranslate(r3, r4);
        if (r0.linePath == null) goto L6;
        Matrix r1 = new Matrix();
        r1.preTranslate(r3, r4);
        r0.linePath.transform(r1);
        return;
    }

    private void updateFontJNI(String r2, float r3, boolean r4) {
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        r0.fontName = r2;
        r0.fontSize = r3;
        r0.isBoldFont = r4;
    }

    private void updateTextPaintInfo() {
        if (this.mTextPaint != null) goto L6;
        Log.e("CanvasContext2D", "setTextPaintInfo: paint is null");
        return;
    L6:
        DrawingState r0 = this.mDrawingStateManager.getCurrentDrawingState();
        this.mTextPaint.setTextSize(r0.fontSize);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setSubpixelText(true);
        String r1 = r0.fontName;
        if (r0.isBoldFont == false) goto L9;
        String r3 = r1 + "-Bold";
    L11:
        if (sTypefaceCache.containsKey(r3) == false) goto L14;
        Typeface r2 = sTypefaceCache.get(r3);
    L17:
        this.mTextPaint.setTypeface(r2);
        return;
    L14:
        if (r0.isBoldFont == false) goto L16;
        r2 = Typeface.create(r1, 1);
        goto L17
    L16:
        r2 = Typeface.create(r1, 0);
        goto L17
    L9:
        r3 = r1;
        goto L11
    }

    public void finalize() throws Throwable {
        super.finalize();
    }
}
