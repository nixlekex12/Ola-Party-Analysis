package org.cocos2dx.lib.lua;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.appcompat.widget.w0;
import androidx.appcompat.widget.x0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public final class Cocos2dxBitmap {
    private static String TAG = "cocos2d-x BITMAP";

    static {
    }

    public Cocos2dxBitmap() {
    }

    public static Typeface calculateShrinkTypeFace(String r17, int r18, int r19, Layout.Alignment r20, float r21, TextPaint r22, boolean r23) {
        if (r18 == 0) goto L26;
        if (r19 == 0) goto L26;
        float r0 = r18 + 1;
        float r1 = r19 + 1;
        float r2 = r21 + 1.0f;
        if (r23 == true) goto L16;
    L9:
        if (r0 <= r18) goto L11;
    L12:
        r2 = r2 - 1.0f;
        r0 = (int) Math.ceil(Layout.getDesiredWidth(r17, r22));
        r1 = getTextHeight(r17, (int) r0, r2, r22.getTypeface());
        r22.setTextSize(r2);
        if (r2 > 0.0f) goto L9;
    L14:
        r22.setTextSize(r21);
    L23:
        return r22.getTypeface();
    L11:
        if (r1 <= r19) goto L23;
    L16:
        if (r1 <= r19) goto L18;
    L19:
        float r15 = r2 - 1.0f;
        StaticLayout r7 = new StaticLayout(r17, r22, r18, r20, 1.0f, 0.0f, false);
        r0 = r7.getWidth();
        r1 = r7.getLineTop(r7.getLineCount());
        r22.setTextSize(r15);
        if (r15 <= 0.0f) goto L14;
        r2 = r15;
        goto L16
    L18:
        if (r0 <= r18) goto L23;
    L26:
        return r22.getTypeface();
    }

    public static boolean createTextBitmapShadowStroke(byte[] r19, String r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, boolean r29, float r30, float r31, float r32, float r33, boolean r34, int r35, int r36, int r37, int r38, float r39, boolean r40, int r41, int r42) {
        int r9 = 0;
        if (r19 != null) goto L5;
    L63:
        return false;
    L5:
        if (r19.length == 0) goto L63;
        String r11 = new String(r19);
        Layout.Alignment r0 = Layout.Alignment.ALIGN_NORMAL;
        int r6 = r26 & 15;
        if (r6 == 2) goto L12;
        if (r6 != 3) goto L13;
        r0 = Layout.Alignment.ALIGN_CENTER;
    L13:
        Layout.Alignment r14 = r0;
        TextPaint r3 = newPaint(r20, r21);
        if (r34 == false) goto L16;
        r3.setStyle(Paint.Style.STROKE);
        r3.setStrokeWidth(r39);
    L16:
        if (r27 > 0) goto L18;
        int r13 = (int) Math.ceil(Layout.getDesiredWidth(r11, r3));
    L19:
        if (r42 > 0) goto L21;
        int r2 = Integer.MAX_VALUE;
    L23:
        if (r41 != 1) goto L27;
        if (r40 == true) goto L27;
        StaticLayout r1 = new StaticLayout(r11, r3, (int) Math.ceil(Layout.getDesiredWidth(r11, r3)), r14, 1.0f, 0.0f, false);
        TextPaint r4 = r3;
        r6 = r6;
    L26:
        int r5 = 3;
        boolean r7 = true;
    L34:
        int r8 = r1.getWidth();
        int r10 = r1.getLineTop(Math.min(r1.getLineCount(), r2));
        int r12 = Math.max(r8, r27);
        if (r28 <= 0) goto L37;
        int r15 = r28;
    L38:
        if (r41 != r7) goto L42;
        if (r40 == true) goto L42;
        if (r27 <= 0) goto L42;
        r12 = r27;
    L42:
        if (r12 == 0) goto L63;
        if (r15 == 0) goto L63;
        int r16 = r6;
        if (r16 != r5) goto L48;
        int r17 = 2;
        int r18 = (r12 - r8) / 2;
    L52:
        int r43 = (r26 >> 4) & 15;
        if (r43 == r17) goto L57;
        if (r43 != r5) goto L58;
        r9 = (r15 - r10) / 2;
    L58:
        Bitmap r44 = Bitmap.createBitmap(r12, r15, Bitmap.Config.ARGB_8888);
        Canvas r45 = new Canvas(r44);
        r45.translate(r18, r9);
        if (r34 == false) goto L61;
        r4.setARGB(r38, r35, r36, r37);
        r1.draw(r45);
    L61:
        r4.setStyle(Paint.Style.FILL);
        r4.setARGB(r25, r22, r23, r24);
        r1.draw(r45);
        initNativeObject(r44);
        return r7;
    L57:
        r9 = r15 - r10;
        goto L58
    L48:
        r17 = 2;
        if (r16 != 2) goto L51;
        r18 = r12 - r8;
        goto L52
    L51:
        r18 = 0;
        goto L52
    L37:
        r15 = r10;
    L27:
        if (r41 != 2) goto L29;
        TextPaint r110 = r3;
        calculateShrinkTypeFace(r11, r27, r28, r14, r21, r110, r40);
    L31:
        if (Build.VERSION.SDK_INT < 23) goto L33;
        r4 = r110;
        r1 = d1.a(c1.a(x0.a(w0.a(v0.a(u0.a(r11, 0, r11.length(), r4, r13), r14), 0.0f, 1.0f), false), r2));
        goto L26
    L33:
        r4 = r110;
        r5 = 3;
        r2 = r2;
        r7 = true;
        r1 = new StaticLayout(r11, r4, r13, r14, 1.0f, 0.0f, false);
        goto L34
    L29:
        r110 = r3;
        goto L31
    L21:
        r2 = r42;
        goto L23
    L18:
        r13 = r27;
        goto L19
    L12:
        r0 = Layout.Alignment.ALIGN_OPPOSITE;
        goto L13
    }

    public static int getFontSizeAccordingHeight(int r8) {
        TextPaint r0 = new TextPaint();
        Rect r1 = new Rect();
        r0.setTypeface(Typeface.DEFAULT);
        boolean r4 = false;
        int r5 = 1;
    L3:
        if (r4 == true) goto L7;
        r0.setTextSize(r5);
        r0.getTextBounds("SghMNy", 0, 6, r1);
        r5 = r5 + 1;
        if ((r8 - r1.height()) > 2) goto L3;
        r4 = true;
        goto L3
    L7:
        return r5;
    }

    private static byte[] getPixels(Bitmap r3) {
        if (r3 == null) goto L5;
        byte[] r0 = new byte[(r3.getWidth() * r3.getHeight()) * 4];
        ByteBuffer r1 = ByteBuffer.wrap(r0);
        r1.order(ByteOrder.nativeOrder());
        r3.copyPixelsToBuffer(r1);
        return r0;
    L5:
        return null;
    }

    private static String getStringWithEllipsis(String r2, float r3, float r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return "";
    L6:
        TextPaint r0 = new TextPaint();
        r0.setTypeface(Typeface.DEFAULT);
        r0.setTextSize(r4);
        return TextUtils.ellipsize(r2, r0, r3, TextUtils.TruncateAt.END).toString();
    }

    public static int getTextHeight(String r9, int r10, float r11, Typeface r12) {
        TextPaint r7 = new TextPaint(129);
        r7.setTextSize(r11);
        r7.setTypeface(r12);
        int r13 = r9.length();
        int r14 = 0;
        int r8 = 0;
    L3:
        if (r14 >= r13) goto L9;
        int r0 = r7.breakText(r9, r14, r13, true, r10, null);
        if (r0 == 0) goto L6;
        r14 = r14 + r0;
        r8 = r8 + 1;
        goto L3
    L6:
        r14 = r14 + 1;
        goto L3
    L9:
        return (int) Math.floor(r8 * (Math.abs(r7.ascent()) + Math.abs(r7.descent())));
    }

    private static void initNativeObject(Bitmap r2) {
        byte[] r0 = getPixels(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        nativeInitBitmapDC(r2.getWidth(), r2.getHeight(), r0);
    }

    private static native void nativeInitBitmapDC(int r0, int r1, byte[] r2);

    private static TextPaint newPaint(String r3, int r4) {
        TextPaint r0 = new TextPaint();
        r0.setTextSize(r4);
        r0.setAntiAlias(true);
        if (r3.endsWith(".ttf") == true) goto L9;
    L7:
        r0.setTypeface(Typeface.create(r3, 0));
    L8:
        return r0;
    L9:
        r0.setTypeface(Cocos2dxTypefaces.get(Cocos2dxHelper.getContext(), r3));     // Catch: Exception -> L6
    L6:
        Log.e("Cocos2dxBitmap", "error to create ttf type face: " + r3);
        goto L7
    }
}
