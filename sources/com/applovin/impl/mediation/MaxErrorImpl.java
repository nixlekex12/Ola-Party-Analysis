package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: classes.dex */
public class MaxErrorImpl implements MaxError {

    @Nullable
    private String adLoadFailureInfo;
    private final int errorCode;
    private final String errorMessage;
    private String loadTag;
    private final int mediatedNetworkErrorCode;
    private final String mediatedNetworkErrorMessage;
    private long requestLatencyMillis;
    private MaxAdWaterfallInfo waterfall;

    public MaxErrorImpl(int r2) {
        this(r2, "");
    }

    public MaxErrorImpl(int r3, String r4) {
        this(r3, r4, -1, "");
    }

    public MaxErrorImpl(int r1, String r2, int r3, String r4) {
        this.errorCode = r1;
        this.errorMessage = StringUtils.emptyIfNull(r2);
        this.mediatedNetworkErrorCode = r3;
        this.mediatedNetworkErrorMessage = StringUtils.emptyIfNull(r4);
    }

    public MaxErrorImpl(String r2) {
        this(-1, r2);
    }

    @Override // com.applovin.mediation.MaxError
    @Nullable
    public String getAdLoadFailureInfo() {
        return this.adLoadFailureInfo;
    }

    @Override // com.applovin.mediation.MaxError
    public int getCode() {
        return this.errorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public String getLoadTag() {
        return this.loadTag;
    }

    @Override // com.applovin.mediation.MaxError
    public int getMediatedNetworkErrorCode() {
        return this.mediatedNetworkErrorCode;
    }

    @Override // com.applovin.mediation.MaxError
    public String getMediatedNetworkErrorMessage() {
        return this.mediatedNetworkErrorMessage;
    }

    @Override // com.applovin.mediation.MaxError
    public String getMessage() {
        return this.errorMessage;
    }

    @Override // com.applovin.mediation.MaxError
    public long getRequestLatencyMillis() {
        return this.requestLatencyMillis;
    }

    @Override // com.applovin.mediation.MaxError
    @Nullable
    public MaxAdWaterfallInfo getWaterfall() {
        return this.waterfall;
    }

    public void setAdLoadFailureInfo(@Nullable String r1) {
        this.adLoadFailureInfo = r1;
    }

    public void setLoadTag(@Nullable String r1) {
        this.loadTag = r1;
    }

    public void setRequestLatencyMillis(long r1) {
        this.requestLatencyMillis = r1;
    }

    public void setWaterfall(MaxAdWaterfallInfo r1) {
        this.waterfall = r1;
    }

    @NonNull
    public String toString() {
        return "MaxError{code=" + getCode() + ", message=\"" + getMessage() + "\", mediatedNetworkErrorCode=" + getMediatedNetworkErrorCode() + ", mediatedNetworkErrorMessage=\"" + getMediatedNetworkErrorMessage() + "\"}";
    }
}
