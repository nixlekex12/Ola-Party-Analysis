package com.yy.hiyo.voice.base.roomvoice;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class MultiplayerRoom extends BaseVoiceRoom {
    private ConcurrentHashMap<Long, RoomUserMicStatus> micStatusConcurrentHashMap;

    public MultiplayerRoom(@Nullable String r1, @NonNull c r2) {
        super(r1, r2);
        this.micStatusConcurrentHashMap = new ConcurrentHashMap();
    }

    public ConcurrentHashMap<Long, RoomUserMicStatus> getMicStatusConcurrentHashMap() {
        return this.micStatusConcurrentHashMap;
    }

    public void setMicStatusConcurrentHashMap(ConcurrentHashMap<Long, RoomUserMicStatus> r1) {
        this.micStatusConcurrentHashMap = r1;
    }

    synchronized void updateRoomUserMicList(List<RoomUserMicStatus> r9) {
        monitor-enter(this);
        boolean r0 = false;
        Iterator<RoomUserMicStatus> r1 = r9.iterator();     // Catch: Throwable -> L18
    L6:
        if (r1.hasNext() == false) goto L14;
        RoomUserMicStatus r2 = r1.next();     // Catch: Throwable -> L18
        long r3 = r2.getUid();     // Catch: Throwable -> L18
        if (this.micStatusConcurrentHashMap.get(Long.valueOf(r3)) != null) goto L11;
    L9:
        r0 = true;
    L13:
        this.micStatusConcurrentHashMap.put(Long.valueOf(r3), r2);     // Catch: Throwable -> L18
        goto L6
    L11:
        if (this.micStatusConcurrentHashMap.get(Long.valueOf(r3)).isMicOpen() == r2.isMicOpen()) goto L13;
    L14:
        if (r0 == false) goto L16;
        setRoomUserMicStatusList(new CopyOnWriteArrayList(r9));     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.BaseVoiceRoom, com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom
    public synchronized void updateUserStatus(List<RoomUserMicStatus> r13) {
        monitor-enter(this);
    L36:
        th = move-exception;
        throw th;
    L5:
        if (this.state != 2) goto L8;
        monitor-exit(this);
        return;
    L8:
        boolean r0 = r.f(r13);     // Catch: Throwable -> L36
        RoomUserMicStatus r2 = null;
        if (r.f(r13) == true) goto L16;
        Iterator<RoomUserMicStatus> r3 = r13.iterator();     // Catch: Throwable -> L36
    L12:
        if (r3.hasNext() == false) goto L16;
        RoomUserMicStatus r6 = r3.next();     // Catch: Throwable -> L36
        if (r6.getUid() != com.yy.appbase.account.b.n()) goto L12;
        r2 = r6;
        boolean r4 = true;
    L17:
        if (r4 == false) goto L25;
        if (r2 == null) goto L25;
        if (r2.getUid() != com.yy.appbase.account.b.n()) goto L25;
        if (r2.isMicOpen() != this.mMyStatus.isMicOpen()) goto L25;
        updateRoomUserMicList(r13);     // Catch: Throwable -> L36
    L26:
        this.mUpdateDataTrace.b();     // Catch: Throwable -> L36
        boolean r14 = this.mUpdateDataTrace.a();     // Catch: Throwable -> L36
        m.l("MultiplayerRoom", "need rejoin room,need:%b, uid:%d, isNormal", new Object[]{Boolean.valueOf(r0), Long.valueOf(com.yy.appbase.account.b.n()), Boolean.valueOf(r14)});     // Catch: Throwable -> L36
        if (r0 == true) goto L29;
    L34:
        monitor-exit(this);
        return;
    L29:
        if (com.yy.appbase.account.b.n() <= 0) goto L34;
        c r1 = this.mCallback;     // Catch: Throwable -> L36
        if (r1 == null) goto L34;
        if (r14 == true) goto L34;
        r1.mv(this, this.mMyStatus.isMicOpen());     // Catch: Throwable -> L36
    L25:
        r0 = true;
    L16:
        r4 = false;
        goto L17
    }
}
