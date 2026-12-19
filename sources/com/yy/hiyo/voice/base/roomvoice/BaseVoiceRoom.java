package com.yy.hiyo.voice.base.roomvoice;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.voice.base.channelvoice.IKtvLiveServiceExtend;
import ikxd.room.MicOperateRes;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class BaseVoiceRoom extends AbsVoiceRoom {
    public BaseVoiceRoom(@Nullable String r2, @NonNull c r3) {
        super(r2, r3);
        m.l("SingleRoom", "newRoom sessionId: %s", new Object[]{r2});
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void onCreate(int r7) {
        this.mCallback.zH();
        boolean r0 = this.mCallback.hi(this.mSessionId);
        if (r0 == true) goto L5;
    L7:
        m.l("SingleRoom", "myMicStatus = %s", new Object[]{Boolean.valueOf(r0)});
        this.mMyStatus = new RoomUserMicStatus(com.yy.appbase.account.b.n(), r0);
        this.mCallback.mv(this, r0);
        getRoomUserMicStatusList().add(this.mMyStatus);
        super.onCreate(r7);
        return;
    L5:
        if (this.mCallback.fE(this.mSessionId, true, false, this.mCurVoiceType) == 0) goto L7;
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void onDestory(int r5) {
        m.l("SingleRoom", this.mSessionId + "onDestory", new Object[0]);
        if (this.mMyStatus.isMicOpen() == false) goto L5;
        this.mCallback.fE(this.mSessionId, false, false, this.mCurVoiceType);
    L5:
        this.mCallback.l7(this, false);
        this.mCallback.gu(this);
        com.yy.base.featurelog.d.b("FTVoice", "App switch background onDestory remove backCloseMicRunnable", new Object[0]);
        u.Z(this.backCloseMicRunnable);
        super.onDestory(r5);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public synchronized void onMicOperateRes(MicOperateRes r5, long r6) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (r5.mic.booleanValue() == false) goto L7;
        long r7 = r5.voice_sdk.longValue();     // Catch: Throwable -> L13
        com.yy.base.featurelog.d.b("FTVoice", "onMicOperateRes res.getMic() = true voiceSdk_ = " + r7, new Object[0]);     // Catch: Throwable -> L13
        handleVoiceType(r7, false);     // Catch: Throwable -> L13
    L7:
        if (r5.mic.booleanValue() == this.mMyStatus.isMicOpen()) goto L11;
        this.mCallback.mv(this, this.mMyStatus.isMicOpen());     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void onNetValidChanged(boolean r1, boolean r2) {
        if (r1 == true) goto L8;
        if (r2 == false) goto L9;
        RoomUserMicStatus r3 = this.mMyStatus;
        if (r3 == null) goto L10;
        this.mCallback.mv(this, r3.isMicOpen());
        return;
    L10:
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void onPause(@RoomDef$RoomScene int r5) {
        boolean r0 = this.mMyStatus.isMicOpen();
        com.yy.base.featurelog.d.b("FTVoice", "App switch background onPause", new Object[0]);
        if (r5 == 4) goto L8;
        if (r0 == true) goto L6;
    L12:
        super.onPause(r5);
        return;
    L6:
        if (this.roomSceneType == 13) goto L12;
        u.Z(this.backCloseMicRunnable);
        pauseCloseMic();
        goto L12
    L8:
        if (r0 == false) goto L12;
        if (this.roomSceneType == 13) goto L12;
        u.r(this.backCloseMicRunnable, 60000);
        goto L12
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void onResume(int r4) {
        com.yy.base.featurelog.d.b("FTVoice", "App switch background onResume remove backCloseMicRunnable", new Object[0]);
        u.Z(this.backCloseMicRunnable);
        resumeMic();
        super.onResume(r4);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public void selectVoiceType(IKtvLiveServiceExtend.VoiceType r5) {
        boolean r0 = this.mMyStatus.isMicOpen();
        com.yy.base.featurelog.d.b("FTVoice", "selectVoiceType is open mic = " + r0, new Object[0]);
        if (r0 == false) goto L6;
        this.mCallback.LJ(r5);
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public synchronized void updateUserStatus(List<RoomUserMicStatus> r14) {
        monitor-enter(this);
    L48:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 2) goto L8;
        monitor-exit(this);
        return;
    L8:
        boolean r0 = r.f(r14);     // Catch: Throwable -> L48
        if (r.f(r14) == true) goto L19;
        if (r14.size() != 1) goto L19;
        if (r14.get(0).getUid() == com.yy.appbase.account.b.n()) goto L15;
        r0 = true;
        goto L19
    L15:
        if (this.mOtherStatus.getUid() <= 0) goto L19;
        this.mOtherStatus.reset();     // Catch: Throwable -> L48
        getRoomUserMicStatusList().remove(this.mOtherStatus);     // Catch: Throwable -> L48
    L19:
        if (r.f(r14) == true) goto L35;
        Iterator<RoomUserMicStatus> r15 = r14.iterator();     // Catch: Throwable -> L48
        boolean r2 = false;
    L22:
        if (r15.hasNext() == false) goto L36;
        RoomUserMicStatus r7 = r15.next();     // Catch: Throwable -> L48
        if (r7.getUid() == com.yy.appbase.account.b.n()) goto L26;
        if (this.mOtherStatus.getUid() == 0) goto L31;
        if (r7.getUid() != this.mOtherStatus.getUid()) goto L22;
        this.mOtherStatus.setMicOpen(r7.isMicOpen());     // Catch: Throwable -> L48
        goto L22
    L31:
        this.mOtherStatus.setUid(r7.getUid());     // Catch: Throwable -> L48
        this.mOtherStatus.setMicOpen(r7.isMicOpen());     // Catch: Throwable -> L48
        getRoomUserMicStatusList().add(this.mOtherStatus);     // Catch: Throwable -> L48
        goto L22
    L26:
        if (r7.isMicOpen() == this.mMyStatus.isMicOpen()) goto L28;
        r0 = true;
    L28:
        r2 = true;
    L36:
        if (r2 == true) goto L38;
        r0 = true;
    L38:
        this.mUpdateDataTrace.b();     // Catch: Throwable -> L48
        boolean r16 = this.mUpdateDataTrace.a();     // Catch: Throwable -> L48
        m.l("SingleRoom", "need rejoin room,need:%b, uid:%d, unnormal:%b", new Object[]{Boolean.valueOf(r0), Long.valueOf(com.yy.appbase.account.b.n()), Boolean.valueOf(r16)});     // Catch: Throwable -> L48
        if (r0 == true) goto L41;
    L46:
        monitor-exit(this);
        return;
    L41:
        if (com.yy.appbase.account.b.n() <= 0) goto L46;
        c r1 = this.mCallback;     // Catch: Throwable -> L48
        if (r1 == null) goto L46;
        if (r16 == true) goto L46;
        r1.mv(this, this.mMyStatus.isMicOpen());     // Catch: Throwable -> L48
        goto L46
    L35:
        r2 = false;
        goto L36
    }
}
