package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface i<K, V> {
    void onRemoval(RemovalNotification<K, V> r1);
}
