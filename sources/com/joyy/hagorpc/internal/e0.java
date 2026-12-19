package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.RPCPacketV2;
import com.joyy.hagorpc.RPCPacketV3;
import common.Header;
import ikxd.cproxy.InnerV2;
import ikxd.cproxy.InnerV3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e0 {

    @NotNull
    public static final e0 a = null;

    static {
        a = new e0();
    }

    private e0() {
    }

    @NotNull
    public final RPCPacketV2 a(@NotNull InnerV2 r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Header r1 = r5.header;
        if (r1 == null) goto L6;
        com.joyy.hagorpc.v r2 = z.a.a(r1);
        if (r2 == null) goto L6;
    L7:
        Integer r3 = r5.uri;
        if (r3 != null) goto L10;
        int r4 = 0;
    L11:
        ByteString r6 = r5.payload;
        if (r6 == null) goto L15;
        byte[] r7 = r6.toByteArray();
        if (r7 == null) goto L15;
    L17:
        return new RPCPacketV2(r2, r4, r7);
    L15:
        r7 = new byte[0];
        goto L17
    L10:
        r4 = r3.intValue();
    L6:
        r2 = com.joyy.hagorpc.v.o.a();
        goto L7
    }

    @Nullable
    public final RPCPacketV3 b(@Nullable InnerV3 r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        Long r0 = r10.seqid;
        Intrinsics.checkNotNullExpressionValue(r0, "seqid");
        long r1 = r0.longValue();
        Integer r2 = r10.msgtype;
        Intrinsics.checkNotNullExpressionValue(r2, "msgtype");
        int r3 = r2.intValue();
        Integer r4 = r10.version;
        Intrinsics.checkNotNullExpressionValue(r4, "version");
        int r5 = r4.intValue();
        Long r6 = r10.magic;
        Intrinsics.checkNotNullExpressionValue(r6, "magic");
        return new RPCPacketV3(r1, r3, r5, r6.longValue(), r10.payload.toByteArray());
    }

    @NotNull
    public final InnerV2 c(@NotNull RPCPacketV2 r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        InnerV2.Builder r0 = new InnerV2.Builder().uri(Integer.valueOf(r4.b)).header(z.a.b(r4.a));
        ByteString.Companion r1 = ByteString.Companion;
        byte[] r5 = r4.c;
        InnerV2 r6 = r0.payload(r1.of(Arrays.copyOf(r5, r5.length))).build();
        Intrinsics.checkNotNullExpressionValue(r6, "Builder()\n            .u…ad))\n            .build()");
        return r6;
    }
}
