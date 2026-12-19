package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.appevents.c0;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@VisibleForTesting
public abstract class LoginMethodHandler implements Parcelable {

    @NotNull
    public static final a Companion = null;
    public LoginClient loginClient;

    @Nullable
    private Map<String, String> methodLoggingExtras;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final AccessToken a(@NotNull Bundle r15, @Nullable AccessTokenSource r16, @NotNull String r17) {
            Intrinsics.checkNotNullParameter(r15, "bundle");
            Intrinsics.checkNotNullParameter(r17, "applicationId");
            z0 r1 = z0.a;
            Date r10 = z0.y(r15, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0));
            ArrayList<String> r6 = r15.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String r2 = r15.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date r12 = z0.y(r15, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0));
            if (r2 == null) goto L20;
            boolean r5 = true;
            if (r2.length() != 0) goto L7;
            boolean r3 = true;
        L8:
            if (r3 == true) goto L20;
            String r8 = r15.getString("com.facebook.platform.extra.USER_ID");
            if (r8 == null) goto L20;
            if (r8.length() == 0) goto L16;
            r5 = false;
        L16:
            if (r5 == true) goto L20;
            String r13 = r15.getString("graph_domain");
            return new AccessToken(r2, r17, r8, r6, null, null, r16, r10, new Date(), r12, r13);
        L7:
            r3 = false;
        L20:
            return null;
        }

        @JvmStatic
        @Nullable
        public final AccessToken b(@Nullable Collection<String> r20, @NotNull Bundle r21, @Nullable AccessTokenSource r22, @NotNull String r23) throws FacebookException {
            Intrinsics.checkNotNullParameter(r21, "bundle");
            Intrinsics.checkNotNullParameter(r23, "applicationId");
            z0 r1 = z0.a;
            Date r10 = z0.y(r21, "expires_in", new Date());
            String r3 = r21.getString("access_token");
            if (r3 != null) goto L5;
            return null;
        L5:
            Date r12 = z0.y(r21, "data_access_expiration_time", new Date(0));
            String r13 = r21.getString("granted_scopes");
            boolean r6 = true;
            if (r13 != null) goto L8;
        L17:
            Collection<String> r8 = r20;
        L18:
            String r14 = r21.getString("denied_scopes");
            if (r14 != null) goto L21;
        L30:
            ArrayList r9 = null;
        L31:
            String r15 = r21.getString("expired_scopes");
            if (r15 != null) goto L34;
        L43:
            ArrayList r11 = null;
        L45:
            if (z0.e0(r3) == false) goto L48;
            return null;
        L48:
            return new AccessToken(r3, r23, e(r21.getString("signed_request")), r8, r9, r11, r22, r10, new Date(), r12, r21.getString("graph_domain"));
        L34:
            if (r15.length() > 0) goto L37;
            r6 = false;
        L37:
            if (r6 == false) goto L43;
            Object[] r5 = kotlin.text.h.J0(r15, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
            if (r5 == null) goto L42;
            String[] r7 = (String[]) r5;
            r11 = kotlin.collections.r.g(Arrays.copyOf(r7, r7.length));
            goto L45
        L42:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        L21:
            if (r14.length() <= 0) goto L23;
            boolean r16 = true;
        L24:
            if (r16 == false) goto L30;
            Object[] r17 = kotlin.text.h.J0(r14, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
            if (r17 == null) goto L29;
            String[] r18 = (String[]) r17;
            r9 = kotlin.collections.r.g(Arrays.copyOf(r18, r18.length));
            goto L31
        L29:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        L23:
            r16 = false;
            goto L24
        L8:
            if (r13.length() <= 0) goto L10;
            boolean r19 = true;
        L11:
            if (r19 == false) goto L17;
            Object[] r24 = kotlin.text.h.J0(r13, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
            if (r24 == null) goto L16;
            String[] r25 = (String[]) r24;
            r8 = kotlin.collections.r.g(Arrays.copyOf(r25, r25.length));
            goto L18
        L16:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        L10:
            r19 = false;
            goto L11
        }

        @JvmStatic
        @Nullable
        public final AuthenticationToken c(@NotNull Bundle r4, @Nullable String r5) throws FacebookException {
            Intrinsics.checkNotNullParameter(r4, "bundle");
            String r6 = r4.getString("com.facebook.platform.extra.ID_TOKEN");
            if (r6 == null) goto L21;
            boolean r1 = true;
            if (r6.length() != 0) goto L7;
            boolean r0 = true;
        L8:
            if (r0 == true) goto L21;
            if (r5 == null) goto L21;
            if (r5.length() == 0) goto L14;
            r1 = false;
        L14:
            if (r1 == true) goto L21;
            return new AuthenticationToken(r6, r5);
        L18:
            e = move-exception;
            throw new FacebookException(e.getMessage());
        L7:
            r0 = false;
        L21:
            return null;
        }

        @JvmStatic
        @Nullable
        public final AuthenticationToken d(@NotNull Bundle r4, @Nullable String r5) throws FacebookException {
            Intrinsics.checkNotNullParameter(r4, "bundle");
            String r6 = r4.getString("id_token");
            if (r6 == null) goto L21;
            boolean r1 = true;
            if (r6.length() != 0) goto L7;
            boolean r0 = true;
        L8:
            if (r0 == true) goto L21;
            if (r5 == null) goto L21;
            if (r5.length() == 0) goto L14;
            r1 = false;
        L14:
            if (r1 == true) goto L21;
            return new AuthenticationToken(r6, r5);
        L18:
            e = move-exception;
            throw new FacebookException(e.getMessage(), e);
        L7:
            r0 = false;
        L21:
            return null;
        }

        @JvmStatic
        @NotNull
        public final String e(@Nullable String r10) throws FacebookException {
            if (r10 == null) goto L19;
            if (r10.length() != 0) goto L6;
            boolean r0 = true;
        L7:
            if (r0 == true) goto L19;
            Object[] r11 = kotlin.text.h.J0(r10, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);     // Catch: Throwable -> L20
            if (r11 == null) goto L15;
            String[] r12 = (String[]) r11;     // Catch: Throwable -> L20
            if (r12.length != 2) goto L17;
            byte[] r13 = Base64.decode(r12[1], 0);     // Catch: Throwable -> L20
            Intrinsics.checkNotNullExpressionValue(r13, RemoteMessageConst.DATA);     // Catch: Throwable -> L20
            String r14 = new JSONObject(new String(r13, kotlin.text.b.b)).getString("user_id");     // Catch: Throwable -> L20
            Intrinsics.checkNotNullExpressionValue(r14, "jsonObject.getString(\"user_id\")");     // Catch: Throwable -> L20
            return r14;
        L15:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L20
        L17:
            throw new FacebookException("Failed to retrieve user_id from signed_request");
        L6:
            r0 = false;
        L19:
            throw new FacebookException("Authorization response does not contain the signed_request");
        }
    }

    static {
        Companion = new a(null);
    }

    protected LoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Map<String, String> r3 = z0.w0(r2);
        if (r3 != null) goto L5;
        Map<String, String> r4 = null;
    L6:
        this.methodLoggingExtras = r4;
        return;
    L5:
        r4 = j0.A(r3);
        goto L6
    }

    public LoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        setLoginClient(r2);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createAccessTokenFromNativeLogin(@NotNull Bundle r1, @Nullable AccessTokenSource r2, @NotNull String r3) {
        return Companion.a(r1, r2, r3);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createAccessTokenFromWebBundle(@Nullable Collection<String> r1, @NotNull Bundle r2, @Nullable AccessTokenSource r3, @NotNull String r4) throws FacebookException {
        return Companion.b(r1, r2, r3, r4);
    }

    @JvmStatic
    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromNativeLogin(@NotNull Bundle r1, @Nullable String r2) throws FacebookException {
        return Companion.c(r1, r2);
    }

    @JvmStatic
    @Nullable
    public static final AuthenticationToken createAuthenticationTokenFromWebBundle(@NotNull Bundle r1, @Nullable String r2) throws FacebookException {
        return Companion.d(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final String getUserIDFromSignedRequest(@Nullable String r1) throws FacebookException {
        return Companion.e(r1);
    }

    protected void addLoggingExtra(@Nullable String r2, @Nullable Object r3) {
        if (this.methodLoggingExtras != null) goto L5;
        this.methodLoggingExtras = new HashMap();
    L5:
        Map<String, String> r0 = this.methodLoggingExtras;
        if (r0 == null) goto L13;
        if (r3 != null) goto L10;
        String r4 = null;
    L11:
        String r5 = r0.put(r2, r4);
        return;
    L10:
        r4 = r3.toString();
        goto L11
    }

    public void cancel() {
    }

    @NotNull
    protected String getClientState(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "authId");
        JSONObject r0 = new JSONObject();
        r0.put("0_auth_logger_id", r3);     // Catch: JSONException -> L5
        r0.put("3_method", getNameForLogging());     // Catch: JSONException -> L5
        putChallengeParam(r0);     // Catch: JSONException -> L5
    L7:
        String r4 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "param.toString()");
        return r4;
    L5:
        e = move-exception;
        Log.w("LoginMethodHandler", Intrinsics.o("Error creating client state json: ", e.getMessage()));
        goto L7
    }

    @NotNull
    public final LoginClient getLoginClient() {
        LoginClient r0 = this.loginClient;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("loginClient");
        throw null;
    }

    @Nullable
    public final Map<String, String> getMethodLoggingExtras() {
        return this.methodLoggingExtras;
    }

    @NotNull
    public abstract String getNameForLogging();

    @NotNull
    protected String getRedirectUrl() {
        return "fb" + com.facebook.w.m() + "://authorize/";
    }

    protected void logWebLoginCompleted(@Nullable String r7) {
        LoginClient.Request r0 = getLoginClient().getPendingRequest();
        if (r0 != null) goto L5;
        String r1 = null;
    L6:
        if (r1 != null) goto L8;
        r1 = com.facebook.w.m();
    L8:
        c0 r2 = new c0(getLoginClient().getActivity(), r1);
        Bundle r3 = new Bundle();
        r3.putString("fb_web_login_e2e", r7);
        r3.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        r3.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r1);
        r2.h("fb_dialogs_web_login_dialog_complete", null, r3);
        return;
    L5:
        r1 = r0.getApplicationId();
        goto L6
    }

    public boolean needsInternetPermission() {
        return false;
    }

    public boolean onActivityResult(int r1, int r2, @Nullable Intent r3) {
        return false;
    }

    @NotNull
    protected Bundle processCodeExchange(@NotNull LoginClient.Request r5, @NotNull Bundle r6) throws FacebookException {
        Intrinsics.checkNotNullParameter(r5, "request");
        Intrinsics.checkNotNullParameter(r6, "values");
        String r1 = r6.getString("code");
        if (z0.e0(r1) == true) goto L36;
        String r2 = null;
        if (r1 != null) goto L7;
        GraphRequest r7 = null;
    L11:
        if (r7 == null) goto L34;
        GraphResponse r8 = r7.k();
        FacebookRequestError r3 = r8.b();
        if (r3 != null) goto L32;
        JSONObject r9 = r8.c();     // Catch: JSONException -> L28
        if (r9 == null) goto L19;
        r2 = r9.getString("access_token");     // Catch: JSONException -> L28
    L19:
        if (r9 == null) goto L27;
        if (z0.e0(r2) == true) goto L27;
        r6.putString("access_token", r2);     // Catch: JSONException -> L28
        if (r9.has("id_token") == false) goto L25;
        r6.putString("id_token", r9.getString("id_token"));     // Catch: JSONException -> L28
    L25:
        return r6;
    L27:
        throw new FacebookException("No access token found from result");     // Catch: JSONException -> L28
    L28:
        e = move-exception;
        throw new FacebookException(Intrinsics.o("Fail to process code exchange response: ", e.getMessage()));
    L32:
        throw new FacebookServiceException(r3, r3.getErrorMessage());
    L34:
        throw new FacebookException("Failed to create code exchange request");
    L7:
        w r4 = w.a;
        String r10 = getRedirectUrl();
        String r11 = r5.getCodeVerifier();
        if (r11 != null) goto L10;
        r11 = "";
    L10:
        r7 = w.a(r1, r10, r11);
        goto L11
    L36:
        throw new FacebookException("No code param found from the request");
    }

    public void putChallengeParam(@NotNull JSONObject r2) throws JSONException {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
    }

    public final void setLoginClient(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.loginClient = r2;
    }

    public final void setMethodLoggingExtras(@Nullable Map<String, String> r1) {
        this.methodLoggingExtras = r1;
    }

    public boolean shouldKeepTrackOfMultipleIntents() {
        return false;
    }

    public abstract int tryAuthorize(@NotNull LoginClient.Request r1);

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        z0 r3 = z0.a;
        z0.K0(r1, this.methodLoggingExtras);
    }
}
