package com.yy.hiyo.channel.module.endpage;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetEndPageReq;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmReq;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.money.api.starry.GetLiveResultReq;
import net.ihago.money.api.starry.GetLiveResultRes;
import net.ihago.room.api.calculator.GetAnchorShowDataReq;
import net.ihago.room.api.calculator.GetAnchorShowDataRes;
import net.ihago.room.api.calculator.ResetRoomJinDouNotifyReq;
import net.ihago.room.api.calculator.ResetRoomJinDouNotifyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelEndPageModel {

    public static final class a extends com.yy.hiyo.proto.callback.k<GetAnchorShowDataRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<GetAnchorShowDataRes> h;

        a(String r1, com.yy.appbase.callback.b<GetAnchorShowDataRes> r2) {
            this.g = r1;
            this.h = r2;
            super("GetAnchorShowDataRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorShowDataRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<GetAnchorShowDataRes> r0 = this.h;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{""});
        L5:
            com.yy.base.logger.m.l("ChannelEndPageModel", "requestAnchorShowData onError=" + r5 + ", code=" + r6 + ", channelId=" + this.g, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorShowDataRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorShowDataRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("ChannelEndPageModel", "requestAnchorShowData onResponse code=" + r6 + "，channelId=" + this.g, new Object[0]);
            if (r.u(r6) == false) goto L7;
            com.yy.appbase.callback.b<GetAnchorShowDataRes> r7 = this.h;
            if (r7 == null) goto L11;
            r7.O1(r5, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<GetAnchorShowDataRes> r0 = this.h;
            if (r0 == null) goto L13;
            r0.W8((int) r6, r8, new Object[]{r5});
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetShowAnchorCurrentLiveCharmRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> g;

        b(com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> r1, String r2) {
            this.g = r1;
            super(r2);
        }

        private final String y(GetShowAnchorCurrentLiveCharmRes r3) {
            return "total_charm " + r3.total_charm + ", charm " + r3.charm + ", total_beans " + r3.total_beans + ", audio_beans " + r3.audio_beans + ", video_beans " + r3.video_beans + ", today_total_beans " + r3.today_total_beans;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetShowAnchorCurrentLiveCharmRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            com.yy.base.logger.m.d("ChannelEndPageModel", "requestCurrLiveData onError " + r5 + ", " + r6, new Object[0]);
            com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> r0 = this.g;
            if (r0 == null) goto L8;
            if (r5 != null) goto L6;
            r5 = "";
        L6:
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetShowAnchorCurrentLiveCharmRes) r1, r2, r4);
        }

        public void x(@NotNull GetShowAnchorCurrentLiveCharmRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            com.yy.base.logger.m.l("ChannelEndPageModel", "requestCurrLiveData onResponse " + y(r2), new Object[0]);
            com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.O1(r2, new Object[0]);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetEndPageRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> h;

        c(String r1, com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> r2) {
            this.g = r1;
            this.h = r2;
            super("GetEndPageRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEndPageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> r0 = this.h;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{""});
        L5:
            com.yy.base.logger.m.l("ChannelEndPageModel", "requestEndPageData onError=" + r5 + ", code=" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEndPageRes) r1, r2, r4);
        }

        public void x(@NotNull GetEndPageRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("ChannelEndPageModel", "requestEndPageData onResponse code=" + r6 + ", channelId=" + this.g, new Object[0]);
            if (r.u(r6) == false) goto L7;
            com.yy.hiyo.channel.module.endpage.data.b r7 = com.yy.hiyo.channel.module.endpage.data.b.p.a(r5);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> r9 = this.h;
            if (r9 == null) goto L11;
            r9.O1(r7, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> r0 = this.h;
            if (r0 == null) goto L13;
            r0.W8((int) r6, r8, new Object[]{r5});
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<ResetRoomJinDouNotifyRes> {
        d() {
            super("ResetRoomJinDouNotifyRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ResetRoomJinDouNotifyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("ChannelEndPageModel", "resetRoomJinDouNotify onError=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ResetRoomJinDouNotifyRes) r1, r2, r4);
        }

        public void x(@NotNull ResetRoomJinDouNotifyRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            com.yy.base.logger.m.l("ChannelEndPageModel", "resetRoomJinDouNotify code=%s, msg=%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public ChannelEndPageModel() {
    }

    public final void a(@NotNull String r4, @Nullable com.yy.appbase.callback.b<GetAnchorShowDataRes> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetAnchorShowDataReq r0 = new GetAnchorShowDataReq.Builder().room_id(r4).build();
        r.o().I(r4, r0, new a(r4, r5));
    }

    public final void b(@NotNull String r5, @Nullable com.yy.appbase.callback.b<GetShowAnchorCurrentLiveCharmRes> r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        GetShowAnchorCurrentLiveCharmReq r0 = new GetShowAnchorCurrentLiveCharmReq.Builder().live_id(null).build();
        r.o().I(r5, r0, new b(r6, "ChannelEndPageModel.requestCurrLiveData"));
    }

    public final void c(@NotNull String r4, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.module.endpage.data.b> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.base.logger.m.l("ChannelEndPageModel", "requestEndPageData channelId=%s", new Object[]{r4});
        r.o().H(new GetEndPageReq.Builder().cid(r4).showing(Boolean.FALSE).build(), new c(r4, r5));
    }

    public final void d(@NotNull final String r5, @NotNull final Function1<? super GetLiveResultRes, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r6, "next");
        com.yy.base.logger.m.l("ChannelEndPageModel", "requestLiveResult " + r5, new Object[0]);
        final String r3 = "ChannelEndPageModel.requestLiveResult";
        r.o().I(r5, new GetLiveResultReq.Builder().build(), new ChannelEndPageModel$requestLiveInfo$1(r5, r6, r3));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        ResetRoomJinDouNotifyReq r0 = new ResetRoomJinDouNotifyReq.Builder().build();
        r.o().I(r4, r0, new d());
    }
}
