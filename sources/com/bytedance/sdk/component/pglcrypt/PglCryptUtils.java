package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PglCryptUtils {
    private static volatile boolean icD = true;
    private static volatile PglCryptUtils pvs;

    static {
    }

    private PglCryptUtils() {
    }

    public static native byte[] bc(int r0, byte[] r1);

    public static PglCryptUtils getInstance() {
        if (pvs != null) goto L19;
        monitor-enter(PglCryptUtils.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs == null) goto L20;
    L13:
        monitor-exit(PglCryptUtils.class);     // Catch: Throwable -> L15
        goto L19
    L20:
        System.loadLibrary("pglarmor");     // Catch: Throwable -> L10
    L12:
        pvs = new PglCryptUtils();     // Catch: Throwable -> L15
        goto L13
    L11:
        icD = false;     // Catch: Throwable -> L15
    L19:
        return pvs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.InputStream, java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static String pvs(byte[] r8) {
        String r1 = null;
        r1 = null;
        ?? r2 = 0;
        r2 = 0;
        if (r8 != 0) goto L55;
    L51:
        return null;
    L55:
        if (r8.length == 0) goto L51;
        ByteArrayInputStream r3 = new ByteArrayInputStream(r8);     // Catch: Throwable -> L25 Exception -> L27
        r8 = new ByteArrayOutputStream();     // Catch: Throwable -> L25 Exception -> L27
        ?? r4 = new GZIPInputStream(r3);     // Catch: Exception -> L23 Throwable -> L40
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L19 Exception -> L21
    L11:
        int r6 = r4.read(r5);     // Catch: Throwable -> L19 Exception -> L21
        if (r6 == (-1)) goto L14;
        r8.write(r5, 0, r6);     // Catch: Throwable -> L19 Exception -> L21
        goto L11
    L14:
        r1 = r8.toString("utf-8");     // Catch: Throwable -> L19 Exception -> L21
        r3.close();     // Catch: Throwable -> L19 Exception -> L21
        r4.close();     // Catch: Exception -> L17
        r8.close();     // Catch: Exception -> L17
        r8 = r8;
    L54:
        return r1;
    L17:
        e = move-exception;
        String r9 = e.toString();
        Log.e("ARMOR", r9);
        r8 = r9;
        goto L54
    L21:
        e = move-exception;
        String r7 = r1;
        r2 = r4;
        Exception r10 = e;
        ?? r11 = r8;
    L29:
        Log.e("ARMOR", r10.toString());     // Catch: Throwable -> L40
        if (r2 != 0) goto L61;
    L34:
        if (r11 == 0) goto L38;
        r11.close();     // Catch: Exception -> L32
    L32:
        e = move-exception;
        r11 = e.toString();
        Log.e("ARMOR", r11);
    L38:
        r1 = r7;
        r8 = r11;
        goto L54
    L61:
        r2.close();     // Catch: Exception -> L32
    L19:
        Throwable th = th;
    L42:
        if (r4 != 0) goto L52;
    L46:
        if (r8 == 0) goto L50;
        r8.close();     // Catch: Exception -> L44
    L44:
        e = move-exception;
        Log.e("ARMOR", e.toString());
    L50:
        throw th;
    L52:
        r4.close();     // Catch: Exception -> L44
    L23:
        e = move-exception;
        r10 = e;
        r7 = null;
        r11 = r8;
        goto L29
    L27:
        e = move-exception;
        r11 = 0;
        r10 = e;
        r7 = null;
    L25:
        th = move-exception;
        r4 = 0;
        th = th;
        r8 = 0;
    L40:
        th = move-exception;
        r4 = r1;
        th = th;
        goto L42
    }

    private static byte[] pvs(String r5) {
        GZIPOutputStream r1 = null;
        if (r5 != null) goto L47;
    L43:
        return null;
    L47:
        if (r5.length() == 0) goto L43;
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: Throwable -> L18 Exception -> L20
        GZIPOutputStream r3 = new GZIPOutputStream(r2);     // Catch: Throwable -> L14 Exception -> L16
        r3.write(r5.getBytes("utf-8"));     // Catch: Exception -> L12 Throwable -> L32
        r3.close();     // Catch: Exception -> L25
        byte[] r4 = r2.toByteArray();     // Catch: Exception -> L25
        r2.close();     // Catch: Exception -> L25
        return r4;
    L12:
        e = e;
    L22:
        Log.e("ARMOR", e.toString());     // Catch: Throwable -> L32
        if (r3 == null) goto L27;
        r3.close();     // Catch: Exception -> L25
    L27:
        if (r2 == null) goto L54;
        byte[] r6 = r2.toByteArray();     // Catch: Exception -> L25
        r2.close();     // Catch: Exception -> L25
        return r6;
    L54:
        return null;
    L32:
        th = th;
        r1 = r3;
    L34:
        if (r1 != null) goto L48;
    L38:
        if (r2 == null) goto L42;
        r2.toByteArray();     // Catch: Exception -> L36
        r2.close();     // Catch: Exception -> L36
    L36:
        e = move-exception;
        Log.e("ARMOR", e.toString());
    L42:
        throw th;
    L48:
        r1.close();     // Catch: Exception -> L36
        goto L38
    L16:
        e = e;
        r3 = null;
    L14:
        th = th;
        goto L34
    L20:
        e = e;
        r2 = null;
        r3 = null;
    L18:
        th = th;
        r2 = null;
    L25:
        e = move-exception;
        Log.e("ARMOR", e.toString());
        return null;
    }

    public Pair<Integer, String> cypher4Decrypt(String r4) {
        if (icD == false) goto L5;
        if (r4 == null) goto L35;
        if (r4.length() == 0) goto L35;
        byte[] r5 = Base64.decode(r4, 0);
        if (r5 == null) goto L33;
        if (r5.length == 0) goto L33;
        byte[] r6 = bc(1011, r5);     // Catch: Throwable -> L18
    L20:
        if (r6 == null) goto L31;
        if (r6.length == 0) goto L31;
        String r7 = pvs(r6);
        if (TextUtils.isEmpty(r7) == false) goto L29;
        return new Pair(503, null);
    L29:
        return new Pair(0, r7);
    L31:
        return new Pair(506, null);
    L18:
        th = move-exception;
        Log.e("ARMOR", th.toString());
        r6 = null;
    L33:
        return new Pair(504, null);
    L35:
        return new Pair(502, null);
    L5:
        return new Pair(501, null);
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject r5) throws JSONException {
        if (icD == false) goto L5;
        if (r5 == null) goto L8;
        byte[] r6 = pvs(r5.toString());
        if (r6 == null) goto L32;
        if (r6.length == 0) goto L32;
        byte[] r7 = bc(1010, r6);     // Catch: Throwable -> L17
    L19:
        if (r7 == null) goto L30;
        if (r7.length == 0) goto L30;
        String r8 = Base64.encodeToString(r7, 0);
        JSONObject r2 = new JSONObject();
        if (TextUtils.isEmpty(r8) == true) goto L26;
        r2.put(CrashHianalyticsData.MESSAGE, r8);
        r2.put("cypher", 4);
        return new Pair(0, r2);
    L26:
        return new Pair(504, null);
    L30:
        return new Pair(505, null);
    L17:
        th = move-exception;
        Log.e("ARMOR", th.toString());
        r7 = null;
    L32:
        return new Pair(503, null);
    L8:
        return new Pair(502, null);
    L5:
        return new Pair(501, null);
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] r3) {
        if (icD == false) goto L5;
        if (r3 == null) goto L24;
        if (r3.length == 0) goto L24;
        byte[] r4 = bc(1010, r3);     // Catch: Throwable -> L13
    L15:
        if (r4 == null) goto L22;
        if (r4.length == 0) goto L22;
        return new Pair(0, r4);
    L22:
        return new Pair(505, null);
    L13:
        th = move-exception;
        Log.e("ARMOR", th.toString());
        r4 = null;
    L24:
        return new Pair(502, null);
    L5:
        return new Pair(501, null);
    }
}
