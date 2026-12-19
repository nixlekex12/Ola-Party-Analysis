package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzghp {
    private final List zza;
    private final zzgtk zzb;
    private boolean zzc;

    public zzghp() {
        this.zza = new ArrayList();
        this.zzb = zzgtk.zza;
        this.zzc = false;
    }

    static /* bridge */ /* synthetic */ void zzc(zzghp r0) {
        r0.zzd();
    }

    private final void zzd() {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzghn.zzi((zzghn) r0.next(), false);
        goto L4
    }

    public final zzghp zza(zzghn r2) {
        if (zzghn.zzf(r2) != null) goto L10;
        if (zzghn.zzj(r2) == false) goto L7;
        zzd();
    L7:
        zzghn.zzh(r2, this);
        this.zza.add(r2);
        return this;
    L10:
        throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
    }

    public final zzght zzb() throws GeneralSecurityException {
        if (this.zzc == true) goto L76;
        char r1 = 1;
        this.zzc = true;
        List r2 = this.zza;
        zzgwr r3 = zzgwu.zzd();
        ArrayList r4 = new ArrayList(r2.size());
        List r5 = this.zza;
        char r6 = 0;
        int r7 = 0;
    L6:
        if (r7 >= (r5.size() - 1)) goto L15;
        int r8 = r7 + 1;
        if (zzghn.zze((zzghn) r5.get(r7)) != zzgho.zza()) goto L14;
        if (zzghn.zze((zzghn) r5.get(r8)) == zzgho.zza()) goto L14;
        throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
    L14:
        r7 = r8;
        goto L6
    L15:
        HashSet r9 = new HashSet();
        Iterator r10 = this.zza.iterator();
        Integer r11 = null;
    L17:
        if (r10.hasNext() == false) goto L70;
        zzghn r12 = (zzghn) r10.next();
        zzghn.zzb(r12);
        if (zzghn.zze(r12) == null) goto L69;
        if (zzghn.zze(r12) != zzgho.zza()) goto L30;
        int r13 = 0;
    L23:
        if (r13 != 0) goto L25;
    L26:
        SecureRandom r14 = new SecureRandom();
        byte[] r15 = new byte[4];
        int r16 = 0;
    L27:
        if (r16 != 0) goto L29;
        r14.nextBytes(r15);
        r16 = ((((r15[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r15[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r15[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r15[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        goto L27
    L29:
        r13 = r16;
        goto L23
    L25:
        if (r9.contains(Integer.valueOf(r13)) == true) goto L26;
    L31:
        Integer r17 = Integer.valueOf(r13);
        if (r9.contains(r17) == true) goto L67;
        r9.add(r17);
        zzghn.zza(r12);
        if (r1 == zzghn.zzg(r12).zza()) goto L36;
        Integer r18 = null;
    L37:
        zzghi r19 = zzgpb.zzb().zza(zzghn.zzg(r12), r18);
        zzghr r110 = new zzghr(r19, zzghn.zzb(r12), r13, zzghn.zzj(r12), null);
        zzghk r111 = zzghn.zzb(r12);
        zzgql r20 = (zzgql) zzgpl.zzc().zzd(r19, zzgql.class, zzgic.zza());
        Integer r112 = r20.zzf();
        if (r112 != null) goto L40;
    L44:
        zzghk r113 = zzghk.zza;
        if (r113.equals(r111) == false) goto L48;
        zzgwj r114 = zzgwj.zzb;
    L53:
        zzgws r115 = zzgwt.zze();
        zzgwe r116 = zzgwh.zza();
        r116.zzb(r20.zzg());
        r116.zzc(r20.zze());
        r116.zza(r20.zzb());
        r115.zza(r116);
        r115.zzd(r114);
        r115.zzb(r13);
        r115.zzc(r20.zzc());
        r3.zza((zzgwt) r115.zzbn());
        if (zzghn.zzj(r12) == false) goto L63;
        if (r11 != null) goto L62;
        if (zzghn.zzb(r12) != r113) goto L60;
        r11 = r17;
        goto L63
    L60:
        throw new GeneralSecurityException("Primary key is not enabled");
    L62:
        throw new GeneralSecurityException("Two primaries were set");
    L63:
        r4.add(r110);
        r1 = 1;
        r6 = 0;
        goto L17
    L48:
        if (zzghk.zzb.equals(r111) == false) goto L51;
        r114 = zzgwj.zzc;
        goto L53
    L51:
        if (zzghk.zzc.equals(r111) == false) goto L65;
        r114 = zzgwj.zzd;
        goto L53
    L65:
        throw new IllegalStateException("Unknown key status");
    L40:
        if (r112.intValue() == r13) goto L44;
        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
    L36:
        r18 = r17;
        goto L37
    L67:
        throw new GeneralSecurityException("Id " + r13 + " is used twice in the keyset");
    L30:
        zzghn.zze(r12);
        r13 = 0;
        goto L31
    L69:
        throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
    L70:
        if (r11 == null) goto L74;
        r3.zzb(r11.intValue());
        zzgwu r21 = (zzgwu) r3.zzbn();
        zzght.zze(r21);
        return new zzght(r21, r4, this.zzb, null);
    L74:
        throw new GeneralSecurityException("No primary was set");
    L76:
        throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
    }
}
