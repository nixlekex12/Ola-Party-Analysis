package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {

    @Nullable
    private final Feature[] zaa;
    private final boolean zab;
    private final int zac;

    @KeepForSdk
    public static class Builder<A extends Api.AnyClient, ResultT> {
        private RemoteCall zaa;
        private boolean zab;
        private Feature[] zac;
        private int zad;

        private Builder() {
            this.zab = true;
        }

        /* synthetic */ Builder(zacw r1) {
            this.zab = true;
        }

        static /* bridge */ /* synthetic */ RemoteCall zaa(Builder r0) {
            return r0.zaa;
        }

        @NonNull
        @KeepForSdk
        public TaskApiCall<A, ResultT> build() {
            if (this.zaa == null) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0, "execute parameter required");
            return new zacv(this, this.zac, this.zab, this.zad);
        L5:
            r0 = false;
            goto L6
        }

        @NonNull
        @Deprecated
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, ResultT> execute(@NonNull final BiConsumer<A, TaskCompletionSource<ResultT>> r2) {
            this.zaa = new zacu(r2);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, ResultT> run(@NonNull RemoteCall<A, TaskCompletionSource<ResultT>> r1) {
            this.zaa = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, ResultT> setAutoResolveMissingFeatures(boolean r1) {
            this.zab = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, ResultT> setFeatures(@NonNull Feature... r1) {
            this.zac = r1;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public Builder<A, ResultT> setMethodKey(int r1) {
            this.zad = r1;
            return this;
        }
    }

    @KeepForSdk
    @Deprecated
    public TaskApiCall() {
    }

    @KeepForSdk
    protected TaskApiCall(@Nullable Feature[] r2, boolean r3, int r4) {
        this.zaa = r2;
        boolean r0 = false;
        if (r2 == null) goto L6;
        if (r3 == false) goto L6;
        r0 = true;
    L6:
        this.zab = r0;
        this.zac = r4;
    }

    @NonNull
    @KeepForSdk
    public static <A extends Api.AnyClient, ResultT> Builder<A, ResultT> builder() {
        return new Builder(null);
    }

    @KeepForSdk
    protected abstract void doExecute(@NonNull A r1, @NonNull TaskCompletionSource<ResultT> r2) throws RemoteException;

    @KeepForSdk
    public boolean shouldAutoResolveMissingFeatures() {
        return this.zab;
    }

    public final int zaa() {
        return this.zac;
    }

    @Nullable
    public final Feature[] zab() {
        return this.zaa;
    }
}
