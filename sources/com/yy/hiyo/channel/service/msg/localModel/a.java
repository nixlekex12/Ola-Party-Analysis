package com.yy.hiyo.channel.service.msg.localModel;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private HashMap<Long, com.yy.hiyo.channel.base.db.b> a;

    public a() {
    }

    public com.yy.hiyo.channel.base.db.b a(long r3) {
        HashMap<Long, com.yy.hiyo.channel.base.db.b> r0 = this.a;
        if (r0 != null) goto L5;
        this.a = new HashMap(3);
        com.yy.hiyo.channel.base.db.b r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        com.yy.hiyo.channel.base.db.b r2 = new com.yy.hiyo.channel.base.db.b(r3);
        this.a.put(Long.valueOf(r3), r2);
        return r2;
    L5:
        r1 = r0.get(Long.valueOf(r3));
        goto L6
    }
}
