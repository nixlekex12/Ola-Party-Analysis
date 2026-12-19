package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f {

    @NotNull
    public static final a f = null;

    @Nullable
    private static f g;

    @NotNull
    private final androidx.localbroadcastmanager.content.a a;

    @NotNull
    private final com.facebook.a b;

    @Nullable
    private AccessToken c;

    @NotNull
    private final AtomicBoolean d;

    @NotNull
    private Date e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ GraphRequest a(a r0, AccessToken r1, GraphRequest.b r2) {
            return r0.c(r1, r2);
        }

        public static final /* synthetic */ GraphRequest b(a r0, AccessToken r1, GraphRequest.b r2) {
            return r0.d(r1, r2);
        }

        private final GraphRequest c(AccessToken r5, GraphRequest.b r6) {
            e r0 = f(r5);
            Bundle r1 = new Bundle();
            r1.putString("grant_type", r0.a());
            r1.putString("client_id", r5.getApplicationId());
            r1.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest r7 = GraphRequest.n.x(r5, r0.b(), r6);
            r7.J(r1);
            r7.I(HttpMethod.GET);
            return r7;
        }

        private final GraphRequest d(AccessToken r4, GraphRequest.b r5) {
            Bundle r0 = new Bundle();
            r0.putString("fields", "permission,status");
            GraphRequest r6 = GraphRequest.n.x(r4, "me/permissions", r5);
            r6.J(r0);
            r6.I(HttpMethod.GET);
            return r6;
        }

        private final e f(AccessToken r2) {
            String r3 = r2.getGraphDomain();
            if (r3 != null) goto L6;
            r3 = "facebook";
        L6:
            if (Intrinsics.c(r3, "instagram") == false) goto L9;
            return new c();
        L9:
            return new b();
        }

        @JvmStatic
        @NotNull
        public final f e() {
            f r0 = f.e();
            if (r0 != null) goto L14;
            monitor-enter(this);
            f r1 = f.e();     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            androidx.localbroadcastmanager.content.a r2 = androidx.localbroadcastmanager.content.a.b(w.l());     // Catch: Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r2, "getInstance(applicationContext)");     // Catch: Throwable -> L11
            f r3 = new f(r2, new com.facebook.a());     // Catch: Throwable -> L11
            f.f(r3);     // Catch: Throwable -> L11
            r1 = r3;
        L9:
            monitor-exit(this);
            return r1;
        L11:
            th = move-exception;
            throw th;
        L14:
            return r0;
        }
    }

    @Metadata
    public static final class b implements e {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        public b() {
            this.a = "oauth/access_token";
            this.b = "fb_extend_sso_token";
        }

        @Override // com.facebook.f.e
        @NotNull
        public String a() {
            return this.b;
        }

        @Override // com.facebook.f.e
        @NotNull
        public String b() {
            return this.a;
        }
    }

    @Metadata
    public static final class c implements e {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        public c() {
            this.a = "refresh_access_token";
            this.b = "ig_refresh_token";
        }

        @Override // com.facebook.f.e
        @NotNull
        public String a() {
            return this.b;
        }

        @Override // com.facebook.f.e
        @NotNull
        public String b() {
            return this.a;
        }
    }

    @Metadata
    private static final class d {

        @Nullable
        private String a;
        private int b;
        private int c;

        @Nullable
        private Long d;

        @Nullable
        private String e;

        public d() {
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        @Nullable
        public final Long b() {
            return this.d;
        }

        public final int c() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }

        @Nullable
        public final String e() {
            return this.e;
        }

        public final void f(@Nullable String r1) {
            this.a = r1;
        }

        public final void g(@Nullable Long r1) {
            this.d = r1;
        }

        public final void h(int r1) {
            this.b = r1;
        }

        public final void i(int r1) {
            this.c = r1;
        }

        public final void j(@Nullable String r1) {
            this.e = r1;
        }
    }

    @Metadata
    public interface e {
        @NotNull
        String a();

        @NotNull
        String b();
    }

    static {
        f = new a(null);
    }

    public f(@NotNull androidx.localbroadcastmanager.content.a r3, @NotNull com.facebook.a r4) {
        Intrinsics.checkNotNullParameter(r3, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(r4, "accessTokenCache");
        this.a = r3;
        this.b = r4;
        this.d = new AtomicBoolean(false);
        this.e = new Date(0);
    }

    public static /* synthetic */ void a(f r0, AccessToken.b r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void b(d r0, GraphResponse r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(d r0, AccessToken r1, AccessToken.b r2, AtomicBoolean r3, Set r4, Set r5, Set r6, f r7, b0 r8) {
        p(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void d(AtomicBoolean r0, Set r1, Set r2, Set r3, GraphResponse r4) {
        n(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ f e() {
        return g;
    }

    public static final /* synthetic */ void f(f r0) {
        g = r0;
    }

    private static final void l(f r1, AccessToken.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m(r2);
    }

    private final void m(final AccessToken.b r13) {
        final AccessToken r2 = i();
        if (r2 != null) goto L9;
        if (r13 == null) goto L16;
        r13.a(new FacebookException("No current access token to refresh"));
        return;
    L16:
        return;
    L9:
        if (this.d.compareAndSet(false, true) == true) goto L14;
        if (r13 == null) goto L17;
        r13.a(new FacebookException("Refresh already in progress"));
        return;
    L17:
        return;
    L14:
        this.e = new Date();
        final HashSet r5 = new HashSet();
        final HashSet r6 = new HashSet();
        final HashSet r7 = new HashSet();
        final AtomicBoolean r4 = new AtomicBoolean(false);
        final d r8 = new d();
        a r10 = f;
        b0 r9 = new b0(new GraphRequest[]{a.b(r10, r2, new com.facebook.c(r4, r5, r6, r7)), a.a(r10, r2, new com.facebook.d(r8))});
        r9.c(new com.facebook.e(r8, r2, r13, r4, r5, r6, r7, this));
        r9.g();
    }

    private static final void n(AtomicBoolean r6, Set r7, Set r8, Set r9, GraphResponse r10) {
        Intrinsics.checkNotNullParameter(r6, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(r7, "$permissions");
        Intrinsics.checkNotNullParameter(r8, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(r9, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(r10, "response");
        JSONObject r11 = r10.d();
        if (r11 != null) goto L5;
        return;
    L5:
        JSONArray r12 = r11.optJSONArray(RemoteMessageConst.DATA);
        if (r12 != null) goto L8;
        return;
    L8:
        r6.set(true);
        int r13 = 0;
        int r0 = r12.length();
        if (r0 <= 0) goto L39;
    L10:
        int r1 = r13 + 1;
        JSONObject r14 = r12.optJSONObject(r13);
        if (r14 == null) goto L36;
        String r2 = r14.optString("permission");
        String r15 = r14.optString("status");
        if (z0.e0(r2) == true) goto L36;
        if (z0.e0(r15) == true) goto L36;
        Intrinsics.checkNotNullExpressionValue(r15, "status");
        Locale r4 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r4, "US");
        String r16 = r15.toLowerCase(r4);
        Intrinsics.checkNotNullExpressionValue(r16, "(this as java.lang.String).toLowerCase(locale)");
        Intrinsics.checkNotNullExpressionValue(r16, "status");
        int r3 = r16.hashCode();
        if (r3 == (-1309235419)) goto L33;
        if (r3 == 280295099) goto L29;
        if (r3 == 568196142) goto L25;
    L34:
        Log.w("AccessTokenManager", Intrinsics.o("Unexpected status: ", r16));
        goto L36
    L25:
        if (r16.equals("declined") == false) goto L34;
        r8.add(r2);
        goto L36
    L29:
        if (r16.equals("granted") == false) goto L34;
        r7.add(r2);
        goto L36
    L33:
        if (r16.equals("expired") == false) goto L34;
        r9.add(r2);
    L36:
        if (r1 >= r0) goto L41;
        r13 = r1;
        goto L10
    L41:
        return;
    }

    private static final void o(d r2, GraphResponse r3) {
        Intrinsics.checkNotNullParameter(r2, "$refreshResult");
        Intrinsics.checkNotNullParameter(r3, "response");
        JSONObject r4 = r3.d();
        if (r4 != null) goto L5;
        return;
    L5:
        r2.f(r4.optString("access_token"));
        r2.h(r4.optInt("expires_at"));
        r2.i(r4.optInt("expires_in"));
        r2.g(Long.valueOf(r4.optLong("data_access_expiration_time")));
        r2.j(r4.optString("graph_domain", null));
    }

    private static final void p(d r29, AccessToken r30, AccessToken.b r31, AtomicBoolean r32, Set r33, Set r34, Set r35, f r36, b0 r37) {
        Intrinsics.checkNotNullParameter(r29, "$refreshResult");
        Intrinsics.checkNotNullParameter(r32, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(r33, "$permissions");
        Intrinsics.checkNotNullParameter(r34, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(r35, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(r36, "this$0");
        Intrinsics.checkNotNullParameter(r37, "it");
        String r0 = r29.a();
        int r8 = r29.c();
        Long r9 = r29.b();
        String r10 = r29.e();
        a r13 = f;     // Catch: Throwable -> L62
        if (r13.e().i() == null) goto L57;
        AccessToken r14 = r13.e().i();     // Catch: Throwable -> L62
        if (r14 != null) goto L8;
        String r15 = null;
    L10:
        if (r15 != r30.getUserId()) goto L57;
        if (r32.get() == true) goto L21;
        if (r0 != null) goto L21;
        if (r8 != 0) goto L21;
        if (r31 == null) goto L19;
        r31.a(new FacebookException("Failed to refresh access token"));     // Catch: Throwable -> L62
    L19:
        r36.d.set(false);
        return;
    L21:
        Date r11 = r30.getExpires();     // Catch: Throwable -> L62
        if (r29.c() == 0) goto L25;
        r11 = new Date(((long) r29.c()) * 1000);     // Catch: Throwable -> L62
    L27:
        Date r25 = r11;
        if (r0 != null) goto L30;
        r0 = r30.getToken();     // Catch: Throwable -> L62
    L30:
        String r18 = r0;
        String r19 = r30.getApplicationId();     // Catch: Throwable -> L62
        String r20 = r30.getUserId();     // Catch: Throwable -> L62
        if (r32.get() == false) goto L33;
        Set r21 = r33;
    L35:
        if (r32.get() == false) goto L37;
        Set r22 = r34;
    L39:
        if (r32.get() == false) goto L41;
        Set r23 = r35;
    L42:
        AccessTokenSource r24 = r30.getSource();     // Catch: Throwable -> L62
        Date r26 = new Date();     // Catch: Throwable -> L62
        if (r9 == null) goto L45;
        Date r1 = new Date(r9.longValue() * 1000);     // Catch: Throwable -> L62
    L46:
        Date r27 = r1;
        if (r10 != null) goto L49;
        r10 = r30.getGraphDomain();     // Catch: Throwable -> L62
    L49:
        AccessToken r3 = new AccessToken(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r10);     // Catch: Throwable -> L62
        r13.e().r(r3);     // Catch: Throwable -> L55
        r36.d.set(false);
        if (r31 == null) goto L72;
        r31.b(r3);
        return;
    L72:
        return;
    L55:
        th = th;
        AccessToken r12 = r3;
    L64:
        r36.d.set(false);
        if (r31 == null) goto L68;
        if (r12 == null) goto L68;
        r31.b(r12);
    L68:
        throw th;
    L45:
        r1 = r30.getDataAccessExpirationTime();     // Catch: Throwable -> L62
        goto L46
    L41:
        r23 = r30.getExpiredPermissions();     // Catch: Throwable -> L62
        goto L42
    L37:
        r22 = r30.getDeclinedPermissions();     // Catch: Throwable -> L62
        goto L39
    L33:
        r21 = r30.getPermissions();     // Catch: Throwable -> L62
        goto L35
    L25:
        if (r29.d() == 0) goto L27;
        long r16 = new Date().getTime();     // Catch: Throwable -> L62
        r11 = new Date((((long) r29.d()) * 1000) + r16);     // Catch: Throwable -> L62
        goto L27
    L8:
        r15 = r14.getUserId();     // Catch: Throwable -> L62
    L57:
        if (r31 == null) goto L60;
        r31.a(new FacebookException("No current access token to refresh"));     // Catch: Throwable -> L62
    L60:
        r36.d.set(false);
        return;
    L62:
        th = th;
        r12 = null;
        goto L64
    }

    private final void q(AccessToken r4, AccessToken r5) {
        Intent r0 = new Intent(w.l(), CurrentAccessTokenExpirationBroadcastReceiver.class);
        r0.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        r0.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", r4);
        r0.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", r5);
        this.a.d(r0);
    }

    private final void s(AccessToken r5, boolean r6) {
        AccessToken r0 = this.c;
        this.c = r5;
        this.d.set(false);
        this.e = new Date(0);
        if (r6 == false) goto L9;
        com.facebook.a r7 = this.b;
        if (r5 == null) goto L7;
        r7.g(r5);
        goto L9
    L7:
        r7.a();
        z0 r8 = z0.a;
        z0.i(w.l());
    L9:
        if (z0.e(r0, r5) == true) goto L12;
        q(r0, r5);
        t();
        return;
    }

    private final void t() {
        Context r0 = w.l();
        AccessToken.d r1 = AccessToken.Companion;
        AccessToken r2 = r1.i();
        AlarmManager r3 = (AlarmManager) r0.getSystemService("alarm");
        if (r1.k() == false) goto L20;
        if (r2 != null) goto L6;
        Date r4 = null;
    L7:
        if (r4 == null) goto L21;
        if (r3 == null) goto L22;
        Intent r5 = new Intent(r0, CurrentAccessTokenExpirationBroadcastReceiver.class);
        r5.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        if (Build.VERSION.SDK_INT < 23) goto L13;
        PendingIntent r6 = PendingIntent.getBroadcast(r0, 0, r5, 67108864);
    L18:
        r3.set(1, r2.getExpires().getTime(), r6);     // Catch: Exception -> L17
        return;
    L23:
        return;
    L13:
        r6 = PendingIntent.getBroadcast(r0, 0, r5, 0);
        goto L18
    L22:
        return;
    L21:
        return;
    L6:
        r4 = r2.getExpires();
        goto L7
    }

    private final boolean u() {
        AccessToken r0 = i();
        if (r0 != null) goto L5;
        return false;
    L5:
        long r2 = new Date().getTime();
        if (r0.getSource().canExtendToken() == true) goto L8;
        return false;
    L8:
        if ((r2 - this.e.getTime()) > 3600000) goto L10;
        return false;
    L10:
        if ((r2 - r0.getLastRefresh().getTime()) <= 86400000) goto L15;
        return true;
    L15:
        return false;
    }

    public final void g() {
        q(i(), i());
    }

    public final void h() {
        if (u() == true) goto L5;
        return;
    L5:
        k(null);
    }

    @Nullable
    public final AccessToken i() {
        return this.c;
    }

    public final boolean j() {
        AccessToken r0 = this.b.f();
        if (r0 == null) goto L6;
        s(r0, false);
        return true;
    L6:
        return false;
    }

    public final void k(@Nullable final AccessToken.b r3) {
        if (Intrinsics.c(Looper.getMainLooper(), Looper.myLooper()) == false) goto L5;
        m(r3);
        return;
    L5:
        new Handler(Looper.getMainLooper()).post(new com.facebook.b(this, r3));
    }

    public final void r(@Nullable AccessToken r2) {
        s(r2, true);
    }
}
