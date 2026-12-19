package com.applovin.sdk;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinSdkConfiguration {

    @Deprecated
    public static final enum ConsentDialogState extends Enum<ConsentDialogState> {
        public static final ConsentDialogState APPLIES = null;
        public static final ConsentDialogState DOES_NOT_APPLY = null;
        public static final ConsentDialogState UNKNOWN = null;
        private static final /* synthetic */ ConsentDialogState[] a = null;

        static {
            UNKNOWN = new ConsentDialogState(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            APPLIES = new ConsentDialogState("APPLIES", 1);
            DOES_NOT_APPLY = new ConsentDialogState("DOES_NOT_APPLY", 2);
            a = a();
        }

        private ConsentDialogState(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ ConsentDialogState[] a() {
            return new ConsentDialogState[]{UNKNOWN, APPLIES, DOES_NOT_APPLY};
        }

        public static ConsentDialogState valueOf(String r1) {
            return (ConsentDialogState) Enum.valueOf(ConsentDialogState.class, r1);
        }

        public static ConsentDialogState[] values() {
            return (ConsentDialogState[]) a.clone();
        }
    }

    public static final enum ConsentFlowUserGeography extends Enum<ConsentFlowUserGeography> {
        public static final ConsentFlowUserGeography GDPR = null;
        public static final ConsentFlowUserGeography OTHER = null;
        public static final ConsentFlowUserGeography UNKNOWN = null;
        private static final /* synthetic */ ConsentFlowUserGeography[] a = null;

        static {
            UNKNOWN = new ConsentFlowUserGeography(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            GDPR = new ConsentFlowUserGeography("GDPR", 1);
            OTHER = new ConsentFlowUserGeography("OTHER", 2);
            a = a();
        }

        private ConsentFlowUserGeography(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ ConsentFlowUserGeography[] a() {
            return new ConsentFlowUserGeography[]{UNKNOWN, GDPR, OTHER};
        }

        public static ConsentFlowUserGeography valueOf(String r1) {
            return (ConsentFlowUserGeography) Enum.valueOf(ConsentFlowUserGeography.class, r1);
        }

        public static ConsentFlowUserGeography[] values() {
            return (ConsentFlowUserGeography[]) a.clone();
        }
    }

    @Deprecated
    ConsentDialogState getConsentDialogState();

    ConsentFlowUserGeography getConsentFlowUserGeography();

    String getCountryCode();

    @Nullable
    List<String> getEnabledAmazonAdUnitIds();

    boolean isTestModeEnabled();
}
