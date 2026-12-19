package com.vungle.ads.fpd;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum EducationLevel extends Enum<EducationLevel> {
    private static final /* synthetic */ EducationLevel[] $VALUES = null;
    public static final EducationLevel BACHELORS_DEGREE = null;
    public static final EducationLevel DOCTORATE = null;
    public static final EducationLevel HIGH_SCHOOL_GRADUATE = null;
    public static final EducationLevel MASTERS_DEGREE = null;
    public static final EducationLevel NO_SCHOOLING = null;
    public static final EducationLevel OTHER = null;
    public static final EducationLevel PROFESSIONAL_DEGREE = null;
    public static final EducationLevel SOME_COLLEGE = null;
    public static final EducationLevel SOME_HIGH_SCHOOL = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ EducationLevel[] $values() {
        return new EducationLevel[]{OTHER, NO_SCHOOLING, SOME_HIGH_SCHOOL, HIGH_SCHOOL_GRADUATE, SOME_COLLEGE, BACHELORS_DEGREE, MASTERS_DEGREE, PROFESSIONAL_DEGREE, DOCTORATE};
    }

    static {
        OTHER = new EducationLevel("OTHER", 0, 0, "Other");
        NO_SCHOOLING = new EducationLevel("NO_SCHOOLING", 1, 1, "No Schooling");
        SOME_HIGH_SCHOOL = new EducationLevel("SOME_HIGH_SCHOOL", 2, 2, "Some High School");
        HIGH_SCHOOL_GRADUATE = new EducationLevel("HIGH_SCHOOL_GRADUATE", 3, 3, "High School Graduate");
        SOME_COLLEGE = new EducationLevel("SOME_COLLEGE", 4, 4, "Some College");
        BACHELORS_DEGREE = new EducationLevel("BACHELORS_DEGREE", 5, 5, "Bachelor's Degree");
        MASTERS_DEGREE = new EducationLevel("MASTERS_DEGREE", 6, 6, "Master's Degree");
        PROFESSIONAL_DEGREE = new EducationLevel("PROFESSIONAL_DEGREE", 7, 7, "Professional Degree");
        DOCTORATE = new EducationLevel("DOCTORATE", 8, 8, "Doctorate");
        $VALUES = $values();
    }

    private EducationLevel(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static EducationLevel valueOf(String r1) {
        return (EducationLevel) Enum.valueOf(EducationLevel.class, r1);
    }

    public static EducationLevel[] values() {
        return (EducationLevel[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
