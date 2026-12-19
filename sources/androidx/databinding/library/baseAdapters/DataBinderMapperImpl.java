package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.databinding.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends e {
    private static final SparseIntArray a = null;

    static {
        a = new SparseIntArray(0);
    }

    public DataBinderMapperImpl() {
    }

    @Override // androidx.databinding.e
    public List<e> a() {
        return new ArrayList(0);
    }

    @Override // androidx.databinding.e
    public ViewDataBinding b(f r1, View r2, int r3) {
        if (a.get(r3) > 0) goto L5;
        return null;
    L5:
        if (r2.getTag() == null) goto L8;
        return null;
    L8:
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.e
    public ViewDataBinding c(f r2, View[] r3, int r4) {
        if (r3 != null) goto L5;
    L14:
        return null;
    L5:
        if (r3.length == 0) goto L14;
        if (a.get(r4) <= 0) goto L14;
        if (r3[0].getTag() != null) goto L14;
        throw new RuntimeException("view must have a tag");
    }
}
