package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.IOUtils;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LargeParcelTeleporterCreator")
@SafeParcelable.Reserved({1})
public final class zzbxs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbxs> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    ParcelFileDescriptor zza;
    private Parcelable zzb;
    private boolean zzc;

    static {
        CREATOR = new zzbxt();
    }

    @SafeParcelable.Constructor
    public zzbxs(@SafeParcelable.Param(id = 2) ParcelFileDescriptor r1) {
        this.zza = r1;
        this.zzc = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r8, int r9) {
        if (this.zza != null) goto L19;
        Parcel r0 = Parcel.obtain();
        this.zzb.writeToParcel(r0, 0);     // Catch: Throwable -> L16
        final byte[] r2 = r0.marshall();     // Catch: Throwable -> L16
        r0.recycle();
        ParcelFileDescriptor r1 = null;
        ParcelFileDescriptor[] r3 = ParcelFileDescriptor.createPipe();     // Catch: IOException -> L12
        final ParcelFileDescriptor.AutoCloseOutputStream r5 = new ParcelFileDescriptor.AutoCloseOutputStream(r3[1]);     // Catch: IOException -> L12
        zzcci.zza.execute(new zzbxr(r5, r2));     // Catch: IOException -> L10
        r1 = r3[0];     // Catch: IOException -> L10
    L15:
        this.zza = r1;
    L10:
        e = e;
    L14:
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error transporting the ad response", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "LargeParcelTeleporter.pipeData.2");
        IOUtils.closeQuietly(r5);
    L12:
        e = e;
        r5 = null;
    L16:
        th = move-exception;
        r0.recycle();
        throw th;
    L19:
        int r4 = SafeParcelWriter.beginObjectHeader(r8);
        SafeParcelWriter.writeParcelable(r8, 2, this.zza, r9, false);
        SafeParcelWriter.finishObjectHeader(r8, r4);
    }

    public final SafeParcelable zza(Parcelable.Creator r6) {
        if (this.zzc == false) goto L25;
        if (this.zza != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("File descriptor is empty, returning null.");
        return null;
    L8:
        DataInputStream r0 = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zza));
        int r2 = r0.readInt();     // Catch: Throwable -> L16 IOException -> L18
        byte[] r3 = new byte[r2];     // Catch: Throwable -> L16 IOException -> L18
        r0.readFully(r3, 0, r2);     // Catch: Throwable -> L16 IOException -> L18
        IOUtils.closeQuietly(r0);
        Parcel r1 = Parcel.obtain();
        r1.unmarshall(r3, 0, r2);     // Catch: Throwable -> L13
        r1.setDataPosition(0);     // Catch: Throwable -> L13
        this.zzb = (Parcelable) r6.createFromParcel(r1);     // Catch: Throwable -> L13
        r1.recycle();
        this.zzc = false;
    L13:
        th = move-exception;
        r1.recycle();
        throw th;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Could not read from parcel file descriptor", e);     // Catch: Throwable -> L16
        IOUtils.closeQuietly(r0);
        return null;
    L16:
        th = move-exception;
        IOUtils.closeQuietly(r0);
        throw th;
    L25:
        return (SafeParcelable) this.zzb;
    }
}
