package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GeofencingRequestCreator")
@SafeParcelable.Reserved({1000})
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = null;

    @SafeParcelable.Field(getter = "getParcelableGeofences", id = 1)
    private final List zza;

    @InitialTrigger
    @SafeParcelable.Field(getter = "getInitialTrigger", id = 2)
    private final int zzb;

    @SafeParcelable.Field(defaultValue = "", getter = "getTag", id = 3)
    private final String zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getContextAttributionTag", id = 4)
    private final String zzd;

    public static final class Builder {
        private final List zza;

        @InitialTrigger
        private int zzb;
        private String zzc;

        public Builder() {
            this.zza = new ArrayList();
            this.zzb = 5;
            this.zzc = "";
        }

        @NonNull
        public Builder addGeofence(@NonNull Geofence r3) {
            Preconditions.checkNotNull(r3, "geofence can't be null.");
            Preconditions.checkArgument(r3 instanceof com.google.android.gms.internal.location.zzbj, "Geofence must be created using Geofence.Builder.");
            this.zza.add((com.google.android.gms.internal.location.zzbj) r3);
            return this;
        }

        @NonNull
        public Builder addGeofences(@NonNull List<Geofence> r2) {
            if (r2 != null) goto L4;
        L12:
            return this;
        L4:
            if (r2.isEmpty() == true) goto L12;
            Iterator<Geofence> r3 = r2.iterator();
        L8:
            if (r3.hasNext() == false) goto L12;
            Geofence r0 = r3.next();
            if (r0 == null) goto L8;
            addGeofence(r0);
            goto L8
        }

        @NonNull
        public GeofencingRequest build() {
            Preconditions.checkArgument(!this.zza.isEmpty(), "No geofence has been added to this request.");
            return new GeofencingRequest(this.zza, this.zzb, this.zzc, null);
        }

        @NonNull
        public Builder setInitialTrigger(@InitialTrigger int r1) {
            this.zzb = r1 & 7;
            return this;
        }
    }

    public @interface InitialTrigger {
    }

    static {
        CREATOR = new zzbb();
    }

    @SafeParcelable.Constructor
    GeofencingRequest(@SafeParcelable.Param(id = 1) List r1, @SafeParcelable.Param(id = 2) @InitialTrigger int r2, @SafeParcelable.Param(id = 3) String r3, @Nullable @SafeParcelable.Param(id = 4) String r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @NonNull
    public List<Geofence> getGeofences() {
        ArrayList r0 = new ArrayList();
        r0.addAll(this.zza);
        return r0;
    }

    @InitialTrigger
    public int getInitialTrigger() {
        return this.zzb;
    }

    @NonNull
    public String toString() {
        return "GeofencingRequest[geofences=" + this.zza + ", initialTrigger=" + this.zzb + ", tag=" + this.zzc + ", attributionTag=" + this.zzd + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 1, this.zza, false);
        SafeParcelWriter.writeInt(r4, 2, getInitialTrigger());
        SafeParcelWriter.writeString(r4, 3, this.zzc, false);
        SafeParcelWriter.writeString(r4, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    @NonNull
    public final GeofencingRequest zza(@Nullable String r5) {
        return new GeofencingRequest(this.zza, this.zzb, this.zzc, r5);
    }
}
