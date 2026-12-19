package com.yy.hiyo.game.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.env.l;
import com.yy.base.utils.i;
import com.yy.base.utils.s1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.gamemode.GameLabel;
import com.yy.hiyo.game.base.gamemode.GameRule;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class GameDataBean {

    @SerializedName("asNewTime")
    private long asNewTime;

    @SerializedName("bannerImgColor")
    private String bannerImgColor;

    @SerializedName("bannerImgUrl")
    private String bannerImgUrl;

    @SerializedName("bg_pic_for_selected")
    private String bgPicUrl;

    @SerializedName("big_pic_url")
    private String bigPicUrl;

    @SerializedName("cardType")
    private int cardType;

    @SerializedName("chanGameDesc")
    public String chanGameDesc;
    public int clickCount;

    @SerializedName("commonPackGids")
    private List<String> commonPackGids;

    @SerializedName("defLang")
    private String defLang;

    @SerializedName("desc")
    private String desc;

    @SerializedName("fixing")
    private boolean fixing;

    @Nullable
    @SerializedName("gameAbInf")
    public JSONObject gameAbInfo;

    @SerializedName("gameAnimation")
    private String gameAnimation;

    @SerializedName("gameBackGroundImgUrl")
    public String gameBackGroundImgUrl;

    @SerializedName("lable")
    private GameLabel gameLabel;

    @SerializedName("gameMode")
    private int gameMode;

    @SerializedName("gamePrepareBgUrl")
    private String gamePrepareBgUrl;

    @SerializedName("gameRule")
    private String gameRule;

    @SerializedName("gameRuleBgUrl")
    private String gameRuleBgUrl;

    @SerializedName("gameRules")
    private List<GameRule> gameRules;

    @SerializedName("gameType")
    private int gameType;

    @SerializedName("goldDayEndTime")
    private long goldDayEndTime;

    @SerializedName("goldDayStartTime")
    private long goldDayStartTime;

    @SerializedName("goldIconUrl")
    private String goldIconUrl;

    @SerializedName("goldMode")
    private boolean goldMode;

    @SerializedName("hide")
    public boolean hide;

    @SerializedName("iconUrl")
    private String iconUrl;

    @SerializedName("gid")
    private String id;

    @SerializedName("imIconUrl")
    private String imIconUrl;

    @SerializedName("isAr")
    private boolean isAr;

    @SerializedName("grayEnable")
    private boolean isBetaTest;

    @SerializedName("full")
    private boolean isFull;

    @SerializedName("hot")
    private boolean isHot;
    public boolean isMarkNotNew;

    @SerializedName("isOutterGame")
    public boolean isOutterGame;

    @SerializedName("isPopupGame")
    private boolean isPopupGame;

    @SerializedName("quickMatch")
    private boolean isSupportQuickJoin;

    @SerializedName("offline")
    private boolean isWaitingOffline;

    @SerializedName("langList")
    private List<String> langList;
    private int mColor;
    private GameInfo mGameInfo;

    @SerializedName("minCompatibleVer")
    private long minCompatibleVer;

    @SerializedName("minPlayerCount")
    private int minPlayerCount;

    @SerializedName("minSupportApp")
    private int minSupportApp;

    @SerializedName("modulerGray")
    private boolean moduleGray;
    public String moduleId;

    @SerializedName("modulerMd5")
    private String modulerMd5;

    @SerializedName("modulerUrl")
    private String modulerUrl;

    @SerializedName("modulerVer")
    private String modulerVer;

    @SerializedName("modulerVerName")
    private String modulerVerName;

    @SerializedName("modeInfo")
    private MultiModeInfo multiModeInfo;

    @SerializedName("newBottomImgUrl")
    private String newBottomImgUrl;

    @SerializedName("playCount")
    private int playCount;

    @SerializedName("popupsProportion")
    private String popupsProportion;

    @SerializedName("quickJoin")
    private boolean quickJoin;

    @SerializedName("quickNews")
    private boolean quickNews;

    @SerializedName("roomTemplate")
    private int roomTemplate;

    @SerializedName("ruleBgUrl")
    private String ruleBgUrl;

    @SerializedName("scoreType")
    private String scoreType;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)
    private int screenDire;

    @SerializedName("showForRandRoom")
    public boolean showForRandRoom;

    @SerializedName("singleGameExt")
    public SingleGameExtInfo singleGameExt;

    @SerializedName("socketType")
    private int socketType;

    @SerializedName("squareIconUrl")
    private String squareIconUrl;

    @SerializedName("subGameMode")
    private int subGameMode;

    @SerializedName("actSvga")
    private String svgaUrl;

    @SerializedName("tagUrl")
    private String tagUrl;

    @SerializedName("teamTemplate")
    private int teamTemplate;

    @SerializedName("teamTmpDynamicUrl")
    private String teamTmpDynamicUrl;

    @SerializedName("teamTmpStaticUrl")
    private String teamTmpStaticUrl;

    @SerializedName("name")
    private String title;

    @SerializedName("unit")
    private String unit;

    @Deprecated
    private String videoUrl;

    @SerializedName("voiceGameMode")
    public int voiceGameMode;

    @SerializedName("voiceType")
    private int voiceType;

    public GameDataBean() {
        this.mColor = -1;
    }

    public static GameInfo toGameInfo(@NonNull GameDataBean r2, GameInfoSource r3, int r4) {
        GameInfo r0 = r2.mGameInfo;
        if (r0 == null) goto L5;
        return r0;
    L5:
        GameInfo.Builder r5 = GameInfo.newBuilder(r3).gid(r2.getId()).gname(r2.getTitle()).desc(r2.getDesc());
        if (TextUtils.isEmpty(r2.getSquareIconUrl()) == true) goto L8;
        String r1 = r2.getSquareIconUrl();
    L9:
        GameInfo.Builder r6 = r5.iconUrl(r1);
        if (TextUtils.isEmpty(r2.getImIconUrl()) == true) goto L12;
        String r7 = r2.getImIconUrl();
    L13:
        GameInfo.Builder r8 = r6.imIconUrl(r7).bigPicUrl(r2.getBigPicUrl()).bgPicUrl(r2.getBgPicUrl()).screenDire(r2.getScreenDire()).rootTemplate(r2.getRoomTemplate()).modulerUrl(r2.getModulerUrl()).modulerMd5(r2.getModulerMd5()).modulerVer(r2.getModulerVer()).modulerVerName(r2.getModulerVerName());
        SingleGameExtInfo r9 = r2.singleGameExt;
        String r10 = "";
        if (r9 == null) goto L17;
        String r11 = r9.shareBGUrl;
        if (r11 == null) goto L17;
    L18:
        GameInfo.Builder r12 = r8.singleGameShareUrl(r11);
        SingleGameExtInfo r13 = r2.singleGameExt;
        if (r13 == null) goto L24;
        String r14 = r13.imBannerUrl;
        if (r14 == null) goto L24;
        r10 = r14;
    L24:
        GameInfo r15 = r12.singleGameIMBanner(r10).scoreType(r2.getScoreType()).gameMode(r2.getGameMode()).subGameMode(r2.getSubGameMode()).isPopupGame(r2.isPopupGame()).popupsProportion(r2.popupsProportion()).gameType(r2.getGameType()).teamTemplate(r2.getTeamTemplate()).playerCount(r2.getPlayCount()).fixing(r2.isFixing()).defLang(r2.getDefLang()).langList(r2.getLangList()).voiceType(r2.getVoiceType()).quickNews(r2.isQuickNews()).isFull(r2.isFull()).isHot(r2.isHot()).isBetaTest(r2.isBetaTest()).isWaitingOffline(r2.isWaitingOffline()).minSupportAppVersion(r2.getMinSupportApp()).multiModeInfo(r2.getMultiModeInfo()).gameLabel(r2.getGameLabel()).teamTmpDynamicUrl(r2.getTeamTmpDynamicUrl()).teamTnpStaticUrl(r2.getTeamTmpStaticUrl()).minPlayerCount(r2.getMinPlayerCount()).asNewTime(r2.getAsNewTime()).gameRule(r2.getGameRule()).gameRuleBgUrl(r2.getGameRuleBgUrl()).gamePrepareBgUrl(r2.getGamePrepareBgUrl()).goldDayStartTime(r2.getGoldDayStartTime()).goldDayEndTime(r2.getGoldDayEndTime()).goldMode(r2.isGoldMode()).quickJoin(Boolean.valueOf(r2.isQuickJoin())).socketType(r2.getSocketType()).gameRuleList(r2.getGameRules()).ruleBgUrl(r2.getRuleBgUrl()).gameBcolor(r2.getBannerImgColor()).isSupportQuickJoin(r2.isSupportQuickJoin).hide(r2.isHide()).actSvga(r2.getSvgaUrl()).moduleGray(r2.isModuleGray()).chanGameDesc(r2.getChanGameDesc()).showForRandRoom(r2.isShowForRandRoom()).voiceRoomFlag(r4).isAr(r2.isAr()).minCompatibleVer(r2.getMinCompatibleVer()).isOutterGame(r2.isOutterGame).voiceGameMode(r2.voiceGameMode).comDependGids(r2.commonPackGids).build();
        r2.mGameInfo = r15;
        return r15;
    L17:
        r11 = "";
        goto L18
    L12:
        r7 = r2.getIconUrl();
        goto L13
    L8:
        r1 = r2.getIconUrl();
        goto L9
    }

    private String transforTimeToStr(long r5) {
        long r6 = r5 / 60;
        long r2 = r6 / 60;
        long r7 = r6 % 60;
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append(":");
        if (r7 >= 10) goto L5;
        r0.append("0");
    L5:
        r0.append(r7);
        return r0.toString();
    }

    public boolean canShowNewAnim() {
        if (isHot() == true) goto L7;
        if (canShowNewTag() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.clickCount >= 3) goto L9;
        return true;
    }

    public boolean canShowNewTag() {
        if (l.K() == false) goto L5;
    L21:
        return false;
    L5:
        if (this.isMarkNotNew == true) goto L21;
        if (getAsNewTime() <= 0) goto L21;
        if (getAsNewTime() <= (s1.k() / 1000)) goto L13;
        if (s1.k() != 0) goto L21;
    L13:
        if (isFixing() == true) goto L21;
        if (isFull() == true) goto L21;
        if (isHot() == true) goto L21;
        if (isBetaTest() == true) goto L21;
        return true;
    }

    public long getAsNewTime() {
        return this.asNewTime;
    }

    public int getBannerColor() {
        if (this.mColor != (-1)) goto L6;
        this.mColor = i.c(getBannerImgColor());
    L6:
        return this.mColor;
    }

    public int getBannerColor(String r3) {
        if (this.mColor != (-1)) goto L6;
        this.mColor = i.d(getBannerImgColor(), r3);
    L6:
        return this.mColor;
    }

    public String getBannerImgColor() {
        return this.bannerImgColor;
    }

    public String getBannerImgUrl() {
        return this.bannerImgUrl;
    }

    public String getBgPicUrl() {
        return this.bgPicUrl;
    }

    public String getBigPicUrl() {
        return this.bigPicUrl;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getChanGameDesc() {
        return this.chanGameDesc;
    }

    public String getCoinsOpenTime() {
        if (this.goldDayStartTime >= 0) goto L6;
        this.goldDayStartTime = 0;
    L6:
        if (this.goldDayEndTime >= 0) goto L9;
        this.goldDayEndTime = 0;
    L9:
        if (getGoldDayStartTime() != 0) goto L15;
        if (getGoldDayEndTime() != 0) goto L15;
        return null;
    L15:
        return transforTimeToStr(getGoldDayStartTime()) + "-" + transforTimeToStr(getGoldDayEndTime());
    }

    public String getDefLang() {
        return this.defLang;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getGameAnimation() {
        return this.gameAnimation;
    }

    public String getGameBackGroundImgUrl() {
        return this.gameBackGroundImgUrl;
    }

    public GameInfo getGameInfo() {
        return this.mGameInfo;
    }

    public GameLabel getGameLabel() {
        return this.gameLabel;
    }

    public int getGameMode() {
        return this.gameMode;
    }

    public String getGamePrepareBgUrl() {
        return this.gamePrepareBgUrl;
    }

    public String getGameRule() {
        return this.gameRule;
    }

    public String getGameRuleBgUrl() {
        return this.gameRuleBgUrl;
    }

    public List<GameRule> getGameRules() {
        return this.gameRules;
    }

    public int getGameType() {
        return this.gameType;
    }

    public long getGoldDayEndTime() {
        return this.goldDayEndTime;
    }

    public long getGoldDayStartTime() {
        return this.goldDayStartTime;
    }

    public String getGoldIconUrl() {
        return this.goldIconUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getId() {
        return this.id;
    }

    public String getImIconUrl() {
        return this.imIconUrl;
    }

    public List<String> getLangList() {
        return this.langList;
    }

    public long getMinCompatibleVer() {
        return this.minCompatibleVer;
    }

    public int getMinPlayerCount() {
        return this.minPlayerCount;
    }

    public int getMinSupportApp() {
        return this.minSupportApp;
    }

    public String getModulerMd5() {
        return this.modulerMd5;
    }

    public String getModulerUrl() {
        return this.modulerUrl;
    }

    public String getModulerVer() {
        return this.modulerVer;
    }

    public String getModulerVerName() {
        return this.modulerVerName;
    }

    public MultiModeInfo getMultiModeInfo() {
        return this.multiModeInfo;
    }

    public String getNewBottomImgUrl() {
        return this.newBottomImgUrl;
    }

    public int getPlayCount() {
        return this.playCount;
    }

    public int getRoomTemplate() {
        return this.roomTemplate;
    }

    public String getRuleBgUrl() {
        return this.ruleBgUrl;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public int getScreenDire() {
        return this.screenDire;
    }

    public int getSocketType() {
        return this.socketType;
    }

    public String getSquareIconUrl() {
        return this.squareIconUrl;
    }

    public int getSubGameMode() {
        return this.subGameMode;
    }

    public String getSvgaUrl() {
        return this.svgaUrl;
    }

    public String getTagUrl() {
        return this.tagUrl;
    }

    public int getTeamTemplate() {
        return this.teamTemplate;
    }

    public String getTeamTmpDynamicUrl() {
        return this.teamTmpDynamicUrl;
    }

    public String getTeamTmpStaticUrl() {
        return this.teamTmpStaticUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnit() {
        return this.unit;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public int getVoiceGameMode() {
        return this.voiceGameMode;
    }

    public int getVoiceType() {
        return this.voiceType;
    }

    public boolean isAr() {
        return this.isAr;
    }

    public boolean isBetaTest() {
        return this.isBetaTest;
    }

    public boolean isFixing() {
        return this.fixing;
    }

    public boolean isFull() {
        return this.isFull;
    }

    public boolean isGoldMode() {
        return this.goldMode;
    }

    public boolean isHide() {
        return this.hide;
    }

    public boolean isHot() {
        return this.isHot;
    }

    public boolean isModuleGray() {
        return this.moduleGray;
    }

    public boolean isOutterGame() {
        return this.isOutterGame;
    }

    public boolean isPopupGame() {
        return this.isPopupGame;
    }

    public boolean isQuickJoin() {
        return this.quickJoin;
    }

    public boolean isQuickNews() {
        return this.quickNews;
    }

    public boolean isShowForRandRoom() {
        return this.showForRandRoom;
    }

    public boolean isSupportQuickJoin() {
        return this.isSupportQuickJoin;
    }

    public boolean isWaitingOffline() {
        return this.isWaitingOffline;
    }

    public String popupsProportion() {
        return this.popupsProportion;
    }

    public void setAsNewTime(long r1) {
        this.asNewTime = r1;
    }

    public void setBgPicUrl(String r1) {
        this.bgPicUrl = r1;
    }

    public void setBigPicUrl(String r1) {
        this.bigPicUrl = r1;
    }

    public void setGameMode(int r1) {
        this.gameMode = r1;
    }

    public void setGamePrepareBgUrl(String r1) {
        this.gamePrepareBgUrl = r1;
    }

    public void setGameRule(String r1) {
        this.gameRule = r1;
    }

    public void setGameRuleBgUrl(String r1) {
        this.gameRuleBgUrl = r1;
    }

    public void setHide(boolean r1) {
        this.hide = r1;
    }

    public void setIconUrl(String r1) {
        this.iconUrl = r1;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setImIconUrl(String r1) {
        this.imIconUrl = r1;
    }

    public void setIsOutterGame(boolean r1) {
        this.isOutterGame = r1;
    }

    public void setMinCompatibleVer(long r1) {
        this.minCompatibleVer = r1;
    }

    public void setMinPlayerCount(int r1) {
        this.minPlayerCount = r1;
    }

    public void setModuleGray(boolean r1) {
        this.moduleGray = r1;
    }

    public void setQuickJoin(boolean r1) {
        this.quickJoin = r1;
    }

    public void setShowForRandRoom(boolean r1) {
        this.showForRandRoom = r1;
    }

    public void setSquareIconUrl(String r1) {
        this.squareIconUrl = r1;
    }

    public void setSubGameMode(int r1) {
        this.subGameMode = r1;
    }

    public void setSupportQuickJoin(boolean r1) {
        this.isSupportQuickJoin = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setVideoUrl(String r1) {
        this.videoUrl = r1;
    }

    public void setVoiceGameMode(int r1) {
        this.voiceGameMode = r1;
    }
}
