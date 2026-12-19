package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Task<TResult> {
    public Task() {
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull Activity r1, @NonNull OnCanceledListener r2) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull OnCanceledListener r2) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull Executor r1, @NonNull OnCanceledListener r2) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull Activity r1, @NonNull OnCompleteListener<TResult> r2) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> r2) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull Executor r1, @NonNull OnCompleteListener<TResult> r2) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull Activity r1, @NonNull OnFailureListener r2);

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull OnFailureListener r1);

    @NonNull
    public abstract Task<TResult> addOnFailureListener(@NonNull Executor r1, @NonNull OnFailureListener r2);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull Activity r1, @NonNull OnSuccessListener<? super TResult> r2);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull OnSuccessListener<? super TResult> r1);

    @NonNull
    public abstract Task<TResult> addOnSuccessListener(@NonNull Executor r1, @NonNull OnSuccessListener<? super TResult> r2);

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Continuation<TResult, TContinuationResult> r2) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Executor r1, @NonNull Continuation<TResult, TContinuationResult> r2) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Continuation<TResult, Task<TContinuationResult>> r2) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Executor r1, @NonNull Continuation<TResult, Task<TContinuationResult>> r2) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @Nullable
    public abstract Exception getException();

    public abstract TResult getResult();

    public abstract <X extends Throwable> TResult getResult(@NonNull Class<X> r1) throws Throwable;

    public abstract boolean isCanceled();

    public abstract boolean isComplete();

    public abstract boolean isSuccessful();

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull SuccessContinuation<TResult, TContinuationResult> r2) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull Executor r1, @NonNull SuccessContinuation<TResult, TContinuationResult> r2) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
