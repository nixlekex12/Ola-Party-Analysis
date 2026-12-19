package com.yy.hiyo.im.session.model;

import androidx.databinding.Bindable;

/* JADX INFO: loaded from: classes8.dex */
public class i0 extends androidx.databinding.a implements com.yy.hiyo.im.session.ui.adapter.d {
    private String a;

    public i0() {
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 1;
    }

    @Bindable
    public String h() {
        return this.a;
    }

    public void i(String r1) {
        this.a = r1;
        notifyPropertyChanged(55);
    }
}
