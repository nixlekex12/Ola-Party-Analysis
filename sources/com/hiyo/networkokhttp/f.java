package com.hiyo.networkokhttp;

import com.hiyo.grace.Request;
import com.hiyo.grace.common.RedirectHostManager;
import com.hiyo.grace.f0;
import com.hiyo.grace.k0;
import com.hiyo.grace.l0;
import com.hiyo.grace.r0;
import com.hiyo.grace.y;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f {

    @NotNull
    public static final f a = null;

    @Metadata
    public static final class a extends RequestBody {
        final /* synthetic */ Request<?> a;

        a(Request<?> r1) {
            this.a = r1;
        }

        @Override // okhttp3.RequestBody
        @Nullable
        public MediaType contentType() {
            com.hiyo.grace.d r0 = this.a.b();
            if (r0 == null) goto L9;
            k0 r1 = r0.b();
            if (r1 == null) goto L9;
            String r2 = r1.toString();
            if (r2 == null) goto L9;
            return MediaType.Companion.parse(r2);
        L9:
            return null;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(@NotNull BufferedSink r2) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "sink");
            com.hiyo.grace.d r0 = this.a.b();
            if (r0 == null) goto L6;
            r0.d(r2);
            return;
        }
    }

    static {
        a = new f();
    }

    private f() {
    }

    @NotNull
    public final okhttp3.Request a(@NotNull Request<?> r18, @NotNull r0.a r19, @Nullable Object r20, @Nullable Function2<? super String, ? super Boolean, Unit> r21) {
        Intrinsics.checkNotNullParameter(r18, "request");
        Intrinsics.checkNotNullParameter(r19, "context");
        if (kotlin.text.h.z("GET", r18.G(), true) == false) goto L5;
        RequestBody r4 = null;
    L12:
        String r5 = r18.M();
        String r7 = com.hiyo.grace.bridge.d.d(r5);
        String r8 = "";
        if (r7 != null) goto L15;
        r7 = "";
    L15:
        String r9 = RedirectHostManager.b(r19, r7);
        String r10 = com.hiyo.grace.bridge.d.i(r5, r9);
        if (r10 == null) goto L19;
        r5 = r10;
    L19:
        f0 r11 = r18.F();
        int r12 = r11.e();
        Headers.Builder r13 = new Headers.Builder();
        int r14 = 0;
    L20:
        if (r14 >= r12) goto L29;
        String r15 = r11.b(r14);
        if (r15 != null) goto L24;
        r15 = "";
    L24:
        String r16 = r11.g(r14);
        if (r16 != null) goto L27;
        String r6 = "";
    L28:
        r13.add(r15, r6);
        r14 = r14 + 1;
        goto L20
    L27:
        r6 = r16;
        goto L28
    L29:
        if (r9 != null) goto L31;
    L34:
        boolean r17 = true;
    L35:
        if (r17 == true) goto L42;
        r13.removeAll("Host");
        r13.add("Host", r7);
        com.hago.kmmbase.g r1 = r19.logger();
        if (r1 == null) goto L39;
        String r22 = String.format("request host: " + r7 + " use direct ip: " + r9, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r22, "format(\n                …ectIp\",\n                )");
        r1.i("OkhttpStack", r22);
    L39:
        r13.add("X-IP-Direct", "1");
        if (r21 == null) goto L45;
        Boolean r2 = Boolean.TRUE;
    L44:
        r21.invoke(r7, r2);
    L45:
        okhttp3.Request.Builder r3 = new okhttp3.Request.Builder();
        String r23 = com.hiyo.netlibbase.e.a.a(r5);
        if (r23 == null) goto L49;
        r8 = r23;
    L49:
        okhttp3.Request.Builder r24 = r3.url(r8).headers(r13.build()).method(r18.G(), r4);
        if (r18.e() == true) goto L52;
        CacheControl.Builder r25 = new CacheControl.Builder().noCache();
    L53:
        r24.cacheControl(r25.build());
        if (r20 == null) goto L56;
        r24.tag(r20.getClass(), r20);
    L56:
        Iterator<Map.Entry<Object, Object>> r0 = r18.x().entrySet().iterator();
    L58:
        if (r0.hasNext() == false) goto L61;
        Object r26 = r0.next().getValue();
        r24.tag(r26.getClass(), r26);
        goto L58
    L61:
        return r24.build();
    L52:
        r25 = new CacheControl.Builder().maxStale(12, TimeUnit.HOURS);
        goto L53
    L42:
        if (r21 == null) goto L45;
        r2 = Boolean.FALSE;
        goto L44
    L31:
        if (r9.length() == 0) goto L34;
        r17 = false;
        goto L35
    L5:
        if ((r18.b() instanceof y) == false) goto L8;
        y r27 = (y) r18.b();
        Intrinsics.e(r27);
        r4 = new h(r27);
        goto L12
    L8:
        if ((r18.b() instanceof l0) == false) goto L10;
        l0 r28 = (l0) r18.b();
        Intrinsics.e(r28);
        r4 = new i(r28);
        goto L12
    L10:
        r4 = new a(r18);
        goto L12
    }
}
