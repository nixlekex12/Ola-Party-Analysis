package com.yy.hiyo.game.base.widget.label;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public class LabelFlowLayout extends GameFlowLayout implements LabelAdapter.OnDataChangedListener {
    private LabelAdapter mLabelAdapter;
    private OnLabelClickListener mOnLabelClickListener;
    private OnUnableSelectListener mOnUnableSelectListener;

    public interface OnLabelClickListener {
        boolean onLabelClick(View r1, int r2, boolean r3, GameFlowLayout r4);
    }

    public interface OnUnableSelectListener {
        void onUnableSelect();
    }

    public LabelFlowLayout(Context r1) {
        super(r1);
    }

    public LabelFlowLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public LabelFlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ void access$000(LabelFlowLayout r0, LabelView r1, int r2) {
        r0.doSelect(r1, r2);
    }

    private void changeAdapter() {
        removeAllViews();
        LabelAdapter r0 = this.mLabelAdapter;
        final int r2 = 0;
    L4:
        if (r2 >= r0.getCount()) goto L12;
        View r3 = r0.getView(this, r2, r0.getItem(r2));
        final LabelView r4 = new LabelView(getContext());
        r3.setDuplicateParentStateEnabled(true);
        if (r3.getLayoutParams() == null) goto L8;
        r4.setLayoutParams(r3.getLayoutParams());
    L8:
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r4.addView(r3);
        addView(r4);
        if (r0.getSelectedList().contains(r0.getItem(r2)) == false) goto L11;
        setChildChecked(r2, r4);
    L11:
        r3.setClickable(false);
        r4.setOnClickListener(new AnonymousClass1(this, r4, r2));
        r2 = r2 + 1;
        goto L4
    }

    private void doSelect(LabelView r3, int r4) {
        if (r3.isChecked() == false) goto L5;
        setChildUnChecked(r4, r3);
        OnLabelClickListener r0 = this.mOnLabelClickListener;
        if (r0 == null) goto L19;
        boolean r1 = false;
    L16:
        r0.onLabelClick(r3, r4, r1, this);
        return;
    L19:
        return;
    L5:
        if (this.mLabelAdapter.getLeftCount() > 0) goto L10;
        OnUnableSelectListener r2 = this.mOnUnableSelectListener;
        if (r2 == null) goto L10;
        r2.onUnableSelect();
        return;
    L10:
        setChildChecked(r4, r3);
        r0 = this.mOnLabelClickListener;
        if (r0 == null) goto L18;
        r1 = true;
        goto L16
    }

    private void setChildChecked(int r2, LabelView r3) {
        r3.setChecked(true);
        this.mLabelAdapter.onSelected(r2, r3.getLabelView());
    }

    private void setChildUnChecked(int r2, LabelView r3) {
        r3.setChecked(false);
        this.mLabelAdapter.unSelected(r2, r3.getLabelView());
    }

    public LabelAdapter getAdapter() {
        return this.mLabelAdapter;
    }

    @Override // com.yy.hiyo.game.base.widget.label.LabelAdapter.OnDataChangedListener
    public void onChanged() {
        changeAdapter();
    }

    public void setAdapter(LabelAdapter r1) {
        this.mLabelAdapter = r1;
        r1.setOnDataChangedListener(this);
        this.mLabelAdapter.getSelectedList().clear();
        changeAdapter();
    }

    public void setOnLabelClickListener(OnLabelClickListener r1) {
        this.mOnLabelClickListener = r1;
    }

    public void setOnUnableSelectListener(OnUnableSelectListener r1) {
        this.mOnUnableSelectListener = r1;
    }
}
