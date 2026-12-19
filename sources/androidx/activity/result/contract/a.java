package androidx.activity.result.contract;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: androidx.activity.result.contract.a$a, reason: collision with other inner class name */
    public static final class C0020a<T> {

        @SuppressLint({"UnknownNullness"})
        private final T a;

        public C0020a(@SuppressLint({"UnknownNullness"}) T r1) {
            this.a = r1;
        }

        @SuppressLint({"UnknownNullness"})
        public T a() {
            return this.a;
        }
    }

    public a() {
    }

    @NonNull
    public abstract Intent a(@NonNull Context r1, @SuppressLint({"UnknownNullness"}) I r2);

    @Nullable
    public C0020a<O> b(@NonNull Context r1, @SuppressLint({"UnknownNullness"}) I r2) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract O c(int r1, @Nullable Intent r2);
}
