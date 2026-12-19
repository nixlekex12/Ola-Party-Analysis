package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.internal.e1;
import com.facebook.internal.z0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private String e2e;

    @Nullable
    private e1 loginDialog;

    @NotNull
    private final String nameForLogging;

    @NotNull
    private final AccessTokenSource tokenSource;

    @Metadata
    public final class a extends e1.a {

        @NotNull
        private String h;

        @NotNull
        private LoginBehavior i;

        @NotNull
        private LoginTargetApp j;
        private boolean k;
        private boolean l;
        public String m;
        public String n;
        final /* synthetic */ WebViewLoginMethodHandler o;

        public a(@NotNull WebViewLoginMethodHandler r2, @NotNull Context r3, @NotNull String r4, Bundle r5) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "applicationId");
            Intrinsics.checkNotNullParameter(r5, "parameters");
            this.o = r2;
            super(r3, r4, "oauth", r5);
            this.h = "fbconnect://success";
            this.i = LoginBehavior.NATIVE_WITH_FALLBACK;
            this.j = LoginTargetApp.FACEBOOK;
        }

        @Override // com.facebook.internal.e1.a
        @NotNull
        public e1 a() {
            Bundle r3 = f();
            if (r3 == null) goto L21;
            r3.putString("redirect_uri", this.h);
            r3.putString("client_id", c());
            r3.putString("e2e", j());
            if (this.j != LoginTargetApp.INSTAGRAM) goto L7;
            String r0 = "token,signed_request,graph_domain,granted_scopes";
        L8:
            r3.putString("response_type", r0);
            r3.putString("return_scopes", "true");
            r3.putString("auth_type", i());
            r3.putString("login_behavior", this.i.name());
            if (this.k == false) goto L12;
            r3.putString("fx_app", this.j.toString());
        L12:
            if (this.l == false) goto L14;
            r3.putString("skip_dedupe", "true");
        L14:
            e1.b r1 = e1.n;
            Context r2 = d();
            if (r2 == null) goto L19;
            return r1.d(r2, "oauth", r3, g(), this.j, e());
        L19:
            throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
        L7:
            r0 = "token,signed_request,graph_domain";
            goto L8
        L21:
            throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
        }

        @NotNull
        public final String i() {
            String r0 = this.n;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("authType");
            throw null;
        }

        @NotNull
        public final String j() {
            String r0 = this.m;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("e2e");
            throw null;
        }

        @NotNull
        public final a k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "authType");
            l(r2);
            return this;
        }

        public final void l(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.n = r2;
        }

        @NotNull
        public final a m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "e2e");
            n(r2);
            return this;
        }

        public final void n(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.m = r2;
        }

        @NotNull
        public final a o(boolean r1) {
            this.k = r1;
            return this;
        }

        @NotNull
        public final a p(boolean r1) {
            if (r1 == false) goto L4;
            String r2 = "fbconnect://chrome_os_success";
        L5:
            this.h = r2;
            return this;
        L4:
            r2 = "fbconnect://success";
            goto L5
        }

        @NotNull
        public final a q(@NotNull LoginBehavior r2) {
            Intrinsics.checkNotNullParameter(r2, "loginBehavior");
            this.i = r2;
            return this;
        }

        @NotNull
        public final a r(@NotNull LoginTargetApp r2) {
            Intrinsics.checkNotNullParameter(r2, "targetApp");
            this.j = r2;
            return this;
        }

        @NotNull
        public final a s(boolean r1) {
            this.l = r1;
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<WebViewLoginMethodHandler> {
        b() {
        }

        @NotNull
        public WebViewLoginMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new WebViewLoginMethodHandler(r2);
        }

        @NotNull
        public WebViewLoginMethodHandler[] b(int r1) {
            return new WebViewLoginMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ WebViewLoginMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ WebViewLoginMethodHandler[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class d implements e1.e {
        final /* synthetic */ WebViewLoginMethodHandler a;
        final /* synthetic */ LoginClient.Request b;

        d(WebViewLoginMethodHandler r1, LoginClient.Request r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.facebook.internal.e1.e
        public void a(@Nullable Bundle r3, @Nullable FacebookException r4) {
            this.a.onWebDialogComplete(this.b, r3, r4);
        }
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public WebViewLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.nameForLogging = "web_view";
        this.tokenSource = AccessTokenSource.WEB_VIEW;
        this.e2e = r2.readString();
    }

    public WebViewLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "web_view";
        this.tokenSource = AccessTokenSource.WEB_VIEW;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void cancel() {
        e1 r0 = this.loginDialog;
        if (r0 == null) goto L9;
        if (r0 == null) goto L7;
        r0.cancel();
    L7:
        this.loginDialog = null;
        return;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getE2e() {
        return this.e2e;
    }

    @Nullable
    public final e1 getLoginDialog() {
        return this.loginDialog;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    @NotNull
    public AccessTokenSource getTokenSource() {
        return this.tokenSource;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean needsInternetPermission() {
        return true;
    }

    public final void onWebDialogComplete(@NotNull LoginClient.Request r2, @Nullable Bundle r3, @Nullable FacebookException r4) {
        Intrinsics.checkNotNullParameter(r2, "request");
        super.onComplete(r2, r3, r4);
    }

    public final void setE2e(@Nullable String r1) {
        this.e2e = r1;
    }

    public final void setLoginDialog(@Nullable e1 r1) {
        this.loginDialog = r1;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull LoginClient.Request r7) {
        Intrinsics.checkNotNullParameter(r7, "request");
        Bundle r0 = getParameters(r7);
        d r1 = new d(this, r7);
        String r2 = LoginClient.Companion.a();
        this.e2e = r2;
        addLoggingExtra("e2e", r2);
        FragmentActivity r3 = getLoginClient().getActivity();
        if (r3 != null) goto L6;
        return 0;
    L6:
        boolean r4 = z0.Y(r3);
        a r5 = new a(this, r3, r7.getApplicationId(), r0);
        String r6 = this.e2e;
        if (r6 == null) goto L11;
        this.loginDialog = r5.m(r6).p(r4).k(r7.getAuthType()).q(r7.getLoginBehavior()).r(r7.getLoginTargetApp()).o(r7.isFamilyLogin()).s(r7.shouldSkipAccountDeduplication()).h(r1).a();
        com.facebook.internal.l r8 = new com.facebook.internal.l();
        r8.setRetainInstance(true);
        r8.h(this.loginDialog);
        r8.show(r3.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        super.writeToParcel(r2, r3);
        r2.writeString(this.e2e);
    }
}
