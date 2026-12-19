package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "GoogleSignInOptionsCreator")
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = null;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN = null;

    @NonNull
    public static final GoogleSignInOptions DEFAULT_SIGN_IN = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zaa = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zab = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zac = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zad = null;

    @NonNull
    @VisibleForTesting
    public static final Scope zae = null;
    private static final Comparator zag = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaf;

    @SafeParcelable.Field(getter = "getScopes", id = 2)
    private final ArrayList zah;

    @Nullable
    @SafeParcelable.Field(getter = "getAccount", id = 3)
    private Account zai;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 4)
    private boolean zaj;

    @SafeParcelable.Field(getter = "isServerAuthCodeRequested", id = 5)
    private final boolean zak;

    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", id = 6)
    private final boolean zal;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 7)
    private String zam;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomain", id = 8)
    private String zan;

    @SafeParcelable.Field(getter = "getExtensions", id = 9)
    private ArrayList zao;

    @Nullable
    @SafeParcelable.Field(getter = "getLogSessionId", id = 10)
    private String zap;
    private Map zaq;

    public static final class Builder {
        private Set zaa;
        private boolean zab;
        private boolean zac;
        private boolean zad;

        @Nullable
        private String zae;

        @Nullable
        private Account zaf;

        @Nullable
        private String zag;
        private Map zah;

        @Nullable
        private String zai;

        public Builder() {
            this.zaa = new HashSet();
            this.zah = new HashMap();
        }

        public Builder(@NonNull GoogleSignInOptions r3) {
            this.zaa = new HashSet();
            this.zah = new HashMap();
            Preconditions.checkNotNull(r3);
            this.zaa = new HashSet(GoogleSignInOptions.zah(r3));
            this.zab = GoogleSignInOptions.zal(r3);
            this.zac = GoogleSignInOptions.zaj(r3);
            this.zad = GoogleSignInOptions.zak(r3);
            this.zae = GoogleSignInOptions.zae(r3);
            this.zaf = GoogleSignInOptions.zaa(r3);
            this.zag = GoogleSignInOptions.zac(r3);
            this.zah = GoogleSignInOptions.zai(GoogleSignInOptions.zag(r3));
            this.zai = GoogleSignInOptions.zad(r3);
        }

        private final String zaa(String r3) {
            Preconditions.checkNotEmpty(r3);
            String r0 = this.zae;
            boolean r1 = true;
            if (r0 != null) goto L5;
        L8:
            Preconditions.checkArgument(r1, "two different server client ids provided");
            return r3;
        L5:
            if (r0.equals(r3) == true) goto L8;
            r1 = false;
            goto L8
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder addExtension(@NonNull GoogleSignInOptionsExtension r4) {
            if (this.zah.containsKey(Integer.valueOf(r4.getExtensionType())) == true) goto L10;
            List<Scope> r0 = r4.getImpliedScopes();
            if (r0 == null) goto L7;
            this.zaa.addAll(r0);
        L7:
            this.zah.put(Integer.valueOf(r4.getExtensionType()), new GoogleSignInOptionsExtensionParcelable(r4));
            return this;
        L10:
            throw new IllegalStateException("Only one extension per type may be added");
        }

        @NonNull
        public GoogleSignInOptions build() {
            if (this.zaa.contains(GoogleSignInOptions.zae) == false) goto L8;
            Set r0 = this.zaa;
            Scope r1 = GoogleSignInOptions.zad;
            if (r0.contains(r1) == false) goto L8;
            this.zaa.remove(r1);
        L8:
            if (this.zad == false) goto L15;
            if (this.zaf != null) goto L12;
        L13:
            requestId();
            goto L15
        L12:
            if (this.zaa.isEmpty() == false) goto L13;
        L15:
            return new GoogleSignInOptions(3, new ArrayList(this.zaa), this.zaf, this.zad, this.zab, this.zac, this.zae, this.zag, this.zah, this.zai, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestEmail() {
            this.zaa.add(GoogleSignInOptions.zab);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestId() {
            this.zaa.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestIdToken(@NonNull String r2) {
            this.zad = true;
            zaa(r2);
            this.zae = r2;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestProfile() {
            this.zaa.add(GoogleSignInOptions.zaa);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestScopes(@NonNull Scope r2, @NonNull Scope... r3) {
            this.zaa.add(r2);
            this.zaa.addAll(Arrays.asList(r3));
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestServerAuthCode(@NonNull String r2) {
            requestServerAuthCode(r2, false);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder requestServerAuthCode(@NonNull String r2, boolean r3) {
            this.zab = true;
            zaa(r2);
            this.zae = r2;
            this.zac = r3;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAccountName(@NonNull String r3) {
            this.zaf = new Account(Preconditions.checkNotEmpty(r3), "com.google");
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setHostedDomain(@NonNull String r1) {
            this.zag = Preconditions.checkNotEmpty(r1);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder setLogSessionId(@NonNull String r1) {
            this.zai = r1;
            return this;
        }
    }

    static {
        zaa = new Scope("profile");
        zab = new Scope("email");
        zac = new Scope("openid");
        Scope r0 = new Scope("https://www.googleapis.com/auth/games_lite");
        zad = r0;
        zae = new Scope("https://www.googleapis.com/auth/games");
        Builder r1 = new Builder();
        r1.requestId();
        r1.requestProfile();
        DEFAULT_SIGN_IN = r1.build();
        Builder r2 = new Builder();
        r2.requestScopes(r0, new Scope[0]);
        DEFAULT_GAMES_SIGN_IN = r2.build();
        CREATOR = new zae();
        zag = new zac();
    }

    @SafeParcelable.Constructor
    GoogleSignInOptions(@SafeParcelable.Param(id = 1) int r12, @SafeParcelable.Param(id = 2) ArrayList r13, @Nullable @SafeParcelable.Param(id = 3) Account r14, @SafeParcelable.Param(id = 4) boolean r15, @SafeParcelable.Param(id = 5) boolean r16, @SafeParcelable.Param(id = 6) boolean r17, @Nullable @SafeParcelable.Param(id = 7) String r18, @Nullable @SafeParcelable.Param(id = 8) String r19, @SafeParcelable.Param(id = 9) ArrayList r20, @Nullable @SafeParcelable.Param(id = 10) String r21) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, zam(r20), r21);
    }

    private GoogleSignInOptions(int r1, ArrayList r2, @Nullable Account r3, boolean r4, boolean r5, boolean r6, @Nullable String r7, @Nullable String r8, Map r9, @Nullable String r10) {
        this.zaf = r1;
        this.zah = r2;
        this.zai = r3;
        this.zaj = r4;
        this.zak = r5;
        this.zal = r6;
        this.zam = r7;
        this.zan = r8;
        this.zao = new ArrayList(r9.values());
        this.zaq = r9;
        this.zap = r10;
    }

    /* synthetic */ GoogleSignInOptions(int r12, ArrayList r13, Account r14, boolean r15, boolean r16, boolean r17, String r18, String r19, Map r20, String r21, zad r22) {
        this(3, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    static /* bridge */ /* synthetic */ Account zaa(GoogleSignInOptions r0) {
        return r0.zai;
    }

    @Nullable
    public static GoogleSignInOptions zab(@Nullable String r17) throws JSONException {
        String r1 = null;
        if (TextUtils.isEmpty(r17) == false) goto L5;
        return null;
    L5:
        JSONObject r0 = new JSONObject(r17);
        HashSet r2 = new HashSet();
        JSONArray r3 = r0.getJSONArray("scopes");
        int r4 = r3.length();
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L9;
        r2.add(new Scope(r3.getString(r5)));
        r5 = r5 + 1;
        goto L6
    L9:
        if (r0.has("accountName") == false) goto L11;
        String r6 = r0.optString("accountName");
    L13:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        Account r9 = new Account(r6, "com.google");
    L16:
        ArrayList r8 = new ArrayList(r2);
        boolean r10 = r0.getBoolean("idTokenRequested");
        boolean r11 = r0.getBoolean("serverAuthRequested");
        boolean r12 = r0.getBoolean("forceCodeForRefreshToken");
        if (r0.has("serverClientId") == false) goto L19;
        String r13 = r0.optString("serverClientId");
    L21:
        if (r0.has("hostedDomain") == false) goto L24;
        r1 = r0.optString("hostedDomain");
    L24:
        return new GoogleSignInOptions(3, r8, r9, r10, r11, r12, r13, r1, new HashMap(), null);
    L19:
        r13 = null;
        goto L21
    L15:
        r9 = null;
        goto L16
    L11:
        r6 = null;
        goto L13
    }

    static /* bridge */ /* synthetic */ String zac(GoogleSignInOptions r0) {
        return r0.zan;
    }

    static /* bridge */ /* synthetic */ String zad(GoogleSignInOptions r0) {
        return r0.zap;
    }

    static /* bridge */ /* synthetic */ String zae(GoogleSignInOptions r0) {
        return r0.zam;
    }

    static /* bridge */ /* synthetic */ ArrayList zag(GoogleSignInOptions r0) {
        return r0.zao;
    }

    static /* bridge */ /* synthetic */ ArrayList zah(GoogleSignInOptions r0) {
        return r0.zah;
    }

    static /* bridge */ /* synthetic */ Map zai(List r0) {
        return zam(r0);
    }

    static /* bridge */ /* synthetic */ boolean zaj(GoogleSignInOptions r0) {
        return r0.zal;
    }

    static /* bridge */ /* synthetic */ boolean zak(GoogleSignInOptions r0) {
        return r0.zaj;
    }

    static /* bridge */ /* synthetic */ boolean zal(GoogleSignInOptions r0) {
        return r0.zak;
    }

    private static Map zam(@Nullable List r3) {
        HashMap r0 = new HashMap();
        if (r3 != null) goto L5;
        return r0;
    L5:
        Iterator r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        GoogleSignInOptionsExtensionParcelable r1 = (GoogleSignInOptionsExtensionParcelable) r4.next();
        r0.put(Integer.valueOf(r1.getType()), r1);
        goto L7
    L9:
        return r0;
    }

    public boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L42;
        return false;
    L42:
        GoogleSignInOptions r5 = (GoogleSignInOptions) r4;     // Catch: ClassCastException -> L41
        if (this.zao.size() > 0) goto L40;
        if (r5.zao.size() > 0) goto L40;
        if (this.zah.size() != r5.getScopes().size()) goto L40;
        if (this.zah.containsAll(r5.getScopes()) == false) goto L40;
        Account r1 = this.zai;     // Catch: ClassCastException -> L41
        if (r1 != null) goto L21;
        if (r5.getAccount() != null) goto L40;
    L23:
        if (TextUtils.isEmpty(this.zam) == false) goto L28;
        if (TextUtils.isEmpty(r5.getServerClientId()) == false) goto L40;
    L31:
        if (this.zal != r5.isForceCodeForRefreshToken()) goto L40;
        if (this.zaj != r5.isIdTokenRequested()) goto L40;
        if (this.zak != r5.isServerAuthCodeRequested()) goto L40;
        if (TextUtils.equals(this.zap, r5.getLogSessionId()) == false) goto L40;
        return true;
    L28:
        if (this.zam.equals(r5.getServerClientId()) == true) goto L31;
    L21:
        if (r1.equals(r5.getAccount()) == true) goto L23;
    L40:
        return false;
    }

    @Nullable
    @KeepForSdk
    public Account getAccount() {
        return this.zai;
    }

    @NonNull
    @KeepForSdk
    public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
        return this.zao;
    }

    @Nullable
    @KeepForSdk
    public String getLogSessionId() {
        return this.zap;
    }

    @NonNull
    public Scope[] getScopeArray() {
        ArrayList r0 = this.zah;
        return (Scope[]) r0.toArray(new Scope[r0.size()]);
    }

    @NonNull
    @KeepForSdk
    public ArrayList<Scope> getScopes() {
        return new ArrayList(this.zah);
    }

    @Nullable
    @KeepForSdk
    public String getServerClientId() {
        return this.zam;
    }

    public int hashCode() {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = this.zah;
        int r2 = r1.size();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.add(((Scope) r1.get(r3)).getScopeUri());
        r3 = r3 + 1;
        goto L3
    L5:
        Collections.sort(r0);
        HashAccumulator r4 = new HashAccumulator();
        r4.addObject(r0);
        r4.addObject(this.zai);
        r4.addObject(this.zam);
        r4.zaa(this.zal);
        r4.zaa(this.zaj);
        r4.zaa(this.zak);
        r4.addObject(this.zap);
        return r4.hash();
    }

    @KeepForSdk
    public boolean isForceCodeForRefreshToken() {
        return this.zal;
    }

    @KeepForSdk
    public boolean isIdTokenRequested() {
        return this.zaj;
    }

    @KeepForSdk
    public boolean isServerAuthCodeRequested() {
        return this.zak;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zaf);
        SafeParcelWriter.writeTypedList(r5, 2, getScopes(), false);
        SafeParcelWriter.writeParcelable(r5, 3, getAccount(), r6, false);
        SafeParcelWriter.writeBoolean(r5, 4, isIdTokenRequested());
        SafeParcelWriter.writeBoolean(r5, 5, isServerAuthCodeRequested());
        SafeParcelWriter.writeBoolean(r5, 6, isForceCodeForRefreshToken());
        SafeParcelWriter.writeString(r5, 7, getServerClientId(), false);
        SafeParcelWriter.writeString(r5, 8, this.zan, false);
        SafeParcelWriter.writeTypedList(r5, 9, getExtensions(), false);
        SafeParcelWriter.writeString(r5, 10, getLogSessionId(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    @NonNull
    public final String zaf() {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();     // Catch: JSONException -> L18
        Collections.sort(this.zah, zag);     // Catch: JSONException -> L18
        Iterator r2 = this.zah.iterator();     // Catch: JSONException -> L18
    L5:
        if (r2.hasNext() == false) goto L7;
        r1.put(((Scope) r2.next()).getScopeUri());     // Catch: JSONException -> L18
        goto L5
    L7:
        r0.put("scopes", r1);     // Catch: JSONException -> L18
        Account r3 = this.zai;     // Catch: JSONException -> L18
        if (r3 == null) goto L10;
        r0.put("accountName", r3.name);     // Catch: JSONException -> L18
    L10:
        r0.put("idTokenRequested", this.zaj);     // Catch: JSONException -> L18
        r0.put("forceCodeForRefreshToken", this.zal);     // Catch: JSONException -> L18
        r0.put("serverAuthRequested", this.zak);     // Catch: JSONException -> L18
        if (TextUtils.isEmpty(this.zam) == true) goto L14;
        r0.put("serverClientId", this.zam);     // Catch: JSONException -> L18
    L14:
        if (TextUtils.isEmpty(this.zan) == true) goto L17;
        r0.put("hostedDomain", this.zan);     // Catch: JSONException -> L18
    L17:
        return r0.toString();
    L18:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
