package com.google.android.libraries.places.internal;

import android.content.Context;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.p;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzgf implements zzgi {
    private final zzgk zza;
    private final Context zzb;
    private final zzgr zzc;
    private final zzgf zzd;
    private final zzajg zze;

    /* synthetic */ zzgf(Context r1, zzgk r2, zzgr r3, zzge r4) {
        this.zzd = this;
        this.zza = r2;
        this.zzb = r1;
        this.zzc = r3;
        this.zze = zzajf.zza(zzcp.zza());
    }

    private final zzdf zzb() {
        return zzdg.zza(new zzgv(this.zzb), this.zzc, this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzgi
    public final PlacesClient zza() {
        zzgk r0 = this.zza;
        zzgx r1 = new zzgx(this.zzb);
        Context r2 = this.zzb.getApplicationContext();
        zzaje.zza(r2);
        RequestQueue r3 = p.a(r2);
        zzaje.zza(r3);
        zzdn r4 = zzdo.zza(r3, new zzfb());
        Context r5 = this.zzb.getApplicationContext();
        zzaje.zza(r5);
        RequestQueue r6 = p.a(r5);
        zzaje.zza(r6);
        zzfm r7 = zzfn.zza(r0, r1, r4, zzdu.zza(r6), zzb(), (zzcn) this.zze.zzb(), zzeo.zza(), zzes.zza(zzfq.zza()), zzew.zza(), zzfa.zza(zzfq.zza()));
        Context r8 = this.zzb.getApplicationContext();
        zzaje.zza(r8);
        FusedLocationProviderClient r9 = LocationServices.getFusedLocationProviderClient(r8);
        zzaje.zza(r9);
        zzcy r10 = zzcz.zza(r9, new zzgb(new zzfx()));
        Context r11 = this.zzb.getApplicationContext();
        zzaje.zza(r11);
        return zzeh.zza(r7, r10, zzde.zza(r11, (zzcn) this.zze.zzb()), zzb(), (zzcn) this.zze.zzb());
    }
}
