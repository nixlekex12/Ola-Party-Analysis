package com.yy.hiyo.im.session.model;

import androidx.databinding.Bindable;

/* JADX INFO: loaded from: classes8.dex */
public class l extends androidx.databinding.a implements com.yy.hiyo.im.session.ui.adapter.d {
    private String a;

    @Override // com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 3;
    }

    @Bindable
    public String h() {
        return this.a;
    }
}
