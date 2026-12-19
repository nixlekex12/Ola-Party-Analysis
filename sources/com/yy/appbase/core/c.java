package com.yy.appbase.core;

import androidx.annotation.NonNull;
import com.hgrouter.lifecycle.h;
import com.yy.base.logger.m;
import com.yy.framework.core.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class c extends h {
    private List<Integer> mEventHistory;

    public c() {
    }

    protected static int generateEventID() {
        return u.generateID();
    }

    public void handleTimeEvent(int r1) {
    }

    @Override // com.hgrouter.lifecycle.i
    @NonNull
    public String name() {
        return getClass().getSimpleName();
    }

    public void replayTimeEvent(c r7) {
        List<Integer> r0 = this.mEventHistory;
        if (r0 == null) goto L8;
        Iterator<Integer> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        int r2 = r1.next().intValue();
        m.l(this.TAG, "replayTimeEvent class: %s, event: %d", new Object[]{this, Integer.valueOf(r2)});
        r7.handleTimeEvent(r2);
        goto L6
    L10:
        return;
    }

    public void storeTimeEvent(int r3) {
        if ((this instanceof com.yy.appbase.aab.b) == true) goto L5;
        return;
    L5:
        if (this.mEventHistory != null) goto L7;
        this.mEventHistory = new ArrayList(5);
    L7:
        this.mEventHistory.add(Integer.valueOf(r3));
    }
}
