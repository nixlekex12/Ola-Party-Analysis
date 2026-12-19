package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticatorAnnotatedDataCreator")
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = null;
    private static final HashMap zzc = null;

    @SafeParcelable.Indicator
    final Set zza;

    @SafeParcelable.VersionField(id = 1)
    final int zzb;

    @SafeParcelable.Field(getter = "getInfo", id = 2)
    private zzw zzd;

    @SafeParcelable.Field(getter = "getSignature", id = 3)
    private String zze;

    @SafeParcelable.Field(getter = "getPackageName", id = 4)
    private String zzf;

    @SafeParcelable.Field(getter = "getId", id = 5)
    private String zzg;

    static {
        CREATOR = new zzv();
        HashMap r0 = new HashMap();
        zzc = r0;
        r0.put("authenticatorInfo", FastJsonResponse.Field.forConcreteType("authenticatorInfo", 2, zzw.class));
        r0.put("signature", FastJsonResponse.Field.forString("signature", 3));
        r0.put("package", FastJsonResponse.Field.forString("package", 4));
    }

    public zzu() {
        this.zza = new HashSet(3);
        this.zzb = 1;
    }

    @SafeParcelable.Constructor
    zzu(@SafeParcelable.Indicator Set r1, @SafeParcelable.Param(id = 1) int r2, @SafeParcelable.Param(id = 2) zzw r3, @SafeParcelable.Param(id = 3) String r4, @SafeParcelable.Param(id = 4) String r5, @SafeParcelable.Param(id = 5) String r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeInternal(FastJsonResponse.Field r3, String r4, FastJsonResponse r5) {
        int r6 = r3.getSafeParcelableFieldId();
        if (r6 != 2) goto L7;
        this.zzd = (zzw) r5;
        this.zza.add(Integer.valueOf(r6));
        return;
    L7:
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(r6), r5.getClass().getCanonicalName()}));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final /* synthetic */ Map getFieldMappings() {
        return zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final Object getFieldValue(FastJsonResponse.Field r4) {
        int r0 = r4.getSafeParcelableFieldId();
        if (r0 == 1) goto L19;
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L15;
        if (r0 != 4) goto L13;
        return this.zzf;
    L13:
        throw new IllegalStateException("Unknown SafeParcelable id=" + r4.getSafeParcelableFieldId());
    L15:
        return this.zze;
    L17:
        return this.zzd;
    L19:
        return Integer.valueOf(this.zzb);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final boolean isFieldSet(FastJsonResponse.Field r2) {
        return this.zza.contains(Integer.valueOf(r2.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    protected final void setStringInternal(FastJsonResponse.Field r2, String r3, String r4) {
        int r5 = r2.getSafeParcelableFieldId();
        if (r5 != 3) goto L5;
        this.zze = r4;
    L10:
        this.zza.add(Integer.valueOf(r5));
        return;
    L5:
        if (r5 != 4) goto L8;
        this.zzf = r4;
        goto L10
    L8:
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
        SafeParcelWriter.writeParcelable(r6, 2, this.zzd, r7, true);
    L9:
        if (r1.contains(3) == false) goto L12;
        SafeParcelWriter.writeString(r6, 3, this.zze, true);
    L12:
        if (r1.contains(4) == false) goto L15;
        SafeParcelWriter.writeString(r6, 4, this.zzf, true);
    L15:
        if (r1.contains(5) == false) goto L17;
        SafeParcelWriter.writeString(r6, 5, this.zzg, true);
    L17:
        SafeParcelWriter.finishObjectHeader(r6, r0);
    }
}
