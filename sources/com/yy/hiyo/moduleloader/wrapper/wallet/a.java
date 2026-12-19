package com.yy.hiyo.moduleloader.wrapper.wallet;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.moduleloader.wrapper.wallet.a$a, reason: collision with other inner class name */
    class C2177a implements com.yy.hiyo.wallet.prop.gift.statis.a.InterfaceC2522a {
        C2177a() {
        }

        @Override // com.yy.hiyo.wallet.prop.gift.statis.a.InterfaceC2522a
        public String a(String r4) {
            if (a.a(r4) == true) goto L5;
        L13:
            return "";
        L5:
            if (ServiceManagerProxy.d() == null) goto L13;
            j r5 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r4);
            if (r5 == null) goto L13;
            ChannelPluginData r6 = r5.R2().yf();
            if (r6 == null) goto L13;
            return r6.getPluginId();
        }

        @Override // com.yy.hiyo.wallet.prop.gift.statis.a.InterfaceC2522a
        public int b(String r4) {
            if (a.a(r4) == true) goto L5;
        L11:
            return -1;
        L5:
            if (ServiceManagerProxy.d() == null) goto L11;
            j r5 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r4);
            if (r5 == null) goto L11;
            return r5.t3().d4();
        }

        @Override // com.yy.hiyo.wallet.prop.gift.statis.a.InterfaceC2522a
        public boolean c(String r4) {
            if (a.a(r4) == true) goto L5;
        L13:
            return false;
        L5:
            if (ServiceManagerProxy.d() == null) goto L13;
            j r5 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r4);
            if (r5 == null) goto L13;
            ChannelPluginData r6 = r5.R2().yf();
            if (r6 == null) goto L13;
            return r6.isVideoMode();
        }
    }

    static /* synthetic */ boolean a(String r0) {
        return c(r0);
    }

    public static void b() {
        com.yy.hiyo.wallet.prop.gift.statis.a.C0(new C2177a());
    }

    private static boolean c(String r1) {
        if (r1.startsWith("C") == false) goto L5;
    L8:
        return true;
    L5:
        if (r1.startsWith("P") == true) goto L8;
        return false;
    }
}
