package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum EmploymentStatus extends Enum<EmploymentStatus> {
    private static final /* synthetic */ EmploymentStatus[] $VALUES = null;
    public static final EmploymentStatus CASUAL = null;
    public static final EmploymentStatus EMPLOYED = null;
    public static final EmploymentStatus FREELANCER = null;
    public static final EmploymentStatus INTERN = null;
    public static final EmploymentStatus OTHER = null;
    public static final EmploymentStatus RETIRED = null;
    public static final EmploymentStatus SELF_EMPLOYED = null;
    public static final EmploymentStatus STUDENT = null;
    public static final EmploymentStatus TEMPORARY = null;
    public static final EmploymentStatus UNEMPLOYED = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ EmploymentStatus[] $values() {
        return new EmploymentStatus[]{OTHER, EMPLOYED, UNEMPLOYED, SELF_EMPLOYED, RETIRED, STUDENT, INTERN, TEMPORARY, FREELANCER, CASUAL};
    }

    static {
        OTHER = new EmploymentStatus("OTHER", 0, 0, "Other");
        EMPLOYED = new EmploymentStatus("EMPLOYED", 1, 1, "Employed");
        UNEMPLOYED = new EmploymentStatus("UNEMPLOYED", 2, 2, "Unemployed");
        SELF_EMPLOYED = new EmploymentStatus("SELF_EMPLOYED", 3, 3, "Self-Employed");
        RETIRED = new EmploymentStatus("RETIRED", 4, 4, "Retired");
        STUDENT = new EmploymentStatus("STUDENT", 5, 5, "Student");
        INTERN = new EmploymentStatus("INTERN", 6, 6, "Intern");
        TEMPORARY = new EmploymentStatus("TEMPORARY", 7, 7, "Temporary");
        FREELANCER = new EmploymentStatus("FREELANCER", 8, 8, "Freelancer");
        CASUAL = new EmploymentStatus("CASUAL", 9, 9, "Casual");
        $VALUES = $values();
    }

    private EmploymentStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static EmploymentStatus valueOf(String r1) {
        return (EmploymentStatus) Enum.valueOf(EmploymentStatus.class, r1);
    }

    public static EmploymentStatus[] values() {
        return (EmploymentStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
