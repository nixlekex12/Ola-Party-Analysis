package com.google.android.libraries.places.internal;

import android.location.Location;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfu {
    private static final zzjt zza = null;

    static {
        zzjs r0 = new zzjs();
        r0.zza(zzda.zza, "NONE");
        r0.zza(zzda.zzb, "WPA_PSK");
        r0.zza(zzda.zzc, "WPA_EAP");
        r0.zza(zzda.zzd, "SECURED_NONE");
        zza = r0.zzb();
    }

    @Nullable
    public static String zza(@Nullable Location r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return zzf(r4.getLatitude(), r4.getLongitude());
    }

    @Nullable
    public static String zzb(@Nullable LatLng r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return zzf(r4.latitude, r4.longitude);
    }

    @Nullable
    public static String zzc(@Nullable LocationBias r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        if ((r1 instanceof RectangularBounds) == false) goto L10;
        return zzg((RectangularBounds) r1);
    L10:
        throw new AssertionError("Unknown LocationBias type.");
    }

    @Nullable
    public static String zzd(@Nullable LocationRestriction r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        if ((r1 instanceof RectangularBounds) == false) goto L10;
        return zzg((RectangularBounds) r1);
    L10:
        throw new AssertionError("Unknown LocationRestriction type.");
    }

    public static String zze(zzjq r7, int r8) {
        StringBuilder r9 = new StringBuilder();
        int r0 = r7.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        zzdb r2 = (zzdb) r7.get(r1);
        int r3 = r9.length();
        zzjs r4 = new zzjs();
        r4.zza("mac", r2.zzd());
        r4.zza("strength_dbm", Integer.valueOf(r2.zzb()));
        r4.zza("wifi_auth_type", zza.get(r2.zzc()));
        r4.zza("is_connected", Boolean.valueOf(r2.zze()));
        r4.zza("frequency_mhz", Integer.valueOf(r2.zza()));
        zzjt r5 = r4.zzb();
        zzit r6 = zzit.zzb(",");
        Iterator<E> r10 = r5.zze().iterator();
        StringBuilder r11 = new StringBuilder();
        zzir.zza(r11, r10, r6, ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: IOException -> L14
        String r12 = r11.toString();
        int r13 = r9.length();
        if (r3 <= 0) goto L9;
        String r14 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
    L10:
        String r15 = r14.concat(r12);
        if ((r13 + r15.length()) > 4000) goto L18;
        r9.append(r15);
        r1 = r1 + 1;
        goto L3
    L9:
        r14 = "";
    L14:
        e = move-exception;
        throw new AssertionError(e);
    L18:
        return r9.toString();
    }

    private static String zzf(double r2, double r4) {
        return String.format(Locale.US, "%.15f,%.15f", new Object[]{Double.valueOf(r2), Double.valueOf(r4)});
    }

    private static String zzg(RectangularBounds r9) {
        LatLng r0 = r9.getSouthwest();
        double r1 = r0.latitude;
        double r3 = r0.longitude;
        LatLng r10 = r9.getNortheast();
        double r5 = r10.latitude;
        double r7 = r10.longitude;
        return String.format(Locale.US, "rectangle:%.15f,%.15f|%.15f,%.15f", new Object[]{Double.valueOf(r1), Double.valueOf(r3), Double.valueOf(r5), Double.valueOf(r7)});
    }
}
