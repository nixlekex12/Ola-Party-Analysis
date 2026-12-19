package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum AdExperienceType extends Enum<AdExperienceType> {
    private static final /* synthetic */ AdExperienceType[] $VALUES = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_INTERSTITIAL = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_REWARDED = null;
    public static final AdExperienceType AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL = null;
    private String adExperienceType;

    static {
        AdExperienceType r0 = new AdExperienceType("AD_EXPERIENCE_TYPE_REWARDED", 0, "ad_experience_config_rewarded");
        AD_EXPERIENCE_TYPE_REWARDED = r0;
        AdExperienceType r1 = new AdExperienceType("AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL", 1, "ad_experience_config_rewarded_interstitial");
        AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL = r1;
        AdExperienceType r3 = new AdExperienceType("AD_EXPERIENCE_TYPE_INTERSTITIAL", 2, "ad_experience_config_interstitial");
        AD_EXPERIENCE_TYPE_INTERSTITIAL = r3;
        $VALUES = new AdExperienceType[]{r0, r1, r3};
    }

    private AdExperienceType(String r1, int r2, String r3) {
        super(r1, r2);
        this.adExperienceType = r3;
    }

    public static AdExperienceType valueOf(String r1) {
        return (AdExperienceType) Enum.valueOf(AdExperienceType.class, r1);
    }

    public static AdExperienceType[] values() {
        return (AdExperienceType[]) $VALUES.clone();
    }

    public String getAdExperienceType() {
        return this.adExperienceType;
    }
}
