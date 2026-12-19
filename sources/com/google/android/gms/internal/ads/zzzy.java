package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzy implements zzzu, zzie {
    public static final zzgbc zza = null;
    public static final zzgbc zzb = null;
    public static final zzgbc zzc = null;
    public static final zzgbc zzd = null;
    public static final zzgbc zze = null;
    public static final zzgbc zzf = null;

    @Nullable
    private static zzzy zzg;
    private final zzgbf zzh;
    private final zzzs zzi;
    private final zzer zzj;

    @GuardedBy
    private final zzaan zzk;

    @GuardedBy
    private int zzl;

    @GuardedBy
    private long zzm;

    @GuardedBy
    private long zzn;

    @GuardedBy
    private long zzo;

    @GuardedBy
    private long zzp;

    @GuardedBy
    private long zzq;

    @GuardedBy
    private long zzr;
    private int zzs;

    static {
        zza = zzgbc.zzq(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
        zzb = zzgbc.zzq(1500000L, 980000L, 750000L, 520000L, 290000L);
        zzc = zzgbc.zzq(2000000L, 1300000L, 1000000L, 860000L, 610000L);
        zzd = zzgbc.zzq(2500000L, 1700000L, 1200000L, 970000L, 680000L);
        zze = zzgbc.zzq(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
        zzf = zzgbc.zzq(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);
    }

    /* synthetic */ zzzy(Context r1, Map r2, int r3, zzer r4, boolean r5, zzzx r6) {
        this.zzh = zzgbf.zzc(r2);
        this.zzi = new zzzs();
        this.zzk = new zzaan(AdError.SERVER_ERROR_CODE);
        this.zzj = r4;
        if (r1 == null) goto L6;
        zzfs r7 = zzfs.zzb(r1);
        int r8 = r7.zza();
        this.zzs = r8;
        this.zzq = zzi(r8);
        r7.zzd(new zzzw(this));
        return;
    L6:
        this.zzs = 0;
        this.zzq = zzi(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized zzzy zzg(Context r10) {
        monitor-enter(zzzy.class);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (zzg != null) goto L19;
        if (r10 != null) goto L9;
        Context r1 = null;
    L8:
        Context r3 = r1;
        int r2 = zzgd.zza;     // Catch: Throwable -> L22
        if (r10 == null) goto L17;
        TelephonyManager r11 = (TelephonyManager) r10.getSystemService("phone");     // Catch: Throwable -> L22
        if (r11 == null) goto L17;
        String r12 = r11.getNetworkCountryIso();     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r12) == true) goto L17;
    L18:
        int[] r13 = zzm(zzfxm.zzb(r12));     // Catch: Throwable -> L22
        HashMap r4 = new HashMap(8);     // Catch: Throwable -> L22
        r4.put(0, 1000000L);     // Catch: Throwable -> L22
        zzgbc r6 = zza;     // Catch: Throwable -> L22
        r4.put(2, (Long) r6.get(r13[0]));     // Catch: Throwable -> L22
        r4.put(3, (Long) zzb.get(r13[1]));     // Catch: Throwable -> L22
        r4.put(4, (Long) zzc.get(r13[2]));     // Catch: Throwable -> L22
        r4.put(5, (Long) zzd.get(r13[3]));     // Catch: Throwable -> L22
        r4.put(10, (Long) zze.get(r13[4]));     // Catch: Throwable -> L22
        r4.put(9, (Long) zzf.get(r13[5]));     // Catch: Throwable -> L22
        r4.put(7, (Long) r6.get(r13[0]));     // Catch: Throwable -> L22
        zzer r7 = zzer.zza;     // Catch: Throwable -> L22
        zzg = new zzzy(r3, r4, AdError.SERVER_ERROR_CODE, r7, true, null);     // Catch: Throwable -> L22
    L17:
        r12 = Locale.getDefault().getCountry();     // Catch: Throwable -> L22
        goto L18
    L9:
        r1 = r10.getApplicationContext();     // Catch: Throwable -> L22
    L19:
        zzzy r14 = zzg;     // Catch: Throwable -> L22
        monitor-exit(zzzy.class);
        return r14;
    }

    public static /* synthetic */ void zzh(zzzy r0, int r1) {
        r0.zzk(r1);
    }

    private final long zzi(int r3) {
        Long r4 = (Long) this.zzh.get(Integer.valueOf(r3));
        if (r4 != null) goto L5;
        r4 = (Long) this.zzh.get(0);
    L5:
        if (r4 != null) goto L8;
        r4 = 1000000L;
    L8:
        return r4.longValue();
    }

    @GuardedBy
    private final void zzj(int r10, long r11, long r13) {
        if (r10 == 0) goto L5;
        int r4 = r10;
        long r5 = r11;
    L13:
        this.zzr = r13;
        this.zzi.zzb(r4, r5, r13);
        return;
    L5:
        if (r11 == 0) goto L7;
        r5 = r11;
    L11:
        r4 = 0;
        goto L13
    L7:
        if (r13 == this.zzr) goto L9;
        r5 = 0;
        goto L11
    }

    private final synchronized void zzk(int r9) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.zzs == r9) goto L18;
        this.zzs = r9;     // Catch: Throwable -> L20
        if (r9 == 1) goto L18;
        if (r9 == 0) goto L18;
        if (r9 == 8) goto L18;
        this.zzq = zzi(r9);     // Catch: Throwable -> L20
        long r0 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L20
        if (this.zzl <= 0) goto L14;
        int r3 = (int) (r0 - this.zzm);     // Catch: Throwable -> L20
    L15:
        zzj(r3, this.zzn, this.zzq);     // Catch: Throwable -> L20
        this.zzm = r0;     // Catch: Throwable -> L20
        this.zzn = 0;     // Catch: Throwable -> L20
        this.zzp = 0;     // Catch: Throwable -> L20
        this.zzo = 0;     // Catch: Throwable -> L20
        this.zzk.zzc();     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L14:
        r3 = 0;
    L18:
        monitor-exit(this);
    }

    private static boolean zzl(zzhh r0, boolean r1) {
        if (r1 == true) goto L4;
        return false;
    L4:
        if (r0.zzb(8) == true) goto L9;
        return true;
    L9:
        return false;
    }

    private static int[] zzm(String r3) {
        int r0 = r3.hashCode();
        if (r0 == 2091) goto L904;
        if (r0 == 2092) goto L900;
        if (r0 == 2102) goto L896;
        if (r0 == 2103) goto L892;
        if (r0 == 2111) goto L888;
        if (r0 == 2112) goto L884;
        if (r0 == 2135) goto L880;
        if (r0 == 2136) goto L876;
        switch(r0) {
            case 2083: goto L873;
            case 2084: goto L869;
            case 2085: goto L865;
            case 2086: goto L861;
            default: goto L19;
        };
    L19:
        switch(r0) {
            case 2088: goto L858;
            case 2094: goto L854;
            case 2105: goto L850;
            case 2114: goto L846;
            case 2115: goto L842;
            case 2116: goto L838;
            case 2117: goto L834;
            case 2118: goto L830;
            case 2119: goto L826;
            case 2120: goto L822;
            case 2133: goto L818;
            case 2142: goto L814;
            case 2145: goto L810;
            case 2152: goto L807;
            case 2153: goto L803;
            case 2154: goto L799;
            case 2155: goto L795;
            case 2156: goto L791;
            case 2159: goto L787;
            case 2162: goto L783;
            case 2163: goto L779;
            case 2164: goto L776;
            case 2165: goto L773;
            case 2166: goto L769;
            case 2167: goto L765;
            case 2177: goto L761;
            case 2182: goto L758;
            case 2183: goto L754;
            case 2185: goto L751;
            case 2187: goto L747;
            case 2198: goto L743;
            case 2206: goto L739;
            case 2208: goto L735;
            case 2210: goto L731;
            case 2221: goto L727;
            case 2222: goto L723;
            case 2223: goto L719;
            case 2243: goto L715;
            case 2244: goto L711;
            case 2245: goto L707;
            case 2247: goto L703;
            case 2249: goto L699;
            case 2252: goto L695;
            case 2266: goto L691;
            case 2267: goto L687;
            case 2269: goto L683;
            case 2270: goto L679;
            case 2271: goto L675;
            case 2272: goto L671;
            case 2273: goto L667;
            case 2274: goto L663;
            case 2277: goto L659;
            case 2278: goto L655;
            case 2279: goto L651;
            case 2281: goto L647;
            case 2282: goto L644;
            case 2283: goto L640;
            case 2285: goto L636;
            case 2286: goto L632;
            case 2288: goto L628;
            case 2290: goto L624;
            case 2307: goto L620;
            case 2314: goto L616;
            case 2316: goto L613;
            case 2317: goto L610;
            case 2331: goto L606;
            case 2332: goto L602;
            case 2339: goto L598;
            case 2340: goto L595;
            case 2341: goto L591;
            case 2342: goto L587;
            case 2344: goto L583;
            case 2345: goto L579;
            case 2346: goto L576;
            case 2347: goto L572;
            case 2363: goto L569;
            case 2371: goto L565;
            case 2373: goto L562;
            case 2374: goto L558;
            case 2394: goto L554;
            case 2396: goto L550;
            case 2397: goto L546;
            case 2398: goto L543;
            case 2402: goto L539;
            case 2403: goto L536;
            case 2407: goto L532;
            case 2412: goto L529;
            case 2414: goto L526;
            case 2415: goto L522;
            case 2421: goto L518;
            case 2422: goto L514;
            case 2423: goto L510;
            case 2429: goto L507;
            case 2431: goto L503;
            case 2438: goto L500;
            case 2439: goto L496;
            case 2440: goto L492;
            case 2441: goto L488;
            case 2442: goto L485;
            case 2445: goto L482;
            case 2452: goto L478;
            case 2454: goto L475;
            case 2455: goto L471;
            case 2456: goto L467;
            case 2457: goto L463;
            case 2458: goto L460;
            case 2459: goto L456;
            case 2462: goto L452;
            case 2463: goto L449;
            case 2464: goto L446;
            case 2465: goto L442;
            case 2466: goto L438;
            case 2467: goto L434;
            case 2468: goto L430;
            case 2469: goto L427;
            case 2470: goto L424;
            case 2471: goto L421;
            case 2472: goto L417;
            case 2473: goto L413;
            case 2474: goto L409;
            case 2475: goto L405;
            case 2476: goto L401;
            case 2477: goto L397;
            case 2483: goto L393;
            case 2485: goto L389;
            case 2487: goto L386;
            case 2488: goto L383;
            case 2489: goto L379;
            case 2491: goto L376;
            case 2494: goto L372;
            case 2497: goto L368;
            case 2498: goto L364;
            case 2500: goto L361;
            case 2503: goto L358;
            case 2508: goto L354;
            case 2526: goto L350;
            case 2545: goto L347;
            case 2549: goto L343;
            case 2550: goto L339;
            case 2551: goto L336;
            case 2552: goto L332;
            case 2555: goto L328;
            case 2556: goto L324;
            case 2557: goto L321;
            case 2562: goto L317;
            case 2563: goto L313;
            case 2564: goto L310;
            case 2567: goto L306;
            case 2569: goto L303;
            case 2576: goto L299;
            case 2611: goto L295;
            case 2621: goto L291;
            case 2625: goto L287;
            case 2627: goto L283;
            case 2629: goto L279;
            case 2638: goto L275;
            case 2639: goto L271;
            case 2640: goto L268;
            case 2641: goto L265;
            case 2642: goto L262;
            case 2644: goto L258;
            case 2645: goto L255;
            case 2646: goto L252;
            case 2647: goto L249;
            case 2648: goto L245;
            case 2649: goto L242;
            case 2650: goto L239;
            case 2651: goto L235;
            case 2652: goto L231;
            case 2655: goto L227;
            case 2656: goto L224;
            case 2657: goto L220;
            case 2659: goto L216;
            case 2661: goto L213;
            case 2662: goto L210;
            case 2663: goto L207;
            case 2671: goto L203;
            case 2672: goto L200;
            case 2675: goto L196;
            case 2676: goto L193;
            case 2678: goto L190;
            case 2680: goto L187;
            case 2681: goto L184;
            case 2682: goto L180;
            case 2683: goto L176;
            case 2686: goto L173;
            case 2688: goto L169;
            case 2690: goto L166;
            case 2691: goto L162;
            case 2694: goto L158;
            case 2700: goto L155;
            case 2706: goto L151;
            case 2718: goto L147;
            case 2724: goto L143;
            case 2725: goto L139;
            case 2731: goto L136;
            case 2733: goto L133;
            case 2735: goto L130;
            case 2737: goto L126;
            case 2739: goto L122;
            case 2744: goto L118;
            case 2751: goto L115;
            case 2767: goto L112;
            case 2780: goto L109;
            case 2803: goto L105;
            case 2828: goto L102;
            case 2843: goto L99;
            case 2855: goto L95;
            case 2867: goto L91;
            case 2877: goto L88;
            default: goto L20;
        };
    L20:
        switch(r0) {
            case 2096: goto L85;
            case 2097: goto L81;
            case 2098: goto L77;
            case 2099: goto L74;
            case 2100: goto L70;
            default: goto L21;
        };
    L21:
        switch(r0) {
            case 2122: goto L67;
            case 2123: goto L63;
            case 2124: goto L59;
            case 2125: goto L55;
            default: goto L22;
        };
    L22:
        switch(r0) {
            case 2127: goto L52;
            case 2128: goto L48;
            case 2129: goto L44;
            case 2130: goto L40;
            default: goto L23;
        };
    L23:
        switch(r0) {
            case 2147: goto L36;
            case 2148: goto L33;
            case 2149: goto L29;
            case 2150: goto L26;
            default: goto L908;
        };
    L26:
        if (r3.equals("CI") == false) goto L908;
    L863:
        return new int[]{2, 4, 3, 4, 2, 2};
    L29:
        if (r3.equals("CH") == false) goto L908;
        return new int[]{0, 1, 0, 0, 0, 2};
    L33:
        if (r3.equals("CG") == false) goto L908;
    L733:
        return new int[]{3, 4, 3, 3, 2, 2};
    L36:
        if (r3.equals("CF") == false) goto L908;
        return new int[]{4, 2, 4, 2, 2, 2};
    L908:
        return new int[]{2, 2, 2, 2, 2, 2};
    L40:
        if (r3.equals("BT") == false) goto L908;
        return new int[]{3, 1, 2, 2, 3, 2};
    L44:
        if (r3.equals("BS") == false) goto L908;
        return new int[]{3, 2, 1, 1, 2, 2};
    L48:
        if (r3.equals("BR") == false) goto L908;
        return new int[]{1, 1, 1, 1, 2, 4};
    L52:
        if (r3.equals("BQ") == false) goto L908;
    L886:
        return new int[]{1, 2, 0, 0, 2, 2};
    L55:
        if (r3.equals("BO") == false) goto L908;
        return new int[]{1, 2, 4, 4, 2, 2};
    L59:
        if (r3.equals("BN") == false) goto L908;
        return new int[]{3, 2, 0, 0, 2, 2};
    L63:
        if (r3.equals("BM") == false) goto L908;
        return new int[]{0, 2, 0, 0, 2, 2};
    L67:
        if (r3.equals("BL") == false) goto L908;
    L436:
        return new int[]{1, 2, 2, 2, 2, 2};
    L70:
        if (r3.equals("AU") == false) goto L908;
        return new int[]{0, 3, 1, 1, 3, 0};
    L74:
        if (r3.equals("AT") == false) goto L908;
    L737:
        return new int[]{0, 0, 0, 0, 0, 2};
    L77:
        if (r3.equals("AS") == false) goto L908;
        return new int[]{2, 2, 3, 3, 2, 2};
    L81:
        if (r3.equals("AR") == false) goto L908;
        return new int[]{2, 2, 2, 2, 1, 2};
    L85:
        if (r3.equals("AQ") == false) goto L908;
    L729:
        return new int[]{4, 2, 2, 2, 2, 2};
    L88:
        if (r3.equals("ZW") == false) goto L908;
    L273:
        return new int[]{4, 2, 4, 3, 2, 2};
    L91:
        if (r3.equals("ZM") == false) goto L908;
        return new int[]{4, 4, 4, 3, 2, 2};
    L95:
        if (r3.equals("ZA") == false) goto L908;
        return new int[]{2, 4, 2, 1, 1, 2};
    L99:
        if (r3.equals("YT") == false) goto L908;
    L391:
        return new int[]{2, 3, 3, 4, 2, 2};
    L102:
        if (r3.equals("YE") == false) goto L908;
    L828:
        return new int[]{4, 4, 4, 4, 2, 2};
    L105:
        if (r3.equals("XK") == false) goto L908;
        return new int[]{1, 2, 1, 1, 2, 2};
    L109:
        if (r3.equals("WS") == false) goto L908;
    L399:
        return new int[]{3, 1, 2, 2, 2, 2};
    L112:
        if (r3.equals("WF") == false) goto L908;
    L458:
        return new int[]{4, 2, 2, 4, 2, 2};
    L115:
        if (r3.equals("VU") == false) goto L908;
    L541:
        return new int[]{4, 3, 3, 2, 2, 2};
    L118:
        if (r3.equals("VN") == false) goto L908;
        return new int[]{0, 0, 1, 2, 2, 2};
    L122:
        if (r3.equals("VI") == false) goto L908;
        return new int[]{0, 2, 1, 2, 2, 2};
    L126:
        if (r3.equals("VG") == false) goto L908;
        return new int[]{2, 2, 1, 1, 2, 4};
    L130:
        if (r3.equals("VE") == false) goto L908;
    L133:
        if (r3.equals("VC") == false) goto L908;
    L136:
        if (r3.equals("VA") == false) goto L908;
    L894:
        return new int[]{0, 2, 2, 2, 2, 2};
    L139:
        if (r3.equals("UZ") == false) goto L908;
        return new int[]{1, 2, 3, 4, 3, 2};
    L143:
        if (r3.equals("UY") == false) goto L908;
        return new int[]{2, 1, 1, 2, 1, 2};
    L147:
        if (r3.equals("US") == false) goto L908;
        return new int[]{2, 2, 4, 1, 3, 1};
    L151:
        if (r3.equals("UG") == false) goto L908;
        return new int[]{3, 3, 2, 3, 4, 2};
    L155:
        if (r3.equals("UA") == false) goto L908;
    L816:
        return new int[]{0, 2, 1, 2, 3, 3};
    L158:
        if (r3.equals("TZ") == false) goto L908;
        return new int[]{3, 4, 2, 1, 3, 2};
    L162:
        if (r3.equals("TW") == false) goto L908;
        return new int[]{0, 0, 0, 0, 0, 0};
    L166:
        if (r3.equals("TV") == false) goto L908;
    L169:
        if (r3.equals("TT") == false) goto L908;
        return new int[]{2, 4, 1, 0, 2, 2};
    L173:
        if (r3.equals("TR") == false) goto L908;
    L890:
        return new int[]{1, 1, 1, 1, 2, 2};
    L176:
        if (r3.equals("TO") == false) goto L908;
        return new int[]{3, 2, 4, 3, 2, 2};
    L180:
        if (r3.equals("TN") == false) goto L908;
        return new int[]{3, 1, 1, 1, 2, 2};
    L184:
        if (r3.equals("TM") == false) goto L908;
    L187:
        if (r3.equals("TL") == false) goto L908;
    L785:
        return new int[]{4, 2, 4, 4, 2, 2};
    L190:
        if (r3.equals("TJ") == false) goto L908;
    L745:
        return new int[]{3, 3, 4, 4, 2, 2};
    L193:
        if (r3.equals("TH") == false) goto L908;
    L805:
        return new int[]{0, 1, 2, 2, 2, 2};
    L196:
        if (r3.equals("TG") == false) goto L908;
        return new int[]{3, 4, 1, 0, 2, 2};
    L200:
        if (r3.equals("TD") == false) goto L908;
    L840:
        return new int[]{4, 3, 4, 4, 2, 2};
    L203:
        if (r3.equals("TC") == false) goto L908;
        return new int[]{3, 2, 1, 2, 2, 2};
    L207:
        if (r3.equals("SZ") == false) goto L908;
    L867:
        return new int[]{4, 4, 3, 4, 2, 2};
    L210:
        if (r3.equals("SY") == false) goto L908;
    L213:
        if (r3.equals("SX") == false) goto L908;
    L216:
        if (r3.equals("SV") == false) goto L908;
        return new int[]{2, 3, 2, 1, 2, 2};
    L220:
        if (r3.equals("ST") == false) goto L908;
        return new int[]{2, 2, 1, 2, 2, 2};
    L224:
        if (r3.equals("SS") == false) goto L908;
    L657:
        return new int[]{4, 3, 2, 4, 2, 2};
    L227:
        if (r3.equals("SR") == false) goto L908;
        return new int[]{2, 4, 4, 1, 2, 2};
    L231:
        if (r3.equals("SO") == false) goto L908;
        return new int[]{2, 2, 3, 4, 4, 2};
    L235:
        if (r3.equals("SN") == false) goto L908;
        return new int[]{4, 4, 3, 2, 2, 2};
    L239:
        if (r3.equals("SM") == false) goto L908;
    L242:
        if (r3.equals("SL") == false) goto L908;
    L852:
        return new int[]{4, 2, 3, 3, 2, 2};
    L245:
        if (r3.equals("SK") == false) goto L908;
        return new int[]{0, 1, 1, 1, 2, 2};
    L249:
        if (r3.equals("SJ") == false) goto L908;
    L709:
        return new int[]{3, 2, 2, 2, 2, 2};
    L252:
        if (r3.equals("SI") == false) goto L908;
    L836:
        return new int[]{0, 0, 0, 0, 1, 2};
    L255:
        if (r3.equals("SH") == false) goto L908;
    L258:
        if (r3.equals("SG") == false) goto L908;
        return new int[]{2, 3, 3, 3, 1, 1};
    L262:
        if (r3.equals("SE") == false) goto L908;
    L265:
        if (r3.equals("SD") == false) goto L908;
    L268:
        if (r3.equals("SC") == false) goto L908;
    L271:
        if (r3.equals("SB") == false) goto L908;
    L275:
        if (r3.equals("SA") == false) goto L908;
        return new int[]{3, 1, 1, 2, 2, 0};
    L279:
        if (r3.equals("RW") == false) goto L908;
        return new int[]{3, 3, 2, 0, 2, 2};
    L283:
        if (r3.equals("RU") == false) goto L908;
        return new int[]{1, 0, 0, 1, 3, 3};
    L287:
        if (r3.equals("RS") == false) goto L908;
        return new int[]{1, 0, 0, 1, 2, 2};
    L291:
        if (r3.equals("RO") == false) goto L908;
        return new int[]{0, 0, 1, 1, 3, 2};
    L295:
        if (r3.equals("RE") == false) goto L908;
        return new int[]{0, 3, 2, 3, 1, 2};
    L299:
        if (r3.equals("QA") == false) goto L908;
        return new int[]{1, 4, 4, 4, 4, 2};
    L303:
        if (r3.equals("PY") == false) goto L908;
    L306:
        if (r3.equals("PW") == false) goto L908;
        return new int[]{2, 2, 4, 1, 2, 2};
    L310:
        if (r3.equals("PT") == false) goto L908;
    L313:
        if (r3.equals("PS") == false) goto L908;
        return new int[]{3, 4, 1, 3, 2, 2};
    L317:
        if (r3.equals("PR") == false) goto L908;
        return new int[]{2, 0, 2, 1, 2, 0};
    L321:
        if (r3.equals("PM") == false) goto L908;
    L324:
        if (r3.equals("PL") == false) goto L908;
        return new int[]{1, 0, 2, 2, 4, 4};
    L328:
        if (r3.equals("PK") == false) goto L908;
        return new int[]{3, 3, 3, 3, 2, 2};
    L332:
        if (r3.equals("PH") == false) goto L908;
        return new int[]{2, 1, 2, 3, 2, 1};
    L336:
        if (r3.equals("PG") == false) goto L908;
    L498:
        return new int[]{4, 3, 3, 3, 2, 2};
    L339:
        if (r3.equals("PF") == false) goto L908;
        return new int[]{2, 2, 3, 1, 2, 2};
    L343:
        if (r3.equals("PE") == false) goto L908;
        return new int[]{1, 2, 4, 4, 3, 2};
    L347:
        if (r3.equals("PA") == false) goto L908;
    L902:
        return new int[]{2, 3, 2, 3, 2, 2};
    L350:
        if (r3.equals("OM") == false) goto L908;
        return new int[]{2, 3, 1, 2, 4, 2};
    L354:
        if (r3.equals("NZ") == false) goto L908;
        return new int[]{0, 0, 1, 2, 4, 2};
    L358:
        if (r3.equals("NU") == false) goto L908;
    L361:
        if (r3.equals("NR") == false) goto L908;
    L364:
        if (r3.equals("NP") == false) goto L908;
        return new int[]{2, 2, 4, 3, 2, 2};
    L368:
        if (r3.equals("NO") == false) goto L908;
        return new int[]{0, 0, 3, 0, 0, 2};
    L372:
        if (r3.equals("NL") == false) goto L908;
        return new int[]{2, 1, 4, 3, 0, 4};
    L376:
        if (r3.equals("NI") == false) goto L908;
    L789:
        return new int[]{2, 4, 4, 4, 2, 2};
    L379:
        if (r3.equals("NG") == false) goto L908;
        return new int[]{3, 4, 2, 1, 2, 2};
    L383:
        if (r3.equals("NF") == false) goto L908;
    L386:
        if (r3.equals("NE") == false) goto L908;
    L389:
        if (r3.equals("NC") == false) goto L908;
    L393:
        if (r3.equals("NA") == false) goto L908;
        return new int[]{3, 4, 3, 2, 2, 2};
    L397:
        if (r3.equals("MZ") == false) goto L908;
    L401:
        if (r3.equals("MY") == false) goto L908;
        return new int[]{1, 0, 4, 1, 1, 0};
    L405:
        if (r3.equals("MX") == false) goto L908;
        return new int[]{2, 4, 4, 4, 3, 2};
    L409:
        if (r3.equals("MW") == false) goto L908;
        return new int[]{3, 2, 2, 1, 2, 2};
    L413:
        if (r3.equals("MV") == false) goto L908;
        return new int[]{3, 2, 1, 3, 4, 2};
    L417:
        if (r3.equals("MU") == false) goto L908;
        return new int[]{3, 1, 0, 2, 2, 2};
    L421:
        if (r3.equals("MT") == false) goto L908;
    L424:
        if (r3.equals("MS") == false) goto L908;
    L427:
        if (r3.equals("MR") == false) goto L908;
    L801:
        return new int[]{4, 3, 3, 4, 2, 2};
    L430:
        if (r3.equals("MQ") == false) goto L908;
        return new int[]{2, 1, 2, 3, 2, 2};
    L434:
        if (r3.equals("MP") == false) goto L908;
    L438:
        if (r3.equals("MO") == false) goto L908;
        return new int[]{0, 2, 4, 4, 3, 1};
    L442:
        if (r3.equals("MN") == false) goto L908;
        return new int[]{2, 0, 2, 2, 2, 2};
    L446:
        if (r3.equals("MM") == false) goto L908;
    L505:
        return new int[]{3, 2, 3, 3, 4, 2};
    L449:
        if (r3.equals("ML") == false) goto L908;
    L812:
        return new int[]{3, 3, 2, 2, 2, 2};
    L452:
        if (r3.equals("MK") == false) goto L908;
        return new int[]{1, 0, 0, 1, 3, 2};
    L456:
        if (r3.equals("MH") == false) goto L908;
    L460:
        if (r3.equals("MG") == false) goto L908;
    L463:
        if (r3.equals("MF") == false) goto L908;
        return new int[]{1, 2, 2, 3, 2, 2};
    L467:
        if (r3.equals("ME") == false) goto L908;
        return new int[]{2, 0, 0, 1, 3, 2};
    L471:
        if (r3.equals("MD") == false) goto L908;
        return new int[]{1, 0, 0, 0, 2, 2};
    L475:
        if (r3.equals("MC") == false) goto L908;
    L661:
        return new int[]{1, 2, 2, 0, 2, 2};
    L478:
        if (r3.equals("MA") == false) goto L908;
        return new int[]{3, 3, 1, 1, 2, 2};
    L482:
        if (r3.equals("LY") == false) goto L908;
    L485:
        if (r3.equals("LV") == false) goto L908;
    L488:
        if (r3.equals("LU") == false) goto L908;
        return new int[]{4, 0, 3, 2, 1, 3};
    L492:
        if (r3.equals("LT") == false) goto L908;
        return new int[]{0, 1, 0, 1, 0, 2};
    L496:
        if (r3.equals("LS") == false) goto L908;
    L500:
        if (r3.equals("LR") == false) goto L908;
    L749:
        return new int[]{3, 4, 4, 4, 2, 2};
    L503:
        if (r3.equals("LK") == false) goto L908;
    L507:
        if (r3.equals("LI") == false) goto L908;
    L510:
        if (r3.equals("LC") == false) goto L908;
        return new int[]{2, 2, 1, 1, 2, 2};
    L514:
        if (r3.equals("LB") == false) goto L908;
        return new int[]{3, 1, 1, 2, 2, 2};
    L518:
        if (r3.equals("LA") == false) goto L908;
        return new int[]{1, 2, 1, 3, 2, 2};
    L522:
        if (r3.equals("KZ") == false) goto L908;
        return new int[]{2, 1, 2, 2, 3, 2};
    L526:
        if (r3.equals("KY") == false) goto L908;
    L529:
        if (r3.equals("KW") == false) goto L908;
    L618:
        return new int[]{1, 0, 0, 0, 0, 2};
    L532:
        if (r3.equals("KR") == false) goto L908;
        return new int[]{0, 2, 2, 4, 4, 4};
    L536:
        if (r3.equals("KN") == false) goto L908;
    L539:
        if (r3.equals("KM") == false) goto L908;
    L543:
        if (r3.equals("KI") == false) goto L908;
    L546:
        if (r3.equals("KH") == false) goto L908;
        return new int[]{1, 0, 4, 2, 2, 2};
    L550:
        if (r3.equals("KG") == false) goto L908;
        return new int[]{2, 1, 1, 2, 2, 2};
    L554:
        if (r3.equals("KE") == false) goto L908;
        return new int[]{3, 2, 1, 1, 1, 2};
    L558:
        if (r3.equals("JP") == false) goto L908;
        return new int[]{0, 3, 2, 3, 4, 2};
    L562:
        if (r3.equals("JO") == false) goto L908;
    L565:
        if (r3.equals("JM") == false) goto L908;
        return new int[]{2, 4, 3, 1, 2, 2};
    L569:
        if (r3.equals("JE") == false) goto L908;
    L665:
        return new int[]{0, 2, 0, 1, 2, 2};
    L572:
        if (r3.equals("IT") == false) goto L908;
        return new int[]{0, 1, 1, 2, 1, 2};
    L576:
        if (r3.equals("IS") == false) goto L908;
    L579:
        if (r3.equals("IR") == false) goto L908;
        return new int[]{4, 2, 3, 3, 4, 3};
    L583:
        if (r3.equals("IQ") == false) goto L908;
        return new int[]{3, 2, 3, 2, 2, 2};
    L587:
        if (r3.equals("IO") == false) goto L908;
        return new int[]{3, 2, 2, 0, 2, 2};
    L591:
        if (r3.equals("IN") == false) goto L908;
        return new int[]{1, 1, 3, 2, 2, 3};
    L595:
        if (r3.equals("IM") == false) goto L908;
    L598:
        if (r3.equals("IL") == false) goto L908;
        return new int[]{1, 2, 2, 3, 4, 2};
    L602:
        if (r3.equals("IE") == false) goto L908;
        return new int[]{1, 1, 1, 1, 1, 2};
    L606:
        if (r3.equals("ID") == false) goto L908;
        return new int[]{3, 1, 3, 3, 2, 4};
    L610:
        if (r3.equals("HU") == false) goto L908;
    L613:
        if (r3.equals("HT") == false) goto L908;
    L616:
        if (r3.equals("HR") == false) goto L908;
    L620:
        if (r3.equals("HK") == false) goto L908;
        return new int[]{0, 1, 0, 1, 1, 0};
    L624:
        if (r3.equals("GY") == false) goto L908;
        return new int[]{3, 1, 1, 3, 2, 2};
    L628:
        if (r3.equals("GW") == false) goto L908;
        return new int[]{4, 4, 1, 2, 2, 2};
    L632:
        if (r3.equals("GU") == false) goto L908;
        return new int[]{2, 2, 4, 3, 3, 2};
    L636:
        if (r3.equals("GT") == false) goto L908;
        return new int[]{2, 1, 2, 1, 2, 2};
    L640:
        if (r3.equals("GR") == false) goto L908;
        return new int[]{1, 0, 0, 0, 1, 2};
    L644:
        if (r3.equals("GQ") == false) goto L908;
    L647:
        if (r3.equals("GP") == false) goto L908;
        return new int[]{2, 1, 1, 3, 2, 2};
    L651:
        if (r3.equals("GN") == false) goto L908;
        return new int[]{3, 4, 4, 2, 2, 2};
    L655:
        if (r3.equals("GM") == false) goto L908;
    L659:
        if (r3.equals("GL") == false) goto L908;
    L663:
        if (r3.equals("GI") == false) goto L908;
    L667:
        if (r3.equals("GH") == false) goto L908;
        return new int[]{3, 3, 3, 2, 2, 2};
    L671:
        if (r3.equals("GG") == false) goto L908;
        return new int[]{0, 2, 1, 1, 2, 2};
    L675:
        if (r3.equals("GF") == false) goto L908;
        return new int[]{3, 2, 3, 3, 2, 2};
    L679:
        if (r3.equals("GE") == false) goto L908;
        return new int[]{1, 1, 0, 2, 2, 2};
    L683:
        if (r3.equals("GD") == false) goto L908;
        return new int[]{2, 2, 0, 0, 2, 2};
    L687:
        if (r3.equals("GB") == false) goto L908;
        return new int[]{1, 1, 3, 2, 2, 2};
    L691:
        if (r3.equals("GA") == false) goto L908;
        return new int[]{3, 4, 0, 0, 2, 2};
    L695:
        if (r3.equals("FR") == false) goto L908;
        return new int[]{1, 1, 1, 1, 0, 2};
    L699:
        if (r3.equals("FO") == false) goto L908;
        return new int[]{0, 2, 2, 0, 2, 2};
    L703:
        if (r3.equals("FM") == false) goto L908;
        return new int[]{4, 2, 4, 0, 2, 2};
    L707:
        if (r3.equals("FK") == false) goto L908;
    L711:
        if (r3.equals("FJ") == false) goto L908;
        return new int[]{3, 2, 2, 3, 2, 2};
    L715:
        if (r3.equals("FI") == false) goto L908;
        return new int[]{0, 0, 0, 1, 0, 2};
    L719:
        if (r3.equals("ET") == false) goto L908;
        return new int[]{4, 3, 4, 4, 4, 2};
    L723:
        if (r3.equals("ES") == false) goto L908;
        return new int[]{0, 0, 0, 0, 1, 0};
    L727:
        if (r3.equals("ER") == false) goto L908;
    L731:
        if (r3.equals("EG") == false) goto L908;
    L735:
        if (r3.equals("EE") == false) goto L908;
    L739:
        if (r3.equals("EC") == false) goto L908;
        return new int[]{1, 3, 2, 1, 2, 2};
    L743:
        if (r3.equals("DZ") == false) goto L908;
    L747:
        if (r3.equals("DO") == false) goto L908;
    L751:
        if (r3.equals("DM") == false) goto L908;
    L754:
        if (r3.equals("DK") == false) goto L908;
        return new int[]{0, 0, 2, 0, 0, 2};
    L758:
        if (r3.equals("DJ") == false) goto L908;
    L761:
        if (r3.equals("DE") == false) goto L908;
        return new int[]{0, 1, 4, 2, 2, 1};
    L765:
        if (r3.equals("CZ") == false) goto L908;
        return new int[]{0, 0, 2, 0, 1, 2};
    L769:
        if (r3.equals("CY") == false) goto L908;
        return new int[]{1, 0, 1, 0, 0, 2};
    L773:
        if (r3.equals("CX") == false) goto L908;
    L776:
        if (r3.equals("CW") == false) goto L908;
    L779:
        if (r3.equals("CV") == false) goto L908;
        return new int[]{2, 3, 0, 1, 2, 2};
    L783:
        if (r3.equals("CU") == false) goto L908;
    L787:
        if (r3.equals("CR") == false) goto L908;
    L791:
        if (r3.equals("CO") == false) goto L908;
        return new int[]{2, 3, 3, 2, 2, 2};
    L795:
        if (r3.equals("CN") == false) goto L908;
        return new int[]{2, 0, 1, 1, 3, 1};
    L799:
        if (r3.equals("CM") == false) goto L908;
    L803:
        if (r3.equals("CL") == false) goto L908;
    L807:
        if (r3.equals("CK") == false) goto L908;
    L878:
        return new int[]{2, 2, 2, 1, 2, 2};
    L810:
        if (r3.equals("CD") == false) goto L908;
    L814:
        if (r3.equals("CA") == false) goto L908;
    L818:
        if (r3.equals("BW") == false) goto L908;
        return new int[]{3, 2, 1, 0, 2, 2};
    L822:
        if (r3.equals("BJ") == false) goto L908;
        return new int[]{4, 4, 2, 3, 2, 2};
    L826:
        if (r3.equals("BI") == false) goto L908;
    L830:
        if (r3.equals("BH") == false) goto L908;
        return new int[]{1, 3, 1, 3, 4, 2};
    L834:
        if (r3.equals("BG") == false) goto L908;
    L838:
        if (r3.equals("BF") == false) goto L908;
    L842:
        if (r3.equals("BE") == false) goto L908;
        return new int[]{0, 0, 1, 0, 1, 2};
    L846:
        if (r3.equals("BD") == false) goto L908;
        return new int[]{2, 1, 3, 2, 4, 2};
    L850:
        if (r3.equals("AZ") == false) goto L908;
    L854:
        if (r3.equals("AO") == false) goto L908;
        return new int[]{3, 4, 4, 3, 2, 2};
    L858:
        if (r3.equals("AI") == false) goto L908;
    L861:
        if (r3.equals("AG") == false) goto L908;
    L865:
        if (r3.equals("AF") == false) goto L908;
    L869:
        if (r3.equals("AE") == false) goto L908;
        return new int[]{1, 4, 2, 3, 4, 1};
    L873:
        if (r3.equals("AD") == false) goto L908;
    L876:
        if (r3.equals("BZ") == false) goto L908;
    L880:
        if (r3.equals("BY") == false) goto L908;
        return new int[]{1, 2, 3, 3, 2, 2};
    L884:
        if (r3.equals("BB") == false) goto L908;
    L888:
        if (r3.equals("BA") == false) goto L908;
    L892:
        if (r3.equals("AX") == false) goto L908;
    L896:
        if (r3.equals("AW") == false) goto L908;
        return new int[]{2, 2, 3, 4, 2, 2};
    L900:
        if (r3.equals("AM") == false) goto L908;
    L904:
        if (r3.equals("AL") == false) goto L908;
        return new int[]{1, 1, 1, 2, 2, 2};
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final synchronized void zza(zzhb r1, zzhh r2, boolean r3, int r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (zzl(r2, r3) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.zzn += (long) r4;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final synchronized void zzb(zzhb r11, zzhh r12, boolean r13) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (zzl(r12, r13) == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.zzl <= 0) goto L10;
        boolean r14 = true;
    L11:
        zzeq.zzf(r14);     // Catch: Throwable -> L22
        long r15 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L22
        int r5 = (int) (r15 - this.zzm);     // Catch: Throwable -> L22
        this.zzo += (long) r5;     // Catch: Throwable -> L22
        long r0 = this.zzp;     // Catch: Throwable -> L22
        long r2 = this.zzn;     // Catch: Throwable -> L22
        this.zzp = r0 + r2;     // Catch: Throwable -> L22
        if (r5 <= 0) goto L19;
        this.zzk.zzb((int) Math.sqrt(r2), (r2 * 8000.0f) / r5);     // Catch: Throwable -> L22
        if (this.zzo < 2000) goto L16;
    L17:
        this.zzq = (long) this.zzk.zza(0.5f);     // Catch: Throwable -> L22
    L18:
        zzj(r5, this.zzn, this.zzq);     // Catch: Throwable -> L22
        this.zzm = r15;     // Catch: Throwable -> L22
        this.zzn = 0;     // Catch: Throwable -> L22
        goto L19
    L16:
        if (this.zzp < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L18;
    L19:
        this.zzl--;     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L10:
        r14 = false;
        goto L11
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzc(zzhb r1, zzhh r2, boolean r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final synchronized void zzd(zzhb r1, zzhh r2, boolean r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (zzl(r2, r3) == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.zzl != 0) goto L10;
        this.zzm = SystemClock.elapsedRealtime();     // Catch: Throwable -> L13
    L10:
        this.zzl++;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zze(Handler r2, zzzt r3) {
        r3.getClass();
        this.zzi.zza(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzf(zzzt r2) {
        this.zzi.zzc(r2);
    }
}
