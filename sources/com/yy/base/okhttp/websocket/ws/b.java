package com.yy.base.okhttp.websocket.ws;

import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.hiyo.netlibbase.NetLibDef;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private final Grace a;

    public b(Grace r1) {
        this.a = r1;
    }

    public y1 a(Request r1, z1 r2, Object r3) {
        Request.a r4 = r1.H().network(NetLibDef.CRONET.getNetLibName()).group(BizScenc.WEB_SOCKET);
        return this.a.T(r4.build(), r2);
    }
}
