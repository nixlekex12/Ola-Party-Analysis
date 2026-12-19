package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.push.cu;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class be extends bn.a implements com.xiaomi.push.ak.a {
    private long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f720a;

    static class a implements com.xiaomi.push.ak.b {
        a() {
        }

        @Override // com.xiaomi.push.ak.b
        public String a(String r3) {
            Uri.Builder r4 = Uri.parse(r3).buildUpon();
            r4.appendQueryParameter("sdkver", String.valueOf(48));
            r4.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            r4.appendQueryParameter("os", cu.a(Build.MODEL + ":" + Build.VERSION.INCREMENTAL));
            r4.appendQueryParameter("mi", String.valueOf(com.xiaomi.channel.commonutils.android.j.a()));
            URL r0 = new URL(r4.toString());
            if (r0.getPort() == (-1)) goto L10;
            r0.getPort();
        L10:
            System.currentTimeMillis();     // Catch: IOException -> L8
            String r5 = com.xiaomi.push.y.a(com.xiaomi.channel.commonutils.android.j.m184a(), r0);     // Catch: IOException -> L8
            System.currentTimeMillis();     // Catch: IOException -> L8
            return r5;
        L8:
            e = move-exception;
            throw e;
        }
    }

    static class b extends com.xiaomi.push.ak {
        protected b(Context r1, com.xiaomi.push.aj r2, com.xiaomi.push.ak.b r3, String r4) {
            super(r1, r2, r3, r4);
        }

        @Override // com.xiaomi.push.ak
        protected String a(ArrayList<String> r1, String r2, String r3, boolean r4) {
            return super.a(r1, r2, r3, r4);
        L4:
            e = move-exception;
            com.xiaomi.push.y.b(com.xiaomi.push.ak.a);
            throw e;
        }
    }

    be(XMPushService r1) {
        this.f720a = r1;
    }

    public static void a(XMPushService r8) {
        be r0 = new be(r8);
        bn.a().a(r0);
        monitor-enter(com.xiaomi.push.ak.class);
        com.xiaomi.push.ak.a(r0);     // Catch: Throwable -> L7
        com.xiaomi.push.ak.a(r8, null, new a(), "0", "push", "2.2");     // Catch: Throwable -> L7
        monitor-exit(com.xiaomi.push.ak.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.ak.a
    public com.xiaomi.push.ak a(Context r2, com.xiaomi.push.aj r3, com.xiaomi.push.ak.b r4, String r5) {
        return new b(r2, r3, r4, r5);
    }

    @Override // com.xiaomi.push.service.bn.a
    public void a(com.xiaomi.push.at.a r1) {
    }

    @Override // com.xiaomi.push.service.bn.a
    public void a(com.xiaomi.push.au.b r7) {
        if (r7.m297b() == true) goto L5;
        return;
    L5:
        if (r7.m296a() == true) goto L7;
        return;
    L7:
        if ((System.currentTimeMillis() - this.a) <= 3600000) goto L28;
        com.xiaomi.channel.commonutils.logger.b.m189a("fetch bucket :" + r7.m296a());
        this.a = System.currentTimeMillis();
        com.xiaomi.push.ak r8 = com.xiaomi.push.ak.a();
        r8.m264a();
        r8.m269c();
        com.xiaomi.push.bt r0 = this.f720a.m606a();
        if (r0 == null) goto L29;
        com.xiaomi.push.ag r9 = r8.b(r0.m391a().c());
        if (r9 == null) goto L30;
        ArrayList<String> r10 = r9.m251a();
        boolean r1 = true;
        Iterator<String> r2 = r10.iterator();
    L14:
        if (r2.hasNext() == false) goto L18;
        if (r2.next().equals(r0.mo392a()) == false) goto L14;
        r1 = false;
    L18:
        if (r1 == true) goto L20;
        return;
    L20:
        if (r10.isEmpty() == true) goto L32;
        com.xiaomi.channel.commonutils.logger.b.m189a("bucket changed, force reconnect");
        this.f720a.a(0, null);
        this.f720a.a(false);
        return;
    L32:
        return;
    L30:
        return;
    L29:
        return;
    }
}
