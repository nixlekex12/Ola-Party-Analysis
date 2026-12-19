package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "GoogleSignInAccountCreator")
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = null;

    @NonNull
    @VisibleForTesting
    public static final Clock zaa = null;

    @SafeParcelable.VersionField(id = 1)
    final int zab;

    @SafeParcelable.Field(id = 10)
    final List zac;

    @Nullable
    @SafeParcelable.Field(getter = "getId", id = 2)
    private final String zad;

    @Nullable
    @SafeParcelable.Field(getter = "getIdToken", id = 3)
    private final String zae;

    @Nullable
    @SafeParcelable.Field(getter = "getEmail", id = 4)
    private final String zaf;

    @Nullable
    @SafeParcelable.Field(getter = "getDisplayName", id = 5)
    private final String zag;

    @Nullable
    @SafeParcelable.Field(getter = "getPhotoUrl", id = 6)
    private final Uri zah;

    @Nullable
    @SafeParcelable.Field(getter = "getServerAuthCode", id = 7)
    private String zai;

    @SafeParcelable.Field(getter = "getExpirationTimeSecs", id = 8)
    private final long zaj;

    @SafeParcelable.Field(getter = "getObfuscatedIdentifier", id = 9)
    private final String zak;

    @Nullable
    @SafeParcelable.Field(getter = "getGivenName", id = 11)
    private final String zal;

    @Nullable
    @SafeParcelable.Field(getter = "getFamilyName", id = 12)
    private final String zam;
    private final Set zan;

    static {
        CREATOR = new zab();
        zaa = DefaultClock.getInstance();
    }

    @SafeParcelable.Constructor
    GoogleSignInAccount(@SafeParcelable.Param(id = 1) int r2, @Nullable @SafeParcelable.Param(id = 2) String r3, @Nullable @SafeParcelable.Param(id = 3) String r4, @Nullable @SafeParcelable.Param(id = 4) String r5, @Nullable @SafeParcelable.Param(id = 5) String r6, @Nullable @SafeParcelable.Param(id = 6) Uri r7, @Nullable @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) long r9, @SafeParcelable.Param(id = 9) String r11, @SafeParcelable.Param(id = 10) List r12, @Nullable @SafeParcelable.Param(id = 11) String r13, @Nullable @SafeParcelable.Param(id = 12) String r14) {
        this.zan = new HashSet();
        this.zab = r2;
        this.zad = r3;
        this.zae = r4;
        this.zaf = r5;
        this.zag = r6;
        this.zah = r7;
        this.zai = r8;
        this.zaj = r9;
        this.zak = r11;
        this.zac = r12;
        this.zal = r13;
        this.zam = r14;
    }

    @NonNull
    @KeepForSdk
    public static GoogleSignInAccount createDefault() {
        return zae(new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google"), new HashSet());
    }

    @NonNull
    @KeepForSdk
    public static GoogleSignInAccount fromAccount(@NonNull Account r1) {
        return zae(r1, new b());
    }

    @NonNull
    public static GoogleSignInAccount zaa(@Nullable String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable String r20, @Nullable Uri r21, @Nullable Long r22, @NonNull String r23, @NonNull Set r24) {
        return new GoogleSignInAccount(3, r15, r16, r17, r18, r21, null, r22.longValue(), Preconditions.checkNotEmpty(r23), new ArrayList((Collection) Preconditions.checkNotNull(r24)), r19, r20);
    }

    @Nullable
    public static GoogleSignInAccount zab(@Nullable String r13) throws JSONException {
        String r1 = null;
        if (TextUtils.isEmpty(r13) == false) goto L5;
        return null;
    L5:
        JSONObject r0 = new JSONObject(r13);
        String r14 = r0.optString("photoUrl");
        if (TextUtils.isEmpty(r14) == true) goto L8;
        Uri r8 = Uri.parse(r14);
    L9:
        long r2 = Long.parseLong(r0.getString("expirationTime"));
        HashSet r11 = new HashSet();
        JSONArray r15 = r0.getJSONArray("grantedScopes");
        int r4 = r15.length();
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L12;
        r11.add(new Scope(r15.getString(r5)));
        r5 = r5 + 1;
        goto L10
    L12:
        String r16 = r0.optString("id");
        if (r0.has("tokenId") == false) goto L15;
        String r6 = r0.optString("tokenId");
    L17:
        if (r0.has("email") == false) goto L19;
        String r7 = r0.optString("email");
    L21:
        if (r0.has("displayName") == false) goto L23;
        String r9 = r0.optString("displayName");
    L25:
        if (r0.has("givenName") == false) goto L27;
        String r10 = r0.optString("givenName");
    L29:
        if (r0.has("familyName") == false) goto L31;
        String r12 = r0.optString("familyName");
    L32:
        GoogleSignInAccount r17 = zaa(r16, r6, r7, r9, r10, r12, r8, Long.valueOf(r2), r0.getString("obfuscatedIdentifier"), r11);
        if (r0.has("serverAuthCode") == false) goto L35;
        r1 = r0.optString("serverAuthCode");
    L35:
        r17.zai = r1;
        return r17;
    L31:
        r12 = null;
        goto L32
    L27:
        r10 = null;
        goto L29
    L23:
        r9 = null;
        goto L25
    L19:
        r7 = null;
        goto L21
    L15:
        r6 = null;
        goto L17
    L8:
        r8 = null;
        goto L9
    }

    private static GoogleSignInAccount zae(Account r10, Set r11) {
        return zaa(null, null, r10.name, null, null, null, null, 0L, r10.name, r11);
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof GoogleSignInAccount) == true) goto L11;
        return false;
    L11:
        GoogleSignInAccount r6 = (GoogleSignInAccount) r5;
        if (r6.zak.equals(this.zak) == true) goto L14;
    L16:
        return false;
    L14:
        if (r6.getRequestedScopes().equals(getRequestedScopes()) == false) goto L16;
        return true;
    }

    @Nullable
    public Account getAccount() {
        String r0 = this.zaf;
        if (r0 != null) goto L7;
        return null;
    L7:
        return new Account(r0, "com.google");
    }

    @Nullable
    public String getDisplayName() {
        return this.zag;
    }

    @Nullable
    public String getEmail() {
        return this.zaf;
    }

    @Nullable
    public String getFamilyName() {
        return this.zam;
    }

    @Nullable
    public String getGivenName() {
        return this.zal;
    }

    @NonNull
    public Set<Scope> getGrantedScopes() {
        return new HashSet(this.zac);
    }

    @Nullable
    public String getId() {
        return this.zad;
    }

    @Nullable
    public String getIdToken() {
        return this.zae;
    }

    @Nullable
    public Uri getPhotoUrl() {
        return this.zah;
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> getRequestedScopes() {
        HashSet r0 = new HashSet(this.zac);
        r0.addAll(this.zan);
        return r0;
    }

    @Nullable
    public String getServerAuthCode() {
        return this.zai;
    }

    public int hashCode() {
        int r0 = this.zak.hashCode() + 527;
        int r1 = r0 * 31;
        return r1 + getRequestedScopes().hashCode();
    }

    @KeepForSdk
    public boolean isExpired() {
        if ((zaa.currentTimeMillis() / 1000) < (this.zaj - 300)) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    @CanIgnoreReturnValue
    @KeepForSdk
    public GoogleSignInAccount requestExtraScopes(@NonNull Scope... r2) {
        if (r2 == null) goto L4;
        Collections.addAll(this.zan, r2);
    L4:
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zab);
        SafeParcelWriter.writeString(r5, 2, getId(), false);
        SafeParcelWriter.writeString(r5, 3, getIdToken(), false);
        SafeParcelWriter.writeString(r5, 4, getEmail(), false);
        SafeParcelWriter.writeString(r5, 5, getDisplayName(), false);
        SafeParcelWriter.writeParcelable(r5, 6, getPhotoUrl(), r6, false);
        SafeParcelWriter.writeString(r5, 7, getServerAuthCode(), false);
        SafeParcelWriter.writeLong(r5, 8, this.zaj);
        SafeParcelWriter.writeString(r5, 9, this.zak, false);
        SafeParcelWriter.writeTypedList(r5, 10, this.zac, false);
        SafeParcelWriter.writeString(r5, 11, getGivenName(), false);
        SafeParcelWriter.writeString(r5, 12, getFamilyName(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @NonNull
    public final String zac() {
        return this.zak;
    }

    @NonNull
    public final String zad() {
        JSONObject r0 = new JSONObject();
    L34:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        if (getId() == null) goto L7;
        r0.put("id", getId());     // Catch: JSONException -> L34
    L7:
        if (getIdToken() == null) goto L10;
        r0.put("tokenId", getIdToken());     // Catch: JSONException -> L34
    L10:
        if (getEmail() == null) goto L13;
        r0.put("email", getEmail());     // Catch: JSONException -> L34
    L13:
        if (getDisplayName() == null) goto L16;
        r0.put("displayName", getDisplayName());     // Catch: JSONException -> L34
    L16:
        if (getGivenName() == null) goto L19;
        r0.put("givenName", getGivenName());     // Catch: JSONException -> L34
    L19:
        if (getFamilyName() == null) goto L21;
        r0.put("familyName", getFamilyName());     // Catch: JSONException -> L34
    L21:
        Uri r1 = getPhotoUrl();     // Catch: JSONException -> L34
        if (r1 == null) goto L26;
        r0.put("photoUrl", r1.toString());     // Catch: JSONException -> L34
    L26:
        if (getServerAuthCode() == null) goto L28;
        r0.put("serverAuthCode", getServerAuthCode());     // Catch: JSONException -> L34
    L28:
        r0.put("expirationTime", this.zaj);     // Catch: JSONException -> L34
        r0.put("obfuscatedIdentifier", this.zak);     // Catch: JSONException -> L34
        JSONArray r2 = new JSONArray();     // Catch: JSONException -> L34
        List r3 = this.zac;     // Catch: JSONException -> L34
        Scope[] r4 = (Scope[]) r3.toArray(new Scope[r3.size()]);     // Catch: JSONException -> L34
        Arrays.sort(r4, zaa.zaa);     // Catch: JSONException -> L34
        int r5 = r4.length;     // Catch: JSONException -> L34
        int r6 = 0;
    L29:
        if (r6 >= r5) goto L31;
        r2.put(r4[r6].getScopeUri());     // Catch: JSONException -> L34
        r6 = r6 + 1;     // Catch: JSONException -> L34
        goto L29
    L31:
        r0.put("grantedScopes", r2);     // Catch: JSONException -> L34
        r0.remove("serverAuthCode");
        return r0.toString();
    }
}
