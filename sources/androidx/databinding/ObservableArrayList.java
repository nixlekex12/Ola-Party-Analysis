package androidx.databinding;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements k<T> {
    private transient i mListeners;

    public ObservableArrayList() {
        this.mListeners = new i();
    }

    private void notifyAdd(int r2, int r3) {
        i r0 = this.mListeners;
        if (r0 == null) goto L6;
        r0.q(this, r2, r3);
        return;
    }

    private void notifyRemove(int r2, int r3) {
        i r0 = this.mListeners;
        if (r0 == null) goto L6;
        r0.r(this, r2, r3);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int r1, T r2) {
        super.add(r1, r2);
        notifyAdd(r1, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T r2) {
        super.add(r2);
        notifyAdd(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int r2, Collection<? extends T> r3) {
        boolean r0 = super.addAll(r2, r3);
        if (r0 == false) goto L5;
        notifyAdd(r2, r3.size());
    L5:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> r3) {
        int r0 = size();
        boolean r4 = super.addAll(r3);
        if (r4 == false) goto L5;
        notifyAdd(r0, size() - r0);
    L5:
        return r4;
    }

    @Override // androidx.databinding.k
    public void addOnListChangedCallback(k.a r2) {
        if (this.mListeners != null) goto L5;
        this.mListeners = new i();
    L5:
        this.mListeners.b(r2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int r0 = size();
        super.clear();
        if (r0 == 0) goto L6;
        notifyRemove(0, r0);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int r3) {
        T r0 = (T) super.remove(r3);
        notifyRemove(r3, 1);
        return r0;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object r1) {
        int r2 = indexOf(r1);
        if (r2 < 0) goto L6;
        remove(r2);
        return true;
    L6:
        return false;
    }

    @Override // androidx.databinding.k
    public void removeOnListChangedCallback(k.a r2) {
        i r0 = this.mListeners;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int r1, int r2) {
        super.removeRange(r1, r2);
        notifyRemove(r1, r2 - r1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int r3, T r4) {
        T r5 = (T) super.set(r3, r4);
        i r0 = this.mListeners;
        if (r0 == null) goto L5;
        r0.p(this, r3, 1);
    L5:
        return r5;
    }
}
