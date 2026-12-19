package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ImGameCardInfo {
    public List<String> friendAvatars;
    public boolean isInviteByMe;
    public String mFriendPortraitUrl;
    public int mFriendScore;
    public GameInfo mGameInfo;
    public String mGameModeName;
    public int mGameState;
    public int mMyScore;
    public boolean mOnlyOne;
    public String mPkId;
    public String mPortraitUrl;
    public long mStartTime;
    public int winCount;

    public ImGameCardInfo() {
        this.winCount = -1;
        this.friendAvatars = Collections.emptyList();
    }
}
