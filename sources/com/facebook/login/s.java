package com.facebook.login;

import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.a1;
import com.facebook.internal.c0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.s0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class s {

    @NotNull
    public static final b j = null;

    @NotNull
    private static final Set<String> k = null;

    @NotNull
    private static final String l = null;
    private static volatile s m;

    @NotNull
    private LoginBehavior a;

    @NotNull
    private DefaultAudience b;

    @NotNull
    private final SharedPreferences c;

    @NotNull
    private String d;

    @Nullable
    private String e;
    private boolean f;

    @NotNull
    private LoginTargetApp g;
    private boolean h;
    private boolean i;

    @Metadata
    private static final class a implements x {

        @NotNull
        private final Activity a;

        public a(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            this.a = r2;
        }

        @Override // com.facebook.login.x
        @NotNull
        public Activity getActivityContext() {
            return this.a;
        }

        @Override // com.facebook.login.x
        public void startActivityForResult(@NotNull Intent r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            getActivityContext().startActivityForResult(r2, r3);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Set a(b r0) {
            return r0.d();
        }

        private final Set<String> d() {
            return s0.h(new String[]{"ads_management", "create_event", "rsvp_event"});
        }

        @JvmStatic
        @VisibleForTesting
        @NotNull
        public final t b(@NotNull LoginClient.Request r3, @NotNull AccessToken r4, @Nullable AuthenticationToken r5) {
            Intrinsics.checkNotNullParameter(r3, "request");
            Intrinsics.checkNotNullParameter(r4, "newToken");
            Set<String> r0 = r3.getPermissions();
            Set r1 = kotlin.collections.r.Y0(kotlin.collections.r.e0(r4.getPermissions()));
            if (r3.isRerequest() == false) goto L5;
            r1.retainAll(r0);
        L5:
            Set r6 = kotlin.collections.r.Y0(kotlin.collections.r.e0(r0));
            r6.removeAll(r1);
            return new t(r4, r5, r1, r6);
        }

        @JvmStatic
        @NotNull
        public s c() {
            if (s.c() != null) goto L11;
            monitor-enter(this);
            s.h(new s());     // Catch: Throwable -> L8
            Unit r0 = Unit.a;     // Catch: Throwable -> L8
            monitor-exit(this);
        L8:
            th = move-exception;
            throw th;
        L11:
            s r1 = s.c();
            if (r1 == null) goto L14;
            return r1;
        L14:
            Intrinsics.x("instance");
            throw null;
        }

        @JvmStatic
        @RestrictTo
        public final boolean e(@Nullable String r5) {
            if (r5 != null) goto L5;
            return false;
        L5:
            if (kotlin.text.h.P(r5, "publish", false, 2, null) == false) goto L7;
        L10:
            return true;
        L7:
            if (kotlin.text.h.P(r5, "manage", false, 2, null) == true) goto L10;
            if (s.d().contains(r5) == true) goto L10;
            return false;
        }
    }

    @Metadata
    public final class c extends androidx.activity.result.contract.a<Collection<? extends String>, com.facebook.i.a> {

        @Nullable
        private com.facebook.i a;

        @Nullable
        private String b;
        final /* synthetic */ s c;

        public c(@Nullable s r2, @Nullable com.facebook.i r3, String r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @Override // androidx.activity.result.contract.a
        public /* bridge */ /* synthetic */ Intent a(Context r1, Collection<? extends String> r2) {
            return d(r1, r2);
        }

        @Override // androidx.activity.result.contract.a
        public /* bridge */ /* synthetic */ com.facebook.i.a c(int r1, Intent r2) {
            return e(r1, r2);
        }

        @NotNull
        public Intent d(@NotNull Context r9, @NotNull Collection<String> r10) {
            Intrinsics.checkNotNullParameter(r9, "context");
            Intrinsics.checkNotNullParameter(r10, "permissions");
            l r0 = new l(r10, null, 2, null);
            LoginClient.Request r7 = this.c.j(r0);
            String r11 = this.b;
            if (r11 == null) goto L6;
            r7.setAuthId(r11);
        L6:
            s.f(this.c, r9, r7);
            Intent r12 = this.c.l(r7);
            if (s.g(this.c, r12) == false) goto L9;
            return r12;
        L9:
            FacebookException r13 = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            s.e(this.c, r9, LoginClient.Result.Code.ERROR, null, r13, false, r7);
            throw r13;
        }

        @NotNull
        public com.facebook.i.a e(int r7, @Nullable Intent r8) {
            s.x(this.c, r7, r8, null, 4, null);
            int r0 = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
            com.facebook.i r1 = this.a;
            if (r1 == null) goto L7;
            r1.onActivityResult(r0, r7, r8);
        L7:
            return new com.facebook.i.a(r0, r7, r8);
        }

        public final void f(@Nullable com.facebook.i r1) {
            this.a = r1;
        }
    }

    @Metadata
    private static final class d implements x {

        @NotNull
        private final c0 a;

        @Nullable
        private final Activity b;

        public d(@NotNull c0 r2) {
            Intrinsics.checkNotNullParameter(r2, "fragment");
            this.a = r2;
            this.b = r2.a();
        }

        @Override // com.facebook.login.x
        @Nullable
        public Activity getActivityContext() {
            return this.b;
        }

        @Override // com.facebook.login.x
        public void startActivityForResult(@NotNull Intent r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            this.a.d(r2, r3);
        }
    }

    @Metadata
    private static final class e {

        @NotNull
        public static final e a = null;

        @Nullable
        private static p b;

        static {
            a = new e();
        }

        private e() {
        }

        @Nullable
        public final synchronized p a(@Nullable Context r3) {
            monitor-enter(this);
            if (r3 == null) goto L20;
        L8:
            if (r3 != null) goto L13;
            monitor-exit(this);
            return null;
        L13:
            if (b != null) goto L15;
            b = new p(r3, com.facebook.w.m());     // Catch: Throwable -> L6
        L15:
            p r4 = b;     // Catch: Throwable -> L6
            monitor-exit(this);
            return r4;
        L6:
            th = move-exception;
            throw th;
        L20:
            r3 = com.facebook.w.l();     // Catch: Throwable -> L6
            goto L8
        }
    }

    static {
        b r0 = new b(null);
        j = r0;
        k = b.a(r0);
        String r1 = s.class.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "LoginManager::class.java.toString()");
        l = r1;
    }

    public s() {
        this.a = LoginBehavior.NATIVE_WITH_FALLBACK;
        this.b = DefaultAudience.FRIENDS;
        this.d = "rerequest";
        this.g = LoginTargetApp.FACEBOOK;
        a1.o();
        SharedPreferences r0 = com.facebook.w.l().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.checkNotNullExpressionValue(r0, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.c = r0;
        if (com.facebook.w.q == true) goto L5;
        return;
    L5:
        if (com.facebook.internal.e.a() == null) goto L9;
        com.facebook.login.b r1 = new com.facebook.login.b();
        androidx.browser.customtabs.d.a(com.facebook.w.l(), "com.android.chrome", r1);
        androidx.browser.customtabs.d.b(com.facebook.w.l(), com.facebook.w.l().getPackageName());
        return;
    }

    private final boolean A(Intent r3) {
        if (com.facebook.w.l().getPackageManager().resolveActivity(r3, 0) == null) goto L6;
        return true;
    L6:
        return false;
    }

    private final void D(boolean r3) {
        SharedPreferences.Editor r0 = this.c.edit();
        r0.putBoolean("express_login_allowed", r3);
        r0.apply();
    }

    private final void K(x r9, LoginClient.Request r10) throws FacebookException {
        v(r9.getActivityContext(), r10);
        CallbackManagerImpl.b.c(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode(), new r(this));
        if (M(r9, r10) == false) goto L5;
        return;
    L5:
        FacebookException r0 = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        n(r9.getActivityContext(), LoginClient.Result.Code.ERROR, null, r0, false, r10);
        throw r0;
    }

    private static final boolean L(s r7, int r8, Intent r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        return x(r7, r8, r9, null, 4, null);
    }

    private final boolean M(x r3, LoginClient.Request r4) {
        Intent r5 = l(r4);
        if (A(r5) == true) goto L9;
        return false;
    L9:
        r3.startActivityForResult(r5, LoginClient.Companion.b());     // Catch: ActivityNotFoundException -> L8
        return true;
    L8:
        return false;
    }

    private final void N(Collection<String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Iterator<String> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        String r0 = r5.next();
        if (j.e(r0) == false) goto L6;
        throw new FacebookException("Cannot pass a publish or manage permission (" + r0 + ") to a request for read authorization");
    }

    public static /* synthetic */ boolean a(s r0, int r1, Intent r2) {
        return L(r0, r1, r2);
    }

    public static /* synthetic */ boolean b(s r0, com.facebook.l r1, int r2, Intent r3) {
        return z(r0, r1, r2, r3);
    }

    public static final /* synthetic */ s c() {
        return m;
    }

    public static final /* synthetic */ Set d() {
        return k;
    }

    public static final /* synthetic */ void e(s r0, Context r1, LoginClient.Result.Code r2, Map r3, Exception r4, boolean r5, LoginClient.Request r6) {
        r0.n(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void f(s r0, Context r1, LoginClient.Request r2) {
        r0.v(r1, r2);
    }

    public static final /* synthetic */ boolean g(s r0, Intent r1) {
        return r0.A(r1);
    }

    public static final /* synthetic */ void h(s r0) {
        m = r0;
    }

    private final void k(AccessToken r2, AuthenticationToken r3, LoginClient.Request r4, FacebookException r5, boolean r6, com.facebook.l<t> r7) {
        if (r2 == null) goto L4;
        AccessToken.Companion.p(r2);
        Profile.Companion.a();
    L4:
        if (r3 == null) goto L6;
        AuthenticationToken.Companion.b(r3);
    L6:
        if (r7 == null) goto L23;
        if (r2 == null) goto L10;
        if (r4 == null) goto L10;
        t r8 = j.b(r4, r2, r3);
    L11:
        if (r6 == true) goto L21;
        if (r8 != null) goto L14;
    L16:
        if (r5 == null) goto L18;
        r7.a(r5);
        return;
    L18:
        if (r2 == null) goto L25;
        if (r8 == null) goto L26;
        D(true);
        r7.onSuccess(r8);
        return;
    L26:
        return;
    L25:
        return;
    L14:
        if (r8.b().isEmpty() == false) goto L16;
    L21:
        r7.onCancel();
        return;
    L10:
        r8 = null;
        goto L11
    }

    @JvmStatic
    @NotNull
    public static s m() {
        return j.c();
    }

    private final void n(Context r9, LoginClient.Result.Code r10, Map<String, String> r11, Exception r12, boolean r13, LoginClient.Request r14) {
        p r1 = e.a.a(r9);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r14 != null) goto L7;
        p.k(r1, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
        return;
    L7:
        HashMap r3 = new HashMap();
        if (r13 == false) goto L10;
        String r15 = "1";
    L11:
        r3.put("try_login_activity", r15);
        String r2 = r14.getAuthId();
        if (r14.isFamilyLogin() == false) goto L14;
        String r16 = "foa_mobile_login_complete";
    L15:
        r1.f(r2, r3, r10, r11, r12, r16);
        return;
    L14:
        r16 = "fb_mobile_login_complete";
        goto L15
    L10:
        r15 = "0";
        goto L11
    }

    private final void v(Context r2, LoginClient.Request r3) {
        p r4 = e.a.a(r2);
        if (r4 == null) goto L11;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isFamilyLogin() == false) goto L8;
        String r0 = "foa_mobile_login_start";
    L9:
        r4.i(r3, r0);
        return;
    L8:
        r0 = "fb_mobile_login_start";
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean x(s r0, int r1, Intent r2, com.facebook.l r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L7;
        r3 = null;
    L7:
        return r0.w(r1, r2, r3);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
    }

    private static final boolean z(s r1, com.facebook.l r2, int r3, Intent r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        return r1.w(r3, r4, r2);
    }

    @NotNull
    public final s B(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "authType");
        this.d = r2;
        return this;
    }

    @NotNull
    public final s C(@NotNull DefaultAudience r2) {
        Intrinsics.checkNotNullParameter(r2, "defaultAudience");
        this.b = r2;
        return this;
    }

    @NotNull
    public final s E(boolean r1) {
        this.h = r1;
        return this;
    }

    @NotNull
    public final s F(@NotNull LoginBehavior r2) {
        Intrinsics.checkNotNullParameter(r2, "loginBehavior");
        this.a = r2;
        return this;
    }

    @NotNull
    public final s G(@NotNull LoginTargetApp r2) {
        Intrinsics.checkNotNullParameter(r2, "targetApp");
        this.g = r2;
        return this;
    }

    @NotNull
    public final s H(@Nullable String r1) {
        this.e = r1;
        return this;
    }

    @NotNull
    public final s I(boolean r1) {
        this.f = r1;
        return this;
    }

    @NotNull
    public final s J(boolean r1) {
        this.i = r1;
        return this;
    }

    @JvmOverloads
    @NotNull
    public final c i(@Nullable com.facebook.i r2, @Nullable String r3) {
        return new c(this, r2, r3);
    }

    @NotNull
    protected LoginClient.Request j(@NotNull l r15) {
        Intrinsics.checkNotNullParameter(r15, "loginConfig");
        CodeChallengeMethod r0 = CodeChallengeMethod.S256;
        w r1 = w.a;     // Catch: FacebookException -> L5
        String r2 = w.b(r15.a(), r0);     // Catch: FacebookException -> L5
    L6:
        String r12 = r2;
        LoginBehavior r3 = this.a;
        Set r4 = kotlin.collections.r.Z0(r15.c());
        DefaultAudience r5 = this.b;
        String r6 = this.d;
        String r7 = com.facebook.w.m();
        String r8 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r8, "randomUUID().toString()");
        LoginTargetApp r9 = this.g;
        String r10 = r15.b();
        String r11 = r15.a();
        LoginClient.Request r13 = new LoginClient.Request(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r0);
        r13.setRerequest(AccessToken.Companion.k());
        r13.setMessengerPageId(this.e);
        r13.setResetMessengerState(this.f);
        r13.setFamilyLogin(this.h);
        r13.setShouldSkipAccountDeduplication(this.i);
        return r13;
    L5:
        r0 = CodeChallengeMethod.PLAIN;
        r2 = r15.a();
        goto L6
    }

    @NotNull
    protected Intent l(@NotNull LoginClient.Request r5) {
        Intrinsics.checkNotNullParameter(r5, "request");
        Intent r1 = new Intent();
        r1.setClass(com.facebook.w.l(), FacebookActivity.class);
        r1.setAction(r5.getLoginBehavior().toString());
        Bundle r2 = new Bundle();
        r2.putParcelable("request", r5);
        r1.putExtra("com.facebook.LoginFragment:Request", r2);
        return r1;
    }

    public final void o(@NotNull Activity r3, @NotNull l r4) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        Intrinsics.checkNotNullParameter(r4, "loginConfig");
        if ((r3 instanceof androidx.activity.result.c) == false) goto L5;
        Log.w(l, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
    L5:
        LoginClient.Request r5 = j(r4);
        K(new a(r3), r5);
    }

    public final void p(@NotNull Activity r4, @Nullable Collection<String> r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        LoginClient.Request r7 = j(new l(r5, null, 2, null));
        if (r6 == null) goto L5;
        r7.setAuthId(r6);
    L5:
        K(new a(r4), r7);
    }

    public final void q(@NotNull Fragment r2, @Nullable Collection<String> r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        s(new c0(r2), r3, r4);
    }

    public final void r(@NotNull androidx.fragment.app.Fragment r2, @Nullable Collection<String> r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        s(new c0(r2), r3, r4);
    }

    public final void s(@NotNull c0 r4, @Nullable Collection<String> r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "fragment");
        LoginClient.Request r7 = j(new l(r5, null, 2, null));
        if (r6 == null) goto L5;
        r7.setAuthId(r6);
    L5:
        K(new d(r4), r7);
    }

    public final void t(@NotNull Activity r4, @Nullable Collection<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        N(r5);
        o(r4, new l(r5, null, 2, null));
    }

    public void u() {
        AccessToken.Companion.p(null);
        AuthenticationToken.Companion.b(null);
        Profile.Companion.c(null);
        D(false);
    }

    @JvmOverloads
    @VisibleForTesting
    public boolean w(int r16, @Nullable Intent r17, @Nullable com.facebook.l<t> r18) {
        LoginClient.Result.Code r2 = LoginClient.Result.Code.ERROR;
        FacebookException r4 = null;
        boolean r5 = false;
        if (r17 == null) goto L16;
        r17.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
        LoginClient.Result r1 = (LoginClient.Result) r17.getParcelableExtra("com.facebook.LoginFragment:Result");
        if (r1 == null) goto L18;
        LoginClient.Request r3 = r1.request;
        LoginClient.Result.Code r6 = r1.code;
        if (r16 == (-1)) goto L12;
        if (r16 == 0) goto L10;
        AccessToken r0 = null;
        AuthenticationToken r7 = null;
    L15:
        Map<String, String> r8 = r1.loggingExtras;
        boolean r13 = r5;
        AuthenticationToken r9 = r7;
        LoginClient.Result.Code r10 = r6;
    L19:
        if (r4 != null) goto L23;
        if (r0 != null) goto L23;
        if (r13 == true) goto L23;
        r4 = new FacebookException("Unexpected call to LoginManager.onActivityResult");
    L23:
        FacebookException r12 = r4;
        LoginClient.Request r11 = r3;
        n(null, r10, r8, r12, true, r11);
        k(r0, r9, r11, r12, r13, r18);
        return true;
    L10:
        r0 = null;
        r7 = null;
        r5 = true;
        goto L15
    L12:
        if (r6 != LoginClient.Result.Code.SUCCESS) goto L14;
        r0 = r1.token;
        r7 = r1.authenticationToken;
        goto L15
    L14:
        r7 = null;
        r4 = new FacebookAuthorizationException(r1.errorMessage);
        r0 = null;
    L18:
        r10 = r2;
        r0 = null;
        r9 = null;
        r3 = null;
        r8 = null;
        r13 = false;
        goto L19
    L16:
        if (r16 != 0) goto L18;
        r10 = LoginClient.Result.Code.CANCEL;
        r0 = null;
        r9 = null;
        r3 = null;
        r8 = null;
        r13 = true;
        goto L19
    }

    public final void y(@Nullable com.facebook.i r3, @Nullable final com.facebook.l<t> r4) {
        if ((r3 instanceof CallbackManagerImpl) == false) goto L7;
        ((CallbackManagerImpl) r3).b(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode(), new q(this, r4));
        return;
    L7:
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }
}
