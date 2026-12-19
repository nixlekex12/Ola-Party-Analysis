package com.appsflyer.internal;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.ads.controllers.PublisherCallbacks;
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
public class AFb1oSDK {
    public static final byte[] getOutOfStore = null;
    public static long setAndroidIdData = 0;
    public static int setCustomerIdAndLogSession = 0;
    private static int setCustomerUserId = 0;
    public static byte[] setDebugLog = null;
    private static Object setImeiData = null;
    private static Object setOaidData = null;
    public static final int setPhoneNumber = 0;
    public static byte[] updateServerUninstallToken = null;
    private static int waitForCustomerUserId = 1;

    private static String $$c(int r8, int r9, short r10) {
        int r0 = setCustomerUserId + 31;
        int r1 = r0 % TJ.FLAG_FORCESSE3;
        waitForCustomerUserId = r1;
        int r2 = r0 % 2;
        int r11 = r10 + 41;
        int r12 = -r9;
        int r3 = (r12 ^ 1015) + ((r12 & 1015) << 1);
        int r13 = -r8;
        int r14 = (r13 ^ 36) + ((r13 & 36) << 1);
        byte[] r15 = getOutOfStore;
        byte[] r4 = new byte[r14];
        int r5 = -1;
        int r6 = (r14 & (-1)) + (r14 | (-1));
        if (r15 != null) goto L5;
        boolean r7 = true;
    L6:
        if (r7 == true) goto L8;
        int r16 = r11;
        int r17 = r3;
    L10:
        r5 = r5 + 1;
        r4[r5] = (byte) r16;
        if (r5 == r6) goto L12;
        r17 = r17 + 1;
        int r18 = -(-(-r15[r17]));
        int r19 = (r16 & r18) + (r16 | r18);
        r16 = ((r19 | (-3)) << 1) - (r19 ^ (-3));
        int r20 = (waitForCustomerUserId + 24) - 1;
        setCustomerUserId = r20 % TJ.FLAG_FORCESSE3;
        int r21 = r20 % 2;
        goto L10
    L12:
        String r22 = new String(r4, 0);
        int r23 = (setCustomerUserId + 122) - 1;
        waitForCustomerUserId = r23 % TJ.FLAG_FORCESSE3;
        if ((r23 % 2) != 0) goto L15;
        char r24 = '>';
    L16:
        if (r24 == '>') goto L23;
        return r22;
    L23:
        throw null;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    L15:
        r24 = 19;
        goto L16
    L8:
        int r110 = (r1 & 65) + (r1 | 65);
        setCustomerUserId = r110 % TJ.FLAG_FORCESSE3;
        int r111 = r110 % 2;
        int r112 = (r1 & 87) + (r1 | 87);
        setCustomerUserId = r112 % TJ.FLAG_FORCESSE3;
        int r113 = r112 % 2;
        r17 = r3;
        int r25 = -(-(-r6));
        int r26 = (r3 & r25) + (r3 | r25);
        r16 = ((r26 | (-3)) << 1) - (r26 ^ (-3));
        int r27 = (waitForCustomerUserId + 24) - 1;
        setCustomerUserId = r27 % TJ.FLAG_FORCESSE3;
        int r28 = r27 % 2;
        goto L10
    L5:
        r7 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v162 */
    /* JADX WARN: Type inference failed for: r39v1 */
    /* JADX WARN: Type inference failed for: r39v10 */
    /* JADX WARN: Type inference failed for: r39v14 */
    /* JADX WARN: Type inference failed for: r39v15 */
    /* JADX WARN: Type inference failed for: r39v19 */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r39v20 */
    /* JADX WARN: Type inference failed for: r39v21 */
    /* JADX WARN: Type inference failed for: r39v22 */
    /* JADX WARN: Type inference failed for: r39v24, types: [int] */
    /* JADX WARN: Type inference failed for: r39v25 */
    /* JADX WARN: Type inference failed for: r39v26 */
    /* JADX WARN: Type inference failed for: r39v27 */
    /* JADX WARN: Type inference failed for: r39v28 */
    /* JADX WARN: Type inference failed for: r39v29 */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r39v30 */
    /* JADX WARN: Type inference failed for: r39v31 */
    /* JADX WARN: Type inference failed for: r39v32 */
    /* JADX WARN: Type inference failed for: r39v33 */
    /* JADX WARN: Type inference failed for: r39v34 */
    /* JADX WARN: Type inference failed for: r39v35 */
    /* JADX WARN: Type inference failed for: r39v36 */
    /* JADX WARN: Type inference failed for: r39v37 */
    /* JADX WARN: Type inference failed for: r39v38 */
    /* JADX WARN: Type inference failed for: r39v39 */
    /* JADX WARN: Type inference failed for: r39v40 */
    /* JADX WARN: Type inference failed for: r39v41 */
    /* JADX WARN: Type inference failed for: r39v42 */
    /* JADX WARN: Type inference failed for: r39v43 */
    /* JADX WARN: Type inference failed for: r39v44 */
    /* JADX WARN: Type inference failed for: r39v45 */
    /* JADX WARN: Type inference failed for: r39v46 */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* JADX WARN: Type inference failed for: r39v9 */
    /* JADX WARN: Type inference failed for: r3v120 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v207 */
    /* JADX WARN: Type inference failed for: r3v208 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r4v161, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v142, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v212, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r8v245, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r9v158 */
    /* JADX WARN: Type inference failed for: r9v159 */
    /* JADX WARN: Type inference failed for: r9v160 */
    /* JADX WARN: Type inference failed for: r9v161, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v164, types: [int, short] */
    /* JADX WARN: Type inference failed for: r9v165 */
    /* JADX WARN: Type inference failed for: r9v166 */
    /* JADX WARN: Type inference failed for: r9v171, types: [byte, short] */
    /* JADX WARN: Type inference failed for: r9v172 */
    /* JADX WARN: Type inference failed for: r9v173 */
    /* JADX WARN: Type inference failed for: r9v181, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v194, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v197 */
    /* JADX WARN: Type inference failed for: r9v220 */
    /* JADX WARN: Type inference failed for: r9v92, types: [java.lang.Object[]] */
    static {
        init$0();
        setCustomerIdAndLogSession = -3;
        setAndroidIdData = -6970437653270984003L;
        byte[] r3 = getOutOfStore;     // Catch: Exception -> L819
        String r4 = $$c(r3[66], (short) 929, r3[26]);     // Catch: Exception -> L819
        if (setOaidData != null) goto L7;
        String r5 = $$c(r3[114(0x72, float:1.6E-43)], r3[276(0x114, float:3.87E-43)], r3[26]);     // Catch: Exception -> L819
    L870:
        byte r8 = r3[12];     // Catch: Exception -> L16
        Class<?> r9 = Class.forName($$c(r8, (short) ((r8 ^ PublisherCallbacks.PRELOAD_FLOW) | (r8 & PublisherCallbacks.PRELOAD_FLOW)), (byte) (-r3[27])));     // Catch: Exception -> L16
        byte r12 = r3[31];     // Catch: Exception -> L16
        Object r6 = r9.getMethod($$c(r12, (short) ((r12 ^ 928) | (r12 & 928)), r3[26]), new Class[0]).invoke(null, null);     // Catch: Exception -> L16
        if (r6 == null) goto L12;
        char r10 = '\f';
    L14:
        if (r10 == '4') goto L916;
    L20:
        if (r6 != null) goto L975;
    L24:
        Object r11 = null;
    L25:
        if (r6 != null) goto L829;
    L29:
        Object r13 = null;
    L30:
        if (r6 != null) goto L934;
    L34:
        Object r7 = null;
    L36:
        if (r11 == null) goto L38;
        int r14 = waitForCustomerUserId;
        int r15 = (r14 & 65) + (r14 | 65);
        setCustomerUserId = r15 % TJ.FLAG_FORCESSE3;
        int r16 = r15 % 2;
    L42:
        if (r7 == null) goto L44;
        boolean r17 = true;
    L45:
        if (r17 == true) goto L50;
        byte[] r18 = getOutOfStore;     // Catch: Exception -> L819
        r7 = Class.forName($$c(r18[44], (short) 146, r18[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{Class.forName($$c(r18[389(0x185, float:5.45E-43)], (short) 961, r18[149(0x95, float:2.09E-43)])).getMethod($$c(r18[468(0x1d4, float:6.56E-43)], (short) 291, (byte) setPhoneNumber), new Class[]{String.class}).invoke(null, new Object[]{$$c(r18[504(0x1f8, float:7.06E-43)], (short) 304, r18[149(0x95, float:2.09E-43)])})});     // Catch: Throwable -> L804
    L804:
        th = move-exception;
        Throwable r2 = th.getCause();     // Catch: Exception -> L819
        if (r2 == null) goto L808;
        throw r2;     // Catch: Exception -> L819
    L808:
        throw th;     // Catch: Exception -> L819
    L809:
        th = move-exception;
        Throwable r19 = th.getCause();     // Catch: Exception -> L819
        if (r19 == null) goto L813;
        throw r19;     // Catch: Exception -> L819
    L813:
        throw th;     // Catch: Exception -> L819
    L50:
        if (r13 != null) goto L52;
        char r20 = '@';
    L54:
        if (r20 == 29) goto L951;
        if (r11 == null) goto L57;
        char r21 = 'Y';
    L59:
        if (r21 != 'Y') goto L951;
        int r22 = waitForCustomerUserId;
        int r23 = (r22 & 101) + (r22 | 101);
        setCustomerUserId = r23 % TJ.FLAG_FORCESSE3;
        int r24 = r23 % 2;
        byte[] r25 = getOutOfStore;     // Catch: Exception -> L819
        short r26 = (short) 146;     // Catch: Throwable -> L66
        r13 = Class.forName($$c(r25[44], r26, r25[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r25[44], r26, r25[149(0x95, float:2.09E-43)])), String.class}).newInstance(new Object[]{r11, $$c((byte) (-r25[277(0x115, float:3.88E-43)]), (short) 701, r25[26])});     // Catch: Throwable -> L66
    L66:
        th = move-exception;
        Throwable r27 = th.getCause();     // Catch: Exception -> L819
        if (r27 == null) goto L71;
        throw r27;     // Catch: Exception -> L819
    L71:
        throw th;     // Catch: Exception -> L819
    L57:
        r21 = ':';
    L951:
        byte[] r28 = getOutOfStore;     // Catch: Throwable -> L799
        Object r29 = Class.forName($$c(r28[186(0xba, float:2.6E-43)], (short) 440, (byte) (-r28[27]))).getMethod($$c(r28[181(0xb5, float:2.54E-43)], (short) 522, (byte) setPhoneNumber), null).invoke(null, null);     // Catch: Throwable -> L799
    L74:
        short r110 = (short) 146;     // Catch: Exception -> L819
        Object[] r30 = (Object[]) Array.newInstance(Class.forName($$c(r28[44], r110, r28[149(0x95, float:2.09E-43)])), 9);     // Catch: Exception -> L819
        r30[0] = null;     // Catch: Exception -> L819
        r30[1] = r13;     // Catch: Exception -> L819
        r30[2] = r11;     // Catch: Exception -> L819
        r30[3] = r7;     // Catch: Exception -> L819
        r30[4] = r29;     // Catch: Exception -> L819
        r30[5] = r13;     // Catch: Exception -> L819
        r30[6] = r11;     // Catch: Exception -> L819
        r30[7] = r7;     // Catch: Exception -> L819
        r30[8] = r29;     // Catch: Exception -> L819
        boolean[] r31 = {false, true, true, true, true, true, true, true, true};     // Catch: Exception -> L819
        boolean[] r111 = {false, false, false, false, false, true, true, true, true};     // Catch: Exception -> L819
        boolean[] r32 = {false, false, true, true, false, false, true, true, false};     // Catch: Exception -> L819
        byte r33 = r28[21];     // Catch: ClassNotFoundException -> L115 Exception -> L819
        Class<?> r34 = Class.forName($$c(r33, (short) ((r33 ^ 835) | (r33 & 835)), (byte) (-r28[27])));     // Catch: ClassNotFoundException -> L115 Exception -> L819
        int r35 = r34.getDeclaredField($$c(r28[380(0x17c, float:5.32E-43)], (short) 363, r28[372(0x174, float:5.21E-43)])).getInt(r34);     // Catch: ClassNotFoundException -> L115 Exception -> L819
        if (r35 != 29) goto L79;
        char r36 = 'S';
    L81:
        if (r36 != 'S') goto L83;
    L85:
        boolean r37 = false;
    L86:
        r32[0] = r37;     // Catch: ClassNotFoundException -> L115 Exception -> L819
        if (r35 < 21) goto L89;
        boolean r38 = false;
    L90:
        r32[1] = !r38;     // Catch: ClassNotFoundException -> L115 Exception -> L819
        if (r35 < 21) goto L93;
        boolean r39 = true;
    L94:
        r32[5] = r39;     // Catch: ClassNotFoundException -> L115 Exception -> L819
        if (r35 >= 16) goto L97;
        boolean r40 = true;
    L99:
        if (r40 == true) goto L102;
        boolean r41 = false;
    L103:
        r32[4] = r41;     // Catch: ClassNotFoundException -> L115 Exception -> L819
        if (r35 >= 16) goto L107;
        char r42 = ' ';
    L109:
        if (r42 == ' ') goto L112;
        boolean r43 = false;
    L113:
        r32[8] = r43;     // Catch: ClassNotFoundException -> L115 Exception -> L819
        goto L116
    L112:
        int r44 = (waitForCustomerUserId + 120) - 1;
        setCustomerUserId = r44 % TJ.FLAG_FORCESSE3;
        int r45 = r44 % 2;
        r43 = true;
        goto L113
    L107:
        r42 = 5;
        goto L109
    L102:
        r41 = true;
        goto L103
    L97:
        r40 = false;
        goto L99
    L93:
        r39 = false;
        goto L94
    L89:
        r38 = true;
        goto L90
    L83:
        if (r35 < 26) goto L85;
        r37 = true;
        goto L86
    L79:
        r36 = ':';
    L116:
        int r46 = 0;
        boolean r47 = false;
        boolean[] r48 = r32;
        Object[] r49 = r30;
    L117:
        if (r47 == true) goto L798;
        if (r46 >= 9) goto L1021;
        if (r48[r46] == false) goto L795;
        int r50 = setCustomerUserId;
        int r112 = ((r50 | 45) << 1) - (r50 ^ 45);
        waitForCustomerUserId = r112 % TJ.FLAG_FORCESSE3;
        int r113 = r112 % 2;
        boolean r210 = r31[r46];     // Catch: Throwable -> L762
        Object r114 = r49[r46];     // Catch: Throwable -> L762
        boolean r211 = r111[r46];     // Catch: Throwable -> L762
        if (r210 == false) goto L156;
        if (r114 == null) goto L128;
        boolean r310 = true;
    L129:
        if (r310 == false) goto L973;
        byte[] r311 = getOutOfStore;     // Catch: Throwable -> L133
        if (((Boolean) Class.forName($$c(r311[44], r110, r311[149(0x95, float:2.09E-43)])).getMethod($$c(r311[838(0x346, float:1.174E-42)], (short) 219, r311[26]), null).invoke(r114, null)).booleanValue() == true) goto L156;
    L133:
        th = move-exception;
        Throwable r115 = th.getCause();     // Catch: Throwable -> L762
        if (r115 == null) goto L138;
        throw r115;     // Catch: Throwable -> L762
    L138:
        throw th;     // Catch: Throwable -> L762
    L973:
        StringBuilder r51 = new StringBuilder();     // Catch: Throwable -> L153
        byte[] r116 = getOutOfStore;     // Catch: Throwable -> L153
        byte r117 = r116[361(0x169, float:5.06E-43)];     // Catch: Throwable -> L153
        r51.append($$c(r117, (short) (r117 | 576), r116[838(0x346, float:1.174E-42)]));     // Catch: Throwable -> L151
        r51.append(r114);     // Catch: Throwable -> L151
        r51.append($$c((byte) ((r116[117(0x75, float:1.64E-43)] - 0) - 1), (short) 721, r116[71]));     // Catch: Throwable -> L151
        String r52 = r51.toString();     // Catch: Throwable -> L151
        int r53 = setCustomerUserId + 115;
        waitForCustomerUserId = r53 % TJ.FLAG_FORCESSE3;
        int r54 = r53 % 2;
    L145:
        th = move-exception;
        Throwable r55 = th.getCause();     // Catch: Throwable -> L151
        if (r55 == null) goto L150;
        throw r55;     // Catch: Throwable -> L151
    L150:
        throw th;     // Catch: Throwable -> L151
    L144:
        throw ((Throwable) Class.forName($$c(r116[15], (short) 212, r116[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{r52}));     // Catch: Throwable -> L145
    L151:
        th = th;
    L764:
        int r410 = r46;
        boolean[] r312 = r31;
        Object[] r313 = r49;
        boolean r314 = r47;
        boolean[] r315 = r111;
        ?? r316 = r48;
    L765:
        Object[] r317 = r313;
        ?? r318 = r316;
    L766:
        Object r56 = th;
        Object[] r319 = r317;
        boolean[] r320 = r318;
    L767:
        int r57 = (r410 ^ 1) + ((r410 & 1) << 1);
    L769:
        if (r57 >= 9) goto L771;
        char r58 = 24;
    L773:
        if (r58 == 'M') goto L778;
        if (r320[r57] == true) goto L776;
        r57 = r57 + 1;
        goto L769
    L776:
        boolean r59 = true;
    L779:
        if (r59 == false) goto L780;
        setOaidData = null;     // Catch: Exception -> L819
        setImeiData = null;     // Catch: Exception -> L819
        Object[] r321 = r319;
        ?? r322 = r320;
    L796:
        boolean r323 = r314;
    L797:
        r46 = (r410 + 2) - 1;     // Catch: Exception -> L819
        r4 = r4;
        r47 = r323;
        r31 = r312;
        r111 = r315;
        r49 = r321;
        r48 = r322;
        goto L117
    L780:
        int r1 = setCustomerUserId;
        int r60 = ((r1 | 119) << 1) - (r1 ^ 119);
        waitForCustomerUserId = r60 % TJ.FLAG_FORCESSE3;
        if ((r60 % 2) != 0) goto L783;
        byte[] r61 = getOutOfStore;     // Catch: Exception -> L819
        byte r62 = r61[30391(0x76b7, float:4.2587E-41)];     // Catch: Exception -> L819
        short r63 = (short) 5027;     // Catch: Exception -> L819
        byte r64 = r61[23792(0x5cf0, float:3.334E-41)];     // Catch: Exception -> L819
    L841:
        Object[] r65 = {$$c(r62, r63, r64), r56};     // Catch: Throwable -> L788
        byte[] r66 = getOutOfStore;     // Catch: Throwable -> L788
        throw ((Throwable) Class.forName($$c(r66[15], (short) 212, r66[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(r65));     // Catch: Throwable -> L788
    L788:
        th = move-exception;
        Throwable r67 = th.getCause();     // Catch: Exception -> L819
        if (r67 == null) goto L793;
        throw r67;     // Catch: Exception -> L819
    L793:
        throw th;     // Catch: Exception -> L819
    L783:
        byte[] r68 = getOutOfStore;     // Catch: Exception -> L819
        r62 = r68[600(0x258, float:8.41E-43)];     // Catch: Exception -> L819
        r63 = (short) 629;     // Catch: Exception -> L819
        r64 = r68[838(0x346, float:1.174E-42)];     // Catch: Exception -> L819
        goto L841
    L778:
        r59 = false;
        goto L779
    L771:
        r58 = 'M';
    L153:
        th = th;
        goto L764
    L128:
        r310 = false;
    L156:
        r4 = r4;
        if (r210 == true) goto L984;
        r312 = r31;
        r321 = r49;
        r314 = r47;
        r315 = r111;
        Object r118 = null;
        Object r324 = null;
        Object r325 = null;
        Object r411 = null;
        r322 = r322;
    L285:
        byte[] r69 = new byte[7025];     // Catch: Throwable -> L760
        byte[] r70 = getOutOfStore;     // Catch: Throwable -> L760
        InputStream r71 = AFb1oSDK.class.getResourceAsStream($$c(r70[12], (short) 329, r70[29]));     // Catch: Throwable -> L760
        int r72 = waitForCustomerUserId;
        int r73 = (r72 & 69) + (r72 | 69);
        setCustomerUserId = r73 % TJ.FLAG_FORCESSE3;
        int r74 = r73 % 2;
        short r75 = (short) 496;     // Catch: Throwable -> L755
        Object r212 = r118;
        Object r76 = Class.forName($$c(r70[600(0x258, float:8.41E-43)], r75, r70[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r70[15], r70[71], r70[149(0x95, float:2.09E-43)]))}).newInstance(new Object[]{r71});     // Catch: Throwable -> L755
    L898:
        Class.forName($$c(r70[600(0x258, float:8.41E-43)], r75, r70[149(0x95, float:2.09E-43)])).getMethod($$c(r70[257(0x101, float:3.6E-43)], (short) 762, (byte) (-r70[391(0x187, float:5.48E-43)])), new Class[]{byte[].class}).invoke(r76, new Object[]{r69});     // Catch: Throwable -> L750
    L866:
        Class.forName($$c(r70[600(0x258, float:8.41E-43)], r75, r70[149(0x95, float:2.09E-43)])).getMethod($$c(r70[361(0x169, float:5.06E-43)], (short) 333, r70[26]), null).invoke(r76, null);     // Catch: Throwable -> L745
        int r77 = 17;
        int r78 = 6986;
        String r119 = r4;
        Class r79 = null;
        ?? r80 = r48;
        r322 = r322;
    L293:
        int r120 = (r77 & 268) + (r77 | 268);
        byte r121 = r69[r77 + 5007];     // Catch: Throwable -> L760
        r69[r120] = (byte) ((r121 & 20) + (r121 | 20));     // Catch: Throwable -> L760
        int r122 = (r69.length - (~(-r77))) - 1;
        int r123 = (setCustomerUserId + 38) - 1;
        waitForCustomerUserId = r123 % TJ.FLAG_FORCESSE3;
        int r124 = r123 % 2;
        Object[] r125 = {r69, Integer.valueOf(r77), Integer.valueOf(r122)};     // Catch: Throwable -> L738
        byte[] r81 = getOutOfStore;     // Catch: Throwable -> L738
        byte r126 = r81[60];     // Catch: Throwable -> L738
        Class<?> r82 = Class.forName($$c(r126, (short) ((r126 ^ 816) | (r126 & 816)), r81[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L738
        Class<?> r127 = Integer.TYPE;     // Catch: Throwable -> L738
        InputStream r412 = (InputStream) r82.getDeclaredConstructor(new Class[]{byte[].class, r127, r127}).newInstance(r125);     // Catch: Throwable -> L738
        Object r83 = setOaidData;     // Catch: Throwable -> L760
        if (r83 == null) goto L300;
        r322 = r80;
        r410 = r46;
        Class r128 = r79;
        int r84 = -ExpandableListView.getPackedPositionChild(0);
        int r85 = -(-(ViewConfiguration.getWindowTouchSlop() >> 8));
        Object[] r86 = {r412, Integer.valueOf(r84), Integer.valueOf((r85 ^ (-622213582)) + (((-622213582) & r85) << 1)), null};     // Catch: Throwable -> L731
        byte r87 = r81[66];     // Catch: Throwable -> L731
        Class r413 = r128;
        InputStream r88 = (InputStream) Class.forName($$c(r87, (short) (r87 | 876), r81[26]), true, (ClassLoader) setImeiData).getMethod($$c(r81[389(0x185, float:5.45E-43)], (short) 647, r81[44]), new Class[]{Class.forName($$c(r81[15], r81[71], r81[149(0x95, float:2.09E-43)])), r127, r127, byte[].class}).invoke(r83, r86);     // Catch: Throwable -> L731
        int r89 = 16;
        r322 = r322;
    L338:
        long r90 = r89;
        int r91 = waitForCustomerUserId;
        int r92 = (r91 & 101) + (r91 | 101);
        setCustomerUserId = r92 % TJ.FLAG_FORCESSE3;
        int r93 = r92 % 2;
        ?? r94 = {Long.valueOf(r90)};     // Catch: Throwable -> L726
        ((Long) Class.forName($$c(r81[15], r81[71], r81[149(0x95, float:2.09E-43)])).getMethod($$c(r81[131(0x83, float:1.84E-43)], (short) 414, (byte) (-r81[908(0x38c, float:1.272E-42)])), new Class[]{Long.TYPE}).invoke(r88, r94)).longValue();     // Catch: Throwable -> L726
        if (r210 == false) goto L342;
        boolean r95 = true;
    L344:
        if (r95 != true) goto L946;
        String r414 = r119;
        int r415 = r77;
        Object r96 = setOaidData;     // Catch: Throwable -> L724
        if (r96 != null) goto L461;
        Object r97 = r325;
    L462:
        if (r96 != null) goto L464;
        Object r98 = r212;
    L944:
        r94 = (short) 242;     // Catch: Throwable -> L671
        Object r99 = Class.forName($$c(r81[21], r94, r81[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r81[44], r110, r81[149(0x95, float:2.09E-43)]))}).newInstance(new Object[]{r97});     // Catch: Throwable -> L671
        int r100 = Segment.SHARE_MINIMUM;
        byte[] r101 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L668
        int r129 = r78;
    L469:
        if (r129 <= 0) goto L500;
        int r130 = Math.min(r100, r129);     // Catch: Throwable -> L668
        int r131 = setCustomerUserId;
        int r132 = ((r131 | 83) << 1) - (r131 ^ 83);
        waitForCustomerUserId = r132 % TJ.FLAG_FORCESSE3;
        int r133 = r132 % 2;
        Object[] r134 = {r101, 0, Integer.valueOf(r130)};     // Catch: Throwable -> L492
        byte[] r135 = getOutOfStore;     // Catch: Throwable -> L492
        Class<?> r102 = Class.forName($$c(r135[15], r135[71], r135[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L492
        Object r416 = r98;
        String r103 = $$c(r135[131(0x83, float:1.84E-43)], (short) 724, (byte) (-r135[391(0x187, float:5.48E-43)]));     // Catch: Throwable -> L490
        Class<?> r136 = Integer.TYPE;     // Catch: Throwable -> L490
        int r104 = ((Integer) r102.getMethod(r103, new Class[]{byte[].class, r136, r136}).invoke(r88, r134)).intValue();     // Catch: Throwable -> L490
        if (r104 == (-1)) goto L478;
        boolean r105 = false;
    L480:
        if (r105 == true) goto L900;
        int r106 = setCustomerUserId;
        int r137 = ((r106 | 41) << 1) - (r106 ^ 41);
        waitForCustomerUserId = r137 % TJ.FLAG_FORCESSE3;
        int r138 = r137 % 2;
        InputStream r417 = r88;
        Class.forName($$c(r135[21], r94, r135[149(0x95, float:2.09E-43)])).getMethod($$c(r135[361(0x169, float:5.06E-43)], (short) 738, (byte) 78), new Class[]{byte[].class, r136, r136}).invoke(r99, new Object[]{r101, 0, Integer.valueOf(r104)});     // Catch: Throwable -> L484
        r129 = (r129 - (~(-r104))) - 1;
        r88 = r417;
        r98 = r416;
        r100 = Segment.SHARE_MINIMUM;
        goto L469
    L484:
        th = move-exception;
        Throwable r107 = th.getCause();     // Catch: Throwable -> L498
        if (r107 == null) goto L489;
        throw r107;     // Catch: Throwable -> L498
    L489:
        throw th;     // Catch: Throwable -> L498
    L498:
        th = move-exception;
        Throwable r108 = th;
        ?? r109 = r416;
    L936:
        byte[] r139 = getOutOfStore;     // Catch: Throwable -> L717
        short r140 = (short) 388;
        ((Boolean) Class.forName($$c(r139[44], r110, r139[149(0x95, float:2.09E-43)])).getMethod($$c(r139[49], r140, r139[7]), null).invoke(r97, null)).booleanValue();     // Catch: Throwable -> L717
        ((Boolean) Class.forName($$c(r139[44], r110, r139[149(0x95, float:2.09E-43)])).getMethod($$c(r139[49], r140, r139[7]), null).invoke(r109, null)).booleanValue();     // Catch: Throwable -> L705
        throw r108;     // Catch: Throwable -> L743
    L705:
        th = th;
    L709:
        Throwable r141 = th;
        Throwable r142 = r141.getCause();     // Catch: Throwable -> L743
        if (r142 == null) goto L712;
        throw r142;     // Catch: Throwable -> L743
    L712:
        throw r141;     // Catch: Throwable -> L743
    L707:
        th = th;
    L713:
        th = th;
    L720:
        Throwable r143 = th;
        Throwable r144 = r143.getCause();     // Catch: Throwable -> L743
        if (r144 == null) goto L723;
        throw r144;     // Catch: Throwable -> L743
    L723:
        throw r143;     // Catch: Throwable -> L743
    L715:
        th = th;
    L717:
        th = th;
    L900:
        byte[] r145 = getOutOfStore;     // Catch: Throwable -> L663
        Class<?> r146 = Class.forName($$c(r145[21], r94, r145[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L663
        byte r147 = r145[361(0x169, float:5.06E-43)];     // Catch: Throwable -> L663
        int r148 = setPhoneNumber;     // Catch: Throwable -> L663
        Object r149 = r146.getMethod($$c(r147, (short) ((r147 ^ 352) | (r147 & 352)), (byte) r148), null).invoke(r99, null);     // Catch: Throwable -> L663
        int r150 = setCustomerUserId;
        int r151 = ((r150 | 55) << 1) - (r150 ^ 55);
        waitForCustomerUserId = r151 % TJ.FLAG_FORCESSE3;
        int r152 = r151 % 2;
        byte r153 = r145[186(0xba, float:2.6E-43)];     // Catch: Throwable -> L658
        byte r154 = r145[393(0x189, float:5.51E-43)];     // Catch: Throwable -> L658
        Class<?> r155 = Class.forName($$c(r153, (short) ((r154 & 1) + (r154 | 1)), r145[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L658
        byte r156 = r145[131(0x83, float:1.84E-43)];     // Catch: Throwable -> L658
        r155.getMethod($$c(r156, (short) ((r156 ^ 600) | (r156 & 600)), (byte) (-r145[908(0x38c, float:1.272E-42)])), null).invoke(r149, null);     // Catch: Throwable -> L658
        int r157 = waitForCustomerUserId + 45;
        setCustomerUserId = r157 % TJ.FLAG_FORCESSE3;
        int r158 = r157 % 2;
        Class<?> r159 = Class.forName($$c(r145[21], r94, r145[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L653
        r94 = r145[26];     // Catch: Throwable -> L653
        r159.getMethod($$c(r145[361(0x169, float:5.06E-43)], (short) 333, r94), null).invoke(r99, null);     // Catch: Throwable -> L653
    L847:
        r94 = 2;
        Method r160 = Class.forName($$c((byte) (-r145[5]), (short) 721, r145[7])).getDeclaredMethod($$c(r145[380(0x17c, float:5.32E-43)], (short) 474, r145[833(0x341, float:1.167E-42)]), new Class[]{String.class, String.class, Integer.TYPE});     // Catch: Throwable -> L651
        Object[] r161 = new Object[3];     // Catch: Throwable -> L651
        Class<?> r162 = Class.forName($$c(r145[44], r110, r145[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L646
        short r163 = (short) 281;     // Catch: Throwable -> L646
        r94 = $$c(r145[419(0x1a3, float:5.87E-43)], r163, (byte) r148);     // Catch: Throwable -> L646
    L511:
        r161[0] = r162.getMethod(r94, null).invoke(r97, null);     // Catch: Throwable -> L651
        int r164 = (waitForCustomerUserId + 124) - 1;
        setCustomerUserId = r164 % TJ.FLAG_FORCESSE3;
        int r165 = r164 % 2;
        r94 = r416;
        r161[1] = Class.forName($$c(r145[44], r110, r145[149(0x95, float:2.09E-43)])).getMethod($$c(r145[419(0x1a3, float:5.87E-43)], r163, (byte) r148), null).invoke(r94, null);     // Catch: Throwable -> L635
        r161[2] = 0;     // Catch: Throwable -> L635
        Object r166 = r160.invoke(null, r161);     // Catch: Throwable -> L635
        int r167 = setCustomerUserId + 97;
        waitForCustomerUserId = r167 % TJ.FLAG_FORCESSE3;
        int r168 = r167 % 2;
        short r169 = (short) 388;     // Catch: Throwable -> L628
        ((Boolean) Class.forName($$c(r145[44], r110, r145[149(0x95, float:2.09E-43)])).getMethod($$c(r145[49], r169, r145[7]), null).invoke(r97, null)).booleanValue();     // Catch: Throwable -> L628
    L938:
        ((Boolean) Class.forName($$c(r145[44], r110, r145[149(0x95, float:2.09E-43)])).getMethod($$c(r145[49], r169, r145[7]), null).invoke(r94, null)).booleanValue();     // Catch: Throwable -> L622
    L523:
        if (setImeiData == null) goto L525;
    L533:
        Object r170 = r166;
    L534:
        if (r210 == false) goto L536;
        char r171 = '!';
    L538:
        if (r171 == '[') goto L924;
        byte[] r172 = getOutOfStore;     // Catch: Throwable -> L455
        Class<?> r173 = Class.forName($$c((byte) (-r172[5]), (short) 721, r172[7]));     // Catch: Throwable -> L455
        Method r174 = r173.getDeclaredMethod($$c(r172[257(0x101, float:3.6E-43)], r172[112(0x70, float:1.57E-43)], r172[833(0x341, float:1.167E-42)]), new Class[]{String.class, Class.forName($$c((byte) (-r172[5]), (short) 595, r172[149(0x95, float:2.09E-43)]))});     // Catch: Throwable -> L455
        Object[] r175 = new Object[2];     // Catch: Throwable -> L455
        r175[0] = r414;     // Catch: Throwable -> L455
    L542:
        r175[1] = Class.class.getMethod($$c(r172[504(0x1f8, float:7.06E-43)], (short) 411, (byte) setPhoneNumber), null).invoke(AFb1oSDK.class, null);     // Catch: Throwable -> L455
        Object r176 = r174.invoke(r170, r175);     // Catch: Throwable -> L455
        if (r176 == null) goto L545;
        char r177 = 23;
    L547:
        if (r177 == 'U') goto L549;
        r173.getDeclaredMethod($$c(r172[361(0x169, float:5.06E-43)], (short) 333, r172[26]), new Class[0]).invoke(r170, new Object[0]);     // Catch: Throwable -> L455
    L549:
        Object r178 = r176;
    L563:
        if (r178 == null) goto L565;
        char r179 = 17;
    L567:
        if (r179 == 21) goto L602;
        r79 = (Class) r178;     // Catch: Throwable -> L600
        byte[] r180 = getOutOfStore;     // Catch: Throwable -> L600
        byte r181 = r180[66];     // Catch: Throwable -> L600
        r119 = $$c(r181, (short) ((r181 ^ 572) | (r181 & 572)), r180[26]);     // Catch: Throwable -> L600
        Constructor r182 = r79.getDeclaredConstructor(new Class[]{Object.class, Boolean.TYPE});     // Catch: Throwable -> L600
        r182.setAccessible(true);     // Catch: Throwable -> L600
        Object[] r183 = new Object[2];     // Catch: Throwable -> L600
        r183[0] = r170;     // Catch: Throwable -> L600
        if (r210 == true) goto L571;
        boolean r184 = true;
    L572:
        r183[1] = Boolean.valueOf(r184);     // Catch: Throwable -> L600
        setOaidData = r182.newInstance(r183);     // Catch: Throwable -> L600
        byte[] r185 = new byte[5025];     // Catch: Throwable -> L600
        short r186 = (short) 496;     // Catch: Throwable -> L595
        Object r187 = Class.forName($$c(r180[600(0x258, float:8.41E-43)], r186, r180[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r180[15], r180[71], r180[149(0x95, float:2.09E-43)]))}).newInstance(new Object[]{AFb1oSDK.class.getResourceAsStream($$c(r180[12], (short) 1012, r180[29]))});     // Catch: Throwable -> L595
    L914:
        Class.forName($$c(r180[600(0x258, float:8.41E-43)], r186, r180[149(0x95, float:2.09E-43)])).getMethod($$c(r180[257(0x101, float:3.6E-43)], (short) 762, (byte) (-r180[391(0x187, float:5.48E-43)])), new Class[]{byte[].class}).invoke(r187, new Object[]{r185});     // Catch: Throwable -> L590
    L891:
        Class.forName($$c(r180[600(0x258, float:8.41E-43)], r186, r180[149(0x95, float:2.09E-43)])).getMethod($$c(r180[361(0x169, float:5.06E-43)], (short) 333, r180[26]), null).invoke(r187, null);     // Catch: Throwable -> L582
        r69 = r185;
        r46 = r410;
        r78 = 4990;
        r77 = Math.abs(r415);     // Catch: Throwable -> L633
        r80 = r322;
        r322 = r322;
    L582:
        th = th;
    L586:
        Throwable r188 = th;
        Throwable r189 = r188.getCause();     // Catch: Throwable -> L633
        if (r189 == null) goto L589;
        throw r189;     // Catch: Throwable -> L633
    L589:
        throw r188;     // Catch: Throwable -> L633
    L584:
        th = th;
    L590:
        th = move-exception;
        Throwable r190 = th.getCause();     // Catch: Throwable -> L633
        if (r190 == null) goto L594;
        throw r190;     // Catch: Throwable -> L633
    L594:
        throw th;     // Catch: Throwable -> L633
    L595:
        th = move-exception;
        Throwable r191 = th.getCause();     // Catch: Throwable -> L633
        if (r191 == null) goto L599;
        throw r191;     // Catch: Throwable -> L633
    L599:
        throw th;     // Catch: Throwable -> L633
    L571:
        r184 = false;
    L600:
        th = th;
    L634:
        r56 = th;
        r319 = r321;
        r320 = r322;
        goto L767
    L602:
        Constructor r192 = r413.getDeclaredConstructor(new Class[]{Object.class, Boolean.TYPE});     // Catch: Throwable -> L633
        r192.setAccessible(true);     // Catch: Throwable -> L633
        Object[] r193 = new Object[2];     // Catch: Throwable -> L633
        r193[0] = r170;     // Catch: Throwable -> L633
        if (r210 == true) goto L605;
        char r194 = 'N';
    L607:
        if (r194 == ',') goto L609;
        boolean r195 = true;
    L610:
        r193[1] = Boolean.valueOf(r195);     // Catch: Throwable -> L633
        setOaidData = r192.newInstance(r193);     // Catch: Throwable -> L633
        int r196 = waitForCustomerUserId;
        int r197 = ((r196 | 91) << 1) - (r196 ^ 91);
        setCustomerUserId = r197 % TJ.FLAG_FORCESSE3;
        if ((r197 % 2) == 0) goto L614;
        char r198 = '3';
    L616:
        if (r198 == '3') goto L618;
        r323 = true;
        goto L797
    L618:
        r323 = false;
        goto L797
    L614:
        r198 = 7;
        goto L616
    L609:
        r195 = false;
        goto L610
    L605:
        r194 = ',';
        goto L607
    L565:
        r179 = 21;
        goto L567
    L545:
        r177 = 'U';
    L550:
        th = move-exception;
        Throwable r199 = th.getCause();     // Catch: Throwable -> L455
        if (r199 == null) goto L554;
        throw r199;     // Catch: Throwable -> L455
    L554:
        throw th;     // Catch: Throwable -> L455
    L455:
        th = move-exception;
        r56 = th;
        r319 = r321;
        r320 = r322;
        goto L767
    L924:
        byte[] r200 = getOutOfStore;     // Catch: Throwable -> L619
        r178 = Class.forName($$c((byte) (-r200[5]), (short) 595, r200[149(0x95, float:2.09E-43)])).getDeclaredMethod($$c(r200[257(0x101, float:3.6E-43)], r200[112(0x70, float:1.57E-43)], r200[833(0x341, float:1.167E-42)]), new Class[]{String.class}).invoke(r170, new Object[]{r414});     // Catch: Throwable -> L455 InvocationTargetException -> L558
    L558:
        e = move-exception;
    L562:
        r178 = null;
        goto L563
    L561:
        throw ((Exception) e.getCause());     // Catch: Throwable -> L455 ClassNotFoundException -> L562
    L619:
        th = th;
        goto L634
    L536:
        r171 = '[';
        goto L538
    L525:
        int r201 = waitForCustomerUserId;
        int r202 = ((r201 | 107) << 1) - (r201 ^ 107);
        setCustomerUserId = r202 % TJ.FLAG_FORCESSE3;
        int r203 = r202 % 2;
        setImeiData = Class.class.getMethod($$c(r145[504(0x1f8, float:7.06E-43)], (short) 411, (byte) r148), null).invoke(AFb1oSDK.class, null);     // Catch: Throwable -> L455
        goto L533
    L528:
        th = move-exception;
        Throwable r204 = th.getCause();     // Catch: Throwable -> L455
        if (r204 == null) goto L532;
        throw r204;     // Catch: Throwable -> L455
    L532:
        throw th;     // Catch: Throwable -> L455
    L622:
        th = move-exception;
        Throwable r205 = th.getCause();     // Catch: Throwable -> L633
        if (r205 == null) goto L627;
        throw r205;     // Catch: Throwable -> L633
    L627:
        throw th;     // Catch: Throwable -> L633
    L628:
        th = move-exception;
        Throwable r206 = th.getCause();     // Catch: Throwable -> L633
        if (r206 == null) goto L632;
        throw r206;     // Catch: Throwable -> L633
    L632:
        throw th;     // Catch: Throwable -> L633
    L633:
        th = th;
    L635:
        th = th;
    L678:
        r108 = th;
        r109 = r94;
    L637:
        th = th;
    L641:
        Throwable r207 = th;
        Throwable r208 = r207.getCause();     // Catch: Throwable -> L677
        if (r208 == null) goto L645;
        throw r208;     // Catch: Throwable -> L677
    L645:
        throw r207;     // Catch: Throwable -> L677
    L639:
        th = th;
    L646:
        th = move-exception;
        Throwable r209 = th.getCause();     // Catch: Throwable -> L677
        if (r209 == null) goto L650;
        throw r209;     // Catch: Throwable -> L677
    L650:
        throw th;     // Catch: Throwable -> L677
    L651:
        th = th;
        r94 = r416;
    L653:
        th = move-exception;
        Throwable r213 = th.getCause();     // Catch: Throwable -> L677
        if (r213 == null) goto L657;
        throw r213;     // Catch: Throwable -> L677
    L657:
        throw th;     // Catch: Throwable -> L677
    L658:
        th = move-exception;
        Throwable r214 = th.getCause();     // Catch: Throwable -> L677
        if (r214 == null) goto L662;
        throw r214;     // Catch: Throwable -> L677
    L662:
        throw th;     // Catch: Throwable -> L677
    L663:
        th = move-exception;
        Throwable r215 = th.getCause();     // Catch: Throwable -> L677
        if (r215 == null) goto L667;
        throw r215;     // Catch: Throwable -> L677
    L667:
        throw th;     // Catch: Throwable -> L677
    L478:
        r105 = true;
    L490:
        th = th;
    L494:
        Throwable r216 = th;
        Throwable r217 = r216.getCause();     // Catch: Throwable -> L498
        if (r217 == null) goto L497;
        throw r217;     // Catch: Throwable -> L498
    L497:
        throw r216;     // Catch: Throwable -> L498
    L492:
        th = th;
        goto L494
    L500:
        r416 = r98;
    L668:
        th = th;
        r94 = r98;
        goto L678
    L671:
        th = move-exception;
        r94 = r98;
        Throwable r218 = th.getCause();     // Catch: Throwable -> L677 Exception -> L679
        if (r218 == null) goto L676;
        throw r218;     // Catch: Throwable -> L677 Exception -> L679
    L676:
        throw th;     // Catch: Throwable -> L677 Exception -> L679
    L679:
        e = move-exception;
        StringBuilder r219 = new StringBuilder();     // Catch: Throwable -> L677
        byte[] r220 = getOutOfStore;     // Catch: Throwable -> L677
        r219.append($$c(r220[361(0x169, float:5.06E-43)], (short) 603, r220[838(0x346, float:1.174E-42)]));     // Catch: Throwable -> L677
        r219.append(r97);     // Catch: Throwable -> L677
        byte r221 = r220[117(0x75, float:1.64E-43)];     // Catch: Throwable -> L677
        r219.append($$c((byte) ((r221 & (-1)) + (r221 | (-1))), (short) 721, r220[71]));     // Catch: Throwable -> L677
    L685:
        th = move-exception;
        Throwable r222 = th.getCause();     // Catch: Throwable -> L677
        if (r222 == null) goto L690;
        throw r222;     // Catch: Throwable -> L677
    L690:
        throw th;     // Catch: Throwable -> L677
    L684:
        throw ((Throwable) Class.forName($$c(r220[15], (short) 212, r220[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r219.toString(), e}));     // Catch: Throwable -> L685
    L677:
        th = th;
        goto L678
    L464:
        r98 = r324;
        goto L944
    L461:
        r97 = r411;
    L724:
        th = th;
        r317 = r321;
        r318 = r322;
        goto L766
    L946:
        ZipInputStream r223 = new ZipInputStream(r88);     // Catch: Throwable -> L455
        ZipEntry r224 = r223.getNextEntry();     // Catch: Throwable -> L455
        Object[] r225 = {r223};     // Catch: Throwable -> L450
        byte r226 = r81[181(0xb5, float:2.54E-43)];     // Catch: Throwable -> L450
        Object r227 = Class.forName($$c(r226, (short) ((r226 ^ 978) | (r226 & 978)), r81[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r81[15], r81[71], r81[149(0x95, float:2.09E-43)]))}).newInstance(r225);     // Catch: Throwable -> L450
        int r228 = setCustomerUserId;
        int r229 = (r228 & 121) + (r228 | 121);
        waitForCustomerUserId = r229 % TJ.FLAG_FORCESSE3;
        int r230 = r229 % 2;
        short r231 = (short) 468;     // Catch: Throwable -> L445
        Object r232 = Class.forName($$c(r81[170(0xaa, float:2.38E-43)], r231, r81[149(0x95, float:2.09E-43)])).getDeclaredConstructor(null).newInstance(null);     // Catch: Throwable -> L445
    L350:
        byte[] r233 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L455
        int r234 = 0;
    L352:
        int r1100 = waitForCustomerUserId + 117;
        setCustomerUserId = r1100 % TJ.FLAG_FORCESSE3;
        int r1101 = r1100 % 2;
        byte[] r1102 = getOutOfStore;     // Catch: Throwable -> L440
        byte r1103 = r1102[181(0xb5, float:2.54E-43)];     // Catch: Throwable -> L440
        r415 = r77;
        r414 = r119;
        int r235 = ((Integer) Class.forName($$c(r1103, (short) ((r1103 ^ 978) | (r1103 & 978)), r1102[149(0x95, float:2.09E-43)])).getMethod($$c(r1102[131(0x83, float:1.84E-43)], (short) 724, (byte) (-r1102[391(0x187, float:5.48E-43)])), new Class[]{byte[].class}).invoke(r227, new Object[]{r233})).intValue();     // Catch: Throwable -> L440
        if (r235 <= 0) goto L356;
        boolean r1104 = false;
    L358:
        if (r1104 == true) goto L874;
        if (r234 >= r224.getSize()) goto L364;
        boolean r1105 = true;
    L366:
        if (r1105 != true) goto L874;
        int r1106 = setCustomerUserId;
        int r1107 = (r1106 & 123) + (r1106 | 123);
        waitForCustomerUserId = r1107 % TJ.FLAG_FORCESSE3;
        int r1108 = r1107 % 2;
        Object[] r1109 = {r233, 0, Integer.valueOf(r235)};     // Catch: Throwable -> L371
        Class<?> r1110 = Class.forName($$c(r1102[170(0xaa, float:2.38E-43)], r231, r1102[149(0x95, float:2.09E-43)]));     // Catch: Throwable -> L371
        String r1111 = $$c(r1102[361(0x169, float:5.06E-43)], (short) 738, (byte) 78);     // Catch: Throwable -> L371
        Class<?> r1112 = Integer.TYPE;     // Catch: Throwable -> L371
        r1110.getMethod(r1111, new Class[]{byte[].class, r1112, r1112}).invoke(r232, r1109);     // Catch: Throwable -> L371
        r234 = ((r234 | r235) << 1) - (r235 ^ r234);
        r77 = r415;
        r119 = r414;
        goto L352
    L371:
        th = move-exception;
        Throwable r236 = th.getCause();     // Catch: Throwable -> L455
        if (r236 == null) goto L376;
        throw r236;     // Catch: Throwable -> L455
    L376:
        throw th;     // Catch: Throwable -> L455
    L364:
        r1105 = false;
    L874:
        Object r237 = Class.forName($$c(r1102[170(0xaa, float:2.38E-43)], r231, r1102[149(0x95, float:2.09E-43)])).getMethod($$c(r1102[468(0x1d4, float:6.56E-43)], (short) (-r1102[27]), (byte) (-r1102[472(0x1d8, float:6.61E-43)])), null).invoke(r232, null);     // Catch: Throwable -> L435
    L988:
        byte r238 = r1102[181(0xb5, float:2.54E-43)];     // Catch: Throwable -> L382
        Class.forName($$c(r238, (short) (r238 | 978), r1102[149(0x95, float:2.09E-43)])).getMethod($$c(r1102[361(0x169, float:5.06E-43)], (short) 333, r1102[26]), null).invoke(r227, null);     // Catch: Throwable -> L382
    L868:
        byte[] r239 = getOutOfStore;     // Catch: Throwable -> L390
        Class.forName($$c(r239[170(0xaa, float:2.38E-43)], r231, r239[149(0x95, float:2.09E-43)])).getMethod($$c(r239[361(0x169, float:5.06E-43)], (short) 333, r239[26]), null).invoke(r232, null);     // Catch: Throwable -> L390
    L864:
        byte[] r240 = getOutOfStore;     // Catch: Throwable -> L430
        Object r241 = Class.class.getMethod($$c(r240[504(0x1f8, float:7.06E-43)], (short) 411, (byte) setPhoneNumber), null).invoke(AFb1oSDK.class, null);     // Catch: Throwable -> L430
        byte r242 = r240[71];     // Catch: Throwable -> L455
        short r1113 = (short) 897;     // Catch: Throwable -> L455
        Constructor<?> r243 = Class.forName($$c(r242, (short) ((r242 ^ 797) | (r242 & 797)), r240[7])).getDeclaredConstructor(new Class[]{Class.forName($$c(r240[15], r1113, r240[149(0x95, float:2.09E-43)])), Class.forName($$c((byte) (-r240[5]), (short) 595, r240[149(0x95, float:2.09E-43)]))});     // Catch: Throwable -> L455
        Object[] r244 = new Object[2];     // Catch: Throwable -> L455
        r244[0] = Class.forName($$c(r240[15], r1113, r240[149(0x95, float:2.09E-43)])).getMethod($$c(r240[131(0x83, float:1.84E-43)], (short) (-r240[277(0x115, float:3.88E-43)]), (byte) 78), new Class[]{byte[].class}).invoke(null, new Object[]{r237});     // Catch: Throwable -> L455
        r244[1] = r241;     // Catch: Throwable -> L455
        r170 = r243.newInstance(r244);     // Catch: Throwable -> L455
        byte r245 = r240[62];     // Catch: Exception -> L414 Throwable -> L455
        Class<?> r246 = Class.forName($$c(r245, (short) ((r245 ^ 688) | (r245 & 688)), r240[7]));     // Catch: Exception -> L414 Throwable -> L455
        byte r1114 = r240[408(0x198, float:5.72E-43)];     // Catch: Exception -> L414 Throwable -> L455
        Field r247 = r246.getDeclaredField($$c(r240[838(0x346, float:1.174E-42)], (short) 173, (byte) (((r1114 | (-1)) << 1) - (r1114 ^ (-1)))));     // Catch: Exception -> L414 Throwable -> L455
        r247.setAccessible(true);     // Catch: Exception -> L414 Throwable -> L455
        Object r248 = r247.get(r241);     // Catch: Exception -> L414 Throwable -> L455
        Class<?> r249 = r248.getClass();     // Catch: Exception -> L414 Throwable -> L455
        Field r1115 = r249.getDeclaredField($$c(r240[21], r240[114(0x72, float:1.6E-43)], (byte) 69));     // Catch: Exception -> L414 Throwable -> L455
        r1115.setAccessible(true);     // Catch: Exception -> L414 Throwable -> L455
        short r1116 = (short) 357;     // Catch: Exception -> L414 Throwable -> L455
        Field r250 = r249.getDeclaredField($$c(r240[250(0xfa, float:3.5E-43)], r1116, (byte) (r1116 & 223)));     // Catch: Exception -> L414 Throwable -> L455
        r250.setAccessible(true);     // Catch: Exception -> L414 Throwable -> L455
        Object r251 = r1115.get(r248);     // Catch: Exception -> L414 Throwable -> L455
        Object r252 = r250.get(r248);     // Catch: Exception -> L414 Throwable -> L455
        Object r253 = r247.get(r170);     // Catch: Exception -> L414 Throwable -> L455
        ArrayList r1117 = new ArrayList((List) r251);     // Catch: Exception -> L414 Throwable -> L455
        Class<?> r254 = r252.getClass().getComponentType();     // Catch: Exception -> L414 Throwable -> L455
        int r1118 = Array.getLength(r252);     // Catch: Exception -> L414 Throwable -> L455
        Object r255 = Array.newInstance(r254, r1118);     // Catch: Exception -> L414 Throwable -> L455
        int r1119 = 0;
    L403:
        if (r1119 >= r1118) goto L405;
        char r1120 = '\b';
    L407:
        if (r1120 == '_') goto L409;
        Array.set(r255, r1119, Array.get(r252, r1119));     // Catch: Exception -> L414 Throwable -> L455
        int r256 = (r1119 ^ 48) + ((r1119 & 48) << 1);     // Catch: Exception -> L414 Throwable -> L455
        r1119 = (r256 ^ (-47)) + ((r256 & (-47)) << 1);     // Catch: Exception -> L414 Throwable -> L455
        goto L403
    L409:
        r1115.set(r253, r1117);     // Catch: Exception -> L414 Throwable -> L455
        r250.set(r253, r255);     // Catch: Exception -> L414 Throwable -> L455
        if (setImeiData != null) goto L534;
        setImeiData = r170;     // Catch: Throwable -> L455
        goto L534
    L405:
        r1120 = '_';
        goto L407
    L414:
        e = move-exception;
        StringBuilder r257 = new StringBuilder();     // Catch: Throwable -> L455
        byte[] r258 = getOutOfStore;     // Catch: Throwable -> L455
        r257.append($$c(r258[361(0x169, float:5.06E-43)], (short) 599, r258[838(0x346, float:1.174E-42)]));     // Catch: Throwable -> L455
        r257.append(r241);     // Catch: Throwable -> L455
        byte r259 = r258[117(0x75, float:1.64E-43)];     // Catch: Throwable -> L455
        r257.append($$c((byte) ((r259 & (-1)) + (r259 | (-1))), (short) 721, r258[71]));     // Catch: Throwable -> L455
    L419:
        th = move-exception;
        Throwable r260 = th.getCause();     // Catch: Throwable -> L455
        if (r260 == null) goto L424;
        throw r260;     // Catch: Throwable -> L455
    L424:
        throw th;     // Catch: Throwable -> L455
    L418:
        throw ((Throwable) Class.forName($$c(r258[15], (short) 212, r258[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r257.toString(), e}));     // Catch: Throwable -> L419
    L425:
        th = move-exception;
        Throwable r261 = th.getCause();     // Catch: Throwable -> L455
        if (r261 == null) goto L429;
        throw r261;     // Catch: Throwable -> L455
    L429:
        throw th;     // Catch: Throwable -> L455
    L430:
        th = move-exception;
        Throwable r262 = th.getCause();     // Catch: Throwable -> L455
        if (r262 == null) goto L434;
        throw r262;     // Catch: Throwable -> L455
    L434:
        throw th;     // Catch: Throwable -> L455
    L390:
        th = move-exception;
        Throwable r263 = th.getCause();     // Catch: IOException -> L823 Throwable -> L455
        if (r263 == null) goto L395;
        throw r263;     // Catch: IOException -> L823 Throwable -> L455
    L395:
        throw th;     // Catch: IOException -> L823 Throwable -> L455
    L382:
        th = move-exception;
        Throwable r264 = th.getCause();     // Catch: IOException -> L822 Throwable -> L455
        if (r264 == null) goto L387;
        throw r264;     // Catch: IOException -> L822 Throwable -> L455
    L387:
        throw th;     // Catch: IOException -> L822 Throwable -> L455
    L435:
        th = move-exception;
        Throwable r265 = th.getCause();     // Catch: Throwable -> L455
        if (r265 == null) goto L439;
        throw r265;     // Catch: Throwable -> L455
    L439:
        throw th;     // Catch: Throwable -> L455
    L356:
        r1104 = true;
        goto L358
    L440:
        th = move-exception;
        Throwable r266 = th.getCause();     // Catch: Throwable -> L455
        if (r266 == null) goto L444;
        throw r266;     // Catch: Throwable -> L455
    L444:
        throw th;     // Catch: Throwable -> L455
    L445:
        th = move-exception;
        Throwable r267 = th.getCause();     // Catch: Throwable -> L455
        if (r267 == null) goto L449;
        throw r267;     // Catch: Throwable -> L455
    L449:
        throw th;     // Catch: Throwable -> L455
    L450:
        th = move-exception;
        Throwable r268 = th.getCause();     // Catch: Throwable -> L455
        if (r268 == null) goto L454;
        throw r268;     // Catch: Throwable -> L455
    L454:
        throw th;     // Catch: Throwable -> L455
    L342:
        r95 = false;
        goto L344
    L726:
        th = move-exception;
        Throwable r269 = th.getCause();     // Catch: Throwable -> L743
        if (r269 == null) goto L730;
        throw r269;     // Catch: Throwable -> L743
    L730:
        throw th;     // Catch: Throwable -> L743
    L731:
        th = move-exception;
        Throwable r270 = th.getCause();     // Catch: Throwable -> L743
        if (r270 == null) goto L735;
        throw r270;     // Catch: Throwable -> L743
    L735:
        throw th;     // Catch: Throwable -> L743
    L736:
        th = th;
        r313 = r321;
        r316 = r322;
        goto L765
    L300:
        int r1121 = setCustomerUserId;
        ?? r326 = (r1121 | 61) << 1;
        int r1122 = r326 - (r1121 ^ 61);
        waitForCustomerUserId = r1122 % TJ.FLAG_FORCESSE3;
        int r1123 = r1122 % 2;
        int r271 = (-682682722) - ((Integer) Class.forName($$c(r81[186(0xba, float:2.6E-43)], (short) 194, (byte) (-r81[27]))).getMethod($$c(r81[380(0x17c, float:5.32E-43)], (short) 744, r81[17]), new Class[]{CharSequence.class, CharSequence.class, r127, r127}).invoke(null, new Object[]{"", "", 0, 0})).intValue();
        byte[] r1124 = {-11, 38, -114, -75, 47, 122, 119, -81};     // Catch: Throwable -> L330
        Object[] r272 = {0, Float.valueOf(0.0f), Float.valueOf(0.0f)};     // Catch: Throwable -> L316
        r326 = r80;
        Class<?> r273 = Class.forName($$c(r81[600(0x258, float:8.41E-43)], (short) 115, (byte) (-r81[27])));     // Catch: Throwable -> L314
        r410 = r46;
        String r274 = $$c(r81[411(0x19b, float:5.76E-43)], (short) 135, r81[26]);     // Catch: Throwable -> L312
        Class<?> r1125 = Float.TYPE;     // Catch: Throwable -> L312
        int r275 = -(-(((Float) r273.getMethod(r274, new Class[]{r127, r1125, r1125}).invoke(null, r272)).floatValue() > 0.0f ? 1 : (((Float) r273.getMethod(r274, new Class[]{r127, r1125, r1125}).invoke(null, r272)).floatValue() == 0.0f ? 0 : -1)));
        int r418 = (r275 & 2) + (r275 | 2);
        long r276 = setAndroidIdData;     // Catch: Throwable -> L328
        int r277 = (int) (r276 >>> 32);     // Catch: Throwable -> L328
        int r278 = (int) r276;     // Catch: Throwable -> L328
        r88 = new AFf1aSDK(r412, new int[]{((~r271) & r277) | ((~r277) & r271), (r278 | r271) & (~(r278 & r271))}, r1124, setCustomerIdAndLogSession, false, r418);     // Catch: Throwable -> L328
        r413 = r79;
        r89 = 16;
        r322 = r326;
    L312:
        th = th;
    L319:
        Throwable r279 = th;
        Throwable r280 = r279.getCause();     // Catch: Throwable -> L328
        if (r280 == null) goto L322;
        throw r280;     // Catch: Throwable -> L328
    L322:
        throw r279;     // Catch: Throwable -> L328
    L314:
        th = th;
    L316:
        th = th;
    L330:
        th = th;
        r326 = r80;
        r410 = r46;
    L332:
        r56 = th;
        r319 = r321;
        r320 = r326;
        goto L767
    L323:
        th = move-exception;
        Throwable r281 = th.getCause();     // Catch: Throwable -> L328
        if (r281 == null) goto L327;
        throw r281;     // Catch: Throwable -> L328
    L327:
        throw th;     // Catch: Throwable -> L328
    L328:
        th = th;
        goto L332
    L738:
        th = move-exception;
        Throwable r282 = th.getCause();     // Catch: Throwable -> L743
        if (r282 == null) goto L742;
        throw r282;     // Catch: Throwable -> L743
    L742:
        throw th;     // Catch: Throwable -> L743
    L745:
        th = move-exception;
        Throwable r283 = th.getCause();     // Catch: Throwable -> L743
        if (r283 == null) goto L749;
        throw r283;     // Catch: Throwable -> L743
    L749:
        throw th;     // Catch: Throwable -> L743
    L750:
        th = move-exception;
        Throwable r284 = th.getCause();     // Catch: Throwable -> L743
        if (r284 == null) goto L754;
        throw r284;     // Catch: Throwable -> L743
    L754:
        throw th;     // Catch: Throwable -> L743
    L755:
        th = move-exception;
        Throwable r285 = th.getCause();     // Catch: Throwable -> L743
        if (r285 == null) goto L759;
        throw r285;     // Catch: Throwable -> L743
    L759:
        throw th;     // Catch: Throwable -> L743
    L743:
        th = th;
        r317 = r321;
        r318 = r322;
        goto L766
    L984:
        Random r286 = new Random();     // Catch: Throwable -> L280
        byte[] r287 = getOutOfStore;     // Catch: Throwable -> L274
        r312 = r31;
        long r327 = ((Long) Class.forName($$c(r287[389(0x185, float:5.45E-43)], (short) 961, r287[149(0x95, float:2.09E-43)])).getMethod($$c(r287[411(0x19b, float:5.76E-43)], (short) 93, r287[26]), null).invoke(null, null)).longValue();     // Catch: Throwable -> L272
        Object[] r288 = r49;
        r286.setSeed(r327 ^ (-1588714718));     // Catch: Throwable -> L270
        Object r289 = null;
        Object r290 = null;
        Object r1126 = null;
        r118 = null;
        r288 = r288;
        Object r1127 = r114;
        ?? r328 = r322;
    L164:
        if (r289 != null) goto L269;
        if (r290 != null) goto L167;
        char r1128 = 'D';
        char r291 = 3;
    L168:
        if (r1128 == r291) goto L170;
        int r292 = 6;
    L175:
        Object[] r329 = r288;
        StringBuilder r1129 = new StringBuilder(((r292 | 1) << 1) - (r292 ^ 1));     // Catch: Throwable -> L267
        r1129.append('.');     // Catch: Throwable -> L267
        int r293 = 0;
    L179:
        if (r293 >= r292) goto L196;
        int r330 = setCustomerUserId;
        int r331 = r292;
        int r294 = ((r330 | 115) << 1) - (r330 ^ 115);
        r314 = r47;
        int r295 = r294 % TJ.FLAG_FORCESSE3;
        waitForCustomerUserId = r295;
        int r296 = r294 % 2;
        if (r211 == false) goto L183;
        char r297 = 23;
    L184:
        r315 = r111;
        if (r297 != 23) goto L979;
        int r298 = ((r295 | 123) << 1) - (r295 ^ 123);
        setCustomerUserId = r298 % TJ.FLAG_FORCESSE3;
        int r299 = r298 % 2;
        int r300 = r286.nextInt(26);     // Catch: Throwable -> L760
        if (r286.nextBoolean() == false) goto L193;
        int r301 = (r300 ^ 65) + ((r300 & 65) << 1);     // Catch: Throwable -> L760
    L194:
        r1129.append((char) r301);     // Catch: Throwable -> L760
    L195:
        r293 = r293 + 1;     // Catch: Throwable -> L760
        r47 = r314;
        r111 = r315;
        r292 = r331;
        goto L179
    L193:
        r301 = (96 - (~r300)) - 1;     // Catch: Throwable -> L760
        goto L194
    L979:
        int r302 = -(-r286.nextInt(12));
        r1129.append((char) ((r302 & Segment.SIZE) + (r302 | Segment.SIZE)));     // Catch: Throwable -> L760
    L760:
        th = th;
    L283:
        r316 = r48;
        r410 = r46;
        r313 = r329;
        goto L765
    L183:
        r297 = '&';
        goto L184
    L196:
        r314 = r47;
        r315 = r111;
        String r303 = r1129.toString();     // Catch: Throwable -> L760
        if (r290 == null) goto L878;
        if (r1126 == null) goto L827;
        if (r118 != null) goto L220;
        boolean r304 = false;
    L222:
        if (r304 == true) goto L232;
        int r305 = setCustomerUserId;
        int r1130 = (r305 ^ 117) + ((r305 & 117) << 1);
        waitForCustomerUserId = r1130 % TJ.FLAG_FORCESSE3;
        int r1131 = r1130 % 2;
        Object[] r306 = {r1127, r303};     // Catch: Throwable -> L226
        byte[] r307 = getOutOfStore;     // Catch: Throwable -> L226
        r118 = Class.forName($$c(r307[44], r110, r307[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r307[44], r110, r307[149(0x95, float:2.09E-43)])), String.class}).newInstance(r306);     // Catch: Throwable -> L226
    L201:
        r289 = r289;
    L238:
        r47 = r314;
        r111 = r315;
        r288 = r329;
        r286 = r286;
        r1127 = r1127;
        r328 = r1127;
        goto L164
    L226:
        th = move-exception;
        Throwable r308 = th.getCause();     // Catch: Throwable -> L760
        if (r308 == null) goto L231;
        throw r308;     // Catch: Throwable -> L760
    L231:
        throw th;     // Catch: Throwable -> L760
    L232:
        int r309 = (setCustomerUserId + 120) - 1;
        waitForCustomerUserId = r309 % TJ.FLAG_FORCESSE3;
        int r332 = r309 % 2;
        Object[] r333 = {r1127, r303};     // Catch: Throwable -> L262
        byte[] r334 = getOutOfStore;     // Catch: Throwable -> L262
        r286 = r286;
        Object r335 = r290;
        Object r336 = Class.forName($$c(r334[44], r110, r334[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r334[44], r110, r334[149(0x95, float:2.09E-43)])), String.class}).newInstance(r333);     // Catch: Throwable -> L262
        short r337 = (short) 242;     // Catch: Throwable -> L245
        Object r419 = r1126;
        Class.forName($$c(r334[21], r337, r334[149(0x95, float:2.09E-43)])).getMethod($$c(r334[361(0x169, float:5.06E-43)], (short) 333, r334[26]), null).invoke(Class.forName($$c(r334[21], r337, r334[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r334[44], r110, r334[149(0x95, float:2.09E-43)]))}).newInstance(new Object[]{r336}), null);     // Catch: Throwable -> L239
        r289 = r336;
        r290 = r335;
        r1126 = r419;
        goto L238
    L239:
        th = move-exception;
        Throwable r338 = th.getCause();     // Catch: Exception -> L250 Throwable -> L760
        if (r338 == null) goto L244;
        throw r338;     // Catch: Exception -> L250 Throwable -> L760
    L244:
        throw th;     // Catch: Exception -> L250 Throwable -> L760
    L245:
        th = move-exception;
        Throwable r339 = th.getCause();     // Catch: Exception -> L250 Throwable -> L760
        if (r339 == null) goto L249;
        throw r339;     // Catch: Exception -> L250 Throwable -> L760
    L249:
        throw th;     // Catch: Exception -> L250 Throwable -> L760
    L250:
        e = move-exception;
        StringBuilder r340 = new StringBuilder();     // Catch: Throwable -> L760
        byte[] r341 = getOutOfStore;     // Catch: Throwable -> L760
        r340.append($$c(r341[361(0x169, float:5.06E-43)], (short) 119, r341[838(0x346, float:1.174E-42)]));     // Catch: Throwable -> L760
        r340.append(r290);     // Catch: Throwable -> L760
        byte r342 = r341[117(0x75, float:1.64E-43)];     // Catch: Throwable -> L760
        r340.append($$c((byte) ((r342 ^ (-1)) + ((r342 & (-1)) << 1)), (short) 721, r341[71]));     // Catch: Throwable -> L760
    L256:
        th = move-exception;
        Throwable r343 = th.getCause();     // Catch: Throwable -> L760
        if (r343 == null) goto L261;
        throw r343;     // Catch: Throwable -> L760
    L261:
        throw th;     // Catch: Throwable -> L760
    L255:
        throw ((Throwable) Class.forName($$c(r341[15], (short) 212, r341[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class, Throwable.class}).newInstance(new Object[]{r340.toString(), e}));     // Catch: Throwable -> L256
    L262:
        th = move-exception;
        Throwable r344 = th.getCause();     // Catch: Throwable -> L760
        if (r344 == null) goto L266;
        throw r344;     // Catch: Throwable -> L760
    L266:
        throw th;     // Catch: Throwable -> L760
    L220:
        r304 = true;
        goto L222
    L827:
        Object[] r345 = {r1127, r303};     // Catch: Throwable -> L212
        byte[] r346 = getOutOfStore;     // Catch: Throwable -> L212
        r1126 = Class.forName($$c(r346[44], r110, r346[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r346[44], r110, r346[149(0x95, float:2.09E-43)])), String.class}).newInstance(r345);     // Catch: Throwable -> L212
        goto L201
    L212:
        th = move-exception;
        Throwable r347 = th.getCause();     // Catch: Throwable -> L760
        if (r347 == null) goto L217;
        throw r347;     // Catch: Throwable -> L760
    L217:
        throw th;     // Catch: Throwable -> L760
    L878:
        Object[] r348 = {r1127, r303};     // Catch: Throwable -> L202
        byte[] r349 = getOutOfStore;     // Catch: Throwable -> L202
        r290 = Class.forName($$c(r349[44], r110, r349[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{Class.forName($$c(r349[44], r110, r349[149(0x95, float:2.09E-43)])), String.class}).newInstance(r348);     // Catch: Throwable -> L202
        goto L201
    L202:
        th = move-exception;
        Throwable r350 = th.getCause();     // Catch: Throwable -> L760
        if (r350 == null) goto L207;
        throw r350;     // Catch: Throwable -> L760
    L207:
        throw th;     // Catch: Throwable -> L760
    L267:
        th = th;
        r329 = r329;
    L282:
        r314 = r47;
        r315 = r111;
        goto L283
    L170:
        if (r1126 != null) goto L172;
        r292 = 5;
        goto L175
    L172:
        if (r118 != null) goto L174;
        r292 = 4;
        goto L175
    L174:
        r292 = 3;
        goto L175
    L167:
        r291 = 3;
        r1128 = 3;
        goto L168
    L269:
        r324 = r289;
        r325 = r290;
        r321 = r288;
        r314 = r47;
        r411 = r1126;
        r315 = r111;
        r322 = r328;
    L270:
        th = th;
        r329 = r288;
    L272:
        th = th;
    L276:
        Throwable r351 = th;
        Throwable r352 = r351.getCause();     // Catch: Throwable -> L760
        if (r352 == null) goto L279;
        throw r352;     // Catch: Throwable -> L760
    L279:
        throw r351;     // Catch: Throwable -> L760
    L274:
        th = th;
    L280:
        th = th;
        r312 = r31;
        r329 = r49;
    L762:
        th = th;
        r4 = r4;
        goto L764
    L795:
        r322 = r48;
        r4 = r4;
        r410 = r46;
        r312 = r31;
        r321 = r49;
        r314 = r47;
        r315 = r111;
        goto L796
    L1021:
        return;
    L798:
        return;
    L799:
        th = move-exception;
        Throwable r353 = th.getCause();     // Catch: Exception -> L819
        if (r353 == null) goto L803;
        throw r353;     // Catch: Exception -> L819
    L803:
        throw th;     // Catch: Exception -> L819
    L52:
        r20 = 29;
        goto L54
    L44:
        r17 = false;
        goto L45
    L38:
        if (r5 != null) goto L40;
        r11 = null;
        goto L42
    L40:
        StringBuilder r354 = new StringBuilder();     // Catch: Exception -> L819
        byte[] r355 = getOutOfStore;     // Catch: Exception -> L819
        r354.append($$c(r355[468(0x1d4, float:6.56E-43)], (short) 398, r355[29]));     // Catch: Exception -> L819
        r354.append(r5);     // Catch: Exception -> L819
        r11 = Class.forName($$c(r355[44], (short) 146, r355[149(0x95, float:2.09E-43)])).getDeclaredConstructor(new Class[]{String.class}).newInstance(new Object[]{r354.toString()});     // Catch: Throwable -> L814
    L814:
        th = move-exception;
        Throwable r356 = th.getCause();     // Catch: Exception -> L819
        if (r356 == null) goto L818;
        throw r356;     // Catch: Exception -> L819
    L818:
        throw th;     // Catch: Exception -> L819
    L934:
        r7 = r6.getClass().getMethod($$c(getOutOfStore[468(0x1d4, float:6.56E-43)], (short) 734, (byte) setPhoneNumber), null).invoke(r6, null);     // Catch: Exception -> L33
    L829:
        Class<?> r1132 = r6.getClass();     // Catch: Exception -> L28
        byte r1133 = getOutOfStore[419(0x1a3, float:5.87E-43)];     // Catch: Exception -> L28
        r13 = r1132.getMethod($$c(r1133, (short) ((r1133 ^ 640) | (r1133 & 640)), (byte) setPhoneNumber), null).invoke(r6, null);     // Catch: Exception -> L28
    L975:
        r11 = r6.getClass().getMethod($$c(getOutOfStore[468(0x1d4, float:6.56E-43)], (short) 754, (byte) setPhoneNumber), null).invoke(r6, null);     // Catch: Exception -> L23
    L916:
        byte[] r357 = getOutOfStore;     // Catch: Exception -> L19
        byte r1134 = r357[186(0xba, float:2.6E-43)];     // Catch: Exception -> L19
        r6 = Class.forName($$c(r1134, (short) ((r1134 ^ 529) | (r1134 & 529)), (byte) (-r357[27]))).getMethod($$c((byte) (-r357[5]), (short) 166, (byte) setPhoneNumber), new Class[0]).invoke(null, null);     // Catch: Exception -> L19
        goto L20
    L12:
        r10 = '4';
    L16:
        r6 = null;
        goto L916
    L7:
        r5 = null;
    L819:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private AFb1oSDK() {
    }

    public static int AFInAppEventType(Object r8) {
        int r0 = waitForCustomerUserId;
        int r1 = (r0 ^ 7) + ((r0 & 7) << 1);
        setCustomerUserId = r1 % TJ.FLAG_FORCESSE3;
        int r2 = r1 % 2;
        Object r3 = setOaidData;
        int r4 = (r0 & 39) + (r0 | 39);
        int r5 = r4 % TJ.FLAG_FORCESSE3;
        setCustomerUserId = r5;
        int r6 = r4 % 2;
        int r7 = r5 + 121;
        waitForCustomerUserId = r7 % TJ.FLAG_FORCESSE3;
        int r9 = r7 % 2;
        Object[] r10 = {r8};     // Catch: Throwable -> L6
        byte[] r11 = getOutOfStore;     // Catch: Throwable -> L6
        byte r12 = r11[66];     // Catch: Throwable -> L6
        Class<?> r13 = Class.forName($$c(r12, (short) (r12 | 876), r11[26]), true, (ClassLoader) setImeiData);     // Catch: Throwable -> L6
        byte r14 = r11[393(0x189, float:5.51E-43)];     // Catch: Throwable -> L6
        int r15 = ((Integer) r13.getMethod($$c(r11[49], (short) 419, (byte) ((r14 ^ 1) + ((r14 & 1) << 1))), new Class[]{Object.class}).invoke(r3, r10)).intValue();     // Catch: Throwable -> L6
        int r16 = waitForCustomerUserId;
        int r17 = (r16 ^ 5) + ((r16 & 5) << 1);
        setCustomerUserId = r17 % TJ.FLAG_FORCESSE3;
        int r18 = r17 % 2;
        return r15;
    L6:
        th = move-exception;
        Throwable r19 = th.getCause();
        if (r19 == null) goto L10;
        throw r19;
    L10:
        throw th;
    }

    static void init$0() {
        int r0 = setCustomerUserId;
        boolean r2 = true;
        int r1 = ((r0 | 119) << 1) - (r0 ^ 119);
        waitForCustomerUserId = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) == 0) goto L7;
        r2 = false;
    L7:
        if (r2 == false) goto L9;
        byte[] r3 = new byte[1034];
        System.arraycopy("|¡\u0091\u00adÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:È4\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.Á\u0017\fö$ý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøá.Á\u0017\fö$ýð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øôø\u0007üê&æ\u0002\u0006ò\fÿî.ßûø\u0000\u001eØô\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØôøúØ*Îý(Ì\u000eô÷\u001dØ\u0006\b÷\b\b\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õ\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.¿\u0019\fö$µð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úö\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rï\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿøøãé\u0003ü\u0002ú\n\u000bâ\u000eîý\bð\föé\u0013ø÷\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:É3\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004ñÿú\u0001\u0004ê!â&Ñ\u000eûì\b÷þ\u0012ú\u0010õð\u0007ï\u0000\u0003\u00023¶þ\bú;×Ø\u0006\bþ\u000bòòô\rë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes("ISO-8859-1"), 0, r3, 0, 1034);
        getOutOfStore = r3;
        int r4 = 54;
    L10:
        setPhoneNumber = r4;
        return;
    L9:
        byte[] r5 = new byte[1034];
        System.arraycopy("|¡\u0091\u00adÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:È4\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.Á\u0017\fö$ý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøá.Á\u0017\fö$ýð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øôø\u0007üê&æ\u0002\u0006ò\fÿî.ßûø\u0000\u001eØô\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØôøúØ*Îý(Ì\u000eô÷\u001dØ\u0006\b÷\b\b\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õ\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.¿\u0019\fö$µð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úö\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rï\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿøøãé\u0003ü\u0002ú\n\u000bâ\u000eîý\bð\föé\u0013ø÷\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:É3\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004ñÿú\u0001\u0004ê!â&Ñ\u000eûì\b÷þ\u0012ú\u0010õð\u0007ï\u0000\u0003\u00023¶þ\bú;×Ø\u0006\bþ\u000bòòô\rë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes("ISO-8859-1"), 0, r5, 0, 1034);
        getOutOfStore = r5;
        r4 = 62;
        goto L10
    }

    public static Object valueOf(int r9, int r10, char r11) {
        int r0 = setCustomerUserId;
        int r1 = ((r0 | 79) << 1) - (r0 ^ 79);
        waitForCustomerUserId = r1 % TJ.FLAG_FORCESSE3;
        if ((r1 % 2) != 0) goto L5;
        char r2 = '[';
    L7:
        if (r2 != '\f') goto L31;
        Object r3 = setOaidData;
        Object[] r5 = {Integer.valueOf(r9), Integer.valueOf(r10), Character.valueOf(r11)};     // Catch: Throwable -> L19
        byte[] r12 = getOutOfStore;     // Catch: Throwable -> L19
        byte r13 = r12[66];     // Catch: Throwable -> L19
        Class<?> r14 = Class.forName($$c(r13, (short) (r13 | 876), r12[26]), true, (ClassLoader) setImeiData);     // Catch: Throwable -> L19
        byte r15 = r12[393(0x189, float:5.51E-43)];     // Catch: Throwable -> L19
        String r16 = $$c(r12[49], (short) 419, (byte) (((r15 | 1) << 1) - (r15 ^ 1)));     // Catch: Throwable -> L19
        Class<?> r6 = Integer.TYPE;     // Catch: Throwable -> L19
        Object r17 = r14.getMethod(r16, new Class[]{r6, r6, Character.TYPE}).invoke(r3, r5);     // Catch: Throwable -> L19
        int r18 = setCustomerUserId;
        int r19 = ((r18 | 39) << 1) - (r18 ^ 39);
        waitForCustomerUserId = r19 % TJ.FLAG_FORCESSE3;
        if ((r19 % 2) != 0) goto L13;
        char r110 = 17;
    L14:
        if (r110 != 'S') goto L27;
        return r17;
    L27:
        throw null;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L13:
        r110 = 'S';
    L19:
        th = move-exception;
        Throwable r111 = th.getCause();
        if (r111 == null) goto L23;
        throw r111;
    L23:
        throw th;
    L31:
        throw null;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L5:
        r2 = '\f';
        goto L7
    }

    public static int values(int r8) {
        int r0 = setCustomerUserId + 59;
        waitForCustomerUserId = r0 % TJ.FLAG_FORCESSE3;
        if ((r0 % 2) != 0) goto L5;
        char r1 = 18;
    L6:
        if (r1 == 18) goto L20;
        Object r2 = setOaidData;
        Object[] r3 = {Integer.valueOf(r8)};     // Catch: Throwable -> L11
        byte[] r9 = getOutOfStore;     // Catch: Throwable -> L11
        byte r4 = r9[66];     // Catch: Throwable -> L11
        Class<?> r5 = Class.forName($$c(r4, (short) ((r4 ^ 876) | (r4 & 876)), r9[26]), true, (ClassLoader) setImeiData);     // Catch: Throwable -> L11
        byte r6 = r9[411(0x19b, float:5.76E-43)];     // Catch: Throwable -> L11
        int r10 = ((Integer) r5.getMethod($$c(r6, (short) ((r6 ^ 360) | (r6 & 360)), r9[44]), new Class[]{Integer.TYPE}).invoke(r2, r3)).intValue();     // Catch: Throwable -> L11
        int r7 = setCustomerUserId;
        int r11 = (r7 & 67) + (r7 | 67);
        waitForCustomerUserId = r11 % TJ.FLAG_FORCESSE3;
        int r12 = r11 % 2;
        return r10;
    L11:
        th = move-exception;
        Throwable r13 = th.getCause();
        if (r13 == null) goto L15;
        throw r13;
    L15:
        throw th;
    L20:
        throw null;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        r1 = '\t';
        goto L6
    }
}
