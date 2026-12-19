package com.yy.hiyo.im.session.model;

import androidx.databinding.Bindable;

/* JADX INFO: loaded from: classes8.dex */
public class b extends ChatSession<a> {
    private com.yy.appbase.service.c0 V;
    private String W;

    public b() {
        super(5, new a());
    }

    @Bindable
    public String E0() {
        return this.W;
    }

    public com.yy.appbase.service.c0 F0() {
        return this.V;
    }

    public void G0(String r1) {
        this.W = r1;
        notifyPropertyChanged(15);
    }

    public void H0(com.yy.appbase.service.c0 r1) {
        this.V = r1;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        o0("-4");
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession, com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 1;
    }
}
