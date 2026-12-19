package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "PublicKeyCredentialDescriptorCreator")
@SafeParcelable.Reserved({1})
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = null;
    private static final com.google.android.gms.internal.fido.zzau zza = null;

    @NonNull
    @SafeParcelable.Field(getter = "getTypeAsString", id = 2, type = "java.lang.String")
    private final PublicKeyCredentialType zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getId", id = 3)
    private final byte[] zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getTransports", id = 4)
    private final List zzd;

    public static class UnsupportedPubKeyCredDescriptorException extends Exception {
        public UnsupportedPubKeyCredDescriptorException(@NonNull String r1) {
            super(r1);
        }

        public UnsupportedPubKeyCredDescriptorException(@NonNull String r1, @NonNull Throwable r2) {
            super(r1, r2);
        }
    }

    static {
        zza = com.google.android.gms.internal.fido.zzau.zzi(com.google.android.gms.internal.fido.zzh.zza, com.google.android.gms.internal.fido.zzh.zzb);
        CREATOR = new zzam();
    }

    @SafeParcelable.Constructor
    public PublicKeyCredentialDescriptor(@NonNull @SafeParcelable.Param(id = 2) String r1, @NonNull @SafeParcelable.Param(id = 3) byte[] r2, @Nullable @SafeParcelable.Param(id = 4) List<Transport> r3) {
        Preconditions.checkNotNull(r1);
        this.zzb = PublicKeyCredentialType.fromString(r1);     // Catch: PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException -> L6
        this.zzc = (byte[]) Preconditions.checkNotNull(r2);
        this.zzd = r3;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public boolean equals(@NonNull Object r5) {
        if ((r5 instanceof PublicKeyCredentialDescriptor) == true) goto L5;
        return false;
    L5:
        PublicKeyCredentialDescriptor r6 = (PublicKeyCredentialDescriptor) r5;
        if (this.zzb.equals(r6.zzb) == true) goto L9;
        return false;
    L9:
        if (Arrays.equals(this.zzc, r6.zzc) == true) goto L11;
        return false;
    L11:
        List r0 = this.zzd;
        if (r0 == null) goto L14;
    L17:
        if (r0 == null) goto L26;
        List r3 = r6.zzd;
        if (r3 == null) goto L26;
        if (r0.containsAll(r3) == false) goto L26;
        if (r6.zzd.containsAll(this.zzd) == false) goto L26;
        return true;
    L26:
        return false;
    L14:
        if (r6.zzd != null) goto L17;
        return true;
    }

    @NonNull
    public byte[] getId() {
        return this.zzc;
    }

    @Nullable
    public List<Transport> getTransports() {
        return this.zzd;
    }

    @NonNull
    public PublicKeyCredentialType getType() {
        return this.zzb;
    }

    @NonNull
    public String getTypeAsString() {
        return this.zzb.toString();
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)), this.zzd});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, getTypeAsString(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getId(), false);
        SafeParcelWriter.writeTypedList(r4, 4, getTransports(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
