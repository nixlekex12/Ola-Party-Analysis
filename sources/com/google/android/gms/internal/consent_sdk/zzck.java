package com.google.android.gms.internal.consent_sdk;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzck {

    @Nullable
    public String zza;

    @Nullable
    public String zzb;

    @Nullable
    public String zzc;
    public List zzd;
    public List zze;
    public int zzf;
    public int zzg;

    public zzck() {
        this.zzf = 1;
        this.zzd = Collections.emptyList();
        this.zze = Collections.emptyList();
        this.zzg = 1;
    }

    public static zzck zza(JsonReader r12) throws IOException {
        zzck r0 = new zzck();
        r12.beginObject();
    L4:
        if (r12.hasNext() == false) goto L154;
        String r1 = r12.nextName();
        int r3 = 4;
        int r6 = 3;
        byte r7 = 0;
        switch(r1.hashCode()) {
            case -2001388947: goto L27;
            case -1938755376: goto L24;
            case -1851537225: goto L21;
            case -1324537865: goto L18;
            case -1161803523: goto L15;
            case -986806987: goto L12;
            case -790907624: goto L9;
            default: goto L29;
        };
    L29:
        byte r2 = -1;
    L30:
        switch(r2) {
            case 0: goto L115;
            case 1: goto L114;
            case 2: goto L113;
            case 3: goto L112;
            case 4: goto L107;
            case 5: goto L58;
            case 6: goto L32;
            default: goto L31;
        };
    L32:
        String r4 = r12.nextString();
        int r5 = r4.hashCode();
        if (r5 == (-1888946261)) goto L46;
        if (r5 == 389487519) goto L43;
        if (r5 == 433141802) goto L40;
    L48:
        r7 = -1;
    L49:
        if (r7 == 0) goto L56;
        if (r7 == 1) goto L55;
        if (r7 != 2) goto L54;
    L57:
        r0.zzg = r6;
        goto L4
    L54:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(r4));
    L55:
        r6 = 2;
        goto L57
    L56:
        r6 = 1;
        goto L57
    L40:
        if (r4.equals(GrsBaseInfo.CountryCodeSource.UNKNOWN) == false) goto L48;
    L43:
        if (r4.equals("REQUIRED") == false) goto L48;
        r7 = 1;
        goto L49
    L46:
        if (r4.equals("NOT_REQUIRED") == false) goto L48;
        r7 = 2;
        goto L49
    L58:
        r0.zze = new ArrayList();
        r12.beginArray();
    L60:
        if (r12.hasNext() == false) goto L111;
        zzcj r8 = new zzcj();
        r12.beginObject();
    L63:
        if (r12.hasNext() == false) goto L106;
        String r9 = r12.nextName();
        int r10 = r9.hashCode();
        if (r10 == (-2105551094)) goto L73;
        if (r10 == 1583758243) goto L70;
    L75:
        byte r11 = -1;
    L76:
        if (r11 != 0) goto L77;
        String r13 = r12.nextString();
        int r14 = r13.hashCode();
        if (r14 == 64208429) goto L94;
        if (r14 == 82862015) goto L91;
        if (r14 == 1856333582) goto L88;
    L96:
        byte r15 = -1;
    L97:
        if (r15 == 0) goto L104;
        if (r15 == 1) goto L103;
        if (r15 != 2) goto L102;
        int r16 = 3;
    L105:
        r8.zzb = r16;
        goto L63
    L102:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(r13));
    L103:
        r16 = 2;
        goto L105
    L104:
        r16 = 1;
        goto L105
    L88:
        if (r13.equals("UNKNOWN_ACTION_TYPE") == false) goto L96;
        r15 = 0;
        goto L97
    L91:
        if (r13.equals("WRITE") == false) goto L96;
        r15 = 1;
        goto L97
    L94:
        if (r13.equals("CLEAR") == false) goto L96;
        r15 = 2;
        goto L97
    L77:
        if (r11 != 1) goto L78;
        r8.zza = r12.nextString();
        goto L63
    L78:
        r12.skipValue();
        goto L63
    L70:
        if (r9.equals("action_type") == false) goto L75;
        r11 = 0;
        goto L76
    L73:
        if (r9.equals("args_json") == false) goto L75;
        r11 = 1;
        goto L76
    L106:
        r12.endObject();
        r0.zze.add(r8);
    L111:
        r12.endArray();
        goto L4
    L107:
        r0.zzd = new ArrayList();
        r12.beginArray();
    L109:
        if (r12.hasNext() == false) goto L111;
        String r17 = r12.nextString();
        r0.zzd.add(r17);
        goto L109
    L112:
        r0.zzc = r12.nextString();
        goto L4
    L113:
        r0.zzb = r12.nextString();
        goto L4
    L114:
        r0.zza = r12.nextString();
        goto L4
    L115:
        String r18 = r12.nextString();
        switch(r18.hashCode()) {
            case -2058725357: goto L140;
            case -1969035850: goto L137;
            case -1263695752: goto L134;
            case -954325659: goto L131;
            case -918677260: goto L128;
            case 429411856: goto L125;
            case 467888915: goto L122;
            case 1725474845: goto L119;
            default: goto L142;
        };
    L142:
        r7 = -1;
    L143:
        switch(r7) {
            case 0: goto L152;
            case 1: goto L151;
            case 2: goto L150;
            case 3: goto L153;
            case 4: goto L149;
            case 5: goto L148;
            case 6: goto L147;
            case 7: goto L146;
            default: goto L145;
        };
    L146:
        r3 = 8;
        goto L153
    L147:
        r3 = 7;
        goto L153
    L148:
        r3 = 6;
        goto L153
    L149:
        r3 = 5;
        goto L153
    L150:
        r3 = 3;
        goto L153
    L151:
        r3 = 2;
        goto L153
    L152:
        r3 = 1;
    L153:
        r0.zzf = r3;
        goto L4
    L145:
        throw new IOException("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(r18));
    L119:
        if (r18.equals("CONSENT_SIGNAL_NOT_REQUIRED") == false) goto L142;
        r7 = 5;
        goto L143
    L122:
        if (r18.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") == false) goto L142;
        r7 = 1;
        goto L143
    L125:
        if (r18.equals("CONSENT_SIGNAL_SUFFICIENT") == false) goto L142;
        r7 = 3;
        goto L143
    L128:
        if (r18.equals("CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION") == false) goto L142;
        r7 = 7;
        goto L143
    L131:
        if (r18.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") == false) goto L142;
        r7 = 2;
        goto L143
    L134:
        if (r18.equals("CONSENT_SIGNAL_UNKNOWN") == false) goto L142;
    L137:
        if (r18.equals("CONSENT_SIGNAL_ERROR") == false) goto L142;
        r7 = 6;
        goto L143
    L140:
        if (r18.equals("CONSENT_SIGNAL_COLLECT_CONSENT") == false) goto L142;
        r7 = 4;
        goto L143
    L31:
        r12.skipValue();
        goto L4
    L9:
        if (r1.equals("consent_form_payload") == false) goto L29;
        r2 = 1;
        goto L30
    L12:
        if (r1.equals("request_info_keys") == false) goto L29;
        r2 = 4;
        goto L30
    L15:
        if (r1.equals("actions") == false) goto L29;
        r2 = 5;
        goto L30
    L18:
        if (r1.equals("privacy_options_required") == false) goto L29;
        r2 = 6;
        goto L30
    L21:
        if (r1.equals("consent_form_base_url") == false) goto L29;
        r2 = 2;
        goto L30
    L24:
        if (r1.equals("error_message") == false) goto L29;
        r2 = 3;
        goto L30
    L27:
        if (r1.equals("consent_signal") == false) goto L29;
        r2 = 0;
        goto L30
    L154:
        r12.endObject();
        return r0;
    }
}
