package com.yy.base.utils;

import com.yy.base.event.kvo.KvoFieldAnnotation;

/* JADX INFO: loaded from: classes5.dex */
public class WsConnectUtils {
    private static boolean a = true;
    public static final NetStateKvo b = null;

    public static class NetStateKvo extends com.yy.base.event.kvo.e {

        @KvoFieldAnnotation(name = "sIsWsConnect")
        boolean sIsWsConnect;

        public NetStateKvo() {
            this.sIsWsConnect = true;
        }
    }

    static {
        b = new NetStateKvo();
    }

    public static boolean a() {
        return a;
    }

    public static void b(boolean r2) {
        a = r2;
        b.setValue("sIsWsConnect", Boolean.valueOf(r2));
    }
}
