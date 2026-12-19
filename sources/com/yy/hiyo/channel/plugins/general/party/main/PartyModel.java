package com.yy.hiyo.channel.plugins.general.party.main;

import androidx.annotation.UiThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.edge.GetPartyInfosReq;
import net.ihago.channel.srv.edge.GetPartyInfosRes;
import net.ihago.channel.srv.edge.PartyCancelToFrontReq;
import net.ihago.channel.srv.edge.PartyCancelToFrontRes;
import net.ihago.channel.srv.edge.PartyInfo;
import net.ihago.channel.srv.edge.PartyToFrontReq;
import net.ihago.channel.srv.edge.PartyToFrontRes;
import net.ihago.channel.srv.mgr.GetPartyInfoReq;
import net.ihago.channel.srv.mgr.PartyInfoChannel;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PartyModel {

    @NotNull
    public static final PartyModel a = null;

    @Nullable
    private static com.yy.hiyo.channel.component.invite.online.data.i b;

    @NotNull
    private static String c;

    @Nullable
    private static ArrayList<f1> d;

    @Nullable
    private static ThemeItemBean e;

    @Nullable
    private static List<Long> f;

    public interface a {
        void a(@NotNull ArrayList<f1> r1, @NotNull ThemeItemBean r2, @Nullable List<Long> r3);

        void b(long r1, @Nullable String r3);
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetPartyInfosRes> {
        final /* synthetic */ a g;
        final /* synthetic */ String h;

        b(a r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPartyInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            a r0 = this.g;
            if (r0 == null) goto L6;
            r0.b(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPartyInfosRes) r1, r2, r4);
        }

        @UiThread
        public void x(@NotNull GetPartyInfosRes r25, long r26, @Nullable String r28) {
            Intrinsics.checkNotNullParameter(r25, CrashHianalyticsData.MESSAGE);
            String r5 = "";
            if (com.yy.hiyo.proto.r.u(r26) == false) goto L12;
            ArrayList<f1> r2 = new ArrayList();
            Iterator<PartyInfo> r6 = r25.infos.iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            PartyInfo r7 = r6.next();
            PartyInfoChannel r8 = r7.channel;
            ChannelInfo r11 = com.yy.hiyo.channel.base.a.m(r8.cinfo);
            Long r9 = r8.room_show_uid;
            Intrinsics.checkNotNullExpressionValue(r9, "partyInfo.room_show_uid");
            r11.showUid = r9.longValue();
            ChannelPluginData r12 = com.yy.hiyo.channel.base.a.f(r8.plugin_info, "", "");
            Integer r10 = r8.onlines;
            List<Long> r15 = r8.show_uids;
            Intrinsics.checkNotNullExpressionValue(r11, "channelInfo");
            Intrinsics.checkNotNullExpressionValue(r12, "pluginInfo");
            long r13 = r10.intValue();
            Intrinsics.checkNotNullExpressionValue(r15, "uidList");
            Boolean r14 = r7.is_front;
            Intrinsics.checkNotNullExpressionValue(r14, "info.is_front");
            boolean r16 = r14.booleanValue();
            ConveneInfo r17 = r7.convene;
            Integer r18 = r7.status;
            Intrinsics.checkNotNullExpressionValue(r18, "info.status");
            int r19 = r18.intValue();
            String r3 = r7.icon;
            Intrinsics.checkNotNullExpressionValue(r3, "info.icon");
            r2.add(new f1(r11, r12, r13, r15, r16, r17, r19, r3, null, 0, 768, null));
            goto L6
        L8:
            a r4 = this.g;
            if (r4 == null) goto L11;
            ThemeItemBean r1 = ThemeItemBean.toThemeItemBean(r25.party_background);
            Intrinsics.checkNotNullExpressionValue(r1, "toThemeItemBean(message.party_background)");
            r4.a(r2, r1, null);
        L11:
            com.yy.base.logger.m.l("PartyModel", "getPartyInfoV2 roomlist size=" + r2.size(), new Object[0]);
            return;
        L12:
            com.yy.base.logger.m.d("PartyModel", "getPartyInfoV2 error cid:%s code:%d", new Object[]{this.h, Long.valueOf(r26)});
            a r20 = this.g;
            if (r20 == null) goto L21;
            Result r21 = r25.result;
            if (r21 == null) goto L17;
            r5 = r21.errmsg;
        L17:
            r20.b(r26, r5);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<PartyCancelToFrontRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        c(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PartyCancelToFrontRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PartyCancelToFrontRes) r1, r2, r4);
        }

        @UiThread
        public void x(@NotNull PartyCancelToFrontRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r3 = this.g;
            if (r3 == null) goto L11;
            r3.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r5 = this.g;
            if (r5 == null) goto L13;
            r5.W8((int) r2, "", new Object[0]);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<PartyToFrontRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        d(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PartyToFrontRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PartyToFrontRes) r1, r2, r4);
        }

        @UiThread
        public void x(@NotNull PartyToFrontRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r2) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r3 = this.g;
            if (r3 == null) goto L11;
            r3.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r5 = this.g;
            if (r5 == null) goto L13;
            r5.W8((int) r2, "", new Object[0]);
            return;
        }
    }

    static {
        a = new PartyModel();
        c = "";
    }

    private PartyModel() {
    }

    public static final /* synthetic */ void a(String r0) {
        c = r0;
    }

    public final void b(@NotNull com.yy.hiyo.channel.base.service.j r3, @Nullable com.yy.appbase.common.e<com.yy.hiyo.channel.component.invite.online.data.h> r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        if (b == null) goto L10;
        String r0 = r3.e();
        com.yy.hiyo.channel.component.invite.online.data.i r1 = b;
        if (r1 == null) goto L7;
        String r2 = r1.d();
    L9:
        if (Intrinsics.c(r0, r2) == false) goto L10;
    L11:
        com.yy.hiyo.proto.r.d r5 = new com.yy.hiyo.proto.r.d();
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
        com.yy.hiyo.channel.component.invite.online.data.i r6 = b;
        if (r6 == null) goto L15;
        r6.b(r5, r4);
        return;
    L15:
        return;
    L7:
        r2 = null;
    L10:
        b = new com.yy.hiyo.channel.component.invite.online.data.i(r3);
        goto L11
    }

    public final void c(@NotNull final String r4, @Nullable final a r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("PartyModel", "getPartyInfo cid:%s", new Object[]{r4});
        if (Intrinsics.c(r4, c) == false) goto L8;
        ArrayList<f1> r0 = d;
        if (r0 == null) goto L8;
        if (r5 == null) goto L8;
        Intrinsics.e(r0);
        ThemeItemBean r1 = e;
        Intrinsics.e(r1);
        r5.a(r0, r1, f);
    L8:
        com.yy.hiyo.proto.r.o().N(r4, new GetPartyInfoReq.Builder().cid(r4).build(), new PartyModel$getPartyInfo$1(r5, r4));
    }

    public final void d(@NotNull String r4, @Nullable a r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l("PartyModel", "getPartyInfoV2 cid:%s", new Object[]{r4});
        com.yy.hiyo.proto.r.o().N(r4, new GetPartyInfosReq.Builder().cid(r4).build(), new b(r5, r4));
    }

    public final void e(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        PartyCancelToFrontReq r0 = new PartyCancelToFrontReq.Builder().cid(r4).build();
        com.yy.hiyo.proto.r.o().N(r4, r0, new c(r5));
    }

    public final void f(@NotNull String r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        PartyToFrontReq r0 = new PartyToFrontReq.Builder().cid(r4).build();
        com.yy.hiyo.proto.r.o().N(r4, r0, new d(r5));
    }
}
