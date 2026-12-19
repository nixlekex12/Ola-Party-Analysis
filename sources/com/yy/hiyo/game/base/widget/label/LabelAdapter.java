package com.yy.hiyo.game.base.widget.label;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class LabelAdapter<T> {
    private int leftCount;
    private List<T> mLabelDatas;
    private OnDataChangedListener mOnDataChangedListener;
    private List<T> mSelectedList;

    interface OnDataChangedListener {
        void onChanged();
    }

    public LabelAdapter(List<T> r2) {
        this.mSelectedList = new ArrayList();
        this.mLabelDatas = r2;
    }

    public LabelAdapter(T[] r2) {
        this.mSelectedList = new ArrayList();
        this.mLabelDatas = new ArrayList(Arrays.asList(r2));
    }

    public int getCount() {
        List<T> r0 = this.mLabelDatas;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    public T getItem(int r2) {
        return this.mLabelDatas.get(r2);
    }

    public int getLeftCount() {
        return this.leftCount;
    }

    public List<T> getSelectedList() {
        return this.mSelectedList;
    }

    public abstract View getView(GameFlowLayout r1, int r2, T r3);

    public void notifyDataChanged() {
        this.mOnDataChangedListener.onChanged();
    }

    public void onSelected(int r1, View r2) {
        T r3 = this.mLabelDatas.get(r1);
        if (this.mSelectedList.contains(r3) == true) goto L6;
        this.mSelectedList.add(r3);
        return;
    }

    public void onSelected(T r2) {
        if (this.mSelectedList.contains(r2) == true) goto L6;
        this.mSelectedList.add(r2);
        return;
    }

    public void setLeftCount(int r1) {
        this.leftCount = r1;
    }

    void setOnDataChangedListener(OnDataChangedListener r1) {
        this.mOnDataChangedListener = r1;
    }

    public boolean setSelected(int r1, T r2) {
        return false;
    }

    public void setSelectedList(List<T> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.size() == 0) goto L9;
        this.mSelectedList.clear();
        this.mSelectedList.addAll(r2);
        notifyDataChanged();
        return;
    }

    public void unSelected(int r1, View r2) {
        T r3 = this.mLabelDatas.get(r1);
        this.mSelectedList.remove(r3);
    }

    public void unSelected(T r2) {
        this.mSelectedList.remove(r2);
    }
}
