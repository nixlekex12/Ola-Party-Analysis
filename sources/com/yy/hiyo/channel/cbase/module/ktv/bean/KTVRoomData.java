package com.yy.hiyo.channel.cbase.module.ktv.bean;

import androidx.annotation.NonNull;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.featurelog.d;

/* JADX INFO: loaded from: classes6.dex */
public final class KTVRoomData extends e {
    private KTVRoomSongInfo mCurrentSongInfo;

    @KTVDef$KTVROLE
    @KvoFieldAnnotation(name = "mPolicy")
    private int mPolicy;
    private KTVRoleInfo mRoleInfo;
    private String mRoomId;

    public KTVRoomData() {
        this.mCurrentSongInfo = new KTVRoomSongInfo.b().o();
        this.mRoleInfo = new KTVRoleInfo();
    }

    public static int getSelectSongPolicy(int r0) {
        return r0 & 3;
    }

    private void setCurrentSongInfo(String r2, long r3, String r5, String r6, String r7, String r8, String r9, int r10, String r11, String r12, String r13) {
        this.mCurrentSongInfo.setResourceId(r2);
        this.mCurrentSongInfo.setUid(r3);
        this.mCurrentSongInfo.setNick(r5);
        this.mCurrentSongInfo.setAvatar(r6);
        this.mCurrentSongInfo.setCoverImageUrl(r13);
        this.mCurrentSongInfo.setSongName(r7);
        this.mCurrentSongInfo.setOriginalSinger(r8);
        this.mCurrentSongInfo.setSongId(r9);
        this.mCurrentSongInfo.setComposer(r11);
        this.mCurrentSongInfo.setSongWriter(r12);
        this.mCurrentSongInfo.setStatus(r10);
    }

    private void setPolicy(int r2) {
        setValue("mPolicy", Integer.valueOf(r2));
    }

    public void enablePauseOrCutSong(boolean r2) {
        if (r2 == false) goto L4;
        KTVRoleInfo r3 = this.mRoleInfo;
        int r0 = 1;
    L5:
        r3.setPauseSongPolicy(r0);
        this.mRoleInfo.setCutSongPolicy(r0);
        return;
    L4:
        r3 = this.mRoleInfo;
        r0 = 0;
        goto L5
    }

    public KTVRoomSongInfo getCurrentSongInfo() {
        return this.mCurrentSongInfo;
    }

    @NonNull
    public KTVRoleInfo getRoleInfo() {
        return this.mRoleInfo;
    }

    public String getRoomId() {
        return this.mRoomId;
    }

    public int getSelectSongPolicy() {
        return this.mPolicy & 3;
    }

    public boolean hasCloseKTVPolicy() {
        if (this.mRoleInfo.getCloseKTVPolicy() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean hasSkipSongPolicy() {
        if (this.mRoleInfo.getCutSongPolicy() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void isInSeat(boolean r2) {
        if (r2 == false) goto L4;
        KTVRoleInfo r3 = this.mRoleInfo;
        int r0 = 1;
    L5:
        r3.setSelectSongPolicy(r0);
        return;
    L4:
        r3 = this.mRoleInfo;
        r0 = 0;
        goto L5
    }

    public void isOwnerOrMaster(int r4, boolean r5) {
        if (r4 != 10) goto L5;
    L8:
        boolean r6 = true;
    L9:
        if (r6 == true) goto L13;
        if (r5 == true) goto L13;
        this.mRoleInfo.setCloseKTVPolicy(0);
        return;
    L13:
        this.mRoleInfo.setCloseKTVPolicy(1);
        return;
    L5:
        if (r4 == 15) goto L8;
        r6 = false;
        goto L9
    }

    public void setKTVRoomData(KTVRoomSongInfo r16, String r17) {
        this.mRoomId = r17;
        if (r16 != null) goto L5;
        setCurrentSongInfo("", 0, "", "", "", "", "", -1, "", "", "");
        return;
    L5:
        String r1 = r16.getResourceId();
        long r2 = r16.getUid();
        if (r16.getNick() != null) goto L8;
        String r5 = "";
    L10:
        if (r16.getAvatar() != null) goto L12;
        String r6 = "";
    L14:
        if (r16.getSongName() != null) goto L16;
        String r7 = "";
    L18:
        if (r16.getOriginalSinger() != null) goto L20;
        String r8 = "";
    L21:
        String r9 = r16.getSongId();
        int r10 = r16.getStatus();
        if (r16.getComposer() != null) goto L24;
        String r11 = "";
    L26:
        if (r16.getSongWriter() != null) goto L28;
        String r12 = "";
    L30:
        if (r16.getCoverImageUrl() != null) goto L32;
        String r14 = "";
    L33:
        setCurrentSongInfo(r1, r2, r5, r6, r7, r8, r9, r10, r11, r12, r14);
        d.b("FTKTVRoomService", "current song info: %s", new Object[]{r16.toString()});
        return;
    L32:
        r14 = r16.getCoverImageUrl();
        goto L33
    L28:
        r12 = r16.getSongWriter();
        goto L30
    L24:
        r11 = r16.getComposer();
        goto L26
    L20:
        r8 = r16.getOriginalSinger();
        goto L21
    L16:
        r7 = r16.getSongName();
        goto L18
    L12:
        r6 = r16.getAvatar();
        goto L14
    L8:
        r5 = r16.getNick();
        goto L10
    }

    public void setSelectSongPolicy(int r2) {
        setPolicy(r2 | (this.mPolicy & (-4)));
    }
}
