package com.yy.hiyo.channel.plugins.innerpk.services.data;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.pk.base.audio.bean.d;
import com.yy.hiyo.pk.base.audio.bean.f;
import com.yy.hiyo.pk.base.audio.bean.g;
import com.yy.hiyo.pk.base.audio.bean.h;
import com.yy.hiyo.pk.base.audio.bean.i;
import com.yy.hiyo.pk.base.audio.bean.j;
import com.yy.hiyo.pk.base.audio.bean.k;
import com.yy.hiyo.pk.base.audio.bean.l;
import com.yy.hiyo.pk.base.audio.bean.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.ContriShortNotify;
import net.ihago.channel.srv.innerpk.GiftInfo;
import net.ihago.channel.srv.innerpk.PunishNotify;
import net.ihago.channel.srv.innerpk.RankItem;
import net.ihago.channel.srv.innerpk.ReadyNotify;
import net.ihago.channel.srv.innerpk.ResultNotify;
import net.ihago.channel.srv.innerpk.ScoreNotify;
import net.ihago.channel.srv.innerpk.Seat;
import net.ihago.channel.srv.innerpk.SeatScore;
import net.ihago.channel.srv.innerpk.StartNotify;
import net.ihago.channel.srv.innerpk.StateAdjustNotify;
import net.ihago.channel.srv.innerpk.Status;
import net.ihago.channel.srv.innerpk.Team;
import net.ihago.channel.srv.innerpk.TeamFlag;
import net.ihago.channel.srv.innerpk.Teams;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioInnerPkDataImpl extends e implements com.yy.hiyo.pk.base.audio.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String cid;

    @Nullable
    private List<UserInfo> lastOtherJoinUsersCache;
    private long lastOtherUpdateJoinData;

    @Nullable
    private Runnable lastOtherUpdateJoinRunnable;

    @Nullable
    private List<UserInfo> lastOwnerJoinUsersCache;
    private long lastOwnerUpdateJoinData;

    @Nullable
    private Runnable lastOwnerUpdateJoinRunnable;
    private long leftSeconds;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> otherContributionUsers;

    @NotNull
    private List<UserInfo> otherLastJoinUsers;

    @Nullable
    private i otherPkScore;

    @NotNull
    private final List<j> otherSeats;

    @Nullable
    private m otherTeam;

    @NotNull
    private final List<com.yy.hiyo.pk.base.audio.bean.a> ownContributionUsers;
    private boolean ownIsJoin;

    @NotNull
    private List<UserInfo> ownLastJoinUsers;

    @Nullable
    private i ownPkScore;

    @NotNull
    private final List<j> ownSeats;

    @Nullable
    private m ownTeam;

    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.b pkAgainState;
    private long pkFinishTime;

    @KvoFieldAnnotation(name = "kvo_pkGiftAction")
    @Nullable
    private com.yy.hiyo.pk.base.audio.bean.c pkGiftAction;

    @KvoFieldAnnotation(name = "kvo_pkJoinScoreData")
    @Nullable
    private d pkGiftScore;

    @KvoFieldAnnotation(name = "kvo_pkHeartBean")
    @Nullable
    private f pkHeartBean;

    @NotNull
    private String pkId;

    @Nullable
    private h pkPunishment;

    @Nullable
    private String pkResultCid;
    private int pkResultTeam;
    private long pkResultWinNumber;

    @Nullable
    private k pkSeatAlert;

    @KvoFieldAnnotation(name = "kvo_pkSeatsData")
    private int pkSeatsData;
    private int pkState;
    private long stateLeftSeconds;

    @KvoFieldAnnotation(name = "kvo_pkContribution")
    private int updateContributionIndex;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AudioInnerPkDataImpl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.cid = r2;
        this.pkId = "";
        this.pkResultTeam = TeamFlag.TF_NONE.getValue();
        this.ownContributionUsers = new ArrayList();
        this.otherContributionUsers = new ArrayList();
        this.ownSeats = new ArrayList();
        this.otherSeats = new ArrayList();
        this.otherLastJoinUsers = new ArrayList();
        this.ownLastJoinUsers = new ArrayList();
    }

    private final void addDelayOtherLastJoinUser() {
        this.lastOtherUpdateJoinData = System.currentTimeMillis();
        if (this.lastOtherJoinUsersCache == null) goto L8;
        getOtherLastJoinUsers().clear();
        List<UserInfo> r0 = getOtherLastJoinUsers();
        Collection<? extends UserInfo> r3 = this.lastOtherJoinUsersCache;
        Intrinsics.e(r3);
        r0.addAll(r3);
        UserInfo r4 = (UserInfo) r.v0(getOtherLastJoinUsers());
        if (r4 == null) goto L7;
        d r1 = new d(r4, 1, false, true, 4, null);
        r1.f(false);
        Unit r5 = Unit.a;
        setValue("kvo_pkJoinScoreData", r1);
    L7:
        this.lastOtherJoinUsersCache = null;
    L8:
        this.lastOtherUpdateJoinRunnable = null;
        notifySeatsData$default(this, false, 1, null);
    }

    private final void addDelayOwnerLastJoinUser() {
        this.lastOwnerUpdateJoinData = System.currentTimeMillis();
        if (this.lastOwnerJoinUsersCache == null) goto L8;
        getOwnLastJoinUsers().clear();
        List<UserInfo> r0 = getOwnLastJoinUsers();
        Collection<? extends UserInfo> r3 = this.lastOwnerJoinUsersCache;
        Intrinsics.e(r3);
        r0.addAll(r3);
        UserInfo r4 = (UserInfo) r.v0(getOwnLastJoinUsers());
        if (r4 == null) goto L7;
        d r1 = new d(r4, 1, false, true, 4, null);
        r1.f(true);
        Unit r5 = Unit.a;
        setValue("kvo_pkJoinScoreData", r1);
    L7:
        this.lastOwnerJoinUsersCache = null;
    L8:
        this.lastOwnerUpdateJoinRunnable = null;
        notifySeatsData$default(this, false, 1, null);
    }

    private final void addLastJoinUser(List<UserInfo> r17, List<UserInfo> r18, boolean r19, boolean r20) {
        boolean r3 = false;
        if (r20 == false) goto L8;
        if (this.lastOwnerUpdateJoinRunnable != null) goto L9;
    L10:
        if (r20 == false) goto L12;
        long r5 = this.lastOwnerUpdateJoinData;
    L13:
        long r7 = System.currentTimeMillis();
        UserInfo r9 = (UserInfo) r.v0(r17);
        if (r9 == null) goto L23;
        Long r10 = r9.uid;
        long r12 = com.yy.appbase.account.b.n();
        if (r10 == null) goto L23;
        if (r10.longValue() != r12) goto L23;
        if (Math.abs(r7 - r5) >= 5000) goto L23;
        r3 = true;
    L23:
        if (r3 == true) goto L31;
        long r6 = System.currentTimeMillis();
        if (r20 == false) goto L27;
        this.lastOwnerUpdateJoinData = r6;
    L28:
        r17.clear();
        r17.addAll(r18);
        UserInfo r8 = (UserInfo) r.v0(r17);
        if (r8 == null) goto L47;
        d r1 = new d(r8, 1, !r19, true);
        r1.f(r20);
        Unit r2 = Unit.a;
        setValue("kvo_pkJoinScoreData", r1);
        return;
    L47:
        return;
    L27:
        this.lastOtherUpdateJoinData = r6;
        goto L28
    L31:
        ArrayList r4 = null;
        if (r20 == false) goto L40;
        if ((!r18.isEmpty()) == false) goto L36;
        r4 = new ArrayList(r18);
    L36:
        this.lastOwnerJoinUsersCache = r4;
        if (this.lastOwnerUpdateJoinRunnable != null) goto L49;
        Runnable r11 = new com.yy.hiyo.channel.plugins.innerpk.services.data.a(this);
        this.lastOwnerUpdateJoinRunnable = r11;
    L45:
        u.X(r11, 5000);
        return;
    L49:
        return;
    L40:
        if ((!r18.isEmpty()) == false) goto L42;
        r4 = new ArrayList(r18);
    L42:
        this.lastOtherJoinUsersCache = r4;
        if (this.lastOtherUpdateJoinRunnable != null) goto L50;
        r11 = new b(this);
        this.lastOtherUpdateJoinRunnable = r11;
        goto L45
    L50:
        return;
    L12:
        r5 = this.lastOtherUpdateJoinData;
    L9:
        r3 = true;
        goto L10
    L8:
        if (this.lastOtherUpdateJoinRunnable == null) goto L10;
        goto L9
    }

    static /* synthetic */ void addLastJoinUser$default(AudioInnerPkDataImpl r0, List r1, List r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = true;
    L5:
        r0.addLastJoinUser(r1, r2, r3, r4);
    }

    private static final void addLastJoinUser$lambda$4(AudioInnerPkDataImpl r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.addDelayOwnerLastJoinUser();
    }

    private static final void addLastJoinUser$lambda$5(AudioInnerPkDataImpl r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.addDelayOtherLastJoinUser();
    }

    public static /* synthetic */ void b(AudioInnerPkDataImpl r0) {
        addLastJoinUser$lambda$5(r0);
    }

    public static /* synthetic */ void c(AudioInnerPkDataImpl r0) {
        addLastJoinUser$lambda$4(r0);
    }

    private final void clearData() {
        com.yy.base.logger.m.l("FTA_InnerPk_Data", "clearData", new Object[0]);
        setPkId("");
        setPkState(0);
        setStateLeftSeconds(0);
        setLeftSeconds(0);
        setOwnTeam(null);
        setOtherTeam(null);
        setOwnPkScore(null);
        setOtherPkScore(null);
        getOwnContributionUsers().clear();
        getOtherContributionUsers().clear();
        Runnable r5 = this.lastOwnerUpdateJoinRunnable;
        if (r5 == null) goto L5;
        u.Z(r5);
    L5:
        this.lastOwnerUpdateJoinRunnable = null;
        Runnable r6 = this.lastOtherUpdateJoinRunnable;
        if (r6 == null) goto L8;
        u.Z(r6);
    L8:
        this.lastOtherUpdateJoinRunnable = null;
        setOwnIsJoin(false);
        getOwnLastJoinUsers().clear();
        getOtherLastJoinUsers().clear();
        this.lastOwnerUpdateJoinData = 0;
        this.lastOtherUpdateJoinData = 0;
        this.lastOwnerJoinUsersCache = null;
        this.lastOtherJoinUsersCache = null;
        this.pkResultTeam = TeamFlag.TF_NONE.getValue();
        setValue("kvo_pkGiftAction", null);
        setValue("kvo_pkContribution", 0);
        setValue("kvo_pkJoinScoreData", null);
        setValue("kvo_pkSeatsData", 0);
    }

    @Deprecated
    public static /* synthetic */ void getPkAgainState$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getPkResultCid$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getPkResultWinNumber$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getPkSeatAlert$annotations() {
    }

    private final j getSeatByUid(List<j> r5, long r6) {
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        j r0 = (j) r7.next();
        Long r1 = r0.d().uid;
        if (r1 == null) goto L4;
        if (r1.longValue() != r6) goto L4;
        return r0;
    L11:
        return null;
    }

    private final boolean isErrorPkState(int r1, int r2, int r3) {
        if (r2 != r3) goto L5;
        if (r2 >= r1) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean isSeatChanged(List<j> r6, List<j> r7, List<j> r8, List<j> r9) {
        if (r6.size() == r7.size()) goto L5;
    L28:
        return true;
    L5:
        if (r8.size() != r9.size()) goto L28;
        Iterator<T> r10 = r7.iterator();
        int r1 = 0;
    L9:
        if (r10.hasNext() == false) goto L17;
        Object r3 = r10.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L14;
        r.v();
    L14:
        if (Intrinsics.c(r6.get(r1).d().uid, ((j) r3).d().uid) == false) goto L15;
        r1 = r4;
        goto L9
    L15:
        return true;
    L17:
        Iterator<T> r11 = r9.iterator();
        int r12 = 0;
    L19:
        if (r11.hasNext() == false) goto L27;
        Object r13 = r11.next();
        int r2 = r12 + 1;
        if (r12 >= 0) goto L24;
        r.v();
    L24:
        if (Intrinsics.c(r8.get(r12).d().uid, ((j) r13).d().uid) == false) goto L25;
        r12 = r2;
        goto L19
    L25:
        return true;
    L27:
        return false;
    }

    private final void notifyContributionIndex() {
        setValue("kvo_pkContribution", Integer.valueOf(this.updateContributionIndex + 1));
    }

    private final void notifySeatsData(boolean r2) {
        if (r2 == false) goto L5;
        int r3 = this.pkSeatsData + 2;
    L6:
        setValue("kvo_pkSeatsData", Integer.valueOf(r3));
        return;
    L5:
        r3 = this.pkSeatsData + 1;
        goto L6
    }

    static /* synthetic */ void notifySeatsData$default(AudioInnerPkDataImpl r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.notifySeatsData(r1);
    }

    private final void updateSeatFromServer(List<Seat> r3, List<j> r4) {
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Seat r0 = (Seat) r5.next();
        r4.add(j.g.a(r0));
        goto L4
    }

    public long getLeftSeconds() {
        return this.leftSeconds;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<com.yy.hiyo.pk.base.audio.bean.a> getOtherContributionUsers() {
        return this.otherContributionUsers;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<UserInfo> getOtherLastJoinUsers() {
        return this.otherLastJoinUsers;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public i getOtherPkScore() {
        return this.otherPkScore;
    }

    @NotNull
    public final List<j> getOtherSeats() {
        return this.otherSeats;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public m getOtherTeam() {
        return this.otherTeam;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<com.yy.hiyo.pk.base.audio.bean.a> getOwnContributionUsers() {
        return this.ownContributionUsers;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public boolean getOwnIsJoin() {
        return this.ownIsJoin;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public List<UserInfo> getOwnLastJoinUsers() {
        return this.ownLastJoinUsers;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public i getOwnPkScore() {
        return this.ownPkScore;
    }

    @NotNull
    public final List<j> getOwnSeats() {
        return this.ownSeats;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public m getOwnTeam() {
        return this.ownTeam;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public com.yy.hiyo.pk.base.audio.bean.b getPkAgainState() {
        return this.pkAgainState;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getPkFinishTime() {
        return this.pkFinishTime;
    }

    @Nullable
    public final com.yy.hiyo.pk.base.audio.bean.c getPkGiftAction() {
        return this.pkGiftAction;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public d getPkGiftScore() {
        return this.pkGiftScore;
    }

    @Nullable
    public final f getPkHeartBean() {
        return this.pkHeartBean;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @NotNull
    public String getPkId() {
        return this.pkId;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public h getPkPunishment() {
        return this.pkPunishment;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public String getPkResultCid() {
        return this.pkResultCid;
    }

    public final int getPkResultTeam() {
        return this.pkResultTeam;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getPkResultWinNumber() {
        return this.pkResultWinNumber;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    @Nullable
    public k getPkSeatAlert() {
        return this.pkSeatAlert;
    }

    public final int getPkSeatsData() {
        return this.pkSeatsData;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public int getPkState() {
        return this.pkState;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public long getStateLeftSeconds() {
        return this.stateLeftSeconds;
    }

    public final int getUpdateContributionIndex() {
        return this.updateContributionIndex;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public boolean isLegalPkState(int r6, int r7, boolean r8) {
        if (r8 == true) goto L6;
        return true;
    L6:
        if (isErrorPkState(r6, r7, 100) == false) goto L10;
        com.yy.base.logger.m.l("FTA_InnerPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L10:
        if (isErrorPkState(r6, r7, 300) == false) goto L14;
        com.yy.base.logger.m.l("FTA_InnerPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L14:
        if (isErrorPkState(r6, r7, 301) == false) goto L18;
        com.yy.base.logger.m.l("FTA_InnerPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L18:
        if (r6 == 500) goto L24;
        if (r6 == 0) goto L24;
        if (isErrorPkState(r6, r7, 99) == false) goto L24;
        com.yy.base.logger.m.l("FTA_InnerPk_Data", "isLegalPkState: false, oldState:" + r6 + ",newState:" + r7, new Object[0]);
        return false;
    L24:
        return true;
    }

    public void setLeftSeconds(long r1) {
        this.leftSeconds = r1;
    }

    public void setOtherLastJoinUsers(@NotNull List<UserInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.otherLastJoinUsers = r2;
    }

    public void setOtherPkScore(@Nullable i r1) {
        this.otherPkScore = r1;
    }

    public void setOtherTeam(@Nullable m r1) {
        this.otherTeam = r1;
    }

    public void setOwnIsJoin(boolean r1) {
        this.ownIsJoin = r1;
    }

    public void setOwnLastJoinUsers(@NotNull List<UserInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownLastJoinUsers = r2;
    }

    public void setOwnPkScore(@Nullable i r1) {
        this.ownPkScore = r1;
    }

    public void setOwnTeam(@Nullable m r1) {
        this.ownTeam = r1;
    }

    @Override // com.yy.hiyo.pk.base.audio.a
    public void setPkAgainState(@Nullable com.yy.hiyo.pk.base.audio.bean.b r1) {
        this.pkAgainState = r1;
    }

    public void setPkFinishTime(long r1) {
        this.pkFinishTime = r1;
    }

    public final void setPkGiftAction(@Nullable com.yy.hiyo.pk.base.audio.bean.c r1) {
        this.pkGiftAction = r1;
    }

    public void setPkGiftScore(@Nullable d r1) {
        this.pkGiftScore = r1;
    }

    public final void setPkHeartBean(@Nullable f r1) {
        this.pkHeartBean = r1;
    }

    public void setPkId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pkId = r2;
    }

    public void setPkPunishment(@Nullable h r1) {
        this.pkPunishment = r1;
    }

    public void setPkResultCid(@Nullable String r1) {
        this.pkResultCid = r1;
    }

    public final void setPkResultTeam(int r1) {
        this.pkResultTeam = r1;
    }

    public void setPkResultWinNumber(long r1) {
        this.pkResultWinNumber = r1;
    }

    public void setPkSeatAlert(@Nullable k r1) {
        this.pkSeatAlert = r1;
    }

    public final void setPkSeatsData(int r1) {
        this.pkSeatsData = r1;
    }

    public void setPkState(int r1) {
        this.pkState = r1;
    }

    public void setStateLeftSeconds(long r1) {
        this.stateLeftSeconds = r1;
    }

    public final void setUpdateContributionIndex(int r1) {
        this.updateContributionIndex = r1;
    }

    public final void transform(@NotNull PunishNotify r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        if (isLegalPkState(getPkState(), 301, true) == true) goto L5;
        return;
    L5:
        Long r0 = r5.seconds;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.seconds");
        setStateLeftSeconds(r0.longValue());
        String r6 = r5.punish_text;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.punish_text");
        setPkPunishment(new h("", r6));
        setPkState(301);
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
    }

    public final void transform(@NotNull ReadyNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        boolean r0 = p1.m(getPkId(), r4.pk_id);
        if (isLegalPkState(getPkState(), 99, r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        clearData();
    L7:
        String r1 = r4.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.pk_id");
        setPkId(r1);
        Long r2 = r4.seconds;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.seconds");
        setStateLeftSeconds(r2.longValue());
        Teams r5 = r4.teams;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.teams");
        transform(r5);
        setPkState(99);
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
    }

    public final void transform(@NotNull ResultNotify r8) {
        Intrinsics.checkNotNullParameter(r8, "notify");
        if (isLegalPkState(getPkState(), 300, true) == true) goto L5;
        return;
    L5:
        Long r0 = r8.seconds;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.seconds");
        setStateLeftSeconds(r0.longValue());
        Integer r1 = r8.win_team;
        int r2 = TeamFlag.TF_LEFT.getValue();
        if (r1 != null) goto L9;
    L14:
        getOwnContributionUsers().clear();
        List<RankItem> r3 = r8.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.contri_ranks");
        Iterator<T> r4 = r3.iterator();
    L16:
        if (r4.hasNext() == false) goto L18;
        RankItem r5 = (RankItem) r4.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r6 = getOwnContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r7 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r6.add(r7.a(r5, TeamTheme.TEAM_THEME_ICE.getValue()));
    L18:
        setPkState(300);
        Integer r9 = r8.win_team;
        Intrinsics.checkNotNullExpressionValue(r9, "notify.win_team");
        this.pkResultTeam = r9.intValue();
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
        return;
    L9:
        if (r1.intValue() != r2) goto L14;
        getOtherContributionUsers().clear();
        List<RankItem> r10 = r8.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.contri_ranks");
        Iterator<T> r11 = r10.iterator();
    L12:
        if (r11.hasNext() == false) goto L18;
        RankItem r12 = (RankItem) r11.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r13 = getOtherContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r14 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        r13.add(r14.a(r12, TeamTheme.TEAM_THEME_FIRE.getValue()));
        goto L12
    }

    public final void transform(@NotNull StartNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        boolean r0 = p1.m(getPkId(), r4.pk_id);
        if (isLegalPkState(getPkState(), 100, r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        clearData();
    L7:
        String r1 = r4.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.pk_id");
        setPkId(r1);
        Long r2 = r4.seconds;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.seconds");
        setStateLeftSeconds(r2.longValue());
        Teams r5 = r4.teams;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.teams");
        transform(r5);
        setPkState(100);
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
    }

    public final void transform(@NotNull Status r25) {
        Intrinsics.checkNotNullParameter(r25, "status");
        boolean r0 = p1.m(getPkId(), r25.pk_id);
        l r1 = l.a;
        Integer r2 = r25.state;
        Intrinsics.checkNotNullExpressionValue(r2, "status.state");
        int r3 = r1.a(r2.intValue());
        if (isLegalPkState(getPkState(), r3, r0) == true) goto L5;
        return;
    L5:
        if (r0 == true) goto L7;
        clearData();
    L7:
        String r4 = r25.pk_id;
        Intrinsics.checkNotNullExpressionValue(r4, "status.pk_id");
        setPkId(r4);
        setPkState(r3);
        Long r5 = r25.left_seconds;
        Intrinsics.checkNotNullExpressionValue(r5, "status.left_seconds");
        setStateLeftSeconds(r5.longValue());
        Long r6 = r25.left_seconds;
        Intrinsics.checkNotNullExpressionValue(r6, "status.left_seconds");
        setLeftSeconds(r6.longValue());
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
        String r7 = r25.punish_text;
        Intrinsics.checkNotNullExpressionValue(r7, "status.punish_text");
        setPkPunishment(new h("", r7));
        Integer r8 = r25.win_team;
        Intrinsics.checkNotNullExpressionValue(r8, "status.win_team");
        this.pkResultTeam = r8.intValue();
        m.a r9 = m.f;
        Team r10 = r25.teams.left;
        Intrinsics.checkNotNullExpressionValue(r10, "status.teams.left");
        String r11 = this.cid;
        int r12 = TeamFlag.TF_LEFT.getValue();
        TeamTheme r13 = TeamTheme.TEAM_THEME_ICE;
        setOwnTeam(r9.a(r10, r11, r12, r13.getValue()));
        Team r14 = r25.teams.right;
        Intrinsics.checkNotNullExpressionValue(r14, "status.teams.right");
        String r15 = this.cid;
        int r16 = TeamFlag.TF_RIGHT.getValue();
        TeamTheme r17 = TeamTheme.TEAM_THEME_FIRE;
        setOtherTeam(r9.a(r14, r15, r16, r17.getValue()));
        com.yy.hiyo.pk.base.audio.bean.c.a r18 = com.yy.hiyo.pk.base.audio.bean.c.i;
        List<g> r19 = r18.a(r25.teams.left.prop_actions);
        List<g> r110 = r18.a(r25.teams.right.prop_actions);
        Long r20 = r25.teams.left.score;
        Intrinsics.checkNotNullExpressionValue(r20, "status.teams.left.score");
        long r111 = r20.longValue();
        Long r21 = r25.teams.right.score;
        Intrinsics.checkNotNullExpressionValue(r21, "status.teams.right.score");
        setValue("kvo_pkGiftAction", new com.yy.hiyo.pk.base.audio.bean.c(r19, r110, r111, r21.longValue(), null, null, null, null, 240, null));
        Long r22 = r25.pk_finish_timestamp;
        Intrinsics.checkNotNullExpressionValue(r22, "status.pk_finish_timestamp");
        setPkFinishTime(r22.longValue());
        ArrayList r112 = new ArrayList(this.ownSeats);
        this.ownSeats.clear();
        List<Seat> r23 = r25.teams.left.users;
        Intrinsics.checkNotNullExpressionValue(r23, "status.teams.left.users");
        updateSeatFromServer(r23, this.ownSeats);
        ArrayList r113 = new ArrayList(this.otherSeats);
        this.otherSeats.clear();
        List<Seat> r24 = r25.teams.right.users;
        Intrinsics.checkNotNullExpressionValue(r24, "status.teams.right.users");
        updateSeatFromServer(r24, this.otherSeats);
        Team r26 = r25.teams.left;
        Intrinsics.checkNotNullExpressionValue(r26, "status.teams.left");
        setOwnPkScore(r9.g(r26));
        Team r27 = r25.teams.right;
        Intrinsics.checkNotNullExpressionValue(r27, "status.teams.right");
        setOtherPkScore(r9.g(r27));
        getOwnContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r28 = getOwnContributionUsers();
        Team r29 = r25.teams.left;
        Intrinsics.checkNotNullExpressionValue(r29, "status.teams.left");
        r28.addAll(r9.c(r29, r13.getValue()));
        getOtherContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r30 = getOtherContributionUsers();
        Team r31 = r25.teams.right;
        Intrinsics.checkNotNullExpressionValue(r31, "status.teams.right");
        r30.addAll(r9.c(r31, r17.getValue()));
        List<UserInfo> r32 = getOwnLastJoinUsers();
        Team r33 = r25.teams.left;
        Intrinsics.checkNotNullExpressionValue(r33, "status.teams.left");
        addLastJoinUser$default(this, r32, r9.e(r33), false, false, 8, null);
        List<UserInfo> r34 = getOtherLastJoinUsers();
        Team r35 = r25.teams.right;
        Intrinsics.checkNotNullExpressionValue(r35, "status.teams.right");
        boolean r36 = false;
        addLastJoinUser(r34, r9.e(r35), false, false);
        Integer r37 = r25.join_team;
        int r38 = TeamFlag.TF_NONE.getValue();
        if (r37 != null) goto L11;
    L12:
        r36 = true;
    L13:
        setOwnIsJoin(r36);
        notifyContributionIndex();
        notifySeatsData(isSeatChanged(r112, this.ownSeats, r113, this.otherSeats));
        return;
    L11:
        if (r37.intValue() == r38) goto L13;
        goto L12
    }

    public final void transform(@NotNull Teams r27) {
        Intrinsics.checkNotNullParameter(r27, "teams");
        m.a r9 = m.f;
        Team r0 = r27.left;
        Intrinsics.checkNotNullExpressionValue(r0, "teams.left");
        String r2 = this.cid;
        int r3 = TeamFlag.TF_LEFT.getValue();
        TeamTheme r4 = TeamTheme.TEAM_THEME_ICE;
        setOwnTeam(r9.a(r0, r2, r3, r4.getValue()));
        Team r1 = r27.right;
        Intrinsics.checkNotNullExpressionValue(r1, "teams.right");
        String r5 = this.cid;
        int r6 = TeamFlag.TF_RIGHT.getValue();
        TeamTheme r7 = TeamTheme.TEAM_THEME_FIRE;
        setOtherTeam(r9.a(r1, r5, r6, r7.getValue()));
        ArrayList r11 = new ArrayList(this.ownSeats);
        this.ownSeats.clear();
        List<Seat> r8 = r27.left.users;
        Intrinsics.checkNotNullExpressionValue(r8, "teams.left.users");
        updateSeatFromServer(r8, this.ownSeats);
        ArrayList r12 = new ArrayList(this.otherSeats);
        this.otherSeats.clear();
        List<Seat> r10 = r27.right.users;
        Intrinsics.checkNotNullExpressionValue(r10, "teams.right.users");
        updateSeatFromServer(r10, this.otherSeats);
        Team r13 = r27.left;
        Intrinsics.checkNotNullExpressionValue(r13, "teams.left");
        setOwnPkScore(r9.g(r13));
        Team r14 = r27.right;
        Intrinsics.checkNotNullExpressionValue(r14, "teams.right");
        setOtherPkScore(r9.g(r14));
        com.yy.hiyo.pk.base.audio.bean.c.a r15 = com.yy.hiyo.pk.base.audio.bean.c.i;
        List<g> r16 = r15.a(r27.left.prop_actions);
        List<g> r17 = r15.a(r27.right.prop_actions);
        Long r18 = r27.left.score;
        Intrinsics.checkNotNullExpressionValue(r18, "teams.left.score");
        long r19 = r18.longValue();
        Long r20 = r27.right.score;
        Intrinsics.checkNotNullExpressionValue(r20, "teams.right.score");
        setValue("kvo_pkGiftAction", new com.yy.hiyo.pk.base.audio.bean.c(r16, r17, r19, r20.longValue(), null, null, null, null, 240, null));
        getOwnContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r21 = getOwnContributionUsers();
        Team r22 = r27.left;
        Intrinsics.checkNotNullExpressionValue(r22, "teams.left");
        r21.addAll(r9.c(r22, r4.getValue()));
        getOtherContributionUsers().clear();
        List<com.yy.hiyo.pk.base.audio.bean.a> r23 = getOtherContributionUsers();
        Team r24 = r27.right;
        Intrinsics.checkNotNullExpressionValue(r24, "teams.right");
        r23.addAll(r9.c(r24, r7.getValue()));
        List<UserInfo> r25 = getOwnLastJoinUsers();
        Team r26 = r27.left;
        Intrinsics.checkNotNullExpressionValue(r26, "teams.left");
        addLastJoinUser$default(this, r25, r9.e(r26), true, false, 8, null);
        List<UserInfo> r28 = getOtherLastJoinUsers();
        Team r29 = r27.right;
        Intrinsics.checkNotNullExpressionValue(r29, "teams.right");
        addLastJoinUser(r28, r9.e(r29), true, false);
        notifyContributionIndex();
        notifySeatsData(isSeatChanged(r11, this.ownSeats, r12, this.otherSeats));
    }

    public final void transformFinish() {
        setPkState(500);
    }

    public final void updateContribution(@NotNull ContriShortNotify r11) {
        Intrinsics.checkNotNullParameter(r11, "notify");
        Integer r0 = r11.team_flag;
        int r1 = TeamFlag.TF_LEFT.getValue();
        if (r0 != null) goto L6;
    L13:
        Integer r2 = r11.team_flag;
        int r3 = TeamFlag.TF_RIGHT.getValue();
        if (r2 != null) goto L17;
    L23:
        notifyContributionIndex();
        return;
    L17:
        if (r2.intValue() != r3) goto L23;
        getOtherContributionUsers().clear();
        List<RankItem> r4 = r11.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r4, "notify.contri_ranks");
        Iterator<T> r5 = r4.iterator();
    L20:
        if (r5.hasNext() == false) goto L22;
        RankItem r6 = (RankItem) r5.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r7 = getOtherContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r8 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r7.add(r8.a(r6, TeamTheme.TEAM_THEME_FIRE.getValue()));
        goto L20
    L22:
        List<UserInfo> r9 = getOtherLastJoinUsers();
        List<UserInfo> r12 = r11.joins;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.joins");
        addLastJoinUser(r9, r12, true, false);
    L12:
        notifySeatsData$default(this, false, 1, null);
        goto L23
    L6:
        if (r0.intValue() != r1) goto L13;
        getOwnContributionUsers().clear();
        List<RankItem> r10 = r11.contri_ranks;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.contri_ranks");
        Iterator<T> r13 = r10.iterator();
    L9:
        if (r13.hasNext() == false) goto L11;
        RankItem r14 = (RankItem) r13.next();
        List<com.yy.hiyo.pk.base.audio.bean.a> r15 = getOwnContributionUsers();
        com.yy.hiyo.pk.base.audio.bean.a.C2210a r16 = com.yy.hiyo.pk.base.audio.bean.a.f;
        Intrinsics.checkNotNullExpressionValue(r14, "it");
        r15.add(r16.a(r14, TeamTheme.TEAM_THEME_ICE.getValue()));
        goto L9
    L11:
        List<UserInfo> r17 = getOwnLastJoinUsers();
        List<UserInfo> r18 = r11.joins;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.joins");
        addLastJoinUser(r17, r18, true, true);
        goto L12
    }

    public final void updateCurrentPkState(@NotNull StateAdjustNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        l r0 = l.a;
        Integer r1 = r4.state;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.state");
        int r2 = r0.a(r1.intValue());
        boolean r3 = p1.m(getPkId(), r4.pk_id);
        if (isLegalPkState(getPkState(), r2, r3) == true) goto L5;
        return;
    L5:
        if (r3 == true) goto L7;
        clearData();
    L7:
        String r5 = r4.pk_id;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.pk_id");
        setPkId(r5);
        setPkState(r2);
        Long r6 = r4.left_seconds;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.left_seconds");
        setStateLeftSeconds(r6.longValue());
        setValue("kvo_pkHeartBean", new f(getPkState(), getStateLeftSeconds()));
    }

    public final void updatePkScore(@NotNull ScoreNotify r17) {
        Intrinsics.checkNotNullParameter(r17, "score");
        Integer r2 = r17.team_flag;
        int r3 = TeamFlag.TF_LEFT.getValue();
        if (r2 != null) goto L6;
    L21:
        Integer r4 = r17.team_flag;
        int r5 = TeamFlag.TF_RIGHT.getValue();
        if (r4 != null) goto L25;
        return;
    L25:
        if (r4.intValue() != r5) goto L50;
        setOtherPkScore(i.c.a(r17));
        List<SeatScore> r6 = r17.seat_score;
        Intrinsics.checkNotNullExpressionValue(r6, "score.seat_score");
        Iterator<T> r7 = r6.iterator();
    L28:
        if (r7.hasNext() == false) goto L32;
        SeatScore r8 = (SeatScore) r7.next();
        List<j> r10 = this.otherSeats;
        Long r12 = r8.uid;
        Intrinsics.checkNotNullExpressionValue(r12, "it.uid");
        j r11 = getSeatByUid(r10, r12.longValue());
        if (r11 == null) goto L28;
        Long r13 = r8.level;
        Intrinsics.checkNotNullExpressionValue(r13, "it.level");
        r11.g(r13.longValue());
        Long r9 = r8.score;
        Intrinsics.checkNotNullExpressionValue(r9, "it.score");
        r11.h(r9.longValue());
        goto L28
    L32:
        GiftInfo r14 = r17.gift_info;
        if (r14 == null) goto L37;
        Long r15 = r14.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r15, "score.gift_info.gift_pk_value");
        if (r15.longValue() <= 0) goto L37;
        UserInfo r16 = r17.gift_info.gift_user;
        Intrinsics.checkNotNullExpressionValue(r16, "score.gift_info.gift_user");
        Long r1 = r17.gift_info.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r1, "score.gift_info.gift_pk_value");
        d r18 = new d(r16, r1.longValue(), false, false, 12, null);
        boolean r19 = false;
        r18.f(false);
        Unit r20 = Unit.a;
        setValue("kvo_pkJoinScoreData", r18);
    L38:
        notifySeatsData$default(this, r19, 1, null);
    L20:
        notifyContributionIndex();
        return;
    L37:
        r19 = false;
        goto L38
    L50:
        return;
    L6:
        if (r2.intValue() != r3) goto L21;
        setOwnPkScore(i.c.a(r17));
        List<SeatScore> r21 = r17.seat_score;
        Intrinsics.checkNotNullExpressionValue(r21, "score.seat_score");
        Iterator<T> r22 = r21.iterator();
    L9:
        if (r22.hasNext() == false) goto L13;
        SeatScore r23 = (SeatScore) r22.next();
        List<j> r110 = this.ownSeats;
        Long r111 = r23.uid;
        Intrinsics.checkNotNullExpressionValue(r111, "it.uid");
        j r112 = getSeatByUid(r110, r111.longValue());
        if (r112 == null) goto L9;
        Long r113 = r23.level;
        Intrinsics.checkNotNullExpressionValue(r113, "it.level");
        r112.g(r113.longValue());
        Long r24 = r23.score;
        Intrinsics.checkNotNullExpressionValue(r24, "it.score");
        r112.h(r24.longValue());
        goto L9
    L13:
        GiftInfo r25 = r17.gift_info;
        if (r25 == null) goto L18;
        Long r26 = r25.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r26, "score.gift_info.gift_pk_value");
        if (r26.longValue() <= 0) goto L18;
        UserInfo r27 = r17.gift_info.gift_user;
        Intrinsics.checkNotNullExpressionValue(r27, "score.gift_info.gift_user");
        Long r28 = r17.gift_info.gift_pk_value;
        Intrinsics.checkNotNullExpressionValue(r28, "score.gift_info.gift_pk_value");
        d r29 = new d(r27, r28.longValue(), false, false, 12, null);
        int r30 = 1;
        r29.f(true);
        Unit r31 = Unit.a;
        setValue("kvo_pkJoinScoreData", r29);
    L19:
        notifySeatsData$default(this, false, r30, null);
    L18:
        r30 = 1;
        goto L19
    }
}
