package com.yy.hiyo.game.base.bean;

import com.yy.hiyo.game.base.GameProDef;

/* JADX INFO: loaded from: classes8.dex */
public class GameInviteData {
    public int fromType;
    public String groupId;
    public boolean isGoldGame;
    public GameInfo mGameInfo;
    public int mGameTimeLimitType;
    public long mInviteTime;
    public int mMultiMode;
    public String mPkId;
    public long mSelfUid;
    public int mState;
    public long mTargetUid;

    public GameInviteData() {
        this.fromType = GameProDef.IM_PK_REQ;
    }

    public GameInviteData(GameInfo r2, long r3, long r5, String r7, long r8, int r10, int r11, int r12) {
        this.fromType = GameProDef.IM_PK_REQ;
        this.mGameInfo = r2;
        this.mPkId = r7;
        this.mSelfUid = r3;
        this.mTargetUid = r5;
        this.mInviteTime = r8;
        this.mState = r10;
        this.mMultiMode = r11;
        this.mGameTimeLimitType = r12;
    }

    public GameInviteData(GameInfo r2, long r3, long r5, String r7, long r8, int r10, int r11, int r12, String r13, int r14) {
        int r0 = GameProDef.IM_PK_REQ;
        this.mGameInfo = r2;
        this.mPkId = r7;
        this.mSelfUid = r3;
        this.mTargetUid = r5;
        this.mState = r10;
        this.mInviteTime = r8;
        this.mMultiMode = r11;
        this.fromType = r12;
        this.groupId = r13;
        this.mGameTimeLimitType = r14;
    }
}
