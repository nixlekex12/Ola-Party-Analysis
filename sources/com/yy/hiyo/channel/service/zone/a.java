package com.yy.hiyo.channel.service.zone;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.service.channelzone.ChannelZoneModuleData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.api.redpoint.BBSRedPointNotice;
import net.ihago.base.api.redpoint.GetBBSRedPointsReq;
import net.ihago.base.api.redpoint.GetBBSRedPointsRsp;
import net.ihago.base.api.redpoint.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.channel.base.service.channelzone.a {

    @NotNull
    private final String d;

    @NotNull
    private final C1775a f;

    @NotNull
    private final ChannelZoneModuleData g;

    @NotNull
    private final String h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.zone.a$a, reason: collision with other inner class name */
    public static final class C1775a implements f<BBSRedPointNotice> {
        final /* synthetic */ a a;
        final /* synthetic */ j b;

        C1775a(a r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull BBSRedPointNotice r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            m.l(a.Th(this.a), "onNotify uri: " + r8.uri, new Object[0]);
            Integer r0 = r8.uri;
            int r1 = Uri.UriBBSNewPost.getValue();
            if (r0 != null) goto L6;
        L10:
            int r2 = Uri.UriBBSNewReply.getValue();
            if (r0 != null) goto L14;
            return;
        L14:
            if (r0.intValue() != r2) goto L26;
            m.l(a.Th(this.a), "new reply notify cid: " + r8.reply_notice.cid + " , uid: " + r8.reply_notice.uid + " , postId: " + r8.reply_notice.post_id, new Object[0]);
            if (Intrinsics.c(this.b.e(), r8.reply_notice.cid) == false) goto L27;
            long r3 = com.yy.appbase.account.b.n();
            Long r9 = r8.reply_notice.uid;
            if (r9 != null) goto L21;
            return;
        L21:
            if (r3 != r9.longValue()) goto L28;
            ChannelZoneModuleData r10 = this.a.M();
            r10.setReplyCount(r10.getReplyCount() + 1);
            return;
        L28:
            return;
        L27:
            return;
        L26:
            return;
        L6:
            if (r0.intValue() != r1) goto L10;
            m.l(a.Th(this.a), "new post notify cid: " + r8.post_notice.cid, new Object[0]);
            if (Intrinsics.c(this.b.e(), r8.post_notice.cid) == false) goto L24;
            ChannelZoneModuleData r11 = this.a.M();
            r11.setPostCount(r11.getPostCount() + 1);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.base.api.redpoint";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((BBSRedPointNotice) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class b extends k<GetBBSRedPointsRsp> {
        final /* synthetic */ a g;
        final /* synthetic */ Function2<Long, Long, Unit> h;
        final /* synthetic */ Function2<Long, String, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        b(a r1, Function2<? super Long, ? super Long, Unit> r2, Function2<? super Long, ? super String, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBBSRedPointsRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d(a.Th(this.g), "requestBbsRedPoints onError code: " + r5 + " , msg: " + r4, new Object[0]);
            Function2<Long, String, Unit> r0 = this.i;
            if (r0 == null) goto L9;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBBSRedPointsRsp) r1, r2, r4);
        }

        public void x(@NotNull GetBBSRedPointsRsp r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            m.l(a.Th(this.g), "requestBbsRedPoints onResponse code: " + r5 + " , msg: " + r7, new Object[0]);
            if (r.u(r5) == false) goto L8;
            Function2<Long, Long, Unit> r6 = this.h;
            if (r6 == null) goto L7;
            Long r0 = r4.post_count;
            Intrinsics.checkNotNullExpressionValue(r0, "res.post_count");
            Long r1 = r4.reply_count;
            Intrinsics.checkNotNullExpressionValue(r1, "res.reply_count");
            r6.invoke(r0, r1);
        L7:
            ChannelZoneModuleData r8 = this.g.M();
            Long r2 = r4.post_count;
            Intrinsics.checkNotNullExpressionValue(r2, "res.post_count");
            r8.setPostCount(r2.longValue());
            ChannelZoneModuleData r9 = this.g.M();
            Long r10 = r4.reply_count;
            Intrinsics.checkNotNullExpressionValue(r10, "res.reply_count");
            r9.setReplyCount(r10.longValue());
            return;
        L8:
            Function2<Long, String, Unit> r11 = this.i;
            if (r11 == null) goto L16;
            Long r12 = Long.valueOf(r5);
            if (r7 != null) goto L13;
            r7 = "";
        L13:
            r11.invoke(r12, r7);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ long b;

        public c(a r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d1.x(a.Nh(this.a), this.b / ((long) 1000));
        }
    }

    public a(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = "ChannelZoneService";
        C1775a r0 = new C1775a(this, r3);
        this.f = r0;
        r.o().B(r0);
        this.g = new ChannelZoneModuleData();
        this.h = "key_last_enter_channel_time" + r3.e();
    }

    public static final /* synthetic */ String Nh(a r0) {
        return r0.h;
    }

    public static final /* synthetic */ String Th(a r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.base.service.channelzone.a
    public void A(@Nullable Function2<? super Long, ? super Long, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        GetBBSRedPointsReq r0 = new GetBBSRedPointsReq.Builder().cid(this.a.e()).timestamp(Long.valueOf(Zc())).build();
        r.o().H(r0, new b(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.channelzone.a
    public void Ja(long r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.channel.base.service.channelzone.a
    @NotNull
    public ChannelZoneModuleData M() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.channelzone.a
    public long Zc() {
        return d1.n(this.h, 0);
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        m.l(this.d, "onDestroy", new Object[0]);
        r.o().S(this.f);
    }
}
