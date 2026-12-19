package com.yy.hiyo.channel.component.seat.bean;

import android.util.Pair;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.yy.appbase.safelivedata.a<Pair<Boolean, String>> {
    public a() {
    }

    public boolean r() {
        Pair<Boolean, String> r0 = f();
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if ("LOADING".equals(r0.second) == true) goto L8;
        return false;
    }
}
