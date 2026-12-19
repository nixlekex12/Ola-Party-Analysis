package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.api.internal.zak;
import com.google.android.gms.common.api.internal.zat;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class GoogleApiClient {

    @GuardedBy
    private static final Set zaa = null;

    @Deprecated
    public static final class Builder {

        @Nullable
        private Account zaa;
        private final Set zab;
        private final Set zac;
        private int zad;
        private View zae;
        private String zaf;
        private String zag;
        private final Map zah;
        private final Context zai;
        private final Map zaj;
        private LifecycleActivity zak;
        private int zal;

        @Nullable
        private OnConnectionFailedListener zam;
        private Looper zan;
        private GoogleApiAvailability zao;
        private Api.AbstractClientBuilder zap;
        private final ArrayList zaq;
        private final ArrayList zar;

        public Builder(@NonNull Context r2) {
            this.zab = new HashSet();
            this.zac = new HashSet();
            this.zah = new a();
            this.zaj = new a();
            this.zal = -1;
            this.zao = GoogleApiAvailability.getInstance();
            this.zap = com.google.android.gms.signin.zad.zac;
            this.zaq = new ArrayList();
            this.zar = new ArrayList();
            this.zai = r2;
            this.zan = r2.getMainLooper();
            this.zaf = r2.getPackageName();
            this.zag = r2.getClass().getName();
        }

        public Builder(@NonNull Context r1, @NonNull ConnectionCallbacks r2, @NonNull OnConnectionFailedListener r3) {
            this(r1);
            Preconditions.checkNotNull(r2, "Must provide a connected listener");
            this.zaq.add(r2);
            Preconditions.checkNotNull(r3, "Must provide a connection failed listener");
            this.zar.add(r3);
        }

        private final void zab(Api r4, @Nullable Api.ApiOptions r5, Scope... r6) {
            HashSet r1 = new HashSet(((Api.BaseClientBuilder) Preconditions.checkNotNull(r4.zac(), "Base client builder must not be null")).getImpliedScopes(r5));
            int r7 = r6.length;
            int r0 = 0;
        L3:
            if (r0 >= r7) goto L5;
            r1.add(r6[r0]);
            r0 = r0 + 1;
            goto L3
        L5:
            this.zah.put(r4, new com.google.android.gms.common.internal.zab(r1));
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder addApi(@NonNull Api<? extends Api.ApiOptions.NotRequiredOptions> r3) {
            Preconditions.checkNotNull(r3, "Api must not be null");
            this.zaj.put(r3, null);
            List<Scope> r4 = ((Api.BaseClientBuilder) Preconditions.checkNotNull(r3.zac(), "Base client builder must not be null")).getImpliedScopes(null);
            this.zac.addAll(r4);
            this.zab.addAll(r4);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public <O extends Api.ApiOptions.HasOptions> Builder addApi(@NonNull Api<O> r2, @NonNull O r3) {
            Preconditions.checkNotNull(r2, "Api must not be null");
            Preconditions.checkNotNull(r3, "Null options are not permitted for this Api");
            this.zaj.put(r2, r3);
            List<Scope> r4 = ((Api.BaseClientBuilder) Preconditions.checkNotNull(r2.zac(), "Base client builder must not be null")).getImpliedScopes(r3);
            this.zac.addAll(r4);
            this.zab.addAll(r4);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public <O extends Api.ApiOptions.HasOptions> Builder addApiIfAvailable(@NonNull Api<O> r2, @NonNull O r3, @NonNull Scope... r4) {
            Preconditions.checkNotNull(r2, "Api must not be null");
            Preconditions.checkNotNull(r3, "Null options are not permitted for this Api");
            this.zaj.put(r2, r3);
            zab(r2, r3, r4);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public <T extends Api.ApiOptions.NotRequiredOptions> Builder addApiIfAvailable(@NonNull Api<? extends Api.ApiOptions.NotRequiredOptions> r3, @NonNull Scope... r4) {
            Preconditions.checkNotNull(r3, "Api must not be null");
            this.zaj.put(r3, null);
            zab(r3, null, r4);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder addConnectionCallbacks(@NonNull ConnectionCallbacks r2) {
            Preconditions.checkNotNull(r2, "Listener must not be null");
            this.zaq.add(r2);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder addOnConnectionFailedListener(@NonNull OnConnectionFailedListener r2) {
            Preconditions.checkNotNull(r2, "Listener must not be null");
            this.zar.add(r2);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder addScope(@NonNull Scope r2) {
            Preconditions.checkNotNull(r2, "Scope must not be null");
            this.zab.add(r2);
            return this;
        }

        @NonNull
        @ResultIgnorabilityUnspecified
        public GoogleApiClient build() {
            Preconditions.checkArgument(!this.zaj.isEmpty(), "must call addApi() to add at least one API");
            ClientSettings r0 = zaa();
            Map r3 = r0.zad();
            a r11 = new a();
            a r14 = new a();
            ArrayList r15 = new ArrayList();
            Iterator r12 = this.zaj.keySet().iterator();
            Api r16 = null;
            boolean r17 = false;
        L4:
            if (r12.hasNext() == false) goto L20;
            Api r10 = (Api) r12.next();
            Object r18 = this.zaj.get(r10);
            if (r3.get(r10) == null) goto L8;
            boolean r4 = true;
        L9:
            r11.put(r10, Boolean.valueOf(r4));
            zat r9 = new zat(r10, r4);
            r15.add(r9);
            Api.AbstractClientBuilder r19 = (Api.AbstractClientBuilder) Preconditions.checkNotNull(r10.zaa());
            Api.Client r5 = r19.buildClient(this.zai, this.zan, r0, r18, r9, r9);
            r14.put(r10.zab(), r5);
            if (r19.getPriority() != 1) goto L15;
            if (r18 == null) goto L13;
            r17 = true;
            goto L15
        L13:
            r17 = false;
        L15:
            if (r5.providesSignIn() == false) goto L4;
            if (r16 != null) goto L19;
            r16 = r10;
            goto L4
        L19:
            throw new IllegalStateException(r10.zad() + " cannot be used with " + r16.zad());
        L8:
            r4 = false;
            goto L9
        L20:
            if (r16 == null) goto L29;
            if (r17 == true) goto L28;
            if (this.zaa != null) goto L25;
            boolean r6 = true;
        L26:
            Preconditions.checkState(r6, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", new Object[]{r16.zad()});
            Preconditions.checkState(this.zab.equals(this.zac), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", new Object[]{r16.zad()});
            goto L29
        L25:
            r6 = false;
            goto L26
        L28:
            throw new IllegalStateException("With using " + r16.zad() + ", GamesOptions can only be specified within GoogleSignInOptions.Builder");
        L29:
            zabe r2 = new zabe(this.zai, new ReentrantLock(), this.zan, r0, this.zao, this.zap, r11, this.zaq, this.zar, r14, this.zal, zabe.zad(r14.values(), true), r15);
            Set r7 = GoogleApiClient.zaq();
            monitor-enter(r7);
            GoogleApiClient.zaq().add(r2);     // Catch: Throwable -> L37
            monitor-exit(r7);     // Catch: Throwable -> L37
            if (this.zal < 0) goto L36;
            zak.zaa(this.zak).zad(this.zal, r2, this.zam);
        L36:
            return r2;
        L37:
            th = move-exception;
            throw th;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder enableAutoManage(@NonNull FragmentActivity r3, int r4, @Nullable OnConnectionFailedListener r5) {
            LifecycleActivity r0 = new LifecycleActivity(r3);
            if (r4 < 0) goto L5;
            boolean r6 = true;
        L6:
            Preconditions.checkArgument(r6, "clientId must be non-negative");
            this.zal = r4;
            this.zam = r5;
            this.zak = r0;
            return this;
        L5:
            r6 = false;
            goto L6
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder enableAutoManage(@NonNull FragmentActivity r2, @Nullable OnConnectionFailedListener r3) {
            enableAutoManage(r2, 0, r3);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setAccountName(@NonNull String r3) {
            if (r3 != null) goto L4;
            Account r4 = null;
        L5:
            this.zaa = r4;
            return this;
        L4:
            r4 = new Account(r3, "com.google");
            goto L5
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setGravityForPopups(int r1) {
            this.zad = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setHandler(@NonNull Handler r2) {
            Preconditions.checkNotNull(r2, "Handler must not be null");
            this.zan = r2.getLooper();
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder setViewForPopups(@NonNull View r2) {
            Preconditions.checkNotNull(r2, "View must not be null");
            this.zae = r2;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public Builder useDefaultAccount() {
            setAccountName(HuaweiApiClientImpl.DEFAULT_ACCOUNT);
            return this;
        }

        @NonNull
        @VisibleForTesting
        public final ClientSettings zaa() {
            SignInOptions r0 = SignInOptions.zaa;
            Map r1 = this.zaj;
            Api r2 = com.google.android.gms.signin.zad.zag;
            if (r1.containsKey(r2) == false) goto L5;
            r0 = (SignInOptions) this.zaj.get(r2);
        L5:
            Account r3 = this.zaa;
            Set r4 = this.zab;
            Map r5 = this.zah;
            int r6 = this.zad;
            View r7 = this.zae;
            String r8 = this.zaf;
            String r9 = this.zag;
            return new ClientSettings(r3, r4, r5, r6, r7, r8, r9, r0, false);
        }
    }

    @Deprecated
    public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
    }

    @Deprecated
    public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
    }

    static {
        zaa = Collections.newSetFromMap(new WeakHashMap());
    }

    public GoogleApiClient() {
    }

    public static void dumpAll(@NonNull String r7, @NonNull FileDescriptor r8, @NonNull PrintWriter r9, @NonNull String[] r10) {
        Set r0 = zaa;
        monitor-enter(r0);
        String r1 = r7 + "  ";     // Catch: Throwable -> L10
        Iterator r2 = r0.iterator();     // Catch: Throwable -> L10
        int r3 = 0;
    L6:
        if (r2.hasNext() == false) goto L8;
        GoogleApiClient r4 = (GoogleApiClient) r2.next();     // Catch: Throwable -> L10
        r9.append(r7).append("GoogleApiClient#").println(r3);     // Catch: Throwable -> L10
        r4.dump(r1, r8, r9, r10);     // Catch: Throwable -> L10
        r3 = r3 + 1;     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @NonNull
    @KeepForSdk
    public static Set<GoogleApiClient> getAllClients() {
        Set<GoogleApiClient> r0 = zaa;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ Set zaq() {
        return zaa;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public abstract ConnectionResult blockingConnect();

    @NonNull
    @ResultIgnorabilityUnspecified
    public abstract ConnectionResult blockingConnect(long r1, @NonNull TimeUnit r3);

    @NonNull
    public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int r1) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(@NonNull String r1, @NonNull FileDescriptor r2, @NonNull PrintWriter r3, @NonNull String[] r4);

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(@NonNull T r1) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(@NonNull T r1) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    public <C extends Api.Client> C getClient(@NonNull Api.AnyClientKey<C> r1) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public abstract ConnectionResult getConnectionResult(@NonNull Api<?> r1);

    @NonNull
    @KeepForSdk
    public Context getContext() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    @KeepForSdk
    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public boolean hasApi(@NonNull Api<?> r1) {
        throw new UnsupportedOperationException();
    }

    public abstract boolean hasConnectedApi(@NonNull Api<?> r1);

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract boolean isConnectionCallbacksRegistered(@NonNull ConnectionCallbacks r1);

    public abstract boolean isConnectionFailedListenerRegistered(@NonNull OnConnectionFailedListener r1);

    @KeepForSdk
    public boolean maybeSignIn(@NonNull SignInConnectionListener r1) {
        throw new UnsupportedOperationException();
    }

    @KeepForSdk
    public void maybeSignOut() {
        throw new UnsupportedOperationException();
    }

    public abstract void reconnect();

    public abstract void registerConnectionCallbacks(@NonNull ConnectionCallbacks r1);

    public abstract void registerConnectionFailedListener(@NonNull OnConnectionFailedListener r1);

    @NonNull
    @KeepForSdk
    public <L> ListenerHolder<L> registerListener(@NonNull L r1) {
        throw new UnsupportedOperationException();
    }

    public abstract void stopAutoManage(@NonNull FragmentActivity r1);

    public abstract void unregisterConnectionCallbacks(@NonNull ConnectionCallbacks r1);

    public abstract void unregisterConnectionFailedListener(@NonNull OnConnectionFailedListener r1);

    public void zao(zada r1) {
        throw new UnsupportedOperationException();
    }

    public void zap(zada r1) {
        throw new UnsupportedOperationException();
    }
}
