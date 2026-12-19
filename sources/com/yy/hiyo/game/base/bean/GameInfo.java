package com.yy.hiyo.game.base.bean;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.gamemode.GameLabel;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.GameRule;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.rec.srv.home.GameItemStatic;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameInfo extends BasicGameInfo {
    public static final Collection<String> DEFAULT_LOCAL_ROOM_GAMES = null;
    public static final List<String> ROOM_GAME_LIST = null;
    private String actSvga;
    private long asNewTime;
    private String bgPicUrl;
    private String bigPicUrl;
    private String chanGameDesc;
    private List<String> comDependGids;
    private String defLang;
    private String desc;
    public Map<String, String> ext;
    private boolean fixing;
    private String gameBColor;
    private GameLabel gameLabel;
    private int gameMode;
    private String gamePkgName;
    private List<String> gamePkgNames;
    private String gamePrepareBgUrl;
    private String gameRule;
    private String gameRuleBgUrl;
    private List<GameRule> gameRuleList;
    private int gameType;
    private String gname;
    private long goldDayEndTime;
    private long goldDayStartTime;
    private boolean goldGame;
    private boolean goldMode;
    private boolean hide;
    private String iconUrl;
    private String imIconUrl;
    private boolean isAr;
    private boolean isBetaTest;
    private boolean isFirstPublish;
    private boolean isFull;
    private boolean isHot;
    private boolean isOutterGame;
    private boolean isPopupGame;
    private boolean isSupportQuickJoin;
    private boolean isWaitingOffline;
    private boolean keyNoteDesc;
    private List<String> langList;
    private int mImGameInviteSource;
    private int mPrecipitationSource;
    private int minPlayerCount;
    private int minSupportAppVersion;
    private MultiModeInfo multiModeInfo;
    private boolean onlyOwnerShowRadio;
    private int playerCount;
    private String popupsProportion;
    private boolean quickJoin;
    private boolean quickNews;
    private int roomTemplate;
    private String ruleBgUrl;
    private String scoreType;
    private int screenDire;
    private boolean showForRandRoom;
    private String singleGameIMBanner;
    private String singleGameShareBgUrl;
    private int socketType;
    private int subGameMode;
    private boolean supportFullScreen;
    private Map<String, String> tagMaps;
    private String tagUrl;

    @Deprecated
    private int teamTemplate;
    private String teamTmpDynamicUrl;
    private String teamTmpStaticUrl;
    private int voiceGameMode;
    private int voiceRoomFlag;
    private int voiceType;

    /* JADX INFO: renamed from: com.yy.hiyo.game.base.bean.GameInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private String actSvga;
        private long asNewTime;
        private String bgPicUrl;
        private String bigPicUrl;
        private String chanGameDesc;
        private List<String> comDependGids;
        private String defLang;
        private String desc;
        public Map<String, String> ext;
        private boolean fixing;
        GameInfoSource fromSource;
        private String gameBcolor;
        private GameLabel gameLabel;
        private int gameMode;
        private String gamePkgName;
        private List<String> gamePkgNames;
        private String gamePrepareBgUrl;
        private String gameRule;
        private String gameRuleBgUrl;
        private List<GameRule> gameRuleList;
        private int gameType;
        private String gid;
        private String gname;
        private long goldDayEndTime;
        private long goldDayStartTime;
        private boolean goldMode;
        private boolean hide;
        private String iconUrl;
        private long id;
        private String imIconUrl;
        private boolean isAr;
        private boolean isBetaTest;
        private boolean isFirstPublish;
        private boolean isFull;
        private boolean isHot;
        private boolean isOutterGame;
        private boolean isPopupGame;
        private boolean isSupportQuickJoin;
        private boolean isWaitingOffline;
        private boolean keyNoteDesc;
        private List<String> langList;
        private long minCompatibleVer;
        private int minPlayerCount;
        private int minSupportAppVersion;
        private boolean moduleGray;
        private String modulerMd5;
        private String modulerUrl;
        private String modulerVer;
        private String modulerVerName;
        private MultiModeInfo multiModeInfo;
        private String pkId;
        private int playerCount;
        private String popupsProportion;
        private boolean quickJoin;
        private boolean quickNews;
        private int roomTemplate;
        private String ruleBgUrl;
        private String scoreType;
        private int screenDire;
        private boolean showForRandRoom;
        private String singleGameIMBanner;
        private String singleGameShareBgUrl;
        private int socketType;
        private int subGameMode;
        private boolean supportFullScreen;
        private Map<String, String> tagMaps;
        private String tagUrl;
        private int teamTemplate;
        private String teamTmpDynamicUrl;
        private String teamTmpStaticUrl;
        private int voiceGameMode;
        private int voiceRoomFlag;
        private int voiceType;

        private Builder(GameInfoSource r2) {
            this.tagUrl = "";
            this.voiceRoomFlag = -1;
            this.comDependGids = new ArrayList();
            this.fromSource = r2;
        }

        /* synthetic */ Builder(GameInfoSource r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ long access$000(Builder r2) {
            return r2.id;
        }

        static /* synthetic */ long access$002(Builder r0, long r1) {
            r0.id = r1;
            return r1;
        }

        static /* synthetic */ String access$100(Builder r0) {
            return r0.gid;
        }

        static /* synthetic */ String access$1000(Builder r0) {
            return r0.modulerUrl;
        }

        static /* synthetic */ String access$1002(Builder r0, String r1) {
            r0.modulerUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$102(Builder r0, String r1) {
            r0.gid = r1;
            return r1;
        }

        static /* synthetic */ String access$1100(Builder r0) {
            return r0.modulerMd5;
        }

        static /* synthetic */ String access$1102(Builder r0, String r1) {
            r0.modulerMd5 = r1;
            return r1;
        }

        static /* synthetic */ String access$1200(Builder r0) {
            return r0.modulerVer;
        }

        static /* synthetic */ String access$1202(Builder r0, String r1) {
            r0.modulerVer = r1;
            return r1;
        }

        static /* synthetic */ String access$1300(Builder r0) {
            return r0.modulerVerName;
        }

        static /* synthetic */ String access$1302(Builder r0, String r1) {
            r0.modulerVerName = r1;
            return r1;
        }

        static /* synthetic */ String access$1400(Builder r0) {
            return r0.singleGameShareBgUrl;
        }

        static /* synthetic */ String access$1402(Builder r0, String r1) {
            r0.singleGameShareBgUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$1500(Builder r0) {
            return r0.singleGameIMBanner;
        }

        static /* synthetic */ String access$1502(Builder r0, String r1) {
            r0.singleGameIMBanner = r1;
            return r1;
        }

        static /* synthetic */ String access$1600(Builder r0) {
            return r0.scoreType;
        }

        static /* synthetic */ String access$1602(Builder r0, String r1) {
            r0.scoreType = r1;
            return r1;
        }

        static /* synthetic */ int access$1700(Builder r0) {
            return r0.gameMode;
        }

        static /* synthetic */ int access$1702(Builder r0, int r1) {
            r0.gameMode = r1;
            return r1;
        }

        static /* synthetic */ int access$1800(Builder r0) {
            return r0.subGameMode;
        }

        static /* synthetic */ int access$1802(Builder r0, int r1) {
            r0.subGameMode = r1;
            return r1;
        }

        static /* synthetic */ boolean access$1900(Builder r0) {
            return r0.isPopupGame;
        }

        static /* synthetic */ boolean access$1902(Builder r0, boolean r1) {
            r0.isPopupGame = r1;
            return r1;
        }

        static /* synthetic */ String access$200(Builder r0) {
            return r0.gname;
        }

        static /* synthetic */ String access$2000(Builder r0) {
            return r0.popupsProportion;
        }

        static /* synthetic */ String access$2002(Builder r0, String r1) {
            r0.popupsProportion = r1;
            return r1;
        }

        static /* synthetic */ String access$202(Builder r0, String r1) {
            r0.gname = r1;
            return r1;
        }

        static /* synthetic */ int access$2100(Builder r0) {
            return r0.gameType;
        }

        static /* synthetic */ int access$2102(Builder r0, int r1) {
            r0.gameType = r1;
            return r1;
        }

        static /* synthetic */ int access$2200(Builder r0) {
            return r0.teamTemplate;
        }

        static /* synthetic */ int access$2202(Builder r0, int r1) {
            r0.teamTemplate = r1;
            return r1;
        }

        static /* synthetic */ int access$2300(Builder r0) {
            return r0.playerCount;
        }

        static /* synthetic */ int access$2302(Builder r0, int r1) {
            r0.playerCount = r1;
            return r1;
        }

        static /* synthetic */ boolean access$2400(Builder r0) {
            return r0.fixing;
        }

        static /* synthetic */ boolean access$2402(Builder r0, boolean r1) {
            r0.fixing = r1;
            return r1;
        }

        static /* synthetic */ String access$2500(Builder r0) {
            return r0.defLang;
        }

        static /* synthetic */ String access$2502(Builder r0, String r1) {
            r0.defLang = r1;
            return r1;
        }

        static /* synthetic */ List access$2600(Builder r0) {
            return r0.langList;
        }

        static /* synthetic */ List access$2602(Builder r0, List r1) {
            r0.langList = r1;
            return r1;
        }

        static /* synthetic */ int access$2700(Builder r0) {
            return r0.voiceType;
        }

        static /* synthetic */ int access$2702(Builder r0, int r1) {
            r0.voiceType = r1;
            return r1;
        }

        static /* synthetic */ boolean access$2800(Builder r0) {
            return r0.quickNews;
        }

        static /* synthetic */ boolean access$2802(Builder r0, boolean r1) {
            r0.quickNews = r1;
            return r1;
        }

        static /* synthetic */ boolean access$2900(Builder r0) {
            return r0.isFull;
        }

        static /* synthetic */ boolean access$2902(Builder r0, boolean r1) {
            r0.isFull = r1;
            return r1;
        }

        static /* synthetic */ String access$300(Builder r0) {
            return r0.desc;
        }

        static /* synthetic */ boolean access$3000(Builder r0) {
            return r0.isHot;
        }

        static /* synthetic */ boolean access$3002(Builder r0, boolean r1) {
            r0.isHot = r1;
            return r1;
        }

        static /* synthetic */ String access$302(Builder r0, String r1) {
            r0.desc = r1;
            return r1;
        }

        static /* synthetic */ boolean access$3100(Builder r0) {
            return r0.isWaitingOffline;
        }

        static /* synthetic */ boolean access$3102(Builder r0, boolean r1) {
            r0.isWaitingOffline = r1;
            return r1;
        }

        static /* synthetic */ boolean access$3200(Builder r0) {
            return r0.isBetaTest;
        }

        static /* synthetic */ boolean access$3202(Builder r0, boolean r1) {
            r0.isBetaTest = r1;
            return r1;
        }

        static /* synthetic */ int access$3300(Builder r0) {
            return r0.minSupportAppVersion;
        }

        static /* synthetic */ int access$3302(Builder r0, int r1) {
            r0.minSupportAppVersion = r1;
            return r1;
        }

        static /* synthetic */ MultiModeInfo access$3400(Builder r0) {
            return r0.multiModeInfo;
        }

        static /* synthetic */ MultiModeInfo access$3402(Builder r0, MultiModeInfo r1) {
            r0.multiModeInfo = r1;
            return r1;
        }

        static /* synthetic */ GameLabel access$3500(Builder r0) {
            return r0.gameLabel;
        }

        static /* synthetic */ GameLabel access$3502(Builder r0, GameLabel r1) {
            r0.gameLabel = r1;
            return r1;
        }

        static /* synthetic */ String access$3600(Builder r0) {
            return r0.teamTmpDynamicUrl;
        }

        static /* synthetic */ String access$3602(Builder r0, String r1) {
            r0.teamTmpDynamicUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$3700(Builder r0) {
            return r0.teamTmpStaticUrl;
        }

        static /* synthetic */ String access$3702(Builder r0, String r1) {
            r0.teamTmpStaticUrl = r1;
            return r1;
        }

        static /* synthetic */ int access$3800(Builder r0) {
            return r0.minPlayerCount;
        }

        static /* synthetic */ int access$3802(Builder r0, int r1) {
            r0.minPlayerCount = r1;
            return r1;
        }

        static /* synthetic */ long access$3900(Builder r2) {
            return r2.asNewTime;
        }

        static /* synthetic */ long access$3902(Builder r0, long r1) {
            r0.asNewTime = r1;
            return r1;
        }

        static /* synthetic */ String access$400(Builder r0) {
            return r0.iconUrl;
        }

        static /* synthetic */ String access$4000(Builder r0) {
            return r0.gameRule;
        }

        static /* synthetic */ String access$4002(Builder r0, String r1) {
            r0.gameRule = r1;
            return r1;
        }

        static /* synthetic */ String access$402(Builder r0, String r1) {
            r0.iconUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$4100(Builder r0) {
            return r0.gameRuleBgUrl;
        }

        static /* synthetic */ String access$4102(Builder r0, String r1) {
            r0.gameRuleBgUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$4200(Builder r0) {
            return r0.gamePrepareBgUrl;
        }

        static /* synthetic */ String access$4202(Builder r0, String r1) {
            r0.gamePrepareBgUrl = r1;
            return r1;
        }

        static /* synthetic */ boolean access$4300(Builder r0) {
            return r0.hide;
        }

        static /* synthetic */ boolean access$4302(Builder r0, boolean r1) {
            r0.hide = r1;
            return r1;
        }

        static /* synthetic */ long access$4400(Builder r2) {
            return r2.goldDayStartTime;
        }

        static /* synthetic */ long access$4402(Builder r0, long r1) {
            r0.goldDayStartTime = r1;
            return r1;
        }

        static /* synthetic */ long access$4500(Builder r2) {
            return r2.goldDayEndTime;
        }

        static /* synthetic */ long access$4502(Builder r0, long r1) {
            r0.goldDayEndTime = r1;
            return r1;
        }

        static /* synthetic */ boolean access$4600(Builder r0) {
            return r0.goldMode;
        }

        static /* synthetic */ boolean access$4602(Builder r0, boolean r1) {
            r0.goldMode = r1;
            return r1;
        }

        static /* synthetic */ boolean access$4700(Builder r0) {
            return r0.quickJoin;
        }

        static /* synthetic */ boolean access$4702(Builder r0, boolean r1) {
            r0.quickJoin = r1;
            return r1;
        }

        static /* synthetic */ int access$4800(Builder r0) {
            return r0.socketType;
        }

        static /* synthetic */ int access$4802(Builder r0, int r1) {
            r0.socketType = r1;
            return r1;
        }

        static /* synthetic */ String access$4900(Builder r0) {
            return r0.ruleBgUrl;
        }

        static /* synthetic */ String access$4902(Builder r0, String r1) {
            r0.ruleBgUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$500(Builder r0) {
            return r0.imIconUrl;
        }

        static /* synthetic */ List access$5000(Builder r0) {
            return r0.gameRuleList;
        }

        static /* synthetic */ List access$5002(Builder r0, List r1) {
            r0.gameRuleList = r1;
            return r1;
        }

        static /* synthetic */ String access$502(Builder r0, String r1) {
            r0.imIconUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$5100(Builder r0) {
            return r0.gameBcolor;
        }

        static /* synthetic */ String access$5102(Builder r0, String r1) {
            r0.gameBcolor = r1;
            return r1;
        }

        static /* synthetic */ String access$5200(Builder r0) {
            return r0.actSvga;
        }

        static /* synthetic */ String access$5202(Builder r0, String r1) {
            r0.actSvga = r1;
            return r1;
        }

        static /* synthetic */ boolean access$5300(Builder r0) {
            return r0.isSupportQuickJoin;
        }

        static /* synthetic */ boolean access$5302(Builder r0, boolean r1) {
            r0.isSupportQuickJoin = r1;
            return r1;
        }

        static /* synthetic */ boolean access$5400(Builder r0) {
            return r0.moduleGray;
        }

        static /* synthetic */ boolean access$5402(Builder r0, boolean r1) {
            r0.moduleGray = r1;
            return r1;
        }

        static /* synthetic */ String access$5500(Builder r0) {
            return r0.chanGameDesc;
        }

        static /* synthetic */ String access$5502(Builder r0, String r1) {
            r0.chanGameDesc = r1;
            return r1;
        }

        static /* synthetic */ boolean access$5600(Builder r0) {
            return r0.showForRandRoom;
        }

        static /* synthetic */ boolean access$5602(Builder r0, boolean r1) {
            r0.showForRandRoom = r1;
            return r1;
        }

        static /* synthetic */ String access$5700(Builder r0) {
            return r0.tagUrl;
        }

        static /* synthetic */ String access$5702(Builder r0, String r1) {
            r0.tagUrl = r1;
            return r1;
        }

        static /* synthetic */ Map access$5800(Builder r0) {
            return r0.tagMaps;
        }

        static /* synthetic */ Map access$5802(Builder r0, Map r1) {
            r0.tagMaps = r1;
            return r1;
        }

        static /* synthetic */ boolean access$5900(Builder r0) {
            return r0.keyNoteDesc;
        }

        static /* synthetic */ boolean access$5902(Builder r0, boolean r1) {
            r0.keyNoteDesc = r1;
            return r1;
        }

        static /* synthetic */ String access$600(Builder r0) {
            return r0.bigPicUrl;
        }

        static /* synthetic */ boolean access$6000(Builder r0) {
            return r0.isAr;
        }

        static /* synthetic */ boolean access$6002(Builder r0, boolean r1) {
            r0.isAr = r1;
            return r1;
        }

        static /* synthetic */ String access$602(Builder r0, String r1) {
            r0.bigPicUrl = r1;
            return r1;
        }

        static /* synthetic */ String access$6100(Builder r0) {
            return r0.gamePkgName;
        }

        static /* synthetic */ String access$6102(Builder r0, String r1) {
            r0.gamePkgName = r1;
            return r1;
        }

        static /* synthetic */ List access$6200(Builder r0) {
            return r0.gamePkgNames;
        }

        static /* synthetic */ List access$6202(Builder r0, List r1) {
            r0.gamePkgNames = r1;
            return r1;
        }

        static /* synthetic */ boolean access$6300(Builder r0) {
            return r0.supportFullScreen;
        }

        static /* synthetic */ boolean access$6302(Builder r0, boolean r1) {
            r0.supportFullScreen = r1;
            return r1;
        }

        static /* synthetic */ boolean access$6400(Builder r0) {
            return r0.isFirstPublish;
        }

        static /* synthetic */ long access$6500(Builder r2) {
            return r2.minCompatibleVer;
        }

        static /* synthetic */ long access$6502(Builder r0, long r1) {
            r0.minCompatibleVer = r1;
            return r1;
        }

        static /* synthetic */ int access$6600(Builder r0) {
            return r0.voiceRoomFlag;
        }

        static /* synthetic */ int access$6602(Builder r0, int r1) {
            r0.voiceRoomFlag = r1;
            return r1;
        }

        static /* synthetic */ boolean access$6700(Builder r0) {
            return r0.isOutterGame;
        }

        static /* synthetic */ boolean access$6702(Builder r0, boolean r1) {
            r0.isOutterGame = r1;
            return r1;
        }

        static /* synthetic */ int access$6800(Builder r0) {
            return r0.voiceGameMode;
        }

        static /* synthetic */ int access$6802(Builder r0, int r1) {
            r0.voiceGameMode = r1;
            return r1;
        }

        static /* synthetic */ List access$6900(Builder r0) {
            return r0.comDependGids;
        }

        static /* synthetic */ List access$6902(Builder r0, List r1) {
            r0.comDependGids = r1;
            return r1;
        }

        static /* synthetic */ String access$700(Builder r0) {
            return r0.bgPicUrl;
        }

        static /* synthetic */ String access$702(Builder r0, String r1) {
            r0.bgPicUrl = r1;
            return r1;
        }

        static /* synthetic */ int access$800(Builder r0) {
            return r0.screenDire;
        }

        static /* synthetic */ int access$802(Builder r0, int r1) {
            r0.screenDire = r1;
            return r1;
        }

        static /* synthetic */ int access$900(Builder r0) {
            return r0.roomTemplate;
        }

        static /* synthetic */ int access$902(Builder r0, int r1) {
            r0.roomTemplate = r1;
            return r1;
        }

        public Builder actSvga(String r1) {
            this.actSvga = r1;
            return this;
        }

        public Builder asNewTime(long r1) {
            this.asNewTime = r1;
            return this;
        }

        public Builder bgPicUrl(String r1) {
            this.bgPicUrl = r1;
            return this;
        }

        public Builder bigPicUrl(String r1) {
            this.bigPicUrl = r1;
            return this;
        }

        public GameInfo build() {
            return new GameInfo(this, null);
        }

        public Builder chanGameDesc(String r1) {
            this.chanGameDesc = r1;
            return this;
        }

        public Builder comDependGids(List<String> r1) {
            this.comDependGids = r1;
            return this;
        }

        public Builder defLang(String r1) {
            this.defLang = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder ext(Map<String, String> r1) {
            this.ext = r1;
            return this;
        }

        public Builder fixing(boolean r1) {
            this.fixing = r1;
            return this;
        }

        public Builder gameBcolor(String r1) {
            this.gameBcolor = r1;
            return this;
        }

        public Builder gameLabel(GameLabel r1) {
            this.gameLabel = r1;
            return this;
        }

        public Builder gameMode(int r1) {
            this.gameMode = r1;
            return this;
        }

        public Builder gamePkgName(String r1) {
            this.gamePkgName = r1;
            return this;
        }

        public Builder gamePkgNames(List<String> r1) {
            this.gamePkgNames = r1;
            return this;
        }

        public Builder gamePrepareBgUrl(String r1) {
            this.gamePrepareBgUrl = r1;
            return this;
        }

        public Builder gameRule(String r1) {
            this.gameRule = r1;
            return this;
        }

        public Builder gameRuleBgUrl(String r1) {
            this.gameRuleBgUrl = r1;
            return this;
        }

        public Builder gameRuleList(List<GameRule> r1) {
            this.gameRuleList = r1;
            return this;
        }

        public Builder gameType(int r1) {
            this.gameType = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder gname(String r1) {
            this.gname = r1;
            return this;
        }

        public Builder goldDayEndTime(long r1) {
            this.goldDayEndTime = r1;
            return this;
        }

        public Builder goldDayStartTime(long r1) {
            this.goldDayStartTime = r1;
            return this;
        }

        public Builder goldMode(boolean r1) {
            this.goldMode = r1;
            return this;
        }

        public Builder hide(boolean r1) {
            this.hide = r1;
            return this;
        }

        public Builder iconUrl(String r1) {
            this.iconUrl = r1;
            return this;
        }

        public Builder id(long r1) {
            this.id = r1;
            return this;
        }

        public Builder imIconUrl(String r1) {
            this.imIconUrl = r1;
            return this;
        }

        public Builder isAr(boolean r1) {
            this.isAr = r1;
            return this;
        }

        public Builder isBetaTest(boolean r1) {
            this.isBetaTest = r1;
            return this;
        }

        public Builder isFirstPublish(boolean r1) {
            this.isFirstPublish = r1;
            return this;
        }

        public Builder isFull(boolean r1) {
            this.isFull = r1;
            return this;
        }

        public Builder isHot(boolean r1) {
            this.isHot = r1;
            return this;
        }

        public Builder isOutterGame(boolean r1) {
            this.isOutterGame = r1;
            return this;
        }

        public Builder isPopupGame(boolean r1) {
            this.isPopupGame = r1;
            return this;
        }

        public Builder isSupportQuickJoin(boolean r1) {
            this.isSupportQuickJoin = r1;
            return this;
        }

        public Builder isWaitingOffline(boolean r1) {
            this.isWaitingOffline = r1;
            return this;
        }

        public Builder keyNoteDesc(boolean r1) {
            this.keyNoteDesc = r1;
            return this;
        }

        public Builder langList(List<String> r1) {
            this.langList = r1;
            return this;
        }

        public Builder minCompatibleVer(long r1) {
            this.minCompatibleVer = r1;
            return this;
        }

        public Builder minPlayerCount(int r1) {
            this.minPlayerCount = r1;
            return this;
        }

        public Builder minSupportAppVersion(int r1) {
            this.minSupportAppVersion = r1;
            return this;
        }

        public Builder moduleGray(boolean r1) {
            this.moduleGray = r1;
            return this;
        }

        public Builder modulerMd5(String r1) {
            this.modulerMd5 = r1;
            return this;
        }

        public Builder modulerUrl(String r1) {
            this.modulerUrl = r1;
            return this;
        }

        public Builder modulerVer(String r1) {
            this.modulerVer = r1;
            return this;
        }

        public Builder modulerVerName(String r1) {
            this.modulerVerName = r1;
            return this;
        }

        public Builder multiModeInfo(MultiModeInfo r1) {
            this.multiModeInfo = r1;
            return this;
        }

        public Builder playerCount(int r1) {
            this.playerCount = r1;
            return this;
        }

        public Builder popupsProportion(String r1) {
            this.popupsProportion = r1;
            return this;
        }

        public Builder quickJoin(Boolean r1) {
            this.quickJoin = r1.booleanValue();
            return this;
        }

        public Builder quickNews(boolean r1) {
            this.quickNews = r1;
            return this;
        }

        public Builder rootTemplate(int r1) {
            this.roomTemplate = r1;
            return this;
        }

        public Builder ruleBgUrl(String r1) {
            this.ruleBgUrl = r1;
            return this;
        }

        public Builder scoreType(String r1) {
            this.scoreType = r1;
            return this;
        }

        public Builder screenDire(int r1) {
            this.screenDire = r1;
            return this;
        }

        public Builder showForRandRoom(boolean r1) {
            this.showForRandRoom = r1;
            return this;
        }

        public Builder singleGameIMBanner(String r1) {
            this.singleGameIMBanner = r1;
            return this;
        }

        public Builder singleGameShareUrl(String r1) {
            this.singleGameShareBgUrl = r1;
            return this;
        }

        public Builder socketType(int r1) {
            this.socketType = r1;
            return this;
        }

        public Builder subGameMode(int r1) {
            this.subGameMode = r1;
            return this;
        }

        public Builder supportFullScreen(boolean r1) {
            this.supportFullScreen = r1;
            return this;
        }

        public Builder tagMaps(Map<String, String> r1) {
            this.tagMaps = r1;
            return this;
        }

        public Builder tagUrl(String r1) {
            this.tagUrl = r1;
            return this;
        }

        public Builder teamTemplate(int r1) {
            this.teamTemplate = r1;
            return this;
        }

        public Builder teamTmpDynamicUrl(String r1) {
            this.teamTmpDynamicUrl = r1;
            return this;
        }

        public Builder teamTnpStaticUrl(String r1) {
            this.teamTmpStaticUrl = r1;
            return this;
        }

        public Builder voiceGameMode(int r1) {
            this.voiceGameMode = r1;
            return this;
        }

        public Builder voiceRoomFlag(int r1) {
            this.voiceRoomFlag = r1;
            return this;
        }

        public Builder voiceType(int r1) {
            this.voiceType = r1;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SubGameMode {
    }

    static {
        DEFAULT_LOCAL_ROOM_GAMES = Arrays.asList(new String[]{"chat", "ktv", "multivideo", "radio", "micup", "pickme", "dayingjia", "MLBB", "sharescreen"});
        ROOM_GAME_LIST = Arrays.asList(new String[]{"pickme", "micup", "nihuawocai_yn", "yangyangxiaochu", "baijiale_yn"});
    }

    private GameInfo(Builder r2) {
        super(r2.fromSource);
        this.singleGameShareBgUrl = "";
        this.singleGameIMBanner = "";
        this.tagUrl = "";
        this.voiceRoomFlag = -1;
        this.comDependGids = new ArrayList();
        updateInfo(r2);
    }

    /* synthetic */ GameInfo(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    private static void checkComDepenGidsReport(Builder r3) {
        if (g.f == true) goto L5;
        return;
    L5:
        if (Builder.access$1700(r3) == 6) goto L7;
        return;
    L7:
        if (Builder.access$2100(r3) == 4) goto L9;
        return;
    L9:
        if (r.f(Builder.access$6900(r3)) == false) goto L15;
        m.d("GameInfo", "invoke stack: %s", new Object[]{Log.getStackTraceString(new Throwable("GameInfo config Error, place check!"))});
        return;
    }

    public static boolean isLocalGamePlugin(GameInfo r2) {
        if (r2 != null) goto L4;
    L10:
        return false;
    L4:
        if (DEFAULT_LOCAL_ROOM_GAMES.contains(r2.gid) == false) goto L6;
    L9:
        return true;
    L6:
        if (r2.isOutterGame == true) goto L9;
        if (r2.voiceGameMode <= 0) goto L10;
        goto L9
    }

    public static boolean isLocalGamePlugin(GameItemStatic r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (DEFAULT_LOCAL_ROOM_GAMES.contains(r3.GID) == false) goto L7;
    L10:
        return true;
    L7:
        if (r3.IsOutterGame.booleanValue() == true) goto L10;
        if (r3.net_ihago_rec_srv_home_VoiceGameMode.intValue() > 0) goto L10;
        return false;
    }

    public static boolean isNewGameLoadSupport(GameInfo r1) {
        if (r1.isWebIndineGame() == false) goto L5;
    L10:
        return true;
    L5:
        if (r1.isPkGame() == true) goto L10;
        if (r1.isIndineGame() == true) goto L10;
        return false;
    }

    public static boolean isSupportRoomGame(GameInfo r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.getGameMode() != 8) goto L6;
        return true;
    }

    public static boolean isUnnecessaryDownload(GameInfo r1) {
        return "secretcall".equals(r1.gid);
    }

    public static Builder newBuilder(GameInfo r3) {
        Builder r0 = new Builder(r3.fromSource, null);
        Builder.access$102(r0, r3.getGid());
        Builder.access$002(r0, r3.getId());
        Builder.access$202(r0, r3.getGname());
        Builder.access$302(r0, r3.getDesc());
        Builder.access$402(r0, r3.getIconUrl());
        Builder.access$502(r0, r3.getImIconUrl());
        Builder.access$602(r0, r3.getBigPicUrl());
        Builder.access$702(r0, r3.getBgPicUrl());
        Builder.access$802(r0, r3.getScreenDire());
        Builder.access$902(r0, r3.getRoomTemplate());
        Builder.access$1002(r0, r3.getModulerUrl());
        Builder.access$1102(r0, r3.getModulerMd5());
        Builder.access$1202(r0, r3.getModulerVer());
        Builder.access$1302(r0, r3.getModulerVerName());
        Builder.access$1402(r0, r3.getSingleGameShareBgUrl());
        Builder.access$1502(r0, r3.getSingleGameIMBanner());
        Builder.access$1602(r0, r3.getScoreType());
        Builder.access$1702(r0, r3.getGameMode());
        Builder.access$1802(r0, r3.getSubGameMode());
        Builder.access$1902(r0, r3.isPopupGame());
        Builder.access$2002(r0, r3.popupsProportion());
        Builder.access$2102(r0, r3.getGameType());
        Builder.access$2202(r0, r3.getTeamTemplate());
        Builder.access$2302(r0, r3.getPlayerCount());
        Builder.access$2402(r0, r3.isFixing());
        Builder.access$2602(r0, r3.getLangList());
        Builder.access$2502(r0, r3.getDefLang());
        Builder.access$2702(r0, r3.getVoiceType());
        Builder.access$2802(r0, r3.isQuickNews());
        r0.ext = r3.getExt();
        Builder.access$2902(r0, r3.isFull());
        Builder.access$3002(r0, r3.isHot());
        Builder.access$3102(r0, r3.isWaitingOffline());
        Builder.access$3202(r0, r3.isBetaTest());
        Builder.access$3302(r0, r3.getMinSupportAppVersion());
        Builder.access$3402(r0, r3.multiModeInfo);
        Builder.access$3502(r0, r3.gameLabel);
        Builder.access$3602(r0, r3.teamTmpDynamicUrl);
        Builder.access$3702(r0, r3.teamTmpStaticUrl);
        Builder.access$3802(r0, r3.minPlayerCount);
        Builder.access$3902(r0, r3.asNewTime);
        Builder.access$4002(r0, r3.gameRule);
        Builder.access$4102(r0, r3.gameRuleBgUrl);
        Builder.access$4202(r0, r3.gamePrepareBgUrl);
        Builder.access$4302(r0, r3.hide);
        Builder.access$4702(r0, r3.quickJoin);
        Builder.access$4402(r0, r3.goldDayStartTime);
        Builder.access$4502(r0, r3.goldDayEndTime);
        Builder.access$4602(r0, r3.goldMode);
        Builder.access$5002(r0, r3.gameRuleList);
        Builder.access$5102(r0, r3.gameBColor);
        Builder.access$4902(r0, r3.ruleBgUrl);
        Builder.access$5202(r0, r3.actSvga);
        Builder.access$5302(r0, r3.isSupportQuickJoin);
        Builder.access$5402(r0, r3.moduleGray);
        Builder.access$5502(r0, r3.chanGameDesc);
        Builder.access$4802(r0, r3.socketType);
        Builder.access$5602(r0, r3.showForRandRoom);
        Builder.access$5702(r0, r3.tagUrl);
        Builder.access$5802(r0, r3.tagMaps);
        Builder.access$5902(r0, r3.keyNoteDesc);
        Builder.access$6002(r0, r3.isAr);
        Builder.access$6302(r0, r3.supportFullScreen);
        Builder.access$6102(r0, r3.gamePkgName);
        Builder.access$6202(r0, r3.gamePkgNames);
        Builder.access$6502(r0, r3.minCompatibleVer);
        Builder.access$6602(r0, r3.voiceRoomFlag);
        Builder.access$6702(r0, r3.isOutterGame);
        Builder.access$6802(r0, r3.voiceGameMode);
        Builder.access$6902(r0, r3.comDependGids);
        checkComDepenGidsReport(r0);
        return r0;
    }

    public static Builder newBuilder(GameInfoSource r2) {
        Builder r0 = new Builder(r2, null);
        checkComDepenGidsReport(r0);
        return r0;
    }

    public long getAsNewTime() {
        return this.asNewTime;
    }

    public String getBgPicUrl() {
        return this.bgPicUrl;
    }

    public String getBigPicUrl() {
        return this.bigPicUrl;
    }

    public String getChanGameDesc() {
        return this.chanGameDesc;
    }

    public List<String> getComDependGids() {
        return this.comDependGids;
    }

    public String getDefLang() {
        return this.defLang;
    }

    public String getDesc() {
        return this.desc;
    }

    public Map<String, String> getExt() {
        return this.ext;
    }

    public String getGameBColor() {
        return this.gameBColor;
    }

    public GameLabel getGameLabel() {
        return this.gameLabel;
    }

    public int getGameMode() {
        return this.gameMode;
    }

    public String getGamePkgName() {
        return this.gamePkgName;
    }

    public List<String> getGamePkgNames() {
        return this.gamePkgNames;
    }

    public String getGamePrepareBgUrl() {
        return this.gamePrepareBgUrl;
    }

    public List<GameRule> getGameRuleList() {
        return this.gameRuleList;
    }

    public int getGameType() {
        return this.gameType;
    }

    @Override // com.yy.hiyo.game.base.bean.BasicGameInfo
    public String getGid() {
        return this.gid;
    }

    public String getGname() {
        return this.gname;
    }

    public long getGoldDayEndTime() {
        return this.goldDayEndTime;
    }

    public long getGoldDayStartTime() {
        return this.goldDayStartTime;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public int getImGameInviteSource() {
        return this.mImGameInviteSource;
    }

    public String getImIconUrl() {
        return this.imIconUrl;
    }

    public boolean getIsOutterGame() {
        return this.isOutterGame;
    }

    @Nullable
    public String getJumpUri() {
        Map<String, String> r0 = this.ext;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get("jumpUri");
    }

    public List<String> getLangList() {
        return this.langList;
    }

    public int getMinPlayerCount() {
        return this.minPlayerCount;
    }

    public int getMinSupportAppVersion() {
        return this.minSupportAppVersion;
    }

    public MultiModeInfo getMultiModeInfo() {
        return this.multiModeInfo;
    }

    public List<Integer> getMutiModeIdList() {
        ArrayList r0 = new ArrayList();
        MultiModeInfo r1 = this.multiModeInfo;
        if (r1 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r1.getModeList() == null) goto L10;
        Iterator<GameModeInfo> r2 = this.multiModeInfo.getModeList().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r0.add(Integer.valueOf(r2.next().getId()));
        goto L8
    }

    public int getPlayerCount() {
        return this.playerCount;
    }

    public int getPrecipitationSource() {
        return this.mPrecipitationSource;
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

    public String getSingleGameIMBanner() {
        return this.singleGameIMBanner;
    }

    public String getSingleGameShareBgUrl() {
        return this.singleGameShareBgUrl;
    }

    public int getSocketType() {
        return this.socketType;
    }

    public int getSubGameMode() {
        return this.subGameMode;
    }

    public Map<String, String> getTagMaps() {
        return this.tagMaps;
    }

    public String getTagUrl() {
        return this.tagUrl;
    }

    @Deprecated
    public int getTeamTemplate() {
        return this.teamTemplate;
    }

    public String getTeamTmpDynamicUrl() {
        return this.teamTmpDynamicUrl;
    }

    public String getTeamTmpStaticUrl() {
        return this.teamTmpStaticUrl;
    }

    public int getVoiceGameMode() {
        return this.voiceGameMode;
    }

    public int getVoiceRoomFlag() {
        return this.voiceRoomFlag;
    }

    public int getVoiceType() {
        return this.voiceType;
    }

    public boolean is3DParty() {
        if (this.gameMode != 12) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isARGame() {
        return this.isAr;
    }

    public boolean isBetaTest() {
        return this.isBetaTest;
    }

    public boolean isCloudGame() {
        if (this.gameType != 100) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isFirstPublish() {
        return this.isFirstPublish;
    }

    public boolean isFixing() {
        return this.fixing;
    }

    public boolean isFull() {
        return this.isFull;
    }

    public boolean isGameIdEquals(GameInfo r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (TextUtils.isEmpty(this.gid) == true) goto L6;
        return this.gid.equals(r2.getGid());
    }

    public boolean isGoldGame() {
        return this.goldGame;
    }

    public boolean isGoldMode() {
        return this.goldMode;
    }

    public boolean isHide() {
        return this.hide;
    }

    public boolean isHorizontalScreen() {
        if (this.screenDire != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isHot() {
        return this.isHot;
    }

    public boolean isIndineGame() {
        if (this.gameMode != 6) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isJSGame() {
        int r0 = this.gameType;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean isKTV3dParty() {
        if (is3DParty() == true) goto L5;
    L7:
        return false;
    L5:
        if (p1.k(this.gid, "ktv_3d") == false) goto L7;
        return true;
    }

    public boolean isKeyNoteDesc() {
        return this.keyNoteDesc;
    }

    public boolean isLiveCloudGame() {
        if (this.voiceGameMode == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isNeedResourceUrl() {
        if (isWebGame() == false) goto L5;
    L8:
        return true;
    L5:
        if (isUnityGame() == true) goto L8;
        return false;
    }

    public boolean isOnlyOwnerShowRadio() {
        return this.onlyOwnerShowRadio;
    }

    public boolean isPkGame() {
        if (this.gameMode == 1) goto L7;
        return false;
    L7:
        return true;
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

    public boolean isRoomAssistGame() {
        if (this.subGameMode != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isRoomBocaiGame() {
        if (this.subGameMode != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isRoomCheesGame() {
        if (1 == this.subGameMode) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isShowForRandRoom() {
        return this.showForRandRoom;
    }

    public boolean isSupportComden() {
        return isUnityGame();
    }

    public boolean isSupportFullScreen() {
        return this.supportFullScreen;
    }

    public boolean isUnityGame() {
        if (this.gameType != 4) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isWaitingOffline() {
        return this.isWaitingOffline;
    }

    public boolean isWebGame() {
        if (this.gameMode != 9) goto L5;
    L8:
        return true;
    L5:
        if (this.gameType == 2) goto L8;
        return false;
    }

    public boolean isWebIndineGame() {
        if (this.gameMode == 9) goto L5;
    L9:
        return false;
    L5:
        if (this.gameType != 2) goto L9;
        if (this.isPopupGame == true) goto L9;
        return true;
    }

    public boolean isWorldFightingGame() {
        return "wangguojizhan_yuyinfang".equals(this.gid);
    }

    public String popupsProportion() {
        return this.popupsProportion;
    }

    public void setExt(Map<String, String> r1) {
        this.ext = r1;
    }

    public void setFull(boolean r1) {
        this.isFull = r1;
    }

    public void setGameLabel(GameLabel r1) {
        this.gameLabel = r1;
    }

    public void setGameRuleList(List<GameRule> r1) {
        this.gameRuleList = r1;
    }

    public void setGoldGame(boolean r1) {
        this.goldGame = r1;
    }

    public void setGoldMode(boolean r1) {
        this.goldMode = r1;
    }

    public void setHide(boolean r1) {
        this.hide = r1;
    }

    public void setHot(boolean r1) {
        this.isHot = r1;
    }

    public void setImGameInviteSource(int r1) {
        this.mImGameInviteSource = r1;
    }

    public void setIsOutterGame(boolean r1) {
        this.isOutterGame = r1;
    }

    public void setOnlyOwnerShowRadio(boolean r1) {
        this.onlyOwnerShowRadio = r1;
    }

    public void setPrecipitationSource(int r1) {
        this.mPrecipitationSource = r1;
    }

    public void setRuleBgUrl(String r1) {
        this.ruleBgUrl = r1;
    }

    public void setScreenDir(int r1) {
        this.screenDire = r1;
    }

    public void setShowForRandRoom(boolean r1) {
        this.showForRandRoom = r1;
    }

    public void setTagUrl(String r1) {
        this.tagUrl = r1;
    }

    public void setVoiceGameMode(int r1) {
        this.voiceGameMode = r1;
    }

    public void setVoiceRoomFlag(int r1) {
        this.voiceRoomFlag = r1;
    }

    public String toString() {
        if (g.f == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("GameInfo{hashCode='");
        r0.append(hashCode());
        r0.append('\'');
        r0.append("gid='");
        r0.append(this.gid);
        r0.append('\'');
        r0.append(", gname='");
        r0.append(this.gname);
        r0.append('\'');
        r0.append(", desc='");
        r0.append(this.desc);
        r0.append('\'');
        r0.append(", iconUrl='");
        r0.append(this.iconUrl);
        r0.append('\'');
        r0.append(", imIconUrl='");
        r0.append(this.imIconUrl);
        r0.append('\'');
        r0.append(", gameMode='");
        r0.append(this.gameMode);
        r0.append('\'');
        r0.append(", subgameMode='");
        r0.append(this.subGameMode);
        r0.append('\'');
        r0.append(", screenDire=");
        r0.append(this.screenDire);
        r0.append(", roomTemplate=");
        r0.append(this.roomTemplate);
        r0.append(", modulerUrl='");
        r0.append(this.modulerUrl);
        r0.append('\'');
        r0.append(", modulerMd5='");
        r0.append(this.modulerMd5);
        r0.append('\'');
        r0.append(", modulerVer='");
        r0.append(this.modulerVer);
        r0.append('\'');
        r0.append(", modulerVerName='");
        r0.append(this.modulerVerName);
        r0.append('\'');
        r0.append(", singleGameShareBgUrl='");
        r0.append(this.singleGameShareBgUrl);
        r0.append('\'');
        r0.append(", singleGameIMBanner='");
        r0.append(this.singleGameIMBanner);
        r0.append('\'');
        r0.append(", teamTemplate=");
        r0.append(this.teamTemplate);
        r0.append(", playerCount=");
        r0.append(this.playerCount);
        r0.append(", fixing=");
        r0.append(this.fixing);
        r0.append(", voiceType=");
        r0.append(this.voiceType);
        r0.append(", quickNews=");
        r0.append(this.quickNews);
        r0.append(", isFull=");
        r0.append(this.isFull);
        r0.append(", isHot=");
        r0.append(this.isHot);
        r0.append(", isWaitingOffline");
        r0.append(this.isWaitingOffline);
        r0.append(", isBetaTest");
        r0.append(this.isBetaTest);
        r0.append(", minSupportAppVersion");
        r0.append(this.minSupportAppVersion);
        r0.append(", teamTmpDynamicUrl ");
        r0.append(this.teamTmpDynamicUrl);
        r0.append(", teamTmpStaticUrl ");
        r0.append(this.teamTmpStaticUrl);
        r0.append(", quickJoin ");
        r0.append(this.quickJoin);
        r0.append(", isGoldMode ");
        r0.append(this.goldMode);
        r0.append(", goldGame ");
        r0.append(this.goldGame);
        r0.append(", socketType ");
        r0.append(this.socketType);
        r0.append(", isSupportQuickJoin ");
        r0.append(this.isSupportQuickJoin);
        r0.append(", gameType ");
        r0.append(this.gameType);
        r0.append(", minCompatibleVer ");
        r0.append(this.minCompatibleVer);
        r0.append(", gamePkgName");
        r0.append(this.gamePkgName);
        r0.append(", isOutterGame ");
        r0.append(this.isOutterGame);
        r0.append(", voiceGameMode ");
        r0.append(this.voiceGameMode);
        r0.append(", comDependGids ");
        r0.append(this.comDependGids);
        r0.append('}');
    L6:
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append(this.gid);
        r0.append(" ");
        r0.append(hashCode());
        goto L6
    }

    public void updateInfo(Builder r3) {
        this.id = Builder.access$000(r3);
        this.gid = Builder.access$100(r3);
        this.gname = Builder.access$200(r3);
        this.desc = Builder.access$300(r3);
        this.iconUrl = Builder.access$400(r3);
        this.imIconUrl = Builder.access$500(r3);
        this.bigPicUrl = Builder.access$600(r3);
        this.bgPicUrl = Builder.access$700(r3);
        this.screenDire = Builder.access$800(r3);
        this.roomTemplate = Builder.access$900(r3);
        this.modulerUrl = Builder.access$1000(r3);
        this.modulerMd5 = Builder.access$1100(r3);
        this.modulerVer = Builder.access$1200(r3);
        this.modulerVerName = Builder.access$1300(r3);
        this.singleGameShareBgUrl = Builder.access$1400(r3);
        this.singleGameIMBanner = Builder.access$1500(r3);
        this.scoreType = Builder.access$1600(r3);
        this.gameMode = Builder.access$1700(r3);
        this.subGameMode = Builder.access$1800(r3);
        this.isPopupGame = Builder.access$1900(r3);
        this.popupsProportion = Builder.access$2000(r3);
        this.gameType = Builder.access$2100(r3);
        this.teamTemplate = Builder.access$2200(r3);
        this.playerCount = Builder.access$2300(r3);
        this.fixing = Builder.access$2400(r3);
        this.defLang = Builder.access$2500(r3);
        this.langList = Builder.access$2600(r3);
        this.voiceType = Builder.access$2700(r3);
        this.quickNews = Builder.access$2800(r3);
        GameDownloadInfo r0 = this.downloadInfo;
        r0.gameId = this.gid;
        this.ext = r3.ext;
        this.isFull = Builder.access$2900(r3);
        this.isHot = Builder.access$3000(r3);
        this.isWaitingOffline = Builder.access$3100(r3);
        this.isBetaTest = Builder.access$3200(r3);
        this.minSupportAppVersion = Builder.access$3300(r3);
        this.multiModeInfo = Builder.access$3400(r3);
        this.gameLabel = Builder.access$3500(r3);
        this.teamTmpDynamicUrl = Builder.access$3600(r3);
        this.teamTmpStaticUrl = Builder.access$3700(r3);
        this.minPlayerCount = Builder.access$3800(r3);
        this.asNewTime = Builder.access$3900(r3);
        this.gameRule = Builder.access$4000(r3);
        this.gameRuleBgUrl = Builder.access$4100(r3);
        this.gamePrepareBgUrl = Builder.access$4200(r3);
        this.hide = Builder.access$4300(r3);
        this.goldDayStartTime = Builder.access$4400(r3);
        this.goldDayEndTime = Builder.access$4500(r3);
        this.goldMode = Builder.access$4600(r3);
        this.quickJoin = Builder.access$4700(r3);
        this.socketType = Builder.access$4800(r3);
        this.ruleBgUrl = Builder.access$4900(r3);
        this.gameRuleList = Builder.access$5000(r3);
        this.gameBColor = Builder.access$5100(r3);
        this.actSvga = Builder.access$5200(r3);
        this.isSupportQuickJoin = Builder.access$5300(r3);
        this.moduleGray = Builder.access$5400(r3);
        this.chanGameDesc = Builder.access$5500(r3);
        this.showForRandRoom = Builder.access$5600(r3);
        this.tagUrl = Builder.access$5700(r3);
        this.tagMaps = Builder.access$5800(r3);
        this.keyNoteDesc = Builder.access$5900(r3);
        this.isAr = Builder.access$6000(r3);
        this.gamePkgName = Builder.access$6100(r3);
        this.gamePkgNames = Builder.access$6200(r3);
        this.supportFullScreen = Builder.access$6300(r3);
        this.isFirstPublish = Builder.access$6400(r3);
        this.minCompatibleVer = Builder.access$6500(r3);
        this.voiceRoomFlag = Builder.access$6600(r3);
        this.isOutterGame = Builder.access$6700(r3);
        this.voiceGameMode = Builder.access$6800(r3);
        this.comDependGids = Builder.access$6900(r3);
    }
}
