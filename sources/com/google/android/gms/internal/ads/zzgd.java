package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.ab0;
import com.applovin.impl.bb0;
import com.applovin.impl.cb0;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgd {
    public static final int zza = 0;
    public static final String zzb = null;
    public static final String zzc = null;
    public static final String zzd = null;
    public static final String zze = null;
    public static final byte[] zzf = null;
    private static final Pattern zzg = null;
    private static final Pattern zzh = null;
    private static final Pattern zzi = null;
    private static final Pattern zzj = null;

    @Nullable
    private static HashMap zzk;
    private static final String[] zzl = null;
    private static final String[] zzm = null;
    private static final int[] zzn = null;
    private static final int[] zzo = null;
    private static final int[] zzp = null;

    static {
        int r0 = Build.VERSION.SDK_INT;
        zza = r0;
        String r1 = Build.DEVICE;
        zzb = r1;
        String r2 = Build.MANUFACTURER;
        zzc = r2;
        String r3 = Build.MODEL;
        zzd = r3;
        zze = r1 + ", " + r3 + ", " + r2 + ", " + r0;
        zzf = new byte[0];
        zzg = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        zzh = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        zzi = Pattern.compile("%([A-Fa-f0-9]{2})");
        zzj = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        zzl = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        zzm = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        zzn = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        zzo = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        zzp = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, LocationRequest.PRIORITY_LOW_POWER, 97, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 115, 116, 125, 122, 137, 142, 135, TJ.FLAG_FORCESSE3, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 221, 218, 211, 212, LocationRequest.PRIORITY_NO_POWER, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, MaxErrorCodes.NO_FILL, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static String zzA(byte[] r2) {
        return new String(r2, zzfxs.zzc);
    }

    public static String zzB(byte[] r2, int r3, int r4) {
        return new String(r2, r3, r4, zzfxs.zzc);
    }

    public static String zzC(int r0) {
        switch(r0) {
            case -2: goto L19;
            case -1: goto L17;
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L5;
            default: goto L3;
        };
    L3:
        return "camera motion";
    L5:
        return "metadata";
    L7:
        return "image";
    L9:
        return "text";
    L11:
        return "video";
    L13:
        return "audio";
    L15:
        return "default";
    L17:
        return "unknown";
    L19:
        return "none";
    }

    public static String zzD(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r0 = r3.replace('_', '-');
        if (r0.isEmpty() == false) goto L8;
    L10:
        String r4 = zzfxm.zza(r3);
        int r1 = 0;
        String r2 = r4.split("-", 2)[0];
        if (zzk != null) goto L13;
        zzk = zzT();
    L13:
        String r5 = (String) zzk.get(r2);
        if (r5 == null) goto L17;
        r4 = r5.concat(String.valueOf(r4.substring(r2.length())));
        r2 = r5;
    L17:
        if ("no".equals(r2) == true) goto L24;
        if ("i".equals(r2) == true) goto L24;
        if ("zh".equals(r2) == true) goto L24;
        return r4;
    L24:
        String[] r6 = zzm;
        int r7 = r6.length;
        if (r1 >= 18) goto L34;
        if (r4.startsWith(r6[r1]) == true) goto L28;
        r1 = r1 + 2;
        goto L24
    L28:
        String r8 = r6[r1 + 1];
        String r9 = r4.substring(r6[r1].length());
        return String.valueOf(r8).concat(String.valueOf(r9));
    L34:
        return r4;
    L8:
        if (r0.equals("und") == true) goto L10;
        r3 = r0;
        goto L10
    }

    public static ExecutorService zzE(final String r2) {
        return com.yy.base.taskexecutor.hook.a.i(new zzgc(r2), "\u200bcom.google.android.gms.internal.ads.zzgd", "com.google.android.gms.internal.ads.zzgd#zzE");
    }

    public static void zzF(long[] r16, long r17, long r19) {
        int r1 = 0;
        RoundingMode r14 = RoundingMode.FLOOR;
        if (r19 >= 1000000) goto L5;
    L10:
        if (r19 < 1000000) goto L12;
    L17:
        int r15 = 0;
    L19:
        if (r15 >= r16.length) goto L43;
        long r2 = r16[r15];
        if (r2 == 0) goto L33;
        if (r19 >= r2) goto L26;
    L28:
        if (r19 < r2) goto L30;
    L32:
        r16[r15] = zzR(r2, 1000000, r19, r14);
        goto L33
    L30:
        if ((r2 % r19) != 0) goto L32;
        r16[r15] = zzgdu.zzc(1000000, zzgdu.zza(r2, r19, RoundingMode.UNNECESSARY));
        goto L33
    L26:
        if ((r19 % r2) != 0) goto L28;
        r16[r15] = zzgdu.zza(1000000, zzgdu.zza(r19, r2, RoundingMode.UNNECESSARY), r14);
    L33:
        r15 = r15 + 1;
        goto L19
    L43:
        return;
    L12:
        if ((1000000 % r19) != 0) goto L17;
        long r3 = zzgdu.zza(1000000, r19, RoundingMode.UNNECESSARY);
    L15:
        if (r1 >= r16.length) goto L42;
        r16[r1] = zzgdu.zzc(r16[r1], r3);
        r1 = r1 + 1;
        goto L15
    L42:
        return;
    L5:
        if ((r19 % 1000000) != 0) goto L10;
        long r4 = zzgdu.zza(r19, 1000000, RoundingMode.UNNECESSARY);
    L8:
        if (r1 >= r16.length) goto L34;
        r16[r1] = zzgdu.zza(r16[r1], r4, r14);
        r1 = r1 + 1;
        goto L8
    }

    public static boolean zzG(@Nullable Object r0, @Nullable Object r1) {
        if (r0 != null) goto L8;
        if (r1 == null) goto L5;
        return false;
    L5:
        return true;
    L8:
        return r0.equals(r1);
    }

    public static boolean zzH(SparseArray r0, int r1) {
        if (r0.indexOfKey(r1) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean zzI(zzfu r3, zzfu r4, @Nullable Inflater r5) {
        boolean r1 = false;
        if (r3.zzb() > 0) goto L6;
        return false;
    L6:
        if (r4.zzc() >= r3.zzb()) goto L8;
        int r0 = r3.zzb();
        r4.zzE(r0 + r0);
    L8:
        if (r5 != null) goto L10;
        r5 = new Inflater();
    L10:
        r5.setInput(r3.zzM(), r3.zzd(), r3.zzb());
        int r6 = 0;
    L29:
        r6 = r6 + r5.inflate(r4.zzM(), r6, r4.zzc() - r6);     // Catch: Throwable -> L23 DataFormatException -> L28
        if (r5.finished() == true) goto L13;
        if (r5.needsDictionary() == true) goto L26;
        if (r5.needsInput() == true) goto L26;
        if (r6 != r4.zzc()) goto L29;
        int r2 = r4.zzc();     // Catch: Throwable -> L23 DataFormatException -> L28
        r4.zzE(r2 + r2);     // Catch: Throwable -> L23 DataFormatException -> L28
        goto L29
    L13:
        r4.zzJ(r6);     // Catch: Throwable -> L23 DataFormatException -> L28
        r1 = true;
    L23:
        th = move-exception;
        r5.reset();
        throw th;
    L26:
        r5.reset();
        return r1;
    }

    public static boolean zzJ(Context r2) {
        if (zza >= 23) goto L5;
        return false;
    L5:
        if (r2.getPackageManager().hasSystemFeature("android.hardware.type.automotive") == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean zzK(int r1) {
        if (r1 != 3) goto L5;
        return true;
    L5:
        if (r1 != 2) goto L7;
        return true;
    L7:
        if (r1 != 268435456) goto L9;
        return true;
    L9:
        if (r1 != 21) goto L11;
        return true;
    L11:
        if (r1 != 1342177280) goto L13;
        return true;
    L13:
        if (r1 != 22) goto L15;
        return true;
    L15:
        if (r1 != 1610612736) goto L17;
        return true;
    L17:
        if (r1 == 4) goto L29;
        return false;
    L29:
        return true;
    }

    public static boolean zzL(Context r4) {
        int r0 = zza;
        if (r0 >= 29) goto L5;
    L14:
        return true;
    L5:
        if (r4.getApplicationInfo().targetSdkVersion < 29) goto L14;
        if (r0 != 30) goto L16;
        String r5 = zzd;
        if (zzfxm.zzc(r5, "moto g(20)") == true) goto L14;
        if (zzfxm.zzc(r5, "rmx3231") == true) goto L14;
        return false;
    L16:
        return false;
    }

    public static boolean zzM(int r1) {
        if (r1 != 10) goto L5;
        return true;
    L5:
        if (r1 == 13) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean zzN(Context r1) {
        UiModeManager r2 = (UiModeManager) r1.getApplicationContext().getSystemService("uimode");
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.getCurrentModeType() != 4) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean zzO(Handler r2, Runnable r3) {
        if (r2.getLooper().getThread().isAlive() == true) goto L7;
        return false;
    L7:
        if (r2.getLooper() != Looper.myLooper()) goto L11;
        r3.run();
        return true;
    L11:
        return r2.post(r3);
    }

    public static Object[] zzP(Object[] r1, int r2) {
        if (r2 > r1.length) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzd(r0);
        return Arrays.copyOf(r1, r2);
    L5:
        r0 = false;
        goto L6
    }

    private static int zzQ(int r2, int r3) {
        return (char) (zzo[r2 ^ (r3 >> 12)] ^ ((char) (r3 << 4)));
    }

    private static long zzR(long r8, long r10, long r12, RoundingMode r14) {
        long r0 = zzgdu.zzc(r8, r10);
        if (r0 != Long.MAX_VALUE) goto L5;
    L9:
        long r1 = zzgdu.zzb(Math.abs(r10), Math.abs(r12));
        long r11 = zzgdu.zza(r10, r1, RoundingMode.UNNECESSARY);
        long r13 = zzgdu.zza(r12, r1, RoundingMode.UNNECESSARY);
        long r2 = zzgdu.zzb(Math.abs(r8), Math.abs(r13));
        long r9 = zzgdu.zza(r8, r2, RoundingMode.UNNECESSARY);
        long r15 = zzgdu.zza(r13, r2, RoundingMode.UNNECESSARY);
        long r3 = zzgdu.zzc(r9, r11);
        if (r3 != Long.MAX_VALUE) goto L12;
    L16:
        double r16 = r9 * (r11 / r15);
        if (r16 <= 9.223372036854776E18d) goto L20;
        return Long.MAX_VALUE;
    L20:
        if (r16 >= (-9.223372036854776E18d)) goto L23;
        return Long.MIN_VALUE;
    L23:
        return zzgdp.zza(r16, r14);
    L12:
        if (r3 == Long.MIN_VALUE) goto L16;
        return zzgdu.zza(r3, r15, r14);
    L5:
        if (r0 == Long.MIN_VALUE) goto L9;
        return zzgdu.zza(r0, r12, r14);
    }

    @Nullable
    private static String zzS(String r6) {
        Class<?> r0 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L4
        return (String) r0.getMethod("get", new Class[]{String.class}).invoke(r0, new Object[]{r6});
    L4:
        e = move-exception;
        zzfk.zzd("Util", "Failed to read system property ".concat(r6), e);
        return null;
    }

    private static HashMap zzT() {
        String[] r0 = Locale.getISOLanguages();
        int r2 = r0.length;
        int r3 = zzl.length;
        HashMap r1 = new HashMap(r2 + 88);
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r2) goto L9;
        String r6 = r0[r5];
        String r7 = new Locale(r6).getISO3Language();     // Catch: MissingResourceException -> L13
        if (TextUtils.isEmpty(r7) == true) goto L8;
        r1.put(r7, r6);     // Catch: MissingResourceException -> L13
    L8:
        r5 = r5 + 1;
    L9:
        String[] r8 = zzl;
        int r9 = r8.length;
        if (r4 >= 88) goto L12;
        r1.put(r8[r4], r8[r4 + 1]);
        r4 = r4 + 2;
        goto L9
    L12:
        return r1;
    }

    public static int zza(long[] r3, long r4, boolean r6, boolean r7) {
        int r8 = Arrays.binarySearch(r3, r4);
        if (r8 < 0) goto L17;
    L5:
        r8 = r8 + 1;
        if (r8 >= r3.length) goto L9;
        if (r3[r8] == r4) goto L5;
    L9:
        if (r6 == true) goto L13;
        return r8;
    L13:
        return r8 - 1;
    L17:
        return ~r8;
    }

    public static int zzb(int[] r2, int r3, boolean r4, boolean r5) {
        int r0 = Arrays.binarySearch(r2, r3);
        if (r0 >= 0) goto L5;
        int r6 = -(r0 + 2);
    L12:
        if (r5 == true) goto L14;
        return r6;
    L14:
        return Math.max(0, r6);
    L5:
        r0 = r0 - 1;
        if (r0 < 0) goto L9;
        if (r2[r0] == r3) goto L5;
    L9:
        if (r4 == false) goto L11;
        r6 = r0 + 1;
        goto L12
    L11:
        r6 = r0;
        goto L12
    }

    public static int zzc(long[] r3, long r4, boolean r6, boolean r7) {
        int r8 = Arrays.binarySearch(r3, r4);
        if (r8 >= 0) goto L5;
        int r5 = -(r8 + 2);
    L10:
        if (r7 == true) goto L12;
        return r5;
    L12:
        return Math.max(0, r5);
    L5:
        r8 = r8 - 1;
        if (r8 < 0) goto L9;
        if (r3[r8] == r4) goto L5;
    L9:
        r5 = r8 + 1;
        goto L10
    }

    public static int zzd(byte[] r2, int r3, int r4, int r5) {
        int r6 = 0;
        int r7 = 65535;
    L3:
        if (r6 >= r4) goto L5;
        int r0 = r2[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = zzQ(r0 >> 4, r7);
        r7 = zzQ(r0 & 15, r8);
        r6 = r6 + 1;
        goto L3
    L5:
        return r7;
    }

    public static int zze(byte[] r3, int r4, int r5, int r6) {
    L2:
        if (r4 >= r5) goto L4;
        int r0 = r6 << 8;
        r6 = zzn[(r6 >>> 24) ^ (r3[r4] & 255)] ^ r0;
        r4 = r4 + 1;
        goto L2
    L4:
        return r6;
    }

    public static int zzf(byte[] r2, int r3, int r4, int r5) {
        int r6 = 0;
    L3:
        if (r3 >= r4) goto L5;
        r6 = zzp[r6 ^ (r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)];
        r3 = r3 + 1;
        goto L3
    L5:
        return r6;
    }

    public static int zzg(int r2) {
        if (r2 != 20) goto L5;
        return 30;
    L5:
        if (r2 == 22) goto L23;
        if (r2 == 30) goto L21;
        switch(r2) {
            case 2: goto L19;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L17;
            case 6: goto L17;
            case 7: goto L15;
            case 8: goto L15;
            case 9: goto L13;
            case 10: goto L13;
            case 11: goto L13;
            case 12: goto L13;
            default: goto L8;
        };
    L8:
        switch(r2) {
            case 14: goto L11;
            case 15: goto L26;
            case 16: goto L26;
            case 17: goto L26;
            case 18: goto L26;
            default: goto L9;
        };
    L9:
        return Integer.MAX_VALUE;
    L11:
        return 25;
    L26:
        return 28;
    L13:
        return 28;
    L15:
        return 23;
    L17:
        return 21;
    L19:
        return 3;
    L21:
        return 34;
    L23:
        return 31;
    }

    @SuppressLint({"InlinedApi"})
    public static int zzh(int r2) {
        switch(r2) {
            case 1: goto L25;
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L15;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L4;
            case 10: goto L9;
            case 11: goto L4;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        return 743676;
    L12:
        return 6396;
    L13:
        return 1276;
    L15:
        return 252;
    L17:
        return 220;
    L19:
        return MaxErrorCodes.NO_FILL;
    L21:
        return 28;
    L23:
        return 12;
    L25:
        return 4;
    L9:
        if (zza < 32) goto L12;
        return 737532;
    }

    public static int zzi(ByteBuffer r1, int r2) {
        int r3 = r1.getInt(r2);
        if (r1.order() != ByteOrder.BIG_ENDIAN) goto L6;
        return r3;
    L6:
        return Integer.reverseBytes(r3);
    }

    public static int zzj(int r1) {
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

    public static int zzk(@Nullable String r4) {
        int r0 = 0;
        if (r4 != null) goto L5;
        return 0;
    L5:
        String[] r5 = r4.split("_", -1);
        int r1 = r5.length;
        if (r1 >= 2) goto L8;
        return 0;
    L8:
        String r2 = r5[r1 - 1];
        if (r1 >= 3) goto L11;
    L13:
        boolean r6 = false;
    L14:
        r2.getClass();
        r0 = Integer.parseInt(r2);     // Catch: NumberFormatException -> L20
        if (r6 == false) goto L19;
        return -r0;
    L19:
        return r0;
    L11:
        if ("neg".equals(r5[r1 - 2]) == false) goto L13;
        r6 = true;
        goto L14
    }

    public static int zzl(int r1) {
        if (r1 != 8) goto L5;
        return 3;
    L5:
        if (r1 != 16) goto L7;
        return 2;
    L7:
        if (r1 != 24) goto L9;
        return 21;
    L9:
        if (r1 == 32) goto L12;
        return 0;
    L12:
        return 22;
    }

    public static int zzm(int r3, int r4) {
        if (r3 == 2) goto L26;
        if (r3 != 3) goto L7;
        return r4;
    L7:
        if (r3 == 4) goto L24;
        if (r3 == 21) goto L22;
        if (r3 == 22) goto L24;
        if (r3 == 268435456) goto L26;
        if (r3 == 1342177280) goto L22;
        if (r3 == 1610612736) goto L24;
        throw new IllegalArgumentException();
    L22:
        return r4 * 3;
    L24:
        return r4 * 4;
    L26:
        return r4 + r4;
    }

    public static int zzn(Uri r7) {
        String r0 = r7.getScheme();
        if (r0 != null) goto L5;
    L8:
        String r1 = r7.getLastPathSegment();
        if (r1 != null) goto L11;
        return 4;
    L11:
        int r3 = r1.lastIndexOf(46);
        if (r3 < 0) goto L40;
        String r2 = zzfxm.zza(r1.substring(r3 + 1));
        switch(r2.hashCode()) {
            case 104579: goto L26;
            case 108321: goto L23;
            case 3242057: goto L20;
            case 3299913: goto L17;
            default: goto L28;
        };
    L28:
        byte r4 = -1;
    L29:
        if (r4 == 0) goto L36;
        if (r4 == 1) goto L35;
        if (r4 == 2) goto L34;
        if (r4 == 3) goto L34;
        int r5 = 4;
    L37:
        if (r5 == 4) goto L40;
        return r5;
    L34:
        r5 = 1;
        goto L37
    L35:
        r5 = 2;
        goto L37
    L36:
        r5 = 0;
        goto L37
    L17:
        if (r2.equals("m3u8") == false) goto L28;
        r4 = 1;
        goto L29
    L20:
        if (r2.equals("isml") == false) goto L28;
        r4 = 3;
        goto L29
    L23:
        if (r2.equals("mpd") == false) goto L28;
        r4 = 0;
        goto L29
    L26:
        if (r2.equals("ism") == false) goto L28;
        r4 = 2;
    L40:
        Pattern r6 = zzj;
        String r8 = r7.getPath();
        r8.getClass();
        Matcher r9 = r6.matcher(r8);
        if (r9.matches() == false) goto L51;
        String r10 = r9.group(2);
        if (r10 != null) goto L45;
    L50:
        return 1;
    L45:
        if (r10.contains("format=mpd-time-csf") == false) goto L48;
        return 0;
    L48:
        if (r10.contains("format=m3u8-aapl") == false) goto L50;
        return 2;
    L51:
        return 4;
    L5:
        if (zzfxm.zzc("rtsp", r0) == false) goto L8;
        return 3;
    }

    public static long zzo(long r7, int r9) {
        return zzt(r7, r9, 1000000, RoundingMode.CEILING);
    }

    public static long zzp(long r2, float r4) {
        if (r4 != 1.0f) goto L6;
        return r2;
    L6:
        return Math.round(r2 * ((double) r4));
    }

    public static long zzq(long r2, float r4) {
        if (r4 != 1.0f) goto L6;
        return r2;
    L6:
        return Math.round(r2 / ((double) r4));
    }

    public static long zzr(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L8;
        return r3;
    L8:
        return r3 * 1000;
    }

    public static long zzs(long r7, int r9) {
        return zzt(r7, 1000000, r9, RoundingMode.FLOOR);
    }

    public static long zzt(long r6, long r8, long r10, RoundingMode r12) {
        if (r6 != 0) goto L5;
    L34:
        return 0;
    L5:
        if (r8 == 0) goto L34;
        if (r10 >= r8) goto L10;
    L14:
        if (r10 >= r8) goto L21;
        if ((r8 % r10) != 0) goto L21;
        return zzgdu.zzc(r6, zzgdu.zza(r8, r10, RoundingMode.UNNECESSARY));
    L21:
        if (r10 >= r6) goto L23;
    L27:
        if (r10 >= r6) goto L33;
        if ((r6 % r10) != 0) goto L33;
        return zzgdu.zzc(r8, zzgdu.zza(r6, r10, RoundingMode.UNNECESSARY));
    L33:
        return zzR(r6, r8, r10, r12);
    L23:
        if ((r10 % r6) != 0) goto L27;
        return zzgdu.zza(r8, zzgdu.zza(r10, r6, RoundingMode.UNNECESSARY), r12);
    L10:
        if ((r10 % r8) != 0) goto L14;
        return zzgdu.zza(r6, zzgdu.zza(r10, r8, RoundingMode.UNNECESSARY), r12);
    }

    public static long zzu(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L8;
        return r3;
    L8:
        return r3 / 1000;
    }

    public static Point zzv(Context r6) {
        DisplayManager r0 = (DisplayManager) r6.getSystemService("display");
        if (r0 == null) goto L5;
        Display r1 = r0.getDisplay(0);
    L6:
        if (r1 != null) goto L9;
        WindowManager r2 = (WindowManager) r6.getSystemService("window");
        r2.getClass();
        r1 = r2.getDefaultDisplay();
    L9:
        if (r1.getDisplayId() == 0) goto L11;
    L33:
        Point r4 = new Point();
        if (zza < 23) goto L36;
        Display.Mode r7 = ab0.a(r1);
        r4.x = bb0.a(r7);
        r4.y = cb0.a(r7);
        return r4;
    L36:
        r1.getRealSize(r4);
        return r4;
    L11:
        if (zzN(r6) == false) goto L33;
        if (zza >= 28) goto L15;
        String r3 = "sys.display-size";
    L16:
        String r5 = zzS(r3);
        if (TextUtils.isEmpty(r5) == true) goto L27;
        String[] r8 = r5.trim().split("x", -1);     // Catch: NumberFormatException -> L38
        if (r8.length != 2) goto L25;
        int r9 = Integer.parseInt(r8[0]);     // Catch: NumberFormatException -> L38
        int r10 = Integer.parseInt(r8[1]);     // Catch: NumberFormatException -> L38
        if (r9 <= 0) goto L25;
        if (r10 <= 0) goto L25;
        return new Point(r9, r10);
    L25:
        zzfk.zzc("Util", "Invalid display size: ".concat(String.valueOf(r5)));
    L27:
        if ("Sony".equals(zzc) == false) goto L33;
        if (zzd.startsWith("BRAVIA") == false) goto L33;
        if (r6.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd") == false) goto L33;
        return new Point(3840, 2160);
    L15:
        r3 = "vendor.display-size";
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    @RequiresApi
    public static AudioFormat zzw(int r1, int r2, int r3) {
        return new AudioFormat.Builder().setSampleRate(r1).setChannelMask(r2).setEncoding(r3).build();
    }

    public static Handler zzx(@Nullable Handler.Callback r2) {
        Looper r3 = Looper.myLooper();
        zzeq.zzb(r3);
        return new Handler(r3, null);
    }

    public static Looper zzy() {
        Looper r0 = Looper.myLooper();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return Looper.getMainLooper();
    }

    public static zzan zzz(int r2, int r3, int r4) {
        zzal r0 = new zzal();
        r0.zzX("audio/raw");
        r0.zzy(r3);
        r0.zzY(r4);
        r0.zzR(r2);
        return r0.zzad();
    }
}
