package com.yy.hiyo.channel.plugins.radio.video.top;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.starry.GetAnchorInfoReq;
import net.ihago.money.api.starry.GetAnchorInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    public static final class a extends k<GetAnchorInfoRes> {
        final /* synthetic */ Function1<GetAnchorInfoRes, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super GetAnchorInfoRes, Unit> r1) {
            this.g = r1;
            super("requestStarInfo");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            m.l("requestStarInfo", "onResponse " + r2.starry_level + ", " + r2.nick_icon_url, new Object[0]);
            this.g.invoke(r2);
        }
    }

    public e() {
    }

    public final void a(@NotNull String r4, long r5, @NotNull Function1<? super GetAnchorInfoRes, Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "next");
        m.l("RadioTopModel", "requestStarInfo " + r4 + ", " + r5, new Object[0]);
        r.o().I(r4, new GetAnchorInfoReq.Builder().anchor_uid(Long.valueOf(r5)).build(), new a(r7));
    }
}
