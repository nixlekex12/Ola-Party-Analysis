package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class LifecycleActivity {
    private final Object zza;

    public LifecycleActivity(@NonNull Activity r2) {
        Preconditions.checkNotNull(r2, "Activity must not be null");
        this.zza = r2;
    }

    @KeepForSdk
    public LifecycleActivity(@NonNull ContextWrapper r1) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public final Activity zza() {
        return (Activity) this.zza;
    }

    @NonNull
    public final FragmentActivity zzb() {
        return (FragmentActivity) this.zza;
    }

    public final boolean zzc() {
        return this.zza instanceof Activity;
    }

    public final boolean zzd() {
        return this.zza instanceof FragmentActivity;
    }
}
