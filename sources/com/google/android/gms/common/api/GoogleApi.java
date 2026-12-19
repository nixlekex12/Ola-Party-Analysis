package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {

    @NonNull
    protected final GoogleApiManager zaa;
    private final Context zab;

    @Nullable
    private final String zac;
    private final Api zad;
    private final Api.ApiOptions zae;
    private final ApiKey zaf;
    private final Looper zag;
    private final int zah;

    @NotOnlyInitialized
    private final GoogleApiClient zai;
    private final StatusExceptionMapper zaj;

    @KeepForSdk
    public static class Settings {

        @NonNull
        @KeepForSdk
        public static final Settings DEFAULT_SETTINGS = null;

        @NonNull
        public final StatusExceptionMapper zaa;

        @NonNull
        public final Looper zab;

        @KeepForSdk
        public static class Builder {
            private StatusExceptionMapper zaa;
            private Looper zab;

            @KeepForSdk
            public Builder() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @NonNull
            @KeepForSdk
            public Settings build() {
                if (this.zaa != null) goto L6;
                this.zaa = new ApiExceptionMapper();
            L6:
                if (this.zab != null) goto L8;
                this.zab = Looper.getMainLooper();
            L8:
                Account r3 = null;
                return new Settings(this.zaa, r3, this.zab, 0 == true ? 1 : 0);
            }

            @NonNull
            @CanIgnoreReturnValue
            @KeepForSdk
            public Builder setLooper(@NonNull Looper r2) {
                Preconditions.checkNotNull(r2, "Looper must not be null.");
                this.zab = r2;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            @KeepForSdk
            public Builder setMapper(@NonNull StatusExceptionMapper r2) {
                Preconditions.checkNotNull(r2, "StatusExceptionMapper must not be null.");
                this.zaa = r2;
                return this;
            }
        }

        static {
            DEFAULT_SETTINGS = new Builder().build();
        }

        @KeepForSdk
        private Settings(StatusExceptionMapper r1, Account r2, Looper r3) {
            this.zaa = r1;
            this.zab = r3;
        }

        /* synthetic */ Settings(StatusExceptionMapper r1, Account r2, Looper r3, zae r4) {
            this(r1, null, r3);
        }
    }

    @KeepForSdk
    @MainThread
    public GoogleApi(@NonNull Activity r7, @NonNull Api<O> r8, @NonNull O r9, @NonNull Settings r10) {
        this(r7, r7, r8, r9, r10);
    }

    @KeepForSdk
    @Deprecated
    public GoogleApi(@NonNull Activity r2, @NonNull Api<O> r3, @NonNull O r4, @NonNull StatusExceptionMapper r5) {
        Settings.Builder r0 = new Settings.Builder();
        r0.setMapper(r5);
        r0.setLooper(r2.getMainLooper());
        this(r2, r3, r4, r0.build());
    }

    private GoogleApi(@NonNull Context r6, @Nullable Activity r7, Api r8, Api.ApiOptions r9, Settings r10) {
        Preconditions.checkNotNull(r6, "Null context is not permitted.");
        Preconditions.checkNotNull(r8, "Api must not be null.");
        Preconditions.checkNotNull(r10, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.zab = (Context) Preconditions.checkNotNull(r6.getApplicationContext(), "The provided context did not have an application context.");
        String r1 = null;
        if (PlatformVersion.isAtLeastR() == true) goto L16;
    L7:
        this.zac = r1;
        this.zad = r8;
        this.zae = r9;
        this.zag = r10.zab;
        ApiKey r11 = ApiKey.getSharedApiKey(r8, r9, r1);
        this.zaf = r11;
        this.zai = new zabv(this);
        GoogleApiManager r12 = GoogleApiManager.zak(this.zab);
        this.zaa = r12;
        this.zah = r12.zaa();
        this.zaj = r10.zaa;
        if (r7 != null) goto L10;
    L14:
        r12.zaz(this);
        return;
    L10:
        if ((r7 instanceof GoogleApiActivity) == true) goto L14;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L14;
        zaae.zad(r7, r12, r11);
        goto L14
    L16:
        r1 = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(r6, new Object[0]);     // Catch: Throwable -> L6
        goto L7
    }

    @KeepForSdk
    @Deprecated
    public GoogleApi(@NonNull Context r2, @NonNull Api<O> r3, @NonNull O r4, @NonNull Looper r5, @NonNull StatusExceptionMapper r6) {
        Settings.Builder r0 = new Settings.Builder();
        r0.setLooper(r5);
        r0.setMapper(r6);
        this(r2, r3, r4, r0.build());
    }

    @KeepForSdk
    public GoogleApi(@NonNull Context r7, @NonNull Api<O> r8, @NonNull O r9, @NonNull Settings r10) {
        this(r7, null, r8, r9, r10);
    }

    @KeepForSdk
    @Deprecated
    public GoogleApi(@NonNull Context r2, @NonNull Api<O> r3, @NonNull O r4, @NonNull StatusExceptionMapper r5) {
        Settings.Builder r0 = new Settings.Builder();
        r0.setMapper(r5);
        this(r2, r3, r4, r0.build());
    }

    private final BaseImplementation.ApiMethodImpl zad(int r2, @NonNull BaseImplementation.ApiMethodImpl r3) {
        r3.zak();
        this.zaa.zau(this, r2, r3);
        return r3;
    }

    private final Task zae(int r8, @NonNull TaskApiCall r9) {
        TaskCompletionSource r6 = new TaskCompletionSource();
        this.zaa.zav(this, r8, r9, r6, this.zaj);
        return r6.getTask();
    }

    @NonNull
    @KeepForSdk
    public GoogleApiClient asGoogleApiClient() {
        return this.zai;
    }

    @NonNull
    @KeepForSdk
    protected ClientSettings.Builder createClientSettingsBuilder() {
        ClientSettings.Builder r0 = new ClientSettings.Builder();
        Api.ApiOptions r1 = this.zae;
        if ((r1 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) == false) goto L7;
        GoogleSignInAccount r2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) r1).getGoogleSignInAccount();
        if (r2 == null) goto L7;
        Account r3 = r2.getAccount();
    L11:
        r0.zab(r3);
        Api.ApiOptions r4 = this.zae;
        if ((r4 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) == false) goto L17;
        GoogleSignInAccount r5 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) r4).getGoogleSignInAccount();
        if (r5 == null) goto L17;
        Set<Scope> r6 = r5.getRequestedScopes();
    L18:
        r0.zaa(r6);
        r0.zac(this.zab.getClass().getName());
        r0.setRealClientPackageName(this.zab.getPackageName());
        return r0;
    L17:
        r6 = Collections.emptySet();
    L7:
        Api.ApiOptions r7 = this.zae;
        if ((r7 instanceof Api.ApiOptions.HasAccountOptions) == false) goto L10;
        r3 = ((Api.ApiOptions.HasAccountOptions) r7).getAccount();
        goto L11
    L10:
        r3 = null;
        goto L11
    }

    @NonNull
    @KeepForSdk
    protected Task<Boolean> disconnectService() {
        return this.zaa.zan(this);
    }

    @NonNull
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doBestEffortWrite(@NonNull T r2) {
        zad(2, r2);
        return r2;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(@NonNull TaskApiCall<A, TResult> r2) {
        return zae(2, r2);
    }

    @NonNull
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doRead(@NonNull T r2) {
        zad(0, r2);
        return r2;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> doRead(@NonNull TaskApiCall<A, TResult> r2) {
        return zae(0, r2);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @Deprecated
    @KeepForSdk
    public <A extends Api.AnyClient, T extends RegisterListenerMethod<A, ?>, U extends UnregisterListenerMethod<A, ?>> Task<Void> doRegisterEventListener(@NonNull T r3, @NonNull U r4) {
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r3.getListenerKey(), "Listener has already been released.");
        Preconditions.checkNotNull(r4.getListenerKey(), "Listener has already been released.");
        Preconditions.checkArgument(Objects.equal(r3.getListenerKey(), r4.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.zaa.zao(this, r3, r4, zad.zaa);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <A extends Api.AnyClient> Task<Void> doRegisterEventListener(@NonNull RegistrationMethods<A, ?> r4) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r4.register.getListenerKey(), "Listener has already been released.");
        Preconditions.checkNotNull(r4.zaa.getListenerKey(), "Listener has already been released.");
        return this.zaa.zao(this, r4.register, r4.zaa, r4.zab);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public Task<Boolean> doUnregisterEventListener(@NonNull ListenerHolder.ListenerKey<?> r2) {
        return doUnregisterEventListener(r2, 0);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public Task<Boolean> doUnregisterEventListener(@NonNull ListenerHolder.ListenerKey<?> r2, int r3) {
        Preconditions.checkNotNull(r2, "Listener key cannot be null.");
        return this.zaa.zap(this, r2, r3);
    }

    @NonNull
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doWrite(@NonNull T r2) {
        zad(1, r2);
        return r2;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> doWrite(@NonNull TaskApiCall<A, TResult> r2) {
        return zae(1, r2);
    }

    @Override // com.google.android.gms.common.api.HasApiKey
    @NonNull
    public final ApiKey<O> getApiKey() {
        return this.zaf;
    }

    @NonNull
    @KeepForSdk
    public O getApiOptions() {
        return (O) this.zae;
    }

    @NonNull
    @KeepForSdk
    public Context getApplicationContext() {
        return this.zab;
    }

    @Nullable
    @KeepForSdk
    protected String getContextAttributionTag() {
        return this.zac;
    }

    @Nullable
    @KeepForSdk
    @Deprecated
    protected String getContextFeatureId() {
        return this.zac;
    }

    @NonNull
    @KeepForSdk
    public Looper getLooper() {
        return this.zag;
    }

    @NonNull
    @KeepForSdk
    public <L> ListenerHolder<L> registerListener(@NonNull L r2, @NonNull String r3) {
        return ListenerHolders.createListenerHolder(r2, this.zag, r3);
    }

    public final int zaa() {
        return this.zah;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public final Api.Client zab(Looper r9, zabq r10) {
        ClientSettings r4 = createClientSettingsBuilder().build();
        Api.Client r11 = ((Api.AbstractClientBuilder) Preconditions.checkNotNull(this.zad.zaa())).buildClient(this.zab, r9, r4, this.zae, r10, r10);
        String r12 = getContextAttributionTag();
        if (r12 != null) goto L5;
    L7:
        if (r12 != null) goto L9;
    L11:
        return r11;
    L9:
        if ((r11 instanceof NonGmsServiceBrokerClient) == false) goto L11;
        ((NonGmsServiceBrokerClient) r11).zac(r12);
        goto L11
    L5:
        if ((r11 instanceof BaseGmsClient) == false) goto L7;
        ((BaseGmsClient) r11).setAttributionTag(r12);
        goto L7
    }

    public final zact zac(Context r3, Handler r4) {
        return new zact(r3, r4, createClientSettingsBuilder().build());
    }
}
