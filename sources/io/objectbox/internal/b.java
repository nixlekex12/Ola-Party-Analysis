package io.objectbox.internal;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public interface b<T> {
    Cursor<T> a(Transaction r1, long r2, @Nullable BoxStore r4);
}
