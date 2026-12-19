package com.vungle.ads.fpd;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum Gender extends Enum<Gender> {
    private static final /* synthetic */ Gender[] $VALUES = null;
    public static final Gender FEMALE = null;
    public static final Gender MALE = null;
    public static final Gender UNKNOWN = null;

    @NotNull
    private final String description;
    private final int id;

    private static final /* synthetic */ Gender[] $values() {
        return new Gender[]{UNKNOWN, MALE, FEMALE};
    }

    static {
        UNKNOWN = new Gender(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0, "unknown");
        MALE = new Gender("MALE", 1, 1, "male");
        FEMALE = new Gender("FEMALE", 2, 2, "female");
        $VALUES = $values();
    }

    private Gender(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.id = r3;
        this.description = r4;
    }

    public static Gender valueOf(String r1) {
        return (Gender) Enum.valueOf(Gender.class, r1);
    }

    public static Gender[] values() {
        return (Gender[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }
}
