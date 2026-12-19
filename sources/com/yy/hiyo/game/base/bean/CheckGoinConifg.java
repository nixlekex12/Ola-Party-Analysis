package com.yy.hiyo.game.base.bean;

import com.yy.appbase.callback.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class CheckGoinConifg {
    public final b callback;
    public int fromType;
    public final GameInfo gameInfo;
    public int status;
    public List<Long> uids;

    public CheckGoinConifg(b r2, GameInfo r3, int r4) {
        this.uids = new ArrayList();
        this.callback = r2;
        this.gameInfo = r3;
        this.fromType = r4;
    }

    public CheckGoinConifg(b r2, GameInfo r3, List<Long> r4) {
        this.uids = new ArrayList();
        this.callback = r2;
        this.gameInfo = r3;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.size() <= 0) goto L9;
        this.uids.addAll(r4);
        return;
    }

    public String toString() {
        return "CheckGoinConifg{callback=" + this.callback + ", gameInfo=" + this.gameInfo + ", fromType=" + this.fromType + ", status=" + this.status + ", uids=" + this.uids + '}';
    }
}
