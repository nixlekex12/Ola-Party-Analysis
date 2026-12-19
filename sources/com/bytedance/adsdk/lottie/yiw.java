package com.bytedance.adsdk.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.lottie.NB.ny;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class yiw {
    private static final Set<Object> icD = null;
    private static final Map<String, kj<sUS>> pvs = null;
    private static final byte[] vG = null;

    static {
        pvs = new HashMap();
        icD = new HashSet();
        vG = new byte[]{80, 75, 3, 4};
    }

    public static kj<sUS> icD(Context r2, String r3) {
        return icD(r2, r3, "asset_".concat(String.valueOf(r3)));
    }

    public static kj<sUS> icD(Context r1, final String r2, final String r3) {
        final Context r4 = r1.getApplicationContext();
        return pvs(r3, new AnonymousClass4(r4, r2, r3));
    }

    @WorkerThread
    public static qh<sUS> icD(Context r1, @RawRes int r2) {
        return icD(r1, r2, vG(r1, r2));
    }

    @WorkerThread
    public static qh<sUS> icD(Context r0, @RawRes int r1, String r2) {
        return icD(r0.getResources().openRawResource(r1), vG(r0, r1));
    L4:
        e = move-exception;
        return new qh(e);
    }

    @WorkerThread
    private static qh<sUS> icD(Context r11, ZipInputStream r12, String r13) {
        HashMap r0 = new HashMap();
        HashMap r1 = new HashMap();
        ZipEntry r2 = r12.getNextEntry();     // Catch: IOException -> L107
        sUS r4 = null;
    L5:
        if (r2 == null) goto L60;
        String r7 = r2.getName();     // Catch: IOException -> L107
        if (r7.contains("__MACOSX") == false) goto L10;
    L8:
        r12.closeEntry();     // Catch: IOException -> L107
    L32:
        r2 = r12.getNextEntry();     // Catch: IOException -> L107
        goto L5
    L10:
        if (r2.getName().equalsIgnoreCase("manifest.json") == true) goto L8;
        if (r2.getName().endsWith(".json") == false) goto L17;
        r4 = pvs(new JsonReader(new InputStreamReader(r12)), null, false).pvs();     // Catch: IOException -> L107
        goto L32
    L17:
        if (r7.endsWith(".png") == true) goto L56;
        if (r7.endsWith(".webp") == true) goto L56;
        if (r7.endsWith(".jpg") == true) goto L56;
        if (r7.endsWith(".jpeg") == true) goto L56;
        if (r7.endsWith(".ttf") == true) goto L30;
        if (r7.endsWith(".otf") == false) goto L8;
    L30:
        if (r7.contains("../") == false) goto L33;
        r12.closeEntry();     // Catch: IOException -> L107
        goto L32
    L33:
        String[] r3 = r7.split("/");     // Catch: IOException -> L107
        String r5 = r3[r3.length - 1];     // Catch: IOException -> L107
        String r6 = r5.split("\\.")[0];     // Catch: IOException -> L107
        File r8 = new File(r11.getCacheDir(), r5);     // Catch: IOException -> L107
        new FileOutputStream(r8);     // Catch: IOException -> L107
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L110
        byte[] r10 = new byte[4096];     // Catch: Throwable -> L43
    L37:
        int r14 = r12.read(r10);     // Catch: Throwable -> L43
        if (r14 == (-1)) goto L40;
        r9.write(r10, 0, r14);     // Catch: Throwable -> L43
        goto L37
    L40:
        r9.flush();     // Catch: Throwable -> L43
        r9.close();     // Catch: Throwable -> L110
        goto L51
    L43:
        th = move-exception;
        throw th;     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L48
    L50:
        throw th;     // Catch: Throwable -> L110
    L48:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L110
    L51:
        Typeface r15 = Typeface.createFromFile(r8);     // Catch: IOException -> L107
        if (r8.delete() == true) goto L54;
        r8.getAbsolutePath();     // Catch: IOException -> L107
    L54:
        r1.put(r6, r15);     // Catch: IOException -> L107
    L56:
        if (r7.contains("../") == false) goto L58;
        r12.closeEntry();     // Catch: IOException -> L107
        goto L32
    L58:
        String[] r16 = r7.split("/");     // Catch: IOException -> L107
        r0.put(r16[r16.length - 1], BitmapFactory.decodeStream(r12));     // Catch: IOException -> L107
        goto L32
    L60:
        if (r4 == null) goto L62;
        Iterator r17 = r0.entrySet().iterator();
    L65:
        if (r17.hasNext() == false) goto L69;
        Map.Entry r18 = (Map.Entry) r17.next();
        Mxy r19 = pvs(r4, (String) r18.getKey());
        if (r19 == null) goto L65;
        r19.pvs(com.bytedance.adsdk.lottie.sUS.sUS.pvs((Bitmap) r18.getValue(), r19.pvs(), r19.icD()));
        goto L65
    L69:
        Iterator r110 = r1.entrySet().iterator();
    L71:
        if (r110.hasNext() == false) goto L81;
        Map.Entry r111 = (Map.Entry) r110.next();
        Iterator<com.bytedance.adsdk.lottie.vG.vG> r20 = r4.qh().values().iterator();
        boolean r21 = false;
    L74:
        if (r20.hasNext() == false) goto L78;
        com.bytedance.adsdk.lottie.vG.vG r22 = r20.next();
        if (r22.pvs().equals(r111.getKey()) == false) goto L74;
        r22.pvs((Typeface) r111.getValue());
        r21 = true;
        goto L74
    L78:
        if (r21 == true) goto L71;
        String r112 = (String) r111.getKey();
        goto L71
    L81:
        if (r0.isEmpty() == false) goto L96;
        Iterator<Map.Entry<String, Mxy>> r113 = r4.kj().entrySet().iterator();
    L84:
        if (r113.hasNext() == false) goto L96;
        Mxy r114 = r113.next().getValue();
        if (r114 == null) goto L87;
        String r23 = r114.Jd();
        BitmapFactory.Options r24 = new BitmapFactory.Options();
        r24.inScaled = true;
        r24.inDensity = 160;
        if (r23.startsWith("data:") == false) goto L84;
        if (r23.indexOf("base64,") <= 0) goto L84;
        byte[] r25 = Base64.decode(r23.substring(r23.indexOf(44) + 1), 0);     // Catch: IllegalArgumentException -> L95
        r114.pvs(BitmapFactory.decodeByteArray(r25, 0, r25.length, r24));
    L95:
        return null;
    L87:
        return null;
    L96:
        Iterator<Map.Entry<String, Mxy>> r115 = r4.kj().entrySet().iterator();
    L98:
        if (r115.hasNext() == false) goto L103;
        Map.Entry<String, Mxy> r116 = r115.next();
        if (r116.getValue().sUS() != null) goto L98;
        return new qh(new IllegalStateException("There is no image for " + r116.getValue().Jd()));
    L103:
        if (r13 == null) goto L106;
        com.bytedance.adsdk.lottie.vG.NB.pvs().pvs(r13, r4);
    L106:
        return new qh(r4);
    L62:
        return new qh(new IllegalArgumentException("Unable to parse composition"));
    L107:
        e = move-exception;
        return new qh(e);
    }

    @WorkerThread
    public static qh<sUS> icD(InputStream r1, String r2) {
        return pvs(r1, r2, true);
    }

    private static void icD(boolean r2) {
        ArrayList r3 = new ArrayList(icD);
        int r0 = 0;
    L4:
        if (r0 >= r3.size()) goto L6;
        r3.get(r0);
        r0 = r0 + 1;
        goto L4
    }

    private static Mxy pvs(sUS r2, String r3) {
        Iterator<Mxy> r4 = r2.kj().values().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Mxy r0 = r4.next();
        if (r0.Jd().equals(r3) == false) goto L4;
        return r0;
    L8:
        return null;
    }

    public static kj<sUS> pvs(Context r1, @RawRes int r2) {
        return pvs(r1, r2, vG(r1, r2));
    }

    public static kj<sUS> pvs(Context r2, @RawRes final int r3, final String r4) {
        final WeakReference r0 = new WeakReference(r2);
        final Context r5 = r2.getApplicationContext();
        return pvs(r4, new AnonymousClass5(r0, r5, r3, r4));
    }

    public static kj<sUS> pvs(Context r2, String r3) {
        return pvs(r2, r3, "url_".concat(String.valueOf(r3)));
    }

    public static kj<sUS> pvs(final Context r1, final String r2, final String r3) {
        return pvs(r3, new AnonymousClass1(r1, r2, r3));
    }

    public static kj<sUS> pvs(final InputStream r1, final String r2) {
        return pvs(r2, new AnonymousClass6(r1, r2));
    }

    private static kj<sUS> pvs(final String r3, Callable<qh<sUS>> r4) {
        if (r3 != null) goto L4;
        final sUS r0 = null;
    L5:
        if (r0 != null) goto L7;
        if (r3 == null) goto L13;
        Map<String, kj<sUS>> r1 = pvs;
        if (r1.containsKey(r3) == false) goto L13;
        return r1.get(r3);
    L13:
        kj<sUS> r2 = new kj(r4);
        if (r3 == null) goto L20;
        final AtomicBoolean r5 = new AtomicBoolean(false);
        r2.pvs(new AnonymousClass2(r3, r5));
        r2.vG(new AnonymousClass3(r3, r5));
        if (r5.get() == true) goto L20;
        Map<String, kj<sUS>> r6 = pvs;
        r6.put(r3, r2);
        if (r6.size() != 1) goto L20;
        icD(false);
    L20:
        return r2;
    L7:
        return new kj(new AnonymousClass7(r0));
    L4:
        r0 = com.bytedance.adsdk.lottie.vG.NB.pvs().pvs(r3);
        goto L5
    }

    @WorkerThread
    public static qh<sUS> pvs(Context r0, ZipInputStream r1, String r2) {
        qh<sUS> r3 = icD(r0, r1, r2);     // Catch: Throwable -> L5
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r1);
        return r3;
    L5:
        th = move-exception;
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r1);
        throw th;
    }

    @WorkerThread
    public static qh<sUS> pvs(JsonReader r1, String r2) {
        return pvs(r1, r2, true);
    }

    private static qh<sUS> pvs(JsonReader r2, String r3, boolean r4) {
        sUS r0 = ny.pvs(r2);     // Catch: Throwable -> L6 Exception -> L8
        com.bytedance.adsdk.lottie.vG.NB.pvs().pvs(r3, r0);     // Catch: Throwable -> L6 Exception -> L8
        qh<sUS> r5 = new qh(r0);     // Catch: Throwable -> L6 Exception -> L8
        if (r4 == false) goto L5;
        pvs(r2);
    L5:
        return r5;
    L6:
        th = move-exception;
        if (r4 == false) goto L15;
        pvs(r2);
    L15:
        throw th;
    L8:
        e = move-exception;
        qh<sUS> r1 = new qh(e);     // Catch: Throwable -> L6
        if (r4 == false) goto L12;
        pvs(r2);
    L12:
        return r1;
    }

    @WorkerThread
    private static qh<sUS> pvs(InputStream r2, String r3, boolean r4) {
        qh<sUS> r5 = pvs(new JsonReader(new InputStreamReader(r2)), r3);     // Catch: Throwable -> L6
        if (r4 == false) goto L5;
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r2);
    L5:
        return r5;
    L6:
        th = move-exception;
        if (r4 == false) goto L9;
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r2);
    L9:
        throw th;
    }

    static /* synthetic */ Map pvs() {
        return pvs;
    }

    public static void pvs(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        return;
    L5:
        e = move-exception;
        throw e;
    }

    static /* synthetic */ void pvs(boolean r0) {
        icD(r0);
    }

    private static boolean pvs(Context r1) {
        if ((r1.getResources().getConfiguration().uiMode & 48) != 32) goto L6;
        return true;
    L6:
        return false;
    }

    @WorkerThread
    public static qh<sUS> vG(Context r2, String r3) {
        return vG(r2, r3, "asset_".concat(String.valueOf(r3)));
    }

    @WorkerThread
    public static qh<sUS> vG(Context r2, String r3, String r4) {
    L11:
        e = move-exception;
        return new qh(e);
    L3:
        if (r3.endsWith(".zip") == true) goto L10;
        if (r3.endsWith(".lottie") == true) goto L10;
        return icD(r2.getAssets().open(r3), r4);
    L10:
        return pvs(r2, new ZipInputStream(r2.getAssets().open(r3)), r4);
    }

    private static String vG(Context r2, @RawRes int r3) {
        StringBuilder r0 = new StringBuilder("rawRes");
        if (pvs(r2) == false) goto L5;
        String r4 = "_night_";
    L6:
        r0.append(r4);
        r0.append(r3);
        return r0.toString();
    L5:
        r4 = "_day_";
        goto L6
    }
}
