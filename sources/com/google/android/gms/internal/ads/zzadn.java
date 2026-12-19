package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadn implements zzaea {
    private static final int[] zzb = null;
    private static final zzadm zzc = null;
    private static final zzadm zzd = null;

    @Nullable
    private zzgbc zze;
    private final zzalt zzf;

    static {
        zzb = new int[]{5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20};
        zzc = new zzadm(new zzadj());
        zzd = new zzadm(new zzadk());
    }

    public zzadn() {
        this.zzf = new zzalo();
    }

    private final void zzb(int r10, List r11) {
        switch(r10) {
            case 0: goto L52;
            case 1: goto L50;
            case 2: goto L48;
            case 3: goto L46;
            case 4: goto L40;
            case 5: goto L38;
            case 6: goto L36;
            case 7: goto L34;
            case 8: goto L32;
            case 9: goto L30;
            case 10: goto L28;
            case 11: goto L24;
            case 12: goto L21;
            case 13: goto L55;
            case 14: goto L19;
            case 15: goto L15;
            case 16: goto L13;
            case 17: goto L11;
            case 18: goto L9;
            case 19: goto L7;
            case 20: goto L5;
            default: goto L55;
        };
    L5:
        r11.add(new zzagi());
        return;
    L7:
        r11.add(new zzafu());
        return;
    L9:
        r11.add(new zzaqb());
        return;
    L11:
        r11.add(new zzall());
        return;
    L13:
        r11.add(new zzafn(1, this.zzf));
        return;
    L15:
        zzadu r12 = zzd.zza(new Object[0]);
        if (r12 == null) goto L54;
        r11.add(r12);
        return;
    L54:
        return;
    L19:
        r11.add(new zzagj(0));
        return;
    L21:
        r11.add(new zzapw());
        return;
    L28:
        r11.add(new zzapa());
        return;
    L30:
        r11.add(new zzala());
        return;
    L32:
        r11.add(new zzakd(this.zzf, 32));
        r11.add(new zzakj(this.zzf, 16));
        return;
    L34:
        r11.add(new zzajg(0));
        return;
    L36:
        r11.add(new zzaiy(this.zzf, 2));
        return;
    L38:
        r11.add(new zzagd());
        return;
    L40:
        zzadu r13 = zzc.zza(new Object[]{0});
        if (r13 == null) goto L44;
        r11.add(r13);
        return;
    L44:
        r11.add(new zzaga(0));
        return;
    L46:
        r11.add(new zzafi(0));
        return;
    L48:
        r11.add(new zzanx(0));
        return;
    L50:
        r11.add(new zzanu());
        return;
    L52:
        r11.add(new zzanr());
        return;
    L55:
        return;
    L24:
        if (this.zze != null) goto L26;
        this.zze = zzgbc.zzm();
    L26:
        r11.add(new zzapk(1, 1, this.zzf, new zzgb(0), new zzanz(0, this.zze), 112800));
    }

    @Override // com.google.android.gms.internal.ads.zzaea
    public final synchronized zzadu[] zza(Uri r25, Map r26) {
        monitor-enter(this);
        ArrayList r0 = new ArrayList(20);     // Catch: Throwable -> L261
        List r3 = (List) r26.get("Content-Type");     // Catch: Throwable -> L261
        if (r3 != null) goto L7;
    L10:
        String r4 = null;
    L12:
        if (r4 != null) goto L14;
    L13:
        int r5 = -1;
    L130:
        if (r5 == (-1)) goto L132;
        zzb(r5, r0);     // Catch: Throwable -> L261
    L132:
        String r6 = r25.getLastPathSegment();     // Catch: Throwable -> L261
        if (r6 != null) goto L136;
    L134:
        int r7 = -1;
    L244:
        if (r7 == (-1)) goto L247;
        if (r7 == r5) goto L247;
        zzb(r7, r0);     // Catch: Throwable -> L261
    L247:
        int[] r8 = zzb;     // Catch: Throwable -> L261
        int r9 = 0;
    L248:
        if (r9 >= 20) goto L254;
        int r10 = r8[r9];     // Catch: Throwable -> L261
        if (r10 == r5) goto L253;
        if (r10 == r7) goto L253;
        zzb(r10, r0);     // Catch: Throwable -> L261
    L253:
        r9 = r9 + 1;     // Catch: Throwable -> L261
        goto L248
    L254:
        zzadu[] r2 = new zzadu[r0.size()];     // Catch: Throwable -> L261
        int r11 = 0;
    L255:
        if (r11 >= r0.size()) goto L259;
        r2[r11] = (zzadu) r0.get(r11);     // Catch: Throwable -> L261
        r11 = r11 + 1;
        goto L255
    L259:
        monitor-exit(this);
        return r2;
    L136:
        if (r6.endsWith(".ac3") == false) goto L138;
    L243:
        r7 = 0;
        goto L244
    L138:
        if (r6.endsWith(".ec3") == true) goto L243;
        if (r6.endsWith(".ac4") == false) goto L144;
        r7 = 1;
        goto L244
    L144:
        if (r6.endsWith(".adts") == false) goto L146;
    L242:
        r7 = 2;
        goto L244
    L146:
        if (r6.endsWith(".aac") == true) goto L242;
        if (r6.endsWith(".amr") == false) goto L152;
        r7 = 3;
        goto L244
    L152:
        if (r6.endsWith(".flac") == false) goto L155;
        r7 = 4;
        goto L244
    L155:
        if (r6.endsWith(".flv") == false) goto L158;
        r7 = 5;
        goto L244
    L158:
        if (r6.endsWith(".mid") == false) goto L160;
    L241:
        r7 = 15;
        goto L244
    L160:
        if (r6.endsWith(".midi") == true) goto L241;
        if (r6.endsWith(".smf") == true) goto L241;
        if (r6.startsWith(".mk", r6.length() - 4) == false) goto L167;
    L240:
        r7 = 6;
        goto L244
    L167:
        if (r6.endsWith(".webm") == true) goto L240;
        if (r6.endsWith(".mp3") == false) goto L173;
        r7 = 7;
        goto L244
    L173:
        if (r6.endsWith(".mp4") == false) goto L175;
    L239:
        r7 = 8;
        goto L244
    L175:
        if (r6.startsWith(".m4", r6.length() - 4) == true) goto L239;
        if (r6.startsWith(".mp4", r6.length() - 5) == true) goto L239;
        if (r6.startsWith(".cmf", r6.length() - 5) == true) goto L239;
        if (r6.startsWith(".og", r6.length() - 4) == false) goto L184;
    L238:
        r7 = 9;
        goto L244
    L184:
        if (r6.endsWith(".opus") == true) goto L238;
        if (r6.endsWith(".ps") == false) goto L189;
    L237:
        r7 = 10;
        goto L244
    L189:
        if (r6.endsWith(".mpeg") == true) goto L237;
        if (r6.endsWith(".mpg") == true) goto L237;
        if (r6.endsWith(".m2p") == true) goto L237;
        if (r6.endsWith(".ts") == false) goto L198;
    L236:
        r7 = 11;
        goto L244
    L198:
        if (r6.startsWith(".ts", r6.length() - 4) == true) goto L236;
        if (r6.endsWith(".wav") == false) goto L203;
    L235:
        r7 = 12;
        goto L244
    L203:
        if (r6.endsWith(".wave") == true) goto L235;
        if (r6.endsWith(".vtt") == false) goto L208;
    L234:
        r7 = 13;
        goto L244
    L208:
        if (r6.endsWith(".webvtt") == true) goto L234;
        if (r6.endsWith(".jpg") == false) goto L213;
    L233:
        r7 = 14;
        goto L244
    L213:
        if (r6.endsWith(".jpeg") == true) goto L233;
        if (r6.endsWith(".avi") == false) goto L219;
        r7 = 16;
        goto L244
    L219:
        if (r6.endsWith(".png") == false) goto L222;
        r7 = 17;
        goto L244
    L222:
        if (r6.endsWith(".webp") == false) goto L225;
        r7 = 18;
        goto L244
    L225:
        if (r6.endsWith(".bmp") == false) goto L227;
    L232:
        r7 = 19;
        goto L244
    L227:
        if (r6.endsWith(".dib") == true) goto L232;
        if (r6.endsWith(".heic") == false) goto L134;
        r7 = 20;
        goto L244
    L14:
        String r12 = zzcg.zze(r4);     // Catch: Throwable -> L261
        switch(r12.hashCode()) {
            case -2123537834: goto L105;
            case -1662384011: goto L102;
            case -1662384007: goto L99;
            case -1662095187: goto L96;
            case -1606874997: goto L93;
            case -1487464690: goto L90;
            case -1487394660: goto L87;
            case -1487018032: goto L84;
            case -1248337486: goto L81;
            case -1079884372: goto L78;
            case -1004728940: goto L75;
            case -879272239: goto L72;
            case -879258763: goto L69;
            case -387023398: goto L66;
            case -43467528: goto L63;
            case 13915911: goto L60;
            case 187078296: goto L57;
            case 187078297: goto L54;
            case 187078669: goto L51;
            case 187090232: goto L48;
            case 187091926: goto L45;
            case 187099443: goto L42;
            case 1331848029: goto L39;
            case 1503095341: goto L36;
            case 1504578661: goto L33;
            case 1504619009: goto L30;
            case 1504824762: goto L27;
            case 1504831518: goto L24;
            case 1505118770: goto L21;
            case 2039520277: goto L18;
            default: goto L107;
        };     // Catch: Throwable -> L261
    L107:
        byte r13 = -1;
    L108:
        switch(r13) {
            case 0: goto L129;
            case 1: goto L129;
            case 2: goto L129;
            case 3: goto L128;
            case 4: goto L127;
            case 5: goto L127;
            case 6: goto L127;
            case 7: goto L126;
            case 8: goto L125;
            case 9: goto L124;
            case 10: goto L123;
            case 11: goto L123;
            case 12: goto L123;
            case 13: goto L123;
            case 14: goto L123;
            case 15: goto L122;
            case 16: goto L121;
            case 17: goto L121;
            case 18: goto L121;
            case 19: goto L120;
            case 20: goto L119;
            case 21: goto L118;
            case 22: goto L117;
            case 23: goto L116;
            case 24: goto L115;
            case 25: goto L114;
            case 26: goto L113;
            case 27: goto L112;
            case 28: goto L111;
            case 29: goto L110;
            default: goto L13;
        };     // Catch: Throwable -> L261
    L110:
        r5 = 20;
        goto L130
    L111:
        r5 = 19;
        goto L130
    L112:
        r5 = 18;
        goto L130
    L113:
        r5 = 17;
        goto L130
    L114:
        r5 = 16;
        goto L130
    L115:
        r5 = 14;
        goto L130
    L116:
        r5 = 13;
        goto L130
    L117:
        r5 = 12;
        goto L130
    L118:
        r5 = 11;
        goto L130
    L119:
        r5 = 10;
        goto L130
    L120:
        r5 = 9;
        goto L130
    L121:
        r5 = 8;
        goto L130
    L122:
        r5 = 7;
        goto L130
    L123:
        r5 = 6;
        goto L130
    L124:
        r5 = 15;
        goto L130
    L125:
        r5 = 5;
        goto L130
    L126:
        r5 = 4;
        goto L130
    L127:
        r5 = 3;
        goto L130
    L128:
        r5 = 1;
        goto L130
    L129:
        r5 = 0;
        goto L130
    L18:
        if (r12.equals("video/x-matroska") == false) goto L107;
        r13 = 10;
        goto L108
    L21:
        if (r12.equals("audio/webm") == false) goto L107;
        r13 = 13;
        goto L108
    L24:
        if (r12.equals("audio/mpeg") == false) goto L107;
        r13 = 15;
        goto L108
    L27:
        if (r12.equals("audio/midi") == false) goto L107;
        r13 = 9;
        goto L108
    L30:
        if (r12.equals("audio/flac") == false) goto L107;
        r13 = 7;
        goto L108
    L33:
        if (r12.equals("audio/eac3") == false) goto L107;
        r13 = 1;
        goto L108
    L36:
        if (r12.equals("audio/3gpp") == false) goto L107;
        r13 = 5;
        goto L108
    L39:
        if (r12.equals("video/mp4") == false) goto L107;
        r13 = 16;
        goto L108
    L42:
        if (r12.equals("audio/wav") == false) goto L107;
        r13 = 22;
        goto L108
    L45:
        if (r12.equals("audio/ogg") == false) goto L107;
        r13 = 19;
        goto L108
    L48:
        if (r12.equals("audio/mp4") == false) goto L107;
        r13 = 17;
        goto L108
    L51:
        if (r12.equals("audio/amr") == false) goto L107;
        r13 = 4;
        goto L108
    L54:
        if (r12.equals("audio/ac4") == false) goto L107;
        r13 = 3;
        goto L108
    L57:
        if (r12.equals("audio/ac3") == false) goto L107;
        r13 = 0;
        goto L108
    L60:
        if (r12.equals("video/x-flv") == false) goto L107;
        r13 = 8;
        goto L108
    L63:
        if (r12.equals("application/webm") == false) goto L107;
        r13 = 14;
        goto L108
    L66:
        if (r12.equals("audio/x-matroska") == false) goto L107;
        r13 = 11;
        goto L108
    L69:
        if (r12.equals("image/png") == false) goto L107;
        r13 = 26;
        goto L108
    L72:
        if (r12.equals("image/bmp") == false) goto L107;
        r13 = 28;
        goto L108
    L75:
        if (r12.equals("text/vtt") == false) goto L107;
        r13 = 23;
        goto L108
    L78:
        if (r12.equals("video/x-msvideo") == false) goto L107;
        r13 = 25;
        goto L108
    L81:
        if (r12.equals("application/mp4") == false) goto L107;
        r13 = 18;
        goto L108
    L84:
        if (r12.equals("image/webp") == false) goto L107;
        r13 = 27;
        goto L108
    L87:
        if (r12.equals("image/jpeg") == false) goto L107;
        r13 = 24;
        goto L108
    L90:
        if (r12.equals("image/heif") == false) goto L107;
        r13 = 29;
        goto L108
    L93:
        if (r12.equals("audio/amr-wb") == false) goto L107;
        r13 = 6;
        goto L108
    L96:
        if (r12.equals("video/webm") == false) goto L107;
        r13 = 12;
        goto L108
    L99:
        if (r12.equals("video/mp2t") == false) goto L107;
        r13 = 21;
        goto L108
    L102:
        if (r12.equals("video/mp2p") == false) goto L107;
        r13 = 20;
        goto L108
    L105:
        if (r12.equals("audio/eac3-joc") == false) goto L107;
        r13 = 2;
        goto L108
    L7:
        if (r3.isEmpty() == true) goto L10;
        r4 = (String) r3.get(0);     // Catch: Throwable -> L261
    L261:
        th = move-exception;
        throw th;
    }
}
