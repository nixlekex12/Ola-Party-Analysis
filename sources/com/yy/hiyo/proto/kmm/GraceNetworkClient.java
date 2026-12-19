package com.yy.hiyo.proto.kmm;

import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.k0;
import com.hiyo.grace.o0;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.INetworkClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.n;
import kotlin.jvm.functions.p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GraceNetworkClient implements INetworkClient {

    @NotNull
    private final Grace a;

    @NotNull
    private final j b;

    public static final class a implements INetworkClient.a {
        final /* synthetic */ y1 a;

        a(y1 r1) {
            this.a = r1;
        }

        @Override // com.joyy.hagorpc.INetworkClient.a
        @Nullable
        public String a() {
            y1 r0 = this.a;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.a();
        }

        @Override // com.joyy.hagorpc.INetworkClient.a
        public boolean b(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            y1 r0 = this.a;
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.b(r2);
        }

        @Override // com.joyy.hagorpc.INetworkClient.a
        @NotNull
        public String c() {
            y1 r0 = this.a;
            if (r0 == null) goto L7;
            Request<?> r1 = r0.request();
            if (r1 == null) goto L7;
            String r2 = r1.A();
        L9:
            return String.valueOf(r2);
        L7:
            r2 = null;
            goto L9
        }

        @Override // com.joyy.hagorpc.INetworkClient.a
        public void close(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            y1 r0 = this.a;
            if (r0 == null) goto L6;
            r0.close(r2, r3);
            return;
        }
    }

    public static final class b extends Request.a<s1> {
        b() {
        }
    }

    public static final class c extends z1 {
        final /* synthetic */ INetworkClient.b a;

        c(INetworkClient.b r1) {
            this.a = r1;
        }

        @Override // com.hiyo.grace.z1
        public void a(@Nullable y1 r1, int r2, @Nullable String r3) {
            super.a(r1, r2, r3);
            INetworkClient.b r4 = this.a;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r4.b(r2, r3);
        }

        @Override // com.hiyo.grace.z1
        public void c(@Nullable y1 r1, int r2, @Nullable Throwable r3) {
            super.c(r1, r2, r3);
            INetworkClient.b r4 = this.a;
            if (r3 == null) goto L5;
            String r5 = r3.getLocalizedMessage();
        L6:
            if (r5 != null) goto L8;
            r5 = "unknown error";
        L8:
            r4.a(r5, Integer.valueOf(r2));
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.hiyo.grace.z1
        public void e(@Nullable y1 r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, "bytes");
            super.e(r2, r3);
            this.a.d(r3);
        }

        @Override // com.hiyo.grace.z1
        public void f(@Nullable y1 r1, @Nullable r1<?> r2, @Nullable String r3) {
            super.f(r1, r2, r3);
            this.a.c();
        }
    }

    public static final class d implements h<s1> {
        final /* synthetic */ n<byte[], Long, Map<String, ? extends List<String>>, Unit> a;
        final /* synthetic */ p<Boolean, Boolean, Integer, String, Map<String, ? extends List<String>>, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        d(n<? super byte[], ? super Long, ? super Map<String, ? extends List<String>>, Unit> r1, p<? super Boolean, ? super Boolean, ? super Integer, ? super String, ? super Map<String, ? extends List<String>>, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        private final boolean c(int r2) {
            if (r2 != 99) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.hiyo.grace.h
        public void onFailure(@Nullable g<s1> r7, @Nullable Throwable r8) {
            int r9 = o0.a.c(r8);
            p<Boolean, Boolean, Integer, String, Map<String, ? extends List<String>>, Unit> r0 = this.b;
            Boolean r1 = Boolean.FALSE;
            Boolean r2 = Boolean.valueOf(c(r9));
            Integer r3 = Integer.valueOf(r9);
            if (r8 == null) goto L5;
            String r10 = r8.getLocalizedMessage();
        L6:
            r0.invoke(r1, r2, r3, String.valueOf(r10), j0.h());
            return;
        L5:
            r10 = null;
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onResponse(@Nullable g<s1> r9, @Nullable r1<s1> r10) {
            Integer r11 = null;
            if (r10 != null) goto L62;
        L9:
            Map<String, List<String>> r0 = null;
        L10:
            String r1 = "";
            boolean r2 = true;
            if (r10 != null) goto L13;
        L15:
            r2 = false;
        L16:
            if (r2 == false) goto L37;
            s1 r3 = r10.j().a();     // Catch: Throwable -> L7
            if (r3 == null) goto L20;
            byte[] r4 = r3.g();     // Catch: Throwable -> L7
        L21:
            if (r4 == null) goto L32;
            long r5 = r4.length;     // Catch: Throwable -> L7
            n<byte[], Long, Map<String, ? extends List<String>>, Unit> r12 = this.a;     // Catch: Throwable -> L7
            Long r6 = Long.valueOf(r5);     // Catch: Throwable -> L7
            if (r0 != null) goto L25;
            r0 = j0.h();     // Catch: Throwable -> L7
        L25:
            r12.invoke(r4, r6, r0);     // Catch: Throwable -> L7
            com.hiyo.grace.a r13 = r10.j();
            if (r13 == null) goto L63;
            s1 r14 = r13.a();
            if (r14 == null) goto L64;
            r14.close();
            return;
        L64:
            return;
        L63:
            return;
        L32:
            StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L7
            r7.append("response data is null, body: ");     // Catch: Throwable -> L7
            s1 r8 = r10.c();     // Catch: Throwable -> L7
            if (r8 == null) goto L35;
            String r15 = r8.toString();     // Catch: Throwable -> L7
        L36:
            r7.append(r15);     // Catch: Throwable -> L7
            r1 = r7.toString();     // Catch: Throwable -> L7
            goto L37
        L35:
            r15 = null;
            goto L36
        L20:
            r4 = null;
        L37:
            p<Boolean, Boolean, Integer, String, Map<String, ? extends List<String>>, Unit> r16 = this.b;     // Catch: Throwable -> L7
            Boolean r17 = Boolean.FALSE;     // Catch: Throwable -> L7
            if (r10 == null) goto L40;
            int r18 = r10.e();     // Catch: Throwable -> L7
        L41:
            Integer r19 = Integer.valueOf(r18);     // Catch: Throwable -> L7
            StringBuilder r20 = new StringBuilder();     // Catch: Throwable -> L7
            r20.append("response fail, code: ");     // Catch: Throwable -> L7
            if (r10 == null) goto L44;
            r11 = Integer.valueOf(r10.e());     // Catch: Throwable -> L7
        L44:
            r20.append(r11);     // Catch: Throwable -> L7
            r20.append(" msg: ");     // Catch: Throwable -> L7
            r20.append(r1);     // Catch: Throwable -> L7
            String r21 = r20.toString();     // Catch: Throwable -> L7
            if (r0 != null) goto L47;
            r0 = j0.h();     // Catch: Throwable -> L7
        L47:
            r16.invoke(r17, r17, r19, r21, r0);     // Catch: Throwable -> L7
            if (r10 == null) goto L65;
            com.hiyo.grace.a r22 = r10.j();
            if (r22 == null) goto L66;
            s1 r23 = r22.a();
            if (r23 == null) goto L67;
            r23.close();
            return;
        L67:
            return;
        L66:
            return;
        L65:
            return;
        L40:
            r18 = -1;
            goto L41
        L13:
            if (r10.h() != true) goto L15;
        L62:
            com.hiyo.grace.a r24 = r10.j();     // Catch: Throwable -> L7
            if (r24 == null) goto L9;
            r0 = r24.d();     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            if (r10 == null) goto L61;
            com.hiyo.grace.a r110 = r10.j();
            if (r110 == null) goto L61;
            s1 r111 = r110.a();
            if (r111 == null) goto L61;
            r111.close();
        L61:
            throw th;
        }
    }

    public static final class e extends Request.a<s1> {
        e() {
        }
    }

    public GraceNetworkClient(@NotNull final Grace r2) {
        Intrinsics.checkNotNullParameter(r2, "grace");
        this.a = r2;
        this.b = k.b(new GraceNetworkClient$mWebSocketGrace$2(r2));
    }

    private final Grace c() {
        return (Grace) this.b.getValue();
    }

    @Override // com.joyy.hagorpc.INetworkClient
    public boolean a(@NotNull String r8, @NotNull INetworkClient.HttpMethod r9, @NotNull Map<String, String> r10, @NotNull byte[] r11, long r12, @NotNull n<? super byte[], ? super Long, ? super Map<String, ? extends List<String>>, Unit> r14, @NotNull p<? super Boolean, ? super Boolean, ? super Integer, ? super String, ? super Map<String, ? extends List<String>>, Unit> r15) {
        Intrinsics.checkNotNullParameter(r8, "httpUrl");
        Intrinsics.checkNotNullParameter(r9, "method");
        Intrinsics.checkNotNullParameter(r10, "requestHeader");
        Intrinsics.checkNotNullParameter(r11, "payload");
        Intrinsics.checkNotNullParameter(r14, "onResponse");
        Intrinsics.checkNotNullParameter(r15, "onError");
        HashMap r13 = new HashMap();
        r13.putAll(r10);
        Request.a<s1> r16 = new e().url(r8).group(BizScenc.HTTP_RPC).addHeader(r13).post(com.hiyo.grace.d.a.e(com.hiyo.grace.d.a, k0.e.a("application/proto"), r11, 0, 0, 12, null));
        if (r12 <= 0) goto L5;
        r16.waitTimeout(r12);
    L5:
        this.a.S(r16.build()).enqueue(new d(r14, r15));
        return true;
    }

    @Override // com.joyy.hagorpc.INetworkClient
    @NotNull
    public INetworkClient.a b(@NotNull String r3, @NotNull Map<String, String> r4, @NotNull INetworkClient.b r5) {
        Intrinsics.checkNotNullParameter(r3, "wsUrl");
        Intrinsics.checkNotNullParameter(r4, "header");
        Intrinsics.checkNotNullParameter(r5, "listener");
        HashMap r0 = new HashMap();
        r0.putAll(r4);
        Request<s1> r6 = new b().get().group(BizScenc.WEB_SOCKET).addHeader(r0).url(r3).build();
        return new a(c().T(r6, new c(r5)));
    }
}
