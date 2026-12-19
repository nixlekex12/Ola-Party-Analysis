package com.snapchat.kit.sdk.core.models;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.e;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorizationRequest implements Serializable {

    @SerializedName("mClientId")
    @Expose
    private String mClientId;

    @SerializedName("mCodeChallenge")
    @Expose
    private String mCodeChallenge;

    @SerializedName("mCodeChallengeMethod")
    @Expose
    private String mCodeChallengeMethod;

    @SerializedName("mCodeVerifier")
    @Expose
    private String mCodeVerifier;

    @SerializedName("mRedirectUri")
    @Expose
    private String mRedirectUri;

    @SerializedName("mResponseType")
    @Expose
    private String mResponseType;

    @SerializedName("mScope")
    @Expose
    private String mScope;

    @SerializedName("mState")
    @Expose
    private String mState;

    public AuthorizationRequest() {
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuthorizationRequest) == true) goto L8;
        return false;
    L8:
        AuthorizationRequest r6 = (AuthorizationRequest) r5;
        if (Objects.equals(this.mResponseType, r6.mResponseType) == true) goto L11;
    L25:
        return false;
    L11:
        if (Objects.equals(this.mClientId, r6.mClientId) == false) goto L25;
        if (Objects.equals(this.mScope, r6.mScope) == false) goto L25;
        if (Objects.equals(this.mRedirectUri, r6.mRedirectUri) == false) goto L25;
        if (Objects.equals(this.mState, r6.mState) == false) goto L25;
        if (Objects.equals(this.mCodeVerifier, r6.mCodeVerifier) == false) goto L25;
        if (Objects.equals(this.mCodeChallengeMethod, r6.mCodeChallengeMethod) == false) goto L25;
        if (Objects.equals(this.mCodeChallenge, r6.mCodeChallenge) == false) goto L25;
        return true;
    }

    public String getCodeVerifier() {
        return this.mCodeVerifier;
    }

    public String getRedirectUri() {
        return this.mRedirectUri;
    }

    public String getResponseType() {
        return this.mResponseType;
    }

    public String getState() {
        return this.mState;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.mResponseType, this.mClientId, this.mScope, this.mRedirectUri, this.mState, this.mCodeVerifier, this.mCodeChallengeMethod, this.mCodeChallenge});
    }

    public String toJson() {
        return new e().u(this);
    }

    public String toString() {
        return toJson();
    }

    public Uri toUri(@Nullable String r2, @NonNull String r3, @Nullable String r4, @Nullable String r5) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "https://accounts.snapchat.com/accounts";
    L5:
        Uri.Builder r6 = Uri.parse(r2 + r3).buildUpon().appendQueryParameter("response_type", this.mResponseType).appendQueryParameter("client_id", this.mClientId).appendQueryParameter("redirect_uri", this.mRedirectUri).appendQueryParameter("scope", this.mScope).appendQueryParameter("state", this.mState).appendQueryParameter("code_challenge_method", this.mCodeChallengeMethod).appendQueryParameter("code_challenge", this.mCodeChallenge);
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r6.appendQueryParameter("package_name", r4);
    L9:
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r6.appendQueryParameter("source", r5);
    L11:
        r6.appendQueryParameter("kit_version", "1.6.1");
        r6.appendQueryParameter("link", this.mClientId);
        return r6.build();
    }

    public AuthorizationRequest withClientId(String r1) {
        this.mClientId = r1;
        return this;
    }

    public AuthorizationRequest withCodeChallenge(String r1) {
        this.mCodeChallenge = r1;
        return this;
    }

    public AuthorizationRequest withCodeChallengeMethod(String r1) {
        this.mCodeChallengeMethod = r1;
        return this;
    }

    public AuthorizationRequest withCodeVerifier(String r1) {
        this.mCodeVerifier = r1;
        return this;
    }

    public AuthorizationRequest withRedirectUri(String r1) {
        this.mRedirectUri = r1;
        return this;
    }

    public AuthorizationRequest withResponseType(String r1) {
        this.mResponseType = r1;
        return this;
    }

    public AuthorizationRequest withScope(String r1) {
        this.mScope = r1;
        return this;
    }

    public AuthorizationRequest withState(String r1) {
        this.mState = r1;
        return this;
    }
}
