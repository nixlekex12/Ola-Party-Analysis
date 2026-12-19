package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
interface h<K, V> {
    long getAccessTime();

    int getHash();

    @CheckForNull
    K getKey();

    @CheckForNull
    h<K, V> getNext();

    h<K, V> getNextInAccessQueue();

    h<K, V> getNextInWriteQueue();

    h<K, V> getPreviousInAccessQueue();

    h<K, V> getPreviousInWriteQueue();

    @CheckForNull
    LocalCache.s<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long r1);

    void setNextInAccessQueue(h<K, V> r1);

    void setNextInWriteQueue(h<K, V> r1);

    void setPreviousInAccessQueue(h<K, V> r1);

    void setPreviousInWriteQueue(h<K, V> r1);

    void setValueReference(LocalCache.s<K, V> r1);

    void setWriteTime(long r1);
}
