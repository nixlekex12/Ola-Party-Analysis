package com.applovin.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class yp {
    public static final int a = 0;
    public static final String b = null;
    public static final String c = null;
    public static final String d = null;
    public static final String e = null;
    public static final byte[] f = null;
    private static final Pattern g = null;
    private static final Pattern h = null;
    private static final Pattern i = null;
    private static final Pattern j = null;
    private static HashMap k;
    private static final String[] l = null;
    private static final String[] m = null;
    private static final int[] n = null;
    private static final int[] o = null;

    static {
        int r0 = Build.VERSION.SDK_INT;
        a = r0;
        String r1 = Build.DEVICE;
        b = r1;
        String r2 = Build.MANUFACTURER;
        c = r2;
        String r3 = Build.MODEL;
        d = r3;
        e = r1 + ", " + r3 + ", " + r2 + ", " + r0;
        f = new byte[0];
        g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        i = Pattern.compile("%([A-Fa-f0-9]{2})");
        j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, LocationRequest.PRIORITY_LOW_POWER, 97, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 115, 116, 125, 122, 137, 142, 135, TJ.FLAG_FORCESSE3, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 221, 218, 211, 212, LocationRequest.PRIORITY_NO_POWER, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, MaxErrorCodes.NO_FILL, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static float a(float r0, float r1, float r2) {
        return Math.max(r1, Math.min(r0, r2));
    }

    public static int a(int r3) {
        switch(r3) {
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        return 0;
    L5:
        int r4 = a;
        if (r4 < 23) goto L9;
        return 6396;
    L9:
        if (r4 < 21) goto L11;
        return 6396;
    L11:
        return 0;
    L12:
        return 1276;
    L14:
        return 252;
    L16:
        return 220;
    L18:
        return MaxErrorCodes.NO_FILL;
    L20:
        return 28;
    L22:
        return 12;
    L24:
        return 4;
    }

    public static int a(int r0, int r1) {
        return ((r0 + r1) - 1) / r1;
    }

    public static int a(int r0, int r1, int r2) {
        return Math.max(r1, Math.min(r0, r2));
    }

    public static int a(long r1, long r3) {
        if (r1 >= r3) goto L5;
        return -1;
    L5:
        if (r1 != r3) goto L7;
        return 0;
    L7:
        return 1;
    }

    public static int a(Context r1) {
        AudioManager r2 = (AudioManager) r1.getSystemService("audio");
        if (r2 != null) goto L6;
        return -1;
    L6:
        return r2.generateAudioSessionId();
    }

    public static int a(mc r7, long r8, boolean r10, boolean r11) {
        int r0 = r7.a() - 1;
        int r2 = 0;
    L3:
        if (r2 > r0) goto L8;
        int r3 = (r2 + r0) >>> 1;
        if (r7.a(r3) < r8) goto L6;
        r0 = r3 - 1;
        goto L3
    L6:
        r2 = r3 + 1;
        goto L3
    L8:
        if (r10 == false) goto L14;
        int r12 = r0 + 1;
        if (r12 >= r7.a()) goto L14;
        if (r7.a(r12) != r8) goto L14;
        return r12;
    L14:
        if (r11 == false) goto L19;
        if (r0 != (-1)) goto L19;
        return 0;
    L19:
        return r0;
    }

    public static int a(String r5) {
        if (r5 != null) goto L5;
        return 0;
    L5:
        String[] r6 = a(r5, "_");
        int r1 = r6.length;
        if (r1 >= 2) goto L8;
        return 0;
    L8:
        String r3 = r6[r1 - 1];
        if (r1 >= 3) goto L11;
    L13:
        boolean r7 = false;
    L19:
        int r0 = Integer.parseInt((String) a1.a(r3));     // Catch: NumberFormatException -> L18
        if (r7 == true) goto L17;
        return r0;
    L17:
        return -r0;
    L22:
        return 0;
    L11:
        if ("neg".equals(r6[r1 - 2]) == false) goto L13;
        r7 = true;
        goto L19
    }

    public static int a(ByteBuffer r1, int r2) {
        int r3 = r1.getInt(r2);
        if (r1.order() != ByteOrder.BIG_ENDIAN) goto L6;
        return r3;
    L6:
        return Integer.reverseBytes(r3);
    }

    public static int a(List r4, Comparable r5, boolean r6, boolean r7) {
        int r0 = Collections.binarySearch(r4, r5);
        if (r0 >= 0) goto L5;
        int r8 = ~r0;
    L14:
        if (r7 == true) goto L16;
        return r8;
    L16:
        return Math.min(r4.size() - 1, r8);
    L5:
        int r1 = r4.size();
    L6:
        int r2 = r0 + 1;
        if (r2 >= r1) goto L11;
        if (((Comparable) r4.get(r2)).compareTo(r5) != 0) goto L11;
        r0 = r2;
    L11:
        if (r6 == false) goto L13;
        r8 = r0;
        goto L14
    L13:
        r8 = r2;
        goto L14
    }

    public static int a(byte[] r3, int r4, int r5, int r6) {
    L2:
        if (r4 >= r5) goto L4;
        int r0 = r6 << 8;
        r6 = n[((r6 >>> 24) ^ (r3[r4] & 255)) & 255] ^ r0;
        r4 = r4 + 1;
        goto L2
    L4:
        return r6;
    }

    public static int a(int[] r2, int r3) {
        int r0 = 0;
    L4:
        if (r0 >= r2.length) goto L9;
        if (r2[r0] == r3) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    public static int a(int[] r3, int r4, boolean r5, boolean r6) {
        int r0 = Arrays.binarySearch(r3, r4);
        if (r0 >= 0) goto L5;
        int r7 = -(r0 + 2);
    L13:
        if (r6 == true) goto L15;
        return r7;
    L15:
        return Math.max(0, r7);
    L5:
        int r1 = r0 - 1;
        if (r1 < 0) goto L10;
        if (r3[r1] != r4) goto L10;
        r0 = r1;
    L10:
        if (r5 == false) goto L12;
        r7 = r0;
        goto L13
    L12:
        r7 = r1;
        goto L13
    }

    public static int a(long[] r5, long r6, boolean r8, boolean r9) {
        int r0 = Arrays.binarySearch(r5, r6);
        if (r0 >= 0) goto L5;
        int r7 = ~r0;
    L13:
        if (r9 == true) goto L15;
        return r7;
    L15:
        return Math.min(r5.length - 1, r7);
    L5:
        int r1 = r0 + 1;
        if (r1 >= r5.length) goto L10;
        if (r5[r1] != r6) goto L10;
        r0 = r1;
    L10:
        if (r8 == false) goto L12;
        r7 = r0;
        goto L13
    L12:
        r7 = r1;
        goto L13
    }

    public static long a(long r3) {
        if (r3 != (-9223372036854775807L)) goto L6;
        return System.currentTimeMillis();
    L6:
        return r3 + SystemClock.elapsedRealtime();
    }

    public static long a(long r2, float r4) {
        if (r4 != 1.0f) goto L6;
        return r2;
    L6:
        return Math.round(r2 * ((double) r4));
    }

    public static long a(long r3, long r5, long r7) {
        long r0 = r3 + r5;
        if (((r3 ^ r0) & (r5 ^ r0)) >= 0) goto L5;
        return r7;
    L5:
        return r0;
    }

    public static Point a(Context r4, Display r5) {
        if (r5.getDisplayId() == 0) goto L5;
    L28:
        Point r6 = new Point();
        int r0 = a;
        if (r0 < 23) goto L32;
        c(r5, r6);
    L35:
        return r6;
    L32:
        if (r0 < 17) goto L34;
        b(r5, r6);
        goto L35
    L34:
        a(r5, r6);
        goto L35
    L5:
        if (d(r4) == false) goto L28;
        if (a >= 28) goto L9;
        String r1 = "sys.display-size";
    L10:
        String r2 = b(r1);
        if (TextUtils.isEmpty(r2) == true) goto L21;
        String[] r3 = a(r2.trim(), "x");     // Catch: NumberFormatException -> L36
        if (r3.length != 2) goto L19;
        int r7 = Integer.parseInt(r3[0]);     // Catch: NumberFormatException -> L36
        int r8 = Integer.parseInt(r3[1]);     // Catch: NumberFormatException -> L36
        if (r7 <= 0) goto L19;
        if (r8 <= 0) goto L19;
        return new Point(r7, r8);
    L19:
        kc.b("Util", "Invalid display size: " + r2);
    L21:
        if ("Sony".equals(c) == false) goto L28;
        if (d.startsWith("BRAVIA") == false) goto L28;
        if (r4.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd") == false) goto L28;
        return new Point(3840, 2160);
    L9:
        r1 = "vendor.display-size";
        goto L10
    }

    public static Handler a() {
        return a(null);
    }

    public static Handler a(Handler.Callback r1) {
        return a((Looper) a1.b(Looper.myLooper()), r1);
    }

    public static Handler a(Looper r1, Handler.Callback r2) {
        return new Handler(r1, r2);
    }

    public static CharSequence a(CharSequence r1, int r2) {
        if (r1.length() > r2) goto L6;
        return r1;
    L6:
        return r1.subSequence(0, r2);
    }

    public static Object a(Object r0) {
        return r0;
    }

    public static String a(Context r2, String r3) {
        String r4 = r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L4
    L6:
        return r3 + "/" + r4 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";
    L4:
        r4 = "?";
        goto L6
    }

    public static String a(String r1, Object... r2) {
        return String.format(Locale.US, r1, r2);
    }

    public static String a(StringBuilder r11, Formatter r12, long r13) {
        if (r13 != (-9223372036854775807L)) goto L6;
        r13 = 0;
    L6:
        if (r13 >= 0) goto L8;
        String r2 = "-";
    L9:
        long r14 = (Math.abs(r13) + 500) / 1000;
        long r5 = r14 % 60;
        long r7 = (r14 / 60) % 60;
        long r15 = r14 / 3600;
        r11.setLength(0);
        if (r15 <= 0) goto L12;
        Formatter r16 = r12.format("%s%d:%02d:%02d", new Object[]{r2, Long.valueOf(r15), Long.valueOf(r7), Long.valueOf(r5)});
    L14:
        return r16.toString();
    L12:
        r16 = r12.format("%s%02d:%02d", new Object[]{r2, Long.valueOf(r7), Long.valueOf(r5)});
        goto L14
    L8:
        r2 = "";
        goto L9
    }

    public static String a(Locale r2) {
        if (a < 21) goto L6;
        return b(r2);
    L6:
        return r2.toString();
    }

    public static String a(byte[] r2) {
        return new String(r2, Charsets.UTF_8);
    }

    public static String a(byte[] r2, int r3, int r4) {
        return new String(r2, r3, r4, Charsets.UTF_8);
    }

    private static /* synthetic */ Thread a(String r3, Runnable r4) {
        return new com.yy.base.taskexecutor.hook.f(r4, r3, "\u200bcom.applovin.impl.yp", "com.applovin.impl.yp#a");
    }

    public static void a(Parcel r0, boolean r1) {
        r0.writeInt(r1 ? 1 : 0);
    }

    private static void a(Display r0, Point r1) {
        r0.getSize(r1);
    }

    public static void a(g5 r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void a(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void a(long[] r7, long r8, long r10) {
        int r2 = 0;
        if (r10 >= r8) goto L5;
    L10:
        if (r10 < r8) goto L12;
    L17:
        double r9 = r8 / r10;
    L19:
        if (r2 >= r7.length) goto L26;
        r7[r2] = (long) (r7[r2] * r9);
        r2 = r2 + 1;
        goto L19
    L26:
        return;
    L12:
        if ((r8 % r10) != 0) goto L17;
        long r11 = r8 / r10;
    L15:
        if (r2 >= r7.length) goto L25;
        r7[r2] = r7[r2] * r11;
        r2 = r2 + 1;
        goto L15
    L25:
        return;
    L5:
        if ((r10 % r8) != 0) goto L10;
        long r12 = r10 / r8;
    L8:
        if (r2 >= r7.length) goto L21;
        r7[r2] = r7[r2] / r12;
        r2 = r2 + 1;
        goto L8
    }

    public static boolean a(Uri r1) {
        String r2 = r1.getScheme();
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if ("file".equals(r2) == true) goto L8;
        return false;
    }

    public static boolean a(Handler r2, Runnable r3) {
        if (r2.getLooper().getThread().isAlive() == true) goto L7;
        return false;
    L7:
        if (r2.getLooper() != Looper.myLooper()) goto L11;
        r3.run();
        return true;
    L11:
        return r2.post(r3);
    }

    public static boolean a(Parcel r0) {
        if (r0.readInt() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean a(yg r3, yg r4, Inflater r5) {
        if (r3.a() > 0) goto L6;
        return false;
    L6:
        if (r4.b() >= r3.a()) goto L8;
        r4.a(r3.a() * 2);
    L8:
        if (r5 != null) goto L10;
        r5 = new Inflater();
    L10:
        r5.setInput(r3.c(), r3.d(), r3.a());
        int r6 = 0;
    L32:
        r6 = r6 + r5.inflate(r4.c(), r6, r4.b() - r6);     // Catch: Throwable -> L27 DataFormatException -> L30
        if (r5.finished() == true) goto L13;
        if (r5.needsDictionary() == true) goto L25;
        if (r5.needsInput() == true) goto L25;
        if (r6 != r4.b()) goto L32;
        r4.a(r4.b() * 2);     // Catch: Throwable -> L27 DataFormatException -> L30
    L25:
        r5.reset();
        return false;
    L13:
        r4.e(r6);     // Catch: Throwable -> L27 DataFormatException -> L30
        r5.reset();
        return true;
    L30:
        r5.reset();
        return false;
    L27:
        th = move-exception;
        r5.reset();
        throw th;
    }

    public static boolean a(Object r0, Object r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return r0.equals(r1);
    }

    public static byte[] a(InputStream r4) {
        byte[] r0 = new byte[4096];
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
    L3:
        int r2 = r4.read(r0);
        if (r2 == (-1)) goto L7;
        r1.write(r0, 0, r2);
        goto L3
    L7:
        return r1.toByteArray();
    }

    public static Object[] a(Object[] r0) {
        return r0;
    }

    public static Object[] a(Object[] r1, int r2) {
        if (r2 > r1.length) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        return Arrays.copyOf(r1, r2);
    L5:
        r0 = false;
        goto L6
    }

    public static Object[] a(Object[] r3, int r4, int r5) {
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        if (r5 <= r3.length) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        return Arrays.copyOfRange(r3, r4, r5);
    L5:
        r2 = false;
        goto L6
    }

    public static Object[] a(Object[] r3, Object[] r4) {
        Object[] r0 = Arrays.copyOf(r3, r3.length + r4.length);
        System.arraycopy(r4, 0, r0, r3.length, r4.length);
        return r0;
    }

    private static String[] a(Configuration r1) {
        return a(db0.a(androidx.appcompat.app.d.a(r1)), ",");
    }

    public static String[] a(String r1, String r2) {
        return r1.split(r2, -1);
    }

    public static int b(int r1) {
        if (r1 != 2) goto L5;
        return AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED;
    L5:
        if (r1 != 4) goto L7;
        return AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED;
    L7:
        if (r1 != 10) goto L9;
        return AuthCode.StatusCode.PERMISSION_NOT_EXIST;
    L9:
        if (r1 != 7) goto L11;
        return AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED;
    L11:
        if (r1 == 8) goto L18;
        switch(r1) {
            case 15: goto L24;
            case 16: goto L28;
            case 17: goto L25;
            case 18: goto L28;
            case 19: goto L25;
            case 20: goto L25;
            case 21: goto L25;
            case 22: goto L25;
            default: goto L13;
        };
    L13:
        switch(r1) {
            case 24: goto L16;
            case 25: goto L16;
            case 26: goto L16;
            case 27: goto L16;
            case 28: goto L16;
            default: goto L14;
        };
    L14:
        return AuthCode.StatusCode.PERMISSION_EXPIRED;
    L16:
        return 6002;
    L24:
        return 6003;
    L25:
        return AuthCode.StatusCode.PERMISSION_NOT_EXIST;
    L28:
        return AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED;
    L18:
        return 6003;
    }

    public static int b(int r4, int r5) {
        if (r4 == 2) goto L22;
        if (r4 != 3) goto L7;
        return r5;
    L7:
        if (r4 == 4) goto L20;
        if (r4 == 268435456) goto L22;
        if (r4 == 536870912) goto L18;
        if (r4 == 805306368) goto L20;
        throw new IllegalArgumentException();
    L18:
        return r5 * 3;
    L20:
        return r5 * 4;
    L22:
        return r5 * 2;
    }

    public static int b(List r3, Comparable r4, boolean r5, boolean r6) {
        int r0 = Collections.binarySearch(r3, r4);
        if (r0 >= 0) goto L5;
        int r7 = -(r0 + 2);
    L13:
        if (r6 == true) goto L15;
        return r7;
    L15:
        return Math.max(0, r7);
    L5:
        int r1 = r0 - 1;
        if (r1 < 0) goto L10;
        if (((Comparable) r3.get(r1)).compareTo(r4) != 0) goto L10;
        r0 = r1;
    L10:
        if (r5 == false) goto L12;
        r7 = r0;
        goto L13
    L12:
        r7 = r1;
        goto L13
    }

    public static int b(byte[] r2, int r3, int r4, int r5) {
    L2:
        if (r3 >= r4) goto L4;
        r5 = o[r5 ^ (r2[r3] & 255)];
        r3 = r3 + 1;
        goto L2
    L4:
        return r5;
    }

    public static int b(long[] r5, long r6, boolean r8, boolean r9) {
        int r0 = Arrays.binarySearch(r5, r6);
        if (r0 >= 0) goto L5;
        int r7 = -(r0 + 2);
    L13:
        if (r9 == true) goto L15;
        return r7;
    L15:
        return Math.max(0, r7);
    L5:
        int r1 = r0 - 1;
        if (r1 < 0) goto L10;
        if (r5[r1] != r6) goto L10;
        r0 = r1;
    L10:
        if (r8 == false) goto L12;
        r7 = r0;
        goto L13
    L12:
        r7 = r1;
        goto L13
    }

    public static long b(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L8;
        return r3;
    L8:
        return r3 * 1000;
    }

    public static long b(long r2, float r4) {
        if (r4 != 1.0f) goto L6;
        return r2;
    L6:
        return Math.round(r2 / ((double) r4));
    }

    public static long b(long r0, long r2, long r4) {
        return Math.max(r2, Math.min(r0, r4));
    }

    public static Handler b() {
        return b(null);
    }

    public static Handler b(Handler.Callback r1) {
        return a(d(), r1);
    }

    public static d9 b(int r2, int r3, int r4) {
        return new d9.b().f("audio/raw").c(r3).n(r4).j(r2).a();
    }

    public static String b(Context r1) {
        if (r1 == null) goto L10;
        TelephonyManager r2 = (TelephonyManager) r1.getSystemService("phone");
        if (r2 == null) goto L10;
        String r3 = r2.getNetworkCountryIso();
        if (TextUtils.isEmpty(r3) == true) goto L10;
        return Ascii.toUpperCase(r3);
    L10:
        return Ascii.toUpperCase(Locale.getDefault().getCountry());
    }

    private static String b(String r6) {
        Class<?> r0 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L4
        return (String) r0.getMethod("get", new Class[]{String.class}).invoke(r0, new Object[]{r6});
    L4:
        e = move-exception;
        kc.a("Util", "Failed to read system property " + r6, e);
        return null;
    }

    private static String b(Locale r0) {
        return r0.toLanguageTag();
    }

    public static String b(Object[] r3) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L10;
        r0.append(r3[r1].getClass().getSimpleName());
        if (r1 >= (r3.length - 1)) goto L8;
        r0.append(", ");
    L8:
        r1 = r1 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    public static /* synthetic */ Thread b(String r0, Runnable r1) {
        return a(r0, r1);
    }

    private static void b(Display r0, Point r1) {
        r0.getRealSize(r1);
    }

    public static String[] b(String r1, String r2) {
        return r1.split(r2, 2);
    }

    public static long c(int r2, int r3) {
        long r0 = i(r2) << 32;
        return i(r3) | r0;
    }

    public static long c(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L8;
        return r3;
    L8:
        return r3 / 1000;
    }

    public static long c(long r6, long r8, long r10) {
        if (r10 >= r8) goto L5;
    L8:
        if (r10 >= r8) goto L14;
        if ((r8 % r10) != 0) goto L14;
        return r6 * (r8 / r10);
    L14:
        return (long) (r6 * (r8 / r10));
    L5:
        if ((r10 % r8) != 0) goto L8;
        return r6 / (r10 / r8);
    }

    public static Point c(Context r2) {
        if (a < 17) goto L7;
        DisplayManager r0 = (DisplayManager) r2.getSystemService("display");
        if (r0 == null) goto L7;
        Display r1 = r0.getDisplay(0);
    L8:
        if (r1 != null) goto L11;
        r1 = ((WindowManager) a1.a((WindowManager) r2.getSystemService("window"))).getDefaultDisplay();
    L11:
        return a(r2, r1);
    L7:
        r1 = null;
        goto L8
    }

    public static String c(int r1) {
        if (r1 != 0) goto L4;
        return "NO";
    L4:
        if (r1 != 1) goto L6;
        return "NO_UNSUPPORTED_TYPE";
    L6:
        if (r1 != 2) goto L8;
        return "NO_UNSUPPORTED_DRM";
    L8:
        if (r1 != 3) goto L10;
        return "NO_EXCEEDS_CAPABILITIES";
    L10:
        if (r1 != 4) goto L14;
        return "YES";
    L14:
        throw new IllegalStateException();
    }

    private static HashMap c() {
        String[] r0 = Locale.getISOLanguages();
        HashMap r1 = new HashMap(r0.length + l.length);
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L9;
        String r5 = r0[r4];
        String r6 = new Locale(r5).getISO3Language();     // Catch: MissingResourceException -> L13
        if (TextUtils.isEmpty(r6) == true) goto L8;
        r1.put(r6, r5);     // Catch: MissingResourceException -> L13
    L8:
        r4 = r4 + 1;
    L9:
        String[] r7 = l;
        if (r3 >= r7.length) goto L12;
        r1.put(r7[r3], r7[r3 + 1]);
        r3 = r3 + 2;
        goto L9
    L12:
        return r1;
    }

    private static void c(Display r1, Point r2) {
        Display.Mode r3 = ab0.a(r1);
        r2.x = bb0.a(r3);
        r2.y = cb0.a(r3);
    }

    public static byte[] c(String r1) {
        return r1.getBytes(Charsets.UTF_8);
    }

    public static int d(int r1) {
        if (r1 != 8) goto L5;
        return 3;
    L5:
        if (r1 != 16) goto L7;
        return 2;
    L7:
        if (r1 != 24) goto L9;
        return 536870912;
    L9:
        if (r1 == 32) goto L12;
        return 0;
    L12:
        return 805306368;
    }

    public static long d(long r3, long r5, long r7) {
        long r0 = r3 - r5;
        long r6 = r5 ^ r3;
        if (((r3 ^ r0) & r6) >= 0) goto L5;
        return r7;
    L5:
        return r0;
    }

    public static Looper d() {
        Looper r0 = Looper.myLooper();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return Looper.getMainLooper();
    }

    private static String d(String r4) {
        int r0 = 0;
    L3:
        String[] r1 = m;
        if (r0 >= r1.length) goto L10;
        if (r4.startsWith(r1[r0]) == true) goto L8;
        r0 = r0 + 2;
        goto L3
    L8:
        return r1[r0 + 1] + r4.substring(r1[r0].length());
    L10:
        return r4;
    }

    public static boolean d(Context r1) {
        UiModeManager r2 = (UiModeManager) r1.getApplicationContext().getSystemService("uimode");
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.getCurrentModeType() != 4) goto L7;
        return true;
    }

    public static int e(int r1) {
        if (r1 == 13) goto L17;
        switch(r1) {
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L9;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            default: goto L5;
        };
    L5:
        return 3;
    L7:
        return 2;
    L9:
        return 5;
    L11:
        return 4;
    L13:
        return 8;
    L15:
        return 0;
    L17:
        return 1;
    }

    public static ExecutorService e(final String r2) {
        return com.yy.base.taskexecutor.hook.a.i(new eb0(r2), "\u200bcom.applovin.impl.yp", "com.applovin.impl.yp#e");
    }

    public static String[] e() {
        String[] r0 = f();
        int r1 = 0;
    L4:
        if (r1 >= r0.length) goto L6;
        r0[r1] = f(r0[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public static String f(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r0 = r3.replace('_', '-');
        if (r0.isEmpty() == false) goto L8;
    L11:
        String r4 = Ascii.toLowerCase(r3);
        String r1 = b(r4, "-")[0];
        if (k != null) goto L14;
        k = c();
    L14:
        String r2 = (String) k.get(r1);
        if (r2 == null) goto L18;
        r4 = r2 + r4.substring(r1.length());
        r1 = r2;
    L18:
        if ("no".equals(r1) == true) goto L24;
        if ("i".equals(r1) == true) goto L24;
        if ("zh".equals(r1) == true) goto L24;
        return r4;
    L24:
        return d(r4);
    L8:
        if (r0.equals("und") == true) goto L11;
        r3 = r0;
        goto L11
    }

    public static boolean f(int r1) {
        if (r1 != 536870912) goto L5;
    L10:
        return true;
    L5:
        if (r1 == 805306368) goto L10;
        if (r1 == 4) goto L10;
        return false;
    }

    private static String[] f() {
        Configuration r0 = Resources.getSystem().getConfiguration();
        if (a < 24) goto L6;
        return a(r0);
    L6:
        return new String[]{a(r0.locale)};
    }

    public static boolean g(int r1) {
        if (r1 != 3) goto L5;
    L16:
        return true;
    L5:
        if (r1 == 2) goto L16;
        if (r1 == 268435456) goto L16;
        if (r1 == 536870912) goto L16;
        if (r1 == 805306368) goto L16;
        if (r1 == 4) goto L16;
        return false;
    }

    public static boolean h(int r1) {
        if (r1 != 10) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 13) goto L8;
        return false;
    }

    public static long i(int r4) {
        return ((long) r4) & 4294967295L;
    }
}
