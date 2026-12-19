package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeofencingEvent {
    private final int zza;

    @Geofence.GeofenceTransition
    private final int zzb;

    @Nullable
    private final List zzc;

    @Nullable
    private final Location zzd;

    private GeofencingEvent(int r1, @Geofence.GeofenceTransition int r2, @Nullable List r3, @Nullable Location r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Nullable
    public static GeofencingEvent fromIntent(@NonNull Intent r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        int r1 = r12.getIntExtra("gms_error_code", -1);
        int r3 = r12.getIntExtra("com.google.android.location.intent.extra.transition", -1);
        if (r3 != (-1)) goto L9;
    L7:
        r3 = -1;
    L14:
        ArrayList r4 = (ArrayList) r12.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
        if (r4 != null) goto L17;
        ArrayList r5 = null;
    L20:
        Location r13 = (Location) r12.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
        if (r5 != null) goto L25;
        if (r1 != (-1)) goto L25;
        return null;
    L25:
        return new GeofencingEvent(r1, r3, r5, r13);
    L17:
        r5 = new ArrayList(r4.size());
        int r6 = r4.size();
        int r8 = 0;
    L18:
        if (r8 >= r6) goto L20;
        byte[] r9 = (byte[]) r4.get(r8);
        Parcel r10 = Parcel.obtain();
        r10.unmarshall(r9, 0, r9.length);
        r10.setDataPosition(0);
        com.google.android.gms.internal.location.zzbj r11 = com.google.android.gms.internal.location.zzbj.CREATOR.createFromParcel(r10);
        r10.recycle();
        r5.add(r11);
        r8 = r8 + 1;
        goto L18
    L9:
        if (r3 == 1) goto L14;
        if (r3 == 2) goto L14;
        if (r3 != 4) goto L7;
        r3 = 4;
        goto L14
    }

    public int getErrorCode() {
        return this.zza;
    }

    @Geofence.GeofenceTransition
    public int getGeofenceTransition() {
        return this.zzb;
    }

    @Nullable
    public List<Geofence> getTriggeringGeofences() {
        return this.zzc;
    }

    @Nullable
    public Location getTriggeringLocation() {
        return this.zzd;
    }

    public boolean hasError() {
        if (this.zza == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
