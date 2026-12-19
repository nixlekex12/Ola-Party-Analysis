package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzm {
    private Bundle zza;
    private List zzb;
    private boolean zzc;
    private int zzd;
    private final Bundle zze;
    private final Bundle zzf;
    private final List zzg;
    private int zzh;
    private String zzi;
    private final List zzj;
    private int zzk;
    private final int zzl;
    private long zzm;

    public zzm() {
        this.zza = new Bundle();
        this.zzb = new ArrayList();
        this.zzc = false;
        this.zzd = -1;
        this.zze = new Bundle();
        this.zzf = new Bundle();
        this.zzg = new ArrayList();
        this.zzh = -1;
        this.zzi = null;
        this.zzj = new ArrayList();
        this.zzk = 60000;
        this.zzl = RequestConfiguration.PublisherPrivacyPersonalizationState.DEFAULT.getValue();
        this.zzm = 0;
    }

    public final zzl zza() {
        Bundle r15 = this.zze;
        Bundle r5 = this.zza;
        Bundle r2 = this.zzf;
        List r7 = this.zzb;
        boolean r8 = this.zzc;
        int r9 = this.zzd;
        int r3 = this.zzh;
        String r4 = this.zzi;
        List r6 = this.zzj;
        int r10 = this.zzl;
        return new zzl(8, -1, r5, -1, r7, r8, r9, false, null, null, null, null, r15, r2, this.zzg, null, null, false, null, r3, r4, r6, this.zzk, null, r10, this.zzm);
    }

    public final zzm zzb(Bundle r1) {
        this.zza = r1;
        return this;
    }

    public final zzm zzc(int r1) {
        this.zzk = r1;
        return this;
    }

    public final zzm zzd(boolean r1) {
        this.zzc = r1;
        return this;
    }

    public final zzm zze(List r1) {
        this.zzb = r1;
        return this;
    }

    public final zzm zzf(String r1) {
        this.zzi = r1;
        return this;
    }

    public final zzm zzg(long r1) {
        this.zzm = r1;
        return this;
    }

    public final zzm zzh(int r1) {
        this.zzd = r1;
        return this;
    }

    public final zzm zzi(int r1) {
        this.zzh = r1;
        return this;
    }
}
