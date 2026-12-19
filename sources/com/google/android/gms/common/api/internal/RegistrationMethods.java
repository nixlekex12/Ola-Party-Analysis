package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class RegistrationMethods<A extends Api.AnyClient, L> {

    @NonNull
    @KeepForSdk
    public final RegisterListenerMethod<A, L> register;

    @NonNull
    public final UnregisterListenerMethod zaa;

    @NonNull
    public final Runnable zab;

    @KeepForSdk
    public static class Builder<A extends Api.AnyClient, L> {
        private RemoteCall zaa;
        private RemoteCall zab;
        private Runnable zac;
        private ListenerHolder zad;
        private Feature[] zae;
        private boolean zaf;
        private int zag;

        private Builder() {
            this.zac = zacj.zaa;
            this.zaf = true;
        }

        /* synthetic */ Builder(zacm r1) {
            this.zac = zacj.zaa;
            this.zaf = true;
        }

        static /* bridge */ /* synthetic */ RemoteCall zaa(Builder r0) {
            return r0.zaa;
        }

        static /* bridge */ /* synthetic */ RemoteCall zab(Builder r0) {
            return r0.zab;
        }

        @NonNull
        @KeepForSdk
        public RegistrationMethods<A, L> build() {
            boolean r1 = true;
            if (this.zaa == null) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0, "Must set register function");
            if (this.zab == null) goto L9;
            boolean r2 = true;
        L10:
            Preconditions.checkArgument(r2, "Must set unregister function");
            if (this.zad != null) goto L14;
            r1 = false;
        L14:
            Preconditions.checkArgument(r1, "Must set holder");
            ListenerHolder.ListenerKey r3 = (ListenerHolder.ListenerKey) Preconditions.checkNotNull(this.zad.getListenerKey(), "Key must not be null");
            return new RegistrationMethods(new zack(this, this.zad, this.zae, this.zaf, this.zag), new zacl(this, r3), this.zac, null);
        L9:
            r2 = false;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> onConnectionSuspended(@NonNull Runnable r1) {
            this.zac = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> register(@NonNull RemoteCall<A, TaskCompletionSource<Void>> r1) {
            this.zaa = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> setAutoResolveMissingFeatures(boolean r1) {
            this.zaf = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> setFeatures(@NonNull Feature... r1) {
            this.zae = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> setMethodKey(int r1) {
            this.zag = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> unregister(@NonNull RemoteCall<A, TaskCompletionSource<Boolean>> r1) {
            this.zab = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, L> withHolder(@NonNull ListenerHolder<L> r1) {
            this.zad = r1;
            return this;
        }
    }

    /* synthetic */ RegistrationMethods(RegisterListenerMethod r1, UnregisterListenerMethod r2, Runnable r3, zacn r4) {
        this.register = r1;
        this.zaa = r2;
        this.zab = r3;
    }

    @NonNull
    @KeepForSdk
    public static <A extends Api.AnyClient, L> Builder<A, L> builder() {
        return new Builder(null);
    }
}
