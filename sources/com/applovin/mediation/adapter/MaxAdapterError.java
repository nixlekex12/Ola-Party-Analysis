package com.applovin.mediation.adapter;

import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.mediation.MaxErrorCodes;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdapterError extends MaxErrorImpl {
    public static final MaxAdapterError AD_DISPLAY_FAILED = null;
    public static final MaxAdapterError AD_EXPIRED = null;
    public static final MaxAdapterError AD_FREQUENCY_CAPPED = null;
    public static final MaxAdapterError AD_NOT_READY = null;
    public static final MaxAdapterError BAD_REQUEST = null;
    public static final MaxAdapterError INTERNAL_ERROR = null;
    public static final MaxAdapterError INVALID_CONFIGURATION = null;
    public static final MaxAdapterError INVALID_LOAD_STATE = null;
    public static final MaxAdapterError MISSING_ACTIVITY = null;
    public static final MaxAdapterError MISSING_REQUIRED_NATIVE_AD_ASSETS = null;
    public static final MaxAdapterError NOT_INITIALIZED = null;
    public static final MaxAdapterError NO_CONNECTION = null;
    public static final MaxAdapterError NO_FILL = null;
    public static final MaxAdapterError REWARD_ERROR = null;
    public static final MaxAdapterError SERVER_ERROR = null;
    public static final MaxAdapterError SIGNAL_COLLECTION_NOT_SUPPORTED = null;
    public static final MaxAdapterError SIGNAL_COLLECTION_TIMEOUT = null;
    public static final MaxAdapterError TIMEOUT = null;
    public static final MaxAdapterError UNSPECIFIED = null;
    public static final MaxAdapterError WEBVIEW_ERROR = null;

    static {
        NO_FILL = new MaxAdapterError(MaxErrorCodes.NO_FILL, "No Fill");
        UNSPECIFIED = new MaxAdapterError(-5200, "Unspecified Error");
        INVALID_LOAD_STATE = new MaxAdapterError(MaxErrorCodes.INVALID_INTERNAL_STATE, "Invalid Load State");
        INVALID_CONFIGURATION = new MaxAdapterError(-5202, "Invalid Configuration");
        BAD_REQUEST = new MaxAdapterError(-5203, "Bad Request");
        NOT_INITIALIZED = new MaxAdapterError(-5204, "Not Initialized");
        AD_NOT_READY = new MaxAdapterError(-5205, "Ad Not Ready");
        TIMEOUT = new MaxAdapterError(-5206, "Request Timed Out");
        NO_CONNECTION = new MaxAdapterError(-5207, "No Connection");
        SERVER_ERROR = new MaxAdapterError(-5208, "Server Error");
        INTERNAL_ERROR = new MaxAdapterError(-5209, "Internal Error");
        SIGNAL_COLLECTION_TIMEOUT = new MaxAdapterError(-5210, "Signal Collection Timed Out");
        SIGNAL_COLLECTION_NOT_SUPPORTED = new MaxAdapterError(-5211, "Signal Collection Not Supported");
        WEBVIEW_ERROR = new MaxAdapterError(-5212, "WebView Error");
        AD_EXPIRED = new MaxAdapterError(-5213, "Ad Expired");
        AD_FREQUENCY_CAPPED = new MaxAdapterError(-5214, "Ad Frequency Capped");
        REWARD_ERROR = new MaxAdapterError(-5302, "Reward Error");
        MISSING_REQUIRED_NATIVE_AD_ASSETS = new MaxAdapterError(-5400, "Missing Native Ad Assets");
        MISSING_ACTIVITY = new MaxAdapterError(MaxErrorCodes.NO_ACTIVITY, "Missing Activity");
        AD_DISPLAY_FAILED = new MaxAdapterError(-4205, "Ad Display Failed");
    }

    public MaxAdapterError(int r3) {
        this(r3, "", 0, "");
    }

    public MaxAdapterError(int r2, int r3) {
        this(r2, "", r3, "");
    }

    public MaxAdapterError(int r3, String r4) {
        this(r3, r4, 0, "");
    }

    public MaxAdapterError(int r1, String r2, int r3, String r4) {
        super(r1, r2, r3, r4);
    }

    public MaxAdapterError(MaxAdapterError r2, int r3, String r4) {
        this(r2.getErrorCode(), r2.getErrorMessage(), r3, r4);
    }
}
