package com.yy.hiyo.im.session.model;

import androidx.databinding.Bindable;

/* JADX INFO: loaded from: classes8.dex */
public class y extends SearchFriend {
    private boolean a;
    private String b;

    public y(String r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.im.session.model.SearchFriend, com.yy.hiyo.im.session.ui.adapter.e
    public int getListViewType() {
        return 1;
    }

    @Bindable
    public String getTitle() {
        return this.b;
    }

    @Bindable
    public boolean h() {
        return this.a;
    }
}
