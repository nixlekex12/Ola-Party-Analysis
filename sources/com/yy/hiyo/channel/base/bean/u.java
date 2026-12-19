package com.yy.hiyo.channel.base.bean;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class u {
    public final EnterParam a;
    public final BaseImMsg b;
    public final CharSequence c;
    private HashMap<String, Object> d;

    public u(EnterParam r1, BaseImMsg r2, CharSequence r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public HashMap<String, Object> a() {
        return this.d;
    }

    public void b(String r2, Object r3) {
        if (this.d != null) goto L5;
        this.d = new HashMap();
    L5:
        this.d.put(r2, r3);
    }
}
