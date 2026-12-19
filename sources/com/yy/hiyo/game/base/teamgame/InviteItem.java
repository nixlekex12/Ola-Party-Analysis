package com.yy.hiyo.game.base.teamgame;

/* JADX INFO: loaded from: classes8.dex */
public abstract class InviteItem<Data> {
    public final Data data;

    private InviteItem() {
    }

    public InviteItem(Data r1) {
        this.data = r1;
    }

    public abstract Integer type();
}
