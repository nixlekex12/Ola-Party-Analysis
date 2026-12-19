package com.yy.appbase.virtualgameaction;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class VirtualGameAction {
    private int category;
    private long id;
    private final long uid;

    public VirtualGameAction(long r1, long r3, int r5) {
        this.uid = r1;
        this.id = r3;
        this.category = r5;
    }

    public final int getCategory() {
        return this.category;
    }

    public final long getId() {
        return this.id;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setCategory(int r1) {
        this.category = r1;
    }

    public final void setId(long r1) {
        this.id = r1;
    }
}
