package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TeamUpCodeMsg extends BaseImMsg {

    @Nullable
    private g bean;

    public TeamUpCodeMsg() {
        setTs(j.r0() / ((long) 1000));
    }

    public TeamUpCodeMsg(@Nullable BaseImMsg r5) {
        super(r5);
        setTs(j.r0() / ((long) 1000));
    }

    @Nullable
    public final g getBean() {
        return this.bean;
    }

    public final void setBean(@Nullable g r1) {
        this.bean = r1;
    }
}
