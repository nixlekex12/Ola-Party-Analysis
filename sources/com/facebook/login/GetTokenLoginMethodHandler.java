package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.internal.r0;
import com.facebook.internal.z0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @Nullable
    private j getTokenClient;

    @NotNull
    private final String nameForLogging;

    @Metadata
    public static final class a implements Parcelable.Creator<GetTokenLoginMethodHandler> {
        a() {
        }

        @NotNull
        public GetTokenLoginMethodHandler a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new GetTokenLoginMethodHandler(r2);
        }

        @NotNull
        public GetTokenLoginMethodHandler[] b(int r1) {
            return new GetTokenLoginMethodHandler[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GetTokenLoginMethodHandler createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GetTokenLoginMethodHandler[] newArray(int r1) {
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

    @Metadata
    public static final class c implements z0.a {
        final /* synthetic */ Bundle a;
        final /* synthetic */ GetTokenLoginMethodHandler b;
        final /* synthetic */ LoginClient.Request c;

        c(Bundle r1, GetTokenLoginMethodHandler r2, LoginClient.Request r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.facebook.internal.z0.a
        public void a(@Nullable JSONObject r9) {
            Bundle r0 = this.a;     // Catch: JSONException -> L8
            if (r9 != null) goto L5;
            String r10 = null;
        L6:
            r0.putString("com.facebook.platform.extra.USER_ID", r10);     // Catch: JSONException -> L8
            this.b.onComplete(this.c, this.a);     // Catch: JSONException -> L8
            return;
        L5:
            r10 = r9.getString("id");     // Catch: JSONException -> L8
        L8:
            e = move-exception;
            this.b.getLoginClient().complete(LoginClient.Result.b.e(LoginClient.Result.Companion, this.b.getLoginClient().getPendingRequest(), "Caught exception", e.getMessage(), null, 8, null));
        }

        @Override // com.facebook.internal.z0.a
        public void b(@Nullable FacebookException r9) {
            LoginClient r0 = this.b.getLoginClient();
            LoginClient.Result.b r1 = LoginClient.Result.Companion;
            LoginClient.Request r2 = this.b.getLoginClient().getPendingRequest();
            if (r9 != null) goto L5;
            String r10 = null;
        L6:
            r0.complete(LoginClient.Result.b.e(r1, r2, "Caught exception", r10, null, 8, null));
            return;
        L5:
            r10 = r9.getMessage();
            goto L6
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    public GetTokenLoginMethodHandler(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        super(r2);
        this.nameForLogging = "get_token";
    }

    public GetTokenLoginMethodHandler(@NotNull LoginClient r2) {
        Intrinsics.checkNotNullParameter(r2, "loginClient");
        super(r2);
        this.nameForLogging = "get_token";
    }

    public static /* synthetic */ void a(GetTokenLoginMethodHandler r0, LoginClient.Request r1, Bundle r2) {
        m16tryAuthorize$lambda1(r0, r1, r2);
    }

    /* JADX INFO: renamed from: tryAuthorize$lambda-1, reason: not valid java name */
    private static final void m16tryAuthorize$lambda1(GetTokenLoginMethodHandler r1, LoginClient.Request r2, Bundle r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$request");
        r1.getTokenCompleted(r2, r3);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public void cancel() {
        j r0 = this.getTokenClient;
        if (r0 == null) goto L7;
        r0.b();
        r0.g(null);
        this.getTokenClient = null;
        return;
    }

    public final void complete(@NotNull LoginClient.Request r3, @NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        Intrinsics.checkNotNullParameter(r4, "result");
        String r0 = r4.getString("com.facebook.platform.extra.USER_ID");
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L15;
        getLoginClient().notifyBackgroundProcessingStart();
        String r2 = r4.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (r2 == null) goto L14;
        z0 r5 = z0.a;
        z0.H(r2, new c(r4, this, r3));
        return;
    L14:
        throw new IllegalStateException("Required value was null.".toString());
    L15:
        onComplete(r3, r4);
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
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

    public final void getTokenCompleted(@NotNull LoginClient.Request r6, @Nullable Bundle r7) {
        Intrinsics.checkNotNullParameter(r6, "request");
        j r0 = this.getTokenClient;
        if (r0 == null) goto L6;
        r0.g(null);
    L6:
        this.getTokenClient = null;
        getLoginClient().notifyBackgroundProcessingStop();
        if (r7 == null) goto L23;
        List r1 = r7.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        if (r1 != null) goto L11;
        r1 = kotlin.collections.r.m();
    L11:
        Set<String> r2 = r6.getPermissions();
        if (r2 != null) goto L14;
        r2 = s0.d();
    L14:
        String r3 = r7.getString("com.facebook.platform.extra.ID_TOKEN");
        if (r2.contains("openid") == false) goto L26;
        if (r3 != null) goto L18;
    L21:
        boolean r4 = true;
    L22:
        if (r4 == false) goto L26;
    L18:
        if (r3.length() == 0) goto L21;
        r4 = false;
    L26:
        if (r1.containsAll(r2) == false) goto L29;
        complete(r6, r7);
        return;
    L29:
        HashSet r8 = new HashSet();
        Iterator<String> r5 = r2.iterator();
    L31:
        if (r5.hasNext() == false) goto L36;
        String r9 = r5.next();
        if (r1.contains(r9) == true) goto L31;
        r8.add(r9);
        goto L31
    L36:
        if ((!r8.isEmpty()) == false) goto L38;
        addLoggingExtra("new_permissions", TextUtils.join(",", r8));
    L38:
        r6.setPermissions(r8);
    L23:
        getLoginClient().tryNextHandler();
    }

    public final void onComplete(@NotNull LoginClient.Request r8, @NotNull Bundle r9) {
        Intrinsics.checkNotNullParameter(r8, "request");
        Intrinsics.checkNotNullParameter(r9, "result");
        LoginMethodHandler.a r0 = LoginMethodHandler.Companion;     // Catch: FacebookException -> L5
        AccessToken r1 = r0.a(r9, AccessTokenSource.FACEBOOK_APPLICATION_SERVICE, r8.getApplicationId());     // Catch: FacebookException -> L5
        AuthenticationToken r10 = r0.c(r9, r8.getNonce());     // Catch: FacebookException -> L5
        LoginClient.Result r11 = LoginClient.Result.Companion.b(r8, r1, r10);     // Catch: FacebookException -> L5
    L7:
        getLoginClient().completeAndValidate(r11);
        return;
    L5:
        e = move-exception;
        r11 = LoginClient.Result.b.e(LoginClient.Result.Companion, getLoginClient().getPendingRequest(), null, e.getMessage(), null, 8, null);
        goto L7
    }

    @Override // com.facebook.login.LoginMethodHandler
    public int tryAuthorize(@NotNull final LoginClient.Request r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        Context r1 = getLoginClient().getActivity();
        if (r1 != null) goto L5;
        r1 = com.facebook.w.l();
    L5:
        j r0 = new j(r1, r3);
        this.getTokenClient = r0;
        if (Intrinsics.c(Boolean.valueOf(r0.h()), Boolean.FALSE) == false) goto L9;
        return 0;
    L9:
        getLoginClient().notifyBackgroundProcessingStart();
        r0.b r2 = new k(this, r3);
        j r4 = this.getTokenClient;
        if (r4 == null) goto L15;
        r4.g(r2);
        return 1;
    L15:
        return 1;
    }
}
