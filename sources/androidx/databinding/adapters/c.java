package androidx.databinding.adapters;

import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final SparseArray<WeakHashMap<View, WeakReference<?>>> a = null;

    static {
        a = new SparseArray();
    }

    public static <T> T a(View r1, T r2, int r3) {
        T r0 = (T) r1.getTag(r3);
        r1.setTag(r3, r2);
        return r0;
    }
}
