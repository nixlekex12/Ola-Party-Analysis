package com.inmobi.media;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public final class ud extends TimerTask {
    public final /* synthetic */ vd a;
    public final /* synthetic */ byte b;

    public ud(vd r1, byte r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.b(this.b);
    }
}
