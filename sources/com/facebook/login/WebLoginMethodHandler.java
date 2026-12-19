package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.z0;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String e2e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public WebLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
    }

    public WebLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
    }

    private final String loadCookieToken() {
        Context r0 = getLoginClient().getActivity();
        if (r0 != null) goto L6;
        r0 = com.facebook.w.l();
    L6:
        return r0.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    private final void saveCookieToken(String r4) {
        Context r0 = getLoginClient().getActivity();
        if (r0 != null) goto L5;
        r0 = com.facebook.w.l();
    L5:
        r0.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", r4).apply();
    }

    @NotNull
    protected Bundle addExtraParameters(@NotNull Bundle r6, @NotNull LoginClient.Request r7) {
        Intrinsics.checkNotNullParameter(r6, "parameters");
        Intrinsics.checkNotNullParameter(r7, "request");
        r6.putString("redirect_uri", getRedirectUrl());
        if (r7.isInstagramLogin() == false) goto L5;
        String r0 = r7.getApplicationId();
        String r1 = HiAnalyticsConstant.BI_KEY_APP_ID;
    L6:
        r6.putString(r1, r0);
        r6.putString("e2e", LoginClient.Companion.a());
        if (r7.isInstagramLogin() == false) goto L11;
        String r2 = "token,signed_request,graph_domain,granted_scopes";
    L9:
        r6.putString("response_type", r2);
        r6.putString("code_challenge", r7.getCodeChallenge());
        CodeChallengeMethod r3 = r7.getCodeChallengeMethod();
        if (r3 != null) goto L17;
        String r4 = null;
    L18:
        r6.putString("code_challenge_method", r4);
        r6.putString("return_scopes", "true");
        r6.putString("auth_type", r7.getAuthType());
        r6.putString("login_behavior", r7.getLoginBehavior().name());
        r6.putString("sdk", Intrinsics.o("android-", com.facebook.w.C()));
        if (getSSODevice() == null) goto L21;
        r6.putString("sso", getSSODevice());
    L21:
        String r5 = "1";
        if (com.facebook.w.q == false) goto L24;
        String r8 = "1";
    L25:
        r6.putString("cct_prefetching", r8);
        if (r7.isFamilyLogin() == false) goto L29;
        r6.putString("fx_app", r7.getLoginTargetApp().toString());
    L29:
        if (r7.shouldSkipAccountDeduplication() == false) goto L32;
        r6.putString("skip_dedupe", "true");
    L32:
        if (r7.getMessengerPageId() == null) goto L38;
        r6.putString("messenger_page_id", r7.getMessengerPageId());
        if (r7.getResetMessengerState() == true) goto L37;
        r5 = "0";
    L37:
        r6.putString("reset_messenger_state", r5);
    L38:
        return r6;
    L24:
        r8 = "0";
        goto L25
    L17:
        r4 = r3.name();
        goto L18
    L11:
        if (r7.getPermissions().contains("openid") == false) goto L13;
        r6.putString("nonce", r7.getNonce());
    L13:
        r2 = "id_token,token,signed_request,graph_domain";
        goto L9
    L5:
        r0 = r7.getApplicationId();
        r1 = "client_id";
        goto L6
    }

    @NotNull
    protected Bundle getParameters(@NotNull LoginClient.Request r6) {
        Intrinsics.checkNotNullParameter(r6, "request");
        Bundle r0 = new Bundle();
        z0 r1 = z0.a;
        if (z0.f0(r6.getPermissions()) == true) goto L5;
        String r2 = TextUtils.join(",", r6.getPermissions());
        r0.putString("scope", r2);
        addLoggingExtra("scope", r2);
    L5:
        DefaultAudience r3 = r6.getDefaultAudience();
        if (r3 != null) goto L8;
        r3 = DefaultAudience.NONE;
    L8:
        r0.putString("default_audience", r3.getNativeProtocolAudience());
        r0.putString("state", getClientState(r6.getAuthId()));
        AccessToken r7 = AccessToken.Companion.i();
        if (r7 != null) goto L11;
        String r8 = null;
    L12:
        String r4 = "0";
        if (r8 != null) goto L15;
    L17:
        FragmentActivity r9 = getLoginClient().getActivity();
        if (r9 == null) goto L21;
        z0.i(r9);
    L21:
        addLoggingExtra("access_token", "0");
    L22:
        r0.putString("cbt", String.valueOf(System.currentTimeMillis()));
        if (com.facebook.w.p() == false) goto L25;
        r4 = "1";
    L25:
        r0.putString("ies", r4);
        return r0;
    L15:
        if (Intrinsics.c(r8, loadCookieToken()) == false) goto L17;
        r0.putString("access_token", r8);
        addLoggingExtra("access_token", "1");
        goto L22
    L11:
        r8 = r7.getToken();
        goto L12
    }

    @Nullable
    protected String getSSODevice() {
        return null;
    }

    @NotNull
    public abstract AccessTokenSource getTokenSource();

    @VisibleForTesting
    public void onComplete(@NotNull LoginClient.Request r9, @Nullable Bundle r10, @Nullable FacebookException r11) {
        Intrinsics.checkNotNullParameter(r9, "request");
        LoginClient r0 = getLoginClient();
        this.e2e = null;
        if (r10 == null) goto L18;
        if (r10.containsKey("e2e") == false) goto L34;
        this.e2e = r10.getString("e2e");
    L34:
        LoginMethodHandler.a r12 = LoginMethodHandler.Companion;     // Catch: FacebookException -> L15
        AccessToken r1 = r12.b(r9.getPermissions(), r10, getTokenSource(), r9.getApplicationId());     // Catch: FacebookException -> L15
        LoginClient.Result r13 = LoginClient.Result.Companion.b(r0.getPendingRequest(), r1, r12.d(r10, r9.getNonce()));     // Catch: FacebookException -> L15
        if (r0.getActivity() != null) goto L36;
    L29:
        z0 r14 = z0.a;
        if (z0.e0(this.e2e) == true) goto L32;
        logWebLoginCompleted(this.e2e);
    L32:
        r0.completeAndValidate(r13);
        return;
    L36:
        CookieSyncManager.createInstance(r0.getActivity()).sync();     // Catch: Exception -> L11
    L12:
        if (r1 == null) goto L29;
        saveCookieToken(r1.getToken());     // Catch: FacebookException -> L15
    L15:
        e = move-exception;
        r13 = LoginClient.Result.b.e(LoginClient.Result.Companion, r0.getPendingRequest(), null, e.getMessage(), null, 8, null);
        goto L29
    L18:
        if ((r11 instanceof FacebookOperationCanceledException) == false) goto L20;
        r13 = LoginClient.Result.Companion.a(r0.getPendingRequest(), "User canceled log in.");
        goto L29
    L20:
        this.e2e = null;
        if (r11 != null) goto L23;
        String r15 = null;
    L25:
        if ((r11 instanceof FacebookServiceException) == false) goto L27;
        FacebookRequestError r16 = ((FacebookServiceException) r11).getRequestError();
        String r17 = String.valueOf(r16.getErrorCode());
        r15 = r16.toString();
    L28:
        r13 = LoginClient.Result.Companion.d(r0.getPendingRequest(), null, r15, r17);
        goto L29
    L27:
        r17 = null;
        goto L28
    L23:
        r15 = r11.getMessage();
        goto L25
    }
}
