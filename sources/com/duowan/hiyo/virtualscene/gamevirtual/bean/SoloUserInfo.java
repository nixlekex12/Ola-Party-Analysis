package com.duowan.hiyo.virtualscene.gamevirtual.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class SoloUserInfo {
    private int state;
    private long uid;

    public SoloUserInfo(long r1, int r3) {
        this.uid = r1;
        this.state = r3;
    }

    public /* synthetic */ SoloUserInfo(long r1, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r3);
    }

    public final int getState() {
        return this.state;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setState(int r1) {
        this.state = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
