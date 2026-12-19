package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class zzhl {
    public zzhl() {
    }

    public static zzhl zzg() {
        return zzr(3).zzf();
    }

    public static zzhl zzh(String r1) {
        r1.getClass();
        zzhk r0 = zzr(6);
        r0.zzd(r1);
        return r0.zzf();
    }

    public static zzhl zzi(String r1, Status r2) {
        r1.getClass();
        r2.getClass();
        zzhk r0 = zzr(7);
        r0.zzd(r1);
        r0.zze(r2);
        return r0.zzf();
    }

    public static zzhl zzj(List r1) {
        r1.getClass();
        zzhk r0 = zzr(5);
        r0.zzc(r1);
        return r0.zzf();
    }

    public static zzhl zzk() {
        return zzr(2).zzf();
    }

    public static zzhl zzl() {
        zzhk r0 = zzr(10);
        r0.zze(new Status(16));
        return r0.zzf();
    }

    public static zzhl zzm(AutocompletePrediction r1, Status r2) {
        r2.getClass();
        zzhk r0 = zzr(9);
        r0.zzb(r1);
        r0.zze(r2);
        return r0.zzf();
    }

    public static zzhl zzn(Place r1) {
        r1.getClass();
        zzhk r0 = zzr(8);
        r0.zza(r1);
        return r0.zzf();
    }

    public static zzhl zzo() {
        return zzr(1).zzf();
    }

    public static zzhl zzp() {
        return zzr(4).zzf();
    }

    public static zzhl zzq(Status r1) {
        r1.getClass();
        zzhk r0 = zzr(10);
        r0.zze(r1);
        return r0.zzf();
    }

    private static zzhk zzr(int r1) {
        zzhd r0 = new zzhd();
        r0.zzg(r1);
        return r0;
    }

    @Nullable
    public abstract Status zza();

    @Nullable
    public abstract AutocompletePrediction zzb();

    @Nullable
    public abstract Place zzc();

    @Nullable
    public abstract zzjq zzd();

    @Nullable
    public abstract String zze();

    public abstract int zzf();
}
