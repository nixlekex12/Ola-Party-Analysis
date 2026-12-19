package com.tp.adx.sdk;

import android.widget.Button;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ InnerMediaVideoMgr.a c;

    public b(InnerMediaVideoMgr.a r1, long r2, long r4) {
        this.c = r1;
        this.a = r2;
        this.b = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        Button r0 = this.c.a.x;
        if (r0 == null) goto L5;
        r0.setText(this.a + "s");
    L5:
        Button r1 = this.c.a.y;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.getVisibility() == 8) goto L10;
        return;
    L10:
        if (this.b <= 5000) goto L15;
        this.c.a.y.setVisibility(0);
        return;
    }
}
