package com.snapchat.kit.sdk.core.models;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.e;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class AuthToken implements Serializable {

    @SerializedName("access_token")
    @Expose
    private String mAccessToken;

    @SerializedName("expires_in")
    @Expose
    private long mExpiresIn;

    @SerializedName("last_updated")
    @Expose
    private long mLastUpdated;

    @SerializedName("refresh_token")
    @Expose
    private String mRefreshToken;

    @SerializedName("scope")
    @Expose
    private String mScope;

    @SerializedName("token_type")
    @Expose
    private String mTokenType;

    public AuthToken(String r1, String r2, String r3, long r4, long r6, String r8) {
        this.mAccessToken = r1;
        this.mTokenType = r2;
        this.mRefreshToken = r3;
        this.mExpiresIn = r4;
        this.mLastUpdated = r6;
        this.mScope = r8;
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof AuthToken) == true) goto L8;
        return false;
    L8:
        AuthToken r7 = (AuthToken) r6;
        if (Objects.equals(this.mAccessToken, r7.mAccessToken) == true) goto L11;
    L19:
        return false;
    L11:
        if (Objects.equals(this.mTokenType, r7.mTokenType) == false) goto L19;
        if (Objects.equals(this.mRefreshToken, r7.mRefreshToken) == false) goto L19;
        if (Objects.equals(Long.valueOf(this.mExpiresIn), Long.valueOf(r7.mExpiresIn)) == false) goto L19;
        if (Objects.equals(Long.valueOf(this.mLastUpdated), Long.valueOf(r7.mLastUpdated)) == false) goto L19;
        return true;
    }

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public long getExpiresIn() {
        return this.mExpiresIn;
    }

    public long getExpiresInMillis() {
        return this.mExpiresIn * 1000;
    }

    public long getLastUpdated() {
        return this.mLastUpdated;
    }

    public String getRefreshToken() {
        return this.mRefreshToken;
    }

    public String getScope() {
        return this.mScope;
    }

    public String getTokenType() {
        return this.mTokenType;
    }

    public boolean hasAccessToScope(@NonNull String r3) {
        if (TextUtils.isEmpty(getScope()) == false) goto L7;
        return false;
    L7:
        return Arrays.asList(getScope().split(" ")).contains(r3);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.mAccessToken, this.mTokenType, this.mRefreshToken, Long.valueOf(this.mExpiresIn), Long.valueOf(this.mLastUpdated)});
    }

    public boolean isComplete() {
        if (TextUtils.isEmpty(getAccessToken()) == false) goto L5;
    L15:
        return false;
    L5:
        if (TextUtils.isEmpty(getRefreshToken()) == true) goto L15;
        if (TextUtils.equals(getTokenType(), "Bearer") == false) goto L15;
        if (getExpiresIn() <= 0) goto L15;
        if (getLastUpdated() <= 0) goto L15;
        if (TextUtils.isEmpty(getScope()) == true) goto L15;
        return true;
    }

    public boolean isExpired() {
        long r0 = getLastUpdated() + getExpiresInMillis();
        if (System.currentTimeMillis() < r0) goto L5;
        return true;
    L5:
        return false;
    }

    public void setLastUpdated(long r1) {
        this.mLastUpdated = r1;
    }

    public void setRefreshToken(String r1) {
        this.mRefreshToken = r1;
    }

    public String toJson() {
        return new e().u(this);
    }

    public String toString() {
        return toJson();
    }

    public boolean willBeExpiredAfter(Long r5) {
        if (((getLastUpdated() + getExpiresInMillis()) - System.currentTimeMillis()) > r5.longValue()) goto L5;
        return true;
    L5:
        return false;
    }
}
