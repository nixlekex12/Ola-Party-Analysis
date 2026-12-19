package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AuthenticationTokenClaims implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String aud;

    @Nullable
    private final String email;
    private final long exp;

    @Nullable
    private final String familyName;

    @Nullable
    private final String givenName;
    private final long iat;

    @NotNull
    private final String iss;

    @NotNull
    private final String jti;

    @Nullable
    private final String middleName;

    @Nullable
    private final String name;

    @NotNull
    private final String nonce;

    @Nullable
    private final String picture;

    @NotNull
    private final String sub;

    @Nullable
    private final Map<String, Integer> userAgeRange;

    @Nullable
    private final String userBirthday;

    @Nullable
    private final Set<String> userFriends;

    @Nullable
    private final String userGender;

    @Nullable
    private final Map<String, String> userHometown;

    @Nullable
    private final String userLink;

    @Nullable
    private final Map<String, String> userLocation;

    @Metadata
    public static final class a implements Parcelable.Creator<AuthenticationTokenClaims> {
        a() {
        }

        @NotNull
        public AuthenticationTokenClaims a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new AuthenticationTokenClaims(r2);
        }

        @NotNull
        public AuthenticationTokenClaims[] b(int r1) {
            return new AuthenticationTokenClaims[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationTokenClaims createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationTokenClaims[] newArray(int r1) {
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

        @JvmStatic
        @NotNull
        public final AuthenticationTokenClaims a(@NotNull JSONObject r34) throws JSONException {
            Intrinsics.checkNotNullParameter(r34, "jsonObject");
            String r4 = r34.getString("jti");
            String r5 = r34.getString("iss");
            String r7 = r34.getString("aud");
            String r9 = r34.getString("nonce");
            long r10 = r34.getLong("exp");
            long r12 = r34.getLong("iat");
            String r15 = r34.getString("sub");
            String r13 = b(r34, "name");
            String r18 = b(r34, "given_name");
            String r19 = b(r34, "middle_name");
            String r20 = b(r34, "family_name");
            String r21 = b(r34, "email");
            String r22 = b(r34, "picture");
            JSONArray r14 = r34.optJSONArray("user_friends");
            String r24 = b(r34, "user_birthday");
            JSONObject r16 = r34.optJSONObject("user_age_range");
            JSONObject r11 = r34.optJSONObject("user_hometown");
            JSONObject r17 = r34.optJSONObject("user_location");
            String r28 = b(r34, "user_gender");
            String r1 = b(r34, "user_link");
            Intrinsics.checkNotNullExpressionValue(r4, "jti");
            Intrinsics.checkNotNullExpressionValue(r5, "iss");
            Intrinsics.checkNotNullExpressionValue(r7, "aud");
            Intrinsics.checkNotNullExpressionValue(r9, "nonce");
            Intrinsics.checkNotNullExpressionValue(r15, "sub");
            Map<String, String> r2 = null;
            if (r14 != null) goto L5;
            List<String> r30 = null;
        L6:
            if (r16 != null) goto L8;
            Map<String, Object> r31 = null;
        L9:
            if (r11 != null) goto L11;
            Map<String, String> r32 = null;
        L12:
            if (r17 == null) goto L16;
            r2 = z0.p(r17);
        L16:
            return new AuthenticationTokenClaims(r4, r5, r7, r9, r10, r12, r15, r13, r18, r19, r20, r21, r22, r30, r24, r31, r32, r2, r28, r1);
        L11:
            r32 = z0.p(r11);
            goto L12
        L8:
            r31 = z0.o(r16);
            goto L9
        L5:
            r30 = z0.i0(r14);
            goto L6
        }

        @Nullable
        public final String b(@NotNull JSONObject r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            Intrinsics.checkNotNullParameter(r3, "name");
            if (r2.has(r3) == true) goto L5;
            return null;
        L5:
            return r2.getString(r3);
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    public AuthenticationTokenClaims(@NotNull Parcel r5) {
        Intrinsics.checkNotNullParameter(r5, "parcel");
        this.jti = a1.n(r5.readString(), "jti");
        this.iss = a1.n(r5.readString(), "iss");
        this.aud = a1.n(r5.readString(), "aud");
        this.nonce = a1.n(r5.readString(), "nonce");
        this.exp = r5.readLong();
        this.iat = r5.readLong();
        this.sub = a1.n(r5.readString(), "sub");
        this.name = r5.readString();
        this.givenName = r5.readString();
        this.middleName = r5.readString();
        this.familyName = r5.readString();
        this.email = r5.readString();
        this.picture = r5.readString();
        ArrayList<String> r0 = r5.createStringArrayList();
        Map<String, String> r1 = null;
        if (r0 == null) goto L5;
        Set<String> r2 = Collections.unmodifiableSet(new HashSet(r0));
    L6:
        this.userFriends = r2;
        this.userBirthday = r5.readString();
        HashMap r3 = r5.readHashMap(kotlin.jvm.internal.v.a.getClass().getClassLoader());
        if ((r3 instanceof HashMap) == true) goto L10;
        r3 = null;
    L10:
        if (r3 == null) goto L12;
        Map<String, Integer> r4 = Collections.unmodifiableMap(r3);
    L13:
        this.userAgeRange = r4;
        kotlin.jvm.internal.d0 r6 = kotlin.jvm.internal.d0.a;
        HashMap r7 = r5.readHashMap(r6.getClass().getClassLoader());
        if ((r7 instanceof HashMap) == true) goto L17;
        r7 = null;
    L17:
        if (r7 == null) goto L19;
        Map<String, String> r8 = Collections.unmodifiableMap(r7);
    L20:
        this.userHometown = r8;
        HashMap r9 = r5.readHashMap(r6.getClass().getClassLoader());
        if ((r9 instanceof HashMap) == true) goto L24;
        r9 = null;
    L24:
        if (r9 == null) goto L26;
        r1 = Collections.unmodifiableMap(r9);
    L26:
        this.userLocation = r1;
        this.userGender = r5.readString();
        this.userLink = r5.readString();
        return;
    L19:
        r8 = null;
        goto L20
    L12:
        r4 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    @JvmOverloads
    public AuthenticationTokenClaims(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "encodedClaims");
        Intrinsics.checkNotNullParameter(r4, "expectedNonce");
        a1.j(r3, "encodedClaims");
        byte[] r5 = Base64.decode(r3, 8);
        Intrinsics.checkNotNullExpressionValue(r5, "decodedBytes");
        JSONObject r6 = new JSONObject(new String(r5, kotlin.text.b.b));
        if (isValidClaims(r6, r4) == false) goto L23;
        String r7 = r6.getString("jti");
        Intrinsics.checkNotNullExpressionValue(r7, "jsonObj.getString(JSON_KEY_JIT)");
        this.jti = r7;
        String r8 = r6.getString("iss");
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObj.getString(JSON_KEY_ISS)");
        this.iss = r8;
        String r9 = r6.getString("aud");
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObj.getString(JSON_KEY_AUD)");
        this.aud = r9;
        String r10 = r6.getString("nonce");
        Intrinsics.checkNotNullExpressionValue(r10, "jsonObj.getString(JSON_KEY_NONCE)");
        this.nonce = r10;
        this.exp = r6.getLong("exp");
        this.iat = r6.getLong("iat");
        String r11 = r6.getString("sub");
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObj.getString(JSON_KEY_SUB)");
        this.sub = r11;
        b r12 = Companion;
        this.name = r12.b(r6, "name");
        this.givenName = r12.b(r6, "given_name");
        this.middleName = r12.b(r6, "middle_name");
        this.familyName = r12.b(r6, "family_name");
        this.email = r12.b(r6, "email");
        this.picture = r12.b(r6, "picture");
        JSONArray r0 = r6.optJSONArray("user_friends");
        Map<String, String> r1 = null;
        if (r0 != null) goto L7;
        Set<String> r2 = null;
    L8:
        this.userFriends = r2;
        this.userBirthday = r12.b(r6, "user_birthday");
        JSONObject r13 = r6.optJSONObject("user_age_range");
        if (r13 != null) goto L11;
        Map<String, Integer> r14 = null;
    L12:
        this.userAgeRange = r14;
        JSONObject r15 = r6.optJSONObject("user_hometown");
        if (r15 != null) goto L15;
        Map<String, String> r16 = null;
    L16:
        this.userHometown = r16;
        JSONObject r17 = r6.optJSONObject("user_location");
        if (r17 == null) goto L20;
        r1 = Collections.unmodifiableMap(z0.p(r17));
    L20:
        this.userLocation = r1;
        this.userGender = r12.b(r6, "user_gender");
        this.userLink = r12.b(r6, "user_link");
        return;
    L15:
        r16 = Collections.unmodifiableMap(z0.p(r15));
        goto L16
    L11:
        r14 = Collections.unmodifiableMap(z0.o(r13));
        goto L12
    L7:
        r2 = Collections.unmodifiableSet(z0.h0(r0));
        goto L8
    L23:
        throw new IllegalArgumentException("Invalid claims".toString());
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, long r32, @NotNull String r34) {
        Intrinsics.checkNotNullParameter(r26, "jti");
        Intrinsics.checkNotNullParameter(r27, "iss");
        Intrinsics.checkNotNullParameter(r28, "aud");
        Intrinsics.checkNotNullParameter(r29, "nonce");
        Intrinsics.checkNotNullParameter(r34, "sub");
        this(r26, r27, r28, r29, r30, r32, r34, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048448, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, long r32, @NotNull String r34, @Nullable String r35) {
        Intrinsics.checkNotNullParameter(r26, "jti");
        Intrinsics.checkNotNullParameter(r27, "iss");
        Intrinsics.checkNotNullParameter(r28, "aud");
        Intrinsics.checkNotNullParameter(r29, "nonce");
        Intrinsics.checkNotNullParameter(r34, "sub");
        this(r26, r27, r28, r29, r30, r32, r34, r35, null, null, null, null, null, null, null, null, null, null, null, null, 1048320, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, long r32, @NotNull String r34, @Nullable String r35, @Nullable String r36) {
        Intrinsics.checkNotNullParameter(r26, "jti");
        Intrinsics.checkNotNullParameter(r27, "iss");
        Intrinsics.checkNotNullParameter(r28, "aud");
        Intrinsics.checkNotNullParameter(r29, "nonce");
        Intrinsics.checkNotNullParameter(r34, "sub");
        this(r26, r27, r28, r29, r30, r32, r34, r35, r36, null, null, null, null, null, null, null, null, null, null, null, 1048064, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, long r32, @NotNull String r34, @Nullable String r35, @Nullable String r36, @Nullable String r37) {
        Intrinsics.checkNotNullParameter(r26, "jti");
        Intrinsics.checkNotNullParameter(r27, "iss");
        Intrinsics.checkNotNullParameter(r28, "aud");
        Intrinsics.checkNotNullParameter(r29, "nonce");
        Intrinsics.checkNotNullParameter(r34, "sub");
        this(r26, r27, r28, r29, r30, r32, r34, r35, r36, r37, null, null, null, null, null, null, null, null, null, null, 1047552, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, long r30, long r32, @NotNull String r34, @Nullable String r35, @Nullable String r36, @Nullable String r37, @Nullable String r38) {
        Intrinsics.checkNotNullParameter(r26, "jti");
        Intrinsics.checkNotNullParameter(r27, "iss");
        Intrinsics.checkNotNullParameter(r28, "aud");
        Intrinsics.checkNotNullParameter(r29, "nonce");
        Intrinsics.checkNotNullParameter(r34, "sub");
        this(r26, r27, r28, r29, r30, r32, r34, r35, r36, r37, r38, null, null, null, null, null, null, null, null, null, 1046528, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r27, @NotNull String r28, @NotNull String r29, @NotNull String r30, long r31, long r33, @NotNull String r35, @Nullable String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40) {
        Intrinsics.checkNotNullParameter(r27, "jti");
        Intrinsics.checkNotNullParameter(r28, "iss");
        Intrinsics.checkNotNullParameter(r29, "aud");
        Intrinsics.checkNotNullParameter(r30, "nonce");
        Intrinsics.checkNotNullParameter(r35, "sub");
        this(r27, r28, r29, r30, r31, r33, r35, r36, r37, r38, r39, r40, null, null, null, null, null, null, null, null, 1044480, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, null, null, null, null, null, null, null, 1040384, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, null, null, null, null, null, null, 1032192, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43, @Nullable String r44) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, null, null, null, null, null, 1015808, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43, @Nullable String r44, @Nullable Map<String, Integer> r45) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, null, null, null, null, 983040, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43, @Nullable String r44, @Nullable Map<String, Integer> r45, @Nullable Map<String, String> r46) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, null, null, null, 917504, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43, @Nullable String r44, @Nullable Map<String, Integer> r45, @Nullable Map<String, String> r46, @Nullable Map<String, String> r47) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, null, null, 786432, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, long r32, long r34, @NotNull String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable Collection<String> r43, @Nullable String r44, @Nullable Map<String, Integer> r45, @Nullable Map<String, String> r46, @Nullable Map<String, String> r47, @Nullable String r48) {
        Intrinsics.checkNotNullParameter(r28, "jti");
        Intrinsics.checkNotNullParameter(r29, "iss");
        Intrinsics.checkNotNullParameter(r30, "aud");
        Intrinsics.checkNotNullParameter(r31, "nonce");
        Intrinsics.checkNotNullParameter(r36, "sub");
        this(r28, r29, r30, r31, r32, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, null, 524288, null);
    }

    @JvmOverloads
    @VisibleForTesting
    public AuthenticationTokenClaims(@NotNull String r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, long r20, long r22, @NotNull String r24, @Nullable String r25, @Nullable String r26, @Nullable String r27, @Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable Collection<String> r31, @Nullable String r32, @Nullable Map<String, Integer> r33, @Nullable Map<String, String> r34, @Nullable Map<String, String> r35, @Nullable String r36, @Nullable String r37) {
        Intrinsics.checkNotNullParameter(r16, "jti");
        Intrinsics.checkNotNullParameter(r17, "iss");
        Intrinsics.checkNotNullParameter(r18, "aud");
        Intrinsics.checkNotNullParameter(r19, "nonce");
        Intrinsics.checkNotNullParameter(r24, "sub");
        a1.j(r16, "jti");
        a1.j(r17, "iss");
        a1.j(r18, "aud");
        a1.j(r19, "nonce");
        a1.j(r24, "sub");
        this.jti = r16;
        this.iss = r17;
        this.aud = r18;
        this.nonce = r19;
        this.exp = r20;
        this.iat = r22;
        this.sub = r24;
        this.name = r25;
        this.givenName = r26;
        this.middleName = r27;
        this.familyName = r28;
        this.email = r29;
        this.picture = r30;
        Map<String, String> r1 = null;
        if (r31 == null) goto L5;
        Set<String> r2 = Collections.unmodifiableSet(new HashSet(r31));
    L6:
        this.userFriends = r2;
        this.userBirthday = r32;
        if (r33 == null) goto L9;
        Map<String, Integer> r3 = Collections.unmodifiableMap(new HashMap(r33));
    L10:
        this.userAgeRange = r3;
        if (r34 == null) goto L13;
        Map<String, String> r4 = Collections.unmodifiableMap(new HashMap(r34));
    L14:
        this.userHometown = r4;
        if (r35 == null) goto L17;
        r1 = Collections.unmodifiableMap(new HashMap(r35));
    L17:
        this.userLocation = r1;
        this.userGender = r36;
        this.userLink = r37;
        return;
    L13:
        r4 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public /* synthetic */ AuthenticationTokenClaims(String r27, String r28, String r29, String r30, long r31, long r33, String r35, String r36, String r37, String r38, String r39, String r40, String r41, Collection r42, String r43, Map r44, Map r45, Map r46, String r47, String r48, int r49, DefaultConstructorMarker r50) {
        if ((r49 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        String r13 = null;
    L7:
        if ((r49 & 256) == 0) goto L9;
        String r14 = null;
    L11:
        if ((r49 & 512) == 0) goto L13;
        String r15 = null;
    L15:
        if ((r49 & Segment.SHARE_MINIMUM) == 0) goto L17;
        String r16 = null;
    L19:
        if ((r49 & 2048) == 0) goto L21;
        String r17 = null;
    L23:
        if ((r49 & 4096) == 0) goto L25;
        String r18 = null;
    L27:
        if ((r49 & Segment.SIZE) == 0) goto L29;
        Collection r19 = null;
    L31:
        if ((r49 & 16384) == 0) goto L33;
        String r20 = null;
    L35:
        if ((32768 & r49) == 0) goto L37;
        Map r21 = null;
    L39:
        if ((65536 & r49) == 0) goto L41;
        Map r22 = null;
    L43:
        if ((131072 & r49) == 0) goto L45;
        Map r23 = null;
    L47:
        if ((262144 & r49) == 0) goto L49;
        String r24 = null;
    L51:
        if ((r49 & 524288) == 0) goto L53;
        String r25 = null;
    L54:
        this(r27, r28, r29, r30, r31, r33, r35, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25);
        return;
    L53:
        r25 = r48;
        goto L54
    L49:
        r24 = r47;
        goto L51
    L45:
        r23 = r46;
        goto L47
    L41:
        r22 = r45;
        goto L43
    L37:
        r21 = r44;
        goto L39
    L33:
        r20 = r43;
        goto L35
    L29:
        r19 = r42;
        goto L31
    L25:
        r18 = r41;
        goto L27
    L21:
        r17 = r40;
        goto L23
    L17:
        r16 = r39;
        goto L19
    L13:
        r15 = r38;
        goto L15
    L9:
        r14 = r37;
        goto L11
    L5:
        r13 = r36;
        goto L7
    }

    @JvmStatic
    @NotNull
    public static final AuthenticationTokenClaims createFromJSONObject$facebook_core_release(@NotNull JSONObject r1) throws JSONException {
        return Companion.a(r1);
    }

    private final boolean isValidClaims(JSONObject r9, String r10) {
        if (r9 != null) goto L5;
        return false;
    L5:
        String r3 = r9.optString("jti");
        Intrinsics.checkNotNullExpressionValue(r3, "jti");
        if (r3.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L52;
        return false;
    L52:
        String r4 = r9.optString("iss");     // Catch: MalformedURLException -> L51
        Intrinsics.checkNotNullExpressionValue(r4, "iss");     // Catch: MalformedURLException -> L51
        if (r4.length() != 0) goto L14;
        boolean r0 = true;
    L15:
        if (r0 == true) goto L50;
        if (Intrinsics.c(new URL(r4).getHost(), "facebook.com") == true) goto L21;
        if (Intrinsics.c(new URL(r4).getHost(), "www.facebook.com") == false) goto L50;
    L21:
        String r5 = r9.optString("aud");
        Intrinsics.checkNotNullExpressionValue(r5, "aud");
        if (r5.length() != 0) goto L24;
        boolean r1 = true;
    L25:
        if (r1 == true) goto L50;
        if (Intrinsics.c(r5, w.m()) == false) goto L50;
        long r6 = 1000;
        if (new Date().after(new Date(r9.optLong("exp") * r6)) == false) goto L33;
        return false;
    L33:
        if (new Date().after(new Date((r9.optLong("iat") * r6) + 600000)) == false) goto L35;
        return false;
    L35:
        String r7 = r9.optString("sub");
        Intrinsics.checkNotNullExpressionValue(r7, "sub");
        if (r7.length() != 0) goto L38;
        boolean r8 = true;
    L39:
        if (r8 == false) goto L41;
        return false;
    L41:
        String r11 = r9.optString("nonce");
        Intrinsics.checkNotNullExpressionValue(r11, "nonce");
        if (r11.length() != 0) goto L44;
        boolean r12 = true;
    L45:
        if (r12 == true) goto L50;
        if (Intrinsics.c(r11, r10) == false) goto L50;
        return true;
    L44:
        r12 = false;
        goto L45
    L38:
        r8 = false;
        goto L39
    L24:
        r1 = false;
        goto L25
    L14:
        r0 = false;
    L50:
        return false;
    L8:
        r2 = false;
        goto L9
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof AuthenticationTokenClaims) == true) goto L8;
        return false;
    L8:
        AuthenticationTokenClaims r9 = (AuthenticationTokenClaims) r8;
        if (Intrinsics.c(this.jti, r9.jti) == true) goto L11;
    L49:
        return false;
    L11:
        if (Intrinsics.c(this.iss, r9.iss) == false) goto L49;
        if (Intrinsics.c(this.aud, r9.aud) == false) goto L49;
        if (Intrinsics.c(this.nonce, r9.nonce) == false) goto L49;
        if (this.exp != r9.exp) goto L49;
        if (this.iat != r9.iat) goto L49;
        if (Intrinsics.c(this.sub, r9.sub) == false) goto L49;
        if (Intrinsics.c(this.name, r9.name) == false) goto L49;
        if (Intrinsics.c(this.givenName, r9.givenName) == false) goto L49;
        if (Intrinsics.c(this.middleName, r9.middleName) == false) goto L49;
        if (Intrinsics.c(this.familyName, r9.familyName) == false) goto L49;
        if (Intrinsics.c(this.email, r9.email) == false) goto L49;
        if (Intrinsics.c(this.picture, r9.picture) == false) goto L49;
        if (Intrinsics.c(this.userFriends, r9.userFriends) == false) goto L49;
        if (Intrinsics.c(this.userBirthday, r9.userBirthday) == false) goto L49;
        if (Intrinsics.c(this.userAgeRange, r9.userAgeRange) == false) goto L49;
        if (Intrinsics.c(this.userHometown, r9.userHometown) == false) goto L49;
        if (Intrinsics.c(this.userLocation, r9.userLocation) == false) goto L49;
        if (Intrinsics.c(this.userGender, r9.userGender) == false) goto L49;
        if (Intrinsics.c(this.userLink, r9.userLink) == false) goto L49;
        return true;
    }

    @NotNull
    public final String getAud() {
        return this.aud;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final long getExp() {
        return this.exp;
    }

    @Nullable
    public final String getFamilyName() {
        return this.familyName;
    }

    @Nullable
    public final String getGivenName() {
        return this.givenName;
    }

    public final long getIat() {
        return this.iat;
    }

    @NotNull
    public final String getIss() {
        return this.iss;
    }

    @NotNull
    public final String getJti() {
        return this.jti;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    public final String getPicture() {
        return this.picture;
    }

    @NotNull
    public final String getSub() {
        return this.sub;
    }

    @Nullable
    public final Map<String, Integer> getUserAgeRange() {
        return this.userAgeRange;
    }

    @Nullable
    public final String getUserBirthday() {
        return this.userBirthday;
    }

    @Nullable
    public final Set<String> getUserFriends() {
        return this.userFriends;
    }

    @Nullable
    public final String getUserGender() {
        return this.userGender;
    }

    @Nullable
    public final Map<String, String> getUserHometown() {
        return this.userHometown;
    }

    @Nullable
    public final String getUserLink() {
        return this.userLink;
    }

    @Nullable
    public final Map<String, String> getUserLocation() {
        return this.userLocation;
    }

    public int hashCode() {
        int r1 = (((((((((((((527 + this.jti.hashCode()) * 31) + this.iss.hashCode()) * 31) + this.aud.hashCode()) * 31) + this.nonce.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.exp)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.iat)) * 31) + this.sub.hashCode()) * 31;
        String r0 = this.name;
        int r2 = 0;
        if (r0 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r1 + r3) * 31;
        String r5 = this.givenName;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.middleName;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 + r9) * 31;
        String r11 = this.familyName;
        if (r11 != null) goto L17;
        int r12 = 0;
    L18:
        int r13 = (r10 + r12) * 31;
        String r14 = this.email;
        if (r14 != null) goto L21;
        int r15 = 0;
    L22:
        int r16 = (r13 + r15) * 31;
        String r17 = this.picture;
        if (r17 != null) goto L25;
        int r18 = 0;
    L26:
        int r19 = (r16 + r18) * 31;
        Set<String> r20 = this.userFriends;
        if (r20 != null) goto L29;
        int r21 = 0;
    L30:
        int r22 = (r19 + r21) * 31;
        String r23 = this.userBirthday;
        if (r23 != null) goto L33;
        int r24 = 0;
    L34:
        int r25 = (r22 + r24) * 31;
        Map<String, Integer> r26 = this.userAgeRange;
        if (r26 != null) goto L37;
        int r27 = 0;
    L38:
        int r28 = (r25 + r27) * 31;
        Map<String, String> r29 = this.userHometown;
        if (r29 != null) goto L41;
        int r30 = 0;
    L42:
        int r31 = (r28 + r30) * 31;
        Map<String, String> r32 = this.userLocation;
        if (r32 != null) goto L45;
        int r33 = 0;
    L46:
        int r34 = (r31 + r33) * 31;
        String r35 = this.userGender;
        if (r35 != null) goto L49;
        int r36 = 0;
    L50:
        int r37 = (r34 + r36) * 31;
        String r38 = this.userLink;
        if (r38 == null) goto L55;
        r2 = r38.hashCode();
    L55:
        return r37 + r2;
    L49:
        r36 = r35.hashCode();
        goto L50
    L45:
        r33 = r32.hashCode();
        goto L46
    L41:
        r30 = r29.hashCode();
        goto L42
    L37:
        r27 = r26.hashCode();
        goto L38
    L33:
        r24 = r23.hashCode();
        goto L34
    L29:
        r21 = r20.hashCode();
        goto L30
    L25:
        r18 = r17.hashCode();
        goto L26
    L21:
        r15 = r14.hashCode();
        goto L22
    L17:
        r12 = r11.hashCode();
        goto L18
    L13:
        r9 = r8.hashCode();
        goto L14
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r0.hashCode();
        goto L6
    }

    @VisibleForTesting
    @NotNull
    public final String toEnCodedString() {
        String r0 = toString();
        Charset r1 = kotlin.text.b.b;
        if (r0 == null) goto L7;
        byte[] r2 = r0.getBytes(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).getBytes(charset)");
        String r3 = Base64.encodeToString(r2, 8);
        Intrinsics.checkNotNullExpressionValue(r3, "encodeToString(claimsJsonString.toByteArray(), Base64.URL_SAFE)");
        return r3;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @VisibleForTesting
    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() {
        JSONObject r0 = new JSONObject();
        r0.put("jti", this.jti);
        r0.put("iss", this.iss);
        r0.put("aud", this.aud);
        r0.put("nonce", this.nonce);
        r0.put("exp", this.exp);
        r0.put("iat", this.iat);
        String r1 = this.sub;
        if (r1 == null) goto L5;
        r0.put("sub", r1);
    L5:
        String r2 = this.name;
        if (r2 == null) goto L8;
        r0.put("name", r2);
    L8:
        String r3 = this.givenName;
        if (r3 == null) goto L11;
        r0.put("given_name", r3);
    L11:
        String r4 = this.middleName;
        if (r4 == null) goto L14;
        r0.put("middle_name", r4);
    L14:
        String r5 = this.familyName;
        if (r5 == null) goto L17;
        r0.put("family_name", r5);
    L17:
        String r6 = this.email;
        if (r6 == null) goto L20;
        r0.put("email", r6);
    L20:
        String r7 = this.picture;
        if (r7 == null) goto L24;
        r0.put("picture", r7);
    L24:
        if (this.userFriends == null) goto L26;
        r0.put("user_friends", new JSONArray(this.userFriends));
    L26:
        String r8 = this.userBirthday;
        if (r8 == null) goto L30;
        r0.put("user_birthday", r8);
    L30:
        if (this.userAgeRange == null) goto L33;
        r0.put("user_age_range", new JSONObject(this.userAgeRange));
    L33:
        if (this.userHometown == null) goto L36;
        r0.put("user_hometown", new JSONObject(this.userHometown));
    L36:
        if (this.userLocation == null) goto L38;
        r0.put("user_location", new JSONObject(this.userLocation));
    L38:
        String r9 = this.userGender;
        if (r9 == null) goto L41;
        r0.put("user_gender", r9);
    L41:
        String r10 = this.userLink;
        if (r10 == null) goto L44;
        r0.put("user_link", r10);
    L44:
        return r0;
    }

    @NotNull
    public String toString() {
        String r0 = toJSONObject$facebook_core_release().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "claimsJsonObject.toString()");
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "dest");
        r3.writeString(this.jti);
        r3.writeString(this.iss);
        r3.writeString(this.aud);
        r3.writeString(this.nonce);
        r3.writeLong(this.exp);
        r3.writeLong(this.iat);
        r3.writeString(this.sub);
        r3.writeString(this.name);
        r3.writeString(this.givenName);
        r3.writeString(this.middleName);
        r3.writeString(this.familyName);
        r3.writeString(this.email);
        r3.writeString(this.picture);
        if (this.userFriends != null) goto L5;
        ArrayList r5 = null;
    L6:
        r3.writeStringList(r5);
        r3.writeString(this.userBirthday);
        r3.writeMap(this.userAgeRange);
        r3.writeMap(this.userHometown);
        r3.writeMap(this.userLocation);
        r3.writeString(this.userGender);
        r3.writeString(this.userLink);
        return;
    L5:
        r5 = new ArrayList(this.userFriends);
        goto L6
    }
}
