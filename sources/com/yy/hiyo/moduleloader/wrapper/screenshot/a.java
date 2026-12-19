package com.yy.hiyo.moduleloader.wrapper.screenshot;

import com.yy.appbase.screenshot.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.moduleloader.wrapper.screenshot.a$a, reason: collision with other inner class name */
    class C2176a implements b.d {
        C2176a() {
        }

        @Override // com.yy.appbase.screenshot.b.d
        public String a(String r3) {
            c0 r0 = ServiceManagerProxy.d();
            Objects.requireNonNull(r0);
            j r4 = ((l) r0.U(l.class)).tm(r3);
            if (r4 == null) goto L8;
            ChannelPluginData r5 = r4.R2().yf();
            if (r5 != null) goto L7;
            return "";
        L7:
            return r5.getPluginId();
        L8:
            return "";
        }

        @Override // com.yy.appbase.screenshot.b.d
        public int b(String r3) {
            c0 r0 = ServiceManagerProxy.d();
            Objects.requireNonNull(r0);
            j r4 = ((l) r0.U(l.class)).tm(r3);
            if (r4 != null) goto L5;
            return -1;
        L5:
            return r4.t3().d4();
        }
    }

    public static void a() {
        b.A(new C2176a());
    }
}
