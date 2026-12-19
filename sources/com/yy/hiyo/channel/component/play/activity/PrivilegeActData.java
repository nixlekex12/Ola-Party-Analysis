package com.yy.hiyo.channel.component.play.activity;

import com.yy.hiyo.wallet.base.action.ActivityAction;

/* JADX INFO: loaded from: classes6.dex */
public class PrivilegeActData extends ActivityAction {
    private final String tittle;
    private final boolean useNewUi;

    public PrivilegeActData(String r1, boolean r2) {
        this.tittle = r1;
        this.useNewUi = r2;
    }

    public String getTittle() {
        return this.tittle;
    }

    public boolean getUseNew() {
        return this.useNewUi;
    }
}
