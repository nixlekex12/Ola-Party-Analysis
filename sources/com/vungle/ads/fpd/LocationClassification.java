package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum LocationClassification extends Enum<LocationClassification> {
    private static final /* synthetic */ LocationClassification[] $VALUES = null;
    public static final LocationClassification CITY_CENTER = null;
    public static final LocationClassification INDUSTRIAL_AREA = null;
    public static final LocationClassification OTHER = null;
    public static final LocationClassification OUTSKIRTS = null;
    public static final LocationClassification RESIDENTIAL_AREA = null;
    public static final LocationClassification RURAL = null;
    public static final LocationClassification SUBURBAN = null;
    public static final LocationClassification TOWN = null;
    public static final LocationClassification URBAN = null;
    public static final LocationClassification VILLAGE = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ LocationClassification[] $values() {
        return new LocationClassification[]{OTHER, URBAN, SUBURBAN, RURAL, TOWN, CITY_CENTER, RESIDENTIAL_AREA, OUTSKIRTS, INDUSTRIAL_AREA, VILLAGE};
    }

    static {
        OTHER = new LocationClassification("OTHER", 0, 0, "Other");
        URBAN = new LocationClassification("URBAN", 1, 1, "Urban");
        SUBURBAN = new LocationClassification("SUBURBAN", 2, 2, "Suburban");
        RURAL = new LocationClassification("RURAL", 3, 3, "Rural");
        TOWN = new LocationClassification("TOWN", 4, 4, "Town");
        CITY_CENTER = new LocationClassification("CITY_CENTER", 5, 5, "City Center");
        RESIDENTIAL_AREA = new LocationClassification("RESIDENTIAL_AREA", 6, 6, "Residential Area");
        OUTSKIRTS = new LocationClassification("OUTSKIRTS", 7, 7, "Outskirts");
        INDUSTRIAL_AREA = new LocationClassification("INDUSTRIAL_AREA", 8, 8, "Industrial Area");
        VILLAGE = new LocationClassification("VILLAGE", 9, 9, "Village");
        $VALUES = $values();
    }

    private LocationClassification(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static LocationClassification valueOf(String r1) {
        return (LocationClassification) Enum.valueOf(LocationClassification.class, r1);
    }

    public static LocationClassification[] values() {
        return (LocationClassification[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
