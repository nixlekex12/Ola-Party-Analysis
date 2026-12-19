package com.yy.hiyo.http;

import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.Request;
import com.hiyo.grace.RequestMethod;
import com.hiyo.grace.r1;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.r0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class RealHGHttpRpcCall<REQ, RES> implements d<REQ, RES> {

    @NotNull
    private final Method a;

    @NotNull
    private final String b;
    private final REQ c;

    @NotNull
    private final Class<RES> d;

    @NotNull
    private final Map<String, String> e;

    @NotNull
    private final Function1<Map<String, String>, Map<String, String>> f;

    @NotNull
    private final Function1<RES, Boolean> g;

    @NotNull
    private final Function1<RES, Long> h;

    @NotNull
    private final Function1<RES, String> i;

    /* JADX INFO: renamed from: com.yy.hiyo.http.RealHGHttpRpcCall$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements Function1<Map<String, ? extends String>, Map<String, ? extends String>> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke(Map<String, ? extends String> r1) {
            return invoke2(r1);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Map<String, String> invoke2(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "it");
            return r2;
        }
    }

    public static final class a extends Request.a<String> {
        a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealHGHttpRpcCall(@NotNull Method r2, @NotNull String r3, REQ r4, @NotNull Class<RES> r5, @NotNull Map<String, String> r6, @NotNull Function1<? super Map<String, String>, ? extends Map<String, String>> r7, @NotNull Function1<? super RES, Boolean> r8, @NotNull Function1<? super RES, Long> r9, @NotNull Function1<? super RES, String> r10) {
        Intrinsics.checkNotNullParameter(r2, "method");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "resClass");
        Intrinsics.checkNotNullParameter(r6, "header");
        Intrinsics.checkNotNullParameter(r7, "interceptRequest");
        Intrinsics.checkNotNullParameter(r8, "isResOk");
        Intrinsics.checkNotNullParameter(r9, "getErrorCode");
        Intrinsics.checkNotNullParameter(r10, "getMsg");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
    }

    public static final /* synthetic */ i0 b(RealHGHttpRpcCall r0, String r1) {
        return r0.d(r1);
    }

    private final Pair<Request<String>, Map<String, String>> c(String r11, Method r12) {
        JSONObject r0 = new JSONObject(r11);
        Map r13 = j0.A(this.f.invoke(new HashMap()));
        Iterator<String> r1 = r0.keys();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "key");
        r13.put(r2, r0.get(r2).toString());
        goto L4
    L6:
        LinkedHashMap r3 = new LinkedHashMap();
        CommonHttpHeader.fillHttpHeaderMap(this.b, r3, this.e);
        Request.a<String> r4 = new a().url(this.b).addHeader(j0.o(this.e, r3));
        if (r12 != Method.POST) goto L9;
        r4.method(RequestMethod.POST, r13);
    L19:
        return new Pair(r4.build(), r13);
    L9:
        ArrayList r5 = new ArrayList(r13.size());
        Iterator r14 = r13.entrySet().iterator();
    L11:
        if (r14.hasNext() == false) goto L13;
        Map.Entry r6 = (Map.Entry) r14.next();
        r5.add(Uri.encode((String) r6.getKey()) + '=' + Uri.encode((String) r6.getValue()));
        goto L11
    L13:
        String r15 = r.r0(r5, ContainerUtils.FIELD_DELIMITER, null, null, 0, null, null, 62, null);
        if (kotlin.text.h.U(this.b, "?", false, 2, null) == false) goto L16;
        StringBuilder r7 = new StringBuilder();
        r7.append(this.b);
        char r8 = '&';
    L17:
        r7.append(r8);
        r7.append(r15);
        r4.url(r7.toString()).method(RequestMethod.GET, null);
        goto L19
    L16:
        r7 = new StringBuilder();
        r7.append(this.b);
        r8 = '?';
        goto L17
    }

    @WorkerThread
    private final i0<RES> d(String r22) {
        long r8 = System.currentTimeMillis();
        m.l("HGHttpRpcCall", "request start, " + r22 + ", " + this.b, new Object[0]);     // Catch: Exception -> L21
        String r13 = com.yy.base.utils.json.a.o(this.c);     // Catch: Exception -> L21
        Intrinsics.checkNotNullExpressionValue(r13, "reqJson");     // Catch: Exception -> L21
        Pair<Request<String>, Map<String, String>> r14 = c(r13, this.a);     // Catch: Exception -> L21
        Request<String> r15 = r14.component1();     // Catch: Exception -> L21
        Map<String, String> r16 = r14.component2();     // Catch: Exception -> L21
        r1 r10 = com.yy.base.okhttp.g.r().S(r15).execute();     // Catch: Exception -> L21
        if (r10 == null) goto L7;
        String r11 = (String) r10.c();     // Catch: Exception -> L21
        if (r11 == null) goto L7;
    L8:
        Object r17 = com.yy.base.utils.json.a.j(r11, this.d);     // Catch: Exception -> L21
        long r12 = System.currentTimeMillis() - r8;     // Catch: Exception -> L21
        StringBuilder r18 = new StringBuilder();     // Catch: Exception -> L21
        r18.append("request end, ");     // Catch: Exception -> L21
        r18.append(r22);     // Catch: Exception -> L21
        r18.append(' ');     // Catch: Exception -> L19
        r18.append(r12);     // Catch: Exception -> L19
        r18.append(" ms, ");     // Catch: Exception -> L19
        r18.append(this.b);     // Catch: Exception -> L19
        r18.append(", req:");     // Catch: Exception -> L19
        r18.append(r16);     // Catch: Exception -> L19
        r18.append(", response ");     // Catch: Exception -> L19
        r18.append(r11);     // Catch: Exception -> L19
        r18.append(", res ");     // Catch: Exception -> L19
        r18.append(r17);     // Catch: Exception -> L19
        m.l("HGHttpRpcCall", r18.toString(), new Object[0]);     // Catch: Exception -> L19
        if (r17 != null) goto L13;
    L15:
        if (r17 == null) goto L17;
        long r9 = this.h.invoke((RES) r17).longValue();     // Catch: Exception -> L19
        c.a(r9);     // Catch: Exception -> L19
        m.d("HGHttpRpcCall", "request end, " + r22 + " url " + this.b + ", request error: req " + r13 + ", response " + r11, new Object[0]);     // Catch: Exception -> L19
        com.yy.yylite.commonbase.hiido.i.I(kotlin.text.h.a1(this.b, "?", null, 2, null), r12, String.valueOf(r9));     // Catch: Exception -> L19
        return new com.yy.hiyo.proto.g(r17, r9, this.i.invoke((RES) r17));
    L17:
        m.d("HGHttpRpcCall", "request end, " + r22 + " url " + this.b + ", request res null: req " + r13 + ", response " + r11, new Object[0]);     // Catch: Exception -> L19
        com.yy.yylite.commonbase.hiido.i.I(kotlin.text.h.a1(this.b, "?", null, 2, null), r12, "-1");     // Catch: Exception -> L19
        return new com.yy.hiyo.proto.g(null, -1, "res null: " + r11);
    L13:
        if (this.g.invoke((RES) r17).booleanValue() == false) goto L15;
        com.yy.yylite.commonbase.hiido.i.I(kotlin.text.h.a1(this.b, "?", null, 2, null), r12, "0");     // Catch: Exception -> L19
        return r0.a(r0.b(r17));
    L19:
        e = e;
    L23:
        m.c("HGHttpRpcCall", "request end, " + r22 + " url " + this.b + ", request exception", e, new Object[0]);
        com.yy.yylite.commonbase.hiido.i.I(kotlin.text.h.a1(this.b, "?", null, 2, null), System.currentTimeMillis() - r8, "-1");
        return new com.yy.hiyo.proto.g(null, (long) com.yy.base.utils.network.g.s(e), "exception " + e);
    L7:
        r11 = "";
    L21:
        e = e;
        goto L23
    }

    @Override // com.yy.hiyo.http.d
    @NotNull
    public com.yy.hiyo.proto.f<RES> a() {
        final i r0 = new i();
        g.d(new RealHGHttpRpcCall$enqueue$1(this, r0));
        return r0;
    }

    @Override // com.yy.hiyo.http.d
    @NotNull
    public i0<RES> execute() {
        return d("execute");
    }
}
