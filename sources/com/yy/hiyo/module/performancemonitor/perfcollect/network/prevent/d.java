package com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent;

import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.http.IHttpRequestSender;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.utils.d1;
import com.yy.hiyo.proto.preventduplicater.e;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static <Data> void a(String r0, byte[] r1, Map<String, String> r2, int r3, INetRespCallback<Data> r4, Map<String, String> r5, IHttpRequestSender r6) {
        a.d(r0, r1, r2, r3, r4, r5, r6);
    }

    public static void b() {
        d();
        a.i();
        c.b();
    }

    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> boolean c(String r0, REQ r1, com.yy.hiyo.proto.rpc.a<REQ, RES> r2, @Nullable com.yy.hiyo.proto.callback.d<RES> r3, boolean r4) {
        return c.c(r0, r1, r2, r3, r4);
    }

    public static void d() {
        if (d1.e("netduplicater") == false) goto L5;
        d1.t("netduplicater");
    L5:
        com.yy.hiyo.proto.callback.c.c(com.yy.appbase.unifyconfig.config.opt.net.prevent.a.b(1));
        com.yy.hiyo.proto.callback.c.d(com.yy.appbase.unifyconfig.config.opt.net.prevent.a.b(2));
    }

    public static <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void e(String r0, REQ r1, com.yy.hiyo.proto.rpc.a<REQ, RES> r2, @Nullable com.yy.hiyo.proto.callback.d<RES> r3, boolean r4, e r5) {
        c.d(r0, r1, r2, r3, r4, r5);
    }
}
