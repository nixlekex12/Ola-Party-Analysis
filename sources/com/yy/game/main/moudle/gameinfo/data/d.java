package com.yy.game.main.moudle.gameinfo.data;

import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.gamemode.GameLabel;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.GameRule;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.CommonLabel;
import net.ihago.rec.srv.home.FlagType;
import net.ihago.rec.srv.home.GameItemDynamic;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.GamePkgInfo;
import net.ihago.rec.srv.home.ItemGame;
import net.ihago.rec.srv.home.MultiModeConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final List<String> b = null;

    static {
        a = new d();
        b = r.p(new String[]{"nihuawocai_yn", "shuishiwodi_yn", "yangyangxiaochu", "baijiale_yn"});
    }

    private d() {
    }

    private final boolean b(long r4, int r6) {
        long r1 = 1 << r6;
        if ((r4 & r1) == r1) goto L7;
        return false;
    L7:
        return true;
    }

    private final GameLabel d(GameItemDynamic r3) {
        GameLabel r0 = new GameLabel();
        CommonLabel r4 = r3.Label;
        r0.bgUrl = r4.BgURL;
        r0.text = r4.Text;
        r0.textColor = r4.TextColor;
        return r0;
    }

    private final List<GameRule> e(GameItemStatic r5) {
        if (r5.Rules.isEmpty() == true) goto L5;
        ArrayList r0 = new ArrayList();
        List<net.ihago.rec.srv.home.GameRule> r6 = r5.Rules;
        Intrinsics.checkNotNullExpressionValue(r6, "gameStatic.Rules");
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        net.ihago.rec.srv.home.GameRule r1 = (net.ihago.rec.srv.home.GameRule) r7.next();
        GameRule r2 = new GameRule();
        r2.setBgUrl(r1.BgURL);
        r2.setContent(r1.Content);
        r2.setTitle(r1.title);
        r0.add(r2);
        goto L8
    L10:
        return r0;
    L5:
        return r.m();
    }

    private final List<GameModeInfo> f(List<MultiModeConf> r6) {
        if (r6.isEmpty() == true) goto L5;
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        MultiModeConf r1 = (MultiModeConf) r7.next();
        GameModeInfo r2 = new GameModeInfo();
        Integer r3 = r1.Template;
        Intrinsics.checkNotNullExpressionValue(r3, "conf.Template");
        r2.setId(r3.intValue());
        Integer r4 = r1.PlayerCount;
        Intrinsics.checkNotNullExpressionValue(r4, "conf.PlayerCount");
        r2.setPlayerCount(r4.intValue());
        r2.setName(r1.Name);
        r2.setDesc(r1.Desc);
        r2.setCardImgUrl(r1.CardImgURL);
        Integer r5 = r1.GuideType;
        Intrinsics.checkNotNullExpressionValue(r5, "conf.GuideType");
        r2.setGuideType(r5.intValue());
        r2.setTagUrl(r1.TagURL);
        Integer r8 = r1.Status;
        Intrinsics.checkNotNullExpressionValue(r8, "conf.Status");
        r2.setStatus(r8.intValue());
        r2.setBackgroundUrl(r1.BgURL);
        r2.setIconUrl(r1.Icon);
        r0.add(r2);
        goto L8
    L10:
        return r0;
    L5:
        return r.m();
    }

    private final MultiModeInfo g(GameItemStatic r4) {
        MultiModeInfo r0 = new MultiModeInfo();
        net.ihago.rec.srv.home.MultiModeInfo r5 = r4.MultiMode;
        r0.setBgColor(r5.BgColor);
        r0.setImBgUrl(r5.ImBgURL);
        r0.setMatchBgUrl(r5.MatchBgURL);
        d r1 = a;
        List<MultiModeConf> r6 = r5.MultiModes;
        Intrinsics.checkNotNullExpressionValue(r6, "MultiModes");
        r0.setModeList(r1.f(r6));
        return r0;
    }

    private final void h(GameInfo.Builder r2, long r3) {
        r2.isBetaTest(b(r3, FlagType.FlagTypeGray.getValue()));
        r2.isFull(b(r3, FlagType.FlagTypeFull.getValue()));
        r2.fixing(b(r3, FlagType.FlagTypeFix.getValue()));
        r2.isHot(b(r3, FlagType.FlagTypeHot.getValue()));
        r2.isWaitingOffline(b(r3, FlagType.FlagTypeOffLine.getValue()));
    }

    public final void a(@NotNull GameInfo r3, @NotNull GameItemDynamic r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "dynamic");
        r3.setTagUrl(r4.FlagsURL);
        r3.setGameLabel(d(r4));
        Boolean r0 = r4.GoldMode;
        Intrinsics.checkNotNullExpressionValue(r0, "dynamic.GoldMode");
        r3.setGoldMode(r0.booleanValue());
        Boolean r1 = r4.Hide;
        Intrinsics.checkNotNullExpressionValue(r1, "dynamic.Hide");
        r3.setHide(r1.booleanValue());
        Boolean r5 = r4.ShowForRandRoom;
        Intrinsics.checkNotNullExpressionValue(r5, "dynamic.ShowForRandRoom");
        r3.setShowForRandRoom(r5.booleanValue());
    }

    @NotNull
    public final GameInfo c(@NotNull GameItemStatic r9, @Nullable Map<Long, ItemGame> r10) {
        Intrinsics.checkNotNullParameter(r9, "gameStatic");
        GamePkgInfo r0 = r9.Pkg;
        MultiModeInfo r1 = g(r9);
        List<GameRule> r2 = e(r9);
        GameInfo.Builder r3 = GameInfo.newBuilder(GameInfoSource.HOME);
        Long r4 = r9.ID;
        Intrinsics.checkNotNullExpressionValue(r4, "gameStatic.ID");
        GameInfo.Builder r5 = r3.id(r4.longValue()).gid(r9.GID).gname(r9.Name).desc(r9.BDesc);
        Boolean r6 = r9.KeyNoteDesc;
        Intrinsics.checkNotNullExpressionValue(r6, "gameStatic.KeyNoteDesc");
        GameInfo.Builder r7 = r5.keyNoteDesc(r6.booleanValue()).iconUrl(r9.SURL).imIconUrl(r9.RURL);
        Boolean r8 = r9.Horizontal;
        Intrinsics.checkNotNullExpressionValue(r8, "gameStatic.Horizontal");
        if (r8.booleanValue() == false) goto L5;
        int r11 = 2;
    L6:
        GameInfo.Builder r12 = r7.screenDire(r11).rootTemplate((int) r9.RoomTemplate.longValue()).modulerUrl(r0.PkgURL).modulerMd5(r0.MD5).modulerVer(r0.Ver).modulerVerName(r0.VerName).gameMode(com.yy.base.utils.r.p(r9.Mode)).subGameMode(com.yy.base.utils.r.p(r9.SubMode)).gameType((int) r0.DevType.longValue()).playerCount(com.yy.base.utils.r.p(r9.PCount)).defLang(r0.DefLang).langList(r0.LangList);
        Long r13 = r0.MinCompatibleVer;
        Intrinsics.checkNotNullExpressionValue(r13, "pkgInfo.MinCompatibleVer");
        GameInfo.Builder r14 = r12.minCompatibleVer(r13.longValue()).voiceType(com.yy.base.utils.r.p(r9.VType));
        Boolean r15 = r9.Barrage;
        Intrinsics.checkNotNullExpressionValue(r15, "gameStatic.Barrage");
        GameInfo.Builder r16 = r14.quickNews(r15.booleanValue()).minSupportAppVersion(com.yy.base.utils.r.p(r9.MinAppVer)).multiModeInfo(r1).teamTmpDynamicUrl(r9.TTmpDyURL).teamTnpStaticUrl(r9.TTmpStURL).minPlayerCount((int) r9.MinPCount.longValue()).gamePrepareBgUrl(r9.TPreURL);
        Long r17 = r9.GoldDST;
        Intrinsics.checkNotNullExpressionValue(r17, "gameStatic.GoldDST");
        GameInfo.Builder r18 = r16.goldDayStartTime(r17.longValue());
        Long r19 = r9.GoldDET;
        Intrinsics.checkNotNullExpressionValue(r19, "gameStatic.GoldDET");
        GameInfo.Builder r20 = r18.goldDayEndTime(r19.longValue()).gameRuleBgUrl(r9.RuleBgURL).gameRuleList(r2).gameBcolor(r9.BColor).socketType(com.yy.base.utils.r.p(r9.ConType));
        Boolean r21 = r0.GrayEnAble;
        Intrinsics.checkNotNullExpressionValue(r21, "pkgInfo.GrayEnAble");
        GameInfo.Builder r22 = r20.moduleGray(r21.booleanValue());
        Boolean r23 = r9.IsAr;
        Intrinsics.checkNotNullExpressionValue(r23, "gameStatic.IsAr");
        GameInfo.Builder r24 = r22.isAr(r23.booleanValue()).tagMaps(r9.tagMaps).gamePkgName(r0.YunGamePkgName).gamePkgNames(r0.YunGamePkgNames);
        Boolean r25 = r9.SupportFullScreen;
        Intrinsics.checkNotNullExpressionValue(r25, "gameStatic.SupportFullScreen");
        GameInfo.Builder r26 = r24.supportFullScreen(r25.booleanValue());
        Boolean r27 = r9.IsOutterGame;
        Intrinsics.checkNotNullExpressionValue(r27, "gameStatic.IsOutterGame");
        GameInfo.Builder r28 = r26.isOutterGame(r27.booleanValue());
        Integer r29 = r9.net_ihago_rec_srv_home_VoiceGameMode;
        Intrinsics.checkNotNullExpressionValue(r29, "gameStatic.net_ihago_rec_srv_home_VoiceGameMode");
        GameInfo.Builder r30 = r28.voiceGameMode(r29.intValue()).comDependGids(r0.common_pack_gids);
        if (com.yy.base.utils.r.e(r9.FlagsURL) == true) goto L9;
        r30.tagUrl(r9.FlagsURL);
    L9:
        Long r31 = r9.Mode;
        if (r31 != null) goto L13;
    L25:
        Long r32 = r9.Flags;
        if (r32 != null) goto L29;
    L30:
        Intrinsics.checkNotNullExpressionValue(r30, "gameInfoBuilder");
        Long r33 = r9.Flags;
        Intrinsics.checkNotNullExpressionValue(r33, "gameStatic.Flags");
        h(r30, r33.longValue());
    L31:
        GameInfo r34 = r30.build();
        if (r10 == null) goto L36;
        ItemGame r35 = r10.get(r9.ID);
        if (r35 == null) goto L36;
        d r110 = a;
        Intrinsics.checkNotNullExpressionValue(r34, "info");
        GameItemDynamic r36 = r35.Dynamic;
        Intrinsics.checkNotNullExpressionValue(r36, "itemGame.Dynamic");
        r110.a(r34, r36);
    L36:
        boolean r37 = g.a;
        Intrinsics.checkNotNullExpressionValue(r34, "info");
        return r34;
    L29:
        if (r32.longValue() == 0) goto L31;
    L13:
        if (r31.longValue() != 0) goto L25;
        if (GameInfo.isLocalGamePlugin(r9) == false) goto L17;
    L20:
        r30.gameMode(8);
        if (l.E() == false) goto L25;
        if (b.contains(r9.GID) == false) goto L25;
        m.d("GameInfoDataParseUtil", "无效的game Mode, gameId: " + r9.GID, new Object[0]);
        goto L25
    L17:
        if (b.contains(r9.GID) == true) goto L20;
        m.d("GameInfoDataParseUtil", "无效的game Mode, gameId: " + r9.GID, new Object[0]);
        goto L25
    L5:
        r11 = 1;
        goto L6
    }
}
