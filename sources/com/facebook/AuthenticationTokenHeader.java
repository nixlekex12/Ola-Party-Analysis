package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.a1;
import java.nio.charset.Charset;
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
public final class AuthenticationTokenHeader implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = null;

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final String alg;

    @NotNull
    private final String kid;

    @NotNull
    private final String typ;

    @Metadata
    public static final class a implements Parcelable.Creator<AuthenticationTokenHeader> {
        a() {
        }

        @NotNull
        public AuthenticationTokenHeader a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            return new AuthenticationTokenHeader(r2);
        }

        @NotNull
        public AuthenticationTokenHeader[] b(int r1) {
            return new AuthenticationTokenHeader[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationTokenHeader createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AuthenticationTokenHeader[] newArray(int r1) {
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

    public AuthenticationTokenHeader(@NotNull Parcel r3) {
        Intrinsics.checkNotNullParameter(r3, "parcel");
        this.alg = a1.n(r3.readString(), "alg");
        this.typ = a1.n(r3.readString(), "typ");
        this.kid = a1.n(r3.readString(), "kid");
    }

    public AuthenticationTokenHeader(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "encodedHeaderString");
        if (isValidHeader(r3) == false) goto L7;
        byte[] r4 = Base64.decode(r3, 0);
        Intrinsics.checkNotNullExpressionValue(r4, "decodedBytes");
        JSONObject r5 = new JSONObject(new String(r4, kotlin.text.b.b));
        String r0 = r5.getString("alg");
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObj.getString(\"alg\")");
        this.alg = r0;
        String r1 = r5.getString("typ");
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObj.getString(\"typ\")");
        this.typ = r1;
        String r6 = r5.getString("kid");
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObj.getString(\"kid\")");
        this.kid = r6;
        return;
    L7:
        throw new IllegalArgumentException("Invalid Header".toString());
    }

    @VisibleForTesting
    public AuthenticationTokenHeader(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "alg");
        Intrinsics.checkNotNullParameter(r3, "typ");
        Intrinsics.checkNotNullParameter(r4, "kid");
        this.alg = r2;
        this.typ = r3;
        this.kid = r4;
    }

    public AuthenticationTokenHeader(@NotNull JSONObject r3) throws JSONException {
        Intrinsics.checkNotNullParameter(r3, "jsonObject");
        String r0 = r3.getString("alg");
        Intrinsics.checkNotNullExpressionValue(r0, "jsonObject.getString(\"alg\")");
        this.alg = r0;
        String r1 = r3.getString("typ");
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.getString(\"typ\")");
        this.typ = r1;
        String r4 = r3.getString("kid");
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObject.getString(\"kid\")");
        this.kid = r4;
    }

    private final boolean isValidHeader(String r6) {
        a1.j(r6, "encodedHeaderString");
        byte[] r7 = Base64.decode(r6, 0);
        Intrinsics.checkNotNullExpressionValue(r7, "decodedBytes");
        JSONObject r8 = new JSONObject(new String(r7, kotlin.text.b.b));     // Catch: JSONException -> L25
        String r2 = r8.optString("alg");     // Catch: JSONException -> L25
        Intrinsics.checkNotNullExpressionValue(r2, "alg");     // Catch: JSONException -> L25
        if (r2.length() <= 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == true) goto L9;
    L11:
        boolean r1 = false;
    L12:
        String r3 = r8.optString("kid");     // Catch: JSONException -> L25
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObj.optString(\"kid\")");     // Catch: JSONException -> L25
        if (r3.length() <= 0) goto L15;
        boolean r4 = true;
    L16:
        String r9 = r8.optString("typ");     // Catch: JSONException -> L25
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObj.optString(\"typ\")");     // Catch: JSONException -> L25
        if (r9.length() <= 0) goto L19;
        boolean r10 = true;
    L20:
        if (r1 == false) goto L28;
        if (r4 == false) goto L29;
        if (r10 == false) goto L30;
        return true;
    L30:
        return false;
    L29:
        return false;
    L28:
        return false;
    L19:
        r10 = false;
        goto L20
    L15:
        r4 = false;
        goto L16
    L9:
        if (Intrinsics.c(r2, "RS256") == false) goto L11;
        r1 = true;
        goto L12
    L6:
        r0 = false;
    L31:
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AuthenticationTokenHeader) == true) goto L8;
        return false;
    L8:
        AuthenticationTokenHeader r6 = (AuthenticationTokenHeader) r5;
        if (Intrinsics.c(this.alg, r6.alg) == true) goto L11;
    L15:
        return false;
    L11:
        if (Intrinsics.c(this.typ, r6.typ) == false) goto L15;
        if (Intrinsics.c(this.kid, r6.kid) == false) goto L15;
        return true;
    }

    @NotNull
    public final String getAlg() {
        return this.alg;
    }

    @NotNull
    public final String getKid() {
        return this.kid;
    }

    @NotNull
    public final String getTyp() {
        return this.typ;
    }

    public int hashCode() {
        return ((((527 + this.alg.hashCode()) * 31) + this.typ.hashCode()) * 31) + this.kid.hashCode();
    }

    @VisibleForTesting
    @NotNull
    public final String toEnCodedString() {
        String r0 = toString();
        Charset r1 = kotlin.text.b.b;
        if (r0 == null) goto L7;
        byte[] r2 = r0.getBytes(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).getBytes(charset)");
        String r3 = Base64.encodeToString(r2, 0);
        Intrinsics.checkNotNullExpressionValue(r3, "encodeToString(claimsJsonString.toByteArray(), Base64.DEFAULT)");
        return r3;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() {
        JSONObject r0 = new JSONObject();
        r0.put("alg", this.alg);
        r0.put("typ", this.typ);
        r0.put("kid", this.kid);
        return r0;
    }

    @NotNull
    public String toString() {
        String r0 = toJSONObject$facebook_core_release().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "headerJsonObject.toString()");
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        r1.writeString(this.alg);
        r1.writeString(this.typ);
        r1.writeString(this.kid);
    }
}
