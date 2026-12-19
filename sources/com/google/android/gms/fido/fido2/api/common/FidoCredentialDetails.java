package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "FidoCredentialDetailsCreator")
public class FidoCredentialDetails extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getUserName", id = 1)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getUserDisplayName", id = 2)
    private final String zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getUserId", id = 3)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getCredentialId", id = 4)
    private final byte[] zzd;

    @SafeParcelable.Field(getter = "getIsDiscoverable", id = 5)
    private final boolean zze;

    @SafeParcelable.Field(getter = "getIsPaymentCredential", id = 6)
    private final boolean zzf;

    static {
        CREATOR = new zzy();
    }

    @SafeParcelable.Constructor
    FidoCredentialDetails(@Nullable @SafeParcelable.Param(id = 1) String r1, @Nullable @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) byte[] r3, @NonNull @SafeParcelable.Param(id = 4) byte[] r4, @SafeParcelable.Param(id = 5) boolean r5, @SafeParcelable.Param(id = 6) boolean r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    @NonNull
    public static FidoCredentialDetails deserializeFromBytes(@NonNull byte[] r1) {
        return (FidoCredentialDetails) SafeParcelableSerializer.deserializeFromBytes(r1, CREATOR);
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof FidoCredentialDetails) == true) goto L5;
        return false;
    L5:
        FidoCredentialDetails r5 = (FidoCredentialDetails) r4;
        if (Objects.equal(this.zza, r5.zza) == true) goto L8;
    L19:
        return false;
    L8:
        if (Objects.equal(this.zzb, r5.zzb) == false) goto L19;
        if (Arrays.equals(this.zzc, r5.zzc) == false) goto L19;
        if (Arrays.equals(this.zzd, r5.zzd) == false) goto L19;
        if (this.zze != r5.zze) goto L19;
        if (this.zzf != r5.zzf) goto L19;
        return true;
    }

    @NonNull
    public byte[] getCredentialId() {
        return this.zzd;
    }

    public boolean getIsDiscoverable() {
        return this.zze;
    }

    public boolean getIsPaymentCredential() {
        return this.zzf;
    }

    @Nullable
    public String getUserDisplayName() {
        return this.zzb;
    }

    @Nullable
    public byte[] getUserId() {
        return this.zzc;
    }

    @Nullable
    public String getUserName() {
        return this.zza;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, Boolean.valueOf(this.zze), Boolean.valueOf(this.zzf)});
    }

    @NonNull
    public byte[] serializeToBytes() {
        return SafeParcelableSerializer.serializeToBytes(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, getUserName(), false);
        SafeParcelWriter.writeString(r4, 2, getUserDisplayName(), false);
        SafeParcelWriter.writeByteArray(r4, 3, getUserId(), false);
        SafeParcelWriter.writeByteArray(r4, 4, getCredentialId(), false);
        SafeParcelWriter.writeBoolean(r4, 5, getIsDiscoverable());
        SafeParcelWriter.writeBoolean(r4, 6, getIsPaymentCredential());
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
