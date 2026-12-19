package com.yy.hiyo.channel.service.media;

import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetLiveRoomMiddleInfosReq;
import net.ihago.room.api.rrec.GetLiveRoomMiddleInfosRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    public static final l a = null;

    @NotNull
    private static final ConcurrentHashMap<String, String> b = null;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetLiveRoomMiddleInfosRes> {
        a() {
            super("GetLiveRoomMiddleInfosReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLiveRoomMiddleInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLiveRoomMiddleInfosRes) r1, r2, r4);
        }

        public void x(@NotNull GetLiveRoomMiddleInfosRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L13;
            Map<String, String> r4 = r2.infos;
            Intrinsics.checkNotNullExpressionValue(r4, "res.infos");
            if ((!r4.isEmpty()) == false) goto L20;
            Map<String, String> r6 = r2.infos;
            Intrinsics.checkNotNullExpressionValue(r6, "res.infos");
            Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
        L8:
            if (r7.hasNext() == false) goto L21;
            Map.Entry<String, String> r8 = r7.next();
            if (p1.E(r8.getValue()) == true) goto L11;
            ConcurrentHashMap r9 = l.a();
            String r10 = r8.getKey();
            Intrinsics.checkNotNullExpressionValue(r10, "it.key");
            String r11 = r8.getValue();
            Intrinsics.checkNotNullExpressionValue(r11, "it.value");
            r9.put(r10, r11);
            goto L8
        L11:
            l.a().remove(r8.getKey());
            goto L8
        L21:
            return;
        L20:
            return;
        }
    }

    static {
        a = new l();
        b = new ConcurrentHashMap();
    }

    private l() {
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return b;
    }

    @JvmStatic
    public static final void b(@NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "cids");
        com.yy.base.logger.m.l("StreamInfoManager", "preloadRoomMiddleInfos size:" + r4.size(), new Object[0]);
        if (r4.isEmpty() == false) goto L6;
        return;
    L6:
        if (r4.size() <= 50) goto L8;
        List<String> r1 = r4.subList(0, 50);
        List<String> r5 = r4.subList(50, r1.size());
        a.c(r1);
        b(r5);
        return;
    L8:
        a.c(r4);
    }

    private final void c(List<String> r3) {
        GetLiveRoomMiddleInfosReq r4 = new GetLiveRoomMiddleInfosReq.Builder().cids(r3).build();
        r.o().M(r4, new a());
    }

    @JvmStatic
    @Nullable
    public static final String d(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "cid");
        return b.get(r1);
    }
}
