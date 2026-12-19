package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zada<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {

    @Nullable
    private ResultTransform zaa;

    @Nullable
    private zada zab;

    @Nullable
    private volatile ResultCallbacks zac;

    @Nullable
    private PendingResult zad;
    private final Object zae;

    @Nullable
    private Status zaf;
    private final WeakReference zag;
    private final zacz zah;
    private boolean zai;

    public zada(WeakReference r2) {
        this.zae = new Object();
        this.zaf = null;
        this.zai = false;
        Preconditions.checkNotNull(r2, "GoogleApiClient reference must not be null");
        this.zag = r2;
        GoogleApiClient r3 = (GoogleApiClient) r2.get();
        if (r3 == null) goto L5;
        Looper r4 = r3.getLooper();
    L6:
        this.zah = new zacz(this, r4);
        return;
    L5:
        r4 = Looper.getMainLooper();
        goto L6
    }

    static /* bridge */ /* synthetic */ ResultTransform zaa(zada r0) {
        return r0.zaa;
    }

    static /* bridge */ /* synthetic */ zacz zab(zada r0) {
        return r0.zah;
    }

    static /* bridge */ /* synthetic */ zada zac(zada r0) {
        return r0.zab;
    }

    static /* bridge */ /* synthetic */ Object zad(zada r0) {
        return r0.zae;
    }

    static /* bridge */ /* synthetic */ WeakReference zae(zada r0) {
        return r0.zag;
    }

    static /* bridge */ /* synthetic */ void zaf(zada r0, Result r1) {
        zan(r1);
    }

    static /* bridge */ /* synthetic */ void zag(zada r0, Status r1) {
        r0.zaj(r1);
    }

    private final void zaj(Status r2) {
        Object r0 = this.zae;
        monitor-enter(r0);
        this.zaf = r2;     // Catch: Throwable -> L7
        zal(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    private final void zak() {
        if (this.zaa == null) goto L5;
    L8:
        GoogleApiClient r0 = (GoogleApiClient) this.zag.get();
        if (this.zai == false) goto L11;
    L14:
        Status r1 = this.zaf;
        if (r1 == null) goto L18;
        zal(r1);
        return;
    L18:
        PendingResult r2 = this.zad;
        if (r2 == null) goto L22;
        r2.setResultCallback(this);
        return;
    L22:
        return;
    L11:
        if (this.zaa == null) goto L14;
        if (r0 == null) goto L14;
        r0.zao(this);
        this.zai = true;
        goto L14
    L5:
        if (this.zac != null) goto L8;
    }

    private final void zal(Status r3) {
        Object r0 = this.zae;
        monitor-enter(r0);
        ResultTransform r1 = this.zaa;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        Status r4 = (Status) Preconditions.checkNotNull(r1.onFailure(r3), "onFailure must not return null");     // Catch: Throwable -> L12
        ((zada) Preconditions.checkNotNull(this.zab)).zaj(r4);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        if (zam() == false) goto L10;
        ((ResultCallbacks) Preconditions.checkNotNull(this.zac)).onFailure(r3);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    private final boolean zam() {
        GoogleApiClient r0 = (GoogleApiClient) this.zag.get();
        if (this.zac == null) goto L7;
        if (r0 == null) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    private static final void zan(Result r2) {
        if ((r2 instanceof Releasable) == false) goto L11;
        ((Releasable) r2).release();     // Catch: RuntimeException -> L6
        return;
    L6:
        e = move-exception;
        Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(r2)), e);
        return;
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    public final void andFinally(@NonNull ResultCallbacks<? super R> r6) {
        Object r0 = this.zae;
        monitor-enter(r0);
        boolean r2 = true;
        if (this.zac != null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "Cannot call andFinally() twice.");     // Catch: Throwable -> L15
        if (this.zaa == null) goto L12;
        r2 = false;
    L12:
        Preconditions.checkState(r2, "Cannot call then() and andFinally() on the same TransformedResult.");     // Catch: Throwable -> L15
        this.zac = r6;     // Catch: Throwable -> L15
        zak();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        r1 = false;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final void onResult(Result r4) {
        Object r0 = this.zae;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r4.getStatus().isSuccess() == true) goto L7;
        zaj(r4.getStatus());     // Catch: Throwable -> L15
        zan(r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        if (this.zaa == null) goto L10;
        zaco.zaa().submit(new zacy(this, r4));     // Catch: Throwable -> L15
        goto L13
    L10:
        if (zam() == false) goto L13;
        ((ResultCallbacks) Preconditions.checkNotNull(this.zac)).onSuccess(r4);     // Catch: Throwable -> L15
        goto L13
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    @NonNull
    public final <S extends Result> TransformedResult<S> then(@NonNull ResultTransform<? super R, ? extends S> r6) {
        Object r0 = this.zae;
        monitor-enter(r0);
        boolean r2 = true;
        if (this.zaa != null) goto L7;
        boolean r1 = true;
    L8:
        Preconditions.checkState(r1, "Cannot call then() twice.");     // Catch: Throwable -> L15
        if (this.zac == null) goto L12;
        r2 = false;
    L12:
        Preconditions.checkState(r2, "Cannot call then() and andFinally() on the same TransformedResult.");     // Catch: Throwable -> L15
        this.zaa = r6;     // Catch: Throwable -> L15
        zada r7 = new zada(this.zag);     // Catch: Throwable -> L15
        this.zab = r7;     // Catch: Throwable -> L15
        zak();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r7;
    L7:
        r1 = false;
    L15:
        th = move-exception;
        throw th;
    }

    final void zah() {
        this.zac = null;
    }

    public final void zai(PendingResult r2) {
        Object r0 = this.zae;
        monitor-enter(r0);
        this.zad = r2;     // Catch: Throwable -> L7
        zak();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
