package com.yy.hiyo.voice.base.roomvoice;

import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.voice.base.channelvoice.IKtvLiveServiceExtend;
import ikxd.room.HeartbeatRes;
import ikxd.room.JoinRoomRes;
import ikxd.room.LeaveRoomRes;
import ikxd.room.MicOperateRes;
import ikxd.room.StatusNotify;
import ikxd.room.UserStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbsVoiceRoom extends com.yy.base.event.kvo.e {
    Runnable backCloseMicRunnable;
    Runnable heartbeatRunnable;
    private volatile long mBeatTime;
    public c mCallback;
    public long mCurVersion;
    protected IKtvLiveServiceExtend.VoiceType mCurVoiceType;
    public RoomUserMicStatus mMyStatus;
    public RoomUserMicStatus mOtherStatus;

    @KvoFieldAnnotation(name = "mRoomUserMicStatusList")
    private CopyOnWriteArrayList<RoomUserMicStatus> mRoomUserMicStatusList;
    public String mSessionId;
    protected f mUpdateDataTrace;

    @RoomDef$RoomScene
    public int roomSceneType;
    public ArrayList<e> roomSlots;
    public int showWindow;
    public volatile int state;

    class a implements Runnable {
        final /* synthetic */ AbsVoiceRoom a;

        a(AbsVoiceRoom r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.featurelog.d.b("FTVoice", "App switch background onPause backCloseMicRunnable run", new Object[0]);
            this.a.pauseCloseMic();
        }
    }

    class b implements Runnable {
        final /* synthetic */ AbsVoiceRoom a;

        b(AbsVoiceRoom r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbsVoiceRoom.access$000(this.a);
            AbsVoiceRoom r0 = this.a;
            r0.mCallback.nq(r0);
        }
    }

    public AbsVoiceRoom(String r3, c r4) {
        this.mBeatTime = 5000;
        this.roomSlots = new ArrayList();
        this.showWindow = 0;
        this.mSessionId = "";
        this.roomSceneType = 0;
        this.state = 0;
        this.mMyStatus = new RoomUserMicStatus();
        this.mOtherStatus = new RoomUserMicStatus();
        this.mRoomUserMicStatusList = new CopyOnWriteArrayList();
        this.mUpdateDataTrace = new f();
        this.mCurVoiceType = null;
        this.backCloseMicRunnable = new a(this);
        this.heartbeatRunnable = new b(this);
        this.mSessionId = r3;
        this.mCallback = r4;
    }

    static /* synthetic */ void access$000(AbsVoiceRoom r0) {
        r0.startHeartBeat();
    }

    private void liveTo(int r3, int r4) {
        if (r3 != 1) goto L5;
        onRestart(r4);
        return;
    L5:
        if (r3 == 2) goto L10;
        if (r3 != 3) goto L16;
    L8:
        onPause(r4);
        this.state = 3;
        return;
    L16:
        return;
    L10:
        if (this.showWindow != 0) goto L8;
        onDestory(r4);
        this.state = 2;
    }

    private void noneTo(int r2, int r3) {
        if (r2 != 1) goto L7;
        onCreate(r3);
        this.state = 1;
        return;
    }

    private int notifyMicStat(boolean r11, boolean r12) {
        boolean r4 = true;
        m.l("AbsVoiceRoom", "changeMicStatus%s,is_save %s", new Object[]{Boolean.valueOf(r11), Boolean.valueOf(r12)});
        com.yy.base.featurelog.d.b("FTVoice", "changeMicStatus%s,is_save %s", new Object[]{Boolean.valueOf(r11), Boolean.valueOf(r12)});
        int r13 = this.mCallback.fE(this.mSessionId, r11, r12, this.mCurVoiceType);
        if (r13 != 0) goto L12;
        Iterator<RoomUserMicStatus> r0 = this.mRoomUserMicStatusList.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        RoomUserMicStatus r2 = r0.next();
        if (r2.getUid() != this.mMyStatus.getUid()) goto L6;
        r2.setMicOpen(r11);
        goto L6
    L10:
        this.mMyStatus.setMicOpen(r11);
        this.mCallback.l7(this, r11);
    L12:
        if (isInitVoiceType() == false) goto L22;
        StringBuilder r14 = new StringBuilder();
        r14.append("isInitVoiceType is true, cur type Agora? = ");
        if (this.mCurVoiceType == IKtvLiveServiceExtend.VoiceType.AGORA) goto L17;
        r4 = false;
    L17:
        r14.append(r4);
        com.yy.base.featurelog.d.b("FTVoice", r14.toString(), new Object[0]);
        if (this.roomSceneType != 13) goto L20;
        IKtvLiveServiceExtend.VoiceType r15 = this.mCurVoiceType;
        long r1 = com.yy.hiyo.voice.base.c.p;
    L21:
        r15.setSceneId(r1);
        this.mCurVoiceType.setSessionId(this.mSessionId);
        selectVoiceType(this.mCurVoiceType);
        goto L22
    L20:
        r15 = this.mCurVoiceType;
        r1 = com.yy.hiyo.voice.base.c.c;
    L22:
        return r13;
    }

    private void pauseTo(int r2, int r3) {
        int r0 = 1;
        if (r2 == 1) goto L13;
        r0 = 2;
        if (r2 == 2) goto L11;
        r0 = 3;
        if (r2 != 3) goto L17;
        onPause(r3);
    L14:
        this.state = r0;
        return;
    L17:
        return;
    L11:
        if (this.showWindow != 0) goto L16;
        onDestory(r3);
        goto L14
    L16:
        return;
    L13:
        onResume(r3);
        goto L14
    }

    private void startHeartBeat() {
        u.Z(this.heartbeatRunnable);
        u.r(this.heartbeatRunnable, this.mBeatTime);
    }

    private void stopHeartBeat() {
        u.Z(this.heartbeatRunnable);
    }

    public int changeMicStatus(boolean r2) {
        return changeMicStatus(r2, true);
    }

    public int changeMicStatus(boolean r1, boolean r2) {
        return notifyMicStat(r1, r2);
    }

    public void changeToState(int r3, @RoomDef$RoomScene int r4) {
        int r0 = this.state;
        if (r0 != 0) goto L5;
        noneTo(r3, r4);
        return;
    L5:
        if (r0 != 1) goto L7;
        liveTo(r3, r4);
        return;
    L7:
        if (r0 != 3) goto L15;
        pauseTo(r3, r4);
        return;
    }

    public boolean checkVersionValid(long r3, long r5) {
        if (r5 >= r3) goto L6;
        m.d("AbsVoiceRoom", "checkVersionValid is oldVersion: %s, newVersion: %s", new Object[]{Long.valueOf(r3), Long.valueOf(r5)});
        return false;
    L6:
        return true;
    }

    public List<RoomUserMicStatus> convertStatus(List<UserStatus> r6) {
        if (r.f(r6) == false) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<UserStatus> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        UserStatus r1 = r7.next();
        r0.add(new RoomUserMicStatus(r1.uid.longValue(), r1.mic.booleanValue()));
        goto L8
    L10:
        return r0;
    }

    public RoomUserMicStatus getMyStatus() {
        return this.mMyStatus;
    }

    public RoomUserMicStatus getOtherStatus() {
        return this.mOtherStatus;
    }

    public CopyOnWriteArrayList<RoomUserMicStatus> getRoomUserMicStatusList() {
        return this.mRoomUserMicStatusList;
    }

    public int getShowWindow() {
        return this.showWindow;
    }

    protected void handleVoiceType(long r3, boolean r5) {
        if (r3 != 2) goto L5;
        IKtvLiveServiceExtend.VoiceType r6 = IKtvLiveServiceExtend.VoiceType.YYVOICE;
    L6:
        com.yy.base.featurelog.d.b("FTVoice", "join room resp voice type = " + r3, new Object[0]);
        this.mCurVoiceType = r6;
        r6.setSessionId(this.mSessionId);
        if (this.roomSceneType != 13) goto L9;
        IKtvLiveServiceExtend.VoiceType r4 = this.mCurVoiceType;
        long r7 = com.yy.hiyo.voice.base.c.p;
    L10:
        r4.setSceneId(r7);
        selectVoiceType(this.mCurVoiceType);
        return;
    L9:
        r4 = this.mCurVoiceType;
        r7 = com.yy.hiyo.voice.base.c.c;
        goto L10
    L5:
        r6 = IKtvLiveServiceExtend.VoiceType.AGORA;
        goto L6
    }

    public boolean isInitVoiceType() {
        if (this.mCurVoiceType == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void onCreate(int r5) {
        startHeartBeat();
        Iterator<e> r0 = this.roomSlots.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        e r1 = r0.next();
        if (r1 == null) goto L4;
        com.yy.hiyo.voice.base.roomvoice.a r2 = r1.b;
        if (r2 == null) goto L4;
        r2.ZJ(r1, r5, new Object[0]);
        goto L4
    }

    public void onDestory(int r4) {
        m.l("AbsVoiceRoom", this.mSessionId + "onDestory", new Object[0]);
        stopHeartBeat();
        Iterator<e> r0 = this.roomSlots.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        e r1 = r0.next();
        if (r1 == null) goto L4;
        com.yy.hiyo.voice.base.roomvoice.a r2 = r1.b;
        if (r2 == null) goto L4;
        r2.Am(r1, r4);
        goto L4
    }

    public void onJoinRoomRes(JoinRoomRes r6, long r7) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        long r0 = r6.next.longValue();
        if (r0 > 0) goto L8;
        long r1 = 5000;
    L9:
        this.mBeatTime = r1;
        m.l("AbsVoiceRoom", "onJoinRoomRes:%d", new Object[]{Integer.valueOf((int) this.mBeatTime)});
        this.mCurVersion = r7;
        updateUserStatus(convertStatus(r6.status));
        handleVoiceType(r6.voice_sdk.longValue(), true);
        return;
    L8:
        r1 = r0 * 1000;
        goto L9
    }

    public void onLeaveRoomRes(LeaveRoomRes r1, long r2) {
    }

    public abstract void onMicOperateRes(MicOperateRes r1, long r2);

    public abstract void onNetValidChanged(boolean r1, boolean r2);

    public void onPause(@RoomDef$RoomScene int r4) {
        Iterator<e> r0 = this.roomSlots.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        e r1 = r0.next();
        if (r1 == null) goto L4;
        com.yy.hiyo.voice.base.roomvoice.a r2 = r1.b;
        if (r2 == null) goto L4;
        r2.uC(r1, r4);
        goto L4
    }

    public void onRestart(int r4) {
        Iterator<e> r0 = this.roomSlots.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        e r1 = r0.next();
        if (r1 == null) goto L4;
        com.yy.hiyo.voice.base.roomvoice.a r2 = r1.b;
        if (r2 == null) goto L4;
        r2.Mc(r1, r4);
        goto L4
    }

    public void onResume(int r4) {
        Iterator<e> r0 = this.roomSlots.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        e r1 = r0.next();
        if (r1 == null) goto L4;
        com.yy.hiyo.voice.base.roomvoice.a r2 = r1.b;
        if (r2 == null) goto L4;
        r2.At(r1, r4);
        goto L4
    }

    public void onRoomHeartbeatRes(HeartbeatRes r6, long r7) {
        long r0 = r6.next.longValue();
        if (r0 > 0) goto L5;
        long r1 = 5000;
    L6:
        this.mBeatTime = r1;
        if (checkVersionValid(this.mCurVersion, r7) == true) goto L9;
        return;
    L9:
        this.mCurVersion = r7;
        updateUserStatus(convertStatus(r6.status));
        return;
    L5:
        r1 = r0 * 1000;
        goto L6
    }

    public void onRoomNotify(StatusNotify r7, long r8) {
        long r0 = r7.voice_sdk.longValue();
        com.yy.base.featurelog.d.b("FTVoice", "onRoomNotify voiceSdk_ = " + r0, new Object[0]);
        handleVoiceType(r0, false);
        if (checkVersionValid(this.mCurVersion, r8) == true) goto L5;
        return;
    L5:
        this.mCurVersion = r8;
        updateUserStatus(convertStatus(r7.status));
    }

    protected synchronized void pauseCloseMic() {
        monitor-enter(this);
        notifyMicStat(false, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void resumeMic() {
    }

    public abstract void selectVoiceType(IKtvLiveServiceExtend.VoiceType r1);

    public void setRoomUserMicStatusList(CopyOnWriteArrayList<RoomUserMicStatus> r2) {
        setValue("mRoomUserMicStatusList", r2);
    }

    public void setShowWindow(int r1) {
        this.showWindow = r1;
    }

    public String toString() {
        return "AbsVoiceRoom{mCallback=" + this.mCallback + ", mBeatTime=" + this.mBeatTime + ", mCurVersion=" + this.mCurVersion + ", roomSlots=" + this.roomSlots + ", showWindow=" + this.showWindow + ", mSessionId='" + this.mSessionId + "', state=" + this.state + ", mMyStatus=" + this.mMyStatus + ", mOtherStatus=" + this.mOtherStatus + ", mRoomUserMicStatusList=" + this.mRoomUserMicStatusList + ", mCurVoiceType=" + this.mCurVoiceType + ", backCloseMicRunnable=" + this.backCloseMicRunnable + ", heartbeatRunnable=" + this.heartbeatRunnable + '}';
    }

    public abstract void updateUserStatus(List<RoomUserMicStatus> r1);
}
