package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class IF {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final String A06 = null;
    public static final Pattern A07 = null;
    public static final Pattern A08 = null;
    public static final Pattern A09 = null;
    public static final int[] A0A = null;

    public static String A0J(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 3);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0U() {
        A00 = new byte[]{-110, -102, -66, -37, -32, -25, -22, -83, -77, -32, -42, -28, -31, -37, -42, -110, 122, 125, -80, -106, -126, -101, -74, -126, -69, -123, -126, -114, -78, -48, -121, -46, 126, 60, 112, 120, 112, 120, 112, 120, 112, 120, 61, 112, 65, 60, 112, 120, 112, 120, 61, 112, 65, 60, 112, 120, 112, 120, 61, 111, 104, -120, 113, 60, 112, 120, 112, 120, 61, 78, 60, 112, 120, 112, 120, 61, 78, 60, 112, 120, 112, 120, 61, 60, 111, 112, 66, 64, 113, 60, 112, 120, Utf8.REPLACEMENT_BYTE, 61, 61, 83, 60, 111, 110, -114, 113, -112, 60, 60, 112, Utf8.REPLACEMENT_BYTE, -112, 112, 65, 61, 60, 112, 120, 83, 112, 120, 61, 78, 83, 60, 112, 120, 112, 120, 61, 61, 61, 83, 112, 103, 66, 54, 62, -114, -68, -17, -26, -57, -29, -40, -16, -36, -23, -61, -32, -39, -90, -87, -91, -81, -91, -85, -74, -75, -89, -114, -103, -82, 120, 125, 121, -113, -96, 120, 120, -85, -128, 125, -119, -83, 122, 121, -87, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -99, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -108, 121, -113, 120, -92, 120, 120, -85, -128, 125, -119, -83, 122, 121, -104, 121, -113, 120, 120, -85, -128, 125, -119, -83, 122, 121, -99, 121, -113, 120, 120, -85, -128, 125, -119, 126, -83, 122, 121, -93, 121, -113, 121, -113, 116, -45, -42, -39, -46};
    }

    static {
        A01 = new String[]{"JF8j3t1HwJT5EX7h2jp0j9eMtppSOce9", "bVB", "ltH01aD2TBhyeSmW2ET0a07tTk5QkmFr", "AMMPHbHSbjritPLyUoLBmXYgXqsBcTWc", "Cd17kVbH8oozZtTedkioqyMXzNiJv0jO", "AlRpG3C8qavF3k0fHF7MzZY1YCESWA0o", "tU2sByQXaXHMLRkvLgWzE699OjFwn00c", "PTr"};
        A0U();
        if (Build.VERSION.SDK_INT == 25) goto L5;
    L9:
        int r6 = Build.VERSION.SDK_INT;
    L7:
        A02 = r6;
        String r1 = Build.DEVICE;
        A03 = r1;
        String r5 = Build.MANUFACTURER;
        A05 = r5;
        String r4 = Build.MODEL;
        A06 = r4;
        StringBuilder r3 = new StringBuilder().append(r1);
        String r2 = A0J(130, 2, 19);
        A04 = r3.append(r2).append(r4).append(r2).append(r5).append(r2).append(r6).toString();
        A08 = Pattern.compile(A0J(33, 95, 17));
        A09 = Pattern.compile(A0J(157, 84, 77));
        A07 = Pattern.compile(A0J(16, 17, 82));
        A0A = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        return;
    L5:
        if (Build.VERSION.CODENAME.charAt(0) != 'O') goto L9;
        r6 = 26;
        goto L7
    }

    public static float A00(float r0, float r1, float r2) {
        return Math.max(r1, Math.min(r0, r2));
    }

    public static int A01(int r1) {
        switch(r1) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L7;
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        return 131072;
    L7:
        return 131072;
    L8:
        return 13107200;
    L10:
        return 3538944;
    L12:
        return 16777216;
    L5:
        throw new IllegalStateException();
    }

    public static int A02(int r0) {
        switch(r0) {
            case 8: goto L11;
            case 16: goto L9;
            case 24: goto L7;
            case 32: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 1073741824;
    L7:
        return Integer.MIN_VALUE;
    L9:
        return 2;
    L11:
        return 3;
    }

    public static int A03(int r1) {
        switch(r1) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L9;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            case 11: goto L4;
            case 12: goto L17;
            case 13: goto L5;
            case 14: goto L17;
            default: goto L4;
        };
    L4:
        return 3;
    L5:
        return 1;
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
        return 3;
    }

    public static int A04(int r0, int r1) {
        return ((r0 + r1) - 1) / r1;
    }

    public static int A05(int r0, int r1) {
        switch(r0) {
            case -2147483648: goto L11;
            case 2: goto L9;
            case 3: goto L7;
            case 4: goto L6;
            case 1073741824: goto L6;
            default: goto L4;
        };
    L7:
        return r1;
    L4:
        throw new IllegalArgumentException();
    L6:
        return r1 * 4;
    L9:
        return r1 * 2;
    L11:
        return r1 * 3;
    }

    public static int A06(int r0, int r1, int r2) {
        return Math.max(r1, Math.min(r0, r2));
    }

    public static int A07(long r1, long r3) {
        if (r1 >= r3) goto L7;
        return -1;
    L7:
        if (r1 != r3) goto L9;
        return 0;
    L9:
        return 1;
    }

    public static int A08(String r7) {
        int r4 = r7.length();
        if (r4 > 4) goto L14;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        int r6 = 0;
        String[] r2 = A01;
        String r1 = r2[0];
        String r3 = r2[2];
        int r5 = r1.charAt(23);
        int length = r3.charAt(23);
        if (r5 == length) goto L17;
        String[] r8 = A01;
        r8[5] = "RAd5UdX59OQjNDT3JxhhOApVs8jjNxSn";
        r8[6] = "KQUp7Xf1mOR3tMOGflwFtA5yHXTPdbTM";
        int r9 = 0;
    L8:
        if (r9 >= r4) goto L15;
        int r10 = r6 << 8;
        char r11 = r7.charAt(r9);
        String[] r12 = A01;
        String r13 = r12[7];
        String r14 = r12[1];
        int result = r13.length();
        int length2 = r14.length();
        if (result != length2) goto L12;
        String[] r15 = A01;
        r15[4] = "RubBwm4biJuQNNR1z7eA1TQZZC1gzQpZ";
        r15[3] = "Oqa0pFNkPWKQn3TTOi550MgIWhVzCj9Y";
        r6 = r10 | r11;
        r9 = r9 + 1;
        goto L8
    L12:
        throw new RuntimeException();
    L15:
        return r6;
    L17:
        throw new RuntimeException();
    L14:
        r0 = false;
        goto L5
    }

    public static int A09(byte[] r4, int r5, int r6, int r7) {
    L2:
        if (r5 >= r6) goto L4;
        int[] r2 = A0A;
        int i = r4[r5];
        int i2 = ((r7 >>> 24) ^ (i & 255)) & 255;
        r7 = (r7 << 8) ^ r2[i2];
        r5 = r5 + 1;
        goto L2
    L4:
        return r7;
    }

    public static int A0A(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L8;
        r3 = r3 ^ (-1);
    L5:
        if (r8 == false) goto L18;
        int index = r4.length;
        return Math.min(index - 1, r3);
    L18:
        return r3;
    L8:
        r3 = r3 + 1;
        int index2 = r4.length;
        if (r3 >= index2) goto L13;
        if (r4[r3] == r5) goto L8;
    L13:
        if (r7 == false) goto L5;
        r3 = r3 - 1;
        goto L5
    }

    public static int A0B(long[] r4, long r5, boolean r7, boolean r8) {
        int r3 = Arrays.binarySearch(r4, r5);
        if (r3 >= 0) goto L8;
        int index = r3 + 2;
        r3 = -index;
    L5:
        if (r8 == true) goto L7;
        return r3;
    L7:
        return Math.max(0, r3);
    L8:
        r3 = r3 - 1;
        if (r3 < 0) goto L13;
        if (r4[r3] == r5) goto L8;
    L13:
        if (r7 == false) goto L5;
        r3 = r3 + 1;
        goto L5
    }

    public static long A0C(long r4, float r6) {
        if (r6 != 1.0f) goto L5;
        return r4;
    L5:
        double r2 = r4 * ((double) r6);
        String[] r5 = A01;
        if (r5[5].charAt(4) == r5[6].charAt(4)) goto L10;
        String[] r7 = A01;
        r7[5] = "1ZOMuTiEMhtbRIz5bKadqRaXKsoHHbRP";
        r7[6] = "QnTjrxDrjRZtyDORwGSzxuPKKeihXfTh";
        return Math.round(r2);
    L10:
        throw new RuntimeException();
    }

    public static long A0D(long r4, float r6) {
        if (r6 != 1.0f) goto L6;
        return r4;
    L6:
        return Math.round(r4 / ((double) r6));
    }

    public static long A0E(long r0, long r2, long r4) {
        return Math.max(r2, Math.min(r0, r4));
    }

    public static long A0F(long r6, long r8, long r10) {
        if (r10 < r8) goto L9;
        if ((r10 % r8) != 0) goto L9;
        return r6 / (r10 / r8);
    L9:
        if (r10 >= r8) goto L19;
        if ((r8 % r10) != 0) goto L19;
        long r7 = r6 * (r8 / r10);
        String[] r2 = A01;
        if (r2[0].charAt(23) == r2[2].charAt(23)) goto L17;
        String[] r3 = A01;
        r3[4] = "59M0YOVKrDavuRzBNhchXtbiUTOLY6ct";
        r3[3] = "nv0qDcEpgEd8nCO6bp9kjANCF9utEQKg";
        return r7;
    L17:
        throw new RuntimeException();
    L19:
        return (long) (r6 * (r8 / r10));
    }

    public static long A0G(long r5, long r7, long r9) {
        long r3 = r5 + r7;
        if (((r5 ^ r3) & (r7 ^ r3)) >= 0) goto L5;
        return r9;
    L5:
        return r3;
    }

    public static long A0H(long r7, long r9, long r11) {
        long r5 = r7 - r9;
        if (((r7 ^ r9) & (r7 ^ r5)) >= 0) goto L5;
        return r11;
    L5:
        return r5;
    }

    public static long A0I(long r11, AD r13, long r14, long r16) {
        if (AD.A04.equals(r13) == false) goto L5;
        return r11;
    L5:
        long r6 = A0H(r11, r13.A01, Long.MIN_VALUE);
        long r1 = A0G(r11, r13.A00, Long.MAX_VALUE);
        boolean r5 = true;
        if (r6 <= r14) goto L8;
    L16:
        boolean firstSyncPositionValid = false;
    L11:
        if (r6 > r16) goto L17;
        String[] r2 = A01;
        String r3 = r2[7];
        String r0 = r2[1];
        if (r3.length() != r0.length()) goto L15;
        String[] r4 = A01;
        r4[4] = "rOtRm6QuRPH8qi2SZzi47vWl29tMYhIG";
        r4[3] = "R6btjf1RMRc5keSJHvpqh3VTGKeww4Yd";
        if (r16 > r1) goto L17;
    L20:
        if (firstSyncPositionValid == false) goto L26;
        if (r5 == false) goto L26;
        long maxPositionUs = r14 - r11;
        long r7 = Math.abs(maxPositionUs);
        long maxPositionUs2 = r16 - r11;
        if (r7 > Math.abs(maxPositionUs2)) goto L25;
        return r14;
    L25:
        return r16;
    L26:
        if (firstSyncPositionValid == false) goto L28;
        return r14;
    L28:
        if (r5 == false) goto L30;
        return r16;
    L30:
        return r6;
    L15:
        throw new RuntimeException();
    L17:
        r5 = false;
        goto L20
    L8:
        if (r14 > r1) goto L16;
        firstSyncPositionValid = true;
        goto L11
    }

    public static String A0K(Context r4, String r5) {
        String r2 = r4.getPackageName();     // Catch: PackageManager.NameNotFoundException -> L3
        String r6 = r4.getPackageManager().getPackageInfo(r2, 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L3
    L4:
        StringBuilder r3 = new StringBuilder().append(r5);
        String versionName = A0J(132, 1, 12);
        StringBuilder r7 = r3.append(versionName).append(r6);
        String versionName2 = A0J(0, 16, 111);
        StringBuilder r1 = r7.append(versionName2);
        String versionName3 = Build.VERSION.RELEASE;
        StringBuilder r8 = r1.append(versionName3);
        String versionName4 = A0J(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 2, 68);
        StringBuilder r9 = r8.append(versionName4);
        String versionName5 = A0J(134, 18, 116);
        return r9.append(versionName5).toString();
    L3:
        r6 = A0J(133, 1, 76);
        goto L4
    }

    public static String A0L(String r1) {
        if (r1 != null) goto L8;
        return null;
    L8:
        return new Locale(r1).getISO3Language();
    L7:
        return A0M(r1);
    }

    public static String A0M(String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.toLowerCase(Locale.US);
    }

    public static String A0N(String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.toUpperCase(Locale.US);
    }

    public static String A0O(String r8) {
        int r6 = r8.length();
        int r7 = 0;
        int i = 0;
    L3:
        if (i >= r6) goto L8;
        int percentCharacterCount = r8.charAt(i);
        if (percentCharacterCount != 37) goto L7;
        r7 = r7 + 1;
    L7:
        i = i + 1;
        goto L3
    L8:
        if (r7 != 0) goto L10;
        return r8;
    L10:
        int length = r7 * 2;
        int startOfNotEscaped = r6 - length;
        StringBuilder r4 = new StringBuilder(startOfNotEscaped);
        Matcher r3 = A07.matcher(r8);
        int expectedLength = 0;
    L11:
        if (r7 <= 0) goto L15;
        if (r3.find() == false) goto L15;
        int length2 = Integer.parseInt(r3.group(1), 16);
        char r1 = (char) length2;
        int length3 = r3.start();
        r4.append(r8, expectedLength, length3).append(r1);
        expectedLength = r3.end();
        r7 = r7 - 1;
    L15:
        if (expectedLength >= r6) goto L17;
        r4.append(r8, expectedLength, r6);
    L17:
        int length4 = r4.length();
        if (length4 == startOfNotEscaped) goto L22;
        return null;
    L22:
        return r4.toString();
    }

    public static String A0P(String r1, Object... r2) {
        return String.format(Locale.US, r1, r2);
    }

    public static String A0Q(byte[] r3) {
        return new String(r3, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0R(byte[] r3, int r4, int r5) {
        return new String(r3, r4, r5, Charset.forName(A0J(152, 5, 94)));
    }

    public static String A0S(Object[] r5) {
        StringBuilder r4 = new StringBuilder();
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L10;
        r4.append(r5[r3].getClass().getSimpleName());
        if (r3 >= (r5.length - 1)) goto L8;
        r4.append(A0J(130, 2, 19));
    L8:
        r3 = r3 + 1;
        goto L4
    L10:
        return r4.toString();
    }

    public static ExecutorService A0T(String r1) {
        return Executors.newSingleThreadExecutor(new IE(r1));
    }

    public static void A0V(Parcel r0, boolean r1) {
        r0.writeInt(r1 ? 1 : 0);
    }

    public static void A0W(InterfaceC3331Gu r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void A0X(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static void A0Y(Throwable r0) {
        A0Z(r0);
        throw null;
    }

    public static <T extends Throwable> void A0Z(Throwable r0) throws Throwable {
        throw r0;
    }

    public static void A0a(long[] r8, long r9, long r11) {
        if (r11 < r9) goto L15;
        long r0 = r11 % r9;
        String[] r2 = A01;
        if (r2[7].length() != r2[1].length()) goto L7;
        String[] r3 = A01;
        r3[4] = "aDtdh5JcBBaWJ0l36IU12unkzAom61WH";
        r3[3] = "TKBn8eeBX9HT0995eIbPxApcyozCTpSm";
        if (r0 != 0) goto L15;
        long r12 = r11 / r9;
        int i = 0;
    L12:
        if (i >= r8.length) goto L31;
        long divisionFactor = r8[i];
        r8[i] = divisionFactor / r12;
        i = i + 1;
        goto L12
    L31:
        return;
    L7:
        throw new RuntimeException();
    L15:
        if (r11 < r9) goto L17;
    L22:
        double r4 = r9 / r11;
        int r5 = 0;
    L23:
        int r6 = r8.length;
        String[] r7 = A01;
        if (r7[7].length() == r7[1].length()) goto L28;
        String[] r10 = A01;
        r10[5] = "z2P3U6eAjWkNd94QbMv3FZH2cw2CwROX";
        r10[6] = "fla9XWK4U9FolyznFRaDI9c5wGrhI32q";
        if (r5 < r6) goto L27;
        return;
    L27:
        double multiplicationFactor = (long) (r8[r5] * r4);
        r8[r5] = multiplicationFactor;
        r5 = r5 + 1;
        goto L23
    L28:
        String[] r13 = A01;
        r13[7] = "FjF";
        r13[1] = "mVF";
        if (r5 < r6) goto L27;
        return;
    L17:
        if ((r9 % r11) != 0) goto L22;
        long r14 = r9 / r11;
        int i2 = 0;
    L20:
        if (i2 >= r8.length) goto L38;
        long multiplicationFactor2 = r8[i2];
        r8[i2] = multiplicationFactor2 * r14;
        i2 = i2 + 1;
        goto L20
    }

    public static boolean A0b(int r1) {
        if (r1 != Integer.MIN_VALUE) goto L5;
    L6:
        return true;
    L5:
        if (r1 == 1073741824) goto L6;
        return false;
    }

    public static boolean A0c(int r1) {
        if (r1 != 3) goto L5;
    L12:
        return true;
    L5:
        if (r1 == 2) goto L12;
        if (r1 == Integer.MIN_VALUE) goto L12;
        if (r1 == 1073741824) goto L12;
        if (r1 == 4) goto L12;
        return false;
    }

    public static boolean A0d(int r1) {
        if (r1 != 10) goto L5;
    L6:
        return true;
    L5:
        if (r1 == 13) goto L6;
        return false;
    }

    public static boolean A0e(Uri r3) {
        String r4 = r3.getScheme();
        if (TextUtils.isEmpty(r4) == true) goto L6;
        String scheme = A0J(241, 4, 106);
        if (scheme.equals(r4) == true) goto L6;
        return false;
    L6:
        return true;
    }

    public static boolean A0f(Parcel r0) {
        if (r0.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A0g(Object r0, Object r1) {
        if (r0 != null) goto L9;
        if (r1 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r0.equals(r1);
    }

    public static byte[] A0h(String r6) {
        byte[] r5 = new byte[r6.length() / 2];
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L6;
        int r3 = r4 * 2;
        int i = Character.digit(r6.charAt(r3), 16) << 4;
        r5[r4] = (byte) (i + Character.digit(r6.charAt(r3 + 1), 16));
        r4 = r4 + 1;
        goto L4
    L6:
        return r5;
    }

    public static byte[] A0i(String r3) {
        return r3.getBytes(Charset.forName(A0J(152, 5, 94)));
    }

    public static int[] A0j(List<Integer> r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        int r4 = r5.size();
        int[] r3 = new int[r4];
        String[] r2 = A01;
        String r1 = r2[5];
        String r6 = r2[6];
        int r7 = r1.charAt(4);
        int length = r6.charAt(4);
        if (r7 == length) goto L12;
        String[] r8 = A01;
        r8[4] = "qkJvasGIgi3zbdcmDWONWoV42QfeFSN8";
        r8[3] = "LbB8o9ruE6ZWqRf815tKqiwznPIX7mJm";
        int length2 = 0;
    L8:
        if (length2 >= r4) goto L10;
        r3[length2] = r5.get(length2).intValue();
        length2 = length2 + 1;
        goto L8
    L10:
        return r3;
    L12:
        throw new RuntimeException();
    }

    public static <T> T[] A0k(T[] r1, int r2) {
        if (r2 > r1.length) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        return (T[]) Arrays.copyOf(r1, r2);
    L7:
        r0 = false;
        goto L5
    }

    public static String[] A0l(String r1, String r2) {
        return r1.split(r2, -1);
    }

    public static String[] A0m(String r1, String r2) {
        return r1.split(r2, 2);
    }
}
