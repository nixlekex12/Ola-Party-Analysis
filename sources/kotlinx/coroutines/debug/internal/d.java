package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d<T> extends WeakReference<T> {

    @JvmField
    public final int a;

    public d(T r1, @Nullable ReferenceQueue<T> r2) {
        super(r1, r2);
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        this.a = r3;
        return;
    L5:
        r3 = 0;
        goto L6
    }
}
