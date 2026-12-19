package tv.athena.live.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    private static final String a = null;

    static {
        a = File.separator;
    }

    public static void a(Context r9, String r10, String r11) throws Exception {
        if (TextUtils.isEmpty(r11) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r10) == true) goto L33;
        AssetManager r0 = r9.getAssets();
        File r1 = new File(r11);
        if (r1.exists() == true) goto L10;
        r1.mkdirs();
    L10:
        String[] r2 = r0.list(r10);
        if (r2.length <= 0) goto L24;
        int r3 = r2.length;
        int r4 = 0;
        String r5 = "";
    L13:
        if (r4 >= r3) goto L34;
        String r6 = r2[r4];
        if (TextUtils.isEmpty(r10) == true) goto L17;
        r5 = r10 + a + r6;
    L17:
        String[] r7 = r0.list(r5);
        if (TextUtils.isEmpty(r5) == false) goto L20;
    L22:
        c(r11 + a + r6, r0.open(r5));
    L23:
        r4 = r4 + 1;
        goto L13
    L20:
        if (r7.length <= 0) goto L22;
        a(r9, r5, r11 + a + r6);
        goto L23
    L34:
        return;
    L24:
        InputStream r12 = r0.open(r10);
        String r8 = a;
        if (r10.contains(r8) == false) goto L27;
        r10 = r10.substring(r10.lastIndexOf(r8));
    L27:
        c(r11 + r8 + r10, r12);
        return;
    }

    public static String b(Context r6, String r7) {
        a.f("AssetsFileHelper", "readFileFromAssets context =" + r6 + ",assetsPath =" + r7);
        BufferedReader r1 = null;
        if (r6 != null) goto L5;
    L58:
        return null;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L58;
        InputStreamReader r3 = new InputStreamReader(r6.getAssets().open(r7));     // Catch: Throwable -> L29 Exception -> L31
    L76:
        BufferedReader r8 = new BufferedReader(r3);     // Catch: Throwable -> L25 Exception -> L27
        String r9 = "";
    L67:
        String r4 = r8.readLine();     // Catch: Exception -> L23 Throwable -> L45
        if (r4 == null) goto L59;
        r9 = r9 + r4;     // Catch: Exception -> L23 Throwable -> L45
        goto L67
    L59:
        r8.close();     // Catch: IOException -> L16
    L65:
        r3.close();     // Catch: IOException -> L20
    L22:
        return r9;
    L20:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
    L16:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
    L23:
        e = e;
    L33:
        a.d("AssetsFileHelper", "readFileFromAssets", e);     // Catch: Throwable -> L45
        if (r8 != null) goto L72;
    L39:
        if (r3 != null) goto L61;
    L44:
        return null;
    L61:
        r3.close();     // Catch: IOException -> L42
    L42:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
        goto L44
    L72:
        r8.close();     // Catch: IOException -> L37
    L37:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
    L45:
        th = th;
        r1 = r8;
    L47:
        if (r1 != null) goto L63;
    L52:
        if (r3 == null) goto L79;
        r3.close();     // Catch: IOException -> L55
        throw th;
    L55:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
        throw th;
    L79:
        throw th;
    L63:
        r1.close();     // Catch: IOException -> L50
    L50:
        e = move-exception;
        a.d("AssetsFileHelper", "readFileFromAssets", e);
        goto L52
    L27:
        e = e;
        r8 = null;
    L25:
        th = th;
    L31:
        e = e;
        r8 = null;
        r3 = null;
    L29:
        th = th;
        r3 = null;
        goto L47
    }

    public static void c(String r3, InputStream r4) throws Exception {
        File r0 = new File(r3);
        if (r0.exists() == true) goto L11;
        FileOutputStream r5 = new FileOutputStream(r0);
        byte[] r1 = new byte[r4.available()];
    L5:
        int r2 = r4.read(r1);
        if (r2 == (-1)) goto L8;
        r5.write(r1, 0, r2);
        goto L5
    L8:
        r5.flush();
        r5.close();
        r4.close();
        return;
    }
}
