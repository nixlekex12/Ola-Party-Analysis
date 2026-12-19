package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@KeepName
public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {
    static final ThreadLocal zaa = null;
    public static final /* synthetic */ int zad = 0;

    @KeepName
    private zas mResultGuardian;

    @NonNull
    protected final CallbackHandler zab;

    @NonNull
    protected final WeakReference zac;
    private final Object zae;
    private final CountDownLatch zaf;
    private final ArrayList zag;

    @Nullable
    private ResultCallback zah;
    private final AtomicReference zai;

    @Nullable
    private Result zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;

    @Nullable
    private ICancelToken zao;
    private volatile zada zap;
    private boolean zaq;

    @VisibleForTesting
    public static class CallbackHandler<R extends Result> extends com.google.android.gms.internal.base.zau {
        public CallbackHandler() {
            super(Looper.getMainLooper());
        }

        public CallbackHandler(@NonNull Looper r1) {
            super(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message r3) {
            int r0 = r3.what;
            if (r0 != 1) goto L5;
            Pair r4 = (Pair) r3.obj;
            ResultCallback r1 = (ResultCallback) r4.first;
            Result r5 = (Result) r4.second;
            r1.onResult(r5);     // Catch: RuntimeException -> L13
            return;
        L13:
            e = move-exception;
            BasePendingResult.zal(r5);
            throw e;
        L5:
            if (r0 == 2) goto L8;
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + r0, new Exception());
            return;
        L8:
            ((BasePendingResult) r3.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
        }

        public final void zaa(@NonNull ResultCallback r2, @NonNull Result r3) {
            int r0 = BasePendingResult.zad;
            sendMessage(obtainMessage(1, new Pair((ResultCallback) Preconditions.checkNotNull(r2), r3)));
        }
    }

    static {
        zaa = new zaq();
    }

    @Deprecated
    BasePendingResult() {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new CallbackHandler(Looper.getMainLooper());
        this.zac = new WeakReference(null);
    }

    @KeepForSdk
    @Deprecated
    protected BasePendingResult(@NonNull Looper r3) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new CallbackHandler(r3);
        this.zac = new WeakReference(null);
    }

    @KeepForSdk
    protected BasePendingResult(@Nullable GoogleApiClient r3) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        if (r3 == null) goto L5;
        Looper r0 = r3.getLooper();
    L6:
        this.zab = new CallbackHandler(r0);
        this.zac = new WeakReference(r3);
        return;
    L5:
        r0 = Looper.getMainLooper();
        goto L6
    }

    @VisibleForTesting
    @KeepForSdk
    protected BasePendingResult(@NonNull CallbackHandler<R> r3) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = (CallbackHandler) Preconditions.checkNotNull(r3, "CallbackHandler must not be null");
        this.zac = new WeakReference(null);
    }

    private final Result zaa() {
        Object r0 = this.zae;
        monitor-enter(r0);
        Preconditions.checkState(!this.zal, "Result has already been consumed.");     // Catch: Throwable -> L11
        Preconditions.checkState(isReady(), "Result is not ready.");     // Catch: Throwable -> L11
        Result r1 = this.zaj;     // Catch: Throwable -> L11
        this.zaj = null;     // Catch: Throwable -> L11
        this.zah = null;     // Catch: Throwable -> L11
        this.zal = true;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        zadb r2 = (zadb) this.zai.getAndSet(null);
        if (r2 == null) goto L10;
        r2.zaa.zab.remove(this);
    L10:
        return (Result) Preconditions.checkNotNull(r1);
    L11:
        th = move-exception;
        throw th;
    }

    private final void zab(Result r5) {
        this.zaj = r5;
        this.zak = r5.getStatus();
        zar r6 = null;
        this.zao = null;
        this.zaf.countDown();
        if (this.zam == false) goto L5;
        this.zah = null;
    L11:
        ArrayList r7 = this.zag;
        int r0 = r7.size();
        int r1 = 0;
    L12:
        if (r1 >= r0) goto L14;
        ((PendingResult.StatusListener) r7.get(r1)).onComplete(this.zak);
        r1 = r1 + 1;
        goto L12
    L14:
        this.zag.clear();
        return;
    L5:
        ResultCallback r2 = this.zah;
        if (r2 == null) goto L8;
        this.zab.removeMessages(2);
        this.zab.zaa(r2, zaa());
        goto L11
    L8:
        if ((this.zaj instanceof Releasable) == false) goto L11;
        this.mResultGuardian = new zas(this, r6);
        goto L11
    }

    static /* bridge */ /* synthetic */ Result zaj(BasePendingResult r0) {
        return r0.zaj;
    }

    public static void zal(@Nullable Result r2) {
        if ((r2 instanceof Releasable) == false) goto L11;
        ((Releasable) r2).release();     // Catch: RuntimeException -> L6
        return;
    L6:
        e = move-exception;
        Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(r2)), e);
        return;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(@NonNull PendingResult.StatusListener r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "Callback cannot be null.");
        Object r1 = this.zae;
        monitor-enter(r1);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (isReady() == false) goto L10;
        r3.onComplete(this.zak);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
        return;
    L10:
        this.zag.add(r3);     // Catch: Throwable -> L13
        goto L11
    L4:
        r0 = false;
        goto L5
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @NonNull
    @ResultIgnorabilityUnspecified
    public final R await() {
        Preconditions.checkNotMainThread("await must not be called on the UI thread");
        boolean r1 = true;
        Preconditions.checkState(!this.zal, "Result has already been consumed");
        if (this.zap == null) goto L6;
        r1 = false;
    L6:
        Preconditions.checkState(r1, "Cannot await if then() has been called.");
        this.zaf.await();     // Catch: InterruptedException -> L9
    L10:
        Preconditions.checkState(isReady(), "Result is not ready.");
        return (R) zaa();
    L9:
        forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        goto L10
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @NonNull
    @ResultIgnorabilityUnspecified
    public final R await(long r4, @NonNull TimeUnit r6) {
        if (r4 <= 0) goto L5;
        Preconditions.checkNotMainThread("await must not be called on the UI thread when time is greater than zero.");
    L5:
        boolean r1 = true;
        Preconditions.checkState(!this.zal, "Result has already been consumed.");
        if (this.zap == null) goto L9;
        r1 = false;
    L9:
        Preconditions.checkState(r1, "Cannot await if then() has been called.");
    L14:
        forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
    L15:
        Preconditions.checkState(isReady(), "Result is not ready.");
        return (R) zaa();
    L11:
        if (this.zaf.await(r4, r6) == true) goto L15;
        forceFailureUnlessReady(Status.RESULT_TIMEOUT);     // Catch: InterruptedException -> L14
        goto L15
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @KeepForSdk
    public void cancel() {
        Object r0 = this.zae;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.zam == false) goto L7;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L7:
        if (this.zal == true) goto L15;
        ICancelToken r1 = this.zao;     // Catch: Throwable -> L17
        if (r1 != null) goto L21;
    L12:
        zal(this.zaj);     // Catch: Throwable -> L17
        this.zam = true;     // Catch: Throwable -> L17
        zab(createFailedResult(Status.RESULT_CANCELED));     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L21:
        r1.cancel();     // Catch: RemoteException -> L20 Throwable -> L17
        goto L12
    }

    @NonNull
    @KeepForSdk
    protected abstract R createFailedResult(@NonNull Status r1);

    @KeepForSdk
    @Deprecated
    public final void forceFailureUnlessReady(@NonNull Status r3) {
        Object r0 = this.zae;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (isReady() == true) goto L7;
        setResult(createFailedResult(r3));     // Catch: Throwable -> L9
        this.zan = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final boolean isCanceled() {
        Object r0 = this.zae;
        monitor-enter(r0);
        boolean r1 = this.zam;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public final boolean isReady() {
        if (this.zaf.getCount() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    protected final void setCancelToken(@NonNull ICancelToken r2) {
        Object r0 = this.zae;
        monitor-enter(r0);
        this.zao = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public final void setResult(@NonNull R r4) {
        Object r0 = this.zae;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zan == false) goto L7;
    L11:
        zal(r4);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L7:
        if (this.zam == true) goto L11;
        isReady();     // Catch: Throwable -> L14
        Preconditions.checkState(!isReady(), "Results have already been set");     // Catch: Throwable -> L14
        Preconditions.checkState(!this.zal, "Result has already been consumed");     // Catch: Throwable -> L14
        zab(r4);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @KeepForSdk
    public final void setResultCallback(@Nullable ResultCallback<? super R> r5) {
        Object r0 = this.zae;
        monitor-enter(r0);
        if (r5 == null) goto L6;
        boolean r2 = true;
        Preconditions.checkState(!this.zal, "Result has already been consumed.");     // Catch: Throwable -> L23
        if (this.zap == null) goto L13;
        r2 = false;
    L13:
        Preconditions.checkState(r2, "Cannot set callbacks if then() has been called.");     // Catch: Throwable -> L23
        if (isCanceled() == false) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L18:
        if (isReady() == false) goto L20;
        this.zab.zaa(r5, zaa());     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L20:
        this.zah = r5;     // Catch: Throwable -> L23
        goto L21
    L6:
        this.zah = null;     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @KeepForSdk
    public final void setResultCallback(@NonNull ResultCallback<? super R> r5, long r6, @NonNull TimeUnit r8) {
        Object r0 = this.zae;
        monitor-enter(r0);
        if (r5 == null) goto L6;
        boolean r2 = true;
        Preconditions.checkState(!this.zal, "Result has already been consumed.");     // Catch: Throwable -> L23
        if (this.zap == null) goto L13;
        r2 = false;
    L13:
        Preconditions.checkState(r2, "Cannot set callbacks if then() has been called.");     // Catch: Throwable -> L23
        if (isCanceled() == false) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L18:
        if (isReady() == false) goto L20;
        this.zab.zaa(r5, zaa());     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L20:
        this.zah = r5;     // Catch: Throwable -> L23
        CallbackHandler r7 = this.zab;     // Catch: Throwable -> L23
        r7.sendMessageDelayed(r7.obtainMessage(2, this), r8.toMillis(r6));     // Catch: Throwable -> L23
        goto L21
    L6:
        this.zah = null;     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    @NonNull
    public final <S extends Result> TransformedResult<S> then(@NonNull ResultTransform<? super R, ? extends S> r6) {
        Preconditions.checkState(!this.zal, "Result has already been consumed.");
        Object r0 = this.zae;
        monitor-enter(r0);
        boolean r3 = false;
        if (this.zap != null) goto L7;
        boolean r2 = true;
    L8:
        Preconditions.checkState(r2, "Cannot call then() twice.");     // Catch: Throwable -> L17
        if (this.zah != null) goto L11;
        r3 = true;
    L11:
        Preconditions.checkState(r3, "Cannot call then() if callbacks are set.");     // Catch: Throwable -> L17
        Preconditions.checkState(!this.zam, "Cannot call then() if result was canceled.");     // Catch: Throwable -> L17
        this.zaq = true;     // Catch: Throwable -> L17
        this.zap = new zada(this.zac);     // Catch: Throwable -> L17
        TransformedResult<S> r7 = this.zap.then(r6);     // Catch: Throwable -> L17
        if (isReady() == false) goto L14;
        this.zab.zaa(this.zap, zaa());     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r7;
    L14:
        this.zah = this.zap;     // Catch: Throwable -> L17
        goto L15
    L7:
        r2 = false;
    L17:
        th = move-exception;
        throw th;
    }

    public final void zak() {
        boolean r1 = true;
        if (this.zaq == false) goto L5;
    L8:
        this.zaq = r1;
        return;
    L5:
        if (((Boolean) zaa.get()).booleanValue() == true) goto L8;
        r1 = false;
        goto L8
    }

    public final boolean zam() {
        Object r0 = this.zae;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (((GoogleApiClient) this.zac.get()) != null) goto L7;
    L8:
        cancel();     // Catch: Throwable -> L12
    L9:
        boolean r1 = isCanceled();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L7:
        if (this.zaq == true) goto L9;
        goto L8
    }

    public final void zan(@Nullable zadb r2) {
        this.zai.set(r2);
    }
}
