package com.yy.hiyo.channel.base.bean;

import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.theme3d.GetRoomLvInfoReq;
import net.ihago.money.api.theme3d.GetRoomLvInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class Party3dData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_party_3d_action_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<ActionItemData> actionList;

    @NotNull
    private String afterLocalGameVer;

    @NotNull
    private String beforeGid;

    @NotNull
    private String beforeLocalGameVer;

    @NotNull
    private final List<Function0<Unit>> fList;
    private boolean hadShowRecommendDialog;

    @KvoFieldAnnotation(name = "kvo_party_3d_in_game")
    private boolean isInGame;
    private long lastTimeRefreshLevel;

    @KvoFieldAnnotation(name = "kvo_party_3d_leave_game_code")
    private int leaveGameCode;

    @KvoFieldAnnotation(name = "kvo_party_3d_room_level")
    @NotNull
    private e1 levelInfo;

    @KvoFieldAnnotation(name = "kvo_party_3d_in_game_completed")
    private boolean loadGameCompleted;

    @KvoFieldAnnotation(name = "kvo_party_3d_is_playing")
    private boolean mIsPlayGame;

    @KvoFieldAnnotation(name = "openVirtual")
    private boolean openVirtual;

    @KvoFieldAnnotation(name = "kvo_party_3d_random_action_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<ActionItemData> randomActionList;

    @Nullable
    private String runningSessionId;
    private boolean showSceneUpGrade;

    @NotNull
    private SwitchType switchType;

    public static final enum SwitchType extends Enum<SwitchType> {
        private static final /* synthetic */ SwitchType[] $VALUES = null;
        public static final SwitchType AUTO = null;
        public static final SwitchType MANUAL = null;
        public static final SwitchType NONE = null;

        private static final /* synthetic */ SwitchType[] $values() {
            return new SwitchType[]{NONE, MANUAL, AUTO};
        }

        static {
            NONE = new SwitchType("NONE", 0);
            MANUAL = new SwitchType("MANUAL", 1);
            AUTO = new SwitchType("AUTO", 2);
            $VALUES = $values();
        }

        private SwitchType(String r1, int r2) {
            super(r1, r2);
        }

        public static SwitchType valueOf(String r1) {
            return (SwitchType) Enum.valueOf(SwitchType.class, r1);
        }

        public static SwitchType[] values() {
            return (SwitchType[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRoomLvInfoRes> {
        final /* synthetic */ Party3dData g;

        b(Party3dData r1) {
            this.g = r1;
            super("Party3dData");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomLvInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("Party3dData", "refresh onError code: " + r4 + ", reason: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomLvInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomLvInfoRes r8, long r9, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            super.w(r8, r9, r11);
            Party3dData.access$setLastTimeRefreshLevel$p(this.g, SystemClock.elapsedRealtime());
            com.yy.base.logger.m.l("Party3dData", "refresh onResponse code: " + r9 + ", msg: " + r11 + ", res: " + com.yy.base.utils.json.a.o(r8), new Object[0]);
            if (com.yy.hiyo.proto.r.u(r9) == false) goto L6;
            Party3dData r10 = this.g;
            Integer r12 = r8.cur.meta.lv;
            Intrinsics.checkNotNullExpressionValue(r12, "message.cur.meta.lv");
            int r1 = r12.intValue();
            Long r13 = r8.total_score;
            Intrinsics.checkNotNullExpressionValue(r13, "message.total_score");
            long r2 = r13.longValue();
            Long r14 = r8.score_target;
            Intrinsics.checkNotNullExpressionValue(r14, "message.score_target");
            long r4 = r14.longValue();
            Boolean r15 = r8.is_full_finish;
            Intrinsics.checkNotNullExpressionValue(r15, "message.is_full_finish");
            r10.setLevelInfo(new e1(r1, r2, r4, r15.booleanValue()));
            return;
        }
    }

    static {
        Companion = new a(null);
    }

    public Party3dData() {
        this.actionList = new com.yy.base.event.kvo.list.a(this, "kvo_party_3d_action_list");
        this.randomActionList = new com.yy.base.event.kvo.list.a(this, "kvo_party_3d_random_action_list");
        this.levelInfo = new e1(0, 0, 0, false, 15, null);
        this.beforeGid = "";
        this.switchType = SwitchType.NONE;
        this.fList = new ArrayList();
        this.beforeLocalGameVer = "";
        this.afterLocalGameVer = "";
    }

    public static final /* synthetic */ void access$setLastTimeRefreshLevel$p(Party3dData r0, long r1) {
        r0.lastTimeRefreshLevel = r1;
    }

    public static /* synthetic */ void refreshLevelInfo$default(Party3dData r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.refreshLevelInfo(r1, r2);
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<ActionItemData> getActionList() {
        return this.actionList;
    }

    @NotNull
    public final String getAfterLocalGameVer() {
        return this.afterLocalGameVer;
    }

    @NotNull
    public final String getBeforeGid() {
        return this.beforeGid;
    }

    @NotNull
    public final String getBeforeLocalGameVer() {
        return this.beforeLocalGameVer;
    }

    @NotNull
    public final List<Function0<Unit>> getFList() {
        return this.fList;
    }

    public final boolean getHadShowRecommendDialog() {
        return this.hadShowRecommendDialog;
    }

    public final int getLeaveGameCode() {
        return this.leaveGameCode;
    }

    @NotNull
    public final e1 getLevelInfo() {
        return this.levelInfo;
    }

    public final boolean getLoadGameCompleted() {
        return this.loadGameCompleted;
    }

    public final boolean getMIsPlayGame() {
        return this.mIsPlayGame;
    }

    public final boolean getOpenVirtual() {
        return this.openVirtual;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<ActionItemData> getRandomActionList() {
        return this.randomActionList;
    }

    @Nullable
    public final String getRunningSessionId() {
        return this.runningSessionId;
    }

    public final boolean getShowSceneUpGrade() {
        return this.showSceneUpGrade;
    }

    @NotNull
    public final SwitchType getSwitchType() {
        return this.switchType;
    }

    public final boolean isInGame() {
        return this.isInGame;
    }

    public final void refreshLevelInfo(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        if (r6 == false) goto L5;
    L7:
        GetRoomLvInfoReq.Builder r7 = new GetRoomLvInfoReq.Builder().cid(r5);
        ChannelDetailInfo r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r5).x().a1();
        if (r8 == null) goto L12;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L12;
        Long r10 = Long.valueOf(r9.ownerUid);
    L13:
        GetRoomLvInfoReq r11 = r7.fix_uid(r10).build();
        com.yy.hiyo.proto.r.o().M(r11, new b(this));
        return;
    L12:
        r10 = null;
        goto L13
    L5:
        if ((SystemClock.elapsedRealtime() - this.lastTimeRefreshLevel) >= 10000) goto L7;
    }

    public final void setActionList(@NotNull com.yy.base.event.kvo.list.a<ActionItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.actionList = r2;
    }

    public final void setAfterLocalGameVer(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.afterLocalGameVer = r2;
    }

    public final void setBeforeGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.beforeGid = r2;
    }

    public final void setBeforeLocalGameVer(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.beforeLocalGameVer = r2;
    }

    public final void setHadShowRecommendDialog(boolean r1) {
        this.hadShowRecommendDialog = r1;
    }

    public final void setInGame(boolean r2) {
        setValue("kvo_party_3d_in_game", Boolean.valueOf(r2));
    }

    public final void setLeaveGameCode(int r2) {
        setValue("kvo_party_3d_leave_game_code", Integer.valueOf(r2));
    }

    public final void setLevelInfo(@NotNull e1 r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_party_3d_room_level", r2);
    }

    public final void setLoadGameCompleted(boolean r2) {
        setValue("kvo_party_3d_in_game_completed", Boolean.valueOf(r2));
    }

    public final void setMIsPlayGame(boolean r2) {
        setValue("kvo_party_3d_is_playing", Boolean.valueOf(r2));
    }

    public final void setOpenVirtual(boolean r2) {
        setValue("openVirtual", Boolean.valueOf(r2));
    }

    public final void setRandomActionList(@NotNull com.yy.base.event.kvo.list.a<ActionItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.randomActionList = r2;
    }

    public final void setRunningSessionId(@Nullable String r1) {
        this.runningSessionId = r1;
    }

    public final void setShowSceneUpGrade(boolean r1) {
        this.showSceneUpGrade = r1;
    }

    public final void setSwitchType(@NotNull SwitchType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.switchType = r2;
    }
}
