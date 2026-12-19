package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class a7 extends TimerTask {
    public final /* synthetic */ z6 a;

    public a7(z6 r1) {
        this.a = r1;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.d();
    }
}
