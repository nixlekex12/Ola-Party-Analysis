package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CacheEntryParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzbcv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbcv> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getContentFileDescriptor", id = 2)
    private ParcelFileDescriptor zza;

    @SafeParcelable.Field(getter = "hasAdditionalMetadataFromReadV2", id = 3)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "isDownloaded", id = 4)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getCachedBytes", id = 5)
    private final long zzd;

    @SafeParcelable.Field(getter = "isGcacheHit", id = 6)
    private final boolean zze;

    static {
        CREATOR = new zzbcw();
    }

    public zzbcv() {
        this(null, false, false, 0, false);
    }

    @SafeParcelable.Constructor
    public zzbcv(@Nullable @SafeParcelable.Param(id = 2) ParcelFileDescriptor r1, @SafeParcelable.Param(id = 3) boolean r2, @SafeParcelable.Param(id = 4) boolean r3, @SafeParcelable.Param(id = 5) long r4, @SafeParcelable.Param(id = 6) boolean r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, zzb(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 3, zzd());
        SafeParcelWriter.writeBoolean(r5, 4, zzf());
        SafeParcelWriter.writeLong(r5, 5, zza());
        SafeParcelWriter.writeBoolean(r5, 6, zzg());
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final synchronized long zza() {
        monitor-enter(this);
        long r0 = this.zzd;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    final synchronized ParcelFileDescriptor zzb() {
        monitor-enter(this);
        ParcelFileDescriptor r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized InputStream zzc() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zza != null) goto L8;
        monitor-exit(this);
        return null;
    L8:
        ParcelFileDescriptor.AutoCloseInputStream r0 = new ParcelFileDescriptor.AutoCloseInputStream(this.zza);     // Catch: Throwable -> L11
        this.zza = null;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    }

    public final synchronized boolean zzd() {
        monitor-enter(this);
        boolean r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zze() {
        monitor-enter(this);
        if (this.zza == null) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzf() {
        monitor-enter(this);
        boolean r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzg() {
        monitor-enter(this);
        boolean r0 = this.zze;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
