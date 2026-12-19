package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes2.dex */
public final class zzo {
    private static final Uri zza = null;

    @Nullable
    private final String zzb;

    @Nullable
    private final String zzc;

    @Nullable
    private final ComponentName zzd;
    private final int zze;
    private final boolean zzf;

    static {
        zza = new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority("com.google.android.gms.chimera").build();
    }

    public zzo(ComponentName r1, int r2) {
        Preconditions.checkNotNull(r1);
        this.zzd = r1;
        this.zze = 4225;
        this.zzf = false;
    }

    public zzo(String r2, int r3, boolean r4) {
        this(r2, "com.google.android.gms", 4225, false);
    }

    public zzo(String r1, String r2, int r3, boolean r4) {
        Preconditions.checkNotEmpty(r1);
        this.zzb = r1;
        Preconditions.checkNotEmpty(r2);
        this.zzc = r2;
        this.zzd = null;
        this.zze = 4225;
        this.zzf = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzo) == true) goto L8;
        return false;
    L8:
        zzo r6 = (zzo) r5;
        if (Objects.equal(this.zzb, r6.zzb) == true) goto L11;
    L17:
        return false;
    L11:
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L17;
        if (Objects.equal(this.zzd, r6.zzd) == false) goto L17;
        if (this.zzf != r6.zzf) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, this.zzc, this.zzd, 4225, Boolean.valueOf(this.zzf)});
    }

    public final String toString() {
        String r0 = this.zzb;
        if (r0 != null) goto L6;
        Preconditions.checkNotNull(this.zzd);
        return this.zzd.flattenToString();
    L6:
        return r0;
    }

    @Nullable
    public final ComponentName zza() {
        return this.zzd;
    }

    public final Intent zzb(Context r6) {
        if (this.zzb == null) goto L20;
        Intent r2 = null;
        if (this.zzf == false) goto L16;
        Bundle r1 = new Bundle();
        r1.putString("serviceActionBundleKey", this.zzb);
        Bundle r7 = r6.getContentResolver().call(zza, "serviceIntentCall", null, r1);     // Catch: IllegalArgumentException -> L9
    L11:
        if (r7 == null) goto L14;
        r2 = (Intent) r7.getParcelable("serviceResponseIntentKey");
    L14:
        if (r2 != null) goto L16;
        Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.zzb)));
    L9:
        e = move-exception;
        Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
        r7 = null;
    L16:
        if (r2 == null) goto L18;
        return r2;
    L18:
        return new Intent(this.zzb).setPackage(this.zzc);
    L20:
        return new Intent().setComponent(this.zzd);
    }

    @Nullable
    public final String zzc() {
        return this.zzc;
    }
}
