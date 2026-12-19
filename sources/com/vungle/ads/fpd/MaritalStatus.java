package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum MaritalStatus extends Enum<MaritalStatus> {
    private static final /* synthetic */ MaritalStatus[] $VALUES = null;
    public static final MaritalStatus ANNULLED = null;
    public static final MaritalStatus COHABITING = null;
    public static final MaritalStatus COMMON_LAW = null;
    public static final MaritalStatus DIVORCED = null;
    public static final MaritalStatus ENGAGED = null;
    public static final MaritalStatus MARRIED = null;
    public static final MaritalStatus PARTNERED = null;
    public static final MaritalStatus SEPARATED = null;
    public static final MaritalStatus SINGLE = null;
    public static final MaritalStatus WIDOWED = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ MaritalStatus[] $values() {
        return new MaritalStatus[]{SINGLE, MARRIED, DIVORCED, WIDOWED, SEPARATED, PARTNERED, ENGAGED, COHABITING, ANNULLED, COMMON_LAW};
    }

    static {
        SINGLE = new MaritalStatus("SINGLE", 0, 0, "Single");
        MARRIED = new MaritalStatus("MARRIED", 1, 1, "Married");
        DIVORCED = new MaritalStatus("DIVORCED", 2, 2, "Divorced");
        WIDOWED = new MaritalStatus("WIDOWED", 3, 3, "Widowed");
        SEPARATED = new MaritalStatus("SEPARATED", 4, 4, "Separated");
        PARTNERED = new MaritalStatus("PARTNERED", 5, 5, "Partnered");
        ENGAGED = new MaritalStatus("ENGAGED", 6, 6, "Engaged");
        COHABITING = new MaritalStatus("COHABITING", 7, 7, "Co-habiting");
        ANNULLED = new MaritalStatus("ANNULLED", 8, 8, "Annulled");
        COMMON_LAW = new MaritalStatus("COMMON_LAW", 9, 9, "Common Law");
        $VALUES = $values();
    }

    private MaritalStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static MaritalStatus valueOf(String r1) {
        return (MaritalStatus) Enum.valueOf(MaritalStatus.class, r1);
    }

    public static MaritalStatus[] values() {
        return (MaritalStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
