package com.google.android.ump;

import android.app.Activity;
import androidx.annotation.RecentlyNonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public interface ConsentInformation {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConsentStatus {
    }

    public interface OnConsentInfoUpdateFailureListener {
        void onConsentInfoUpdateFailure(@RecentlyNonNull FormError r1);
    }

    public interface OnConsentInfoUpdateSuccessListener {
        void onConsentInfoUpdateSuccess();
    }

    public static final enum PrivacyOptionsRequirementStatus extends Enum<PrivacyOptionsRequirementStatus> {

        @RecentlyNonNull
        public static final PrivacyOptionsRequirementStatus NOT_REQUIRED = null;

        @RecentlyNonNull
        public static final PrivacyOptionsRequirementStatus REQUIRED = null;

        @RecentlyNonNull
        public static final PrivacyOptionsRequirementStatus UNKNOWN = null;
        private static final /* synthetic */ PrivacyOptionsRequirementStatus[] zza = null;

        static {
            PrivacyOptionsRequirementStatus r0 = new PrivacyOptionsRequirementStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            UNKNOWN = r0;
            PrivacyOptionsRequirementStatus r1 = new PrivacyOptionsRequirementStatus("NOT_REQUIRED", 1);
            NOT_REQUIRED = r1;
            PrivacyOptionsRequirementStatus r3 = new PrivacyOptionsRequirementStatus("REQUIRED", 2);
            REQUIRED = r3;
            zza = new PrivacyOptionsRequirementStatus[]{r0, r1, r3};
        }

        private PrivacyOptionsRequirementStatus(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static PrivacyOptionsRequirementStatus valueOf(@RecentlyNonNull String r1) {
            return (PrivacyOptionsRequirementStatus) Enum.valueOf(PrivacyOptionsRequirementStatus.class, r1);
        }

        @RecentlyNonNull
        public static PrivacyOptionsRequirementStatus[] values() {
            return (PrivacyOptionsRequirementStatus[]) zza.clone();
        }
    }

    boolean canRequestAds();

    int getConsentStatus();

    @RecentlyNonNull
    PrivacyOptionsRequirementStatus getPrivacyOptionsRequirementStatus();

    boolean isConsentFormAvailable();

    void requestConsentInfoUpdate(@RecentlyNonNull Activity r1, @RecentlyNonNull ConsentRequestParameters r2, @RecentlyNonNull OnConsentInfoUpdateSuccessListener r3, @RecentlyNonNull OnConsentInfoUpdateFailureListener r4);

    void reset();
}
