package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class VoiceRoomData {
    long ownerId;
    String roomId;
    String roomName;
    String vId;

    public VoiceRoomData() {
    }

    public long getOwnerId() {
        return this.ownerId;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public String getRoomName() {
        return this.roomName;
    }

    public String getvId() {
        return this.vId;
    }

    public void setOwnerId(long r1) {
        this.ownerId = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setRoomName(String r1) {
        this.roomName = r1;
    }

    public void setvId(String r1) {
        this.vId = r1;
    }
}
