package com.appsflyer.internal;

import android.widget.ExpandableListView;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class AFa1vSDK {
    public static byte[] AppsFlyer2dXConversionCallback = null;
    public static byte[] getLevel = null;
    private static Object init = null;
    private static Object onAppOpenAttributionNative = null;
    public static byte[] onAttributionFailureNative = null;
    private static int onConversionDataFail = 1;
    private static int onConversionDataSuccess;
    public static final byte[] onDeepLinkingNative = null;
    public static int onInstallConversionDataLoadedNative;
    public static long onInstallConversionFailureNative;
    public static int onResponseErrorNative;
    public static final int onResponseNative = 0;

    private static String $$c(int r9, int r10, int r11) {
        int r0 = onConversionDataFail;
        int r1 = (r0 ^ 69) + ((r0 & 69) << 1);
        int r2 = r1 % TJ.FLAG_FORCESSE3;
        onConversionDataSuccess = r2;
        if ((r1 % 2) == 0) goto L5;
        boolean r3 = false;
    L6:
        if (r3 == false) goto L14;
        int r12 = -r11;
        int r4 = (r12 & 36) + (r12 | 36);
        int r13 = -r10;
        int r14 = ((r13 | 119) << 1) - (r13 ^ 119);
        byte[] r15 = onDeepLinkingNative;
        int r16 = r9 + 4;
        byte[] r5 = new byte[r4];
        int r6 = (r4 - 0) - 1;
        if (r15 != null) goto L10;
        boolean r7 = false;
    L11:
        if (r7 == false) goto L21;
        int r8 = r6;
        int r17 = 0;
    L13:
        int r18 = r14;
    L23:
        r5[r17] = (byte) r18;
        if (r17 != r8) goto L27;
        String r19 = new String(r5, 0);
        int r110 = onConversionDataSuccess;
        int r111 = ((r110 | 55) << 1) - (r110 ^ 55);
        onConversionDataFail = r111 % TJ.FLAG_FORCESSE3;
        int r112 = r111 % 2;
        return r19;
    L27:
        r17 = r17 + 1;
        int r113 = r15[r16];
        int r20 = (onConversionDataSuccess + 126) - 1;
        onConversionDataFail = r20 % TJ.FLAG_FORCESSE3;
        int r21 = r20 % 2;
        r14 = ((r18 - (~(-(-(-r113))))) - 1) - 3;
        r16 = r16 + 1;
    L21:
        int r22 = (r2 ^ 79) + ((r2 & 79) << 1);
        int r23 = r22 % TJ.FLAG_FORCESSE3;
        onConversionDataFail = r23;
        int r24 = r22 % 2;
        int r25 = (r23 + 46) - 1;
        onConversionDataSuccess = r25 % TJ.FLAG_FORCESSE3;
        int r26 = r25 % 2;
        r8 = r6;
        r17 = 0;
        r14 = ((r6 - (~(-(-(-r14))))) - 1) - 3;
        r16 = r16 + 1;
        goto L13
    L10:
        r7 = true;
        goto L11
    L14:
        int r114 = 114 >> r11;
        int r115 = r10 * 60;
        byte[] r27 = onDeepLinkingNative;
        r16 = ((r9 | 62) << 1) - (r9 ^ 62);
        r5 = new byte[r114];
        int r28 = (r114 ^ 165) + ((r114 & 165) << 1);
        int r116 = ((r28 | (-122)) << 1) - (r28 ^ (-122));
        if (r27 != null) goto L17;
        boolean r29 = true;
    L18:
        if (r29 == true) goto L20;
        r8 = r116;
        r17 = 0;
        r18 = r115;
        r15 = r27;
        goto L23
    L20:
        r14 = r115;
        r15 = r27;
        r6 = r116;
        goto L21
    L17:
        r29 = false;
        goto L18
    L5:
        r3 = true;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v125, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r4v137, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v125, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r5v140, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r8v101, types: [int] */
    /* JADX WARN: Type inference failed for: r8v102 */
    /* JADX WARN: Type inference failed for: r8v103 */
    /* JADX WARN: Type inference failed for: r8v104 */
    /* JADX WARN: Type inference failed for: r8v105, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v106, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v112 */
    /* JADX WARN: Type inference failed for: r8v114 */
    /* JADX WARN: Type inference failed for: r8v118 */
    /* JADX WARN: Type inference failed for: r8v119 */
    /* JADX WARN: Type inference failed for: r8v124, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v128 */
    /* JADX WARN: Type inference failed for: r8v129 */
    /* JADX WARN: Type inference failed for: r8v134, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v140, types: [int, short] */
    /* JADX WARN: Type inference failed for: r8v143, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v146 */
    /* JADX WARN: Type inference failed for: r8v148 */
    /* JADX WARN: Type inference failed for: r8v278 */
    /* JADX WARN: Type inference failed for: r8v279 */
    /* JADX WARN: Type inference failed for: r8v280 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        init$0();
        onResponseErrorNative = 2;
        int r4 = 0;
        onInstallConversionDataLoadedNative = 0;
        onInstallConversionFailureNative = 5608923989312395698L;
        short r5 = (short) 296;
        byte[] r6 = onDeepLinkingNative;     // Catch: Exception -> L863
        String r7 = $$c(r5, r6[334(0x14e, float:4.68E-43)], r6[41]);     // Catch: Exception -> L863
        if (init != null) goto L6;
        char r8 = 2;
    L8:
        if (r8 == 2) goto L10;
        String r9 = null;
    L11:
        int r14 = 1;
        Object r3 = Class.forName($$c((short) 755, r6[473(0x1d9, float:6.63E-43)], r6[17])).getMethod($$c((short) (-r6[40]), r6[334(0x14e, float:4.68E-43)], r6[6]), new Class[0]).invoke(null, null);     // Catch: Exception -> L18
        if (r3 == null) goto L15;
        boolean r10 = true;
    L16:
        if (r10 == true) goto L24;
    L19:
        short r11 = (short) 438;
        byte[] r12 = onDeepLinkingNative;     // Catch: Exception -> L22
        r3 = Class.forName($$c(r11, r12[473(0x1d9, float:6.63E-43)], r12[114(0x72, float:1.6E-43)])).getMethod($$c((short) 856, r12[524(0x20c, float:7.34E-43)], (byte) (-r12[29])), new Class[0]).invoke(null, null);     // Catch: Exception -> L22
    L24:
        if (r3 != null) goto L938;
    L28:
        Object r13 = null;
    L29:
        if (r3 == null) goto L31;
        char r15 = 24;
    L33:
        if (r15 == 24) goto L912;
    L38:
        Object r16 = null;
    L39:
        if (r3 == null) goto L41;
        char r17 = '-';
    L43:
        if (r17 == '-') goto L1005;
    L48:
        Object r18 = null;
    L50:
        if (r13 != null) goto L56;
        if (r9 != null) goto L54;
        r13 = null;
        goto L56
    L54:
        StringBuilder r19 = new StringBuilder();     // Catch: Exception -> L863
        byte[] r110 = onDeepLinkingNative;     // Catch: Exception -> L863
        r19.append($$c((short) 608, r110[353(0x161, float:4.95E-43)], r110[856(0x358, float:1.2E-42)]));     // Catch: Exception -> L863
        r19.append(r9);     // Catch: Exception -> L863
        r13 = Class.forName($$c((short) 876, r110[594(0x252, float:8.32E-43)], r110[19])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{r19.toString()});     // Catch: Throwable -> L858
    L858:
        th = move-exception;
        Throwable r2 = th.getCause();     // Catch: Exception -> L863
        if (r2 == null) goto L862;
        throw r2;     // Catch: Exception -> L863
    L862:
        throw th;     // Catch: Exception -> L863
    L56:
        if (r18 != null) goto L63;
        short r20 = (short) 718;
        byte[] r21 = onDeepLinkingNative;     // Catch: Exception -> L863
        String r22 = $$c(r20, r21[594(0x252, float:8.32E-43)], r21[473(0x1d9, float:6.63E-43)]);     // Catch: Exception -> L863
        int r23 = onConversionDataFail + 99;
        onConversionDataSuccess = r23 % TJ.FLAG_FORCESSE3;
        int r24 = r23 % 2;
        r18 = Class.forName($$c((short) 876, r21[594(0x252, float:8.32E-43)], r21[19])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{Class.forName($$c((short) (-r21[205(0xcd, float:2.87E-43)]), r21[594(0x252, float:8.32E-43)], r21[334(0x14e, float:4.68E-43)])).getMethod($$c((short) 731, r21[524(0x20c, float:7.34E-43)], r21[856(0x358, float:1.2E-42)]), new Class[]{String.class}).invoke(null, new Object[]{r22})});     // Catch: Throwable -> L847
    L847:
        th = move-exception;
        Throwable r25 = th.getCause();     // Catch: Exception -> L863
        if (r25 == null) goto L852;
        throw r25;     // Catch: Exception -> L863
    L852:
        throw th;     // Catch: Exception -> L863
    L853:
        th = move-exception;
        Throwable r26 = th.getCause();     // Catch: Exception -> L863
        if (r26 == null) goto L857;
        throw r26;     // Catch: Exception -> L863
    L857:
        throw th;     // Catch: Exception -> L863
    L63:
        if (r16 != null) goto L65;
        char r27 = ':';
    L67:
        if (r27 != ':') goto L89;
        int r28 = onConversionDataSuccess;
        int r29 = (r28 ^ 75) + ((r28 & 75) << 1);
        onConversionDataFail = r29 % TJ.FLAG_FORCESSE3;
        if ((r29 % 2) != 0) goto L72;
        boolean r30 = false;
    L73:
        if (r30 == false) goto L952;
        if (r13 == null) goto L76;
        boolean r31 = true;
    L77:
        if (r31 == false) goto L89;
        short r32 = (short) 239;
        byte[] r33 = onDeepLinkingNative;     // Catch: Exception -> L863
        Object[] r111 = {r13, $$c(r32, r33[334(0x14e, float:4.68E-43)], (byte) (-r33[205(0xcd, float:2.87E-43)]))};     // Catch: Throwable -> L83
        short r34 = (short) 876;     // Catch: Throwable -> L83
        r16 = Class.forName($$c(r34, r33[594(0x252, float:8.32E-43)], r33[19])).getDeclaredConstructor(new Class[]{Class.forName($$c(r34, r33[594(0x252, float:8.32E-43)], r33[19])), String.class}).newInstance(r111);     // Catch: Throwable -> L83
    L83:
        th = move-exception;
        Throwable r35 = th.getCause();     // Catch: Exception -> L863
        if (r35 == null) goto L88;
        throw r35;     // Catch: Exception -> L863
    L88:
        throw th;     // Catch: Exception -> L863
    L76:
        r31 = false;
        goto L77
    L952:
        throw null;     // Catch: Throwable -> L844 Exception -> L863
    L844:
        th = move-exception;
        throw th;
    L72:
        r30 = true;
    L89:
        short r36 = (short) 566;
        byte[] r37 = onDeepLinkingNative;     // Catch: Throwable -> L836
        Object r38 = Class.forName($$c(r36, r37[473(0x1d9, float:6.63E-43)], r37[114(0x72, float:1.6E-43)])).getMethod($$c((short) 459, r37[524(0x20c, float:7.34E-43)], r37[75]), null).invoke(null, null);     // Catch: Throwable -> L836
        short r112 = (short) 876;
        Object[] r113 = (Object[]) Array.newInstance(Class.forName($$c(r112, r37[594(0x252, float:8.32E-43)], r37[19])), 9);     // Catch: Exception -> L863
        r113[0] = null;     // Catch: Exception -> L863
        r113[1] = r16;     // Catch: Exception -> L863
        r113[2] = r13;     // Catch: Exception -> L863
        r113[3] = r18;     // Catch: Exception -> L863
        r113[4] = r38;     // Catch: Exception -> L863
        r113[5] = r16;     // Catch: Exception -> L863
        r113[6] = r13;     // Catch: Exception -> L863
        r113[7] = r18;     // Catch: Exception -> L863
        r113[8] = r38;     // Catch: Exception -> L863
        boolean[] r39 = {false, true, true, true, true, true, true, true, true};     // Catch: Exception -> L863
        boolean[] r40 = {false, false, false, false, false, true, true, true, true};     // Catch: Exception -> L863
        boolean[] r41 = {false, false, true, true, false, false, true, true, false};     // Catch: Exception -> L863
        Class<?> r42 = Class.forName($$c((short) 93, r37[473(0x1d9, float:6.63E-43)], r37[13]));     // Catch: ClassNotFoundException -> L125 Exception -> L863
        int r43 = r42.getDeclaredField($$c((short) 627, r37[176(0xb0, float:2.47E-43)], r37[539(0x21b, float:7.55E-43)])).getInt(r42);     // Catch: ClassNotFoundException -> L125 Exception -> L863
        if (r43 != 29) goto L98;
    L103:
        boolean r44 = false;
    L105:
        r41[0] = r44;     // Catch: ClassNotFoundException -> L125 Exception -> L863
        if (r43 < 21) goto L108;
        boolean r45 = true;
    L109:
        r41[1] = r45;     // Catch: ClassNotFoundException -> L125 Exception -> L863
        if (r43 < 21) goto L113;
        int r46 = (onConversionDataSuccess + 80) - 1;
        onConversionDataFail = r46 % TJ.FLAG_FORCESSE3;
        int r47 = r46 % 2;
        boolean r48 = true;
    L115:
        r41[5] = r48;     // Catch: ClassNotFoundException -> L125 Exception -> L863
        if (r43 >= 16) goto L118;
        boolean r49 = true;
    L119:
        r41[4] = r49;     // Catch: ClassNotFoundException -> L125 Exception -> L863
        if (r43 >= 16) goto L122;
        boolean r50 = true;
    L123:
        r41[8] = r50;     // Catch: ClassNotFoundException -> L125 Exception -> L863
        goto L126
    L122:
        r50 = false;
        goto L123
    L118:
        r49 = false;
        goto L119
    L113:
        r48 = false;
        goto L115
    L108:
        r45 = false;
        goto L109
    L98:
        if (r43 < 26) goto L100;
        char r51 = 'Q';
    L102:
        if (r51 != 'Q') goto L103;
        r44 = true;
        goto L105
    L100:
        r51 = 'V';
    L126:
        boolean r52 = false;
        int r53 = 0;
    L127:
        if (r52 == true) goto L835;
        if (r53 >= 9) goto L131;
        int r114 = 1;
    L132:
        if (r114 != r14) goto L1080;
        int r115 = (onConversionDataSuccess + 66) - r14;
        onConversionDataFail = r115 % TJ.FLAG_FORCESSE3;
        if ((r115 % 2) != 0) goto L137;
        char r116 = 29;
    L139:
        if (r116 == 29) goto L940;
        if (r41[r53] == true) goto L997;
    L143:
        boolean[] r310 = r39;
        String r311 = r7;
        boolean[] r312 = r40;
        r41 = r41;
        boolean r313 = r52;
        r53 = r53;
        r113 = r113;
    L830:
        r52 = r313;
    L831:
        r53 = (r53 + 2) - 1;
        r39 = r310;
        r7 = r311;
        r40 = r312;
        r41 = r41;
        r113 = r113;
        r4 = 0;
        r14 = 1;
    L997:
        boolean r117 = r39[r53];     // Catch: Throwable -> L800
        Object r118 = r113[r53];     // Catch: Throwable -> L800
        boolean r210 = r40[r53];     // Catch: Throwable -> L800
        if (r117 == false) goto L151;
        int r119 = 0;
    L153:
        if (r119 == r14) goto L182;
        if (r118 != null) goto L895;
        r310 = r39;
    L975:
        StringBuilder r54 = new StringBuilder();     // Catch: Throwable -> L180
        byte[] r120 = onDeepLinkingNative;     // Catch: Throwable -> L180
        r54.append($$c((short) 350, r120[168(0xa8, float:2.35E-43)], r120[289(0x121, float:4.05E-43)]));     // Catch: Throwable -> L180
        r54.append(r118);     // Catch: Throwable -> L180
        r54.append($$c((short) 219, (byte) 78, (byte) (onResponseNative & 99)));     // Catch: Throwable -> L180
    L174:
        th = move-exception;
        Throwable r55 = th.getCause();     // Catch: Throwable -> L180
        if (r55 == null) goto L179;
        throw r55;     // Catch: Throwable -> L180
    L179:
        throw th;     // Catch: Throwable -> L180
    L173:
        throw ((Throwable) Class.forName($$c((short) 810, r120[594(0x252, float:8.32E-43)], r120[310(0x136, float:4.34E-43)])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{r54.toString()}));     // Catch: Throwable -> L174
    L180:
        th = move-exception;
        Object r56 = th;
        r311 = r7;
        r312 = r40;
        r41 = r41;
        r313 = r52;
        r113 = r113;
    L805:
        int r57 = ((r53 | 1) << 1) - (r53 ^ 1);
    L807:
        if (r57 >= 9) goto L816;
        if (r41[r57] == false) goto L811;
        char r58 = 4;
    L813:
        if (r58 != '1') goto L814;
        r57 = ((((r57 | 15) << 1) - (r57 ^ 15)) - 13) - 1;
        goto L807
    L814:
        int r59 = onConversionDataSuccess;
        int r60 = (r59 ^ 31) + ((r59 & 31) << 1);
        onConversionDataFail = r60 % TJ.FLAG_FORCESSE3;
        int r61 = r60 % 2;
        boolean r62 = true;
    L817:
        if (r62 == false) goto L820;
        init = null;     // Catch: Exception -> L863
        onAppOpenAttributionNative = null;     // Catch: Exception -> L863
        goto L830
    L820:
        byte[] r63 = onDeepLinkingNative;     // Catch: Exception -> L863
    L824:
        th = move-exception;
        Throwable r64 = th.getCause();     // Catch: Exception -> L863
        if (r64 == null) goto L829;
        throw r64;     // Catch: Exception -> L863
    L829:
        throw th;     // Catch: Exception -> L863
    L823:
        throw ((Throwable) Class.forName($$c((short) 810, r63[594(0x252, float:8.32E-43)], r63[310(0x136, float:4.34E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{$$c((short) 328, r63[168(0xa8, float:2.35E-43)], r63[594(0x252, float:8.32E-43)]), r56}));     // Catch: Throwable -> L824
    L811:
        r58 = '1';
        goto L813
    L816:
        r62 = false;
        goto L817
    L895:
        byte[] r121 = onDeepLinkingNative;     // Catch: Throwable -> L162
        r310 = r39;
        if (((Boolean) Class.forName($$c(r112, r121[594(0x252, float:8.32E-43)], r121[19])).getMethod($$c((short) 803, r121[334(0x14e, float:4.68E-43)], r121[848(0x350, float:1.188E-42)]), null).invoke(r118, null)).booleanValue() == false) goto L975;
    L183:
        if (r117 == true) goto L879;
        r311 = r7;
        r312 = r40;
        r41 = r41;
        r313 = r52;
        r113 = r113;
        Object r314 = null;
        Object r315 = null;
        Object r410 = null;
        Object r411 = null;
    L993:
        byte[] r65 = new byte[7248];     // Catch: Throwable -> L798
        byte[] r66 = onDeepLinkingNative;     // Catch: Throwable -> L798
        Object[] r67 = {AFa1vSDK.class.getResourceAsStream($$c((short) 693, r66[353(0x161, float:4.95E-43)], r66[17]))};     // Catch: Throwable -> L793
        short r68 = (short) 510;     // Catch: Throwable -> L793
        byte r69 = r66[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L793
        Object r70 = Class.forName($$c(r68, r69, r69)).getDeclaredConstructor(new Class[]{Class.forName($$c((short) 988, r66[594(0x252, float:8.32E-43)], r66[310(0x136, float:4.34E-43)]))}).newInstance(r67);     // Catch: Throwable -> L793
        int r71 = onConversionDataFail;
        int r72 = (r71 ^ 9) + ((r71 & 9) << 1);
        onConversionDataSuccess = r72 % TJ.FLAG_FORCESSE3;
        int r73 = r72 % 2;
        byte r74 = r66[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L788
        Class.forName($$c(r68, r74, r74)).getMethod($$c((short) (onResponseNative & 1010), r66[111(0x6f, float:1.56E-43)], r66[185(0xb9, float:2.59E-43)]), new Class[]{byte[].class}).invoke(r70, new Object[]{r65});     // Catch: Throwable -> L788
    L948:
        byte r75 = r66[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L783
        Class.forName($$c(r68, r75, r75)).getMethod($$c((short) 689, r66[334(0x14e, float:4.68E-43)], r66[289(0x121, float:4.05E-43)]), null).invoke(r70, null);     // Catch: Throwable -> L783
        int r76 = 16;
        int r77 = 7208;
        String r78 = r311;
        Class r79 = null;
    L328:
        r65[(r76 ^ 37) + ((r76 & 37) << 1)] = (byte) (r65[(r76 & 7231) + (r76 | 7231)] - 25);     // Catch: Throwable -> L798
        Object[] r122 = {r65, Integer.valueOf(r76), Integer.valueOf(r65.length - r76)};     // Catch: Throwable -> L776
        byte[] r123 = onDeepLinkingNative;     // Catch: Throwable -> L776
        Class<?> r80 = Class.forName($$c((short) 116, r123[594(0x252, float:8.32E-43)], r123[35]));     // Catch: Throwable -> L776
        Class<?> r124 = Integer.TYPE;     // Catch: Throwable -> L776
        InputStream r412 = (InputStream) r80.getDeclaredConstructor(new Class[]{byte[].class, r124, r124}).newInstance(r122);     // Catch: Throwable -> L776
        Object r81 = init;     // Catch: Throwable -> L798
        if (r81 != null) goto L334;
        boolean r125 = true;
    L336:
        if (r125 != true) goto L981;
        r53 = r53;
        int r82 = -(-ExpandableListView.getPackedPositionGroup(0));
        int r83 = (r82 ^ 364427159) + ((364427159 & r82) << 1);
        short r84 = (short) ((7 - (~(-(((Integer) Class.forName($$c(r123[152(0x98, float:2.13E-43)], r123[473(0x1d9, float:6.63E-43)], r123[6])).getMethod($$c((short) 946, r123[17], r123[289(0x121, float:4.05E-43)]), null).invoke(null, null)).intValue() >> 22)))) - 1);
        long r126 = onInstallConversionFailureNative;     // Catch: Throwable -> L774
        int r85 = (int) (r126 >>> 32);     // Catch: Throwable -> L774
        int r86 = ~(r85 & r83);     // Catch: Throwable -> L774
        int r87 = (int) r126;     // Catch: Throwable -> L774
        InputStream r88 = new AFg1vSDK(r412, new int[]{(r85 | r83) & r86, (r87 | r83) & (~(r87 & r83))}, onInstallConversionDataLoadedNative, onAttributionFailureNative, r84, onResponseErrorNative);     // Catch: Throwable -> L774
    L918:
        short r89 = (short) 988;     // Catch: Throwable -> L764
        ((Long) Class.forName($$c(r89, r123[594(0x252, float:8.32E-43)], r123[310(0x136, float:4.34E-43)])).getMethod($$c((short) 592, r123[37], r123[91]), new Class[]{Long.TYPE}).invoke(r88, new Object[]{Long.valueOf(22)})).longValue();     // Catch: Throwable -> L764
        if (r117 == true) goto L980;
        String r211 = r78;
        boolean r413 = r117;
        ZipInputStream r90 = new ZipInputStream(r88);     // Catch: Throwable -> L774
        ZipEntry r91 = r90.getNextEntry();     // Catch: Throwable -> L774
        short r127 = r89;
        Object r92 = Class.forName($$c(r123[46], r123[594(0x252, float:8.32E-43)], r123[75])).getDeclaredConstructor(new Class[]{Class.forName($$c(r127, r123[594(0x252, float:8.32E-43)], r123[310(0x136, float:4.34E-43)]))}).newInstance(new Object[]{r90});     // Catch: Throwable -> L759
        int r93 = onConversionDataFail;
        int r94 = ((r93 | 39) << 1) - (r93 ^ 39);
        onConversionDataSuccess = r94 % TJ.FLAG_FORCESSE3;
        if ((r94 % 2) == 0) goto L555;
        boolean r95 = true;
    L556:
        if (r95 == false) goto L908;
        Object r96 = Class.forName($$c((short) 23189, r123[17833(0x45a9, float:2.499E-41)], r123[109(0x6d, float:1.53E-43)])).getDeclaredConstructor(null).newInstance(null);     // Catch: Throwable -> L562
        byte[] r97 = new byte[2697];     // Catch: Throwable -> L365
        int r98 = 1;
    L569:
        int r99 = onConversionDataSuccess;
        int r128 = (r99 & 7) + (r99 | 7);
        onConversionDataFail = r128 % TJ.FLAG_FORCESSE3;
        int r129 = r128 % 2;
        byte[] r100 = onDeepLinkingNative;     // Catch: Throwable -> L748
        int r101 = ((Integer) Class.forName($$c(r100[46], r100[594(0x252, float:8.32E-43)], r100[75])).getMethod($$c((short) 216, r100[111(0x6f, float:1.56E-43)], r100[91]), new Class[]{byte[].class}).invoke(r92, new Object[]{r97})).intValue();     // Catch: Throwable -> L748
        if (r101 <= 0) goto L573;
        boolean r130 = true;
    L574:
        if (r130 == false) goto L597;
        if (r98 >= r91.getSize()) goto L597;
        int r131 = (onConversionDataSuccess + 126) - 1;
        int r132 = r131 % TJ.FLAG_FORCESSE3;
        onConversionDataFail = r132;
        if ((r131 % 2) != 0) goto L582;
        int r133 = 1;
    L583:
        int r134 = r132 + 3;
        onConversionDataSuccess = r134 % TJ.FLAG_FORCESSE3;
        int r135 = r134 % 2;
        Object[] r136 = new Object[3];     // Catch: Throwable -> L591
        r136[2] = Integer.valueOf(r101);     // Catch: Throwable -> L589
        r136[1] = Integer.valueOf(r133);     // Catch: Throwable -> L589
        r136[0] = r97;     // Catch: Throwable -> L589
        Class<?> r137 = Class.forName($$c((short) 538, r100[594(0x252, float:8.32E-43)], r100[63]));     // Catch: Throwable -> L589
        ZipEntry r212 = r91;
        String r102 = $$c((short) 202, r100[46], r100[289(0x121, float:4.05E-43)]);     // Catch: Throwable -> L589
        Class<?> r138 = Integer.TYPE;     // Catch: Throwable -> L591
        r137.getMethod(r102, new Class[]{byte[].class, r138, r138}).invoke(r96, r136);     // Catch: Throwable -> L591
        int r103 = -(-r101);
        r98 = (r98 & r103) + (r103 | r98);
        r91 = r212;
    L589:
        th = th;
    L592:
        Throwable r104 = th;
        Throwable r105 = r104.getCause();     // Catch: Throwable -> L365
        if (r105 == null) goto L596;
        throw r105;     // Catch: Throwable -> L365
    L596:
        throw r104;     // Catch: Throwable -> L365
    L591:
        th = th;
        goto L592
    L582:
        r133 = 0;
    L597:
        short r106 = (short) 538;
        Object r107 = Class.forName($$c(r106, r100[594(0x252, float:8.32E-43)], r100[63])).getMethod($$c((short) 928, r100[41], r100[856(0x358, float:1.2E-42)]), null).invoke(r96, null);     // Catch: Throwable -> L743
    L885:
        Class.forName($$c(r100[46], r100[594(0x252, float:8.32E-43)], r100[75])).getMethod($$c((short) 689, r100[334(0x14e, float:4.68E-43)], r100[289(0x121, float:4.05E-43)]), null).invoke(r92, null);     // Catch: Throwable -> L602
    L922:
        byte[] r108 = onDeepLinkingNative;     // Catch: Throwable -> L610
        Class.forName($$c(r106, r108[594(0x252, float:8.32E-43)], r108[63])).getMethod($$c((short) 689, r108[334(0x14e, float:4.68E-43)], r108[289(0x121, float:4.05E-43)]), null).invoke(r96, null);     // Catch: Throwable -> L610
    L617:
        int r109 = onConversionDataSuccess;
        int r139 = (r109 ^ 45) + ((r109 & 45) << 1);
        onConversionDataFail = r139 % TJ.FLAG_FORCESSE3;
        int r140 = r139 % 2;
        byte[] r141 = onDeepLinkingNative;     // Catch: Throwable -> L738
        Object r142 = Class.class.getMethod($$c((short) 595, r141[524(0x20c, float:7.34E-43)], r141[473(0x1d9, float:6.63E-43)]), null).invoke(AFa1vSDK.class, null);     // Catch: Throwable -> L738
        Constructor<?> r143 = Class.forName($$c((short) (onResponseNative & 975), r141[356(0x164, float:4.99E-43)], r141[46])).getDeclaredConstructor(new Class[]{Class.forName($$c((short) (r141[338(0x152, float:4.74E-43)] - 1), r141[594(0x252, float:8.32E-43)], r141[310(0x136, float:4.34E-43)])), Class.forName($$c((short) 418, r141[594(0x252, float:8.32E-43)], (byte) (-r141[29])))});     // Catch: Throwable -> L774
        Object[] r144 = new Object[2];     // Catch: Throwable -> L774
        Object[] r145 = {r107};     // Catch: Throwable -> L733
        byte r146 = r141[338(0x152, float:4.74E-43)];     // Catch: Throwable -> L733
        r144[0] = Class.forName($$c((short) ((r146 & (-1)) + (r146 | (-1))), r141[594(0x252, float:8.32E-43)], r141[310(0x136, float:4.34E-43)])).getMethod($$c((short) 962, r141[46], r141[91]), new Class[]{byte[].class}).invoke(null, r145);     // Catch: Throwable -> L774
        r144[1] = r142;     // Catch: Throwable -> L774
        Object r147 = r143.newInstance(r144);     // Catch: Throwable -> L774
        Field r148 = Class.forName($$c((short) 248, r141[356(0x164, float:4.99E-43)], r141[37])).getDeclaredField($$c((short) 849, r141[63], r141[848(0x350, float:1.188E-42)]));     // Catch: Exception -> L721 Throwable -> L774
        r148.setAccessible(true);     // Catch: Exception -> L721 Throwable -> L774
        Object r149 = r148.get(r142);     // Catch: Exception -> L721 Throwable -> L774
        Class<?> r150 = r149.getClass();     // Catch: Exception -> L721 Throwable -> L774
        Field r151 = r150.getDeclaredField($$c((short) 965, r141[75], r141[13]));     // Catch: Exception -> L721 Throwable -> L774
        r151.setAccessible(true);     // Catch: Exception -> L721 Throwable -> L774
        Field r152 = r150.getDeclaredField($$c((short) 665, r141[75], r141[178(0xb2, float:2.5E-43)]));     // Catch: Exception -> L721 Throwable -> L774
        r152.setAccessible(true);     // Catch: Exception -> L721 Throwable -> L774
        Object r153 = r151.get(r149);     // Catch: Exception -> L721 Throwable -> L774
        Object r154 = r152.get(r149);     // Catch: Exception -> L721 Throwable -> L774
        Object r155 = r148.get(r147);     // Catch: Exception -> L721 Throwable -> L774
        ArrayList r156 = new ArrayList((List) r153);     // Catch: Exception -> L721 Throwable -> L774
        Class<?> r157 = r154.getClass().getComponentType();     // Catch: Exception -> L721 Throwable -> L774
        int r158 = Array.getLength(r154);     // Catch: Exception -> L721 Throwable -> L774
        Object r159 = Array.newInstance(r157, r158);     // Catch: Exception -> L721 Throwable -> L774
        int r160 = 0;
    L625:
        if (r160 >= r158) goto L630;
        Array.set(r159, r160, Array.get(r154, r160));     // Catch: Throwable -> L365 Exception -> L628
        int r161 = (r160 & (-107)) + (r160 | (-107));
        r160 = ((r161 | 108) << 1) - (r161 ^ 108);
    L628:
        e = move-exception;
        Exception r162 = e;
    L723:
        StringBuilder r163 = new StringBuilder();     // Catch: Throwable -> L781
        byte[] r164 = onDeepLinkingNative;     // Catch: Throwable -> L781
        r163.append($$c((short) 358, r164[168(0xa8, float:2.35E-43)], r164[289(0x121, float:4.05E-43)]));     // Catch: Throwable -> L781
        r163.append(r142);     // Catch: Throwable -> L781
        r163.append($$c((short) 219, (byte) 78, (byte) (onResponseNative & 99)));     // Catch: Throwable -> L781
    L727:
        th = move-exception;
        Throwable r165 = th.getCause();     // Catch: Throwable -> L781
        if (r165 == null) goto L732;
        throw r165;     // Catch: Throwable -> L781
    L732:
        throw th;     // Catch: Throwable -> L781
    L726:
        throw ((Throwable) Class.forName($$c((short) 810, r164[594(0x252, float:8.32E-43)], r164[310(0x136, float:4.34E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r163.toString(), r162}));     // Catch: Throwable -> L727
    L630:
        r151.set(r155, r156);     // Catch: Exception -> L721 Throwable -> L774
        r152.set(r155, r159);     // Catch: Exception -> L721 Throwable -> L774
        if (onAppOpenAttributionNative != null) goto L634;
        boolean r166 = true;
    L636:
        if (r166 != true) goto L639;
        onAppOpenAttributionNative = r147;     // Catch: Throwable -> L774
    L639:
        if (r413 == false) goto L667;
        short r167 = (short) 219;
        byte[] r168 = onDeepLinkingNative;     // Catch: Throwable -> L664
        Class<?> r169 = Class.forName($$c(r167, r168[356(0x164, float:4.99E-43)], (byte) (-r168[29])));     // Catch: Throwable -> L664
        Method r170 = r169.getDeclaredMethod($$c((short) 938, r168[178(0xb2, float:2.5E-43)], r168[185(0xb9, float:2.59E-43)]), new Class[]{String.class, Class.forName($$c((short) 418, r168[594(0x252, float:8.32E-43)], (byte) (-r168[29])))});     // Catch: Throwable -> L664
        Object[] r171 = new Object[2];     // Catch: Throwable -> L664
        r171[0] = r211;     // Catch: Throwable -> L664
        int r172 = onConversionDataSuccess;
        int r173 = ((r172 | 117) << 1) - (r172 ^ 117);
        onConversionDataFail = r173 % TJ.FLAG_FORCESSE3;
        int r174 = r173 % 2;
        r171[1] = Class.class.getMethod($$c((short) 595, r168[524(0x20c, float:7.34E-43)], r168[473(0x1d9, float:6.63E-43)]), null).invoke(AFa1vSDK.class, null);     // Catch: Throwable -> L671
        Object r175 = r170.invoke(r147, r171);     // Catch: Throwable -> L671
        if (r175 == null) goto L652;
        r169.getDeclaredMethod($$c((short) 689, r168[334(0x14e, float:4.68E-43)], r168[289(0x121, float:4.05E-43)]), new Class[0]).invoke(r147, new Object[0]);     // Catch: Throwable -> L671
    L652:
        Object r176 = r175;
    L678:
        if (r176 == null) goto L680;
        boolean r177 = true;
    L681:
        if (r177 == false) goto L714;
        Class r178 = (Class) r176;     // Catch: Throwable -> L719
        byte[] r179 = onDeepLinkingNative;     // Catch: Throwable -> L719
        r78 = $$c((short) 362, r179[334(0x14e, float:4.68E-43)], r179[41]);     // Catch: Throwable -> L719
        Constructor r180 = r178.getDeclaredConstructor(new Class[]{Object.class, Boolean.TYPE});     // Catch: Throwable -> L719
        r180.setAccessible(true);     // Catch: Throwable -> L719
        Object[] r181 = new Object[2];     // Catch: Throwable -> L719
        r181[0] = r147;     // Catch: Throwable -> L719
        if (r413 == true) goto L685;
        int r182 = onConversionDataFail;
        int r183 = (r182 ^ 115) + ((r182 & 115) << 1);
        onConversionDataSuccess = r183 % TJ.FLAG_FORCESSE3;
        int r184 = r183 % 2;
        boolean r185 = true;
    L686:
        r181[1] = Boolean.valueOf(r185);     // Catch: Throwable -> L719
        init = r180.newInstance(r181);     // Catch: Throwable -> L719
        byte[] r186 = new byte[13304];     // Catch: Throwable -> L719
        InputStream r187 = AFa1vSDK.class.getResourceAsStream($$c((short) 485, r179[353(0x161, float:4.95E-43)], r179[17]));     // Catch: Throwable -> L719
        int r188 = onConversionDataFail + 65;
        onConversionDataSuccess = r188 % TJ.FLAG_FORCESSE3;
        int r189 = r188 % 2;
        Object[] r190 = {r187};     // Catch: Throwable -> L709
        short r191 = (short) 510;     // Catch: Throwable -> L709
        byte r192 = r179[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L709
        Object r193 = Class.forName($$c(r191, r192, r192)).getDeclaredConstructor(new Class[]{Class.forName($$c(r127, r179[594(0x252, float:8.32E-43)], r179[310(0x136, float:4.34E-43)]))}).newInstance(r190);     // Catch: Throwable -> L709
        int r194 = onConversionDataSuccess;
        int r195 = (r194 & 51) + (r194 | 51);
        onConversionDataFail = r195 % TJ.FLAG_FORCESSE3;
        int r196 = r195 % 2;
        byte r197 = r179[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L704
        Class.forName($$c(r191, r197, r197)).getMethod($$c((short) (onResponseNative & 1010), r179[111(0x6f, float:1.56E-43)], r179[185(0xb9, float:2.59E-43)]), new Class[]{byte[].class}).invoke(r193, new Object[]{r186});     // Catch: Throwable -> L704
    L893:
        byte r198 = r179[594(0x252, float:8.32E-43)];     // Catch: Throwable -> L698
        Class.forName($$c(r191, r198, r198)).getMethod($$c((short) 689, r179[334(0x14e, float:4.68E-43)], r179[289(0x121, float:4.05E-43)]), null).invoke(r193, null);     // Catch: Throwable -> L696
        r76 = Math.abs(r76);     // Catch: Throwable -> L781
        r79 = r178;
        r65 = r186;
        r117 = r413;
        r53 = r53;
        r77 = 13265;
    L696:
        th = th;
    L700:
        Throwable r199 = th;
        Throwable r200 = r199.getCause();     // Catch: Throwable -> L781
        if (r200 == null) goto L703;
        throw r200;     // Catch: Throwable -> L781
    L703:
        throw r199;     // Catch: Throwable -> L781
    L698:
        th = th;
    L704:
        th = move-exception;
        Throwable r201 = th.getCause();     // Catch: Throwable -> L781
        if (r201 == null) goto L708;
        throw r201;     // Catch: Throwable -> L781
    L708:
        throw th;     // Catch: Throwable -> L781
    L709:
        th = move-exception;
        Throwable r202 = th.getCause();     // Catch: Throwable -> L781
        if (r202 == null) goto L713;
        throw r202;     // Catch: Throwable -> L781
    L713:
        throw th;     // Catch: Throwable -> L781
    L685:
        r185 = false;
    L719:
        th = th;
    L804:
        r56 = th;
        goto L805
    L714:
        Constructor r203 = r79.getDeclaredConstructor(new Class[]{Object.class, Boolean.TYPE});     // Catch: Throwable -> L781
        r203.setAccessible(true);     // Catch: Throwable -> L781
        Object[] r204 = new Object[2];     // Catch: Throwable -> L781
        r204[0] = r147;     // Catch: Throwable -> L781
        if (r413 == true) goto L717;
        boolean r205 = true;
    L718:
        r204[1] = Boolean.valueOf(r205);     // Catch: Throwable -> L781
        init = r203.newInstance(r204);     // Catch: Throwable -> L781
        r52 = true;
        goto L831
    L717:
        r205 = false;
        goto L718
    L680:
        r177 = false;
    L671:
        th = th;
    L666:
        r56 = th;
    L653:
        th = th;
    L660:
        Throwable r206 = th;
        Throwable r207 = r206.getCause();     // Catch: Throwable -> L671
        if (r207 == null) goto L663;
        throw r207;     // Catch: Throwable -> L671
    L663:
        throw r206;     // Catch: Throwable -> L671
    L655:
        th = th;
    L664:
        th = th;
        goto L666
    L667:
        short r208 = (short) 418;
        byte[] r209 = onDeepLinkingNative;     // Catch: Throwable -> L719
        r176 = Class.forName($$c(r208, r209[594(0x252, float:8.32E-43)], (byte) (-r209[29]))).getDeclaredMethod($$c((short) 938, r209[178(0xb2, float:2.5E-43)], r209[185(0xb9, float:2.59E-43)]), new Class[]{String.class}).invoke(r147, new Object[]{r211});     // Catch: Throwable -> L671 InvocationTargetException -> L673
    L673:
        e = move-exception;
    L677:
        r176 = null;
        goto L678
    L676:
        throw ((Exception) e.getCause());     // Catch: Throwable -> L671 ClassNotFoundException -> L677
    L634:
        r166 = false;
    L721:
        e = move-exception;
        r162 = e;
        goto L723
    L733:
        th = move-exception;
        Throwable r213 = th.getCause();     // Catch: Throwable -> L781
        if (r213 == null) goto L737;
        throw r213;     // Catch: Throwable -> L781
    L737:
        throw th;     // Catch: Throwable -> L781
    L738:
        th = move-exception;
        Throwable r214 = th.getCause();     // Catch: Throwable -> L781
        if (r214 == null) goto L742;
        throw r214;     // Catch: Throwable -> L781
    L742:
        throw th;     // Catch: Throwable -> L781
    L610:
        th = move-exception;
        Throwable r215 = th.getCause();     // Catch: Throwable -> L365 IOException -> L867
        if (r215 == null) goto L615;
        throw r215;     // Catch: Throwable -> L365 IOException -> L867
    L615:
        throw th;     // Catch: Throwable -> L365 IOException -> L867
    L602:
        th = move-exception;
        Throwable r216 = th.getCause();     // Catch: Throwable -> L365 IOException -> L866
        if (r216 == null) goto L607;
        throw r216;     // Catch: Throwable -> L365 IOException -> L866
    L607:
        throw th;     // Catch: Throwable -> L365 IOException -> L866
    L743:
        th = move-exception;
        Throwable r217 = th.getCause();     // Catch: Throwable -> L781
        if (r217 == null) goto L747;
        throw r217;     // Catch: Throwable -> L781
    L747:
        throw th;     // Catch: Throwable -> L781
    L573:
        r130 = false;
        goto L574
    L748:
        th = move-exception;
        Throwable r218 = th.getCause();     // Catch: Throwable -> L781
        if (r218 == null) goto L752;
        throw r218;     // Catch: Throwable -> L781
    L752:
        throw th;     // Catch: Throwable -> L781
    L562:
        th = move-exception;
        Throwable r219 = th;
    L755:
        Throwable r220 = r219.getCause();     // Catch: Throwable -> L781
        if (r220 == null) goto L758;
        throw r220;     // Catch: Throwable -> L781
    L758:
        throw r219;     // Catch: Throwable -> L781
    L908:
        r96 = Class.forName($$c((short) 538, r123[594(0x252, float:8.32E-43)], r123[63])).getDeclaredConstructor(null).newInstance(null);     // Catch: Throwable -> L753
        r97 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L774
        r98 = 0;
    L753:
        th = move-exception;
        r219 = th;
        goto L755
    L555:
        r95 = false;
        goto L556
    L759:
        th = move-exception;
        Throwable r221 = th.getCause();     // Catch: Throwable -> L781
        if (r221 == null) goto L763;
        throw r221;     // Catch: Throwable -> L781
    L763:
        throw th;     // Catch: Throwable -> L781
    L774:
        th = th;
        goto L804
    L980:
        Object r222 = init;     // Catch: Throwable -> L365
        if (r222 != null) goto L391;
        int r223 = onConversionDataSuccess;
        int r224 = (r223 & 49) + (r223 | 49);
        onConversionDataFail = r224 % TJ.FLAG_FORCESSE3;
        if ((r224 % 2) != 0) goto L385;
        boolean r225 = false;
    L387:
        if (r225 != true) goto L390;
        Object r226 = r315;
    L392:
        if (r222 != null) goto L394;
        int r227 = onConversionDataSuccess;
        int r228 = (r227 ^ 95) + ((r227 & 95) << 1);
        onConversionDataFail = r228 % TJ.FLAG_FORCESSE3;
        int r229 = r228 % 2;
        Object r230 = r411;
    L395:
        int r231 = (onConversionDataFail + 124) - 1;
        onConversionDataSuccess = r231 % TJ.FLAG_FORCESSE3;
        ?? r232 = r231 % 2;
        r232 = new Object[]{r226};     // Catch: Throwable -> L509
        short r1100 = (short) 780;     // Catch: Throwable -> L509
        r211 = r78;
        Object r233 = Class.forName($$c(r1100, r123[594(0x252, float:8.32E-43)], r123[13])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r123[594(0x252, float:8.32E-43)], r123[19]))}).newInstance(r232);     // Catch: Throwable -> L509
        int r234 = onConversionDataSuccess;
        int r235 = (r234 & 53) + (r234 | 53);
        onConversionDataFail = r235 % TJ.FLAG_FORCESSE3;
        int r236 = r235 % 2;
        int r237 = Segment.SHARE_MINIMUM;
        byte[] r238 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L507
        int r1101 = r77;
    L400:
        if (r1101 <= 0) goto L402;
        char r1102 = 'G';
    L404:
        if (r1102 == 22) goto L433;
        Object[] r239 = {r238, 0, Integer.valueOf(Math.min(r237, r1101))};     // Catch: Throwable -> L423
        byte[] r1103 = onDeepLinkingNative;     // Catch: Throwable -> L423
        r413 = r117;
        Object r414 = r230;
        Class<?> r240 = Class.forName($$c(r89, r1103[594(0x252, float:8.32E-43)], r1103[310(0x136, float:4.34E-43)]));     // Catch: Throwable -> L421
        short r415 = r89;
        String r241 = $$c((short) 216, r1103[111(0x6f, float:1.56E-43)], r1103[91]);     // Catch: Throwable -> L421
        Class<?> r1104 = Integer.TYPE;     // Catch: Throwable -> L421
        int r242 = ((Integer) r240.getMethod(r241, new Class[]{byte[].class, r1104, r1104}).invoke(r88, r239)).intValue();     // Catch: Throwable -> L421
        r232 = r239;
        if (r242 != (-1)) goto L1011;
    L872:
        byte[] r243 = onDeepLinkingNative;     // Catch: Throwable -> L502
        r232 = 0;
        Object r244 = Class.forName($$c(r1100, r243[594(0x252, float:8.32E-43)], r243[13])).getMethod($$c((short) 623, r243[524(0x20c, float:7.34E-43)], r243[289(0x121, float:4.05E-43)]), null).invoke(r233, null);     // Catch: Throwable -> L502
        r232 = 594(0x252, float:8.32E-43);
        Class<?> r245 = Class.forName($$c((short) 907, r243[594(0x252, float:8.32E-43)], r243[114(0x72, float:1.6E-43)]));     // Catch: Throwable -> L497
        r232 = $$c((short) 293, r243[37], r243[91]);     // Catch: Throwable -> L497
        r245.getMethod(r232, null).invoke(r244, null);     // Catch: Throwable -> L497
    L1034:
        r232 = 0;
        Class.forName($$c(r1100, r243[594(0x252, float:8.32E-43)], r243[13])).getMethod($$c((short) 689, r243[334(0x14e, float:4.68E-43)], r243[289(0x121, float:4.05E-43)]), null).invoke(r233, null);     // Catch: Throwable -> L492
    L1030:
        ?? r246 = Class.forName($$c((short) 219, r243[356(0x164, float:4.99E-43)], (byte) (-r243[29])));     // Catch: Throwable -> L490
        String r247 = $$c((short) 532, r243[178(0xb2, float:2.5E-43)], r243[539(0x21b, float:7.55E-43)]);     // Catch: Throwable -> L490
        r232 = new Class[]{String.class, String.class, Integer.TYPE};     // Catch: Throwable -> L490
        Method r248 = r246.getDeclaredMethod(r247, r232);     // Catch: Throwable -> L490
        Object[] r249 = new Object[3];     // Catch: Throwable -> L490
        r232 = (short) 741;     // Catch: Throwable -> L485
    L444:
        r249[0] = Class.forName($$c(r112, r243[594(0x252, float:8.32E-43)], r243[19])).getMethod($$c(r232, r243[524(0x20c, float:7.34E-43)], r243[364(0x16c, float:5.1E-43)]), null).invoke(r226, null);     // Catch: Throwable -> L490
        int r250 = onConversionDataFail + 53;
        onConversionDataSuccess = r250 % TJ.FLAG_FORCESSE3;
        int r251 = r250 % 2;
        ?? r252 = Class.forName($$c(r112, r243[594(0x252, float:8.32E-43)], r243[19])).getMethod($$c(r232, r243[524(0x20c, float:7.34E-43)], r243[364(0x16c, float:5.1E-43)]), null);     // Catch: Throwable -> L478
        r232 = r414;
        r249[1] = r252.invoke(r232, null);     // Catch: Throwable -> L515
        r249[2] = 0;     // Catch: Throwable -> L515
        r147 = r248.invoke(null, r249);     // Catch: Throwable -> L515
        short r253 = (short) 618;     // Catch: Throwable -> L471
        ((Boolean) Class.forName($$c(r112, r243[594(0x252, float:8.32E-43)], r243[19])).getMethod($$c(r253, r243[356(0x164, float:4.99E-43)], r243[24]), null).invoke(r226, null)).booleanValue();     // Catch: Throwable -> L471
    L999:
        ((Boolean) Class.forName($$c(r112, r243[594(0x252, float:8.32E-43)], r243[19])).getMethod($$c(r253, r243[356(0x164, float:4.99E-43)], r243[24]), null).invoke(r232, null)).booleanValue();     // Catch: Throwable -> L466
    L456:
        if (onAppOpenAttributionNative == null) goto L991;
    L465:
        r127 = r415;
        goto L639
    L991:
        onAppOpenAttributionNative = Class.class.getMethod($$c((short) 595, r243[524(0x20c, float:7.34E-43)], r243[473(0x1d9, float:6.63E-43)]), null).invoke(AFa1vSDK.class, null);     // Catch: Throwable -> L365
        goto L465
    L460:
        th = move-exception;
        Throwable r254 = th.getCause();     // Catch: Throwable -> L365
        if (r254 == null) goto L464;
        throw r254;     // Catch: Throwable -> L365
    L464:
        throw th;     // Catch: Throwable -> L365
    L466:
        th = move-exception;
        Throwable r255 = th.getCause();     // Catch: Throwable -> L365
        if (r255 == null) goto L470;
        throw r255;     // Catch: Throwable -> L365
    L470:
        throw th;     // Catch: Throwable -> L365
    L471:
        th = move-exception;
        Throwable r256 = th.getCause();     // Catch: Throwable -> L365
        if (r256 == null) goto L475;
        throw r256;     // Catch: Throwable -> L365
    L475:
        throw th;     // Catch: Throwable -> L365
    L476:
        th = th;
    L480:
        Throwable r257 = th;
        Throwable r258 = r257.getCause();     // Catch: Throwable -> L515
        if (r258 == null) goto L484;
        throw r258;     // Catch: Throwable -> L515
    L484:
        throw r257;     // Catch: Throwable -> L515
    L478:
        th = th;
    L485:
        th = move-exception;
        Throwable r259 = th.getCause();     // Catch: Throwable -> L515
        if (r259 == null) goto L489;
        throw r259;     // Catch: Throwable -> L515
    L489:
        throw th;     // Catch: Throwable -> L515
    L490:
        th = th;
        r232 = r414;
    L516:
        Throwable r260 = th;
        ?? r261 = r232;
    L881:
        byte[] r262 = onDeepLinkingNative;     // Catch: Throwable -> L543
        short r263 = (short) 618;     // Catch: Throwable -> L543
        ((Boolean) Class.forName($$c(r112, r262[594(0x252, float:8.32E-43)], r262[19])).getMethod($$c(r263, r262[356(0x164, float:4.99E-43)], r262[24]), null).invoke(r226, null)).booleanValue();     // Catch: Throwable -> L543
    L530:
        int r264 = onConversionDataFail;
        int r265 = (r264 & 23) + (r264 | 23);
        onConversionDataSuccess = r265 % TJ.FLAG_FORCESSE3;
        int r266 = r265 % 2;
        ((Boolean) Class.forName($$c(r112, r262[594(0x252, float:8.32E-43)], r262[19])).getMethod($$c(r263, r262[356(0x164, float:4.99E-43)], r262[24]), null).invoke(r261, null)).booleanValue();     // Catch: Throwable -> L535
        throw r260;     // Catch: Throwable -> L365
    L535:
        th = th;
    L539:
        Throwable r267 = th;
        Throwable r268 = r267.getCause();     // Catch: Throwable -> L365
        if (r268 == null) goto L542;
        throw r268;     // Catch: Throwable -> L365
    L542:
        throw r267;     // Catch: Throwable -> L365
    L537:
        th = th;
    L543:
        th = move-exception;
        Throwable r269 = th.getCause();     // Catch: Throwable -> L365
        if (r269 == null) goto L547;
        throw r269;     // Catch: Throwable -> L365
    L547:
        throw th;     // Catch: Throwable -> L365
    L492:
        th = move-exception;
        Throwable r270 = th.getCause();     // Catch: Throwable -> L515
        if (r270 == null) goto L496;
        throw r270;     // Catch: Throwable -> L515
    L496:
        throw th;     // Catch: Throwable -> L515
    L497:
        th = move-exception;
        Throwable r271 = th.getCause();     // Catch: Throwable -> L515
        if (r271 == null) goto L501;
        throw r271;     // Catch: Throwable -> L515
    L501:
        throw th;     // Catch: Throwable -> L515
    L502:
        th = move-exception;
        Throwable r272 = th.getCause();     // Catch: Throwable -> L515
        if (r272 == null) goto L506;
        throw r272;     // Catch: Throwable -> L515
    L506:
        throw th;     // Catch: Throwable -> L515
    L1011:
        byte[] r416 = r238;
        Class.forName($$c(r1100, r1103[594(0x252, float:8.32E-43)], r1103[13])).getMethod($$c((short) 202, r1103[46], r1103[289(0x121, float:4.05E-43)]), new Class[]{byte[].class, r1104, r1104}).invoke(r233, new Object[]{r238, 0, Integer.valueOf(r242)});     // Catch: Throwable -> L415
        r1101 = (r1101 - (~(-r242))) - 1;
        r117 = r413;
        r230 = r414;
        r238 = r416;
        r89 = r415;
        r237 = Segment.SHARE_MINIMUM;
        goto L400
    L415:
        th = move-exception;
        Throwable r273 = th.getCause();     // Catch: Throwable -> L429
        if (r273 == null) goto L420;
        throw r273;     // Catch: Throwable -> L429
    L420:
        throw th;     // Catch: Throwable -> L429
    L429:
        th = move-exception;
        r260 = th;
        r261 = r414;
    L421:
        th = th;
    L425:
        Throwable r274 = th;
        Throwable r275 = r274.getCause();     // Catch: Throwable -> L429
        if (r275 == null) goto L428;
        throw r275;     // Catch: Throwable -> L429
    L428:
        throw r274;     // Catch: Throwable -> L429
    L423:
        th = th;
    L431:
        th = move-exception;
        r260 = th;
        r261 = r230;
        goto L881
    L433:
        r415 = r89;
        r414 = r230;
        r413 = r117;
        r232 = r237;
        goto L872
    L402:
        r1102 = 22;
    L507:
        th = th;
        r232 = r230;
        goto L516
    L509:
        th = move-exception;
        r232 = r230;
        Throwable r276 = th.getCause();     // Catch: Throwable -> L515 Exception -> L517
        if (r276 == null) goto L514;
        throw r276;     // Catch: Throwable -> L515 Exception -> L517
    L514:
        throw th;     // Catch: Throwable -> L515 Exception -> L517
    L517:
        e = move-exception;
        StringBuilder r277 = new StringBuilder();     // Catch: Throwable -> L515
        byte[] r278 = onDeepLinkingNative;     // Catch: Throwable -> L515
        r277.append($$c((short) 354, r278[168(0xa8, float:2.35E-43)], r278[289(0x121, float:4.05E-43)]));     // Catch: Throwable -> L515
        r277.append(r226);     // Catch: Throwable -> L515
        r277.append($$c((short) 219, (byte) 78, (byte) (onResponseNative & 99)));     // Catch: Throwable -> L515
    L523:
        th = move-exception;
        Throwable r279 = th.getCause();     // Catch: Throwable -> L515
        if (r279 == null) goto L528;
        throw r279;     // Catch: Throwable -> L515
    L528:
        throw th;     // Catch: Throwable -> L515
    L522:
        throw ((Throwable) Class.forName($$c((short) 810, r278[594(0x252, float:8.32E-43)], r278[310(0x136, float:4.34E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r277.toString(), e}));     // Catch: Throwable -> L523
    L515:
        th = th;
        goto L516
    L394:
        r230 = r314;
        goto L395
    L390:
        throw null;     // Catch: Throwable -> L365
    L385:
        r225 = true;
        goto L387
    L391:
        r226 = r410;
    L365:
        Object th = th;
    L369:
        r56 = th;
        goto L805
    L764:
        th = move-exception;
        Throwable r280 = th.getCause();     // Catch: Throwable -> L781
        if (r280 == null) goto L768;
        throw r280;     // Catch: Throwable -> L781
    L768:
        throw th;     // Catch: Throwable -> L781
    L769:
        th = move-exception;
        Throwable r281 = th.getCause();     // Catch: Throwable -> L781
        if (r281 == null) goto L773;
        throw r281;     // Catch: Throwable -> L781
    L773:
        throw th;     // Catch: Throwable -> L781
    L981:
        int r1105 = -(-ExpandableListView.getPackedPositionChild(0));
        short r1106 = (short) (((r1105 | 9) << 1) - (r1105 ^ 9));     // Catch: Throwable -> L367
        int r282 = ((-1999676192) - (~ExpandableListView.getPackedPositionChild(0))) - 1;     // Catch: Throwable -> L367
        Object[] r283 = {"", '0', 0, 0};     // Catch: Throwable -> L358
        r53 = r53;
        Class<?> r284 = Class.forName($$c((short) 828, r123[473(0x1d9, float:6.63E-43)], r123[114(0x72, float:1.6E-43)]));     // Catch: Throwable -> L356
        int r285 = onResponseNative;     // Catch: Throwable -> L356
        r88 = (InputStream) Class.forName($$c((short) 633, r123[334(0x14e, float:4.68E-43)], r123[41]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c((short) 587, r123[28], r123[24]), new Class[]{Class.forName($$c((short) 988, r123[594(0x252, float:8.32E-43)], r123[310(0x136, float:4.34E-43)])), Short.TYPE, r124, r124}).invoke(r81, new Object[]{r412, Short.valueOf(r1106), Integer.valueOf(r282), Integer.valueOf((-1291765716) - ((Integer) r284.getMethod($$c((short) ((r285 ^ 5) + ((r285 & 5) << 1)), r123[114(0x72, float:1.6E-43)], r123[539(0x21b, float:7.55E-43)]), new Class[]{CharSequence.class, Character.TYPE, r124, r124}).invoke(null, r283)).intValue())});     // Catch: Throwable -> L348
    L348:
        th = move-exception;
        Throwable r286 = th.getCause();     // Catch: Throwable -> L365
        if (r286 == null) goto L353;
        throw r286;     // Catch: Throwable -> L365
    L353:
        throw th;     // Catch: Throwable -> L365
    L354:
        th = th;
    L361:
        Throwable r287 = th;
        Throwable r288 = r287.getCause();     // Catch: Throwable -> L365
        if (r288 == null) goto L364;
        throw r288;     // Catch: Throwable -> L365
    L364:
        throw r287;     // Catch: Throwable -> L365
    L356:
        th = th;
    L358:
        th = th;
    L367:
        th = th;
        r53 = r53;
        goto L369
    L334:
        r125 = false;
        goto L336
    L776:
        th = move-exception;
        Throwable r289 = th.getCause();     // Catch: Throwable -> L781
        if (r289 == null) goto L780;
        throw r289;     // Catch: Throwable -> L781
    L780:
        throw th;     // Catch: Throwable -> L781
    L783:
        th = move-exception;
        Throwable r290 = th.getCause();     // Catch: Throwable -> L781
        if (r290 == null) goto L787;
        throw r290;     // Catch: Throwable -> L781
    L787:
        throw th;     // Catch: Throwable -> L781
    L788:
        th = move-exception;
        Throwable r291 = th.getCause();     // Catch: Throwable -> L781
        if (r291 == null) goto L792;
        throw r291;     // Catch: Throwable -> L781
    L792:
        throw th;     // Catch: Throwable -> L781
    L793:
        th = move-exception;
        Throwable r292 = th.getCause();     // Catch: Throwable -> L781
        if (r292 == null) goto L797;
        throw r292;     // Catch: Throwable -> L781
    L797:
        throw th;     // Catch: Throwable -> L781
    L781:
        th = th;
    L798:
        th = th;
        r53 = r53;
        goto L804
    L879:
        Random r1107 = new Random();     // Catch: Throwable -> L309
        byte[] r1108 = onDeepLinkingNative;     // Catch: Throwable -> L301
        r311 = r7;
        r1107.setSeed(((Long) Class.forName($$c((short) (-r1108[205(0xcd, float:2.87E-43)]), r1108[594(0x252, float:8.32E-43)], r1108[334(0x14e, float:4.68E-43)])).getMethod($$c((short) 891, r1108[334(0x14e, float:4.68E-43)], r1108[356(0x164, float:4.99E-43)]), null).invoke(null, null)).longValue() ^ (-1617135332));     // Catch: Throwable -> L297
        Object r293 = null;
        Object r294 = null;
        Object r295 = null;
        Object r1109 = null;
    L191:
        if (r293 != null) goto L296;
        if (r294 != null) goto L194;
        Object r316 = r293;
        r312 = r40;
        int r296 = 6;
    L1025:
        r313 = r52;
        StringBuilder r297 = new StringBuilder(r296 + 1);     // Catch: Throwable -> L292
        r297.append('.');     // Catch: Throwable -> L292
        int r298 = 0;
    L203:
        if (r298 >= r296) goto L219;
        int r317 = r296;
        if (r210 == false) goto L217;
        int r299 = r1107.nextInt(26);     // Catch: Throwable -> L292
        if (r1107.nextBoolean() == false) goto L209;
        char r1110 = 'G';
    L211:
        if (r1110 == 'Y') goto L214;
        int r300 = -(-r299);
        int r301 = r300 & 65;
        int r302 = r300 | 65;
    L876:
        r297.append((char) (r301 + r302));     // Catch: Throwable -> L307
    L218:
        r298 = r298 + 1;     // Catch: Throwable -> L307
        r296 = r317;
        r41 = r41;
        r113 = r113;
    L307:
        th = th;
    L314:
        r56 = th;
        goto L805
    L214:
        r301 = r299 & 96;
        r302 = r299 | 96;
        goto L876
    L209:
        r1110 = 'Y';
        goto L211
    L217:
        r41 = r41;
        r113 = r113;
        r297.append((char) (r1107.nextInt(12) + Segment.SIZE));     // Catch: Throwable -> L307
        goto L218
    L219:
        r41 = r41;
        r113 = r113;
        String r303 = r297.toString();     // Catch: Throwable -> L307
        if (r294 != null) goto L231;
        int r304 = onConversionDataSuccess;
        int r305 = (r304 & 107) + (r304 | 107);
        onConversionDataFail = r305 % TJ.FLAG_FORCESSE3;
        int r306 = r305 % 2;
        Object[] r307 = {r118, r303};     // Catch: Throwable -> L225
        byte[] r308 = onDeepLinkingNative;     // Catch: Throwable -> L225
        r294 = Class.forName($$c(r112, r308[594(0x252, float:8.32E-43)], r308[19])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r308[594(0x252, float:8.32E-43)], r308[19])), String.class}).newInstance(r307);     // Catch: Throwable -> L225
    L224:
        r1107 = r1107;
        r293 = r316;
    L285:
        r40 = r312;
        r52 = r313;
        r41 = r41;
        r113 = r113;
        r1107 = r1107;
        goto L191
    L225:
        th = move-exception;
        Throwable r309 = th.getCause();     // Catch: Throwable -> L307
        if (r309 == null) goto L230;
        throw r309;     // Catch: Throwable -> L307
    L230:
        throw th;     // Catch: Throwable -> L307
    L231:
        if (r295 != null) goto L233;
        boolean r318 = true;
    L235:
        if (r318 == true) goto L281;
        if (r1109 != null) goto L936;
        int r319 = onConversionDataFail;
        int r320 = (r319 & 107) + (r319 | 107);
        onConversionDataSuccess = r320 % TJ.FLAG_FORCESSE3;
        int r321 = r320 % 2;
        Object[] r322 = {r118, r303};     // Catch: Throwable -> L240
        byte[] r323 = onDeepLinkingNative;     // Catch: Throwable -> L240
        r1109 = Class.forName($$c(r112, r323[594(0x252, float:8.32E-43)], r323[19])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r323[594(0x252, float:8.32E-43)], r323[19])), String.class}).newInstance(r322);     // Catch: Throwable -> L240
        goto L224
    L240:
        th = move-exception;
        Throwable r324 = th.getCause();     // Catch: Throwable -> L307
        if (r324 == null) goto L245;
        throw r324;     // Catch: Throwable -> L307
    L245:
        throw th;     // Catch: Throwable -> L307
    L936:
        Object[] r325 = {r118, r303};     // Catch: Throwable -> L276
        byte[] r326 = onDeepLinkingNative;     // Catch: Throwable -> L276
        Object r327 = r294;
        Object r417 = r295;
        Object r328 = Class.forName($$c(r112, r326[594(0x252, float:8.32E-43)], r326[19])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r326[594(0x252, float:8.32E-43)], r326[19])), String.class}).newInstance(r325);     // Catch: Throwable -> L276
        int r329 = onConversionDataSuccess + 57;
        onConversionDataFail = r329 % TJ.FLAG_FORCESSE3;
        int r330 = r329 % 2;
        short r331 = (short) 780;     // Catch: Throwable -> L259
        Class.forName($$c(r331, r326[594(0x252, float:8.32E-43)], r326[13])).getMethod($$c((short) 689, r326[334(0x14e, float:4.68E-43)], r326[289(0x121, float:4.05E-43)]), null).invoke(Class.forName($$c(r331, r326[594(0x252, float:8.32E-43)], r326[13])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r326[594(0x252, float:8.32E-43)], r326[19]))}).newInstance(new Object[]{r328}), null);     // Catch: Throwable -> L253
        r293 = r328;
        r294 = r327;
        r295 = r417;
    L284:
        r1109 = r1109;
        goto L285
    L253:
        th = move-exception;
        Throwable r332 = th.getCause();     // Catch: Exception -> L264 Throwable -> L307
        if (r332 == null) goto L258;
        throw r332;     // Catch: Exception -> L264 Throwable -> L307
    L258:
        throw th;     // Catch: Exception -> L264 Throwable -> L307
    L264:
        e = move-exception;
        StringBuilder r333 = new StringBuilder();     // Catch: Throwable -> L307
        byte[] r334 = onDeepLinkingNative;     // Catch: Throwable -> L307
        r333.append($$c((short) 887, r334[168(0xa8, float:2.35E-43)], r334[289(0x121, float:4.05E-43)]));     // Catch: Throwable -> L307
        r333.append(r328);     // Catch: Throwable -> L307
        r333.append($$c((short) 219, (byte) 78, (byte) (onResponseNative & 99)));     // Catch: Throwable -> L307
    L270:
        th = move-exception;
        Throwable r335 = th.getCause();     // Catch: Throwable -> L307
        if (r335 == null) goto L275;
        throw r335;     // Catch: Throwable -> L307
    L275:
        throw th;     // Catch: Throwable -> L307
    L269:
        throw ((Throwable) Class.forName($$c((short) 810, r334[594(0x252, float:8.32E-43)], r334[310(0x136, float:4.34E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r333.toString(), e}));     // Catch: Throwable -> L270
    L259:
        th = move-exception;
        Throwable r336 = th.getCause();     // Catch: Exception -> L264 Throwable -> L307
        if (r336 == null) goto L263;
        throw r336;     // Catch: Exception -> L264 Throwable -> L307
    L263:
        throw th;     // Catch: Exception -> L264 Throwable -> L307
    L276:
        th = move-exception;
        Throwable r337 = th.getCause();     // Catch: Throwable -> L307
        if (r337 == null) goto L280;
        throw r337;     // Catch: Throwable -> L307
    L280:
        throw th;     // Catch: Throwable -> L307
    L281:
        Object r338 = r294;
        Object[] r339 = {r118, r303};     // Catch: Throwable -> L286
        byte[] r340 = onDeepLinkingNative;     // Catch: Throwable -> L286
        r295 = Class.forName($$c(r112, r340[594(0x252, float:8.32E-43)], r340[19])).getDeclaredConstructor(new Class[]{Class.forName($$c(r112, r340[594(0x252, float:8.32E-43)], r340[19])), String.class}).newInstance(r339);     // Catch: Throwable -> L286
        r293 = r316;
        r294 = r338;
        goto L284
    L286:
        th = move-exception;
        Throwable r341 = th.getCause();     // Catch: Throwable -> L307
        if (r341 == null) goto L291;
        throw r341;     // Catch: Throwable -> L307
    L291:
        throw th;     // Catch: Throwable -> L307
    L233:
        r318 = false;
    L292:
        th = th;
        r41 = r41;
    L313:
        r113 = r113;
    L294:
        th = th;
    L312:
        r41 = r41;
        r313 = r52;
        goto L313
    L194:
        r316 = r293;
        r312 = r40;
        if (r295 != null) goto L197;
        r296 = 5;
        goto L1025
    L197:
        if (r1109 != null) goto L199;
        r296 = 4;
        goto L1025
    L199:
        r296 = 3;
        goto L1025
    L296:
        r314 = r293;
        r315 = r294;
        r410 = r295;
        r312 = r40;
        r41 = r41;
        r313 = r52;
        r113 = r113;
        r411 = r1109;
    L297:
        th = th;
    L311:
        r312 = r40;
    L299:
        th = th;
    L303:
        Throwable r342 = th;
        Throwable r343 = r342.getCause();     // Catch: Throwable -> L307
        if (r343 == null) goto L306;
        throw r343;     // Catch: Throwable -> L307
    L306:
        throw r342;     // Catch: Throwable -> L307
    L301:
        th = th;
    L309:
        th = th;
        r311 = r7;
    L160:
        th = th;
    L164:
        Throwable r344 = th;
        Throwable r345 = r344.getCause();     // Catch: Throwable -> L180
        if (r345 == null) goto L168;
        throw r345;     // Catch: Throwable -> L180
    L168:
        throw r344;     // Catch: Throwable -> L180
    L162:
        th = th;
        goto L164
    L182:
        r310 = r39;
        goto L183
    L151:
        r119 = 1;
    L800:
        th = th;
        r310 = r39;
        r311 = r7;
        r312 = r40;
        r41 = r41;
        r313 = r52;
        r53 = r53;
        r113 = r113;
        goto L804
    L940:
        int r1111 = 9 / r4;     // Catch: Throwable -> L832 Exception -> L863
        if (r41[r53] == false) goto L143;
    L832:
        th = move-exception;
        throw th;
    L137:
        r116 = '6';
        goto L139
    L1080:
        return;
    L131:
        r114 = 0;
        goto L132
    L835:
        return;
    L836:
        th = move-exception;
        Throwable r346 = th.getCause();     // Catch: Exception -> L863
        if (r346 == null) goto L841;
        throw r346;     // Catch: Exception -> L863
    L841:
        throw th;     // Catch: Exception -> L863
    L65:
        r27 = '<';
        goto L67
    L1005:
        Class<?> r1112 = r3.getClass();     // Catch: Exception -> L47
        byte[] r1113 = onDeepLinkingNative;     // Catch: Exception -> L47
        r18 = r1112.getMethod($$c((short) 206, r1113[524(0x20c, float:7.34E-43)], r1113[856(0x358, float:1.2E-42)]), null).invoke(r3, null);     // Catch: Exception -> L47
    L41:
        r17 = 'c';
        goto L43
    L912:
        Class<?> r1114 = r3.getClass();     // Catch: Exception -> L37
        byte[] r1115 = onDeepLinkingNative;     // Catch: Exception -> L37
        r16 = r1114.getMethod($$c((short) 279, r1115[524(0x20c, float:7.34E-43)], r1115[364(0x16c, float:5.1E-43)]), null).invoke(r3, null);     // Catch: Exception -> L37
    L31:
        r15 = 'C';
        goto L33
    L938:
        Class<?> r347 = r3.getClass();     // Catch: Exception -> L27
        short r1116 = (short) (onResponseNative - 5);     // Catch: Exception -> L27
        byte[] r1117 = onDeepLinkingNative;     // Catch: Exception -> L27
        r13 = r347.getMethod($$c(r1116, r1117[524(0x20c, float:7.34E-43)], r1117[856(0x358, float:1.2E-42)]), null).invoke(r3, null);     // Catch: Exception -> L27
    L15:
        r10 = false;
    L18:
        r3 = null;
        goto L19
    L10:
        r9 = $$c((short) 950, r6[334(0x14e, float:4.68E-43)], (byte) (-r6[2]));     // Catch: Exception -> L863
        goto L11
    L6:
        r8 = 31;
    L863:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private AFa1vSDK() {
    }

    public static int AFInAppEventType(Object r8) {
        int r0 = (onConversionDataFail + 82) - 1;
        int r2 = r0 % TJ.FLAG_FORCESSE3;
        onConversionDataSuccess = r2;
        int r1 = r0 % 2;
        Object r3 = init;
        int r4 = (r2 ^ 77) + ((r2 & 77) << 1);
        int r5 = r4 % TJ.FLAG_FORCESSE3;
        onConversionDataFail = r5;
        int r6 = r4 % 2;
        int r7 = (r5 & 85) + (r5 | 85);
        onConversionDataSuccess = r7 % TJ.FLAG_FORCESSE3;
        int r9 = r7 % 2;
        Object[] r10 = {r8};     // Catch: Throwable -> L5
        byte[] r11 = onDeepLinkingNative;     // Catch: Throwable -> L5
        return ((Integer) Class.forName($$c((short) 633, r11[334(0x14e, float:4.68E-43)], r11[41]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c((short) 587, r11[28], r11[24]), new Class[]{Object.class}).invoke(r3, r10)).intValue();
    L5:
        th = move-exception;
        Throwable r12 = th.getCause();
        if (r12 == null) goto L9;
        throw r12;
    L9:
        throw th;
    }

    public static Object AFInAppEventType(int r8, int r9, char r10) {
        int r0 = (onConversionDataFail + 82) - 1;
        int r2 = r0 % TJ.FLAG_FORCESSE3;
        onConversionDataSuccess = r2;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 26;
    L6:
        if (r1 != 'R') goto L20;
        Object r3 = init;
        int r4 = (r2 & 83) + (r2 | 83);
        onConversionDataFail = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        Object[] r6 = {Integer.valueOf(r8), Integer.valueOf(r9), Character.valueOf(r10)};     // Catch: Throwable -> L11
        byte[] r11 = onDeepLinkingNative;     // Catch: Throwable -> L11
        Class<?> r12 = Class.forName($$c((short) 633, r11[334(0x14e, float:4.68E-43)], r11[41]), true, (ClassLoader) onAppOpenAttributionNative);     // Catch: Throwable -> L11
        String r13 = $$c((short) 394, r11[0], r11[178(0xb2, float:2.5E-43)]);     // Catch: Throwable -> L11
        Class<?> r7 = Integer.TYPE;     // Catch: Throwable -> L11
        Object r14 = r12.getMethod(r13, new Class[]{r7, r7, Character.TYPE}).invoke(r3, r6);     // Catch: Throwable -> L11
        int r15 = onConversionDataSuccess;
        int r16 = (r15 ^ 125) + ((r15 & 125) << 1);
        onConversionDataFail = r16 % TJ.FLAG_FORCESSE3;
        int r17 = r16 % 2;
        return r14;
    L11:
        th = move-exception;
        Throwable r18 = th.getCause();
        if (r18 == null) goto L15;
        throw r18;
    L15:
        throw th;
    L20:
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        r1 = 'R';
        goto L6
    }

    static void init$0() {
        int r0 = onConversionDataFail + 59;
        onConversionDataSuccess = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) == 0) goto L5;
        char r1 = 30;
    L7:
        if (r1 == '*') goto L10;
        byte[] r2 = new byte[1010];
        System.arraycopy("66é\u009f\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023¼ùBÛÛ\u0000\tûïý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øôø\u0007üê&æ\u0002\u0006ò\fÿî.ßûø\u0000\u001eØô\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØô÷\b\bñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøâ-´$\fö$ý\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøâ-¸ \fö$¾øúØ*Îý(Ì\u000eô÷!ìì\u000eñ\u0005î\fð!êñ\u0005\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úöÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ê2\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rï\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿ\föé\u0013ø÷ñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøâ-´$\fö$ý\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ë1\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004\u0012ú\u0010õë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñ\"è\u0002ñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes("ISO-8859-1"), 0, r2, 0, 1010);
        onDeepLinkingNative = r2;
        int r3 = 1916;
    L9:
        onResponseNative = r3;
        return;
    L10:
        byte[] r4 = new byte[1010];
        System.arraycopy("66é\u009f\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023¼ùBÛÛ\u0000\tûïý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øôø\u0007üê&æ\u0002\u0006ò\fÿî.ßûø\u0000\u001eØô\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØô÷\b\bñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøâ-´$\fö$ý\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøâ-¸ \fö$¾øúØ*Îý(Ì\u000eô÷!ìì\u000eñ\u0005î\fð!êñ\u0005\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úöÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ê2\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rï\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿ\föé\u0013ø÷ñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøâ-´$\fö$ý\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ë1\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004\u0012ú\u0010õë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñ\"è\u0002ñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes("ISO-8859-1"), 0, r4, 0, 1010);
        onDeepLinkingNative = r4;
        r3 = 191;
        goto L9
    L5:
        r1 = '*';
        goto L7
    }

    public static int valueOf(int r8) {
        int r0 = onConversionDataSuccess;
        int r1 = (r0 & 119) + (r0 | 119);
        onConversionDataFail = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L5;
        boolean r2 = false;
    L6:
        if (r2 != true) goto L33;
        Object r3 = init;
        int r4 = r0 + 123;
        onConversionDataFail = r4 % TJ.FLAG_FORCESSE3;
        int r5 = r4 % 2;
        Object[] r6 = {Integer.valueOf(r8)};     // Catch: Throwable -> L20
        byte[] r7 = onDeepLinkingNative;     // Catch: Throwable -> L20
        int r9 = ((Integer) Class.forName($$c((short) 633, r7[334(0x14e, float:4.68E-43)], r7[41]), true, (ClassLoader) onAppOpenAttributionNative).getMethod($$c((short) 394, r7[0], r7[178(0xb2, float:2.5E-43)]), new Class[]{Integer.TYPE}).invoke(r3, r6)).intValue();     // Catch: Throwable -> L20
        int r10 = onConversionDataSuccess;
        int r11 = (r10 ^ 59) + ((r10 & 59) << 1);
        onConversionDataFail = r11 % TJ.FLAG_FORCESSE3;
        if ((r11 % 2) != 0) goto L12;
        boolean r12 = true;
    L13:
        if (r12 == true) goto L29;
        return r9;
    L29:
        int r13 = 72 / 0;     // Catch: Throwable -> L18
        return r9;
    L18:
        th = move-exception;
        throw th;
    L12:
        r12 = false;
    L20:
        th = move-exception;
        Throwable r14 = th.getCause();
        if (r14 == null) goto L24;
        throw r14;
    L24:
        throw th;
    L33:
        throw null;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L5:
        r2 = true;
        goto L6
    }
}
