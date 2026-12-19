package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzana implements zzalv {
    private final zzfu zza;
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzana(List r10) {
        this.zza = new zzfu();
        String r2 = "sans-serif";
        boolean r3 = true;
        if (r10.size() == 1) goto L5;
    L22:
        this.zzc = 0;
        this.zzd = -1;
        this.zze = "sans-serif";
        this.zzb = false;
        this.zzf = 0.85f;
        this.zzg = -1;
        return;
    L5:
        if (((byte[]) r10.get(0)).length != 48) goto L7;
    L8:
        byte[] r11 = (byte[]) r10.get(0);
        this.zzc = r11[24];
        this.zzd = ((((r11[26] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r11[27] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r11[28] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r11[29] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (true != "Serif".equals(zzgd.zzB(r11, 43, r11.length - 43))) goto L12;
        r2 = "serif";
    L12:
        this.zze = r2;
        int r0 = r11[25] * 20;
        this.zzg = r0;
        if ((r11[0] & 32) != 0) goto L16;
        r3 = false;
    L16:
        this.zzb = r3;
        if (r3 == false) goto L20;
        this.zzf = Math.max(0.0f, Math.min(((r11[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r11[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) / r0, 0.95f));
        return;
    L20:
        this.zzf = 0.85f;
        return;
    L7:
        if (((byte[]) r10.get(0)).length != 53) goto L22;
        goto L8
    }

    private static void zzb(SpannableStringBuilder r1, int r2, int r3, int r4, int r5, int r6) {
        if (r2 == r3) goto L5;
        int r7 = (r2 & 255) << 24;
        r1.setSpan(new ForegroundColorSpan((r2 >>> 8) | r7), r4, r5, r6 | 33);
        return;
    }

    private static void zzc(SpannableStringBuilder r4, int r5, int r6, int r7, int r8, int r9) {
        if (r5 == r6) goto L20;
        int r10 = r9 | 33;
        int r11 = r5 & 1;
        int r0 = r5 & 2;
        boolean r2 = true;
        if (r11 == 0) goto L8;
        if (r0 == 0) goto L7;
        StyleSpan r1 = new StyleSpan(3);
    L10:
        r4.setSpan(r1, r7, r8, r10);
    L13:
        if ((r5 & 4) != 0) goto L19;
        if (r11 != 0) goto L21;
        if (r2 == true) goto L22;
        Object r12 = new StyleSpan(0);
    L17:
        r4.setSpan(r12, r7, r8, r10);
        return;
    L22:
        return;
    L21:
        return;
    L19:
        r12 = new UnderlineSpan();
        goto L17
    L7:
        r4.setSpan(new StyleSpan(1), r7, r8, r10);
    L11:
        r2 = false;
        goto L13
    L8:
        if (r0 == 0) goto L11;
        r1 = new StyleSpan(2);
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzalv
    public final void zza(byte[] r20, int r21, int r22, zzalu r23, zzev r24) {
        this.zza.zzI(r20, r21 + r22);
        this.zza.zzK(r21);
        zzfu r1 = this.zza;
        int r4 = 2;
        int r5 = 1;
        if (r1.zzb() < 2) goto L5;
        boolean r3 = true;
    L6:
        zzeq.zzd(r3);
        int r6 = r1.zzq();
        if (r6 != 0) goto L9;
        String r2 = "";
    L15:
        if (r2.isEmpty() == false) goto L18;
        r24.zza(new zzaln(zzgbc.zzm(), -9223372036854775807L, -9223372036854775807L));
        return;
    L18:
        SpannableStringBuilder r7 = new SpannableStringBuilder(r2);
        zzc(r7, this.zzc, 0, 0, r7.length(), 16711680);
        zzb(r7, this.zzd, -1, 0, r7.length(), 16711680);
        String r8 = this.zze;
        int r9 = r7.length();
        if (r8 == "sans-serif") goto L21;
        r7.setSpan(new TypefaceSpan(r8), 0, r9, 16711713);
    L21:
        float r10 = this.zzf;
    L22:
        zzfu r11 = this.zza;
        if (r11.zzb() < 8) goto L55;
        int r12 = r11.zzd();
        int r13 = r11.zzg();
        int r14 = this.zza.zzg();
        if (r14 != 1937013100) goto L45;
        if (this.zza.zzb() < r4) goto L29;
        boolean r15 = true;
    L30:
        zzeq.zzd(r15);
        int r16 = this.zza.zzq();
        int r17 = 0;
    L31:
        if (r17 >= r16) goto L54;
        zzfu r18 = this.zza;
        if (r18.zzb() < 12) goto L35;
        boolean r19 = true;
    L36:
        zzeq.zzd(r19);
        int r110 = r18.zzq();
        int r111 = r18.zzq();
        r18.zzL(r4);
        int r112 = r18.zzm();
        r18.zzL(r5);
        int r113 = r18.zzg();
        if (r111 <= r7.length()) goto L39;
        zzfk.zzf("Tx3gParser", "Truncating styl end (" + r111 + ") to cueText.length() (" + r7.length() + ").");
        int r25 = r7.length();
    L40:
        if (r110 < r25) goto L42;
        zzfk.zzf("Tx3gParser", "Ignoring styl with start (" + r110 + ") >= end (" + r25 + ").");
    L43:
        r17 = r17 + 1;
        r16 = r16;
        r4 = 2;
        r5 = 1;
        goto L31
    L42:
        int r114 = r25;
        zzc(r7, r112, this.zzc, r110, r114, 0);
        zzb(r7, r113, this.zzd, r110, r114, 0);
        goto L43
    L39:
        r25 = r111;
        goto L40
    L35:
        r19 = false;
    L54:
        this.zza.zzK(r12 + r13);
        r5 = 1;
        goto L22
    L29:
        r15 = false;
        goto L30
    L45:
        if (r14 == 1952608120) goto L47;
    L53:
        r4 = 2;
        goto L54
    L47:
        if (this.zzb == false) goto L53;
        r4 = 2;
        if (this.zza.zzb() < 2) goto L51;
        boolean r26 = true;
    L52:
        zzeq.zzd(r26);
        r10 = Math.max(0.0f, Math.min(this.zza.zzq() / this.zzg, 0.95f));
        goto L54
    L51:
        r26 = false;
        goto L52
    L55:
        zzeg r27 = new zzeg();
        r27.zzl(r7);
        r27.zze(r10, 0);
        r27.zzf(0);
        r24.zza(new zzaln(zzgbc.zzn(r27.zzp()), -9223372036854775807L, -9223372036854775807L));
        return;
    L9:
        int r28 = r1.zzd();
        Charset r29 = r1.zzB();
        int r30 = r1.zzd() - r28;
        if (r29 != null) goto L13;
        r29 = zzfxs.zzc;
    L13:
        r2 = r1.zzA(r6 - r30, r29);
        goto L15
    L5:
        r3 = false;
        goto L6
    }
}
