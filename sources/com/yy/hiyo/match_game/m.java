package com.yy.hiyo.match_game;

import android.os.Bundle;
import android.os.Message;
import biz.SourceEntry;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.secretcall.SecretCallMatchInfo;
import com.yy.hiyo.channel.secretcall.SecretCallStatus;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import net.ihago.room.api.rrec.QuickMatchOne4ClientRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class m implements com.yy.hiyo.match_game.base.service.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final List<MatchGameItemBean> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<QuickMatchOne4ClientRes> {
        final /* synthetic */ com.yy.hiyo.match_game.base.service.b d;

        b(com.yy.hiyo.match_game.base.service.b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            this.d.onFailed(r4, r3);
            com.yy.base.logger.m.d("MatchService", "matchChannel: error: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            if (r4 == true) goto L4;
            this.d.onFailed(99, "timeout");
        L4:
            com.yy.base.logger.m.d("MatchService", "matchChannel: timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QuickMatchOne4ClientRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QuickMatchOne4ClientRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            com.yy.base.logger.m.l("MatchService", "matchChannel: code=" + r5 + ",matchCid=" + r4.cid, new Object[0]);
            if (r5 != 0) goto L5;
            com.yy.hiyo.match_game.base.service.b r6 = this.d;
            String r8 = r4.cid;
            Intrinsics.checkNotNullExpressionValue(r8, "message.cid");
            r6.onSuccess(r8);
            return;
        L5:
            this.d.onFailed((int) r5, r7);
        }
    }

    static {
        b = new a(null);
    }

    public m() {
        this.a = new ArrayList();
    }

    @Override // com.yy.hiyo.match_game.base.service.a
    public void Pl(@NotNull String r8, @NotNull Map<String, String> r9, @NotNull com.yy.hiyo.match_game.base.service.b r10) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r10, "callback");
        com.yy.base.logger.m.l("MatchService", "match " + r8 + " channel with " + r9, new Object[0]);
        String r2 = r9.get("local_gender");
        if (Intrinsics.c(r2, "1") == false) goto L6;
        String r3 = "male";
    L9:
        LinkedHashMap r4 = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> r11 = r9.entrySet().iterator();
    L11:
        if (r11.hasNext() == false) goto L20;
        Map.Entry<String, String> r5 = r11.next();
        if (Intrinsics.c(r5.getKey(), "local_gender") == false) goto L15;
    L17:
        boolean r6 = false;
    L18:
        if (r6 == false) goto L11;
        r4.put(r5.getKey(), r5.getValue());
        goto L11
    L15:
        if (Intrinsics.c(r5.getKey(), "get_seat") == true) goto L17;
        r6 = true;
        goto L18
    L20:
        r.o().M(new QuickMatchOne4ClientReq.Builder().match_gid(r8).sex(r3).source_entry(Integer.valueOf(SourceEntry.SE_QUICK_JOIN.getValue())).gangup_filters(r4).build(), new b(r10));
        return;
    L6:
        if (Intrinsics.c(r2, "2") == false) goto L8;
        r3 = "female";
        goto L9
    L8:
        r3 = "";
        goto L9
    }

    @Override // com.yy.hiyo.match_game.base.service.a
    @NotNull
    public List<MatchGameItemBean> V() {
        return this.a;
    }

    @Override // com.yy.hiyo.match_game.base.service.a
    public void wn() {
        SecretCallMatchInfo r0 = ((com.yy.hiyo.channel.secretcall.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class)).a().getMatchInfo();
        com.yy.base.logger.m.l("MatchService", "jumpSecretCallPage " + r0.getStatus(), new Object[0]);
        if (r0.getStatus() != SecretCallStatus.MATCH) goto L6;
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.p.c;
        Bundle r2 = new Bundle();
        r2.putInt("inviteType", r0.getInviteType());
        r2.putString("sid", r0.getSid());
        r2.putString("matchId", r0.getMatchId());
        r2.putLong("otherUid", r0.getOtherUid());
        r2.putLong("heartBeat", r0.getHeartBeat());
        r1.setData(r2);
        com.yy.framework.core.v.r().v(r1);
        return;
    }

    @Override // com.yy.hiyo.match_game.base.service.a
    public void zL(@NotNull String r4, @NotNull com.yy.hiyo.channel.secretcall.c r5) {
        Intrinsics.checkNotNullParameter(r4, "matchId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("MatchService", "stopMatchSecretCall", new Object[0]);
        ((com.yy.hiyo.channel.secretcall.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.secretcall.a.class)).KI(r4, r5);
    }
}
