package com.facebook;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AccessToken implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AccessToken> CREATOR = null;

    @NotNull
    public static final d Companion = null;

    @NotNull
    private static final AccessTokenSource DEFAULT_ACCESS_TOKEN_SOURCE = null;

    @NotNull
    private static final Date DEFAULT_EXPIRATION_TIME = null;

    @NotNull
    private static final Date DEFAULT_LAST_REFRESH_TIME = null;

    @NotNull
    private static final Date MAX_DATE = null;

    @NotNull
    private final String applicationId;

    @NotNull
    private final Date dataAccessExpirationTime;

    @NotNull
    private final Set<String> declinedPermissions;

    @NotNull
    private final Set<String> expiredPermissions;

    @NotNull
    private final Date expires;

    @Nullable
    private final String graphDomain;

    @NotNull
    private final Date lastRefresh;

    @NotNull
    private final Set<String> permissions;

    @NotNull
    private final AccessTokenSource source;

    @NotNull
    private final String token;

    @NotNull
    private final String userId;

    @Metadata
    public interface a {
        void a(@Nullable FacebookException r1);

        void b(@Nullable AccessToken r1);
    }

    @Metadata
    public interface b {
        void a(@Nullable FacebookException r1);

        void b(@Nullable AccessToken r1);
    }

    @Metadata
    public static final class c implements Parcelable.Creator<AccessToken> {
        c() {
        }

        @NotNull
        public AccessToken a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new AccessToken(r2);
        }

        @NotNull
        public AccessToken[] b(int r1) {
            return new AccessToken[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AccessToken createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AccessToken[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class d {

        @Metadata
        public static final class a implements z0.a {
            final /* synthetic */ Bundle a;
            final /* synthetic */ a b;
            final /* synthetic */ String c;

            a(Bundle r1, a r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.facebook.internal.z0.a
            public void a(@Nullable JSONObject r7) {
                if (r7 != null) goto L11;
                String r8 = null;
            L5:
                if (r8 == null) goto L8;
                this.a.putString("user_id", r8);     // Catch: Exception -> L9
                this.b.b(d.a(AccessToken.Companion, null, this.a, AccessTokenSource.FACEBOOK_APPLICATION_WEB, new Date(), this.c));     // Catch: Exception -> L9
                return;
            L8:
                throw new IllegalStateException("Required value was null.".toString());     // Catch: Exception -> L9
            L11:
                r8 = r7.getString("id");     // Catch: Exception -> L9
            L9:
                this.b.a(new FacebookException("Unable to generate access token due to missing user id"));
            }

            @Override // com.facebook.internal.z0.a
            public void b(@Nullable FacebookException r2) {
                this.b.a(r2);
            }
        }

        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ AccessToken a(d r0, List r1, Bundle r2, AccessTokenSource r3, Date r4, String r5) {
            return r0.c(r1, r2, r3, r4, r5);
        }

        private final AccessToken c(List<String> r17, Bundle r18, AccessTokenSource r19, Date r20, String r21) {
            String r3 = r18.getString("access_token");
            if (r3 != null) goto L5;
            return null;
        L5:
            Date r10 = z0.y(r18, "expires_in", r20);
            if (r10 != null) goto L8;
            return null;
        L8:
            String r5 = r18.getString("user_id");
            if (r5 != null) goto L11;
            return null;
        L11:
            Date r12 = z0.y(r18, "data_access_expiration_time", new Date(0));
            return new AccessToken(r3, r21, r5, r17, null, null, r19, r10, new Date(), r12, null, Segment.SHARE_MINIMUM, null);
        }

        @NotNull
        public final AccessToken b(@NotNull AccessToken r16) {
            Intrinsics.checkNotNullParameter(r16, "current");
            return new AccessToken(r16.getToken(), r16.getApplicationId(), r16.getUserId(), r16.getPermissions(), r16.getDeclinedPermissions(), r16.getExpiredPermissions(), r16.getSource(), new Date(), new Date(), r16.getDataAccessExpirationTime(), null, Segment.SHARE_MINIMUM, null);
        }

        @JvmStatic
        @NotNull
        public final AccessToken d(@NotNull JSONObject r15) throws JSONException {
            Intrinsics.checkNotNullParameter(r15, "jsonObject");
            if (r15.getInt("version") > 1) goto L11;
            String r2 = r15.getString("token");
            Date r9 = new Date(r15.getLong("expires_at"));
            JSONArray r1 = r15.getJSONArray("permissions");
            JSONArray r3 = r15.getJSONArray("declined_permissions");
            JSONArray r4 = r15.optJSONArray("expired_permissions");
            Date r10 = new Date(r15.getLong("last_refresh"));
            String r5 = r15.getString("source");
            Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.getString(SOURCE_KEY)");
            AccessTokenSource r8 = AccessTokenSource.valueOf(r5);
            String r6 = r15.getString("application_id");
            String r7 = r15.getString("user_id");
            Date r11 = new Date(r15.optLong("data_access_expiration_time", 0));
            String r12 = r15.optString("graph_domain", null);
            Intrinsics.checkNotNullExpressionValue(r2, "token");
            Intrinsics.checkNotNullExpressionValue(r6, "applicationId");
            Intrinsics.checkNotNullExpressionValue(r7, "userId");
            z0 r0 = z0.a;
            Intrinsics.checkNotNullExpressionValue(r1, "permissionsArray");
            List<String> r13 = z0.i0(r1);
            Intrinsics.checkNotNullExpressionValue(r3, "declinedPermissionsArray");
            List<String> r14 = z0.i0(r3);
            if (r4 != null) goto L7;
            Collection r16 = new ArrayList();
        L9:
            return new AccessToken(r2, r6, r7, r13, r14, r16, r8, r9, r10, r11, r12);
        L7:
            r16 = z0.i0(r4);
            goto L9
        L11:
            throw new FacebookException("Unknown AccessToken serialization format.");
        }

        @JvmStatic
        @Nullable
        public final AccessToken e(@NotNull Bundle r19) {
            Intrinsics.checkNotNullParameter(r19, "bundle");
            List<String> r7 = j(r19, "com.facebook.TokenCachingStrategy.Permissions");
            List<String> r8 = j(r19, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List<String> r9 = j(r19, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            c0.a r2 = c0.c;
            String r3 = r2.a(r19);
            if (z0.e0(r3) == false) goto L5;
            r3 = w.m();
        L5:
            String r5 = r3;
            String r4 = r2.f(r19);
            if (r4 != null) goto L8;
            return null;
        L8:
            JSONObject r6 = z0.f(r4);
            if (r6 != null) goto L20;
            String r10 = null;
        L13:
            if (r5 != null) goto L15;
            return null;
        L15:
            if (r10 != null) goto L18;
            return null;
        L18:
            return new AccessToken(r4, r5, r10, r7, r8, r9, r2.e(r19), r2.c(r19), r2.d(r19), null, null, Segment.SHARE_MINIMUM, null);
        L20:
            r10 = r6.getString("id");     // Catch: JSONException -> L19
        L19:
            return null;
        }

        @JvmStatic
        public final void f(@NotNull Intent r7, @NotNull String r8, @NotNull a r9) {
            Intrinsics.checkNotNullParameter(r7, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            Intrinsics.checkNotNullParameter(r8, "applicationId");
            Intrinsics.checkNotNullParameter(r9, "accessTokenCallback");
            if (r7.getExtras() != null) goto L7;
            FacebookException r10 = new FacebookException("No extras found on intent");
        L5:
            r9.a(r10);
            return;
        L7:
            Bundle r2 = new Bundle(r7.getExtras());
            String r11 = r2.getString("access_token");
            if (r11 == null) goto L26;
            boolean r1 = true;
            if (r11.length() != 0) goto L12;
            boolean r0 = true;
        L13:
            if (r0 == true) goto L26;
            String r3 = r2.getString("user_id");
            if (r3 != null) goto L18;
        L24:
            z0 r4 = z0.a;
            z0.H(r11, new a(r2, r9, r8));
            return;
        L18:
            if (r3.length() == 0) goto L21;
            r1 = false;
        L21:
            if (r1 == true) goto L24;
            r9.b(c(null, r2, AccessTokenSource.FACEBOOK_APPLICATION_WEB, new Date(), r8));
            return;
        L12:
            r0 = false;
        L26:
            r10 = new FacebookException("No access token found on intent");
            goto L5
        }

        @JvmStatic
        @SuppressLint({"FieldGetter"})
        @Nullable
        public final AccessToken g(@NotNull AccessToken r19, @NotNull Bundle r20) {
            Intrinsics.checkNotNullParameter(r19, "current");
            Intrinsics.checkNotNullParameter(r20, "bundle");
            if (r19.getSource() != AccessTokenSource.FACEBOOK_APPLICATION_WEB) goto L5;
        L11:
            z0 r1 = z0.a;
            Date r14 = z0.y(r20, "expires_in", new Date(0));
            String r7 = r20.getString("access_token");
            if (r7 != null) goto L14;
            return null;
        L14:
            String r17 = r20.getString("graph_domain");
            Date r16 = z0.y(r20, "data_access_expiration_time", new Date(0));
            if (z0.e0(r7) == false) goto L18;
            return null;
        L18:
            return new AccessToken(r7, r19.getApplicationId(), r19.getUserId(), r19.getPermissions(), r19.getDeclinedPermissions(), r19.getExpiredPermissions(), r19.getSource(), r14, new Date(), r16, r17);
        L5:
            if (r19.getSource() == AccessTokenSource.FACEBOOK_APPLICATION_NATIVE) goto L11;
            if (r19.getSource() == AccessTokenSource.FACEBOOK_APPLICATION_SERVICE) goto L11;
            throw new FacebookException(Intrinsics.o("Invalid token source: ", r19.getSource()));
        }

        @JvmStatic
        public final void h() {
            AccessToken r0 = f.f.e().i();
            if (r0 == null) goto L6;
            p(b(r0));
            return;
        }

        @JvmStatic
        @Nullable
        public final AccessToken i() {
            return f.f.e().i();
        }

        @JvmStatic
        @NotNull
        public final List<String> j(@NotNull Bundle r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "bundle");
            ArrayList<String> r4 = r2.getStringArrayList(r3);
            if (r4 == null) goto L7;
            List<String> r5 = Collections.unmodifiableList(new ArrayList(r4));
            Intrinsics.checkNotNullExpressionValue(r5, "{\n            Collections.unmodifiableList(ArrayList(originalPermissions))\n          }");
            return r5;
        L7:
            return kotlin.collections.r.m();
        }

        @JvmStatic
        public final boolean k() {
            AccessToken r0 = f.f.e().i();
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.isExpired() == true) goto L7;
            return true;
        }

        @JvmStatic
        public final boolean l() {
            AccessToken r0 = f.f.e().i();
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.isDataAccessExpired() == true) goto L7;
            return true;
        }

        @JvmStatic
        public final boolean m() {
            AccessToken r0 = f.f.e().i();
            if (r0 != null) goto L5;
        L9:
            return false;
        L5:
            if (r0.isExpired() == true) goto L9;
            if (r0.isInstagramToken() == false) goto L9;
            return true;
        }

        @JvmStatic
        public final void n() {
            f.f.e().k(null);
        }

        @JvmStatic
        public final void o(@Nullable b r2) {
            f.f.e().k(r2);
        }

        @JvmStatic
        public final void p(@Nullable AccessToken r2) {
            f.f.e().r(r2);
        }
    }

    @Metadata
    public /* synthetic */ class e {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AccessTokenSource.values().length];
            r0[AccessTokenSource.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            r0[AccessTokenSource.CHROME_CUSTOM_TAB.ordinal()] = 2;
            r0[AccessTokenSource.WEB_VIEW.ordinal()] = 3;
            a = r0;
        }
    }

    static {
        Companion = new d(null);
        Date r0 = new Date(Long.MAX_VALUE);
        MAX_DATE = r0;
        DEFAULT_EXPIRATION_TIME = r0;
        DEFAULT_LAST_REFRESH_TIME = new Date();
        DEFAULT_ACCESS_TOKEN_SOURCE = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        CREATOR = new c();
    }

    public AccessToken(@NotNull Parcel r4) {
        Intrinsics.checkNotNullParameter(r4, "parcel");
        this.expires = new Date(r4.readLong());
        ArrayList r0 = new ArrayList();
        r4.readStringList(r0);
        Set<String> r1 = Collections.unmodifiableSet(new HashSet(r0));
        Intrinsics.checkNotNullExpressionValue(r1, "unmodifiableSet(HashSet(permissionsList))");
        this.permissions = r1;
        r0.clear();
        r4.readStringList(r0);
        Set<String> r2 = Collections.unmodifiableSet(new HashSet(r0));
        Intrinsics.checkNotNullExpressionValue(r2, "unmodifiableSet(HashSet(permissionsList))");
        this.declinedPermissions = r2;
        r0.clear();
        r4.readStringList(r0);
        Set<String> r3 = Collections.unmodifiableSet(new HashSet(r0));
        Intrinsics.checkNotNullExpressionValue(r3, "unmodifiableSet(HashSet(permissionsList))");
        this.expiredPermissions = r3;
        this.token = a1.n(r4.readString(), "token");
        String r5 = r4.readString();
        if (r5 == null) goto L5;
        AccessTokenSource r6 = AccessTokenSource.valueOf(r5);
    L6:
        this.source = r6;
        this.lastRefresh = new Date(r4.readLong());
        this.applicationId = a1.n(r4.readString(), "applicationId");
        this.userId = a1.n(r4.readString(), "userId");
        this.dataAccessExpirationTime = new Date(r4.readLong());
        this.graphDomain = r4.readString();
        return;
    L5:
        r6 = DEFAULT_ACCESS_TOKEN_SOURCE;
        goto L6
    }

    @JvmOverloads
    public AccessToken(@NotNull String r16, @NotNull String r17, @NotNull String r18, @Nullable Collection<String> r19, @Nullable Collection<String> r20, @Nullable Collection<String> r21, @Nullable AccessTokenSource r22, @Nullable Date r23, @Nullable Date r24, @Nullable Date r25) {
        Intrinsics.checkNotNullParameter(r16, "accessToken");
        Intrinsics.checkNotNullParameter(r17, "applicationId");
        Intrinsics.checkNotNullParameter(r18, "userId");
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, null, Segment.SHARE_MINIMUM, null);
    }

    @JvmOverloads
    public AccessToken(@NotNull String r4, @NotNull String r5, @NotNull String r6, @Nullable Collection<String> r7, @Nullable Collection<String> r8, @Nullable Collection<String> r9, @Nullable AccessTokenSource r10, @Nullable Date r11, @Nullable Date r12, @Nullable Date r13, @Nullable String r14) {
        Intrinsics.checkNotNullParameter(r4, "accessToken");
        Intrinsics.checkNotNullParameter(r5, "applicationId");
        Intrinsics.checkNotNullParameter(r6, "userId");
        a1.j(r4, "accessToken");
        a1.j(r5, "applicationId");
        a1.j(r6, "userId");
        if (r11 != null) goto L5;
        r11 = DEFAULT_EXPIRATION_TIME;
    L5:
        this.expires = r11;
        if (r7 == null) goto L8;
        HashSet r15 = new HashSet(r7);
    L9:
        Set<String> r16 = Collections.unmodifiableSet(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "unmodifiableSet(if (permissions != null) HashSet(permissions) else HashSet())");
        this.permissions = r16;
        if (r8 == null) goto L12;
        HashSet r17 = new HashSet(r8);
    L13:
        Set<String> r18 = Collections.unmodifiableSet(r17);
        Intrinsics.checkNotNullExpressionValue(r18, "unmodifiableSet(\n            if (declinedPermissions != null) HashSet(declinedPermissions) else HashSet())");
        this.declinedPermissions = r18;
        if (r9 == null) goto L16;
        HashSet r19 = new HashSet(r9);
    L17:
        Set<String> r20 = Collections.unmodifiableSet(r19);
        Intrinsics.checkNotNullExpressionValue(r20, "unmodifiableSet(\n            if (expiredPermissions != null) HashSet(expiredPermissions) else HashSet())");
        this.expiredPermissions = r20;
        this.token = r4;
        if (r10 != null) goto L20;
        r10 = DEFAULT_ACCESS_TOKEN_SOURCE;
    L20:
        this.source = convertTokenSourceForGraphDomain(r10, r14);
        if (r12 != null) goto L23;
        r12 = DEFAULT_LAST_REFRESH_TIME;
    L23:
        this.lastRefresh = r12;
        this.applicationId = r5;
        this.userId = r6;
        if (r13 != null) goto L26;
    L28:
        r13 = DEFAULT_EXPIRATION_TIME;
    L29:
        this.dataAccessExpirationTime = r13;
        if (r14 != null) goto L32;
        r14 = "facebook";
    L32:
        this.graphDomain = r14;
        return;
    L26:
        if (r13.getTime() == 0) goto L28;
    L16:
        r19 = new HashSet();
        goto L17
    L12:
        r17 = new HashSet();
        goto L13
    L8:
        r15 = new HashSet();
        goto L9
    }

    public /* synthetic */ AccessToken(String r14, String r15, String r16, Collection r17, Collection r18, Collection r19, AccessTokenSource r20, Date r21, Date r22, Date r23, String r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & Segment.SHARE_MINIMUM) == 0) goto L5;
        String r12 = "facebook";
    L6:
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r12);
        return;
    L5:
        r12 = r24;
        goto L6
    }

    private final void appendPermissions(StringBuilder r3) {
        r3.append(" permissions:");
        r3.append("[");
        r3.append(TextUtils.join(", ", this.permissions));
        r3.append("]");
    }

    private final AccessTokenSource convertTokenSourceForGraphDomain(AccessTokenSource r2, String r3) {
        if (r3 != null) goto L4;
        return r2;
    L4:
        if (r3.equals("instagram") == false) goto L17;
        int r4 = e.a[r2.ordinal()];
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L18;
        return r2;
    L18:
        return AccessTokenSource.INSTAGRAM_WEB_VIEW;
    L19:
        return AccessTokenSource.INSTAGRAM_CUSTOM_CHROME_TAB;
    L15:
        return AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
    L17:
        return r2;
    }

    @JvmStatic
    @NotNull
    public static final AccessToken createFromJSONObject$facebook_core_release(@NotNull JSONObject r1) throws JSONException {
        return Companion.d(r1);
    }

    @JvmStatic
    @Nullable
    public static final AccessToken createFromLegacyCache$facebook_core_release(@NotNull Bundle r1) {
        return Companion.e(r1);
    }

    @JvmStatic
    public static final void createFromNativeLinkingIntent(@NotNull Intent r1, @NotNull String r2, @NotNull a r3) {
        Companion.f(r1, r2, r3);
    }

    @JvmStatic
    @SuppressLint({"FieldGetter"})
    @Nullable
    public static final AccessToken createFromRefresh$facebook_core_release(@NotNull AccessToken r1, @NotNull Bundle r2) {
        return Companion.g(r1, r2);
    }

    @JvmStatic
    public static final void expireCurrentAccessToken() {
        Companion.h();
    }

    @JvmStatic
    @Nullable
    public static final AccessToken getCurrentAccessToken() {
        return Companion.i();
    }

    @JvmStatic
    @NotNull
    public static final List<String> getPermissionsFromBundle$facebook_core_release(@NotNull Bundle r1, @Nullable String r2) {
        return Companion.j(r1, r2);
    }

    @JvmStatic
    public static final boolean isCurrentAccessTokenActive() {
        return Companion.k();
    }

    @JvmStatic
    public static final boolean isDataAccessActive() {
        return Companion.l();
    }

    @JvmStatic
    public static final boolean isLoggedInWithInstagram() {
        return Companion.m();
    }

    @JvmStatic
    public static final void refreshCurrentAccessTokenAsync() {
        Companion.n();
    }

    @JvmStatic
    public static final void refreshCurrentAccessTokenAsync(@Nullable b r1) {
        Companion.o(r1);
    }

    @JvmStatic
    public static final void setCurrentAccessToken(@Nullable AccessToken r1) {
        Companion.p(r1);
    }

    private final String tokenToString() {
        w r0 = w.a;
        if (w.J(LoggingBehavior.INCLUDE_ACCESS_TOKENS) == true) goto L7;
        return "ACCESS_TOKEN_REMOVED";
    L7:
        return this.token;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AccessToken) == true) goto L8;
        return false;
    L8:
        AccessToken r6 = (AccessToken) r5;
        if (Intrinsics.c(this.expires, r6.expires) == true) goto L11;
    L36:
        return false;
    L11:
        if (Intrinsics.c(this.permissions, r6.permissions) == false) goto L36;
        if (Intrinsics.c(this.declinedPermissions, r6.declinedPermissions) == false) goto L36;
        if (Intrinsics.c(this.expiredPermissions, r6.expiredPermissions) == false) goto L36;
        if (Intrinsics.c(this.token, r6.token) == false) goto L36;
        if (this.source != r6.source) goto L36;
        if (Intrinsics.c(this.lastRefresh, r6.lastRefresh) == false) goto L36;
        if (Intrinsics.c(this.applicationId, r6.applicationId) == false) goto L36;
        if (Intrinsics.c(this.userId, r6.userId) == false) goto L36;
        if (Intrinsics.c(this.dataAccessExpirationTime, r6.dataAccessExpirationTime) == false) goto L36;
        String r1 = this.graphDomain;
        String r7 = r6.graphDomain;
        if (r1 != null) goto L33;
        if (r7 != null) goto L32;
        boolean r8 = true;
    L34:
        if (r8 == false) goto L36;
        return true;
    L32:
        r8 = false;
        goto L34
    L33:
        r8 = Intrinsics.c(r1, r7);
        goto L34
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final Date getDataAccessExpirationTime() {
        return this.dataAccessExpirationTime;
    }

    @NotNull
    public final Set<String> getDeclinedPermissions() {
        return this.declinedPermissions;
    }

    @NotNull
    public final Set<String> getExpiredPermissions() {
        return this.expiredPermissions;
    }

    @NotNull
    public final Date getExpires() {
        return this.expires;
    }

    @Nullable
    public final String getGraphDomain() {
        return this.graphDomain;
    }

    @NotNull
    public final Date getLastRefresh() {
        return this.lastRefresh;
    }

    @NotNull
    public final Set<String> getPermissions() {
        return this.permissions;
    }

    @NotNull
    public final AccessTokenSource getSource() {
        return this.source;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int r1 = (((((((((((((((((((527 + this.expires.hashCode()) * 31) + this.permissions.hashCode()) * 31) + this.declinedPermissions.hashCode()) * 31) + this.expiredPermissions.hashCode()) * 31) + this.token.hashCode()) * 31) + this.source.hashCode()) * 31) + this.lastRefresh.hashCode()) * 31) + this.applicationId.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.dataAccessExpirationTime.hashCode()) * 31;
        String r0 = this.graphDomain;
        if (r0 != null) goto L5;
        int r2 = 0;
    L7:
        return r1 + r2;
    L5:
        r2 = r0.hashCode();
        goto L7
    }

    public final boolean isDataAccessExpired() {
        return new Date().after(this.dataAccessExpirationTime);
    }

    public final boolean isExpired() {
        return new Date().after(this.expires);
    }

    public final boolean isInstagramToken() {
        String r0 = this.graphDomain;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals("instagram") == false) goto L7;
        return true;
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("version", 1);
        r0.put("token", this.token);
        r0.put("expires_at", this.expires.getTime());
        r0.put("permissions", new JSONArray(this.permissions));
        r0.put("declined_permissions", new JSONArray(this.declinedPermissions));
        r0.put("expired_permissions", new JSONArray(this.expiredPermissions));
        r0.put("last_refresh", this.lastRefresh.getTime());
        r0.put("source", this.source.name());
        r0.put("application_id", this.applicationId);
        r0.put("user_id", this.userId);
        r0.put("data_access_expiration_time", this.dataAccessExpirationTime.getTime());
        String r1 = this.graphDomain;
        if (r1 == null) goto L5;
        r0.put("graph_domain", r1);
    L5:
        return r0;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("{AccessToken");
        r0.append(" token:");
        r0.append(tokenToString());
        appendPermissions(r0);
        r0.append("}");
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "builder.toString()");
        return r1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "dest");
        r3.writeLong(this.expires.getTime());
        r3.writeStringList(new ArrayList(this.permissions));
        r3.writeStringList(new ArrayList(this.declinedPermissions));
        r3.writeStringList(new ArrayList(this.expiredPermissions));
        r3.writeString(this.token);
        r3.writeString(this.source.name());
        r3.writeLong(this.lastRefresh.getTime());
        r3.writeString(this.applicationId);
        r3.writeString(this.userId);
        r3.writeLong(this.dataAccessExpirationTime.getTime());
        r3.writeString(this.graphDomain);
    }
}
