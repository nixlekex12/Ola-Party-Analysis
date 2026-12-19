package com.yy.hiidostatis.message.sender;

import com.yy.hiidostatis.defs.controller.f;
import com.yy.hiidostatis.inner.g;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.yy.hiidostatis.message.b {
    private final g a;

    public b() {
        this.a = new g();
    }

    private List<InetAddress> c(String r5) {
        List<String> r6 = f.a(r5);
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<String> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        r0.add(InetAddress.getByName(r7.next()));     // Catch: UnknownHostException -> L8
    L8:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "InetAddress.getByName exception: " + e, new Object[0]);
        goto L4
    L10:
        return r0;
    }

    @Override // com.yy.hiidostatis.message.b
    public void a(Call r1) {
        this.a.c();
    }

    @Override // com.yy.hiidostatis.message.b
    public String b(com.yy.hiidostatis.message.bean.a r1) {
        return this.a.a();
    }

    @Override // com.yy.hiidostatis.message.b
    public List<InetAddress> lookup(String r3) throws UnknownHostException {
        com.yy.hiidostatis.inner.util.log.c.m(this, "Host:%s", new Object[]{r3});
        List<InetAddress> r0 = c(r3);
        if (r0.isEmpty() == true) goto L6;
        return r0;
    L6:
        return Dns.SYSTEM.lookup(r3);
    }

    @Override // com.yy.hiidostatis.message.b
    public synchronized void onFailure(Call r1, IOException r2) {
        monitor-enter(this);
        this.a.b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
