package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class BaseImplementation {

    @KeepForSdk
    public static abstract class ApiMethodImpl<R extends Result, A extends Api.AnyClient> extends BasePendingResult<R> implements ResultHolder<R> {

        @Nullable
        @KeepForSdk
        private final Api<?> mApi;

        @KeepForSdk
        private final Api.AnyClientKey<A> mClientKey;

        @KeepForSdk
        @Deprecated
        protected ApiMethodImpl(@NonNull Api.AnyClientKey<A> r2, @NonNull GoogleApiClient r3) {
            super((GoogleApiClient) Preconditions.checkNotNull(r3, "GoogleApiClient must not be null"));
            this.mClientKey = (Api.AnyClientKey) Preconditions.checkNotNull(r2);
            this.mApi = null;
        }

        @KeepForSdk
        protected ApiMethodImpl(@NonNull Api<?> r2, @NonNull GoogleApiClient r3) {
            super((GoogleApiClient) Preconditions.checkNotNull(r3, "GoogleApiClient must not be null"));
            Preconditions.checkNotNull(r2, "Api must not be null");
            this.mClientKey = r2.zab();
            this.mApi = r2;
        }

        @KeepForSdk
        @VisibleForTesting
        protected ApiMethodImpl(@NonNull BasePendingResult.CallbackHandler<R> r1) {
            super(r1);
            this.mClientKey = new Api.AnyClientKey();
            this.mApi = null;
        }

        @KeepForSdk
        private void setFailedResult(@NonNull RemoteException r4) {
            setFailedResult(new Status(8, r4.getLocalizedMessage(), null));
        }

        @KeepForSdk
        protected abstract void doExecute(@NonNull A r1) throws RemoteException;

        @Nullable
        @KeepForSdk
        public final Api<?> getApi() {
            return this.mApi;
        }

        @NonNull
        @KeepForSdk
        public final Api.AnyClientKey<A> getClientKey() {
            return this.mClientKey;
        }

        @KeepForSdk
        protected void onSetFailedResult(@NonNull R r1) {
        }

        @KeepForSdk
        public final void run(@NonNull A r1) throws DeadObjectException {
            doExecute(r1);     // Catch: RemoteException -> L4 DeadObjectException -> L7
            return;
        L7:
            e = move-exception;
            setFailedResult(e);
            throw e;
        L4:
            e = move-exception;
            setFailedResult(e);
        }

        @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
        @KeepForSdk
        public final void setFailedResult(@NonNull Status r3) {
            Preconditions.checkArgument(!r3.isSuccess(), "Failed result must not be success");
            R r4 = createFailedResult(r3);
            setResult(r4);
            onSetFailedResult(r4);
        }

        @KeepForSdk
        public /* bridge */ /* synthetic */ void setResult(@NonNull Object r1) {
            super.setResult((Result) r1);
        }
    }

    @KeepForSdk
    public interface ResultHolder<R> {
        @KeepForSdk
        void setFailedResult(@NonNull Status r1);

        @KeepForSdk
        void setResult(@NonNull R r1);
    }

    public BaseImplementation() {
    }
}
