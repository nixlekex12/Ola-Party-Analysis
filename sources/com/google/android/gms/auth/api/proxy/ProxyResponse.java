package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class(creator = "ProxyResponseCreator")
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(id = 5)
    public final byte[] body;

    @SafeParcelable.Field(id = 1)
    public final int googlePlayServicesStatusCode;

    @NonNull
    @SafeParcelable.Field(id = 2)
    public final PendingIntent recoveryAction;

    @SafeParcelable.Field(id = 3)
    public final int statusCode;

    @SafeParcelable.VersionField(id = 1000)
    final int zza;

    @SafeParcelable.Field(id = 4)
    final Bundle zzb;

    static {
        CREATOR = new zzb();
    }

    @SafeParcelable.Constructor
    ProxyResponse(@SafeParcelable.Param(id = 1000) int r1, @SafeParcelable.Param(id = 1) int r2, @SafeParcelable.Param(id = 2) PendingIntent r3, @SafeParcelable.Param(id = 3) int r4, @SafeParcelable.Param(id = 4) Bundle r5, @SafeParcelable.Param(id = 5) byte[] r6) {
        this.zza = r1;
        this.googlePlayServicesStatusCode = r2;
        this.statusCode = r4;
        this.zzb = r5;
        this.body = r6;
        this.recoveryAction = r3;
    }

    public ProxyResponse(int r8, @NonNull PendingIntent r9, int r10, @NonNull Bundle r11, @NonNull byte[] r12) {
        this(1, r8, r9, r10, r11, r12);
    }

    public ProxyResponse(int r8, @NonNull Map<String, String> r9, @NonNull byte[] r10) {
        this(1, 0, null, r8, zza(r9), r10);
    }

    @NonNull
    public static ProxyResponse createErrorProxyResponse(int r8, @NonNull PendingIntent r9, int r10, @NonNull Map<String, String> r11, @NonNull byte[] r12) {
        return new ProxyResponse(1, r8, r9, r10, zza(r11), r12);
    }

    private static Bundle zza(Map r3) {
        Bundle r0 = new Bundle();
        if (r3 != null) goto L5;
        return r0;
    L5:
        Iterator r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r1 = (Map.Entry) r4.next();
        r0.putString((String) r1.getKey(), (String) r1.getValue());
        goto L7
    L9:
        return r0;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        if (this.zzb == null) goto L5;
        HashMap r0 = new HashMap();
        Iterator<String> r1 = this.zzb.keySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        r0.put(r2, this.zzb.getString(r2));
        goto L8
    L10:
        return r0;
    L5:
        return Collections.emptyMap();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.googlePlayServicesStatusCode);
        SafeParcelWriter.writeParcelable(r5, 2, this.recoveryAction, r6, false);
        SafeParcelWriter.writeInt(r5, 3, this.statusCode);
        SafeParcelWriter.writeBundle(r5, 4, this.zzb, false);
        SafeParcelWriter.writeByteArray(r5, 5, this.body, false);
        SafeParcelWriter.writeInt(r5, 1000, this.zza);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
