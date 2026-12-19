package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.t0;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@VisibleForTesting
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    @NotNull
    private final AccessTokenSource tokenSource;

    public NativeAppLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    public NativeAppLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.tokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    public static /* synthetic */ void a(NativeAppLoginMethodHandler r0, LoginClient.Request r1, Bundle r2) {
        m17processSuccessResponse$lambda0(r0, r1, r2);
    }

    private final void completeLogin(LoginClient.Result r2) {
        if (r2 == null) goto L4;
        getLoginClient().completeAndValidate(r2);
        return;
    L4:
        getLoginClient().tryNextHandler();
    }

    private final boolean isCallable(Intent r3) {
        List<ResolveInfo> r4 = com.facebook.w.l().getPackageManager().queryIntentActivities(r3, 65536);
        Intrinsics.checkNotNullExpressionValue(r4, "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
        return !r4.isEmpty();
    }

    private final void processSuccessResponse(final LoginClient.Request r3, final Bundle r4) {
        if (r4.containsKey("code") == false) goto L7;
        z0 r1 = z0.a;
        if (z0.e0(r4.getString("code")) == true) goto L7;
        com.facebook.w.u().execute(new u(this, r3, r4));
        return;
    L7:
        handleResultOk(r3, r4);
    }

    /* JADX INFO: renamed from: processSuccessResponse$lambda-0, reason: not valid java name */
    private static final void m17processSuccessResponse$lambda0(NativeAppLoginMethodHandler r2, LoginClient.Request r3, Bundle r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$request");
        Intrinsics.checkNotNullParameter(r4, "$extras");
        r2.handleResultOk(r3, r2.processCodeExchange(r3, r4));     // Catch: FacebookException -> L5 FacebookServiceException -> L7
    L13:
        return;
    L7:
        e = move-exception;
        FacebookRequestError r5 = e.getRequestError();
        r2.handleResultError(r3, r5.getErrorType(), r5.getErrorMessage(), String.valueOf(r5.getErrorCode()));
        return;
    L5:
        e = move-exception;
        r2.handleResultError(r3, null, e.getMessage(), null);
    }

    @Nullable
    protected String getError(@Nullable Bundle r3) {
        if (r3 != null) goto L5;
        String r1 = null;
    L6:
        if (r1 != null) goto L11;
        if (r3 != null) goto L12;
        return null;
    L12:
        return r3.getString("error_type");
    L11:
        return r1;
    L5:
        r1 = r3.getString("error");
        goto L6
    }

    @Nullable
    protected String getErrorMessage(@Nullable Bundle r3) {
        if (r3 != null) goto L5;
        String r1 = null;
    L6:
        if (r1 != null) goto L11;
        if (r3 != null) goto L12;
        return null;
    L12:
        return r3.getString("error_description");
    L11:
        return r1;
    L5:
        r1 = r3.getString("error_message");
        goto L6
    }

    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    protected void handleResultCancel(@Nullable LoginClient.Request r4, @NotNull Intent r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Bundle r6 = r5.getExtras();
        String r0 = getError(r6);
        String r1 = null;
        if (r6 == null) goto L10;
        Object r2 = r6.get("error_code");
        if (r2 == null) goto L10;
        r1 = r2.toString();
    L10:
        if (Intrinsics.c(t0.c(), r1) == false) goto L14;
        String r7 = getErrorMessage(r6);
        LoginClient.Result r8 = LoginClient.Result.Companion.d(r4, r0, r7, r1);
    L12:
        completeLogin(r8);
        return;
    L14:
        r8 = LoginClient.Result.Companion.a(r4, r0);
        goto L12
    }

    protected void handleResultError(@Nullable LoginClient.Request r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        if (r4 == null) goto L8;
        if (Intrinsics.c(r4, "logged_out") == false) goto L8;
        CustomTabLoginMethodHandler.calledThroughLoggedOutAppSwitch = true;
    L9:
        completeLogin(null);
        return;
    L8:
        if (kotlin.collections.r.Y(t0.d(), r4) == true) goto L9;
        if (kotlin.collections.r.Y(t0.e(), r4) == false) goto L13;
        LoginClient.Result r7 = LoginClient.Result.Companion.a(r3, null);
    L14:
        completeLogin(r7);
        return;
    L13:
        r7 = LoginClient.Result.Companion.d(r3, r4, r5, r6);
        goto L14
    }

    protected void handleResultOk(@NotNull LoginClient.Request r8, @NotNull Bundle r9) {
        Intrinsics.checkNotNullParameter(r8, "request");
        Intrinsics.checkNotNullParameter(r9, "extras");
        LoginMethodHandler.a r0 = LoginMethodHandler.Companion;     // Catch: FacebookException -> L5
        AccessToken r1 = r0.b(r8.getPermissions(), r9, getTokenSource(), r8.getApplicationId());     // Catch: FacebookException -> L5
        AuthenticationToken r10 = r0.d(r9, r8.getNonce());     // Catch: FacebookException -> L5
        completeLogin(LoginClient.Result.Companion.b(r8, r1, r10));     // Catch: FacebookException -> L5
        return;
    L5:
        e = move-exception;
        completeLogin(LoginClient.Result.b.e(LoginClient.Result.Companion, r8, null, e.getMessage(), null, 8, null));
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean onActivityResult(int r8, int r9, @Nullable Intent r10) {
        LoginClient.Request r1 = getLoginClient().getPendingRequest();
        if (r10 != null) goto L6;
        LoginClient.Result r11 = LoginClient.Result.Companion.a(r1, "Operation canceled");
    L5:
        completeLogin(r11);
    L28:
        return true;
    L6:
        if (r9 != 0) goto L9;
        handleResultCancel(r1, r10);
        goto L28
    L9:
        if (r9 == (-1)) goto L11;
        r11 = LoginClient.Result.b.e(LoginClient.Result.Companion, r1, "Unexpected resultCode from authorization.", null, null, 8, null);
        goto L5
    L11:
        Bundle r12 = r10.getExtras();
        if (r12 != null) goto L15;
        completeLogin(LoginClient.Result.b.e(LoginClient.Result.Companion, r1, "Unexpected null from returned authorization data.", null, null, 8, null));
        return true;
    L15:
        String r13 = getError(r12);
        Object r0 = r12.get("error_code");
        if (r0 != null) goto L18;
        String r2 = null;
    L19:
        String r3 = getErrorMessage(r12);
        String r4 = r12.getString("e2e");
        if (z0.e0(r4) == true) goto L22;
        logWebLoginCompleted(r4);
    L22:
        if (r13 != null) goto L27;
        if (r2 != null) goto L27;
        if (r3 != null) goto L27;
        if (r1 == null) goto L27;
        processSuccessResponse(r1, r12);
    L27:
        handleResultError(r1, r13, r3, r2);
        goto L28
    L18:
        r2 = r0.toString();
        goto L19
    }

    @Override // com.facebook.login.LoginMethodHandler
    public abstract int tryAuthorize(@NotNull LoginClient.Request r1);

    protected boolean tryIntent(@Nullable Intent r4, int r5) {
        if (r4 != null) goto L5;
    L21:
        return false;
    L5:
        if (isCallable(r4) == false) goto L21;
        Fragment r0 = getLoginClient().getFragment();
        Unit r2 = null;
        if ((r0 instanceof LoginFragment) == false) goto L10;
        LoginFragment r1 = (LoginFragment) r0;
    L11:
        if (r1 == null) goto L17;
        androidx.activity.result.b<Intent> r3 = r1.f();
        if (r3 == null) goto L17;
        r3.b(r4);
        r2 = Unit.a;
    L17:
        if (r2 != null) goto L19;
        return false;
    L19:
        return true;
    L10:
        r1 = null;
        goto L11
    }
}
