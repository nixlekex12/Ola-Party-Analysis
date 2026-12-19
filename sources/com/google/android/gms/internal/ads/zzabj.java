package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.AdError;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.util.List;
import okio.Utf8;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabj extends zztv implements zzabp {
    private static final int[] zzb = null;
    private static boolean zzc;
    private static boolean zzd;

    @Nullable
    private zzdv zzA;
    private boolean zzB;
    private boolean zzC;
    private int zzD;

    @Nullable
    private zzabn zzE;

    @Nullable
    private zzacm zzF;
    private final Context zze;
    private final zzacn zzf;
    private final zzach zzg;
    private final boolean zzh;
    private final zzabq zzi;
    private final zzabo zzj;
    private zzabi zzk;
    private boolean zzl;
    private boolean zzm;

    @Nullable
    private Surface zzn;

    @Nullable
    private zzfv zzo;

    @Nullable
    private zzabm zzp;
    private boolean zzq;
    private int zzr;
    private long zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private long zzw;
    private int zzx;
    private long zzy;
    private zzdv zzz;

    static {
        zzb = new int[]{1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    }

    public zzabj(Context r8, zztl r9, zztx r10, long r11, boolean r13, @Nullable Handler r14, @Nullable zzaci r15, int r16, float r17) {
        super(2, r9, r10, false, 30.0f);
        Context r0 = r8.getApplicationContext();
        this.zze = r0;
        this.zzg = new zzach(r14, r15);
        zzabc r1 = new zzaar(r0).zzc();
        if (r1.zzc() != null) goto L5;
        r1.zzs(new zzabq(r0, this, 0));
    L5:
        this.zzf = r1;
        zzabq r2 = r1.zzc();
        zzeq.zzb(r2);
        this.zzi = r2;
        this.zzj = new zzabo();
        this.zzh = "NVIDIA".equals(zzgd.zzc);
        this.zzr = 1;
        this.zzz = zzdv.zza;
        this.zzD = 0;
        this.zzA = null;
    }

    protected static final boolean zzaQ(String r17) {
        boolean r1 = false;
        if (r17.startsWith("OMX.google") == false) goto L6;
        return false;
    L6:
        monitor-enter(zzabj.class);
    L519:
        th = move-exception;
        throw th;
    L8:
        if (zzc == true) goto L516;
        int r0 = zzgd.zza;     // Catch: Throwable -> L519
        byte r3 = 28;
        byte r10 = -1;
        if (r0 > 28) goto L43;
        String r12 = zzgd.zzb;     // Catch: Throwable -> L519
        switch(r12.hashCode()) {
            case -1339091551: goto L36;
            case -1220081023: goto L33;
            case -1220066608: goto L30;
            case -1012436106: goto L27;
            case -760312546: goto L24;
            case -64886864: goto L21;
            case 3415681: goto L18;
            case 825323514: goto L15;
            default: goto L38;
        };
    L38:
        byte r13 = -1;
    L39:
        switch(r13) {
            case 0: goto L41;
            case 1: goto L41;
            case 2: goto L41;
            case 3: goto L41;
            case 4: goto L41;
            case 5: goto L41;
            case 6: goto L41;
            case 7: goto L41;
            default: goto L43;
        };
    L41:
        r1 = true;
    L515:
        zzd = r1;     // Catch: Throwable -> L519
        zzc = true;     // Catch: Throwable -> L519
        goto L516
    L15:
        if (r12.equals("machuca") == false) goto L38;
        r13 = 5;
        goto L39
    L18:
        if (r12.equals("once") == false) goto L38;
        r13 = 6;
        goto L39
    L21:
        if (r12.equals("magnolia") == false) goto L38;
        r13 = 4;
        goto L39
    L24:
        if (r12.equals("aquaman") == false) goto L38;
        r13 = 0;
        goto L39
    L27:
        if (r12.equals("oneday") == false) goto L38;
        r13 = 7;
        goto L39
    L30:
        if (r12.equals("dangalUHD") == false) goto L38;
        r13 = 2;
        goto L39
    L33:
        if (r12.equals("dangalFHD") == false) goto L38;
        r13 = 3;
        goto L39
    L36:
        if (r12.equals("dangal") == false) goto L38;
        r13 = 1;
    L43:
        if (r0 <= 27) goto L45;
    L47:
        String r14 = zzgd.zzd;     // Catch: Throwable -> L519
        switch(r14.hashCode()) {
            case -349662828: goto L76;
            case -321033677: goto L73;
            case 2006354: goto L70;
            case 2006367: goto L67;
            case 2006371: goto L64;
            case 1785421873: goto L61;
            case 1785421876: goto L58;
            case 1798172390: goto L55;
            case 2119412532: goto L52;
            default: goto L78;
        };
    L78:
        byte r15 = -1;
    L79:
        switch(r15) {
            case 0: goto L41;
            case 1: goto L41;
            case 2: goto L41;
            case 3: goto L41;
            case 4: goto L41;
            case 5: goto L41;
            case 6: goto L41;
            case 7: goto L41;
            case 8: goto L41;
            default: goto L81;
        };
    L81:
        if (r0 > 26) goto L515;
        String r2 = zzgd.zzb;     // Catch: Throwable -> L519
        switch(r2.hashCode()) {
            case -2144781245: goto L503;
            case -2144781185: goto L500;
            case -2144781160: goto L497;
            case -2097309513: goto L494;
            case -2022874474: goto L491;
            case -1978993182: goto L488;
            case -1978990237: goto L485;
            case -1936688988: goto L482;
            case -1936688066: goto L479;
            case -1936688065: goto L476;
            case -1931988508: goto L473;
            case -1885099851: goto L470;
            case -1696512866: goto L467;
            case -1680025915: goto L464;
            case -1615810839: goto L461;
            case -1600724499: goto L458;
            case -1554255044: goto L455;
            case -1481772737: goto L452;
            case -1481772730: goto L449;
            case -1481772729: goto L446;
            case -1320080169: goto L443;
            case -1217592143: goto L440;
            case -1180384755: goto L437;
            case -1139198265: goto L434;
            case -1052835013: goto L431;
            case -993250464: goto L428;
            case -993250458: goto L425;
            case -965403638: goto L422;
            case -958336948: goto L419;
            case -879245230: goto L416;
            case -842500323: goto L413;
            case -821392978: goto L410;
            case -797483286: goto L407;
            case -794946968: goto L404;
            case -788334647: goto L401;
            case -782144577: goto L398;
            case -575125681: goto L395;
            case -521118391: goto L392;
            case -430914369: goto L389;
            case -290434366: goto L386;
            case -282781963: goto L383;
            case -277133239: goto L380;
            case -173639913: goto L377;
            case -56598463: goto L374;
            case 2126: goto L371;
            case 2564: goto L368;
            case 2715: goto L365;
            case 2719: goto L362;
            case 3091: goto L359;
            case 3483: goto L356;
            case 73405: goto L353;
            case 75537: goto L350;
            case 75739: goto L347;
            case 76779: goto L344;
            case 78669: goto L341;
            case 79305: goto L338;
            case 80618: goto L335;
            case 88274: goto L332;
            case 98846: goto L329;
            case 98848: goto L326;
            case 99329: goto L323;
            case 101481: goto L320;
            case 1513190: goto L317;
            case 1514184: goto L314;
            case 1514185: goto L311;
            case 2133089: goto L308;
            case 2133091: goto L305;
            case 2133120: goto L302;
            case 2133151: goto L299;
            case 2133182: goto L296;
            case 2133184: goto L293;
            case 2436959: goto L290;
            case 2463773: goto L287;
            case 2464648: goto L284;
            case 2689555: goto L281;
            case 3154429: goto L278;
            case 3284551: goto L275;
            case 3351335: goto L272;
            case 3386211: goto L269;
            case 41325051: goto L266;
            case 51349633: goto L263;
            case 51350594: goto L260;
            case 55178625: goto L257;
            case 61542055: goto L254;
            case 65355429: goto L251;
            case 66214468: goto L248;
            case 66214470: goto L245;
            case 66214473: goto L242;
            case 66215429: goto L239;
            case 66215431: goto L236;
            case 66215433: goto L233;
            case 66216390: goto L230;
            case 76402249: goto L227;
            case 76404105: goto L224;
            case 76404911: goto L221;
            case 80963634: goto L218;
            case 82882791: goto L215;
            case 98715550: goto L212;
            case 101370885: goto L209;
            case 102844228: goto L206;
            case 165221241: goto L203;
            case 182191441: goto L200;
            case 245388979: goto L197;
            case 287431619: goto L194;
            case 307593612: goto L191;
            case 308517133: goto L188;
            case 316215098: goto L185;
            case 316215116: goto L182;
            case 316246811: goto L179;
            case 316246818: goto L176;
            case 407160593: goto L173;
            case 507412548: goto L170;
            case 793982701: goto L167;
            case 794038622: goto L164;
            case 794040393: goto L161;
            case 835649806: goto L158;
            case 917340916: goto L155;
            case 958008161: goto L152;
            case 1060579533: goto L149;
            case 1150207623: goto L146;
            case 1176899427: goto L143;
            case 1280332038: goto L140;
            case 1306947716: goto L137;
            case 1349174697: goto L134;
            case 1522194893: goto L131;
            case 1691543273: goto L128;
            case 1691544261: goto L125;
            case 1709443163: goto L122;
            case 1865889110: goto L119;
            case 1906253259: goto L116;
            case 1977196784: goto L113;
            case 2006372676: goto L110;
            case 2019281702: goto L107;
            case 2029784656: goto L104;
            case 2030379515: goto L101;
            case 2033393791: goto L98;
            case 2047190025: goto L95;
            case 2047252157: goto L92;
            case 2048319463: goto L89;
            case 2048855701: goto L86;
            default: goto L505;
        };
    L505:
        r3 = -1;
    L506:
        switch(r3) {
            case 0: goto L41;
            case 1: goto L41;
            case 2: goto L41;
            case 3: goto L41;
            case 4: goto L41;
            case 5: goto L41;
            case 6: goto L41;
            case 7: goto L41;
            case 8: goto L41;
            case 9: goto L41;
            case 10: goto L41;
            case 11: goto L41;
            case 12: goto L41;
            case 13: goto L41;
            case 14: goto L41;
            case 15: goto L41;
            case 16: goto L41;
            case 17: goto L41;
            case 18: goto L41;
            case 19: goto L41;
            case 20: goto L41;
            case 21: goto L41;
            case 22: goto L41;
            case 23: goto L41;
            case 24: goto L41;
            case 25: goto L41;
            case 26: goto L41;
            case 27: goto L41;
            case 28: goto L41;
            case 29: goto L41;
            case 30: goto L41;
            case 31: goto L41;
            case 32: goto L41;
            case 33: goto L41;
            case 34: goto L41;
            case 35: goto L41;
            case 36: goto L41;
            case 37: goto L41;
            case 38: goto L41;
            case 39: goto L41;
            case 40: goto L41;
            case 41: goto L41;
            case 42: goto L41;
            case 43: goto L41;
            case 44: goto L41;
            case 45: goto L41;
            case 46: goto L41;
            case 47: goto L41;
            case 48: goto L41;
            case 49: goto L41;
            case 50: goto L41;
            case 51: goto L41;
            case 52: goto L41;
            case 53: goto L41;
            case 54: goto L41;
            case 55: goto L41;
            case 56: goto L41;
            case 57: goto L41;
            case 58: goto L41;
            case 59: goto L41;
            case 60: goto L41;
            case 61: goto L41;
            case 62: goto L41;
            case 63: goto L41;
            case 64: goto L41;
            case 65: goto L41;
            case 66: goto L41;
            case 67: goto L41;
            case 68: goto L41;
            case 69: goto L41;
            case 70: goto L41;
            case 71: goto L41;
            case 72: goto L41;
            case 73: goto L41;
            case 74: goto L41;
            case 75: goto L41;
            case 76: goto L41;
            case 77: goto L41;
            case 78: goto L41;
            case 79: goto L41;
            case 80: goto L41;
            case 81: goto L41;
            case 82: goto L41;
            case 83: goto L41;
            case 84: goto L41;
            case 85: goto L41;
            case 86: goto L41;
            case 87: goto L41;
            case 88: goto L41;
            case 89: goto L41;
            case 90: goto L41;
            case 91: goto L41;
            case 92: goto L41;
            case 93: goto L41;
            case 94: goto L41;
            case 95: goto L41;
            case 96: goto L41;
            case 97: goto L41;
            case 98: goto L41;
            case 99: goto L41;
            case 100: goto L41;
            case 101: goto L41;
            case 102: goto L41;
            case 103: goto L41;
            case 104: goto L41;
            case 105: goto L41;
            case 106: goto L41;
            case 107: goto L41;
            case 108: goto L41;
            case 109: goto L41;
            case 110: goto L41;
            case 111: goto L41;
            case 112: goto L41;
            case 113: goto L41;
            case 114: goto L41;
            case 115: goto L41;
            case 116: goto L41;
            case 117: goto L41;
            case 118: goto L41;
            case 119: goto L41;
            case 120: goto L41;
            case 121: goto L41;
            case 122: goto L41;
            case 123: goto L41;
            case 124: goto L41;
            case 125: goto L41;
            case 126: goto L41;
            case 127: goto L41;
            case 128: goto L41;
            case 129: goto L41;
            case 130: goto L41;
            case 131: goto L41;
            case 132: goto L41;
            case 133: goto L41;
            case 134: goto L41;
            case 135: goto L41;
            case 136: goto L41;
            case 137: goto L41;
            case 138: goto L41;
            case 139: goto L41;
            default: goto L509;
        };
    L509:
        if (r14.hashCode() == (-594534941)) goto L512;
    L514:
        if (r10 == 0) goto L41;
    L512:
        if (r14.equals("JSN-L21") == false) goto L514;
        r10 = 0;
        goto L514
    L86:
        if (r2.equals("HWWAS-H") == false) goto L505;
        r3 = 66;
        goto L506
    L89:
        if (r2.equals("HWVNS-H") == false) goto L505;
        r3 = 65;
        goto L506
    L92:
        if (r2.equals("ELUGA_Prim") == false) goto L505;
        r3 = 33;
        goto L506
    L95:
        if (r2.equals("ELUGA_Note") == false) goto L505;
        r3 = 32;
        goto L506
    L98:
        if (r2.equals("ASUS_X00AD_2") == false) goto L505;
        r3 = 14;
        goto L506
    L101:
        if (r2.equals("HWCAM-H") == false) goto L505;
        r3 = 64;
        goto L506
    L104:
        if (r2.equals("HWBLN-H") == false) goto L505;
        r3 = Utf8.REPLACEMENT_BYTE;
        goto L506
    L107:
        if (r2.equals("DM-01K") == false) goto L505;
        r3 = 29;
        goto L506
    L110:
        if (r2.equals("BRAVIA_ATV3_4K") == false) goto L505;
        r3 = 19;
        goto L506
    L113:
        if (r2.equals("Infinix-X572") == false) goto L505;
        r3 = 69;
        goto L506
    L116:
        if (r2.equals("PB2-670M") == false) goto L505;
        r3 = 100;
        goto L506
    L119:
        if (r2.equals("santoni") == false) goto L505;
        r3 = 117;
        goto L506
    L122:
        if (r2.equals("iball8735_9806") == false) goto L505;
        r3 = 68;
        goto L506
    L125:
        if (r2.equals("CPH1715") == false) goto L505;
        r3 = 24;
        goto L506
    L128:
        if (r2.equals("CPH1609") == false) goto L505;
        r3 = 23;
        goto L506
    L131:
        if (r2.equals("woods_f") == false) goto L505;
        r3 = 133;
        goto L506
    L134:
        if (r2.equals("htc_e56ml_dtul") == false) goto L505;
        r3 = 61;
        goto L506
    L137:
        if (r2.equals("EverStar_S") == false) goto L505;
        r3 = 35;
        goto L506
    L140:
        if (r2.equals("hwALE-H") == false) goto L505;
        r3 = 62;
        goto L506
    L143:
        if (r2.equals("itel_S41") == false) goto L505;
        r3 = 71;
        goto L506
    L146:
        if (r2.equals("LS-5017") == false) goto L505;
        r3 = 78;
        goto L506
    L149:
        if (r2.equals("panell_d") == false) goto L505;
        r3 = 96;
        goto L506
    L152:
        if (r2.equals("j2xlteins") == false) goto L505;
        r3 = 72;
        goto L506
    L155:
        if (r2.equals("A7000plus") == false) goto L505;
        r3 = 10;
        goto L506
    L158:
        if (r2.equals("manning") == false) goto L505;
        r3 = 81;
        goto L506
    L161:
        if (r2.equals("GIONEE_WBL7519") == false) goto L505;
        r3 = 59;
        goto L506
    L164:
        if (r2.equals("GIONEE_WBL7365") == false) goto L505;
        r3 = 58;
        goto L506
    L167:
        if (r2.equals("GIONEE_WBL5708") == false) goto L505;
        r3 = 57;
        goto L506
    L170:
        if (r2.equals("QM16XE_U") == false) goto L505;
        r3 = 114;
        goto L506
    L173:
        if (r2.equals("Pixi5-10_4G") == false) goto L505;
        r3 = 106;
        goto L506
    L176:
        if (r2.equals("TB3-850M") == false) goto L505;
        r3 = 125;
        goto L506
    L179:
        if (r2.equals("TB3-850F") == false) goto L505;
        r3 = 124;
        goto L506
    L182:
        if (r2.equals("TB3-730X") == false) goto L505;
        r3 = 123;
        goto L506
    L185:
        if (r2.equals("TB3-730F") == false) goto L505;
        r3 = 122;
        goto L506
    L188:
        if (r2.equals("A7020a48") == false) goto L505;
        r3 = 12;
        goto L506
    L191:
        if (r2.equals("A7010a48") == false) goto L505;
        r3 = 11;
        goto L506
    L194:
        if (r2.equals("griffin") == false) goto L505;
        r3 = 60;
        goto L506
    L197:
        if (r2.equals("marino_f") == false) goto L505;
        r3 = 82;
        goto L506
    L200:
        if (r2.equals("CPY83_I00") == false) goto L505;
        r3 = 25;
        goto L506
    L203:
        if (r2.equals("A2016a40") == false) goto L505;
        r3 = 8;
        goto L506
    L206:
        if (r2.equals("le_x6") == false) goto L505;
        r3 = 77;
        goto L506
    L209:
        if (r2.equals("l5460") == false) goto L505;
        r3 = 76;
        goto L506
    L212:
        if (r2.equals("i9031") == false) goto L505;
        r3 = 67;
        goto L506
    L215:
        if (r2.equals("X3_HK") == false) goto L505;
        r3 = 135;
        goto L506
    L218:
        if (r2.equals("V23GB") == false) goto L505;
        r3 = 128;
        goto L506
    L221:
        if (r2.equals("Q4310") == false) goto L505;
        r3 = 112;
        goto L506
    L224:
        if (r2.equals("Q4260") == false) goto L505;
        r3 = 110;
        goto L506
    L227:
        if (r2.equals("PRO7S") == false) goto L505;
        r3 = 108;
        goto L506
    L230:
        if (r2.equals("F3311") == false) goto L505;
        r3 = 48;
        goto L506
    L233:
        if (r2.equals("F3215") == false) goto L505;
        r3 = 47;
        goto L506
    L236:
        if (r2.equals("F3213") == false) goto L505;
        r3 = 46;
        goto L506
    L239:
        if (r2.equals("F3211") == false) goto L505;
        r3 = 45;
        goto L506
    L242:
        if (r2.equals("F3116") == false) goto L505;
        r3 = 44;
        goto L506
    L245:
        if (r2.equals("F3113") == false) goto L505;
        r3 = 43;
        goto L506
    L248:
        if (r2.equals("F3111") == false) goto L505;
        r3 = 42;
        goto L506
    L251:
        if (r2.equals("E5643") == false) goto L505;
        r3 = 30;
        goto L506
    L254:
        if (r2.equals("A1601") == false) goto L505;
        r3 = 7;
        goto L506
    L257:
        if (r2.equals("Aura_Note_2") == false) goto L505;
        r3 = 15;
        goto L506
    L260:
        if (r2.equals("602LV") == false) goto L505;
        r3 = 4;
        goto L506
    L263:
        if (r2.equals("601LV") == false) goto L505;
        r3 = 3;
        goto L506
    L266:
        if (r2.equals("MEIZU_M5") == false) goto L505;
        r3 = 83;
        goto L506
    L269:
        if (r2.equals("p212") == false) goto L505;
        r3 = 92;
        goto L506
    L272:
        if (r2.equals("mido") == false) goto L505;
        r3 = 85;
        goto L506
    L275:
        if (r2.equals("kate") == false) goto L505;
        r3 = 75;
        goto L506
    L278:
        if (r2.equals("fugu") == false) goto L505;
        r3 = 50;
        goto L506
    L281:
        if (r2.equals("XE2X") == false) goto L505;
        r3 = 136;
        goto L506
    L284:
        if (r2.equals("Q427") == false) goto L505;
        r3 = 111;
        goto L506
    L287:
        if (r2.equals("Q350") == false) goto L505;
        r3 = 109;
        goto L506
    L290:
        if (r2.equals("P681") == false) goto L505;
        r3 = 93;
        goto L506
    L293:
        if (r2.equals("F04J") == false) goto L505;
        r3 = 41;
        goto L506
    L296:
        if (r2.equals("F04H") == false) goto L505;
        r3 = 40;
        goto L506
    L299:
        if (r2.equals("F03H") == false) goto L505;
        r3 = 39;
        goto L506
    L302:
        if (r2.equals("F02H") == false) goto L505;
        r3 = 38;
        goto L506
    L305:
        if (r2.equals("F01J") == false) goto L505;
        r3 = 37;
        goto L506
    L308:
        if (r2.equals("F01H") == false) goto L505;
        r3 = 36;
        goto L506
    L311:
        if (r2.equals("1714") == false) goto L505;
        r3 = 2;
        goto L506
    L314:
        if (r2.equals("1713") == false) goto L505;
        r3 = 1;
        goto L506
    L317:
        if (r2.equals("1601") == false) goto L505;
        r3 = 0;
        goto L506
    L320:
        if (r2.equals("flo") == false) goto L505;
        r3 = 49;
        goto L506
    L323:
        if (r2.equals("deb") == false) goto L505;
    L326:
        if (r2.equals("cv3") == false) goto L505;
        r3 = 27;
        goto L506
    L329:
        if (r2.equals("cv1") == false) goto L505;
        r3 = 26;
        goto L506
    L332:
        if (r2.equals("Z80") == false) goto L505;
        r3 = 139;
        goto L506
    L335:
        if (r2.equals("QX1") == false) goto L505;
        r3 = 115;
        goto L506
    L338:
        if (r2.equals("PLE") == false) goto L505;
        r3 = 107;
        goto L506
    L341:
        if (r2.equals("P85") == false) goto L505;
        r3 = 94;
        goto L506
    L344:
        if (r2.equals("MX6") == false) goto L505;
        r3 = 86;
        goto L506
    L347:
        if (r2.equals("M5c") == false) goto L505;
        r3 = 80;
        goto L506
    L350:
        if (r2.equals("M04") == false) goto L505;
        r3 = 79;
        goto L506
    L353:
        if (r2.equals("JGZ") == false) goto L505;
        r3 = 73;
        goto L506
    L356:
        if (r2.equals("mh") == false) goto L505;
        r3 = 84;
        goto L506
    L359:
        if (r2.equals("b5") == false) goto L505;
        r3 = 16;
        goto L506
    L362:
        if (r2.equals("V5") == false) goto L505;
        r3 = 129;
        goto L506
    L365:
        if (r2.equals("V1") == false) goto L505;
        r3 = 127;
        goto L506
    L368:
        if (r2.equals("Q5") == false) goto L505;
        r3 = 113;
        goto L506
    L371:
        if (r2.equals("C1") == false) goto L505;
        r3 = 20;
        goto L506
    L374:
        if (r2.equals("woods_fn") == false) goto L505;
        r3 = 134;
        goto L506
    L377:
        if (r2.equals("ELUGA_A3_Pro") == false) goto L505;
        r3 = 31;
        goto L506
    L380:
        if (r2.equals("Z12_PRO") == false) goto L505;
        r3 = 138;
        goto L506
    L383:
        if (r2.equals("BLACK-1X") == false) goto L505;
        r3 = 17;
        goto L506
    L386:
        if (r2.equals("taido_row") == false) goto L505;
        r3 = 121;
        goto L506
    L389:
        if (r2.equals("Pixi4-7_3G") == false) goto L505;
        r3 = 105;
        goto L506
    L392:
        if (r2.equals("GIONEE_GBL7360") == false) goto L505;
        r3 = 53;
        goto L506
    L395:
        if (r2.equals("GiONEE_CBL7513") == false) goto L505;
        r3 = 51;
        goto L506
    L398:
        if (r2.equals("OnePlus5T") == false) goto L505;
        r3 = 91;
        goto L506
    L401:
        if (r2.equals("whyred") == false) goto L505;
        r3 = 132;
        goto L506
    L404:
        if (r2.equals("watson") == false) goto L505;
        r3 = 131;
        goto L506
    L407:
        if (r2.equals("SVP-DTV15") == false) goto L505;
        r3 = 119;
        goto L506
    L410:
        if (r2.equals("A7000-a") == false) goto L505;
        r3 = 9;
        goto L506
    L413:
        if (r2.equals("nicklaus_f") == false) goto L505;
        r3 = 88;
        goto L506
    L416:
        if (r2.equals("tcl_eu") == false) goto L505;
        r3 = 126;
        goto L506
    L419:
        if (r2.equals("ELUGA_Ray_X") == false) goto L505;
        r3 = 34;
        goto L506
    L422:
        if (r2.equals("s905x018") == false) goto L505;
        r3 = 120;
        goto L506
    L425:
        if (r2.equals("A10-70L") == false) goto L505;
        r3 = 6;
        goto L506
    L428:
        if (r2.equals("A10-70F") == false) goto L505;
        r3 = 5;
        goto L506
    L431:
        if (r2.equals("namath") == false) goto L505;
        r3 = 87;
        goto L506
    L434:
        if (r2.equals("Slate_Pro") == false) goto L505;
        r3 = 118;
        goto L506
    L437:
        if (r2.equals("iris60") == false) goto L505;
        r3 = 70;
        goto L506
    L440:
        if (r2.equals("BRAVIA_ATV2") == false) goto L505;
        r3 = 18;
        goto L506
    L443:
        if (r2.equals("GiONEE_GBL7319") == false) goto L505;
        r3 = 52;
        goto L506
    L446:
        if (r2.equals("panell_dt") == false) goto L505;
        r3 = 99;
        goto L506
    L449:
        if (r2.equals("panell_ds") == false) goto L505;
        r3 = 98;
        goto L506
    L452:
        if (r2.equals("panell_dl") == false) goto L505;
        r3 = 97;
        goto L506
    L455:
        if (r2.equals("vernee_M5") == false) goto L505;
        r3 = 130;
        goto L506
    L458:
        if (r2.equals("pacificrim") == false) goto L505;
        r3 = 95;
        goto L506
    L461:
        if (r2.equals("Phantom6") == false) goto L505;
        r3 = 104;
        goto L506
    L464:
        if (r2.equals("ComioS1") == false) goto L505;
        r3 = 21;
        goto L506
    L467:
        if (r2.equals("XT1663") == false) goto L505;
        r3 = 137;
        goto L506
    L470:
        if (r2.equals("RAIJIN") == false) goto L505;
        r3 = 116;
        goto L506
    L473:
        if (r2.equals("AquaPowerM") == false) goto L505;
        r3 = 13;
        goto L506
    L476:
        if (r2.equals("PGN611") == false) goto L505;
        r3 = 103;
        goto L506
    L479:
        if (r2.equals("PGN610") == false) goto L505;
        r3 = 102;
        goto L506
    L482:
        if (r2.equals("PGN528") == false) goto L505;
        r3 = 101;
        goto L506
    L485:
        if (r2.equals("NX573J") == false) goto L505;
        r3 = 90;
        goto L506
    L488:
        if (r2.equals("NX541J") == false) goto L505;
        r3 = 89;
        goto L506
    L491:
        if (r2.equals("CP8676_I02") == false) goto L505;
        r3 = 22;
        goto L506
    L494:
        if (r2.equals("K50a40") == false) goto L505;
        r3 = 74;
        goto L506
    L497:
        if (r2.equals("GIONEE_SWW1631") == false) goto L505;
        r3 = 56;
        goto L506
    L500:
        if (r2.equals("GIONEE_SWW1627") == false) goto L505;
        r3 = 55;
        goto L506
    L503:
        if (r2.equals("GIONEE_SWW1609") == false) goto L505;
        r3 = 54;
        goto L506
    L52:
        if (r14.equals("AFTEUFF014") == false) goto L78;
        r15 = 5;
        goto L79
    L55:
        if (r14.equals("AFTSO001") == false) goto L78;
        r15 = 8;
        goto L79
    L58:
        if (r14.equals("AFTEU014") == false) goto L78;
        r15 = 4;
        goto L79
    L61:
        if (r14.equals("AFTEU011") == false) goto L78;
        r15 = 3;
        goto L79
    L64:
        if (r14.equals("AFTR") == false) goto L78;
        r15 = 2;
        goto L79
    L67:
        if (r14.equals("AFTN") == false) goto L78;
        r15 = 1;
        goto L79
    L70:
        if (r14.equals("AFTA") == false) goto L78;
        r15 = 0;
        goto L79
    L73:
        if (r14.equals("AFTKMST12") == false) goto L78;
        r15 = 7;
        goto L79
    L76:
        if (r14.equals("AFTJMST12") == false) goto L78;
        r15 = 6;
        goto L79
    L45:
        if ("HWEML".equals(zzgd.zzb) == false) goto L47;
    L516:
        monitor-exit(zzabj.class);     // Catch: Throwable -> L519
        return zzd;
    }

    private static List zzaR(Context r3, zztx r4, zzan r5, boolean r6, boolean r7) throws zzud {
        String r0 = r5.zzn;
        if (r0 != null) goto L7;
        return zzgbc.zzm();
    L7:
        if (zzgd.zza < 26) goto L16;
        if ("video/dolby-vision".equals(r0) == false) goto L16;
        if (zzabh.zza(r3) == true) goto L16;
        List r8 = zzuj.zzd(r4, r5, r6, r7);
        if (r8.isEmpty() == true) goto L16;
        return r8;
    L16:
        return zzuj.zzf(r4, r5, r6, r7);
    }

    private final void zzaS() {
        zzdv r0 = this.zzA;
        if (r0 == null) goto L6;
        this.zzg.zzt(r0);
        return;
    }

    @RequiresNonNull
    private final void zzaT() {
        this.zzg.zzq(this.zzn);
        this.zzq = true;
    }

    private final void zzaU() {
        Surface r0 = this.zzn;
        zzabm r1 = this.zzp;
        if (r0 != r1) goto L5;
        this.zzn = null;
    L5:
        if (r1 == null) goto L8;
        r1.release();
        this.zzp = null;
        return;
    }

    private final boolean zzaV(zztp r5) {
        if (zzgd.zza >= 23) goto L5;
    L12:
        return false;
    L5:
        if (zzaQ(r5.zza) == true) goto L12;
        if (r5.zzf == true) goto L9;
        return true;
    L9:
        if (zzabm.zzb(this.zze) == false) goto L12;
        return true;
    }

    public static int zzad(zztp r10, zzan r11) {
        int r0 = r11.zzs;
        int r1 = r11.zzt;
        if (r0 == (-1)) goto L60;
        if (r1 == (-1)) goto L60;
        String r3 = r11.zzn;
        r3.getClass();
        byte r5 = 2;
        if ("video/dolby-vision".equals(r3) == false) goto L16;
        Pair r12 = zzuj.zza(r11);
        if (r12 == null) goto L15;
        int r13 = ((Integer) r12.first).intValue();
        if (r13 == 512) goto L14;
        if (r13 == 1) goto L14;
        if (r13 != 2) goto L15;
    L14:
        r3 = "video/avc";
    L15:
        r3 = "video/hevc";
    L16:
        int r9 = 4;
        switch(r3.hashCode()) {
            case -1664118616: goto L38;
            case -1662735862: goto L35;
            case -1662541442: goto L32;
            case 1187890754: goto L29;
            case 1331836730: goto L26;
            case 1599127256: goto L23;
            case 1599127257: goto L20;
            default: goto L40;
        };
    L40:
        r5 = -1;
    L41:
        switch(r5) {
            case 0: goto L59;
            case 1: goto L59;
            case 2: goto L59;
            case 3: goto L59;
            case 4: goto L57;
            case 5: goto L44;
            case 6: goto L43;
            default: goto L60;
        };
    L43:
        r9 = 8;
        goto L59
    L44:
        String r14 = zzgd.zzd;
        if ("BRAVIA 4K 2015".equals(r14) == true) goto L60;
        if ("Amazon".equals(zzgd.zzc) == false) goto L55;
        if ("KFSOWI".equals(r14) == true) goto L60;
        if ("AFTS".equals(r14) == false) goto L55;
        if (r10.zzf == true) goto L60;
    L55:
        return ((((r0 + 15) / 16) * ((r1 + 15) / 16)) * 768) / 4;
    L57:
        return Math.max(2097152, ((r0 * r1) * 3) / 4);
    L59:
        return ((r0 * r1) * 3) / r9;
    L20:
        if (r3.equals("video/x-vnd.on2.vp9") == false) goto L40;
        r5 = 6;
        goto L41
    L23:
        if (r3.equals("video/x-vnd.on2.vp8") == false) goto L40;
        r5 = 3;
        goto L41
    L26:
        if (r3.equals("video/avc") == false) goto L40;
        r5 = 5;
        goto L41
    L29:
        if (r3.equals("video/mp4v-es") == false) goto L40;
        r5 = 1;
        goto L41
    L32:
        if (r3.equals("video/hevc") == false) goto L40;
        r5 = 4;
        goto L41
    L35:
        if (r3.equals("video/av01") == false) goto L40;
    L38:
        if (r3.equals("video/3gpp") == false) goto L40;
        r5 = 0;
    L60:
        return -1;
    }

    protected static int zzae(zztp r3, zzan r4) {
        if (r4.zzo == (-1)) goto L10;
        int r5 = r4.zzp.size();
        int r0 = 0;
        int r1 = 0;
    L5:
        if (r0 >= r5) goto L8;
        r1 = r1 + ((byte[]) r4.zzp.get(r0)).length;
        r0 = r0 + 1;
        goto L5
    L8:
        return r4.zzo + r1;
    L10:
        return zzad(r3, r4);
    }

    static /* bridge */ /* synthetic */ Surface zzah(zzabj r0) {
        return r0.zzn;
    }

    static /* bridge */ /* synthetic */ void zzai(zzabj r0) {
        r0.zzaT();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzA() {
        if (this.zzF == null) goto L6;
        this.zzf.zzn();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzC() {
        super.zzC();     // Catch: Throwable -> L8
        this.zzC = false;
        if (this.zzp == null) goto L16;
        zzaU();
        return;
    L16:
        return;
    L8:
        th = move-exception;
        this.zzC = false;
        if (this.zzp == null) goto L13;
        zzaU();
    L13:
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzD() {
        this.zzt = 0;
        zzh();
        this.zzs = SystemClock.elapsedRealtime();
        this.zzw = 0;
        this.zzx = 0;
        this.zzi.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzE() {
        if (this.zzt <= 0) goto L5;
        zzh();
        long r2 = SystemClock.elapsedRealtime();
        long r4 = r2 - this.zzs;
        this.zzg.zzd(this.zzt, r4);
        this.zzt = 0;
        this.zzs = r2;
    L5:
        int r0 = this.zzx;
        if (r0 == 0) goto L8;
        this.zzg.zzr(this.zzw, r0);
        this.zzw = 0;
        this.zzx = 0;
    L8:
        this.zzi.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmn
    public final void zzM(float r1, float r2) throws zzjh {
        super.zzM(r1, r2);
        this.zzi.zzn(r1);
        zzacm r3 = this.zzF;
        if (r3 == null) goto L6;
        zzabc.zzi(((zzaba) r3).zza, r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzmn, com.google.android.gms.internal.ads.zzmp
    public final String zzU() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zzmn
    @CallSuper
    public final void zzV(long r2, long r4) throws zzjh {
        super.zzV(r2, r4);
        zzacm r0 = this.zzF;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzh(r2, r4);     // Catch: zzacl -> L6
        return;
    L6:
        e = move-exception;
        throw zzi(e, e.zza, false, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE);
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zzmn
    public final boolean zzW() {
        if (super.zzW() == true) goto L5;
        return false;
    L5:
        if (this.zzF != null) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zzmn
    public final boolean zzX() {
        boolean r2 = false;
        if (super.zzX() == true) goto L5;
    L8:
        if (r2 == false) goto L18;
        zzabm r0 = this.zzp;
        if (r0 == null) goto L14;
        if (this.zzn != r0) goto L14;
    L16:
        return true;
    L14:
        if (zzaw() == null) goto L16;
    L18:
        return this.zzi.zzo(r2);
    L5:
        if (this.zzF != null) goto L8;
        r2 = true;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final float zzZ(float r5, zzan r6, zzan[] r7) {
        int r0 = 0;
        float r1 = -1.0f;
    L4:
        if (r0 >= r7.length) goto L10;
        float r2 = r7[r0].zzu;
        if (r2 == (-1.0f)) goto L8;
        r1 = Math.max(r1, r2);
    L8:
        r0 = r0 + 1;
        goto L4
    L10:
        if (r1 != (-1.0f)) goto L13;
        return -1.0f;
    L13:
        return r1 * r5;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @CallSuper
    protected final void zzaA(long r1) {
        super.zzaA(r1);
        this.zzv--;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @CallSuper
    protected final void zzaB(zzin r1) throws zzjh {
        this.zzv++;
        int r2 = zzgd.zza;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @CallSuper
    protected final void zzaC(zzan r4) throws zzjh {
        if (this.zzB == true) goto L5;
    L19:
        this.zzC = true;
        return;
    L5:
        if (this.zzC == true) goto L19;
        zzacm r0 = this.zzf.zzd();
        this.zzF = r0;
        r0.zzf(r4, zzh());     // Catch: zzacl -> L16
        this.zzF.zzi(new zzabg(this), zzggk.zzb());
        zzabn r5 = this.zzE;
        if (r5 == null) goto L11;
        zzabc.zzj(((zzaba) this.zzF).zza, r5);
    L11:
        this.zzF.zzj(zzau());
        Surface r6 = this.zzn;
        if (r6 == null) goto L19;
        zzfv r1 = this.zzo;
        if (r1 == null) goto L19;
        this.zzf.zzq(r6, r1);
    L16:
        e = move-exception;
        throw zzi(e, r4, false, 7000);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @CallSuper
    protected final void zzaE() {
        super.zzaE();
        this.zzv = 0;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final boolean zzaK(zztp r2) {
        if (this.zzn == null) goto L5;
        return true;
    L5:
        if (zzaV(r2) == true) goto L11;
        return false;
    L11:
        return true;
    }

    protected final void zzaM(zztm r1, int r2, long r3) {
        Trace.beginSection("skipVideoBuffer");
        r1.zzn(r2, false);
        Trace.endSection();
        this.zza.zzf++;
    }

    protected final void zzaN(int r3, int r4) {
        zzix r0 = this.zza;
        r0.zzh += r3;
        int r5 = r3 + r4;
        r0.zzg += r5;
        this.zzt += r5;
        int r6 = this.zzu + r5;
        this.zzu = r6;
        r0.zzi = Math.max(r6, r0.zzi);
    }

    protected final void zzaO(long r4) {
        zzix r0 = this.zza;
        r0.zzk += r4;
        r0.zzl++;
        this.zzw += r4;
        this.zzx++;
    }

    protected final boolean zzaP(long r2, boolean r4) throws zzjh {
        int r3 = zzd(r2);
        if (r3 != 0) goto L7;
        return false;
    L7:
        if (r4 == false) goto L9;
        zzix r5 = this.zza;
        r5.zzd += r3;
        r5.zzf += this.zzv;
    L10:
        zzaG();
        zzacm r6 = this.zzF;
        if (r6 == null) goto L13;
        r6.zze();
    L13:
        return true;
    L9:
        this.zza.zzj++;
        zzaN(r3, this.zzv);
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final int zzaa(zztx r11, zzan r12) throws zzud {
        boolean r0 = zzcg.zzh(r12.zzn);
        int r1 = TJ.FLAG_FORCESSE3;
        if (r0 == true) goto L5;
        return TJ.FLAG_FORCESSE3;
    L5:
        int r2 = 1;
        int r3 = 0;
        if (r12.zzq == null) goto L8;
        boolean r4 = true;
    L9:
        List r5 = zzaR(this.zze, r11, r12, r4, false);
        if (r4 == false) goto L15;
        if (r5.isEmpty() == false) goto L15;
        r5 = zzaR(this.zze, r11, r12, false, false);
    L15:
        if (r5.isEmpty() == true) goto L21;
        if (zztv.zzaL(r12) == true) goto L22;
        r2 = 2;
        goto L21
    L22:
        zztp r6 = (zztp) r5.get(0);
        boolean r7 = r6.zze(r12);
        if (r7 == true) goto L31;
        int r8 = 1;
    L26:
        if (r8 >= r5.size()) goto L31;
        zztp r9 = (zztp) r5.get(r8);
        if (r9.zze(r12) == true) goto L29;
        r8 = r8 + 1;
        goto L26
    L29:
        r6 = r9;
        boolean r10 = false;
        r7 = true;
    L32:
        if (true == r7) goto L34;
        int r13 = 3;
    L36:
        if (true == r6.zzf(r12)) goto L38;
        int r14 = 8;
    L40:
        if (true == r6.zzg) goto L42;
        int r15 = 0;
    L43:
        if (true == r10) goto L46;
        r1 = 0;
    L46:
        if (zzgd.zza >= 26) goto L48;
    L52:
        if (r7 == false) goto L61;
        List r16 = zzaR(this.zze, r11, r12, r4, true);
        if (r16.isEmpty() == true) goto L61;
        zztp r17 = (zztp) zzuj.zzg(r16, r12).get(0);
        if (r17.zze(r12) == false) goto L61;
        if (r17.zzf(r12) == false) goto L61;
        r3 = 32;
    L61:
        return (((r13 | r14) | r3) | r15) | r1;
    L48:
        if ("video/dolby-vision".equals(r12.zzn) == false) goto L52;
        if (zzabh.zza(this.zze) == true) goto L52;
        r1 = 256;
        goto L52
    L42:
        r15 = 64;
        goto L43
    L38:
        r14 = 16;
        goto L40
    L34:
        r13 = 4;
    L31:
        r10 = true;
    L21:
        return r2 | TJ.FLAG_FORCESSE3;
    L8:
        r4 = false;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final zziy zzab(zztp r9, zzan r10, zzan r11) {
        zziy r0 = r9.zzb(r10, r11);
        int r1 = r0.zze;
        zzabi r2 = this.zzk;
        r2.getClass();
        if (r11.zzs <= r2.zza) goto L5;
    L6:
        r1 = r1 | 256;
    L8:
        if (zzae(r9, r11) <= r2.zzc) goto L10;
        r1 = r1 | 64;
    L10:
        String r3 = r9.zza;
        if (r1 == 0) goto L13;
        int r7 = r1;
        int r6 = 0;
    L15:
        return new zziy(r3, r10, r11, r6, r7);
    L13:
        r6 = r0.zzd;
        r7 = 0;
        goto L15
    L5:
        if (r11.zzt <= r2.zzb) goto L8;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @Nullable
    protected final zziy zzac(zzlj r3) throws zzjh {
        zziy r0 = super.zzac(r3);
        zzan r4 = r3.zza;
        r4.getClass();
        this.zzg.zzf(r4, r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final zztk zzaf(zztp r20, zzan r21, @Nullable MediaCrypto r22, float r23) {
        zzabm r4 = this.zzp;
        if (r4 != null) goto L5;
    L7:
        String r5 = r20.zzc;
        zzan[] r6 = zzT();
        int r7 = r21.zzs;
        int r8 = r21.zzt;
        int r9 = zzae(r20, r21);
        int r10 = r6.length;
        if (r10 != 1) goto L14;
        if (r9 == (-1)) goto L13;
        int r11 = zzad(r20, r21);
        if (r11 == (-1)) goto L13;
        r9 = Math.min((int) (r9 * 1.5f), r11);
    L13:
        String r16 = r5;
    L69:
        zzabi r3 = new zzabi(r7, r8, r9);
        this.zzk = r3;
        boolean r12 = this.zzh;
        MediaFormat r13 = new MediaFormat();
        r13.setString("mime", r16);
        r13.setInteger("width", r21.zzs);
        r13.setInteger("height", r21.zzt);
        zzfn.zzb(r13, r21.zzp);
        float r14 = r21.zzu;
        if (r14 == (-1.0f)) goto L72;
        r13.setFloat("frame-rate", r14);
    L72:
        zzfn.zza(r13, "rotation-degrees", r21.zzv);
        zzt r15 = r21.zzz;
        if (r15 == null) goto L78;
        zzfn.zza(r13, "color-transfer", r15.zzf);
        zzfn.zza(r13, "color-standard", r15.zzd);
        zzfn.zza(r13, "color-range", r15.zze);
        byte[] r17 = r15.zzg;
        if (r17 == null) goto L78;
        r13.setByteBuffer("hdr-static-info", ByteBuffer.wrap(r17));
    L78:
        if ("video/dolby-vision".equals(r21.zzn) == false) goto L82;
        Pair r18 = zzuj.zza(r21);
        if (r18 == null) goto L82;
        zzfn.zza(r13, "profile", ((Integer) r18.first).intValue());
    L82:
        r13.setInteger("max-width", r3.zza);
        r13.setInteger("max-height", r3.zzb);
        zzfn.zza(r13, "max-input-size", r3.zzc);
        if (zzgd.zza < 23) goto L87;
        r13.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (r23 == (-1.0f)) goto L87;
        r13.setFloat("operating-rate", r23);
    L87:
        if (r12 == false) goto L90;
        r13.setInteger("no-post-process", 1);
        r13.setInteger("auto-frc", 0);
    L90:
        if (this.zzn == null) goto L92;
    L99:
        zzacm r19 = this.zzF;
        if (r19 != null) goto L102;
    L104:
        boolean r24 = false;
    L106:
        if (this.zzF == null) goto L108;
        zzeq.zzf(r24);
        zzeq.zzb(null);
        throw null;
    L108:
        return zztk.zzb(r20, r13, r21, this.zzn, null);
    L102:
        if (r19.zzl() == true) goto L104;
        r24 = false;
        r13.setInteger("allow-frame-drop", 0);
        goto L106
    L92:
        if (zzaV(r20) == false) goto L98;
        if (this.zzp != null) goto L96;
        this.zzp = zzabm.zza(this.zze, r20.zzf);
    L96:
        this.zzn = this.zzp;
        goto L99
    L98:
        throw new IllegalStateException();
    L14:
        int r110 = 0;
        boolean r111 = false;
    L15:
        if (r110 >= r10) goto L32;
        zzan r112 = r6[r110];
        if (r21.zzz == null) goto L22;
        if (r112.zzz != null) goto L22;
        zzal r113 = r112.zzb();
        r113.zzA(r21.zzz);
        r112 = r113.zzad();
    L22:
        if (r20.zzb(r21, r112).zzd == 0) goto L31;
        int r114 = r112.zzs;
        if (r114 != (-1)) goto L26;
    L29:
        boolean r115 = true;
    L30:
        r111 = r111 | r115;
        r7 = Math.max(r7, r114);
        r8 = Math.max(r8, r112.zzt);
        r9 = Math.max(r9, zzae(r20, r112));
        goto L31
    L26:
        if (r112.zzt == (-1)) goto L29;
        r115 = false;
    L31:
        r110 = r110 + 1;
        goto L15
    L32:
        if (r111 == false) goto L13;
        zzfk.zzf("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + r7 + "x" + r8);
        int r25 = r21.zzt;
        int r116 = r21.zzs;
        if (r25 <= r116) goto L36;
        boolean r117 = true;
    L37:
        if (r117 == false) goto L39;
        int r118 = r25;
    L41:
        if (true != r117) goto L43;
        r25 = r116;
    L43:
        int[] r119 = zzb;
        int r120 = 0;
    L45:
        if (r120 >= 9) goto L65;
        float r121 = r25;
        float r26 = r118;
        r16 = r5;
        int r27 = r119[r120];
        int[] r122 = r119;
        float r123 = r27;
        if (r27 <= r118) goto L66;
        int r28 = (int) (r123 * (r121 / r26));
        if (r28 <= r25) goto L66;
        int r124 = zzgd.zza;
        if (true == r117) goto L54;
        int r125 = r27;
    L55:
        if (true == r117) goto L58;
        r27 = r28;
    L58:
        Point r29 = r20.zza(r125, r27);
        float r30 = r21.zzu;
        if (r29 == null) goto L63;
        int r126 = r25;
        if (r20.zzg(r29.x, r29.y, r30) == false) goto L64;
    L67:
        if (r29 == null) goto L69;
        r7 = Math.max(r7, r29.x);
        r8 = Math.max(r8, r29.y);
        zzal r31 = r21.zzb();
        r31.zzac(r7);
        r31.zzI(r8);
        r9 = Math.max(r9, zzad(r20, r31.zzad()));
        zzfk.zzf("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + r7 + "x" + r8);
    L64:
        r120 = r120 + 1;
        r5 = r16;
        r119 = r122;
        r25 = r126;
        goto L45
    L63:
        r126 = r25;
        goto L64
    L54:
        r125 = r28;
    L66:
        r29 = null;
        goto L67
    L65:
        r16 = r5;
        goto L66
    L39:
        r118 = r116;
        goto L41
    L36:
        r117 = false;
        goto L37
    L5:
        if (r4.zza == r20.zzf) goto L7;
        zzaU();
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final List zzag(zztx r2, zzan r3, boolean r4) throws zzud {
        return zzuj.zzg(zzaR(this.zze, r2, r3, false, false), r3);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    protected final void zzaj(zzin r8) throws zzjh {
        if (this.zzm == false) goto L25;
        ByteBuffer r9 = r8.zzf;
        r9.getClass();
        if (r9.remaining() < 7) goto L19;
        byte r0 = r9.get();
        short r1 = r9.getShort();
        short r2 = r9.getShort();
        byte r3 = r9.get();
        byte r4 = r9.get();
        r9.position(0);
        if (r0 == (-75)) goto L10;
        return;
    L10:
        if (r1 == 60) goto L12;
        return;
    L12:
        if (r2 == 1) goto L14;
        return;
    L14:
        if (r3 != 4) goto L23;
        if (r4 == 0) goto L17;
        if (r4 == 1) goto L17;
        return;
    L17:
        byte[] r5 = new byte[r9.remaining()];
        r9.get(r5);
        r9.position(0);
        zztm r10 = zzaw();
        r10.getClass();
        Bundle r6 = new Bundle();
        r6.putByteArray("hdr10-plus-info", r5);
        r10.zzp(r6);
        return;
    L23:
        return;
    L19:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzak(Exception r3) {
        zzfk.zzd("MediaCodecVideoRenderer", "Video codec error", r3);
        this.zzg.zzs(r3);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzal(String r7, zztk r8, long r9, long r11) {
        this.zzg.zza(r7, r9, r11);
        this.zzl = zzaQ(r7);
        zztp r10 = zzay();
        r10.getClass();
        boolean r12 = false;
        if (zzgd.zza >= 29) goto L5;
    L12:
        this.zzm = r12;
        return;
    L5:
        if ("video/x-vnd.on2.vp9".equals(r10.zzb) == false) goto L12;
        MediaCodecInfo.CodecProfileLevel[] r13 = r10.zzh();
        int r14 = r13.length;
        int r15 = 0;
    L7:
        if (r15 >= r14) goto L12;
        if (r13[r15].profile == 16384) goto L10;
        r15 = r15 + 1;
        goto L7
    L10:
        r12 = true;
        goto L12
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzam(String r2) {
        this.zzg.zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzan(zzan r9, @Nullable MediaFormat r10) {
        zztm r0 = zzaw();
        if (r0 == null) goto L5;
        r0.zzq(this.zzr);
    L5:
        r10.getClass();
        if (r10.containsKey("crop-right") == true) goto L8;
    L14:
        boolean r1 = false;
    L15:
        if (r1 == false) goto L17;
        int r2 = (r10.getInteger("crop-right") - r10.getInteger("crop-left")) + 1;
    L18:
        if (r1 == false) goto L20;
        int r3 = (r10.getInteger("crop-bottom") - r10.getInteger("crop-top")) + 1;
    L21:
        float r11 = r9.zzw;
        int r4 = zzgd.zza;
        int r5 = r9.zzv;
        if (r5 != 90) goto L24;
    L25:
        r11 = 1.0f / r11;
        int r7 = r3;
        r3 = r2;
        r2 = r7;
    L26:
        this.zzz = new zzdv(r2, r3, 0, r11);
        this.zzi.zzl(r9.zzu);
        zzacm r6 = this.zzF;
        if (r6 == null) goto L30;
        zzal r12 = r9.zzb();
        r12.zzac(r2);
        r12.zzI(r3);
        r12.zzW(0);
        r12.zzT(r11);
        r6.zzg(1, r12.zzad());
        return;
    L30:
        return;
    L24:
        if (r5 != 270) goto L26;
    L20:
        r3 = r10.getInteger("height");
        goto L21
    L17:
        r2 = r10.getInteger("width");
        goto L18
    L8:
        if (r10.containsKey("crop-left") == false) goto L14;
        if (r10.containsKey("crop-bottom") == false) goto L14;
        if (r10.containsKey("crop-top") == false) goto L14;
        r1 = true;
        goto L15
    }

    @RequiresApi
    protected final void zzao(zztm r1, int r2, long r3, long r5) {
        Trace.beginSection("releaseOutputBuffer");
        r1.zzm(r2, r5);
        Trace.endSection();
        this.zza.zze++;
        this.zzu = 0;
        if (this.zzF != null) goto L15;
        zzdv r4 = this.zzz;
        if (r4.equals(zzdv.zza) == true) goto L10;
        if (r4.equals(this.zzA) == true) goto L10;
        this.zzA = r4;
        this.zzg.zzt(r4);
    L10:
        if (this.zzi.zzp() == true) goto L12;
        return;
    L12:
        if (this.zzn == null) goto L17;
        zzaT();
        return;
    L17:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzap() {
        this.zzi.zzf();
        this.zzf.zzd().zzj(zzau());
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final boolean zzar(long r19, long r21, @Nullable zztm r23, @Nullable ByteBuffer r24, int r25, int r26, int r27, long r28, boolean r30, boolean r31, zzan r32) throws zzjh {
        r23.getClass();
        long r12 = r28 - zzau();
        int r3 = this.zzi.zza(r28, r19, r21, zzav(), r31, this.zzj);
        if (r30 == false) goto L9;
        if (r31 == true) goto L9;
        zzaM(r23, r25, r12);
        return true;
    L9:
        if (this.zzn == this.zzp) goto L11;
    L16:
        zzacm r7 = this.zzF;
        if (r7 != null) goto L46;
        if (r3 == 0) goto L44;
        if (r3 != 1) goto L30;
        zzabo r4 = this.zzj;
        long r8 = r4.zzd();
        long r9 = r4.zzc();
        int r5 = zzgd.zza;
        if (r8 != this.zzy) goto L41;
        zzaM(r23, r25, r12);
    L42:
        zzaO(r9);
        this.zzy = r8;
        return true;
    L41:
        zzao(r23, r25, r12, r8);
        goto L42
    L30:
        if (r3 != 2) goto L32;
        Trace.beginSection("dropVideoBuffer");
        r23.zzn(r25, false);
        Trace.endSection();
        zzaN(0, 1);
        zzaO(this.zzj.zzc());
        return true;
    L32:
        if (r3 == 3) goto L34;
    L33:
        return false;
    L34:
        zzaM(r23, r25, r12);
        zzaO(this.zzj.zzc());
        return true;
    L44:
        zzh();
        long r10 = System.nanoTime();
        int r6 = zzgd.zza;
        zzao(r23, r25, r12, r10);
        zzaO(this.zzj.zzc());
        return true;
    L46:
        r7.zzh(r19, r21);     // Catch: zzacl -> L24
        long r11 = this.zzF.zzd(r12, r31);
        if (r11 == (-9223372036854775807L)) goto L33;
        int r13 = zzgd.zza;
        zzao(r23, r25, r12, r11);
        return true;
    L24:
        e = move-exception;
        throw zzi(e, e.zza, false, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE);
    L11:
        if (this.zzF != null) goto L16;
        if (this.zzj.zzc() >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L33;
        zzaM(r23, r25, r12);
        zzaO(this.zzj.zzc());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final int zzat(zzin r1) {
        int r2 = zzgd.zza;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final zzto zzax(Throwable r3, @Nullable zztp r4) {
        return new zzabf(r3, r4, this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmn
    public final void zzs() {
        this.zzi.zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.gms.internal.ads.zztm] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.google.android.gms.internal.ads.zzacn] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.google.android.gms.internal.ads.zzabq] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.google.android.gms.internal.ads.zzabm] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmi
    public final void zzt(int r6, @Nullable Object r7) throws zzjh {
        if (r6 == 1) goto L44;
        if (r6 != 7) goto L7;
        r7.getClass();
        zzabn r8 = (zzabn) r7;
        this.zzE = r8;
        zzacm r9 = this.zzF;
        if (r9 == null) goto L99;
        zzabc.zzj(((zzaba) r9).zza, r8);
        return;
    L99:
        return;
    L7:
        if (r6 != 10) goto L9;
        r7.getClass();
        int r10 = ((Integer) r7).intValue();
        if (this.zzD == r10) goto L98;
        this.zzD = r10;
        return;
    L98:
        return;
    L9:
        if (r6 != 4) goto L11;
        r7.getClass();
        int r11 = ((Integer) r7).intValue();
        this.zzr = r11;
        zztm r12 = zzaw();
        if (r12 == null) goto L97;
        r12.zzq(r11);
        return;
    L97:
        return;
    L11:
        if (r6 != 5) goto L13;
        zzabq r13 = this.zzi;
        r7.getClass();
        r13.zzj(((Integer) r7).intValue());
        return;
    L13:
        if (r6 != 13) goto L15;
        r7.getClass();
        this.zzf.zzr((List) r7);
        this.zzB = true;
        return;
    L15:
        if (r6 != 14) goto L106;
        r7.getClass();
        zzfv r14 = (zzfv) r7;
        this.zzo = r14;
        if (this.zzF != null) goto L20;
        return;
    L20:
        if (r14.zzb() != 0) goto L22;
        return;
    L22:
        if (r14.zza() == 0) goto L95;
        Surface r15 = this.zzn;
        if (r15 == null) goto L96;
        this.zzf.zzq(r15, r14);
        return;
    L96:
        return;
    L95:
        return;
    L106:
        return;
    L44:
        if ((r7 instanceof Surface) == false) goto L46;
        ?? r16 = (Surface) r7;
    L47:
        if (r16 != 0) goto L57;
        zzabm r17 = this.zzp;
        if (r17 == null) goto L51;
        r16 = r17;
        goto L57
    L51:
        zztp r18 = zzay();
        if (r18 == null) goto L57;
        if (zzaV(r18) == false) goto L57;
        r16 = zzabm.zza(this.zze, r18.zzf);
        this.zzp = r16;
    L57:
        if (this.zzn == r16) goto L84;
        this.zzn = r16;
        this.zzi.zzm(r16);
        this.zzq = false;
        int r19 = zzcU();
        ?? r2 = zzaw();
        ?? r20 = r16;
        if (r2 == 0) goto L70;
        r20 = r16;
        if (this.zzF != null) goto L70;
        ?? r21 = r16;
        if (zzgd.zza < 23) goto L69;
        if (r16 == 0) goto L68;
        r21 = r16;
        if (this.zzl == true) goto L69;
        r2.zzo(r16);
        r20 = r16;
        goto L70
    L68:
        r21 = 0;
    L69:
        zzaD();
        zzaz();
        r20 = r21;
    L70:
        if (r20 != 0) goto L72;
    L80:
        this.zzA = null;
        if (this.zzF == null) goto L101;
        this.zzf.zzk();
        return;
    L101:
        return;
    L72:
        if (r20 == this.zzp) goto L80;
        zzaS();
        if (r19 != 2) goto L77;
        this.zzi.zzc(true);
    L77:
        if (this.zzF == null) goto L100;
        this.zzf.zzq(r20, zzfv.zza);
        return;
    L100:
        return;
    L84:
        if (r16 != 0) goto L86;
        return;
    L86:
        if (r16 == this.zzp) goto L103;
        zzaS();
        Surface r22 = this.zzn;
        if (r22 != null) goto L90;
        return;
    L90:
        if (this.zzq == false) goto L105;
        this.zzg.zzq(r22);
        return;
    L105:
        return;
    L103:
        return;
    L46:
        r16 = 0;
        goto L47
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzw() {
        this.zzA = null;
        this.zzi.zzd();
        this.zzq = false;
        super.zzw();     // Catch: Throwable -> L6
        this.zzg.zzc(this.zza);
        this.zzg.zzt(zzdv.zza);
        return;
    L6:
        th = move-exception;
        this.zzg.zzc(this.zza);
        this.zzg.zzt(zzdv.zza);
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzx(boolean r2, boolean r3) throws zzjh {
        super.zzx(r2, r3);
        zzm();
        this.zzg.zze(this.zza);
        this.zzi.zze(r3);
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzy() {
        this.zzi.zzk(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzz(long r2, boolean r4) throws zzjh {
        this.zzf.zzd().zze();
        super.zzz(r2, r4);
        this.zzi.zzi();
        if (r4 == false) goto L5;
        this.zzi.zzc(false);
    L5:
        this.zzu = 0;
    }
}
