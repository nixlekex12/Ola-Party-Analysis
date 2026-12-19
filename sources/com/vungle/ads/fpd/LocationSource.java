package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum LocationSource extends Enum<LocationSource> {
    private static final /* synthetic */ LocationSource[] $VALUES = null;
    public static final LocationSource BEACON = null;
    public static final LocationSource GEOFENCING = null;
    public static final LocationSource GPS = null;
    public static final LocationSource IP_ADDRESS = null;
    public static final LocationSource MOBILE_NETWORK = null;
    public static final LocationSource OTHER = null;
    public static final LocationSource RFID = null;
    public static final LocationSource SENSOR = null;
    public static final LocationSource USER_INPUT = null;
    public static final LocationSource WIFI = null;
    private final int id;

    @NotNull
    private final String method;

    private static final /* synthetic */ LocationSource[] $values() {
        return new LocationSource[]{OTHER, GPS, IP_ADDRESS, USER_INPUT, MOBILE_NETWORK, WIFI, BEACON, RFID, GEOFENCING, SENSOR};
    }

    static {
        OTHER = new LocationSource("OTHER", 0, 0, "Other");
        GPS = new LocationSource("GPS", 1, 1, "GPS");
        IP_ADDRESS = new LocationSource("IP_ADDRESS", 2, 2, "IP address");
        USER_INPUT = new LocationSource("USER_INPUT", 3, 3, "User input");
        MOBILE_NETWORK = new LocationSource("MOBILE_NETWORK", 4, 4, "Mobile network");
        WIFI = new LocationSource("WIFI", 5, 5, "Wi-Fi");
        BEACON = new LocationSource("BEACON", 6, 6, "Beacon");
        RFID = new LocationSource("RFID", 7, 7, "RFID");
        GEOFENCING = new LocationSource("GEOFENCING", 8, 8, "Geofencing");
        SENSOR = new LocationSource("SENSOR", 9, 9, "Sensor");
        $VALUES = $values();
    }

    private LocationSource(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.method = r4;
    }

    public static LocationSource valueOf(String r1) {
        return (LocationSource) Enum.valueOf(LocationSource.class, r1);
    }

    public static LocationSource[] values() {
        return (LocationSource[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }
}
