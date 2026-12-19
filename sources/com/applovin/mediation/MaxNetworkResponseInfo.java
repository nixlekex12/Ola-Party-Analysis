package com.applovin.mediation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface MaxNetworkResponseInfo {

    public static final enum AdLoadState extends Enum<AdLoadState> {
        public static final AdLoadState AD_LOADED = null;
        public static final AdLoadState AD_LOAD_NOT_ATTEMPTED = null;
        public static final AdLoadState FAILED_TO_LOAD = null;
        private static final /* synthetic */ AdLoadState[] a = null;

        static {
            AD_LOAD_NOT_ATTEMPTED = new AdLoadState("AD_LOAD_NOT_ATTEMPTED", 0);
            AD_LOADED = new AdLoadState("AD_LOADED", 1);
            FAILED_TO_LOAD = new AdLoadState("FAILED_TO_LOAD", 2);
            a = a();
        }

        private AdLoadState(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ AdLoadState[] a() {
            return new AdLoadState[]{AD_LOAD_NOT_ATTEMPTED, AD_LOADED, FAILED_TO_LOAD};
        }

        public static AdLoadState valueOf(String r1) {
            return (AdLoadState) Enum.valueOf(AdLoadState.class, r1);
        }

        public static AdLoadState[] values() {
            return (AdLoadState[]) a.clone();
        }
    }

    AdLoadState getAdLoadState();

    Bundle getCredentials();

    MaxError getError();

    long getLatencyMillis();

    MaxMediatedNetworkInfo getMediatedNetwork();

    boolean isBidding();
}
