package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqg {
    private final Class zza;
    private Map zzb;
    private final List zzc;
    private zzgqi zzd;
    private zzgtk zze;

    /* synthetic */ zzgqg(Class r1, zzgqf r2) {
        this.zzb = new HashMap();
        this.zzc = new ArrayList();
        this.zza = r1;
        this.zze = zzgtk.zza;
    }

    private final zzgqg zze(Object r12, zzghi r13, zzgwt r14, boolean r15) throws GeneralSecurityException {
        if (this.zzb == null) goto L35;
        if (r14.zzd() != zzgwj.zzb) goto L33;
        zzgxn r1 = zzgxn.zza;
        int r2 = r14.zzg().ordinal();
        if (r2 != 1) goto L9;
        zzgze r3 = zzgpm.zzb(r14.zza());
    L20:
        byte[] r4 = r3.zzc();
    L21:
        zzgqi r0 = new zzgqi(r12, zzgze.zzb(r4), r14.zzd(), r14.zzg(), r14.zza(), r14.zzc().zzg(), r13, null);
        Map r16 = this.zzb;
        List r17 = this.zzc;
        ArrayList r18 = new ArrayList();
        r18.add(r0);
        List r19 = (List) r16.put(zzgqi.zzd(r0), Collections.unmodifiableList(r18));
        if (r19 == null) goto L24;
        ArrayList r5 = new ArrayList();
        r5.addAll(r19);
        r5.add(r0);
        r16.put(zzgqi.zzd(r0), Collections.unmodifiableList(r5));
    L24:
        r17.add(r0);
        if (r15 == true) goto L27;
    L31:
        return this;
    L27:
        if (this.zzd != null) goto L30;
        this.zzd = r0;
        goto L31
    L30:
        throw new IllegalStateException("you cannot set two primary primitives");
    L9:
        if (r2 != 2) goto L11;
    L18:
        r3 = zzgpm.zza(r14.zza());
        goto L20
    L11:
        if (r2 != 3) goto L13;
        r4 = zzghd.zza;
        goto L21
    L13:
        if (r2 == 4) goto L18;
        throw new GeneralSecurityException("unknown output prefix type");
    L33:
        throw new GeneralSecurityException("only ENABLED key is allowed");
    L35:
        throw new IllegalStateException("addEntry cannot be called after build");
    }

    public final zzgqg zza(Object r2, zzghi r3, zzgwt r4) throws GeneralSecurityException {
        zze(r2, r3, r4, false);
        return this;
    }

    public final zzgqg zzb(Object r2, zzghi r3, zzgwt r4) throws GeneralSecurityException {
        zze(r2, r3, r4, true);
        return this;
    }

    public final zzgqg zzc(zzgtk r2) {
        if (this.zzb == null) goto L7;
        this.zze = r2;
        return this;
    L7:
        throw new IllegalStateException("setAnnotations cannot be called after build");
    }

    public final zzgqk zzd() throws GeneralSecurityException {
        Map r1 = this.zzb;
        if (r1 == null) goto L7;
        zzgqk r7 = new zzgqk(r1, this.zzc, this.zzd, this.zze, this.zza, null);
        this.zzb = null;
        return r7;
    L7:
        throw new IllegalStateException("build cannot be called twice");
    }
}
