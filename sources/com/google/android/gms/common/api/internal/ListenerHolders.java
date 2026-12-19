package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ListenerHolders {
    private final Set zaa;

    public ListenerHolders() {
        this.zaa = Collections.newSetFromMap(new WeakHashMap());
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L r1, @NonNull Looper r2, @NonNull String r3) {
        Preconditions.checkNotNull(r1, "Listener must not be null");
        Preconditions.checkNotNull(r2, "Looper must not be null");
        Preconditions.checkNotNull(r3, "Listener type must not be null");
        return new ListenerHolder(r2, r1, r3);
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L r1, @NonNull Executor r2, @NonNull String r3) {
        Preconditions.checkNotNull(r1, "Listener must not be null");
        Preconditions.checkNotNull(r2, "Executor must not be null");
        Preconditions.checkNotNull(r3, "Listener type must not be null");
        return new ListenerHolder(r2, r1, r3);
    }

    @NonNull
    @KeepForSdk
    public static <L> ListenerHolder.ListenerKey<L> createListenerKey(@NonNull L r1, @NonNull String r2) {
        Preconditions.checkNotNull(r1, "Listener must not be null");
        Preconditions.checkNotNull(r2, "Listener type must not be null");
        Preconditions.checkNotEmpty(r2, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey(r1, r2);
    }

    @NonNull
    public final ListenerHolder zaa(@NonNull Object r1, @NonNull Looper r2, @NonNull String r3) {
        ListenerHolder r4 = createListenerHolder(r1, r2, "NO_TYPE");
        this.zaa.add(r4);
        return r4;
    }

    public final void zab() {
        Iterator r0 = this.zaa.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((ListenerHolder) r0.next()).clear();
        goto L4
    L6:
        this.zaa.clear();
    }
}
