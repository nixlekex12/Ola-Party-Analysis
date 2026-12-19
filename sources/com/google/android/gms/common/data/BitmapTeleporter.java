package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
@SafeParcelable.Class(creator = "BitmapTeleporterCreator")
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @Nullable
    @SafeParcelable.Field(id = 2)
    ParcelFileDescriptor zab;

    @SafeParcelable.Field(id = 3)
    final int zac;

    @Nullable
    private Bitmap zad;
    private boolean zae;
    private File zaf;

    static {
        CREATOR = new zaa();
    }

    @SafeParcelable.Constructor
    BitmapTeleporter(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) ParcelFileDescriptor r2, @SafeParcelable.Param(id = 3) int r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    @KeepForSdk
    public BitmapTeleporter(@NonNull Bitmap r2) {
        this.zaa = 1;
        this.zad = r2;
        this.zae = true;
    }

    private static final void zaa(Closeable r2) {
        r2.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("BitmapTeleporter", "Could not close stream", e);
    }

    @Nullable
    @KeepForSdk
    public Bitmap get() {
        if (this.zae == true) goto L15;
        DataInputStream r0 = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream((ParcelFileDescriptor) Preconditions.checkNotNull(this.zab)));
        byte[] r1 = new byte[r0.readInt()];     // Catch: Throwable -> L7 IOException -> L9
        int r2 = r0.readInt();     // Catch: Throwable -> L7 IOException -> L9
        int r3 = r0.readInt();     // Catch: Throwable -> L7 IOException -> L9
        Bitmap.Config r4 = Bitmap.Config.valueOf(r0.readUTF());     // Catch: Throwable -> L7 IOException -> L9
        r0.read(r1);     // Catch: Throwable -> L7 IOException -> L9
        zaa(r0);
        ByteBuffer r5 = ByteBuffer.wrap(r1);
        Bitmap r6 = Bitmap.createBitmap(r2, r3, r4);
        r6.copyPixelsFromBuffer(r5);
        this.zad = r6;
        this.zae = true;
        goto L15
    L7:
        th = move-exception;
        zaa(r0);
        throw th;
    L9:
        e = move-exception;
        throw new IllegalStateException("Could not read from parcel file descriptor", e);     // Catch: Throwable -> L7
    L15:
        return this.zad;
    }

    @KeepForSdk
    public void release() {
        if (this.zae == true) goto L11;
        ((ParcelFileDescriptor) Preconditions.checkNotNull(this.zab)).close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        Log.w("BitmapTeleporter", "Could not close PFD", e);
        return;
    }

    @KeepForSdk
    public void setTempDir(@NonNull File r2) {
        if (r2 == null) goto L6;
        this.zaf = r2;
        return;
    L6:
        throw new NullPointerException("Cannot set null temp directory");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r7, int r8) {
        if (this.zab != null) goto L25;
        Bitmap r0 = (Bitmap) Preconditions.checkNotNull(this.zad);
        ByteBuffer r1 = ByteBuffer.allocate(r0.getRowBytes() * r0.getHeight());
        r0.copyPixelsToBuffer(r1);
        byte[] r2 = r1.array();
        File r3 = this.zaf;
        if (r3 == null) goto L24;
        File r4 = File.createTempFile("teleporter", ".tmp", r3);     // Catch: IOException -> L20
        FileOutputStream r5 = new FileOutputStream(r4);     // Catch: FileNotFoundException -> L18
        this.zab = ParcelFileDescriptor.open(r4, 268435456);     // Catch: FileNotFoundException -> L18
        r4.delete();
        DataOutputStream r6 = new DataOutputStream(new BufferedOutputStream(r5));
        r6.writeInt(r2.length);     // Catch: Throwable -> L11 IOException -> L13
        r6.writeInt(r0.getWidth());     // Catch: Throwable -> L11 IOException -> L13
        r6.writeInt(r0.getHeight());     // Catch: Throwable -> L11 IOException -> L13
        r6.writeUTF(r0.getConfig().toString());     // Catch: Throwable -> L11 IOException -> L13
        r6.write(r2);     // Catch: Throwable -> L11 IOException -> L13
        zaa(r6);
        goto L25
    L11:
        th = move-exception;
        zaa(r6);
        throw th;
    L13:
        e = move-exception;
        throw new IllegalStateException("Could not write into unlinked file", e);     // Catch: Throwable -> L11
    L19:
        throw new IllegalStateException("Temporary file is somehow already deleted");
    L20:
        e = move-exception;
        throw new IllegalStateException("Could not create temporary file", e);
    L24:
        throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
    L25:
        int r9 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeInt(r7, 1, this.zaa);
        ParcelFileDescriptor r10 = this.zab;
        SafeParcelWriter.writeParcelable(r7, 2, r10, r8 | 1, false);
        SafeParcelWriter.writeInt(r7, 3, this.zac);
        SafeParcelWriter.finishObjectHeader(r7, r9);
        this.zab = null;
    }
}
