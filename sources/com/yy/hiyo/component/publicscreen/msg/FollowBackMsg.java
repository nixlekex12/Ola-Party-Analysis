package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowBackMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    private boolean clicked;
    private final int relation;
    private final long uid;

    public FollowBackMsg(long r3, int r5) {
        this.uid = r3;
        this.relation = r5;
        setTs(j.r0() / ((long) 1000));
    }

    public final boolean getClicked() {
        return this.clicked;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    public final int getRelation() {
        return this.relation;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setClicked(boolean r1) {
        this.clicked = r1;
    }
}
