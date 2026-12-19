package com.snapchat.kit.sdk.core.models;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class TokenErrorResponse {

    @SerializedName("error")
    protected String mError;

    @SerializedName("error_description")
    protected String mErrorDescription;

    @SerializedName(CrashHianalyticsData.MESSAGE)
    protected String mMessage;

    public TokenErrorResponse(String r1) {
        this.mError = r1;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if ((r5 instanceof TokenErrorResponse) == false) goto L19;
        TokenErrorResponse r6 = (TokenErrorResponse) r5;
        if (Objects.equals(this.mError, r6.mError) == true) goto L13;
    L17:
        return false;
    L13:
        if (Objects.equals(this.mErrorDescription, r6.mErrorDescription) == false) goto L17;
        if (Objects.equals(this.mMessage, r6.mMessage) == false) goto L17;
        return true;
    }

    public final String getError() {
        return this.mError;
    }

    public final String getErrorDescription() {
        return this.mErrorDescription;
    }

    public final String getMessage() {
        return this.mMessage;
    }

    public int hashCode() {
        String r0 = this.mError;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 + 17;
        String r4 = this.mErrorDescription;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = r3 + r5;
        String r7 = this.mMessage;
        if (r7 == null) goto L15;
        r1 = r7.hashCode() * 37;
    L15:
        return r6 + r1;
    L9:
        r5 = r4.hashCode() * 37;
        goto L10
    L5:
        r2 = r0.hashCode() * 37;
        goto L6
    }
}
