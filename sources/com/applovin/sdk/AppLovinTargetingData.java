package com.applovin.sdk;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinTargetingData {

    public static final enum AdContentRating extends Enum<AdContentRating> {
        public static final AdContentRating ALL_AUDIENCES = null;
        public static final AdContentRating EVERYONE_OVER_TWELVE = null;
        public static final AdContentRating MATURE_AUDIENCES = null;
        public static final AdContentRating NONE = null;
        private static final /* synthetic */ AdContentRating[] a = null;

        static {
            NONE = new AdContentRating("NONE", 0);
            ALL_AUDIENCES = new AdContentRating("ALL_AUDIENCES", 1);
            EVERYONE_OVER_TWELVE = new AdContentRating("EVERYONE_OVER_TWELVE", 2);
            MATURE_AUDIENCES = new AdContentRating("MATURE_AUDIENCES", 3);
            a = a();
        }

        private AdContentRating(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ AdContentRating[] a() {
            return new AdContentRating[]{NONE, ALL_AUDIENCES, EVERYONE_OVER_TWELVE, MATURE_AUDIENCES};
        }

        public static AdContentRating valueOf(String r1) {
            return (AdContentRating) Enum.valueOf(AdContentRating.class, r1);
        }

        public static AdContentRating[] values() {
            return (AdContentRating[]) a.clone();
        }
    }

    public interface Builder {
        AppLovinTargetingData build();

        @Nullable
        String getEmail();

        @Nullable
        Gender getGender();

        @Nullable
        List<String> getInterests();

        @Nullable
        List<String> getKeywords();

        @Nullable
        AdContentRating getMaximumAdContentRating();

        @Nullable
        String getPhoneNumber();

        @Nullable
        Integer getYearOfBirth();

        Builder setEmail(@Nullable String r1);

        Builder setGender(@Nullable Gender r1);

        Builder setInterests(@Nullable List<String> r1);

        Builder setKeywords(@Nullable List<String> r1);

        Builder setMaximumAdContentRating(@Nullable AdContentRating r1);

        Builder setPhoneNumber(@Nullable String r1);

        Builder setYearOfBirth(@Nullable Integer r1);
    }

    public static final enum Gender extends Enum<Gender> {
        public static final Gender FEMALE = null;
        public static final Gender MALE = null;
        public static final Gender OTHER = null;
        public static final Gender UNKNOWN = null;
        private static final /* synthetic */ Gender[] a = null;

        static {
            UNKNOWN = new Gender(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            FEMALE = new Gender("FEMALE", 1);
            MALE = new Gender("MALE", 2);
            OTHER = new Gender("OTHER", 3);
            a = a();
        }

        private Gender(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ Gender[] a() {
            return new Gender[]{UNKNOWN, FEMALE, MALE, OTHER};
        }

        public static Gender valueOf(String r1) {
            return (Gender) Enum.valueOf(Gender.class, r1);
        }

        public static Gender[] values() {
            return (Gender[]) a.clone();
        }
    }

    @Deprecated
    void clearAll();

    @Nullable
    String getEmail();

    @Nullable
    Gender getGender();

    @Nullable
    List<String> getInterests();

    @Nullable
    List<String> getKeywords();

    @Nullable
    AdContentRating getMaximumAdContentRating();

    @Nullable
    String getPhoneNumber();

    @Nullable
    Integer getYearOfBirth();

    @Deprecated
    void setEmail(@Nullable String r1);

    @Deprecated
    void setGender(@Nullable Gender r1);

    @Deprecated
    void setInterests(@Nullable List<String> r1);

    @Deprecated
    void setKeywords(@Nullable List<String> r1);

    @Deprecated
    void setMaximumAdContentRating(@Nullable AdContentRating r1);

    @Deprecated
    void setPhoneNumber(@Nullable String r1);

    @Deprecated
    void setYearOfBirth(@Nullable Integer r1);
}
