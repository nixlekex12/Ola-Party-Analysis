package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessTokenSource;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.i0;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @JvmField
    public static boolean calledThroughLoggedOutAppSwitch;

    @Nullable
    private String currentPackage;

    @Nullable
    private String expectedChallenge;

    @NotNull
    private final String nameForLogging;

    @NotNull
    private final AccessTokenSource tokenSource;

    @NotNull
    private String validRedirectURI;

    @Metadata
    public static final class a implements Parcelable.Creator<CustomTabLoginMethodHandler> {
        a() {
        }

        @NotNull
        public CustomTabLoginMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new CustomTabLoginMethodHandler(r2);
        }

        @NotNull
        public CustomTabLoginMethodHandler[] b(int r1) {
            return new CustomTabLoginMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CustomTabLoginMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CustomTabLoginMethodHandler[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    public CustomTabLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.expectedChallenge = r2.readString();
        com.facebook.internal.e r3 = com.facebook.internal.e.a;
        this.validRedirectURI = com.facebook.internal.e.c(getDeveloperDefinedRedirectURI());
    }

    public CustomTabLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "custom_tab";
        this.tokenSource = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.expectedChallenge = z0.t(20);
        calledThroughLoggedOutAppSwitch = false;
        com.facebook.internal.e r3 = com.facebook.internal.e.a;
        this.validRedirectURI = com.facebook.internal.e.c(getDeveloperDefinedRedirectURI());
    }

    public static /* synthetic */ void a(CustomTabLoginMethodHandler r0, LoginClient.Request r1, Bundle r2) {
        m15onCustomTabComplete$lambda0(r0, r1, r2);
    }

    private final String getChromePackage() {
        String r0 = this.currentPackage;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = com.facebook.internal.e.a();
        this.currentPackage = r1;
        return r1;
    }

    private final String getDeveloperDefinedRedirectURI() {
        return super.getRedirectUrl();
    }

    private final void onCustomTabComplete(String r7, final LoginClient.Request r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (kotlin.text.h.P(r7, "fbconnect://cct.", false, 2, null) == false) goto L6;
    L7:
        Uri r9 = Uri.parse(r7);
        z0 r0 = z0.a;
        final Bundle r1 = z0.q0(r9.getQuery());
        r1.putAll(z0.q0(r9.getFragment()));
        if (validateChallengeParam(r1) == true) goto L11;
        super.onComplete(r8, null, new FacebookException("Invalid state parameter"));
        return;
    L11:
        String r10 = r1.getString("error");
        if (r10 != null) goto L14;
        r10 = r1.getString("error_type");
    L14:
        String r2 = r1.getString("error_msg");
        if (r2 != null) goto L17;
        r2 = r1.getString("error_message");
    L17:
        if (r2 != null) goto L19;
        r2 = r1.getString("error_description");
    L19:
        String r3 = r1.getString("error_code");
        if (r3 != null) goto L48;
    L25:
        int r4 = -1;
    L27:
        if (z0.e0(r10) == true) goto L29;
    L36:
        if (r10 == null) goto L43;
        if (Intrinsics.c(r10, "access_denied") == false) goto L40;
    L41:
        FacebookException r11 = new FacebookOperationCanceledException();
    L46:
        super.onComplete(r8, null, r11);
        return;
    L40:
        if (Intrinsics.c(r10, "OAuthAccessDeniedException") == true) goto L41;
    L43:
        if (r4 != 4201) goto L45;
        r11 = new FacebookOperationCanceledException();
        goto L46
    L45:
        r11 = new FacebookServiceException(new FacebookRequestError(r4, r10, r2), r2);
        goto L46
    L29:
        if (z0.e0(r2) == false) goto L36;
        if (r4 != (-1)) goto L36;
        if (r1.containsKey("access_token") == false) goto L35;
        super.onComplete(r8, r1, null);
        return;
    L35:
        com.facebook.w.u().execute(new com.facebook.login.a(this, r8, r1));
        return;
    L48:
        r4 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L24
    L6:
        if (kotlin.text.h.P(r7, super.getRedirectUrl(), false, 2, null) == true) goto L7;
    }

    /* JADX INFO: renamed from: onCustomTabComplete$lambda-0, reason: not valid java name */
    private static final void m15onCustomTabComplete$lambda0(CustomTabLoginMethodHandler r1, LoginClient.Request r2, Bundle r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$request");
        Intrinsics.checkNotNullParameter(r3, "$values");
        r1.onComplete(r2, r1.processCodeExchange(r2, r3), null);     // Catch: FacebookException -> L5
        return;
    L5:
        e = move-exception;
        r1.onComplete(r2, null, e);
    }

    private final boolean validateChallengeParam(Bundle r3) {
        String r4 = r3.getString("state");     // Catch: JSONException -> L8
        if (r4 != null) goto L6;
        return false;
    L6:
        return Intrinsics.c(new JSONObject(r4).getString("7_challenge"), this.expectedChallenge);
    L11:
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    protected String getRedirectUrl() {
        return this.validRedirectURI;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    @Nullable
    protected String getSSODevice() {
        return "chrome_custom_tab";
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean onActivityResult(int r5, int r6, @Nullable Intent r7) {
        if (r7 == null) goto L9;
        if (r7.getBooleanExtra(CustomTabMainActivity.k, false) == false) goto L9;
        return super.onActivityResult(r5, r6, r7);
    L9:
        if (r5 != 1) goto L11;
        LoginClient.Request r8 = getLoginClient().getPendingRequest();
        if (r8 != null) goto L15;
        return false;
    L15:
        String r3 = null;
        if (r6 != (-1)) goto L21;
        if (r7 == null) goto L19;
        r3 = r7.getStringExtra(CustomTabMainActivity.h);
    L19:
        onCustomTabComplete(r3, r8);
        return true;
    L21:
        super.onComplete(r8, null, new FacebookOperationCanceledException());
        return false;
    L11:
        return super.onActivityResult(r5, r6, r7);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void putChallengeParam(@NotNull JSONObject r3) throws JSONException {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        r3.put("7_challenge", this.expectedChallenge);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request r8) {
        Intrinsics.checkNotNullParameter(r8, "request");
        LoginClient r0 = getLoginClient();
        if (getRedirectUrl().length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        return 0;
    L8:
        Bundle r2 = addExtraParameters(getParameters(r8), r8);
        if (calledThroughLoggedOutAppSwitch == false) goto L12;
        r2.putString("cct_over_app_switch", "1");
    L12:
        if (com.facebook.w.q == true) goto L14;
    L18:
        FragmentActivity r4 = r0.getActivity();
        if (r4 != null) goto L21;
        return 0;
    L21:
        Intent r3 = new Intent(r4, CustomTabMainActivity.class);
        r3.putExtra(CustomTabMainActivity.d, "oauth");
        r3.putExtra(CustomTabMainActivity.f, r2);
        r3.putExtra(CustomTabMainActivity.g, getChromePackage());
        r3.putExtra(CustomTabMainActivity.i, r8.getLoginTargetApp().toString());
        Fragment r9 = r0.getFragment();
        if (r9 == null) goto L25;
        r9.startActivityForResult(r3, 1);
    L25:
        return 1;
    L14:
        if (r8.isInstagramLogin() == false) goto L16;
        com.facebook.login.b.a r5 = com.facebook.login.b.c;
        Uri r6 = i0.c.a("oauth", r2);
    L17:
        r5.c(r6);
        goto L18
    L16:
        r5 = com.facebook.login.b.c;
        r6 = com.facebook.internal.d.b.a("oauth", r2);
        goto L17
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        super.writeToParcel(r2, r3);
        r2.writeString(this.expectedChallenge);
    }
}
