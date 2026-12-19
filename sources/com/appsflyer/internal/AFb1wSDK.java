package com.appsflyer.internal;

import android.text.TextUtils;
import android.util.TypedValue;
import com.appsflyer.AFLogger;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1wSDK {
    private static int AFInAppEventParameterName = 0;
    private static boolean AFInAppEventType = true;
    private static int AFKeystoreWrapper = 0;
    private static int afRDLog = 1;
    private static char[] valueOf;
    private static boolean values;

    static {
        valueOf = new char[]{'~', 131, '|', 145, 134, 138, 130, 144, 141};
        values = true;
        AFInAppEventParameterName = 29;
    }

    public AFb1wSDK() {
    }

    public static String AFInAppEventParameterName(String r5) {
        int r0 = afRDLog + 117;
        AFKeystoreWrapper = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 24;
    L6:
        String r3 = null;
        if (r1 == 24) goto L9;
        MessageDigest r2 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L15
        r2.reset();     // Catch: Exception -> L15
        r2.update(r5.getBytes(Charset.defaultCharset()));     // Catch: Exception -> L15
        return AFInAppEventParameterName(r2.digest());
    L9:
        MessageDigest r4 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L15
        r4.reset();     // Catch: Exception -> L15
        r4.update(r5.getBytes(Charset.defaultCharset()));     // Catch: Exception -> L15
        String r6 = AFInAppEventParameterName(r4.digest());     // Catch: Exception -> L15
        throw null;     // Catch: Throwable -> L11 Exception -> L13
    L13:
        e = move-exception;
        r3 = r6;
        e = e;
    L16:
        StringBuilder r7 = new StringBuilder("Error turning ");
        r7.append(r5.substring(0, 6));
        r7.append(".. to MD5");
        AFLogger.afErrorLog(r7.toString(), e);
        return r3;
    L11:
        th = move-exception;
        throw th;
    L15:
        e = e;
        goto L16
    L5:
        r1 = '.';
        goto L6
    }

    public static String AFInAppEventParameterName(Map<String, Object> r8) {
        String r0 = (String) r8.get("appsflyerKey");
        Object[] r3 = new Object[1];
        values(null, null, "\u0089\u0086\u0081\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), r3);
        String r2 = (String) r8.get(((String) r3[0]).intern());
        String r9 = (String) r8.get("uid");
        StringBuilder r4 = new StringBuilder();
        r4.append(r0.substring(0, 7));
        r4.append(r9.substring(0, 7));
        r4.append(r2.substring(r2.length() - 7));
        String r10 = AFInAppEventType(r4.toString());
        int r1 = AFKeystoreWrapper + 17;
        afRDLog = r1 % TJ.FLAG_FORCESSE3;
        int r5 = r1 % 2;
        return r10;
    }

    private static String AFInAppEventParameterName(byte[] r6) {
        Formatter r0 = new Formatter();
        int r1 = r6.length;
        int r2 = afRDLog + 55;
        AFKeystoreWrapper = r2 % TJ.FLAG_FORCESSE3;
        int r3 = r2 % 2;
        int r4 = 0;
    L4:
        if (r4 >= r1) goto L6;
        char r5 = '&';
    L7:
        if (r5 != '&') goto L8;
        int r7 = afRDLog + 113;
        AFKeystoreWrapper = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        r0.format("%02x", new Object[]{Byte.valueOf(r6[r4])});
        r4 = r4 + 1;
        goto L4
    L8:
        String r9 = r0.toString();
        r0.close();
        return r9;
    L6:
        r5 = 'R';
        goto L7
    }

    public static String AFInAppEventType(String r5) {
        int r0 = AFKeystoreWrapper + 59;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 'M';
    L6:
        String r4 = null;
        if (r1 == 'M') goto L11;
        MessageDigest r2 = MessageDigest.getInstance("SHA-1");     // Catch: Exception -> L9
        r2.reset();     // Catch: Exception -> L9
        r2.update(r5.getBytes(Charset.defaultCharset()));     // Catch: Exception -> L9
        return AFInAppEventParameterName(r2.digest());
    L11:
        MessageDigest r3 = MessageDigest.getInstance("SHA-1");     // Catch: Exception -> L9
        r3.reset();     // Catch: Exception -> L9
        r3.update(r5.getBytes(Charset.defaultCharset()));     // Catch: Exception -> L9
        r4 = AFInAppEventParameterName(r3.digest());     // Catch: Exception -> L9
        int r6 = 23 / 0;     // Catch: Exception -> L9 Throwable -> L15
    L19:
        return r4;
    L15:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        StringBuilder r7 = new StringBuilder("Error turning ");
        r7.append(r5.substring(0, 6));
        r7.append(".. to SHA1");
        AFLogger.afErrorLog(r7.toString(), e);
        goto L19
    L5:
        r1 = '3';
        goto L6
    }

    public static String AFInAppEventType(String r4, String r5) {
        Mac r1 = Mac.getInstance("HmacSHA256");     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        r1.init(new SecretKeySpec(r5.getBytes(Charset.defaultCharset()), "HmacSHA256"));     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        String r6 = AFKeystoreWrapper(r1.doFinal(r4.getBytes(Charset.defaultCharset()))).toLowerCase(Locale.getDefault());     // Catch: Throwable -> L6 NoSuchAlgorithmException -> L8
        int r7 = afRDLog + 35;
        AFKeystoreWrapper = r7 % TJ.FLAG_FORCESSE3;
        int r8 = r7 % 2;
        return r6;
    L6:
        e = move-exception;
        AFLogger.afErrorLog(e.getMessage(), e, true);
        return e.getMessage();
    }

    public static String AFInAppEventType(Map<String, Object> r6) {
        String r0 = (String) r6.get("appsflyerKey");
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        Object[] r3 = new Object[1];
        values(null, null, "\u0089\u0086\u0081\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", TextUtils.getOffsetBefore("", 0) + 127, r3);
        r1.append(r6.get(((String) r3[0]).intern()));
        String r2 = r1.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(r2);
        r4.append(r6.get("uid"));
        String r5 = r4.toString();
        StringBuilder r7 = new StringBuilder();
        r7.append(r5);
        r7.append(r6.get("installDate"));
        String r8 = r7.toString();
        StringBuilder r9 = new StringBuilder();
        r9.append(r8);
        r9.append(r6.get("counter"));
        String r10 = r9.toString();
        StringBuilder r11 = new StringBuilder();
        r11.append(r10);
        r11.append(r6.get("iaecounter"));
        String r12 = AFInAppEventType(AFInAppEventParameterName(r11.toString()));
        int r13 = afRDLog + 121;
        AFKeystoreWrapper = r13 % TJ.FLAG_FORCESSE3;
        if ((r13 % 2) == 0) goto L5;
        char r14 = 7;
    L6:
        if (r14 == 7) goto L11;
        return r12;
    L11:
        throw null;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L5:
        r14 = '\'';
        goto L6
    }

    public static String AFKeystoreWrapper(String r5) {
        int r0 = AFKeystoreWrapper + 123;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r2 = null;
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L5
        r3.update(r5.getBytes(Charset.defaultCharset()));     // Catch: Exception -> L5
        r2 = AFKeystoreWrapper(r3.digest());     // Catch: Exception -> L5
        int r6 = afRDLog + 63;
        AFKeystoreWrapper = r6 % TJ.FLAG_FORCESSE3;
        int r7 = r6 % 2;
    L7:
        return r2;
    L5:
        e = move-exception;
        StringBuilder r4 = new StringBuilder("Error turning ");
        r4.append(r5.substring(0, 6));
        r4.append(".. to SHA-256");
        AFLogger.afErrorLog(r4.toString(), e);
        goto L7
    }

    private static String AFKeystoreWrapper(byte[] r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.length;
        int r2 = 0;
    L4:
        if (r2 >= r1) goto L6;
        char r4 = ' ';
    L7:
        if (r4 != ' ') goto L9;
        int r3 = afRDLog + 25;
        AFKeystoreWrapper = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) == 0) goto L13;
        char r5 = 20;
    L15:
        if (r5 != 27) goto L16;
        r0.append(Integer.toString((r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 256, 16).substring(1));
        r2 = r2 + 1;
        goto L4
    L16:
        r0.append(Integer.toString((r6[r2] | 11180) - 21444, 74).substring(1));
        r2 = r2 + 19;
        goto L4
    L13:
        r5 = 27;
        goto L15
    L9:
        return r0.toString();
    L6:
        r4 = '-';
        goto L7
    }

    public static String values(String... r2) {
        int r0 = AFKeystoreWrapper + 21;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        int r1 = r0 % 2;
        String r3 = TextUtils.join("\u2063", r2);
        int r4 = AFKeystoreWrapper + 67;
        afRDLog = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        return r3;
    }

    private static void values(String r6, int[] r7, String r8, int r9, Object[] r10) {
        if (r8 == null) goto L4;
        Object r11 = r8.getBytes("ISO-8859-1");
    L4:
        byte[] r12 = (byte[]) r11;
        Object r13 = r6;
        if (r6 == null) goto L7;
        r13 = r6.toCharArray();
    L7:
        char[] r14 = (char[]) r13;
        Object r0 = AFg1mSDK.AFInAppEventParameterName;
        monitor-enter(r0);
        char[] r1 = valueOf;     // Catch: Throwable -> L37
        int r2 = AFInAppEventParameterName;     // Catch: Throwable -> L37
        if (values == false) goto L20;
        int r15 = r12.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r15;     // Catch: Throwable -> L37
        char[] r16 = new char[r15];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L13:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L15;
        int r17 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r3 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r5 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r16[r17] = (char) (r1[r12[r3 - r5] + r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r5 + 1;     // Catch: Throwable -> L37
        goto L13
    L15:
        String r18 = new String(r16);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r18;
        return;
    L20:
        if (AFInAppEventType == false) goto L29;
        int r19 = r14.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r19;     // Catch: Throwable -> L37
        char[] r20 = new char[r19];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L23:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L25;
        int r21 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r4 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r22 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r20[r21] = (char) (r1[r14[r4 - r22] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r22 + 1;     // Catch: Throwable -> L37
        goto L23
    L25:
        String r23 = new String(r20);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r23;
        return;
    L29:
        int r24 = r7.length;     // Catch: Throwable -> L37
        AFg1mSDK.AFInAppEventType = r24;     // Catch: Throwable -> L37
        char[] r25 = new char[r24];     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = 0;     // Catch: Throwable -> L37
    L31:
        if (AFg1mSDK.valueOf >= AFg1mSDK.AFInAppEventType) goto L33;
        int r26 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        int r27 = AFg1mSDK.AFInAppEventType - 1;     // Catch: Throwable -> L37
        int r28 = AFg1mSDK.valueOf;     // Catch: Throwable -> L37
        r25[r26] = (char) (r1[r7[r27 - r28] - r9] - r2);     // Catch: Throwable -> L37
        AFg1mSDK.valueOf = r28 + 1;     // Catch: Throwable -> L37
        goto L31
    L33:
        String r29 = new String(r25);     // Catch: Throwable -> L37
        monitor-exit(r0);     // Catch: Throwable -> L37
        r10[0] = r29;
        return;
    L37:
        th = move-exception;
        throw th;
    }

    public static boolean values(Map<String, Object> r5, String[] r6, AFb1dSDK r7) throws IllegalStateException {
        int r0 = AFKeystoreWrapper + 45;
        afRDLog = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L45;
        if (r5 != null) goto L7;
    L38:
        return false;
    L7:
        if (r5.isEmpty() == true) goto L38;
        int r1 = r6.length;
        int r2 = 0;
    L11:
        if (r2 >= r1) goto L13;
        char r4 = 29;
    L14:
        if (r4 != 29) goto L15;
        int r3 = AFKeystoreWrapper + 45;
        afRDLog = r3 % TJ.FLAG_FORCESSE3;
        if ((r3 % 2) != 0) goto L26;
        char r8 = 'X';
    L27:
        if (r8 == '&') goto L35;
        int r9 = 93 / 0;     // Catch: Throwable -> L32
        if (r5.containsKey(r6[r2]) == true) goto L37;
    L36:
        return false;
    L37:
        r2 = r2 + 1;
    L32:
        th = move-exception;
        throw th;
    L35:
        if (r5.containsKey(r6[r2]) == true) goto L37;
    L26:
        r8 = '&';
        goto L27
    L15:
        String r10 = (String) r5.remove("sig");
        if (r10 != null) goto L18;
        char r11 = '2';
    L19:
        if (r11 == '2') goto L22;
        String r12 = AFb1dSDK.AFKeystoreWrapper();
        StringBuilder r13 = new StringBuilder();
        r13.append(new JSONObject(r5));
        r13.append(r12);
        return AFInAppEventType(r13.toString(), AFb1xSDK.values(new WeakReference(r7.AFKeystoreWrapper.valueOf))).equals(r10);
    L22:
        return false;
    L18:
        r11 = 'G';
        goto L19
    L13:
        r4 = 'C';
        goto L14
    L45:
        throw null;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;
    }
}
