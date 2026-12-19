package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.a1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AuthenticationToken implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AuthenticationToken> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final AuthenticationTokenClaims claims;

    @NotNull
    private final String expectedNonce;

    @NotNull
    private final AuthenticationTokenHeader header;

    @NotNull
    private final String signature;

    @NotNull
    private final String token;

    @Metadata
    public static final class a implements Parcelable.Creator<AuthenticationToken> {
        a() {
        }

        @NotNull
        public AuthenticationToken a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new AuthenticationToken(r2);
        }

        @NotNull
        public AuthenticationToken[] b(int r1) {
            return new AuthenticationToken[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationToken createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationToken[] newArray(int r1) {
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
        @Nullable
        public final AuthenticationToken a() {
            return AuthenticationTokenManager.d.a().c();
        }

        @JvmStatic
        public final void b(@Nullable AuthenticationToken r2) {
            AuthenticationTokenManager.d.a().e(r2);
        }
    }

    static {
        Companion = new b(null);
        CREATOR = new a();
    }

    public AuthenticationToken(@NotNull Parcel r3) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        this.token = a1.n(r3.readString(), "token");
        this.expectedNonce = a1.n(r3.readString(), "expectedNonce");
        Parcelable r0 = r3.readParcelable(AuthenticationTokenHeader.class.getClassLoader());
        if (r0 == null) goto L11;
        this.header = (AuthenticationTokenHeader) r0;
        Parcelable r1 = r3.readParcelable(AuthenticationTokenClaims.class.getClassLoader());
        if (r1 == null) goto L9;
        this.claims = (AuthenticationTokenClaims) r1;
        this.signature = a1.n(r3.readString(), "signature");
        return;
    L9:
        throw new IllegalStateException("Required value was null.".toString());
    L11:
        throw new IllegalStateException("Required value was null.".toString());
    }

    @JvmOverloads
    public AuthenticationToken(@NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "token");
        Intrinsics.checkNotNullParameter(r9, "expectedNonce");
        a1.j(r8, "token");
        a1.j(r9, "expectedNonce");
        List r0 = kotlin.text.h.J0(r8, new String[]{"."}, false, 0, 6, null);
        if (r0.size() != 3) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L14;
        String r2 = (String) r0.get(0);
        String r3 = (String) r0.get(1);
        String r4 = (String) r0.get(2);
        this.token = r8;
        this.expectedNonce = r9;
        AuthenticationTokenHeader r10 = new AuthenticationTokenHeader(r2);
        this.header = r10;
        this.claims = new AuthenticationTokenClaims(r3, r9);
        if (isValidSignature(r2, r3, r4, r10.getKid()) == false) goto L12;
        this.signature = r4;
        return;
    L12:
        throw new IllegalArgumentException("Invalid Signature".toString());
    L14:
        throw new IllegalArgumentException("Invalid IdToken string".toString());
    L5:
        r1 = false;
        goto L6
    }

    public AuthenticationToken(@NotNull JSONObject r4) throws JSONException {
        Intrinsics.checkNotNullParameter(r4, "jsonObject");
        String r0 = r4.getString("token_string");
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObject.getString(TOKEN_STRING_KEY)");
        this.token = r0;
        String r1 = r4.getString("expected_nonce");
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.getString(EXPECTED_NONCE_KEY)");
        this.expectedNonce = r1;
        String r2 = r4.getString("signature");
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.getString(SIGNATURE_KEY)");
        this.signature = r2;
        JSONObject r3 = r4.getJSONObject("header");
        JSONObject r5 = r4.getJSONObject("claims");
        Intrinsics.checkNotNullExpressionValue(r3, "headerJSONObject");
        this.header = new AuthenticationTokenHeader(r3);
        AuthenticationTokenClaims.b r6 = AuthenticationTokenClaims.Companion;
        Intrinsics.checkNotNullExpressionValue(r5, "claimsJSONObject");
        this.claims = r6.a(r5);
    }

    @JvmStatic
    @Nullable
    public static final AuthenticationToken getCurrentAuthenticationToken() {
        return Companion.a();
    }

    private final boolean isValidSignature(String r3, String r4, String r5, String r6) {
        String r7 = com.facebook.internal.security.c.c(r6);     // Catch: Throwable -> L8
        if (r7 != null) goto L6;
        return false;
    L6:
        return com.facebook.internal.security.c.e(com.facebook.internal.security.c.b(r7), r3 + '.' + r4, r5);
    L8:
        return false;
    }

    @JvmStatic
    public static final void setCurrentAuthenticationToken(@Nullable AuthenticationToken r1) {
        Companion.b(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuthenticationToken) == true) goto L8;
        return false;
    L8:
        AuthenticationToken r6 = (AuthenticationToken) r5;
        if (Intrinsics.c(this.token, r6.token) == true) goto L11;
    L19:
        return false;
    L11:
        if (Intrinsics.c(this.expectedNonce, r6.expectedNonce) == false) goto L19;
        if (Intrinsics.c(this.header, r6.header) == false) goto L19;
        if (Intrinsics.c(this.claims, r6.claims) == false) goto L19;
        if (Intrinsics.c(this.signature, r6.signature) == false) goto L19;
        return true;
    }

    @NotNull
    public final AuthenticationTokenClaims getClaims() {
        return this.claims;
    }

    @NotNull
    public final String getExpectedNonce() {
        return this.expectedNonce;
    }

    @NotNull
    public final AuthenticationTokenHeader getHeader() {
        return this.header;
    }

    @NotNull
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return ((((((((527 + this.token.hashCode()) * 31) + this.expectedNonce.hashCode()) * 31) + this.header.hashCode()) * 31) + this.claims.hashCode()) * 31) + this.signature.hashCode();
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("token_string", this.token);
        r0.put("expected_nonce", this.expectedNonce);
        r0.put("header", this.header.toJSONObject$facebook_core_release());
        r0.put("claims", this.claims.toJSONObject$facebook_core_release());
        r0.put("signature", this.signature);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        r2.writeString(this.token);
        r2.writeString(this.expectedNonce);
        r2.writeParcelable(this.header, r3);
        r2.writeParcelable(this.claims, r3);
        r2.writeString(this.signature);
    }
}
