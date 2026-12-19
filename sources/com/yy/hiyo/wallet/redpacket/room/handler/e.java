package com.yy.hiyo.wallet.redpacket.room.handler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class e implements com.yy.hiyo.wallet.redpacket.room.bro.a, a {
    private final Map<String, com.yy.hiyo.wallet.redpacket.room.bro.b> a;
    private final Vector<com.yy.hiyo.wallet.base.revenue.redpacket.room.b> b;
    private final com.yy.hiyo.wallet.redpacket.room.bro.c c;

    public e() {
        this.a = new ConcurrentHashMap();
        this.b = new Vector();
        this.c = new com.yy.hiyo.wallet.redpacket.room.bro.c(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.handler.a
    public void a(com.yy.hiyo.wallet.base.revenue.redpacket.room.b r2) {
        this.b.remove(r2);
        this.a.remove(r2.a());
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.bro.a
    public void b(com.yy.hiyo.wallet.redpacket.room.bro.b r5) {
        if (this.b.isEmpty() == false) goto L5;
        this.a.put(r5.a, r5);
        return;
    L5:
        Iterator<com.yy.hiyo.wallet.base.revenue.redpacket.room.b> r0 = this.b.iterator();
    L7:
        if (r0.hasNext() == false) goto L21;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r1 = r0.next();
        if (r5.a.equals(r1.a()) == false) goto L7;
        if ((r1 instanceof b) == false) goto L7;
        ((b) r1).b(r5.b);
        goto L7
    }

    public com.yy.hiyo.wallet.base.revenue.redpacket.room.b c(@NonNull com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d r6) {
        m.l("FTRedPacketHandlerManager", "createHandler param: %s", new Object[]{r6});
        String r1 = r6.c();
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r4 = d(r1);
        if (r4 != null) goto L5;
        d r0 = new d(r6, this);
        if (this.a.containsKey(r0.a()) == false) goto L13;
        r0.b(this.a.get(r0.a()).b);
    L13:
        this.b.add(r0);
        return r0;
    L5:
        if (com.yy.base.g.f == true) goto L9;
        m.d("FTRedPacketHandlerManager", "can not create duplication room: %", new Object[]{r1});
        return r4;
    L9:
        throw new IllegalArgumentException("can not create duplication room " + r1);
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.redpacket.room.b d(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return null;
    L5:
        Iterator<com.yy.hiyo.wallet.base.revenue.redpacket.room.b> r0 = this.b.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r2 = r0.next();
        if (r5.equals(r2.a()) == false) goto L7;
        return r2;
    L11:
        return null;
    }
}
