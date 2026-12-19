package tv.athena.live.component.business.activitybar.webview.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    public static JSONObject a(String r10, int r11, int r12) {
        ByteArrayOutputStream r3 = null;
        if (tv.athena.util.c.a(r10) == false) goto L58;
        tv.athena.live.utils.a.g("handleImageToBase64", "[handleImageToBase64].imgPath is null");
        return null;
    L58:
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L37
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L37
        Bitmap r5 = BitmapFactory.decodeFile(r10, r1);     // Catch: Throwable -> L37
        r1.inJustDecodeBounds = false;     // Catch: Throwable -> L35
        tv.athena.live.utils.a.f("handleImageToBase64", "[handleImageToBase64].Img origin  w=" + r1.outWidth + ",h=" + r1.outHeight + ",reqw=" + r11 + ",reqh=" + r12 + ",simple=" + r1.inSampleSize);     // Catch: Throwable -> L35
        ByteArrayOutputStream r13 = new ByteArrayOutputStream();     // Catch: Throwable -> L35
        Bitmap r14 = BitmapFactory.decodeFile(r10, r1);     // Catch: Throwable -> L32
        int r6 = r10.lastIndexOf(".") + 1;     // Catch: Throwable -> L30
        if (r6 >= r10.length()) goto L13;
        String r4 = r10.substring(r6, r10.length());     // Catch: Throwable -> L30
    L15:
        if (tv.athena.util.c.a(r4) == true) goto L24;
        if (r4 != null) goto L18;
    L19:
        if (r4 == null) goto L24;
        if (r4.equalsIgnoreCase("jpeg") == false) goto L24;
    L22:
        Bitmap.CompressFormat r7 = Bitmap.CompressFormat.JPEG;     // Catch: Throwable -> L30
    L23:
        r14.compress(r7, 80, r13);     // Catch: Throwable -> L30
        String r8 = tv.athena.util.encode.a.f(r13.toByteArray(), 2);     // Catch: Throwable -> L30
        tv.athena.live.utils.a.f("handleImageToBase64", "[handleImageToBase64].Img now w=" + r1.outWidth + ",h=" + r1.outHeight + ",inSampleSize=" + r1.inSampleSize + ",base64Img.size=" + r8.length() + ",base64Img=" + r8.substring(0, 50));     // Catch: Throwable -> L30
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L30
        r0.put("thumbnail", r8);     // Catch: Throwable -> L28
        r0.put("localFileName", r10);     // Catch: Throwable -> L28
        r13.close();     // Catch: Throwable -> L28
        r14.recycle();     // Catch: Throwable -> L28
        return r0;
    L28:
        th = move-exception;
        r3 = r13;
        JSONObject r15 = r0;
        th = th;
    L39:
        if (r3 != null) goto L54;
    L44:
        if (r14 == null) goto L46;
        r14.recycle();
    L46:
        tv.athena.live.utils.a.d("handleImageToBase64", "[handleImageToBase64].e=" + th + ",imgs=" + r10, th);
        return r15;
    L54:
        r3.flush();     // Catch: IOException -> L42
        r3.close();     // Catch: IOException -> L42
    L42:
        e = move-exception;
        tv.athena.live.utils.a.d("handleImageToBase64", "[handleImageToBase64].IOException=", e);
        goto L44
    L18:
        if (r4.equalsIgnoreCase("jpg") == true) goto L22;
    L24:
        r7 = Bitmap.CompressFormat.PNG;     // Catch: Throwable -> L30
        goto L23
    L13:
        r4 = null;
    L30:
        th = th;
    L34:
        r3 = r13;
        r15 = null;
    L32:
        th = th;
        r14 = r5;
    L35:
        th = th;
        r15 = null;
        r14 = r5;
    L37:
        th = th;
        r15 = null;
        r14 = null;
        goto L39
    }

    public static String b(String[] r5) {
        if (r5 != null) goto L4;
        return "";
    L4:
        if (r5.length <= 0) goto L21;
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L7:
        if (r1 >= r5.length) goto L13;
        JSONObject r2 = a(r5[r1], 1280, 720);
        if (r2 == null) goto L11;
        r0.put(r2);
    L11:
        r1 = r1 + 1;
        goto L7
    L13:
        if (r0.length() <= 0) goto L22;
        tv.athena.live.utils.a.f("handleImageToBase64JsonStr", "[handleImageToBase64JsonStr].imgSizes=" + r0.length());
        return r0.toString();
    L22:
        return "";
    L21:
        return "";
    }

    public static JSONObject c(String r11) {
        ByteArrayOutputStream r3 = null;
        if (tv.athena.util.c.a(r11) == false) goto L47;
        tv.athena.live.utils.a.g("handleImgThumbnailToBase64", "[ReturnBase64ImgToWeb].imgPath is null");
        return null;
    L47:
        BitmapFactory.Options r1 = new BitmapFactory.Options();     // Catch: Throwable -> L33
        int r4 = 1;
        r1.inJustDecodeBounds = true;     // Catch: Throwable -> L33
        Bitmap r5 = BitmapFactory.decodeFile(r11, r1);     // Catch: Throwable -> L33
        r1.inJustDecodeBounds = false;     // Catch: Throwable -> L31
        tv.athena.live.utils.a.f("handleImgThumbnailToBase64", "[ReturnBase64ImgToWeb].Img origin  w=" + r1.outWidth + ",h=" + r1.outHeight);     // Catch: Throwable -> L31
        int r7 = r1.outWidth / 512;     // Catch: Throwable -> L31
        int r8 = r1.outHeight / 512;     // Catch: Throwable -> L31
        if (r7 < r8) goto L12;
        r7 = r8;
    L12:
        if (r7 <= 0) goto L15;
        r4 = r7;
    L15:
        r1.inSampleSize = r4;     // Catch: Throwable -> L31
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Throwable -> L31
        r5 = BitmapFactory.decodeFile(r11, r1);     // Catch: Throwable -> L29
        if (r11.endsWith("jpg") == false) goto L19;
    L23:
        Bitmap.CompressFormat r9 = Bitmap.CompressFormat.JPEG;     // Catch: Throwable -> L29
    L22:
        r5.compress(r9, 100, r6);     // Catch: Throwable -> L29
        String r10 = tv.athena.util.encode.a.f(r6.toByteArray(), 2);     // Catch: Throwable -> L29
        tv.athena.live.utils.a.f("handleImgThumbnailToBase64", "[ReturnBase64ImgToWeb].Img now w=" + r1.outWidth + ",h=" + r1.outHeight + ",inSampleSize=" + r1.inSampleSize + ",base64Img.size=" + r10.length() + ",base64Img=" + r10.substring(0, 50));     // Catch: Throwable -> L29
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L29
        r0.put("thumbnail", r10);     // Catch: Throwable -> L27
        r0.put("localFileName", r11);     // Catch: Throwable -> L27
        r6.close();     // Catch: Throwable -> L27
        r5.recycle();     // Catch: Throwable -> L27
        return r0;
    L27:
        th = move-exception;
        r3 = r6;
        JSONObject r2 = r0;
        th = th;
    L36:
        if (r3 != null) goto L51;
    L41:
        if (r5 == null) goto L43;
        r5.recycle();
    L43:
        tv.athena.live.utils.a.d("handleThumbnailRetToWeb", "[handleThumbnailRetToWeb].e=" + th + ",imgs=" + r11, th);
        return r2;
    L51:
        r3.flush();     // Catch: IOException -> L39
        r3.close();     // Catch: IOException -> L39
    L39:
        e = move-exception;
        tv.athena.live.utils.a.d("handleThumbnailRetToWeb", "[handleThumbnailRetToWeb].IOException=", e);
        goto L41
    L19:
        if (r11.endsWith("jpeg") == true) goto L23;
        r9 = Bitmap.CompressFormat.PNG;     // Catch: Throwable -> L29
    L29:
        th = th;
        r2 = null;
        r3 = r6;
    L31:
        th = th;
        r2 = null;
    L33:
        th = th;
        r2 = null;
        r5 = null;
        goto L36
    }
}
