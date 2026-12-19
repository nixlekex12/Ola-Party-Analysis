package com.yy.hiyo.ktvtool.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.p0;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityConfig;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityData;
import com.yy.hiyo.ktvtool.base.bean.i;
import com.yy.hiyo.ktvtool.base.service.e;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.ktv.srv.popularity.GetKtvPopConfigsReq;
import net.ihago.ktv.srv.popularity.GetKtvPopConfigsRes;
import net.ihago.ktv.srv.popularity.GetRoomPopInfoReq;
import net.ihago.ktv.srv.popularity.GetRoomPopInfoRes;
import net.ihago.ktv.srv.popularity.GetUserCurrentPopLevelReq;
import net.ihago.ktv.srv.popularity.GetUserCurrentPopLevelRes;
import net.ihago.ktv.srv.popularity.LevelDownMsg;
import net.ihago.ktv.srv.popularity.LevelUpMsg;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import net.ihago.ktv.srv.popularity.RoomPopStageInfo;
import net.ihago.ktv.srv.popularity.SingBeginMsg;
import net.ihago.ktv.srv.popularity.SingEndMsg;
import net.ihago.ktv.srv.popularity.StageChangeMsg;
import net.ihago.ktv.srv.popularity.StageUpMsg;
import net.ihago.ktv.srv.popularity.ToneQualityConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVPopularityService implements com.yy.hiyo.ktvtool.base.service.c {

    @Nullable
    private com.yy.hiyo.ktvtool.service.a a;

    @NotNull
    private final KTVPopularityConfig b;

    @NotNull
    private final j c;

    public static final class a implements com.yy.hiyo.ktvtool.service.d {
        final /* synthetic */ KTVPopularityService a;

        a(KTVPopularityService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void a(@NotNull String r9, @NotNull LevelUpMsg r10) {
            Intrinsics.checkNotNullParameter(r9, "cid");
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            m.l("KTVPopularityService", "onHandlePopLevelUp uid=" + r10.pop_level_info.uid, new Object[0]);
            Long r0 = r10.pop_level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.pop_level_info.uid");
            if (r0.longValue() <= 0) goto L5;
            KTVPopularityData r11 = this.a.W2(r9);
            HashMap<Long, PopLevelInfo> r1 = r11.getLevelInfo();
            Long r2 = r10.pop_level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r2, "msg.pop_level_info.uid");
            PopLevelInfo r3 = r10.pop_level_info;
            Intrinsics.checkNotNullExpressionValue(r3, "msg.pop_level_info");
            r1.put(r2, r3);
            r11.setValue("kvo_popLevelInfo", r10.pop_level_info);
            i r4 = new i();
            Long r5 = r10.pop_level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r5, "msg.pop_level_info.uid");
            r4.c(r5.longValue());
            Integer r12 = r10.pop_level_info.level;
            Intrinsics.checkNotNullExpressionValue(r12, "msg.pop_level_info.level");
            r4.b(r12.intValue());
            r11.setValue("kvo_levelUp", r4);
            return;
        L5:
            m.d("KTVPopularityService", "onHandlePopLevelUp uid is 0", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void b(@NotNull String r9, @NotNull SingEndMsg r10) {
            Intrinsics.checkNotNullParameter(r9, "cid");
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            KTVPopularityData r11 = this.a.W2(r9);
            Long r0 = r10.stage_info.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.stage_info.uid");
            if (r0.longValue() <= 0) goto L5;
            RoomPopStageInfo r1 = r10.stage_info;
            Intrinsics.checkNotNullExpressionValue(r1, "msg.stage_info");
            r11.putStageInfo(r1);
            r11.setValue("kvo_roomPopStageInfo", r10.stage_info);
        L5:
            Long r2 = r10.level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r2, "msg.level_info.uid");
            if (r2.longValue() <= 0) goto L8;
            HashMap<Long, PopLevelInfo> r3 = r11.getLevelInfo();
            PopLevelInfo r4 = r10.level_info;
            r3.put(r4.uid, r4);
            r11.setValue("kvo_popLevelInfo", r10.level_info);
        L8:
            com.yy.hiyo.ktvtool.base.bean.j r5 = new com.yy.hiyo.ktvtool.base.bean.j();
            Long r6 = r10.stage_info.uid;
            Intrinsics.checkNotNullExpressionValue(r6, "msg.stage_info.uid");
            r5.d(r6.longValue());
            String r7 = r10.stage_info.song_id;
            Intrinsics.checkNotNullExpressionValue(r7, "msg.stage_info.song_id");
            r5.c(r7);
            r11.setValue("kvo_singEnd", r5);
            Long r12 = r10.stage_info.uid;
            Intrinsics.checkNotNullExpressionValue(r12, "msg.stage_info.uid");
            if (r12.longValue() > 0) goto L14;
            Long r13 = r10.level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r13, "msg.level_info.uid");
            if (r13.longValue() > 0) goto L15;
            m.d("KTVPopularityService", "onHandlePopSingEnd uid is 0", new Object[0]);
            return;
        L15:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void c(@NotNull String r7, @NotNull LevelDownMsg r8) {
            Intrinsics.checkNotNullParameter(r7, "cid");
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            Long r0 = r8.current_level.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.current_level.uid");
            if (r0.longValue() <= 0) goto L5;
            KTVPopularityData r9 = this.a.W2(r7);
            HashMap<Long, PopLevelInfo> r1 = r9.getLevelInfo();
            Long r2 = r8.current_level.uid;
            Intrinsics.checkNotNullExpressionValue(r2, "msg.current_level.uid");
            PopLevelInfo r3 = r8.current_level;
            Intrinsics.checkNotNullExpressionValue(r3, "msg.current_level");
            r1.put(r2, r3);
            HashMap<Long, PopLevelInfo> r4 = r9.getLastLevelInfo();
            Long r5 = r8.last_level.uid;
            Intrinsics.checkNotNullExpressionValue(r5, "msg.last_level.uid");
            PopLevelInfo r6 = r8.last_level;
            Intrinsics.checkNotNullExpressionValue(r6, "msg.last_level");
            r4.put(r5, r6);
            r9.setValue("kvo_popLevelInfo", r8.current_level);
            r9.setValue("kvo_levelDown", Integer.valueOf(r9.getLevelDownVersion() + 1));
            return;
        L5:
            m.d("KTVPopularityService", "onHandlePopLevelDown uid is 0", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void d(@NotNull String r6, @NotNull SingBeginMsg r7) {
            Intrinsics.checkNotNullParameter(r6, "cid");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            Long r0 = r7.user_pop_level.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.user_pop_level.uid");
            if (r0.longValue() <= 0) goto L5;
            KTVPopularityData r8 = this.a.W2(r6);
            HashMap<Long, PopLevelInfo> r1 = r8.getLevelInfo();
            PopLevelInfo r2 = r7.user_pop_level;
            r1.put(r2.uid, r2);
            r8.setValue("kvo_popLevelInfo", r7.user_pop_level);
            return;
        L5:
            m.d("KTVPopularityService", "onHandlePopSingBeginMsg uid is 0", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void e(@NotNull String r6, @NotNull StageChangeMsg r7) {
            Intrinsics.checkNotNullParameter(r6, "cid");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            Long r0 = r7.cur_pop_stage.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.cur_pop_stage.uid");
            if (r0.longValue() <= 0) goto L5;
            KTVPopularityData r8 = this.a.W2(r6);
            RoomPopStageInfo r1 = r7.cur_pop_stage;
            Intrinsics.checkNotNullExpressionValue(r1, "msg.cur_pop_stage");
            r8.putStageInfo(r1);
            r8.setValue("kvo_roomPopStageInfo", r7.cur_pop_stage);
            return;
        L5:
            m.d("KTVPopularityService", "onHandlePopStageChanged uid is 0", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.service.d
        public void f(@NotNull String r6, @NotNull StageUpMsg r7) {
            Intrinsics.checkNotNullParameter(r6, "cid");
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            Long r0 = r7.pop_stage_info.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "msg.pop_stage_info.uid");
            if (r0.longValue() <= 0) goto L5;
            KTVPopularityData r8 = this.a.W2(r6);
            RoomPopStageInfo r1 = r7.pop_stage_info;
            Intrinsics.checkNotNullExpressionValue(r1, "msg.pop_stage_info");
            r8.putStageInfo(r1);
            r8.setValue("kvo_roomPopStageInfo", r7.pop_stage_info);
            r8.setValue("kvo_stageUp", Integer.valueOf(r8.getStageUpVersion() + 1));
            return;
        L5:
            m.d("KTVPopularityService", "onHandlePopStageUp uid is 0", new Object[0]);
        }
    }

    public static final class b extends k<GetKtvPopConfigsRes> {
        final /* synthetic */ KTVPopularityService g;

        b(KTVPopularityService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetKtvPopConfigsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("KTVPopularityService", "reqKtvPopConfigs code: " + r4 + ", msg: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetKtvPopConfigsRes) r1, r2, r4);
        }

        public void x(@NotNull GetKtvPopConfigsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            KTVPopularityService.i(this.g).getPopStageConf().d(r2.pop_stage_conf);
            KTVPopularityService.i(this.g).getPopLevelAwardConfig().d(r2.pop_level_award_config);
            return;
        L5:
            m.d("KTVPopularityService", "reqKtvPopConfigs code: " + r3 + ", msg: " + r5, new Object[0]);
        }
    }

    public static final class c extends k<GetRoomPopInfoRes> {
        final /* synthetic */ KTVPopularityService g;
        final /* synthetic */ String h;

        c(KTVPopularityService r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomPopInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("KTVPopularityService", "reqRoomPopInfo code: " + r4 + ", msg: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomPopInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomPopInfoRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L10;
            KTVPopularityData r7 = this.g.W2(this.h);
            Long r9 = r5.room_pop_stage_info.uid;
            Intrinsics.checkNotNullExpressionValue(r9, "res.room_pop_stage_info.uid");
            if (r9.longValue() <= 0) goto L7;
            RoomPopStageInfo r10 = r5.room_pop_stage_info;
            Intrinsics.checkNotNullExpressionValue(r10, "res.room_pop_stage_info");
            r7.putStageInfo(r10);
            r7.setValue("kvo_roomPopStageInfo", r5.room_pop_stage_info);
        L7:
            Long r11 = r5.pop_level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r11, "res.pop_level_info.uid");
            if (r11.longValue() <= 0) goto L12;
            HashMap<Long, PopLevelInfo> r12 = r7.getLevelInfo();
            Long r0 = r5.pop_level_info.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.pop_level_info.uid");
            PopLevelInfo r13 = r5.pop_level_info;
            Intrinsics.checkNotNullExpressionValue(r13, "res.pop_level_info");
            r12.put(r0, r13);
            r7.setValue("kvo_popLevelInfo", r5.pop_level_info);
            return;
        L12:
            return;
        L10:
            m.d("KTVPopularityService", "reqKtvPopConfigs code: " + r6 + ", msg: " + r8, new Object[0]);
        }
    }

    public static final class d extends k<GetUserCurrentPopLevelRes> {
        final /* synthetic */ KTVPopularityService g;
        final /* synthetic */ String h;
        final /* synthetic */ long i;
        final /* synthetic */ e j;

        d(KTVPopularityService r1, String r2, long r3, e r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserCurrentPopLevelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("KTVPopularityService", "reqUserCurrentPopLevel code: " + r4 + ", msg: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserCurrentPopLevelRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserCurrentPopLevelRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L18;
            KTVPopularityData r5 = this.g.W2(this.h);
            PopLevelInfo.Builder r7 = new PopLevelInfo.Builder().uid(Long.valueOf(this.i)).level(r3.current_level);
            if (r5.getLevelInfo().containsKey(Long.valueOf(this.i)) == true) goto L7;
            PopLevelInfo r8 = r7.build();
            r5.getLevelInfo().put(Long.valueOf(this.i), r8);
            r5.setValue("kvo_popLevelInfo", r8);
        L15:
            Intrinsics.checkNotNullExpressionValue(r8, "levelInfo");
            KTVPopularityConfig r9 = KTVPopularityService.i(this.g);
            Integer r10 = r8.level;
            Intrinsics.checkNotNullExpressionValue(r10, "levelInfo.level");
            com.yy.hiyo.ktvtool.base.bean.d r11 = new com.yy.hiyo.ktvtool.base.bean.d(r8, r9.getPopLevelAwardConfigByLevel(r10.intValue()));
            e r12 = this.j;
            if (r12 == null) goto L20;
            r12.a(r11);
            return;
        L20:
            return;
        L7:
            PopLevelInfo r13 = r5.getLevelInfo().get(Long.valueOf(this.i));
            if (r13 == null) goto L10;
            Long r14 = r13.score;
        L11:
            if (r14 != null) goto L13;
            long r15 = 0;
        L14:
            r7.score(Long.valueOf(r15));
            r8 = r7.build();
            goto L15
        L13:
            r15 = r14.longValue();
            goto L14
        L10:
            r14 = null;
            goto L11
        L18:
            m.d("KTVPopularityService", "reqUserCurrentPopLevel code: " + r4 + ", msg: " + r6, new Object[0]);
        }
    }

    public KTVPopularityService() {
        this.b = new KTVPopularityConfig();
        this.c = kotlin.k.b(KTVPopularityService$mData$2.INSTANCE);
    }

    public static final /* synthetic */ KTVPopularityConfig i(KTVPopularityService r0) {
        return r0.b;
    }

    private final LinkedHashMap<String, KTVPopularityData> j() {
        return (LinkedHashMap) this.c.getValue();
    }

    private final String k(String r5, int r6) {
        if (h.U(r5, "?", false, 2, null) == false) goto L6;
        return r5;
    L6:
        return r5 + x1.s(r6);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void Q0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (this.a == null) goto L6;
        r.o().S(this.a);
        this.a = null;
    L6:
        if (j().containsKey(r3) == false) goto L11;
        KTVPopularityData r4 = j().remove(r3);
        if (r4 == null) goto L12;
        r4.clear();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    @NotNull
    public KTVPopularityData W2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (j().containsKey(r3) == true) goto L5;
        j().put(r3, new KTVPopularityData());
    L5:
        KTVPopularityData r4 = j().get(r3);
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    @Nullable
    public com.yy.hiyo.ktvtool.base.bean.d a(@NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        KTVPopularityData r5 = W2(r3);
        if (r5.getLevelInfo().containsKey(Long.valueOf(r4)) == false) goto L8;
        PopLevelInfo r6 = r5.getLevelInfo().get(Long.valueOf(r4));
        if (r6 == null) goto L10;
        KTVPopularityConfig r7 = this.b;
        Integer r0 = r6.level;
        Intrinsics.checkNotNullExpressionValue(r0, "it.level");
        return new com.yy.hiyo.ktvtool.base.bean.d(r6, r7.getPopLevelAwardConfigByLevel(r0.intValue()));
    L10:
        return null;
    L8:
        return null;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    @NotNull
    public List<p0> b(int r7) {
        ArrayList r0 = new ArrayList();
        PopLevelAwardConfig r8 = this.b.getPopLevelAwardConfigByLevel(r7);
        if (r8 == null) goto L7;
        int r1 = w0.d(80.0f);
        String r3 = r8.icon_text;
        Intrinsics.checkNotNullExpressionValue(r3, "config.icon_text");
        String r4 = r8.icon_url;
        Intrinsics.checkNotNullExpressionValue(r4, "config.icon_url");
        r0.add(new p0(r3, k(r4, r1)));
        String r5 = r8.record_text;
        Intrinsics.checkNotNullExpressionValue(r5, "config.record_text");
        String r6 = r8.record_url;
        Intrinsics.checkNotNullExpressionValue(r6, "config.record_url");
        r0.add(new p0(r5, k(r6, r1)));
        ToneQualityConf r9 = this.b.getTopToneQualityConf(r8);
        if (r9 == null) goto L7;
        String r10 = r9.text;
        Intrinsics.checkNotNullExpressionValue(r10, "it.text");
        String r11 = r9.url;
        Intrinsics.checkNotNullExpressionValue(r11, "it.url");
        r0.add(new p0(r10, k(r11, r1)));
    L7:
        return r0;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void c(@NotNull String r10, long r11, @Nullable e r13) {
        Intrinsics.checkNotNullParameter(r10, "cid");
        GetUserCurrentPopLevelReq r0 = new GetUserCurrentPopLevelReq.Builder().uid(Long.valueOf(r11)).build();
        r.o().N(r10, r0, new d(this, r10, r11, r13));
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        GetRoomPopInfoReq r0 = new GetRoomPopInfoReq.Builder().build();
        r.o().N(r4, r0, new c(this, r4));
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (this.b.isNotEmpty() == true) goto L5;
        g(r2);
    L5:
        d(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    @Nullable
    public com.yy.hiyo.ktvtool.base.bean.e f(@NotNull String r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r5, "songId");
        KTVPopularityData r4 = W2(r2);
        String r6 = r4.getStageInfoKey(r3, r5);
        if (r4.getStageInfo().containsKey(r6) == false) goto L8;
        RoomPopStageInfo r7 = r4.getStageInfo().get(r6);
        if (r7 == null) goto L10;
        KTVPopularityConfig r8 = this.b;
        Integer r9 = r7.stage_level;
        Intrinsics.checkNotNullExpressionValue(r9, "it.stage_level");
        return new com.yy.hiyo.ktvtool.base.bean.e(r7, r8.getPopStageConfByLevel(r9.intValue()));
    L10:
        return null;
    L8:
        return null;
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (this.b.isNotEmpty() == false) goto L5;
        m.l("KTVPopularityService", "reqKtvPopConfigs is not empty", new Object[0]);
    L5:
        GetKtvPopConfigsReq r0 = new GetKtvPopConfigsReq.Builder().build();
        r.o().N(r4, r0, new b(this));
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    @Nullable
    public PopLevelAwardConfig h(int r2) {
        return this.b.getPopLevelAwardConfigByLevel(r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.service.c
    public void m() {
        if (this.a != null) goto L6;
        this.a = new com.yy.hiyo.ktvtool.service.a(new a(this));
        r.o().B(this.a);
        return;
    }
}
