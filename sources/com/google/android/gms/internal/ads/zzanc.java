package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzanc {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;
    private final zzfu zzc;
    private final StringBuilder zzd;

    static {
        zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
        zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    }

    public zzanc() {
        this.zzc = new zzfu();
        this.zzd = new StringBuilder();
    }

    @Nullable
    static String zza(zzfu r1, StringBuilder r2) {
        zzc(r1);
        if (r1.zzb() != 0) goto L6;
        return null;
    L6:
        String r3 = zzd(r1, r2);
        if ("".equals(r3) == true) goto L9;
        return r3;
    L9:
        char r4 = (char) r1.zzm();
        StringBuilder r5 = new StringBuilder();
        r5.append(r4);
        return r5.toString();
    }

    static void zzc(zzfu r8) {
    L3:
        boolean r2 = true;
    L5:
        if (r8.zzb() <= 0) goto L34;
        if (r2 == false) goto L56;
        int r3 = r8.zzd();
        char r4 = (char) r8.zzM()[r3];
        if (r4 == '\t') goto L33;
        if (r4 == '\n') goto L33;
        if (r4 == '\f') goto L33;
        if (r4 == '\r') goto L33;
        if (r4 == ' ') goto L33;
        int r5 = r8.zzd();
        int r6 = r8.zze();
        byte[] r7 = r8.zzM();
        if ((r5 + 2) > r6) goto L32;
        int r9 = r5 + 1;
        if (r7[r5] != 47) goto L32;
        int r10 = r9 + 1;
        if (r7[r9] != 42) goto L32;
    L23:
        int r11 = r10 + 1;
        if (r11 >= r6) goto L31;
        if (((char) r7[r10]) != '*') goto L30;
        if (((char) r7[r11]) != '/') goto L30;
        r6 = r11 + 1;
        r10 = r6;
    L30:
        r10 = r11;
        goto L23
    L31:
        r8.zzL(r6 - r8.zzd());
    L32:
        r2 = false;
    L33:
        r8.zzL(1);
        goto L3
    L56:
        return;
    }

    private static String zzd(zzfu r5, StringBuilder r6) {
        r6.setLength(0);
        int r1 = r5.zzd();
        int r2 = r5.zze();
    L3:
        boolean r3 = false;
    L4:
        if (r1 >= r2) goto L29;
        if (r3 == true) goto L29;
        char r4 = (char) r5.zzM()[r1];
        if (r4 < 'A') goto L11;
        if (r4 > 'Z') goto L11;
    L28:
        r6.append(r4);
        r1 = r1 + 1;
    L11:
        if (r4 < 'a') goto L15;
        if (r4 <= 'z') goto L28;
    L15:
        if (r4 < '0') goto L19;
        if (r4 <= '9') goto L28;
    L19:
        if (r4 == '#') goto L28;
        if (r4 == '-') goto L28;
        if (r4 == '.') goto L28;
        if (r4 == '_') goto L28;
        r3 = true;
    L29:
        r5.zzL(r1 - r5.zzd());
        return r6.toString();
    }

    public final List zzb(zzfu r18) {
        int r2 = 0;
        this.zzd.setLength(0);
        int r1 = r18.zzd();
    L4:
        if (TextUtils.isEmpty(r18.zzy(zzfxs.zzc)) == false) goto L4;
        this.zzc.zzI(r18.zzM(), r18.zzd());
        this.zzc.zzK(r1);
        ArrayList r3 = new ArrayList();
    L6:
        zzfu r4 = this.zzc;
        StringBuilder r5 = this.zzd;
        zzc(r4);
        if (r4.zzb() >= 5) goto L10;
    L8:
        String r6 = null;
    L33:
        if (r6 == null) goto L171;
        if ("{".equals(zza(this.zzc, this.zzd)) == false) goto L171;
        zzand r7 = new zzand();
        if ("".equals(r6) == false) goto L40;
    L39:
        boolean r8 = false;
        String r9 = null;
    L54:
        if (r8 == true) goto L168;
        zzfu r10 = this.zzc;
        StringBuilder r11 = this.zzd;
        int r12 = r10.zzd();
        r9 = zza(r10, r11);
        if (r9 != null) goto L58;
    L61:
        r8 = true;
    L62:
        if (r8 == true) goto L54;
        this.zzc.zzK(r12);
        zzfu r13 = this.zzc;
        StringBuilder r14 = this.zzd;
        zzc(r13);
        String r15 = zzd(r13, r14);
        if ("".equals(r15) == true) goto L54;
        if (":".equals(zza(r13, r14)) == false) goto L54;
        zzc(r13);
        StringBuilder r16 = new StringBuilder();
        boolean r17 = false;
    L71:
        if (r17 == true) goto L82;
        int r19 = r13.zzd();
        String r20 = zza(r13, r14);
        if (r20 == null) goto L74;
        if ("}".equals(r20) == true) goto L81;
        if (";".equals(r20) == true) goto L81;
        r16.append(r20);
    L81:
        r13.zzK(r19);
        r17 = true;
        goto L71
    L74:
        String r21 = null;
    L83:
        if (r21 == null) goto L54;
        if ("".equals(r21) == true) goto L54;
        int r22 = r13.zzd();
        String r110 = zza(r13, r14);
        if (";".equals(r110) == true) goto L94;
        if ("}".equals(r110) == false) goto L54;
        r13.zzK(r22);
    L94:
        if (RemoteMessageConst.Notification.COLOR.equals(r15) == false) goto L97;
        r7.zzk(zzet.zza(r21));
        goto L54
    L97:
        if ("background-color".equals(r15) == false) goto L100;
        r7.zzh(zzet.zza(r21));
        goto L54
    L100:
        if ("ruby-position".equals(r15) == false) goto L108;
        if ("over".equals(r21) == false) goto L105;
        r7.zzp(1);
        goto L54
    L105:
        if ("under".equals(r21) == false) goto L54;
        r7.zzp(2);
        goto L54
    L108:
        if ("text-combine-upright".equals(r15) == false) goto L118;
        if ("all".equals(r21) == false) goto L112;
    L115:
        boolean r23 = true;
    L116:
        r7.zzj(r23);
        goto L54
    L112:
        if (r21.startsWith("digits") == true) goto L115;
        r23 = false;
        goto L116
    L118:
        if ("text-decoration".equals(r15) == false) goto L123;
        if ("underline".equals(r21) == false) goto L54;
        r7.zzq(true);
        goto L54
    L123:
        if ("font-family".equals(r15) == false) goto L126;
        r7.zzl(r21);
        goto L54
    L126:
        if ("font-weight".equals(r15) == false) goto L131;
        if ("bold".equals(r21) == false) goto L54;
        r7.zzi(true);
        goto L54
    L131:
        if ("font-style".equals(r15) == false) goto L136;
        if ("italic".equals(r21) == false) goto L54;
        r7.zzo(true);
        goto L54
    L136:
        if ("font-size".equals(r15) == false) goto L54;
        Matcher r24 = zzb.matcher(zzfxm.zza(r21));
        if (r24.matches() == true) goto L140;
        zzfk.zzf("WebvttCssParser", "Invalid font-size: '" + r21 + "'.");
        goto L54
    L140:
        String r25 = r24.group(2);
        r25.getClass();
        int r26 = r25.hashCode();
        if (r26 == 37) goto L154;
        if (r26 == 3240) goto L151;
        if (r26 == 3592) goto L148;
    L156:
        byte r27 = -1;
    L157:
        if (r27 == 0) goto L164;
        if (r27 == 1) goto L163;
        if (r27 != 2) goto L162;
        r7.zzn(3);
    L165:
        String r28 = r24.group(1);
        r28.getClass();
        r7.zzm(Float.parseFloat(r28));
        goto L54
    L162:
        throw new IllegalStateException();
    L163:
        r7.zzn(2);
        goto L165
    L164:
        r7.zzn(1);
        goto L165
    L148:
        if (r25.equals("px") == false) goto L156;
        r27 = 0;
        goto L157
    L151:
        if (r25.equals("em") == false) goto L156;
        r27 = 1;
        goto L157
    L154:
        if (r25.equals("%") == false) goto L156;
        r27 = 2;
        goto L157
    L82:
        r21 = r16.toString();
        goto L83
    L58:
        if ("}".equals(r9) == true) goto L61;
        r8 = false;
        goto L62
    L168:
        if ("}".equals(r9) == false) goto L170;
        r3.add(r7);
    L170:
        r2 = 0;
        goto L6
    L40:
        int r29 = r6.indexOf(91);
        if (r29 == (-1)) goto L46;
        Matcher r30 = zza.matcher(r6.substring(r29));
        if (r30.matches() == false) goto L45;
        String r31 = r30.group(1);
        r31.getClass();
        r7.zzv(r31);
    L45:
        r6 = r6.substring(r2, r29);
    L46:
        int r32 = zzgd.zza;
        String[] r33 = r6.split("\\.", -1);
        String r34 = r33[r2];
        int r35 = r34.indexOf(35);
        if (r35 == (-1)) goto L49;
        r7.zzu(r34.substring(r2, r35));
        r7.zzt(r34.substring(r35 + 1));
    L50:
        int r36 = r33.length;
        if (r36 <= 1) goto L39;
        r7.zzs((String[]) Arrays.copyOfRange(r33, 1, r36));
        goto L39
    L49:
        r7.zzu(r34);
    L171:
        return r3;
    L10:
        if ("::cue".equals(r4.zzA(5, zzfxs.zzc)) == false) goto L8;
        int r37 = r4.zzd();
        String r38 = zza(r4, r5);
        if (r38 == null) goto L8;
        if ("{".equals(r38) == false) goto L19;
        r4.zzK(r37);
        r6 = "";
        goto L33
    L19:
        if ("(".equals(r38) == false) goto L29;
        int r39 = r4.zzd();
        int r40 = r4.zze();
        boolean r111 = false;
    L21:
        if (r39 >= r40) goto L28;
        if (r111 == true) goto L28;
        int r112 = r39 + 1;
        if (((char) r4.zzM()[r39]) != ')') goto L26;
        r111 = true;
    L27:
        r39 = r112;
        goto L21
    L26:
        r111 = false;
    L28:
        r6 = r4.zzA((r39 - 1) - r4.zzd(), zzfxs.zzc).trim();
    L31:
        if (")".equals(zza(r4, r5)) == true) goto L33;
    L29:
        r6 = null;
        goto L31
    }
}
