package com.chad.library.adapter.base.entity;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractExpandableItem<T> implements IExpandable<T> {
    protected boolean mExpandable;
    protected List<T> mSubItems;

    public AbstractExpandableItem() {
    }

    public void addSubItem(int r2, T r3) {
        List<T> r0 = this.mSubItems;
        if (r0 == null) goto L8;
        if (r2 < 0) goto L8;
        if (r2 >= r0.size()) goto L8;
        this.mSubItems.add(r2, r3);
        return;
    L8:
        addSubItem(r3);
    }

    public void addSubItem(T r2) {
        if (this.mSubItems != null) goto L5;
        this.mSubItems = new ArrayList();
    L5:
        this.mSubItems.add(r2);
    }

    public boolean contains(T r2) {
        List<T> r0 = this.mSubItems;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(r2) == false) goto L7;
        return true;
    }

    public T getSubItem(int r2) {
        if (hasSubItem() == true) goto L5;
        return null;
    L5:
        if (r2 < this.mSubItems.size()) goto L7;
        return null;
    L7:
        return this.mSubItems.get(r2);
    }

    public int getSubItemPosition(T r2) {
        List<T> r0 = this.mSubItems;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.indexOf(r2);
    }

    @Override // com.chad.library.adapter.base.entity.IExpandable
    public List<T> getSubItems() {
        return this.mSubItems;
    }

    public boolean hasSubItem() {
        List<T> r0 = this.mSubItems;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.size() <= 0) goto L7;
        return true;
    }

    @Override // com.chad.library.adapter.base.entity.IExpandable
    public boolean isExpanded() {
        return this.mExpandable;
    }

    public boolean removeSubItem(int r2) {
        List<T> r0 = this.mSubItems;
        if (r0 == null) goto L9;
        if (r2 >= 0) goto L6;
        return false;
    L6:
        if (r2 >= r0.size()) goto L12;
        this.mSubItems.remove(r2);
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    public boolean removeSubItem(T r2) {
        List<T> r0 = this.mSubItems;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.remove(r2) == false) goto L7;
        return true;
    }

    @Override // com.chad.library.adapter.base.entity.IExpandable
    public void setExpanded(boolean r1) {
        this.mExpandable = r1;
    }

    public void setSubItems(List<T> r1) {
        this.mSubItems = r1;
    }
}
