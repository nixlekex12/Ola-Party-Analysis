package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
@KeepForSdk
public final class ClientSettings {

    @Nullable
    private final Account zaa;
    private final Set zab;
    private final Set zac;
    private final Map zad;
    private final int zae;

    @Nullable
    private final View zaf;
    private final String zag;
    private final String zah;
    private final SignInOptions zai;
    private Integer zaj;

    @KeepForSdk
    public static final class Builder {

        @Nullable
        private Account zaa;
        private b zab;
        private String zac;
        private String zad;
        private final SignInOptions zae;

        public Builder() {
            this.zae = SignInOptions.zaa;
        }

        @NonNull
        @KeepForSdk
        public ClientSettings build() {
            return new ClientSettings(this.zaa, this.zab, null, 0, null, this.zac, this.zad, this.zae, false);
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder setRealClientPackageName(@NonNull String r1) {
            this.zac = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final Builder zaa(@NonNull Collection r2) {
            if (this.zab != null) goto L5;
            this.zab = new b();
        L5:
            this.zab.addAll(r2);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final Builder zab(@Nullable Account r1) {
            this.zaa = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final Builder zac(@NonNull String r1) {
            this.zad = r1;
            return this;
        }
    }

    @KeepForSdk
    public ClientSettings(@NonNull Account r11, @NonNull Set<Scope> r12, @NonNull Map<Api<?>, zab> r13, int r14, @Nullable View r15, @NonNull String r16, @NonNull String r17, @Nullable SignInOptions r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, false);
    }

    public ClientSettings(@Nullable Account r1, @NonNull Set r2, @NonNull Map r3, int r4, @Nullable View r5, @NonNull String r6, @NonNull String r7, @Nullable SignInOptions r8, boolean r9) {
        this.zaa = r1;
        if (r2 != null) goto L5;
        Set r10 = Collections.emptySet();
    L6:
        this.zab = r10;
        if (r3 != null) goto L9;
        r3 = Collections.emptyMap();
    L9:
        this.zad = r3;
        this.zaf = r5;
        this.zae = r4;
        this.zag = r6;
        this.zah = r7;
        if (r8 != null) goto L12;
        r8 = SignInOptions.zaa;
    L12:
        this.zai = r8;
        HashSet r11 = new HashSet(r10);
        Iterator r12 = r3.values().iterator();
    L14:
        if (r12.hasNext() == false) goto L16;
        r11.addAll(((zab) r12.next()).zaa);
        goto L14
    L16:
        this.zac = Collections.unmodifiableSet(r11);
        return;
    L5:
        r10 = Collections.unmodifiableSet(r2);
        goto L6
    }

    @NonNull
    @KeepForSdk
    public static ClientSettings createDefault(@NonNull Context r1) {
        return new GoogleApiClient.Builder(r1).zaa();
    }

    @androidx.annotation.Nullable
    @KeepForSdk
    public Account getAccount() {
        return this.zaa;
    }

    @androidx.annotation.Nullable
    @KeepForSdk
    @Deprecated
    public String getAccountName() {
        Account r0 = this.zaa;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.name;
    }

    @NonNull
    @KeepForSdk
    public Account getAccountOrDefault() {
        Account r0 = this.zaa;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> getAllRequestedScopes() {
        return this.zac;
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> getApplicableScopes(@NonNull Api<?> r3) {
        zab r4 = (zab) this.zad.get(r3);
        if (r4 == null) goto L10;
        if (r4.zaa.isEmpty() == true) goto L10;
        HashSet r0 = new HashSet(this.zab);
        r0.addAll(r4.zaa);
        return r0;
    L10:
        return this.zab;
    }

    @KeepForSdk
    public int getGravityForPopups() {
        return this.zae;
    }

    @NonNull
    @KeepForSdk
    public String getRealClientPackageName() {
        return this.zag;
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> getRequiredScopes() {
        return this.zab;
    }

    @androidx.annotation.Nullable
    @KeepForSdk
    public View getViewForPopups() {
        return this.zaf;
    }

    @NonNull
    public final SignInOptions zaa() {
        return this.zai;
    }

    @androidx.annotation.Nullable
    public final Integer zab() {
        return this.zaj;
    }

    @androidx.annotation.Nullable
    public final String zac() {
        return this.zah;
    }

    @NonNull
    public final Map zad() {
        return this.zad;
    }

    public final void zae(@NonNull Integer r1) {
        this.zaj = r1;
    }
}
