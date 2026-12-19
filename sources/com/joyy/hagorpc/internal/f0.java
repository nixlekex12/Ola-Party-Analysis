package com.joyy.hagorpc.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.MSGTYPE;
import common.Header;
import ikxd.cproxy.InnerV2;
import ikxd.cproxy.InnerV3;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f0 {

    @NotNull
    public static final f0 a = null;

    @NotNull
    private static volatile com.joyy.hagorpc.e b;

    static {
        a = new f0();
        b = new com.joyy.hagorpc.impl.a();
    }

    private f0() {
    }

    @JvmStatic
    @NotNull
    public static final Header.Builder a(@NotNull String r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r12, "sName");
        com.joyy.hagorpc.v.a r14 = RPCCore.a.M(r12, r13);
        Header.Builder r15 = new Header.Builder();
        boolean r1 = false;
        if (r14.n().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r15.sname(r14.n());
    L8:
        Header.Builder r2 = r15.seqid(Long.valueOf(r14.m())).code(Long.valueOf(r14.e())).back_ground(Boolean.valueOf(r14.c()));
        byte[] r4 = r14.d();
        ByteString r9 = null;
        if (r4 == null) goto L11;
        ByteString r3 = ByteString.Companion.of$default(ByteString.Companion, r4, 0, 0, 3, null);
    L12:
        Header.Builder r5 = r2.biz(r3);
        byte[] r6 = r14.l();
        if (r6 == null) goto L15;
        r9 = ByteString.Companion.of$default(ByteString.Companion, r6, 0, 0, 3, null);
    L15:
        r5.routing_key(r9);
        if (r14.h().length() <= 0) goto L18;
        boolean r7 = true;
    L19:
        if (r7 == false) goto L21;
        r15.lang(r14.h());
    L21:
        String r8 = r14.o();
        if (r8 != null) goto L24;
    L27:
        boolean r10 = true;
    L28:
        if (r10 == true) goto L31;
        r15.tid(r14.o());
    L31:
        if (r14.k().length() <= 0) goto L33;
        boolean r11 = true;
    L34:
        if (r11 == false) goto L37;
        r15.roomid(r14.k());
    L37:
        if (r14.i().length() <= 0) goto L39;
        boolean r16 = true;
    L40:
        if (r16 == false) goto L43;
        r15.method(r14.i());
    L43:
        if (r14.p().length() <= 0) goto L45;
        boolean r17 = true;
    L46:
        if (r17 == false) goto L49;
        r15.version(r14.p());
    L49:
        if (r14.p().length() <= 0) goto L51;
        boolean r18 = true;
    L52:
        if (r18 == false) goto L55;
        r15.version(r14.p());
    L55:
        if (r14.j() == MSGTYPE.MSGTYPE_UNKNOWN) goto L58;
        r15.msgtype(Header.MSGTYPE.fromValue(r14.j().getValue()));
    L58:
        if ((!r14.f().isEmpty()) == false) goto L64;
        Map<String, byte[]> r19 = r14.f();
        LinkedHashMap r20 = new LinkedHashMap(kotlin.collections.j0.d(r19.size()));
        Iterator<T> r21 = r19.entrySet().iterator();
    L61:
        if (r21.hasNext() == false) goto L63;
        Map.Entry r22 = (Map.Entry) r21.next();
        r20.put(r22.getKey(), ByteString.Companion.of$default(ByteString.Companion, (byte[]) r22.getValue(), 0, 0, 3, null));
        goto L61
    L63:
        r15.extend(r20);
    L64:
        String r23 = r14.g();
        if (r23 != null) goto L67;
    L68:
        r1 = true;
    L69:
        if (r1 == true) goto L71;
        r15.gameid(r14.g());
    L71:
        return r15;
    L67:
        if (r23.length() != 0) goto L69;
    L51:
        r18 = false;
        goto L52
    L45:
        r17 = false;
        goto L46
    L39:
        r16 = false;
        goto L40
    L33:
        r11 = false;
        goto L34
    L24:
        if (r8.length() == 0) goto L27;
        r10 = false;
        goto L28
    L18:
        r7 = false;
        goto L19
    L11:
        r3 = null;
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    @Nullable
    public final InnerV2 b(@NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r5, "bs");
        if (r5.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L14;
        return null;
    L14:
        byte[] r6 = Arrays.copyOf(r5, r5.length);     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "copyOf(this, newSize)");     // Catch: Exception -> L11
        return InnerV2.ADAPTER.decode(r6);
    L11:
        e = move-exception;
        b.a("ProtoUtils", "", e);
        return null;
    L5:
        r0 = false;
        goto L7
    }

    @Nullable
    public final InnerV3 c(@NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r5, "bs");
        if (r5.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L14;
        return null;
    L14:
        byte[] r6 = Arrays.copyOf(r5, r5.length);     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "copyOf(this, newSize)");     // Catch: Exception -> L11
        return InnerV3.ADAPTER.decode(r6);
    L11:
        e = move-exception;
        b.a("ProtoUtils", "", e);
        return null;
    L5:
        r0 = false;
        goto L7
    }

    public final void d(@NotNull com.joyy.hagorpc.e r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        b = r2;
    }

    public final synchronized long e() {
        monitor-enter(this);
        long r0 = UniqueSeq.a.c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String f(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        String r0 = URLEncoder.encode(r5, "UTF-8");     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "encode(url, \"UTF-8\")");     // Catch: Exception -> L5
        return r0;
    L5:
        e = move-exception;
        b.a("ProtoUtils", "urlEncoderEncode", e);
        return r5;
    }
}
