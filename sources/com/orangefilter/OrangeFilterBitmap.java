package com.orangefilter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class OrangeFilterBitmap {
    private static Context sContext;

    public OrangeFilterBitmap() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static boolean createTextBitmapShadowStroke(byte[] r25, String r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, int r34, boolean r35, float r36, float r37, float r38, float r39, boolean r40, int r41, int r42, int r43, int r44, float r45, boolean r46, int r47, boolean r48) {
        int r10 = r47;
        if (r25 != null) goto L5;
    L68:
        return false;
    L5:
        if (r25.length == 0) goto L68;
        String r9 = new String(r25);
        Layout.Alignment r0 = Layout.Alignment.ALIGN_NORMAL;
        int r8 = r32 & 15;
        if (r8 == 2) goto L12;
        if (r8 == 3) goto L11;
    L10:
        Layout.Alignment r21 = r0;
        TextPaint r1 = newPaint(r26, r27, r48);
        if (r40 == false) goto L16;
        r1.setStyle(Paint.Style.STROKE);
        r1.setStrokeWidth(r45);
    L16:
        if (r33 > 0) goto L18;
        int r20 = (int) Math.ceil(Layout.getDesiredWidth(r9, r1));
    L20:
        if (r10 != 1) goto L23;
        if (r46 == true) goto L23;
        r8 = r8;
        r10 = r10;
        ?? r2 = 1;
        StaticLayout r5 = new StaticLayout(r9, r1, (int) Math.ceil(Layout.getDesiredWidth(r9, r1)), r21, 1.0f, 0.0f, false);
    L27:
        int r6 = r5.getWidth();
        int r7 = r5.getLineTop(r5.getLineCount());
        int r11 = Math.max(r6, r33);
        if (r34 <= 0) goto L30;
        int r12 = r34;
    L31:
        if (r40 == false) goto L35;
        if (r11 <= 0) goto L35;
        if (r12 <= 0) goto L35;
        r11 = (int) (r11 + r45);
        r12 = (int) (r12 + r45);
    L35:
        if (r10 != r2) goto L39;
        if (r46 == true) goto L39;
        if (r33 <= 0) goto L39;
        r11 = r33;
    L39:
        if (r11 == 0) goto L68;
        if (r12 == 0) goto L68;
        if (r8 != 3) goto L45;
        int r13 = 2;
        int r3 = (r11 - r6) / 2;
    L49:
        int r4 = (r32 >> 4) & 15;
        if (r4 != r13) goto L52;
        int r16 = r12 - r7;
    L56:
        int r14 = r16;
    L57:
        Bitmap r15 = Bitmap.createBitmap(r11, r12, Bitmap.Config.ARGB_8888);
        Canvas r17 = new Canvas(r15);
        if (r40 == false) goto L60;
        r17.drawARGB(r2, r41, r42, r43);
        int r18 = r28;
        int r19 = r29;
    L61:
        r17.translate(r3, r14);
        if (r40 == false) goto L64;
        r1.setARGB(r44, r41, r42, r43);
        r5.draw(r17);
    L64:
        if (r35 == false) goto L66;
        r1.setShadowLayer(r38, r36, r37, -16777216);
    L66:
        r1.setStyle(Paint.Style.FILL);
        r1.setARGB(r31, r18, r19, r30);
        r5.draw(r17);
        initNativeObject(r15);
        return r2;
    L60:
        r18 = r28;
        r19 = r29;
        r17.drawARGB(r2, r18, r19, r30);
        goto L61
    L52:
        if (r4 == 3) goto L54;
        r14 = 0;
        goto L57
    L54:
        r16 = (r12 - r7) / 2;
        goto L56
    L45:
        r13 = 2;
        if (r8 != 2) goto L48;
        r3 = r11 - r6;
        goto L49
    L48:
        r3 = 0;
        goto L49
    L30:
        r12 = r7;
    L23:
        if (r10 != 2) goto L25;
        boolean r22 = true;
        calculateShrinkTypeFace(r9, r33, r34, r21, r27, r1, r46);
    L26:
        r2 = r22;
        r5 = new StaticLayout(r9, r1, r20, r21, 1.0f, 0.0f, false);
        goto L27
    L25:
        r22 = true;
        goto L26
    L18:
        r20 = r33;
        goto L20
    L11:
        r0 = Layout.Alignment.ALIGN_CENTER;
        goto L10
    L12:
        r0 = Layout.Alignment.ALIGN_OPPOSITE;
        goto L10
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
        if (r14 >= r13) goto L6;
        r14 = r14 + r7.breakText(r9, r14, r13, true, r10, null);
        r8 = r8 + 1;
        goto L3
    L6:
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

    private static TextPaint newPaint(String r3, int r4, boolean r5) {
        TextPaint r0 = new TextPaint();
        r0.setTextSize(r4);
        r0.setAntiAlias(true);
        if (r3.endsWith(".ttf") == true) goto L12;
        if (r5 == true) goto L9;
    L8:
        Typeface r6 = Typeface.create(r3, 0);
    L10:
        r0.setTypeface(r6);
    L11:
        return r0;
    L9:
        r6 = Typeface.create(r3, 1);
        goto L10
    L12:
        r0.setTypeface(OrangeFilterTypefaces.get(sContext, r3));     // Catch: Exception -> L6
    L6:
        Log.e("OrangeFilterBitmap", "error to create ttf type face: " + r3);
        goto L8
    }

    public static void setContext(Context r0) {
        sContext = r0;
    }
}
