package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzght {
    private final zzgwu zza;
    private final List zzb;
    private final zzgtk zzc;

    private zzght(zzgwu r1, List r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = zzgtk.zza;
    }

    /* synthetic */ zzght(zzgwu r1, List r2, zzgtk r3, zzghs r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static final zzght zza(zzgwu r2) throws GeneralSecurityException {
        zzh(r2);
        return new zzght(r2, zzg(r2));
    }

    public static final zzght zzb(zzghx r3) throws GeneralSecurityException {
        zzghp r0 = new zzghp();
        zzghn r1 = new zzghn(r3, null);
        r1.zzd();
        r1.zzc();
        r0.zza(r1);
        return r0.zzb();
    }

    static /* bridge */ /* synthetic */ void zze(zzgwu r0) {
        zzh(r0);
    }

    private final Object zzf(zzgoi r10, Class r11, Class r12) throws GeneralSecurityException {
        Charset r13 = zzgif.zza;
        zzgwu r14 = this.zza;
        int r0 = r14.zzc();
        Iterator r15 = r14.zzh().iterator();
        int r1 = 0;
        int r3 = 0;
        boolean r4 = false;
        boolean r5 = true;
    L4:
        if (r15.hasNext() == false) goto L30;
        zzgwt r6 = (zzgwt) r15.next();
        if (r6.zzd() != zzgwj.zzb) goto L4;
        if (r6.zzl() == false) goto L29;
        if (r6.zzg() == zzgxn.zza) goto L27;
        if (r6.zzd() == zzgwj.zza) goto L25;
        if (r6.zza() != r0) goto L20;
        if (r4 == true) goto L18;
        r4 = true;
        goto L20
    L18:
        throw new GeneralSecurityException("keyset contains multiple primary keys");
    L20:
        if (r6.zzc().zzc() == zzgwg.zzd) goto L22;
        boolean r7 = false;
    L23:
        r5 = r5 & r7;
        r3 = r3 + 1;
        goto L4
    L22:
        r7 = true;
        goto L23
    L25:
        throw new GeneralSecurityException(String.format("key %d has unknown status", new Object[]{Integer.valueOf(r6.zza())}));
    L27:
        throw new GeneralSecurityException(String.format("key %d has unknown prefix", new Object[]{Integer.valueOf(r6.zza())}));
    L29:
        throw new GeneralSecurityException(String.format("key %d has no key data", new Object[]{Integer.valueOf(r6.zza())}));
    L30:
        if (r3 == 0) goto L58;
        if (r4 == true) goto L36;
        if (r5 == true) goto L36;
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    L36:
        zzgqg r16 = zzgqk.zza(r12);
        r16.zzc(this.zzc);
    L38:
        if (r1 >= this.zzb.size()) goto L55;
        zzgwt r2 = this.zza.zze(r1);
        if (r2.zzd().equals(zzgwj.zzb) == false) goto L54;
        zzghr r8 = (zzghr) this.zzb.get(r1);
        if (r8 == null) goto L53;
        zzghi r9 = r8.zza();
        Object r17 = zzgpi.zza().zzc(r9, r12);     // Catch: GeneralSecurityException -> L49
        if (r2.zza() != this.zza.zzc()) goto L48;
        r16.zzb(r17, r9, r2);
        goto L54
    L48:
        r16.zza(r17, r9, r2);
    L49:
        e = move-exception;
        throw new GeneralSecurityException("Unable to get primitive " + r12.toString() + " for key of type " + r2.zzc().zzg() + ", see https://developers.google.com/tink/faq/registration_errors", e);
    L53:
        throw new GeneralSecurityException("Key parsing of key with index " + r1 + " and type_url " + r2.zzc().zzg() + " failed, unable to get primitive");
    L54:
        r1 = r1 + 1;
        goto L38
    L55:
        zzgqk r18 = r16.zzd();
        int r19 = zzgib.zza;
        return zzgpi.zza().zzd(r18, r11);
    L58:
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }

    private static List zzg(zzgwu r11) {
        ArrayList r0 = new ArrayList(r11.zza());
        Iterator r1 = r11.zzh().iterator();
    L4:
        if (r1.hasNext() == false) goto L33;
        zzgwt r2 = (zzgwt) r1.next();
        int r6 = r2.zza();
        int r3 = r2.zza();     // Catch: GeneralSecurityException -> L31
        if (r2.zzg() != zzgxn.zzd) goto L9;
        Integer r4 = null;
    L10:
        zzgql r5 = zzgql.zza(r2.zzc().zzg(), r2.zzc().zzf(), r2.zzc().zzc(), r2.zzg(), r4);     // Catch: GeneralSecurityException -> L31
        zzgpl r7 = zzgpl.zzc();     // Catch: GeneralSecurityException -> L31
        zzgic r8 = zzgic.zza();     // Catch: GeneralSecurityException -> L31
        if (r7.zzj(r5) == true) goto L13;
        zzghi r9 = new zzgou(r5, r8);     // Catch: GeneralSecurityException -> L31
    L14:
        zzgwj r10 = r2.zzd();     // Catch: GeneralSecurityException -> L31
        zzgwj r12 = zzgwj.zza;     // Catch: GeneralSecurityException -> L31
        int r13 = r10.ordinal();     // Catch: GeneralSecurityException -> L31
        if (r13 == 1) goto L24;
        if (r13 == 2) goto L23;
        if (r13 == 3) goto L20;
        throw new GeneralSecurityException("Unknown key status");     // Catch: GeneralSecurityException -> L31
    L20:
        zzghk r14 = zzghk.zzc;     // Catch: GeneralSecurityException -> L31
    L25:
        zzghk r15 = r14;
        if (r6 != r11.zzc()) goto L28;
        boolean r16 = true;
    L29:
        r0.add(new zzghr(r9, r15, r6, r16, null));     // Catch: GeneralSecurityException -> L31
        goto L4
    L28:
        r16 = false;
        goto L29
    L23:
        r14 = zzghk.zzb;     // Catch: GeneralSecurityException -> L31
        goto L25
    L24:
        r14 = zzghk.zza;     // Catch: GeneralSecurityException -> L31
        goto L25
    L13:
        r9 = r7.zza(r5, r8);     // Catch: GeneralSecurityException -> L31
        goto L14
    L9:
        r4 = Integer.valueOf(r3);     // Catch: GeneralSecurityException -> L31
    L31:
        r0.add(null);
        goto L4
    L33:
        return Collections.unmodifiableList(r0);
    }

    private static void zzh(zzgwu r1) throws GeneralSecurityException {
        if (r1 == null) goto L7;
        if (r1.zza() <= 0) goto L7;
        return;
    L7:
        throw new GeneralSecurityException("empty keyset");
    }

    public final String toString() {
        Charset r0 = zzgif.zza;
        zzgww r1 = zzgwz.zza();
        zzgwu r2 = this.zza;
        r1.zzb(r2.zzc());
        Iterator r3 = r2.zzh().iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        zzgwt r4 = (zzgwt) r3.next();
        zzgwx r5 = zzgwy.zza();
        r5.zzd(r4.zzc().zzg());
        r5.zzc(r4.zzd());
        r5.zzb(r4.zzg());
        r5.zza(r4.zza());
        r1.zza((zzgwy) r5.zzbn());
        goto L4
    L7:
        return ((zzgwz) r1.zzbn()).toString();
    }

    final zzgwu zzc() {
        return this.zza;
    }

    public final Object zzd(zzghc r2, Class r3) throws GeneralSecurityException {
        Class r0 = zzgib.zza(r3);
        if (r0 == null) goto L7;
        return zzf((zzgoi) r2, r3, r0);
    L7:
        throw new GeneralSecurityException("No wrapper found for ".concat(r3.getName()));
    }
}
