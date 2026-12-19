package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.b;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticatorTransferInfoCreator")
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = null;
    private static final HashMap zzc = null;

    @SafeParcelable.Indicator
    final Set zza;

    @SafeParcelable.VersionField(id = 1)
    final int zzb;

    @SafeParcelable.Field(getter = "getAccountType", id = 2)
    private String zzd;

    @SafeParcelable.Field(getter = "getStatus", id = 3)
    private int zze;

    @SafeParcelable.Field(getter = "getTransferBytes", id = 4)
    private byte[] zzf;

    @SafeParcelable.Field(getter = "getPendingIntent", id = 5)
    private PendingIntent zzg;

    @SafeParcelable.Field(getter = "getDeviceMetaData", id = 6)
    private DeviceMetaData zzh;

    static {
        CREATOR = new zzx();
        HashMap r0 = new HashMap();
        zzc = r0;
        r0.put("accountType", FastJsonResponse.Field.forString("accountType", 2));
        r0.put("status", FastJsonResponse.Field.forInteger("status", 3));
        r0.put("transferBytes", FastJsonResponse.Field.forBase64("transferBytes", 4));
    }

    public zzw() {
        this.zza = new b(3);
        this.zzb = 1;
    }

    @SafeParcelable.Constructor
    zzw(@SafeParcelable.Indicator Set r1, @SafeParcelable.Param(id = 1) int r2, @SafeParcelable.Param(id = 2) String r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) byte[] r5, @SafeParcelable.Param(id = 5) PendingIntent r6, @SafeParcelable.Param(id = 6) DeviceMetaData r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map getFieldMappings() {
        return zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object getFieldValue(FastJsonResponse.Field r4) {
        int r0 = r4.getSafeParcelableFieldId();
        if (r0 != 1) goto L5;
        int r5 = this.zzb;
    L16:
        return Integer.valueOf(r5);
    L5:
        if (r0 == 2) goto L18;
        if (r0 != 3) goto L9;
        r5 = this.zze;
        goto L16
    L9:
        if (r0 != 4) goto L13;
        return this.zzf;
    L13:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r4.getSafeParcelableFieldId());
    L18:
        return this.zzd;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean isFieldSet(FastJsonResponse.Field r2) {
        return this.zza.contains(Integer.valueOf(r2.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setDecodedBytesInternal(FastJsonResponse.Field r2, String r3, byte[] r4) {
        int r5 = r2.getSafeParcelableFieldId();
        if (r5 != 4) goto L7;
        this.zzf = r4;
        this.zza.add(Integer.valueOf(r5));
        return;
    L7:
        throw new IllegalArgumentException("Field with id=" + r5 + " is not known to be an byte array.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setIntegerInternal(FastJsonResponse.Field r2, String r3, int r4) {
        int r5 = r2.getSafeParcelableFieldId();
        if (r5 != 3) goto L7;
        this.zze = r4;
        this.zza.add(Integer.valueOf(r5));
        return;
    L7:
        throw new IllegalArgumentException("Field with id=" + r5 + " is not known to be an int.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(FastJsonResponse.Field r2, String r3, String r4) {
        int r5 = r2.getSafeParcelableFieldId();
        if (r5 != 2) goto L7;
        this.zzd = r4;
        this.zza.add(Integer.valueOf(r5));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(r5)}));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        Set r1 = this.zza;
        if (r1.contains(1) == false) goto L6;
        SafeParcelWriter.writeInt(r6, 1, this.zzb);
    L6:
        if (r1.contains(2) == false) goto L9;
        SafeParcelWriter.writeString(r6, 2, this.zzd, true);
    L9:
        if (r1.contains(3) == false) goto L12;
        SafeParcelWriter.writeInt(r6, 3, this.zze);
    L12:
        if (r1.contains(4) == false) goto L15;
        SafeParcelWriter.writeByteArray(r6, 4, this.zzf, true);
    L15:
        if (r1.contains(5) == false) goto L18;
        SafeParcelWriter.writeParcelable(r6, 5, this.zzg, r7, true);
    L18:
        if (r1.contains(6) == false) goto L20;
        SafeParcelWriter.writeParcelable(r6, 6, this.zzh, r7, true);
    L20:
        SafeParcelWriter.finishObjectHeader(r6, r0);
    }
}
