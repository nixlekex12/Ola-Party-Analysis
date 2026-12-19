package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum OwnershipStatus extends Enum<OwnershipStatus> {
    private static final /* synthetic */ OwnershipStatus[] $VALUES = null;
    public static final OwnershipStatus CO_OP = null;
    public static final OwnershipStatus FREEHOLD = null;
    public static final OwnershipStatus LEASED = null;
    public static final OwnershipStatus MANAGED = null;
    public static final OwnershipStatus OTHER = null;
    public static final OwnershipStatus OWNER_OCCUPIED = null;
    public static final OwnershipStatus RENTER_OCCUPIED = null;
    public static final OwnershipStatus SHARED = null;
    public static final OwnershipStatus STATE_OWNED = null;
    public static final OwnershipStatus VACATION_HOME = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ OwnershipStatus[] $values() {
        return new OwnershipStatus[]{OTHER, OWNER_OCCUPIED, RENTER_OCCUPIED, LEASED, SHARED, FREEHOLD, CO_OP, STATE_OWNED, MANAGED, VACATION_HOME};
    }

    static {
        OTHER = new OwnershipStatus("OTHER", 0, 0, "Other");
        OWNER_OCCUPIED = new OwnershipStatus("OWNER_OCCUPIED", 1, 1, "Owner Occupied");
        RENTER_OCCUPIED = new OwnershipStatus("RENTER_OCCUPIED", 2, 2, "Renter Occupied");
        LEASED = new OwnershipStatus("LEASED", 3, 3, "Leased");
        SHARED = new OwnershipStatus("SHARED", 4, 4, "Shared");
        FREEHOLD = new OwnershipStatus("FREEHOLD", 5, 5, "Freehold");
        CO_OP = new OwnershipStatus("CO_OP", 6, 6, "Co-op");
        STATE_OWNED = new OwnershipStatus("STATE_OWNED", 7, 7, "State Owned");
        MANAGED = new OwnershipStatus("MANAGED", 8, 8, "Managed");
        VACATION_HOME = new OwnershipStatus("VACATION_HOME", 9, 9, "Vacation Home");
        $VALUES = $values();
    }

    private OwnershipStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static OwnershipStatus valueOf(String r1) {
        return (OwnershipStatus) Enum.valueOf(OwnershipStatus.class, r1);
    }

    public static OwnershipStatus[] values() {
        return (OwnershipStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
