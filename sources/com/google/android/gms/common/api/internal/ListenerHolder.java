package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class ListenerHolder<L> {
    private final Executor zaa;

    @Nullable
    private volatile Object zab;

    @Nullable
    private volatile ListenerKey zac;

    @KeepForSdk
    public static final class ListenerKey<L> {
        private final Object zaa;
        private final String zab;

        @KeepForSdk
        ListenerKey(L r1, String r2) {
            this.zaa = r1;
            this.zab = r2;
        }

        @KeepForSdk
        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof ListenerKey) == true) goto L8;
            return false;
        L8:
            ListenerKey r6 = (ListenerKey) r5;
            if (this.zaa == r6.zaa) goto L11;
        L13:
            return false;
        L11:
            if (this.zab.equals(r6.zab) == false) goto L13;
            return true;
        }

        @KeepForSdk
        public int hashCode() {
            return (System.identityHashCode(this.zaa) * 31) + this.zab.hashCode();
        }

        @NonNull
        @KeepForSdk
        public String toIdString() {
            return this.zab + "@" + System.identityHashCode(this.zaa);
        }
    }

    @KeepForSdk
    public interface Notifier<L> {
        @KeepForSdk
        void notifyListener(@NonNull L r1);

        @KeepForSdk
        void onNotifyListenerFailed();
    }

    @KeepForSdk
    ListenerHolder(@NonNull Looper r2, @NonNull L r3, @NonNull String r4) {
        this.zaa = new HandlerExecutor(r2);
        this.zab = Preconditions.checkNotNull(r3, "Listener must not be null");
        this.zac = new ListenerKey(r3, Preconditions.checkNotEmpty(r4));
    }

    @KeepForSdk
    ListenerHolder(@NonNull Executor r2, @NonNull L r3, @NonNull String r4) {
        this.zaa = (Executor) Preconditions.checkNotNull(r2, "Executor must not be null");
        this.zab = Preconditions.checkNotNull(r3, "Listener must not be null");
        this.zac = new ListenerKey(r3, Preconditions.checkNotEmpty(r4));
    }

    @KeepForSdk
    public void clear() {
        this.zab = null;
        this.zac = null;
    }

    @Nullable
    @KeepForSdk
    public ListenerKey<L> getListenerKey() {
        return this.zac;
    }

    @KeepForSdk
    public boolean hasListener() {
        if (this.zab == null) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public void notifyListener(@NonNull final Notifier<? super L> r3) {
        Preconditions.checkNotNull(r3, "Notifier must not be null");
        this.zaa.execute(new zacb(this, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void zaa(Notifier r2) {
        Object r0 = this.zab;
        if (r0 != null) goto L11;
        r2.onNotifyListenerFailed();
        return;
    L11:
        r2.notifyListener(r0);     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        r2.onNotifyListenerFailed();
        throw e;
    }
}
