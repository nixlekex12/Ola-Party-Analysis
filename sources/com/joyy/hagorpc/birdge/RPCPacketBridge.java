package com.joyy.hagorpc.birdge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.RPCPacketV3;
import com.joyy.hagorpc.i;
import com.joyy.hagorpc.internal.RPCCore;
import com.joyy.hagorpc.internal.e0;
import com.joyy.hagorpc.internal.f0;
import com.joyy.hagorpc.internal.z;
import com.joyy.hagorpc.t;
import com.joyy.hagorpc.v;
import com.joyy.hagorpc.x;
import ikxd.cproxy.InnerV2;
import ikxd.cproxy.InnerV3;
import ikxd.online.HeartBeatReq;
import ikxd.online.HeartBeatRes;
import ikxd.online.IKXDOnlineProto;
import ikxd.online.Uri;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.srv.ypush.CommonNotice;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCPacketBridge {

    @NotNull
    public static final RPCPacketBridge a = null;

    static {
        a = new RPCPacketBridge();
    }

    private RPCPacketBridge() {
    }

    @Nullable
    public final RPCPacketV2 a(@NotNull i.c r5, @Nullable String r6, boolean r7, @Nullable Map<String, String> r8) {
        Intrinsics.checkNotNullParameter(r5, "heartBeatInfo");
        boolean r0 = true;
        if (r5.e() == false) goto L19;
        v.a r9 = RPCCore.a.M("ikxd_online_d", false);
        IKXDOnlineProto.Builder r2 = new IKXDOnlineProto.Builder();
        HeartBeatReq.Builder r10 = new HeartBeatReq.Builder().changed(Boolean.valueOf(r7)).back_ground(Boolean.valueOf(r9.c()));
        if (r6 != null) goto L7;
    L10:
        if (r0 == true) goto L12;
        r10.gid(r6);
    L12:
        if (r8 == null) goto L14;
        r10.bizs(r8);
    L14:
        final byte[] r11 = r2.header(z.a.b(r9.a())).uri(Uri.kUriHeartBeatReq).heartbeat_req(r10.build()).build().encode();
        RPCPacketV2 r12 = c(r11);
        if (r12 == null) goto L18;
        r12.c(new RPCPacketBridge$createOnlineProto$1(r11));
    L18:
        return r12;
    L7:
        if (r6.length() == 0) goto L10;
        r0 = false;
        goto L10
    L19:
        v.a r13 = RPCCore.a.M("net.ihago.online.srv.online", true).t("BaseOnline.HeartBeat");
        baseonline.HeartBeatReq.Builder r14 = new baseonline.HeartBeatReq.Builder().changed(Boolean.valueOf(r7)).back_ground(Boolean.valueOf(r13.c()));
        if (r6 != null) goto L22;
    L25:
        if (r0 == true) goto L27;
        r14.gid(r6);
    L27:
        if (r8 == null) goto L30;
        r14.bizs(r8);
    L30:
        return new RPCPacketV2(r13.a(), 0, r14.build().encode());
    L22:
        if (r6.length() == 0) goto L25;
        r0 = false;
        goto L25
    }

    @NotNull
    public final t b(@NotNull byte[] r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        CommonNotice r6 = CommonNotice.ADAPTER.decode(r5);
        String r1 = r6.sname;
        Intrinsics.checkNotNullExpressionValue(r1, "result.sname");
        Long r2 = r6.uri;
        Intrinsics.checkNotNullExpressionValue(r2, "result.uri");
        return new t(r1, r2.longValue(), r6.payload.toByteArray());
    }

    @Nullable
    public final RPCPacketV2 c(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        InnerV2 r3 = f0.a.b(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return e0.a.a(r3);
    }

    @Nullable
    public final RPCPacketV3 d(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        InnerV3 r3 = f0.a.c(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return e0.a.b(r3);
    }

    @Nullable
    public final x e(@NotNull i.c r6, @NotNull byte[] r7) {
        Intrinsics.checkNotNullParameter(r6, "heartbeatInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        Long r0 = null;
        long r1 = 0;
        if (r6.e() == false) goto L18;
        HeartBeatRes r8 = IKXDOnlineProto.ADAPTER.decode(r7).heartbeat_res;
        if (r8 == null) goto L7;
        Long r3 = r8.next;
    L8:
        if (r3 != null) goto L10;
        long r4 = 0;
    L11:
        if (r8 == null) goto L13;
        r0 = r8.timestamp;
    L13:
        if (r0 == null) goto L17;
        r1 = r0.longValue();
    L17:
        return new x(r4, r1);
    L10:
        r4 = r3.longValue();
        goto L11
    L7:
        r3 = null;
        goto L8
    L18:
        baseonline.HeartBeatRes r9 = baseonline.HeartBeatRes.ADAPTER.decode(r7);
        Long r10 = r9.result.errcode;
        if (r10 != null) goto L22;
    L33:
        return null;
    L22:
        if (r10.longValue() != 0) goto L33;
        Long r2 = r9.next;
        if (r2 != null) goto L26;
        long r5 = 0;
    L27:
        Long r11 = r9.timestamp;
        if (r11 == null) goto L32;
        r1 = r11.longValue();
    L32:
        return new x(r5, r1);
    L26:
        r5 = r2.longValue();
        goto L27
    }

    @NotNull
    public final byte[] f(@NotNull RPCPacketV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "packet");
        return e0.a.c(r2).encode();
    }
}
