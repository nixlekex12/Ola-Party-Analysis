package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.h0;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class r {
    private Set<h0> a;

    r() {
        this.a = new androidx.collection.b();
    }

    public void a(h0 r2) {
        this.a.add(r2);
    }

    public boolean b(String r4) {
        Iterator<h0> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        h0 r1 = r0.next();
        if (r1.b(r4) == false) goto L4;
        if (r1.c(r4) == false) goto L4;
        return true;
    L11:
        return false;
    }

    public boolean c(String r4) {
        Iterator<h0> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        h0 r1 = r0.next();
        if (r1.b(r4) == false) goto L4;
        if (r1.a(r4) == false) goto L4;
        return true;
    L11:
        return false;
    }
}
