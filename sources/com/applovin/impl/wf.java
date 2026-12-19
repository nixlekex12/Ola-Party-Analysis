package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class wf extends BroadcastReceiver {
    private final List a;

    public interface a {
        void a();

        void b();
    }

    public wf(Context r3) {
        this.a = Collections.synchronizedList(new ArrayList());
        r3.getApplicationContext().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private static boolean a(Intent r1) {
        Bundle r2 = r1.getExtras();
        if (r2 == null) goto L8;
        Object r3 = r2.get("networkInfo");
        if ((r3 instanceof NetworkInfo) == true) goto L7;
        return false;
    L7:
        return ((NetworkInfo) r3).isConnected();
    L8:
        return false;
    }

    public void a(a r2) {
        this.a.add(r2);
    }

    public void b(a r2) {
        this.a.remove(r2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if (r3.getAction() != null) goto L5;
        return;
    L5:
        if (r3.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") == true) goto L8;
        return;
    L8:
        if (isInitialStickyBroadcast() == false) goto L10;
        return;
    L10:
        ArrayList r4 = new ArrayList(this.a);
        boolean r5 = a(r3);
        Iterator r6 = r4.iterator();
        if (r5 == false) goto L16;
    L13:
        if (r6.hasNext() == false) goto L22;
        ((a) r6.next()).a();
        goto L13
    L22:
        return;
    L16:
        if (r6.hasNext() == false) goto L23;
        ((a) r6.next()).b();
        goto L16
    }
}
