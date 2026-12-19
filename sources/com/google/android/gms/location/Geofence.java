package com.google.android.gms.location;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes3.dex */
public interface Geofence {

    public static final class Builder {
        private String zza;

        @TransitionTypes
        private int zzb;
        private long zzc;
        private short zzd;
        private double zze;
        private double zzf;
        private float zzg;
        private int zzh;
        private int zzi;

        public Builder() {
            this.zzc = Long.MIN_VALUE;
            this.zzd = -1;
            this.zzi = -1;
        }

        @NonNull
        public Geofence build() {
            if (this.zza == null) goto L30;
            int r0 = this.zzb;
            if (r0 == 0) goto L28;
            if ((r0 & 4) == 0) goto L14;
            if (this.zzi >= 0) goto L14;
            throw new IllegalArgumentException("Non-negative loitering delay needs to be set when transition types include GEOFENCE_TRANSITION_DWELL.");
        L14:
            if (this.zzc == Long.MIN_VALUE) goto L26;
            if (this.zzd == (-1)) goto L24;
            if (this.zzh < 0) goto L22;
            return new com.google.android.gms.internal.location.zzbj(this.zza, this.zzb, 1, this.zze, this.zzf, this.zzg, this.zzc, this.zzh, this.zzi);
        L22:
            throw new IllegalArgumentException("Notification responsiveness should be nonnegative.");
        L24:
            throw new IllegalArgumentException("Geofence region not set.");
        L26:
            throw new IllegalArgumentException("Expiration not set.");
        L28:
            throw new IllegalArgumentException("Transitions types not set.");
        L30:
            throw new IllegalArgumentException("Request ID not set.");
        }

        @NonNull
        public Builder setCircularRegion(@FloatRange double r6, @FloatRange double r8, @FloatRange float r10) {
            boolean r1 = false;
            if (r6 >= (-90.0d)) goto L5;
        L7:
            boolean r2 = false;
        L8:
            StringBuilder r3 = new StringBuilder(42);
            r3.append("Invalid latitude: ");
            r3.append(r6);
            Preconditions.checkArgument(r2, r3.toString());
            if (r8 >= (-180.0d)) goto L11;
        L13:
            boolean r4 = false;
        L14:
            StringBuilder r5 = new StringBuilder(43);
            r5.append("Invalid longitude: ");
            r5.append(r8);
            Preconditions.checkArgument(r4, r5.toString());
            if (r10 <= 0.0f) goto L17;
            r1 = true;
        L17:
            StringBuilder r7 = new StringBuilder(31);
            r7.append("Invalid radius: ");
            r7.append(r10);
            Preconditions.checkArgument(r1, r7.toString());
            this.zzd = 1;
            this.zze = r6;
            this.zzf = r8;
            this.zzg = r10;
            return this;
        L11:
            if (r8 > 180.0d) goto L13;
            r4 = true;
            goto L14
        L5:
            if (r6 > 90.0d) goto L7;
            r2 = true;
            goto L8
        }

        @NonNull
        public Builder setExpirationDuration(long r4) {
            if (r4 >= 0) goto L5;
            this.zzc = -1;
        L6:
            return this;
        L5:
            this.zzc = DefaultClock.getInstance().elapsedRealtime() + r4;
            goto L6
        }

        @NonNull
        public Builder setLoiteringDelay(int r1) {
            this.zzi = r1;
            return this;
        }

        @NonNull
        public Builder setNotificationResponsiveness(@IntRange int r1) {
            this.zzh = r1;
            return this;
        }

        @NonNull
        public Builder setRequestId(@NonNull String r2) {
            this.zza = (String) Preconditions.checkNotNull(r2, "Request ID can't be set to null");
            return this;
        }

        @NonNull
        public Builder setTransitionTypes(@TransitionTypes int r1) {
            this.zzb = r1;
            return this;
        }
    }

    public @interface GeofenceTransition {
    }

    public @interface TransitionTypes {
    }

    long getExpirationTime();

    double getLatitude();

    int getLoiteringDelay();

    double getLongitude();

    int getNotificationResponsiveness();

    float getRadius();

    @NonNull
    String getRequestId();

    @TransitionTypes
    int getTransitionTypes();
}
