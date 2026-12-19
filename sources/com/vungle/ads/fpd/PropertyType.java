package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum PropertyType extends Enum<PropertyType> {
    private static final /* synthetic */ PropertyType[] $VALUES = null;
    public static final PropertyType APARTMENT = null;
    public static final PropertyType CONDO = null;
    public static final PropertyType FARMHOUSE = null;
    public static final PropertyType MOBILE_HOME = null;
    public static final PropertyType MULTI_FAMILY_UNIT = null;
    public static final PropertyType OTHER = null;
    public static final PropertyType RANCH = null;
    public static final PropertyType SINGLE_FAMILY_HOME = null;
    public static final PropertyType STUDIO = null;
    public static final PropertyType TOWNHOUSE = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ PropertyType[] $values() {
        return new PropertyType[]{OTHER, SINGLE_FAMILY_HOME, MULTI_FAMILY_UNIT, CONDO, TOWNHOUSE, MOBILE_HOME, APARTMENT, STUDIO, FARMHOUSE, RANCH};
    }

    static {
        OTHER = new PropertyType("OTHER", 0, 0, "Other");
        SINGLE_FAMILY_HOME = new PropertyType("SINGLE_FAMILY_HOME", 1, 1, "Single Family Home");
        MULTI_FAMILY_UNIT = new PropertyType("MULTI_FAMILY_UNIT", 2, 2, "Multi-Family Unit");
        CONDO = new PropertyType("CONDO", 3, 3, "Condo");
        TOWNHOUSE = new PropertyType("TOWNHOUSE", 4, 4, "Townhouse");
        MOBILE_HOME = new PropertyType("MOBILE_HOME", 5, 5, "Mobile Home");
        APARTMENT = new PropertyType("APARTMENT", 6, 6, "Apartment");
        STUDIO = new PropertyType("STUDIO", 7, 7, "Studio");
        FARMHOUSE = new PropertyType("FARMHOUSE", 8, 8, "Farmhouse");
        RANCH = new PropertyType("RANCH", 9, 9, "Ranch");
        $VALUES = $values();
    }

    private PropertyType(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static PropertyType valueOf(String r1) {
        return (PropertyType) Enum.valueOf(PropertyType.class, r1);
    }

    public static PropertyType[] values() {
        return (PropertyType[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
