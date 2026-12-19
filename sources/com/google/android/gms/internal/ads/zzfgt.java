package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgt {
    public final String zzA;
    public final zzcac zzB;
    public final String zzC;
    public final JSONObject zzD;
    public final JSONObject zzE;
    public final String zzF;
    public final String zzG;
    public final String zzH;
    public final String zzI;
    public final String zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final int zzR;
    public final int zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final String zzV;
    public final zzfhr zzW;
    public final boolean zzX;
    public final boolean zzY;
    public final int zzZ;
    public final List zza;
    public final String zzaa;
    public final int zzab;
    public final String zzac;
    public final boolean zzad;
    public final zzbvm zzae;

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzs zzaf;
    public final String zzag;
    public final boolean zzah;
    public final JSONObject zzai;
    public final boolean zzaj;
    public final JSONObject zzak;
    public final boolean zzal;

    @Nullable
    public final String zzam;
    public final boolean zzan;
    public final String zzao;
    public final String zzap;
    public final String zzaq;
    public final boolean zzar;
    public final boolean zzas;
    public final int zzat;
    public final String zzau;
    public final List zzav;
    public final boolean zzaw;
    public final Map zzax;
    public final int zzb;
    public final List zzc;
    public final List zzd;
    public final List zze;
    public final int zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final List zzj;
    public final String zzk;
    public final String zzl;

    @Nullable
    public final zzbyt zzm;
    public final List zzn;
    public final List zzo;
    public final List zzp;
    public final List zzq;
    public final int zzr;
    public final List zzs;

    @Nullable
    public final zzfgy zzt;
    public final List zzu;
    public final List zzv;
    public final JSONObject zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    zzfgt(JsonReader r84) throws IllegalStateException, IOException, JSONException, NumberFormatException {
        List r1 = Collections.emptyList();
        List r2 = Collections.emptyList();
        List r3 = Collections.emptyList();
        List r4 = Collections.emptyList();
        List r5 = Collections.emptyList();
        List r6 = Collections.emptyList();
        List r7 = Collections.emptyList();
        List r8 = Collections.emptyList();
        List r9 = Collections.emptyList();
        List r10 = Collections.emptyList();
        List r11 = Collections.emptyList();
        List r12 = Collections.emptyList();
        List r13 = Collections.emptyList();
        List r14 = Collections.emptyList();
        JSONObject r15 = new JSONObject();
        JSONObject r16 = new JSONObject();
        JSONObject r17 = new JSONObject();
        JSONObject r18 = new JSONObject();
        JSONObject r19 = new JSONObject();
        JSONObject r20 = new JSONObject();
        zzgbc r21 = zzgbc.zzm();
        zzgbc r22 = zzgbc.zzm();
        HashMap r23 = new HashMap();
        r84.beginObject();
        JSONObject r28 = r16;
        JSONObject r29 = r17;
        JSONObject r30 = r18;
        JSONObject r31 = r19;
        JSONObject r32 = r20;
        List r33 = r21;
        List r34 = r22;
        Map r35 = r23;
        zzfgy r110 = null;
        zzcac r36 = null;
        zzbvm r37 = null;
        com.google.android.gms.ads.internal.client.zzs r38 = null;
        String r39 = null;
        String r41 = "";
        String r42 = r41;
        String r43 = r42;
        String r44 = r43;
        String r45 = r44;
        String r56 = r45;
        String r60 = r56;
        String r62 = r60;
        String r64 = r62;
        String r66 = r64;
        String r67 = r66;
        String r68 = r67;
        String r69 = r68;
        String r70 = r69;
        String r75 = r70;
        String r76 = r75;
        String r77 = r76;
        String r81 = r77;
        int r40 = 0;
        boolean r46 = false;
        boolean r47 = false;
        boolean r48 = false;
        boolean r49 = false;
        boolean r50 = false;
        boolean r51 = false;
        boolean r52 = false;
        int r53 = -1;
        int r54 = 0;
        boolean r55 = false;
        boolean r57 = false;
        boolean r58 = false;
        int r59 = 0;
        int r61 = -1;
        boolean r63 = false;
        boolean r65 = false;
        boolean r71 = false;
        boolean r72 = false;
        boolean r73 = false;
        boolean r74 = false;
        boolean r78 = false;
        boolean r79 = false;
        int r80 = 0;
        boolean r82 = false;
        List r24 = r11;
        List r25 = r12;
        List r111 = r13;
        List r112 = r14;
        JSONObject r113 = r15;
        zzbyt r114 = null;
        String r115 = r81;
        String r116 = r115;
        int r117 = 0;
        int r118 = 0;
    L4:
        if (r84.hasNext() == false) goto L337;
        String r26 = r84.nextName();
        if (r26 != null) goto L8;
        String r27 = "";
    L10:
        switch(r27.hashCode()) {
            case -2138196627: goto L240;
            case -1980587809: goto L237;
            case -1965512151: goto L234;
            case -1871425831: goto L231;
            case -1843156475: goto L228;
            case -1812055556: goto L225;
            case -1785028569: goto L222;
            case -1776946669: goto L219;
            case -1662989631: goto L216;
            case -1620470467: goto L213;
            case -1550155393: goto L210;
            case -1440104884: goto L207;
            case -1439500848: goto L204;
            case -1428969291: goto L201;
            case -1406227629: goto L198;
            case -1403779768: goto L195;
            case -1375413093: goto L192;
            case -1360811658: goto L189;
            case -1306015996: goto L186;
            case -1303332046: goto L183;
            case -1289032093: goto L180;
            case -1240082064: goto L177;
            case -1234181075: goto L174;
            case -1168140544: goto L171;
            case -1152230954: goto L168;
            case -1146534047: goto L165;
            case -1115838944: goto L162;
            case -1081936678: goto L159;
            case -1078050970: goto L156;
            case -1051269058: goto L153;
            case -982608540: goto L150;
            case -972056451: goto L147;
            case -776859333: goto L144;
            case -570101180: goto L141;
            case -544216775: goto L138;
            case -437057161: goto L135;
            case -404433734: goto L132;
            case -404326515: goto L129;
            case -397704715: goto L126;
            case -388807511: goto L123;
            case -369773488: goto L120;
            case -213449460: goto L117;
            case -213424028: goto L114;
            case -180214626: goto L111;
            case -154616268: goto L108;
            case -29338502: goto L105;
            case 3107: goto L102;
            case 3355: goto L99;
            case 3076010: goto L96;
            case 37109963: goto L93;
            case 63195984: goto L90;
            case 107433883: goto L87;
            case 230323073: goto L84;
            case 418392395: goto L81;
            case 542250332: goto L78;
            case 549176928: goto L75;
            case 597473788: goto L72;
            case 754887508: goto L69;
            case 791122864: goto L66;
            case 805095541: goto L63;
            case 1010584092: goto L60;
            case 1100650276: goto L57;
            case 1141602460: goto L54;
            case 1186014765: goto L51;
            case 1321720943: goto L48;
            case 1422388341: goto L45;
            case 1437255331: goto L42;
            case 1637553475: goto L39;
            case 1638957285: goto L36;
            case 1686319423: goto L33;
            case 1688341040: goto L30;
            case 1799285870: goto L27;
            case 1839650832: goto L24;
            case 1875425491: goto L21;
            case 2068142375: goto L18;
            case 2072888499: goto L15;
            case 2075506442: goto L12;
            default: goto L11;
        };
    L11:
        List r210 = r9;
        List r211 = r10;
    L243:
        byte r83 = -1;
    L244:
        switch(r83) {
            case 0: goto L334;
            case 1: goto L333;
            case 2: goto L332;
            case 3: goto L331;
            case 4: goto L330;
            case 5: goto L329;
            case 6: goto L328;
            case 7: goto L327;
            case 8: goto L326;
            case 9: goto L325;
            case 10: goto L324;
            case 11: goto L323;
            case 12: goto L322;
            case 13: goto L321;
            case 14: goto L320;
            case 15: goto L319;
            case 16: goto L318;
            case 17: goto L317;
            case 18: goto L316;
            case 19: goto L315;
            case 20: goto L314;
            case 21: goto L313;
            case 22: goto L312;
            case 23: goto L311;
            case 24: goto L310;
            case 25: goto L309;
            case 26: goto L308;
            case 27: goto L307;
            case 28: goto L306;
            case 29: goto L305;
            case 30: goto L304;
            case 31: goto L303;
            case 32: goto L302;
            case 33: goto L301;
            case 34: goto L300;
            case 35: goto L299;
            case 36: goto L298;
            case 37: goto L297;
            case 38: goto L296;
            case 39: goto L295;
            case 40: goto L294;
            case 41: goto L293;
            case 42: goto L292;
            case 43: goto L291;
            case 44: goto L290;
            case 45: goto L289;
            case 46: goto L288;
            case 47: goto L287;
            case 48: goto L286;
            case 49: goto L285;
            case 50: goto L283;
            case 51: goto L282;
            case 52: goto L281;
            case 53: goto L280;
            case 54: goto L279;
            case 55: goto L278;
            case 56: goto L277;
            case 57: goto L274;
            case 58: goto L271;
            case 59: goto L268;
            case 60: goto L265;
            case 61: goto L263;
            case 62: goto L262;
            case 63: goto L261;
            case 64: goto L260;
            case 65: goto L259;
            case 66: goto L258;
            case 67: goto L257;
            case 68: goto L256;
            case 69: goto L255;
            case 70: goto L254;
            case 71: goto L253;
            case 72: goto L252;
            case 73: goto L251;
            case 74: goto L250;
            case 75: goto L249;
            case 76: goto L247;
            default: goto L245;
        };
    L321:
        r9 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        r10 = r211;
        goto L4
    L245:
        r84.skipValue();
    L335:
        r10 = r211;
    L336:
        r9 = r210;
        goto L4
    L247:
        if (((Boolean) zzbep.zzZ.zzl()).booleanValue() == false) goto L276;
        r35 = com.google.android.gms.ads.internal.util.zzbw.zze(r84);
    L276:
        r84.skipValue();
        goto L335
    L249:
        r82 = r84.nextBoolean();
        goto L335
    L250:
        r34 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L251:
        r81 = r84.nextString();
        goto L335
    L252:
        r80 = r84.nextInt();
        goto L335
    L253:
        r79 = r84.nextBoolean();
        goto L335
    L254:
        r78 = r84.nextBoolean();
        goto L335
    L255:
        r76 = r84.nextString();
        goto L335
    L256:
        r75 = r84.nextString();
        goto L335
    L257:
        r74 = r84.nextBoolean();
        goto L335
    L258:
        r33 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L259:
        r73 = r84.nextBoolean();
        goto L335
    L260:
        r39 = r84.nextString();
        goto L335
    L261:
        r72 = r84.nextBoolean();
        goto L335
    L262:
        r32 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L263:
        r71 = r84.nextBoolean();
        goto L335
    L265:
        if (((Boolean) zzbep.zzgX.zzl()).booleanValue() == false) goto L276;
        r70 = r84.nextString();
        goto L335
    L268:
        if (((Boolean) zzbep.zzgX.zzl()).booleanValue() == false) goto L276;
        r69 = r84.nextString();
        goto L335
    L271:
        if (((Boolean) zzbep.zzgX.zzl()).booleanValue() == false) goto L276;
        r68 = r84.nextString();
        goto L335
    L274:
        if (((Boolean) zzbep.zzgX.zzl()).booleanValue() == false) goto L276;
        r67 = r84.nextString();
        goto L335
    L277:
        r77 = r84.nextString();
        goto L335
    L278:
        r66 = r84.nextString();
        goto L335
    L279:
        r31 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L280:
        r65 = r84.nextBoolean();
        goto L335
    L281:
        r64 = r84.nextString();
        goto L335
    L282:
        r38 = com.google.android.gms.ads.internal.client.zzs.zza(com.google.android.gms.ads.internal.util.zzbw.zzi(r84));
        goto L335
    L283:
        r84.nextBoolean();
        goto L335
    L285:
        r37 = zzbvm.zza(com.google.android.gms.ads.internal.util.zzbw.zzi(r84));
        goto L335
    L286:
        r63 = r84.nextBoolean();
        goto L335
    L287:
        r62 = r84.nextString();
        goto L335
    L288:
        r60 = r84.nextString();
        goto L335
    L289:
        r61 = r84.nextInt();
        goto L335
    L290:
        r59 = r84.nextInt();
        goto L335
    L291:
        r58 = r84.nextBoolean();
        goto L335
    L292:
        r57 = r84.nextBoolean();
        goto L335
    L293:
        r30 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L294:
        r56 = r84.nextString();
        goto L335
    L295:
        r55 = r84.nextBoolean();
        goto L335
    L296:
        r54 = r84.nextInt();
        goto L335
    L297:
        r53 = zzd(r84.nextString());
        goto L335
    L298:
        r52 = r84.nextBoolean();
        goto L335
    L299:
        r51 = r84.nextBoolean();
        goto L335
    L300:
        r50 = r84.nextBoolean();
        goto L335
    L301:
        r49 = r84.nextBoolean();
        goto L335
    L302:
        r48 = r84.nextBoolean();
        goto L335
    L303:
        r47 = r84.nextBoolean();
        goto L335
    L304:
        r46 = r84.nextBoolean();
        goto L335
    L305:
        r29 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L306:
        r28 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L307:
        r45 = r84.nextString();
        goto L335
    L308:
        r36 = zzcac.zza(com.google.android.gms.ads.internal.util.zzbw.zzi(r84));
        goto L335
    L309:
        r44 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84).toString();
        goto L335
    L310:
        r43 = r84.nextString();
        goto L335
    L311:
        r42 = r84.nextString();
        goto L335
    L312:
        r113 = com.google.android.gms.ads.internal.util.zzbw.zzi(r84);
        goto L335
    L313:
        r41 = r84.nextString();
        goto L335
    L314:
        r111 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L315:
        r112 = zzfgu.zza(r84);
        goto L335
    L316:
        r110 = new zzfgy(r84);
        goto L335
    L317:
        r25 = zzfgu.zza(r84);
        goto L335
    L318:
        r40 = r84.nextInt();
        goto L335
    L319:
        r24 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L320:
        r10 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L336
    L322:
        r8 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L323:
        r114 = zzbyt.zza(com.google.android.gms.ads.internal.util.zzbw.zzf(r84));
        goto L335
    L324:
        r115 = r84.nextString();
        goto L335
    L325:
        r116 = r84.nextString();
        goto L335
    L326:
        r7 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L327:
        r6 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L328:
        r5 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L329:
        r118 = zzc(r84.nextInt());
        goto L335
    L330:
        r4 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L331:
        r3 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L332:
        r2 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L333:
        r117 = zzb(r84.nextString());
        goto L335
    L334:
        r1 = com.google.android.gms.ads.internal.util.zzbw.zzd(r84);
        goto L335
    L12:
        r211 = r10;
        r210 = r9;
        if (r27.equals("render_serially") == false) goto L243;
        r83 = 75;
        goto L244
    L15:
        r210 = r9;
        r211 = r10;
        if (r27.equals("manual_tracking_urls") == false) goto L243;
        r83 = 15;
        goto L244
    L18:
        r210 = r9;
        r211 = r10;
        if (r27.equals("rule_line_external_id") == false) goto L243;
        r83 = 52;
        goto L244
    L21:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_analytics_logging_enabled") == false) goto L243;
        r83 = 42;
        goto L244
    L24:
        r210 = r9;
        r211 = r10;
        if (r27.equals("renderers") == false) goto L243;
        r83 = 0;
        goto L244
    L27:
        r210 = r9;
        r211 = r10;
        if (r27.equals("use_third_party_container_height") == false) goto L243;
        r83 = 48;
        goto L244
    L30:
        r210 = r9;
        r211 = r10;
        if (r27.equals("video_reward_urls") == false) goto L243;
        r83 = 7;
        goto L244
    L33:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_network_class_name") == false) goto L243;
        r83 = 55;
        goto L244
    L36:
        r210 = r9;
        r211 = r10;
        if (r27.equals("video_start_urls") == false) goto L243;
        r83 = 6;
        goto L244
    L39:
        r210 = r9;
        r211 = r10;
        if (r27.equals("bid_response") == false) goto L243;
        r83 = 40;
        goto L244
    L42:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_source_id") == false) goto L243;
        r83 = 58;
        goto L244
    L45:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_collapsible") == false) goto L243;
        r83 = 70;
        goto L244
    L48:
        r210 = r9;
        r211 = r10;
        if (r27.equals("allow_pub_owned_ad_view") == false) goto L243;
        r83 = 31;
        goto L244
    L51:
        r210 = r9;
        r211 = r10;
        if (r27.equals("cache_hit_urls") == false) goto L243;
        r83 = 66;
        goto L244
    L54:
        r210 = r9;
        r211 = r10;
        if (r27.equals("adapter_response_info_key") == false) goto L243;
        r83 = 56;
        goto L244
    L57:
        r210 = r9;
        r211 = r10;
        if (r27.equals("rewards") == false) goto L243;
        r83 = 11;
        goto L244
    L60:
        r210 = r9;
        r211 = r10;
        if (r27.equals(CommonCode.MapKey.TRANSACTION_ID) == false) goto L243;
        r83 = 9;
        goto L244
    L63:
        r210 = r9;
        r211 = r10;
        if (r27.equals("analytics_event_name_to_parameters_map") == false) goto L243;
        r83 = 76;
        goto L244
    L66:
        r210 = r9;
        r211 = r10;
        if (r27.equals("impression_type") == false) goto L243;
        r83 = 5;
        goto L244
    L69:
        r210 = r9;
        r211 = r10;
        if (r27.equals("container_sizes") == false) goto L243;
        r83 = 17;
        goto L244
    L72:
        r210 = r9;
        r211 = r10;
        if (r27.equals("debug_dialog_string") == false) goto L243;
        r83 = 27;
        goto L244
    L75:
        r210 = r9;
        r211 = r10;
        if (r27.equals("presentation_error_timeout_ms") == false) goto L243;
        r83 = 16;
        goto L244
    L78:
        r210 = r9;
        r211 = r10;
        if (r27.equals("consent_form_action_identifier") == false) goto L243;
        r83 = 72;
        goto L244
    L81:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_closable_area_disabled") == false) goto L243;
        r83 = 36;
        goto L244
    L84:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_load_urls") == false) goto L243;
        r83 = 4;
        goto L244
    L87:
        r210 = r9;
        r211 = r10;
        if (r27.equals("qdata") == false) goto L243;
        r83 = 24;
        goto L244
    L90:
        r210 = r9;
        r211 = r10;
        if (r27.equals("render_test_label") == false) goto L243;
        r83 = 33;
        goto L244
    L93:
        r210 = r9;
        r211 = r10;
        if (r27.equals("request_id") == false) goto L243;
        r83 = 68;
        goto L244
    L96:
        r210 = r9;
        r211 = r10;
        if (r27.equals(RemoteMessageConst.DATA) == false) goto L243;
        r83 = 22;
        goto L244
    L99:
        r210 = r9;
        r211 = r10;
        if (r27.equals("id") == false) goto L243;
        r83 = 23;
        goto L244
    L102:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad") == false) goto L243;
        r83 = 18;
        goto L244
    L105:
        r210 = r9;
        r211 = r10;
        if (r27.equals("allow_custom_click_gesture") == false) goto L243;
        r83 = 32;
        goto L244
    L108:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_offline_ad") == false) goto L243;
        r83 = 61;
        goto L244
    L111:
        r210 = r9;
        r211 = r10;
        if (r27.equals("native_required_asset_viewability") == false) goto L243;
        r83 = Utf8.REPLACEMENT_BYTE;
        goto L244
    L114:
        r210 = r9;
        r211 = r10;
        if (r27.equals("watermark") == false) goto L243;
        r83 = 46;
        goto L244
    L117:
        r210 = r9;
        r211 = r10;
        if (r27.equals("force_disable_hardware_acceleration") == false) goto L243;
        r83 = 65;
        goto L244
    L120:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_close_button_enabled") == false) goto L243;
        r83 = 50;
        goto L244
    L123:
        r210 = r9;
        r211 = r10;
        if (r27.equals("content_url") == false) goto L243;
        r83 = 64;
        goto L244
    L126:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_close_time_ms") == false) goto L243;
        r83 = 45;
        goto L244
    L129:
        r210 = r9;
        r211 = r10;
        if (r27.equals("render_timeout_ms") == false) goto L243;
        r83 = 38;
        goto L244
    L132:
        r210 = r9;
        r211 = r10;
        if (r27.equals("rtb_native_required_assets") == false) goto L243;
        r83 = 62;
        goto L244
    L135:
        r210 = r9;
        r211 = r10;
        if (r27.equals("imp_urls") == false) goto L243;
        r83 = 3;
        goto L244
    L138:
        r210 = r9;
        r211 = r10;
        if (r27.equals("safe_browsing") == false) goto L243;
        r83 = 26;
        goto L244
    L141:
        r210 = r9;
        r211 = r10;
        if (r27.equals("late_load_urls") == false) goto L243;
        r83 = 74;
        goto L244
    L144:
        r210 = r9;
        r211 = r10;
        if (r27.equals("click_urls") == false) goto L243;
        r83 = 2;
        goto L244
    L147:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_source_instance_id") == false) goto L243;
        r83 = 60;
        goto L244
    L150:
        r210 = r9;
        r211 = r10;
        if (r27.equals("valid_from_timestamp") == false) goto L243;
        r83 = 10;
        goto L244
    L153:
        r210 = r9;
        r211 = r10;
        if (r27.equals("active_view") == false) goto L243;
        r83 = 25;
        goto L244
    L156:
        r210 = r9;
        r211 = r10;
        if (r27.equals("video_complete_urls") == false) goto L243;
        r83 = 8;
        goto L244
    L159:
        r210 = r9;
        r211 = r10;
        if (r27.equals("allocation_id") == false) goto L243;
        r83 = 21;
        goto L244
    L162:
        r210 = r9;
        r211 = r10;
        if (r27.equals("fill_urls") == false) goto L243;
        r83 = 12;
        goto L244
    L165:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_scroll_aware") == false) goto L243;
        r83 = 43;
        goto L244
    L168:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_type") == false) goto L243;
        r83 = 1;
        goto L244
    L171:
        r210 = r9;
        r211 = r10;
        if (r27.equals("presentation_error_urls") == false) goto L243;
        r83 = 14;
        goto L244
    L174:
        r210 = r9;
        r211 = r10;
        if (r27.equals("allow_pub_rendered_attribution") == false) goto L243;
        r83 = 30;
        goto L244
    L177:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_event_value") == false) goto L243;
        r83 = 51;
        goto L244
    L180:
        r210 = r9;
        r211 = r10;
        if (r27.equals("extras") == false) goto L243;
        r83 = 29;
        goto L244
    L183:
        r210 = r9;
        r211 = r10;
        if (r27.equals("test_mode_enabled") == false) goto L243;
        r83 = 34;
        goto L244
    L186:
        r210 = r9;
        r211 = r10;
        if (r27.equals("adapters") == false) goto L243;
        r83 = 20;
        goto L244
    L189:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_sizes") == false) goto L243;
        r83 = 19;
        goto L244
    L192:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_cover") == false) goto L243;
        r83 = 54;
        goto L244
    L195:
        r210 = r9;
        r211 = r10;
        if (r27.equals("showable_impression_type") == false) goto L243;
        r83 = 44;
        goto L244
    L198:
        r210 = r9;
        r211 = r10;
        if (r27.equals("buffer_click_url_as_ready_to_ping") == false) goto L243;
        r83 = 67;
        goto L244
    L201:
        r210 = r9;
        r211 = r10;
        if (r27.equals("enable_omid") == false) goto L243;
        r83 = 39;
        goto L244
    L204:
        r210 = r9;
        r211 = r10;
        if (r27.equals("orientation") == false) goto L243;
        r83 = 37;
        goto L244
    L207:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_custom_close_blocked") == false) goto L243;
        r83 = 35;
        goto L244
    L210:
        r210 = r9;
        r211 = r10;
        if (r27.equals("nofill_urls") == false) goto L243;
        r83 = 13;
        goto L244
    L213:
        r210 = r9;
        r211 = r10;
        if (r27.equals("backend_query_id") == false) goto L243;
        r83 = 47;
        goto L244
    L216:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_interscroller") == false) goto L243;
        r83 = 53;
        goto L244
    L219:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_source_name") == false) goto L243;
        r83 = 57;
        goto L244
    L222:
        r210 = r9;
        r211 = r10;
        if (r27.equals("parallel_key") == false) goto L243;
        r83 = 73;
        goto L244
    L225:
        r210 = r9;
        r211 = r10;
        if (r27.equals("play_prewarm_options") == false) goto L243;
        r83 = 49;
        goto L244
    L228:
        r210 = r9;
        r211 = r10;
        if (r27.equals("is_consent") == false) goto L243;
        r83 = 71;
        goto L244
    L231:
        r210 = r9;
        r211 = r10;
        if (r27.equals("recursive_server_response_data") == false) goto L243;
        r83 = 69;
        goto L244
    L234:
        r210 = r9;
        r211 = r10;
        if (r27.equals("omid_settings") == false) goto L243;
        r83 = 41;
        goto L244
    L237:
        r210 = r9;
        r211 = r10;
        if (r27.equals("debug_signals") == false) goto L243;
        r83 = 28;
        goto L244
    L240:
        r210 = r9;
        r211 = r10;
        if (r27.equals("ad_source_instance_name") == false) goto L243;
        r83 = 59;
        goto L244
    L8:
        r27 = r26;
        goto L10
    L337:
        r84.endObject();
        this.zza = r1;
        this.zzb = r117;
        this.zzc = r2;
        this.zzd = r3;
        this.zzg = r4;
        this.zzf = r118;
        this.zzh = r5;
        this.zzi = r6;
        this.zzj = r7;
        this.zzk = r116;
        this.zzl = r115;
        this.zzm = r114;
        this.zzn = r8;
        this.zzo = r9;
        this.zzp = r10;
        this.zzq = r24;
        this.zzr = r40;
        this.zzs = r25;
        this.zzt = r110;
        this.zzu = r111;
        this.zzv = r112;
        this.zzx = r41;
        this.zzw = r113;
        this.zzy = r42;
        this.zzz = r43;
        this.zzA = r44;
        this.zzB = r36;
        this.zzC = r45;
        this.zzD = r28;
        this.zzE = r29;
        this.zzK = r46;
        this.zzL = r47;
        this.zzM = r48;
        this.zzN = r49;
        this.zzO = r50;
        this.zzP = r51;
        this.zzQ = r52;
        this.zzR = r53;
        this.zzS = r54;
        this.zzU = r55;
        this.zzV = r56;
        this.zzW = new zzfhr(r30);
        this.zzX = r57;
        this.zzY = r58;
        this.zzZ = r59;
        this.zzaa = r60;
        this.zzab = r61;
        this.zzac = r62;
        this.zzad = r63;
        this.zzae = r37;
        this.zzaf = r38;
        this.zzag = r64;
        this.zzah = r65;
        this.zzai = r31;
        this.zzF = r66;
        this.zzG = r67;
        this.zzH = r68;
        this.zzI = r69;
        this.zzJ = r70;
        this.zzaj = r71;
        this.zzak = r32;
        this.zzal = r72;
        this.zzam = r39;
        this.zzan = r73;
        this.zze = r33;
        this.zzT = r74;
        this.zzao = r75;
        this.zzap = r76;
        this.zzaq = r77;
        this.zzar = r78;
        this.zzas = r79;
        this.zzat = r80;
        this.zzav = r34;
        this.zzau = r81;
        this.zzaw = r82;
        this.zzax = r35;
    }

    public static String zza(int r0) {
        switch(r0) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L5:
        return "REWARDED_INTERSTITIAL";
    L7:
        return "APP_OPEN_AD";
    L9:
        return "REWARDED";
    L11:
        return "NATIVE";
    L13:
        return "NATIVE_EXPRESS";
    L15:
        return "INTERSTITIAL";
    L17:
        return "BANNER";
    }

    private static int zzb(String r1) {
        if ("banner".equals(r1) == false) goto L7;
        return 1;
    L7:
        if ("interstitial".equals(r1) == false) goto L11;
        return 2;
    L11:
        if ("native_express".equals(r1) == false) goto L15;
        return 3;
    L15:
        if ("native".equals(r1) == false) goto L19;
        return 4;
    L19:
        if ("rewarded".equals(r1) == false) goto L23;
        return 5;
    L23:
        if ("app_open_ad".equals(r1) == false) goto L27;
        return 6;
    L27:
        if ("rewarded_interstitial".equals(r1) == false) goto L30;
        return 7;
    L30:
        return 0;
    }

    private static int zzc(int r1) {
        if (r1 != 0) goto L4;
        return r1;
    L4:
        if (r1 != 1) goto L6;
        return r1;
    L6:
        if (r1 == 3) goto L12;
        return 0;
    L12:
        return r1;
    }

    private static final int zzd(String r1) {
        if ("landscape".equalsIgnoreCase(r1) == false) goto L7;
        return 6;
    L7:
        if ("portrait".equalsIgnoreCase(r1) == false) goto L10;
        return 7;
    L10:
        return -1;
    }
}
