package com.yy.hiyo.gamelist.base.bean;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class GameExtraInfo implements Serializable {
    private boolean autoMatch;
    private boolean autoStart;
    private String backHandleUri;
    private boolean backToChannelList;
    private boolean checkStartGame;
    private boolean createNewIfNoRoom;
    private String exitAction;
    private String extend;
    private int firstEntType;
    private boolean forceToHome;
    private int from;
    private String fromThirdEnt;
    private String gameId;
    private String gameSource;
    private String gameSourceGid;
    private boolean isMatchAi;
    private CoinGradeInfo mCoinGradeInfo;
    private WeakReference<View> mEntranceView;
    private String mGameEntCommentField;
    private String mGameEntDeepUri;
    private int mGameFirstEntType;
    private int mGameSecondEntType;
    private int mGameThirdEntType;
    private int matchAiSex;
    private String openGameSource;
    public String recommendToken;
    private String roomId;
    private boolean scrollTo;
    private String secEntType;
    private long targetUid;
    private String thirdEntType;

    public GameExtraInfo() {
        this("");
    }

    public GameExtraInfo(String r3) {
        this.autoStart = true;
        this.roomId = "";
        this.extend = "";
        this.checkStartGame = true;
        this.secEntType = "-1";
        this.thirdEntType = "-1";
        this.mGameEntCommentField = "";
        this.mGameEntDeepUri = "";
        this.recommendToken = "";
        this.gameId = r3;
    }

    public String getBackHandleUri() {
        return this.backHandleUri;
    }

    public boolean getBackToChannelList() {
        return this.backToChannelList;
    }

    public CoinGradeInfo getCoinGradeInfo() {
        return this.mCoinGradeInfo;
    }

    @Nullable
    public View getEntranceView() {
        WeakReference<View> r0 = this.mEntranceView;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public String getExtend() {
        return this.extend;
    }

    public int getFirstEntType() {
        return this.firstEntType;
    }

    public int getFrom() {
        return this.from;
    }

    @NonNull
    public String getGameEntCommentField() {
        return this.mGameEntCommentField;
    }

    @NonNull
    public String getGameEntDeepUri() {
        return this.mGameEntDeepUri;
    }

    public int getGameFirstEntType() {
        return this.mGameFirstEntType;
    }

    public String getGameId() {
        return this.gameId;
    }

    public int getGameSecondEntType() {
        return this.mGameSecondEntType;
    }

    public String getGameSource() {
        return this.gameSource;
    }

    public String getGameSourceGid() {
        return this.gameSourceGid;
    }

    public int getGameThirdEntType() {
        return this.mGameThirdEntType;
    }

    public int getMatchAiSex() {
        return this.matchAiSex;
    }

    public String getOpenGameSource() {
        return this.openGameSource;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public String getSecEntType() {
        return this.secEntType;
    }

    public long getTargetUid() {
        return this.targetUid;
    }

    public String getThirdEntType() {
        return this.thirdEntType;
    }

    public boolean isAutoMatch() {
        return this.autoMatch;
    }

    public boolean isAutoStart() {
        return this.autoStart;
    }

    public boolean isCheckStartGame() {
        return this.checkStartGame;
    }

    public boolean isCreateNewIfNoRoom() {
        return this.createNewIfNoRoom;
    }

    public boolean isMatchAi() {
        return this.isMatchAi;
    }

    public boolean isScrollTo() {
        return this.scrollTo;
    }

    public void setAutoMatch(boolean r1) {
        this.autoMatch = r1;
    }

    public void setAutoStart(boolean r1) {
        this.autoStart = r1;
    }

    public void setBackHandleUri(String r1) {
        this.backHandleUri = r1;
    }

    public void setBackToChannelList(boolean r1) {
        this.backToChannelList = r1;
    }

    public void setCheckStartGame(boolean r1) {
        this.checkStartGame = r1;
    }

    public void setCoinGradeInfo(CoinGradeInfo r1) {
        this.mCoinGradeInfo = r1;
    }

    public void setCreateNewIfNoRoom(boolean r1) {
        this.createNewIfNoRoom = r1;
    }

    public void setEntranceView(@Nullable View r2) {
        if (r2 == null) goto L5;
        this.mEntranceView = new WeakReference(r2);
        return;
    }

    public void setExitAction(String r1) {
        this.exitAction = r1;
    }

    public void setExtend(String r1) {
        this.extend = r1;
    }

    public void setFirstEntType(int r1) {
        this.firstEntType = r1;
    }

    public void setForceToHome(boolean r1) {
        this.forceToHome = r1;
    }

    public void setFrom(int r1) {
        this.from = r1;
    }

    public void setGameEntCommentField(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.mGameEntCommentField = r1;
    }

    public void setGameEntDeepUri(String r1) {
        if (r1 != null) goto L4;
        r1 = "";
    L4:
        this.mGameEntDeepUri = r1;
    }

    public void setGameFirstEntType(int r1) {
        this.mGameFirstEntType = r1;
    }

    public void setGameId(String r1) {
        this.gameId = r1;
    }

    public void setGameSecondEntType(int r1) {
        this.mGameSecondEntType = r1;
    }

    public void setGameSource(String r1) {
        this.gameSource = r1;
    }

    public void setGameSourceGid(String r1) {
        this.gameSourceGid = r1;
    }

    public void setGameThirdEntType(int r1) {
        this.mGameThirdEntType = r1;
    }

    public void setMatchAi(boolean r1) {
        this.isMatchAi = r1;
    }

    public void setMatchAiSex(int r1) {
        this.matchAiSex = r1;
    }

    public void setOpenGameSource(String r1) {
        this.openGameSource = r1;
    }

    public void setRoomId(String r1) {
        this.roomId = r1;
    }

    public void setScrollTo(boolean r1) {
        this.scrollTo = r1;
    }

    public void setSecEntType(String r1) {
        this.secEntType = r1;
    }

    public void setTargetUid(long r1) {
        this.targetUid = r1;
    }

    public void setThirdEntType(String r1) {
        this.thirdEntType = r1;
    }
}
