package com.yy.hiyo.channel.component.channellist.ui;

import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Runnable {
    final /* synthetic */ DrawerLiveDataLayout a;

    h(DrawerLiveDataLayout r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (DrawerLiveDataLayout.y3(this.a) <= 0) goto L6;
        long r0 = System.currentTimeMillis() - DrawerLiveDataLayout.z3(this.a);
        YYTextView r2 = DrawerLiveDataLayout.w3(this.a).m;
        DrawerLiveDataLayout r3 = this.a;
        r2.setText(DrawerLiveDataLayout.v3(r3, DrawerLiveDataLayout.y3(r3) + ((int) (r0 / ((long) 1000)))));
        this.a.postDelayed(this, 1000);
        return;
    }
}
