package com.yy.hiyo.module.homepage.homeuserredpoint;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class RedManager extends e implements c {
    private Set<a> absRedHandlers;
    private Set<c> iRedPointChangeListeners;

    @KvoFieldAnnotation(name = "mIsRedShow")
    private boolean mIsRedShow;

    public RedManager() {
        this.iRedPointChangeListeners = new HashSet();
        this.absRedHandlers = new HashSet();
    }

    private synchronized void onRedPointChanged() {
        monitor-enter(this);
        Iterator<c> r0 = this.iRedPointChangeListeners.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRedPointChange(this.mIsRedShow);     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void setRedPointShow(boolean r2) {
        if (r2 == this.mIsRedShow) goto L6;
        setIsRed(r2);
        onRedPointChanged();
        return;
    }

    void addRedHandler(a r2) {
        if (r2 == null) goto L5;
        r2.c(this);
        this.absRedHandlers.add(r2);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.homeuserredpoint.c
    public synchronized void onRedPointChange(boolean r3) {
        monitor-enter(this);
        Boolean r4 = Boolean.FALSE;     // Catch: Throwable -> L17
        Iterator<a> r0 = this.absRedHandlers.iterator();     // Catch: Throwable -> L17
    L5:
        if (r0.hasNext() == false) goto L14;
        a r1 = r0.next();     // Catch: Throwable -> L17
        if (r4.booleanValue() == false) goto L9;
    L12:
        boolean r5 = true;
    L13:
        r4 = Boolean.valueOf(r5);     // Catch: Throwable -> L17
        goto L5
    L9:
        if (r1.a() == true) goto L12;
        r5 = false;
        goto L13
    L14:
        setRedPointShow(r4.booleanValue());     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public void refreshAll() {
        Iterator<a> r0 = this.absRedHandlers.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b();
        goto L4
    }

    public void setIsRed(boolean r2) {
        setValue("mIsRedShow", Boolean.valueOf(r2));
    }
}
