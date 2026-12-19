package com.yy.hiyo.game.framework.download;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.proto.p0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.GamePkgInfo;
import net.ihago.rec.srv.home.GameRule;
import net.ihago.rec.srv.home.GetPreLoadGameReq;
import net.ihago.rec.srv.home.GetPreLoadGameRes;
import net.ihago.rec.srv.home.MultiModeConf;
import net.ihago.rec.srv.home.MultiModeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PreDownloadGameController extends com.yy.framework.core.k {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public PreDownloadGameController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    private final GameInfo AO(GameItemStatic r9) {
        GamePkgInfo r0 = r9.Pkg;
        MultiModeInfo r1 = r9.MultiMode;
        com.yy.hiyo.game.base.gamemode.MultiModeInfo r2 = new com.yy.hiyo.game.base.gamemode.MultiModeInfo();
        r2.setBgColor(r1.BgColor);
        r2.setImBgUrl(r1.ImBgURL);
        r2.setMatchBgUrl(r1.MatchBgURL);
        if (r.f(r1.MultiModes) == true) goto L9;
        ArrayList r3 = new ArrayList();
        Iterator<MultiModeConf> r4 = r1.MultiModes.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        MultiModeConf r5 = r4.next();
        GameModeInfo r6 = new GameModeInfo();
        Integer r7 = r5.Template;
        Intrinsics.checkNotNullExpressionValue(r7, "conf.Template");
        r6.setId(r7.intValue());
        Integer r8 = r5.PlayerCount;
        Intrinsics.checkNotNullExpressionValue(r8, "conf.PlayerCount");
        r6.setPlayerCount(r8.intValue());
        r6.setName(r5.Name);
        r6.setDesc(r5.Desc);
        r6.setCardImgUrl(r5.CardImgURL);
        Integer r10 = r5.GuideType;
        Intrinsics.checkNotNullExpressionValue(r10, "conf.GuideType");
        r6.setGuideType(r10.intValue());
        r6.setTagUrl(r5.TagURL);
        Integer r11 = r5.Status;
        Intrinsics.checkNotNullExpressionValue(r11, "conf.Status");
        r6.setStatus(r11.intValue());
        r6.setBackgroundUrl(r5.BgURL);
        r6.setIconUrl(r5.Icon);
        r3.add(r6);
        goto L6
    L8:
        r2.setModeList(r3);
    L9:
        List<GameRule> r12 = r9.Rules;
        ArrayList r13 = new ArrayList();
        if (r.f(r12) == true) goto L15;
        Iterator<GameRule> r14 = r12.iterator();
    L13:
        if (r14.hasNext() == false) goto L15;
        GameRule r15 = r14.next();
        com.yy.hiyo.game.base.gamemode.GameRule r16 = new com.yy.hiyo.game.base.gamemode.GameRule();
        Intrinsics.e(r15);
        r16.setBgUrl(r15.BgURL);
        r16.setContent(r15.Content);
        r16.setTitle(r15.title);
        r13.add(r16);
    L15:
        GameInfo.Builder r17 = GameInfo.newBuilder(GameInfoSource.HOME).gid(r9.GID).gname(r9.Name).desc(r9.BDesc);
        Boolean r18 = r9.KeyNoteDesc;
        Intrinsics.checkNotNullExpressionValue(r18, "item.KeyNoteDesc");
        GameInfo.Builder r19 = r17.keyNoteDesc(r18.booleanValue()).iconUrl(r9.SURL).imIconUrl(r9.RURL);
        Boolean r20 = r9.Horizontal;
        Intrinsics.checkNotNullExpressionValue(r20, "item.Horizontal");
        if (r20.booleanValue() == false) goto L18;
        int r21 = 2;
    L19:
        GameInfo.Builder r22 = r19.screenDire(r21).rootTemplate((int) r9.RoomTemplate.longValue()).modulerUrl(r0.PkgURL).modulerMd5(r0.MD5).modulerVer(r0.Ver).modulerVerName(r0.VerName).gameMode(r.p(r9.Mode)).subGameMode(r.p(r9.SubMode)).gameType((int) r0.DevType.longValue()).playerCount(r.p(r9.PCount)).defLang(r0.DefLang).langList(r0.LangList).voiceType(r.p(r9.VType));
        Boolean r23 = r9.Barrage;
        Intrinsics.checkNotNullExpressionValue(r23, "item.Barrage");
        GameInfo.Builder r24 = r22.quickNews(r23.booleanValue()).minSupportAppVersion(r.p(r9.MinAppVer)).multiModeInfo(r2).teamTmpDynamicUrl(r9.TTmpDyURL).teamTnpStaticUrl(r9.TTmpStURL).minPlayerCount((int) r9.MinPCount.longValue()).gamePrepareBgUrl(r9.TPreURL);
        Long r25 = r9.GoldDST;
        Intrinsics.checkNotNullExpressionValue(r25, "item.GoldDST");
        GameInfo.Builder r26 = r24.goldDayStartTime(r25.longValue());
        Long r27 = r9.GoldDET;
        Intrinsics.checkNotNullExpressionValue(r27, "item.GoldDET");
        GameInfo.Builder r28 = r26.goldDayEndTime(r27.longValue()).gameRuleBgUrl(r9.RuleBgURL).gameRuleList(r13).gameBcolor(r9.BColor).socketType(r.p(r9.ConType));
        Boolean r29 = r0.GrayEnAble;
        Intrinsics.checkNotNullExpressionValue(r29, "pkgInfo.GrayEnAble");
        GameInfo.Builder r30 = r28.moduleGray(r29.booleanValue());
        Boolean r31 = r9.IsAr;
        Intrinsics.checkNotNullExpressionValue(r31, "item.IsAr");
        GameInfo.Builder r32 = r30.isAr(r31.booleanValue()).tagMaps(r9.tagMaps).gamePkgName(r0.YunGamePkgName).gamePkgNames(r0.YunGamePkgNames);
        Boolean r33 = r9.IsFirstLaunch;
        Intrinsics.checkNotNullExpressionValue(r33, "item.IsFirstLaunch");
        GameInfo r34 = r32.isFirstPublish(r33.booleanValue()).build();
        r34.downloadInfo.isPreDownload = true;
        Intrinsics.checkNotNullExpressionValue(r34, "info");
        return r34;
    L18:
        r21 = 1;
        goto L19
    }

    private final void BO(List<GameInfo> r12) {
        File r0 = new File(j.m());
        if (r0.exists() == false) goto L23;
        File[] r1 = r0.listFiles();
        if (r1 == null) goto L32;
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L33;
        final File r4 = r1[r3];
        String r5 = w1.O(r4.getPath());
        Iterator<T> r6 = r12.iterator();
    L9:
        boolean r8 = true;
        if (r6.hasNext() == false) goto L19;
        GameInfo r7 = (GameInfo) r6.next();
        if (r5 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r5, "fileName");
        String r9 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r9, "gameInfo.gid");
        if (kotlin.text.h.U(r5, r9, false, 2, null) != true) goto L16;
        boolean r10 = true;
    L17:
        if (r10 == false) goto L9;
    L20:
        if (r8 == true) goto L22;
        u.q(new l(r4));
    L22:
        r3 = r3 + 1;
    L16:
        r10 = false;
        goto L17
    L19:
        r8 = false;
        goto L20
    L33:
        return;
    L32:
        return;
    }

    private static final void CO(File r0) {
        w1.C(r0);
    }

    public static /* synthetic */ void tO(File r0) {
        CO(r0);
    }

    public static /* synthetic */ void uO() {
        xO();
    }

    public static final /* synthetic */ void vO(PreDownloadGameController r0, GetPreLoadGameRes r1) {
        r0.zO(r1);
    }

    private final void wO() {
        u.q(new m());
    }

    private static final void xO() {
        com.yy.base.logger.m.l("PreDownloadGameController", "clear pre download cache data.", new Object[0]);
        w1.v0(j.m(), new String[0]);
    }

    private final void yO() {
        GetPreLoadGameReq r0 = new GetPreLoadGameReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.rec.srv.home.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.rec.srv.home.a) ((com.yy.hiyo.proto.l) r2)).h(r0).a().a(new PreDownloadGameController$getPreloadGameList$1(this)).a(PreDownloadGameController$getPreloadGameList$2.INSTANCE);
    }

    private final void zO(GetPreLoadGameRes r18) {
        List<GameItemStatic> r0 = r18.GStatics;
        if (r0 != null) goto L5;
        r0 = kotlin.collections.r.m();
    L5:
        StringBuilder r13 = new StringBuilder();
        r13.append("handleResponseData preloadGids: ");
        r13.append(kotlin.collections.r.r0(r0, ", ", null, null, 0, null, PreDownloadGameController$handleResponseData$1.INSTANCE, 30, null));
        com.yy.base.logger.m.l("PreDownloadGameController", r13.toString(), new Object[0]);
        ArrayList r4 = new ArrayList();
        Iterator<T> r6 = r0.iterator();
    L7:
        if (r6.hasNext() == false) goto L14;
        GameItemStatic r8 = (GameItemStatic) r6.next();
        Intrinsics.checkNotNullExpressionValue(r8, "it");     // Catch: Exception -> L11
        r4.add(AO(r8));     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("PreDownloadGameController", "handleResponseData parseGameInfoItem error gid: " + r8.GID + ", error: " + org.chromium.base.h.c(e), new Object[0]);
        goto L7
    L14:
        if (r4.isEmpty() == false) goto L17;
        wO();
        return;
    L17:
        Iterator r1 = r4.iterator();
    L19:
        if (r1.hasNext() == false) goto L58;
        GameInfo r7 = (GameInfo) r1.next();
        boolean r9 = ((IGameService) getServiceManager().U(IGameService.class)).oC(r7.gid);
        GameInfo r10 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.gid);
        boolean r11 = true;
        if (r10 != null) goto L23;
    L26:
        boolean r12 = true;
    L27:
        StringBuilder r14 = new StringBuilder();
        r14.append("handleResponseData gid: ");
        r14.append(r7.gid);
        r14.append(", isFirstPublish: ");
        r14.append(r7.isFirstPublish());
        r14.append(", isExistGamePkg: ");
        r14.append(r9);
        r14.append(", localGameInfoNull: ");
        if (r10 != null) goto L30;
        boolean r15 = true;
    L31:
        r14.append(r15);
        r14.append(", localVer: ");
        if (r10 == null) goto L34;
        String r16 = r10.getModulerVer();
    L35:
        if (r16 != null) goto L37;
        r16 = "-1";
    L38:
        r14.append(r16);
        r14.append(", remoteVer: ");
        r14.append(r7.getModulerVer());
        com.yy.base.logger.m.l("PreDownloadGameController", r14.toString(), new Object[0]);
        if (r7.isFirstPublish() == true) goto L41;
        if (r9 == true) goto L41;
    L43:
        r11 = false;
    L45:
        if (r11 == false) goto L46;
        if (r10 != null) goto L50;
    L56:
        ((IGameService) getServiceManager().U(IGameService.class)).Zl(r7, GameDownloadInfo.DownloadType.silent, 10);
    L57:
        o r17 = o.a;
        String r19 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r19, "it.gid");
        String r20 = r7.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r20, "it.modulerVer");
        r17.e(r19, r20);
        goto L19
    L50:
        if (p1.X(r7.getModulerVer()) != p1.X(r10.getModulerVer())) goto L56;
        if (r10.is3DParty() == false) goto L55;
        r10 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithTypeOrAll(r7.gid, GameInfoSource.THREE_D);
        if (r10 == null) goto L57;
    L55:
        ((IGameService) getServiceManager().U(IGameService.class)).Zl(r10, GameDownloadInfo.DownloadType.silent, 10);
        goto L57
    L46:
        o r21 = o.a;
        String r110 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r110, "it.gid");
        String r111 = r7.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r111, "it.modulerVer");
        r21.b(r110, r111, r7.isFirstPublish(), r9);
    L41:
        if (r12 == false) goto L43;
    L37:
        Intrinsics.checkNotNullExpressionValue(r16, "gameInfo?.modulerVer ?: \"-1\"");
        goto L38
    L34:
        r16 = null;
        goto L35
    L30:
        r15 = false;
        goto L31
    L23:
        if (p1.X(r7.getModulerVer()) >= p1.X(r10.getModulerVer())) goto L26;
        r12 = false;
        goto L27
    L58:
        BO(r4);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        if (r3 == null) goto L13;
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.l) goto L10;
        com.yy.base.logger.m.l("PreDownloadGameController", "pre download switch:" + n.a(), new Object[0]);
        if (n.a() == false) goto L11;
        yO();
        return;
    L11:
        wO();
        return;
    L10:
        if (r4 == a0.V) goto L11;
        return;
    }
}
