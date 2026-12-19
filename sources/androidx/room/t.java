package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class t {

    @VisibleForTesting
    final Set<LiveData> a;
    private final RoomDatabase b;

    t(RoomDatabase r2) {
        this.a = Collections.newSetFromMap(new IdentityHashMap());
        this.b = r2;
    }
}
