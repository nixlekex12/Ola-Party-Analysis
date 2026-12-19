package com.applovin.mediation.adapter;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxAdapter {

    public static final enum InitializationStatus extends Enum<InitializationStatus> {
        private static final /* synthetic */ InitializationStatus[] $VALUES = null;
        public static final InitializationStatus DOES_NOT_APPLY = null;
        public static final InitializationStatus INITIALIZED_FAILURE = null;
        public static final InitializationStatus INITIALIZED_SUCCESS = null;
        public static final InitializationStatus INITIALIZED_UNKNOWN = null;
        public static final InitializationStatus INITIALIZING = null;
        public static final InitializationStatus NOT_INITIALIZED = null;
        private final int code;

        private static /* synthetic */ InitializationStatus[] $values() {
            return new InitializationStatus[]{NOT_INITIALIZED, DOES_NOT_APPLY, INITIALIZING, INITIALIZED_UNKNOWN, INITIALIZED_FAILURE, INITIALIZED_SUCCESS};
        }

        static {
            NOT_INITIALIZED = new InitializationStatus("NOT_INITIALIZED", 0, -4);
            DOES_NOT_APPLY = new InitializationStatus("DOES_NOT_APPLY", 1, -3);
            INITIALIZING = new InitializationStatus("INITIALIZING", 2, -2);
            INITIALIZED_UNKNOWN = new InitializationStatus("INITIALIZED_UNKNOWN", 3, -1);
            INITIALIZED_FAILURE = new InitializationStatus("INITIALIZED_FAILURE", 4, 0);
            INITIALIZED_SUCCESS = new InitializationStatus("INITIALIZED_SUCCESS", 5, 1);
            $VALUES = $values();
        }

        private InitializationStatus(String r1, int r2, int r3) {
            super(r1, r2);
            this.code = r3;
        }

        public static InitializationStatus valueOf(String r1) {
            return (InitializationStatus) Enum.valueOf(InitializationStatus.class, r1);
        }

        public static InitializationStatus[] values() {
            return (InitializationStatus[]) $VALUES.clone();
        }

        public int getCode() {
            return this.code;
        }
    }

    public interface OnCompletionListener {
        void onCompletion(InitializationStatus r1, String r2);
    }

    String getAdapterVersion();

    String getSdkVersion();

    void initialize(MaxAdapterInitializationParameters r1, Activity r2, OnCompletionListener r3);

    boolean isBeta();

    void onDestroy();

    @Nullable
    Boolean shouldCollectSignalsOnUiThread();

    @Nullable
    Boolean shouldInitializeOnUiThread();

    @Nullable
    Boolean shouldLoadAdsOnUiThread(MaxAdFormat r1);

    @Nullable
    Boolean shouldShowAdsOnUiThread(MaxAdFormat r1);
}
