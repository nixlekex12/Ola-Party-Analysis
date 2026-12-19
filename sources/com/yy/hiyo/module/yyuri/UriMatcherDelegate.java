package com.yy.hiyo.module.yyuri;

import android.content.UriMatcher;
import android.net.Uri;
import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class UriMatcherDelegate implements com.yy.appbase.deeplink.i {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public UriMatcherDelegate() {
        this.a = kotlin.k.b(UriMatcherDelegate$mJumpOptInitMap$2.INSTANCE);
        this.b = kotlin.k.b(new UriMatcherDelegate$mUriMatcher$2(this));
    }

    public static final /* synthetic */ UriMatcher e(UriMatcherDelegate r0) {
        return r0.j();
    }

    private final void f(int r3, boolean r4, PlayTabType r5, DiscoverPageType r6, PageType r7, boolean r8) {
        androidx.collection.i<com.yy.appbase.deeplink.data.a> r0 = h();
        com.yy.appbase.deeplink.data.a r1 = new com.yy.appbase.deeplink.data.a(r4, r5, r6, r7);
        r1.c(r8);
        Unit r9 = Unit.a;
        r0.l(r3, r1);
    }

    static /* synthetic */ void g(UriMatcherDelegate r7, int r8, boolean r9, PlayTabType r10, DiscoverPageType r11, PageType r12, boolean r13, int r14, Object r15) {
        if (r15 != null) goto L23;
        if ((r14 & 2) == 0) goto L6;
        boolean r2 = true;
    L8:
        if ((r14 & 4) == 0) goto L10;
        r10 = PlayTabType.NONE;
    L10:
        PlayTabType r3 = r10;
        if ((r14 & 8) == 0) goto L13;
        r11 = null;
    L13:
        DiscoverPageType r4 = r11;
        if ((r14 & 16) == 0) goto L16;
        r12 = PageType.NONE;
    L16:
        PageType r5 = r12;
        if ((r14 & 32) == 0) goto L19;
        boolean r6 = false;
    L20:
        r7.f(r8, r2, r3, r4, r5, r6);
        return;
    L19:
        r6 = r13;
        goto L20
    L6:
        r2 = r9;
        goto L8
    L23:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addJumpOptimization");
    }

    private final androidx.collection.i<com.yy.appbase.deeplink.data.a> h() {
        return (androidx.collection.i) this.a.getValue();
    }

    private final UriMatcher i() {
        return (UriMatcher) this.b.getValue();
    }

    private final UriMatcher j() {
        UriMatcher r0 = new UriMatcher(-1);
        r0.addURI("Game", "MatchGame", com.yy.appbase.yyuri.a.c);
        int r1 = com.yy.appbase.yyuri.a.d;
        g(this, r1, false, null, null, null, false, 60, null);
        Unit r2 = Unit.a;
        r0.addURI("IM", "Official", r1);
        int r3 = com.yy.appbase.yyuri.a.h;
        g(this, r3, false, null, null, null, false, 60, null);
        r0.addURI("singleGame", "/gamelist", r3);
        int r4 = com.yy.appbase.yyuri.a.j;
        g(this, r4, false, null, null, null, false, 60, null);
        r0.addURI("singleGame", "/gameopen", r4);
        int r5 = com.yy.appbase.yyuri.a.i;
        g(this, r5, false, null, null, null, false, 60, null);
        r0.addURI("singleGame", "/gameroom", r5);
        int r6 = com.yy.appbase.yyuri.a.l;
        r0.addURI("activityGame", "/gameindex", r6);
        int r7 = com.yy.appbase.yyuri.a.k;
        r0.addURI("teamGame", "/gameroom", r7);
        r0.addURI("dp_hago", "homePage", r6);
        int r8 = com.yy.appbase.yyuri.a.m;
        g(this, r8, false, null, null, null, false, 60, null);
        r0.addURI("dp_hago", "singleGameList", r8);
        r0.addURI("dp_hago", "teamGameRoom", r7);
        r0.addURI("dp_hago", "independentGame", com.yy.appbase.yyuri.a.n);
        r0.addURI("voiceRoom", "list", com.yy.appbase.yyuri.a.U);
        r0.addURI("voiceRoom", "room", com.yy.appbase.yyuri.a.V);
        r0.addURI("voiceRoom", "roomGame", com.yy.appbase.yyuri.a.X);
        int r9 = com.yy.appbase.yyuri.a.q;
        g(this, r9, true, null, null, null, true, 28, null);
        r0.addURI("homeweb", "url/*", r9);
        int r10 = com.yy.appbase.yyuri.a.o;
        g(this, r10, false, null, null, null, true, 28, null);
        r0.addURI("web", "url/*", r10);
        int r11 = com.yy.appbase.yyuri.a.p;
        g(this, r11, true, null, null, null, true, 28, null);
        r0.addURI("web", "dialogstyle/*", r11);
        r0.addURI("game", "jumpGame", com.yy.appbase.yyuri.a.r);
        int r12 = com.yy.appbase.yyuri.a.s;
        g(this, r12, false, null, null, null, false, 60, null);
        r0.addURI("game", "singleGame/centre", r12);
        int r13 = com.yy.appbase.yyuri.a.t;
        g(this, r13, false, null, null, null, false, 60, null);
        r0.addURI("game", "sameScreen/centre", r13);
        r0.addURI("home", "index", com.yy.appbase.yyuri.a.A);
        r0.addURI("game", "tab", com.yy.appbase.yyuri.a.z);
        int r14 = com.yy.appbase.yyuri.a.u;
        g(this, r14, false, null, null, null, false, 60, null);
        r0.addURI("game", "page/categories", r14);
        int r15 = com.yy.appbase.yyuri.a.v;
        g(this, r15, false, null, null, null, false, 60, null);
        r0.addURI("game", "page/coins", r15);
        int r16 = com.yy.appbase.yyuri.a.w;
        g(this, r16, false, null, null, null, false, 60, null);
        r0.addURI("game", "page/rank", r16);
        int r17 = com.yy.appbase.yyuri.a.x;
        g(this, r17, false, null, null, null, false, 60, null);
        r0.addURI("game", "page/party", r17);
        r0.addURI("game", "list", com.yy.appbase.yyuri.a.y);
        int r18 = com.yy.appbase.yyuri.a.P0;
        g(this, r18, false, null, null, null, false, 60, null);
        r0.addURI("game", "myGameList", r18);
        int r19 = com.yy.appbase.yyuri.a.B;
        g(this, r19, false, null, null, null, false, 60, null);
        r0.addURI("im", "chat/single", r19);
        int r20 = com.yy.appbase.yyuri.a.C;
        g(this, r20, false, null, null, null, false, 60, null);
        r0.addURI("im", "official", r20);
        int r21 = com.yy.appbase.yyuri.a.a1;
        g(this, r21, false, null, null, null, false, 60, null);
        r0.addURI("im", "openImGiftPanel", r21);
        int r22 = com.yy.appbase.yyuri.a.D;
        g(this, r22, true, null, null, PageType.CHAT, false, 44, null);
        r0.addURI("im", "official/account", r22);
        int r23 = com.yy.appbase.yyuri.a.E;
        g(this, r23, false, null, null, null, false, 60, null);
        r0.addURI("im", "official/recharge", r23);
        int r24 = com.yy.appbase.yyuri.a.e;
        g(this, r24, false, null, null, null, false, 60, null);
        r0.addURI("im", "official/sign", r24);
        int r25 = com.yy.appbase.yyuri.a.f;
        g(this, r25, false, null, null, null, false, 60, null);
        r0.addURI("im", "official/customerService", r25);
        int r26 = com.yy.appbase.yyuri.a.g;
        g(this, r26, false, null, null, null, false, 60, null);
        r0.addURI("im", "official/reportOfficial", r26);
        int r27 = com.yy.appbase.yyuri.a.F;
        g(this, r27, false, null, null, null, false, 60, null);
        r0.addURI("im", "chat/session", r27);
        int r28 = com.yy.appbase.yyuri.a.G;
        g(this, r28, false, null, null, null, false, 60, null);
        r0.addURI("friend", "list", r28);
        int r29 = com.yy.appbase.yyuri.a.I;
        g(this, r29, false, null, null, null, false, 60, null);
        r0.addURI("friend", "add", r29);
        int r30 = com.yy.appbase.yyuri.a.f888J;
        g(this, r30, false, null, null, null, false, 60, null);
        r0.addURI("friend", "search", r30);
        int r31 = com.yy.appbase.yyuri.a.K;
        g(this, r31, false, null, null, null, false, 60, null);
        r0.addURI("friend", "blackList", r31);
        r0.addURI("friend", "playWithFriend", com.yy.appbase.yyuri.a.L);
        int r32 = com.yy.appbase.yyuri.a.M;
        g(this, r32, false, null, null, null, false, 60, null);
        r0.addURI("setting", "page", r32);
        int r33 = com.yy.appbase.yyuri.a.N;
        g(this, r33, false, null, null, null, false, 60, null);
        r0.addURI("setting", "aboutUs", r33);
        int r34 = com.yy.appbase.yyuri.a.O;
        g(this, r34, false, null, null, null, false, 60, null);
        r0.addURI("setting", "privacy", r34);
        int r35 = com.yy.appbase.yyuri.a.P;
        g(this, r35, false, null, null, null, false, 60, null);
        r0.addURI("feedback", "page", r35);
        int r36 = com.yy.appbase.yyuri.a.Q;
        g(this, r36, false, null, null, null, false, 60, null);
        r0.addURI("share", "inviteFriend", r36);
        r0.addURI("profile", "page", com.yy.appbase.yyuri.a.R);
        int r37 = com.yy.appbase.yyuri.a.S;
        g(this, r37, false, null, null, null, false, 60, null);
        r0.addURI("profile", "me/edit", r37);
        r0.addURI("discover", "people", com.yy.appbase.yyuri.a.T);
        int r38 = com.yy.appbase.yyuri.a.W;
        g(this, r38, false, null, null, null, false, 60, null);
        r0.addURI("wallet", "page", r38);
        int r39 = com.yy.appbase.yyuri.a.Y;
        PlayTabType r40 = PlayTabType.PARTY;
        g(this, r39, true, r40, null, null, false, 56, null);
        r0.addURI("voiceRoom", "myRoom", r39);
        r0.addURI("voiceRoom", "quickJoin", com.yy.appbase.yyuri.a.Z);
        int r41 = com.yy.appbase.yyuri.a.a0;
        g(this, r41, false, null, null, null, false, 60, null);
        r0.addURI("voiceRoom", "voiceRoomSubList", r41);
        r0.addURI("login", "main", com.yy.appbase.yyuri.a.b0);
        r0.addURI("login", "changeBind", com.yy.appbase.yyuri.a.c0);
        int r42 = com.yy.appbase.yyuri.a.d0;
        if (com.yy.base.env.l.v0() == true) goto L5;
        g(this, r42, false, null, null, null, false, 60, null);
    L5:
        r0.addURI("channel", "channelSubList", r42);
        int r43 = com.yy.appbase.yyuri.a.e0;
        if (com.yy.base.env.l.v0() == true) goto L8;
        g(this, r43, true, PlayTabType.LIVE, null, null, false, 56, null);
    L8:
        r0.addURI("channel", "toLiveRoomWithIndex", r43);
        int r44 = com.yy.appbase.yyuri.a.f0;
        if (com.yy.base.env.l.v0() == true) goto L11;
        g(this, r44, true, r40, null, null, false, 56, null);
    L11:
        r0.addURI("channel", "myChannel", r44);
        r0.addURI("channel", "exactlyChannel", com.yy.appbase.yyuri.a.g0);
        r0.addURI("channel", "channelList", com.yy.appbase.yyuri.a.h0);
        r0.addURI("channel", "toChannelList", com.yy.appbase.yyuri.a.i0);
        r0.addURI("channel", "radioList", com.yy.appbase.yyuri.a.z0);
        r0.addURI("channel", "toAnchorLiveChannel", com.yy.appbase.yyuri.a.I0);
        int r45 = com.yy.appbase.yyuri.a.Q0;
        g(this, r45, false, null, null, null, false, 60, null);
        r0.addURI("channel", "activityDetail", r45);
        r0.addURI("channel", "activityHall", com.yy.appbase.yyuri.a.R0);
        r0.addURI("channel", "activityCreate", com.yy.appbase.yyuri.a.S0);
        r0.addURI("channel", "activityMine", com.yy.appbase.yyuri.a.T0);
        r0.addURI("bbs", "post/publish", com.yy.appbase.yyuri.a.k0);
        r0.addURI("bbs", "post/detail", com.yy.appbase.yyuri.a.l0);
        r0.addURI("bbs", "tag/detail", com.yy.appbase.yyuri.a.m0);
        r0.addURI("bbs", "square", com.yy.appbase.yyuri.a.n0);
        int r46 = com.yy.appbase.yyuri.a.o0;
        DiscoverPageType r110 = DiscoverPageType.PEOPLE;
        PageType r210 = PageType.DISCOVERY;
        g(this, r46, true, null, r110, r210, false, 36, null);
        r0.addURI("bbs", "people", r46);
        r0.addURI("channel", "highQualityAnchor", com.yy.appbase.yyuri.a.p0);
        r0.addURI("channel", "toSpecificTypeTopChannelList", com.yy.appbase.yyuri.a.r0);
        int r47 = com.yy.appbase.yyuri.a.s0;
        g(this, r47, true, r40, null, null, false, 56, null);
        r0.addURI("channel", "toSpecificTypeChannel", r47);
        r0.addURI("channel", "toSpecificStrategyChannel", com.yy.appbase.yyuri.a.t0);
        r0.addURI("float", "play", com.yy.appbase.yyuri.a.q0);
        int r48 = com.yy.appbase.yyuri.a.H;
        g(this, r48, false, null, null, null, false, 60, null);
        r0.addURI("fans", "list", r48);
        int r49 = com.yy.appbase.yyuri.a.u0;
        g(this, r49, false, null, null, null, false, 60, null);
        r0.addURI("bbs", "musicMaster", r49);
        int r50 = com.yy.appbase.yyuri.a.v0;
        g(this, r50, false, null, null, null, false, 60, null);
        r0.addURI("channel", "multiVideoRoom", r50);
        r0.addURI("channel", "startPage", com.yy.appbase.yyuri.a.F0);
        int r51 = com.yy.appbase.yyuri.a.w0;
        g(this, r51, false, null, null, null, false, 60, null);
        r0.addURI("bbs", "videoList", r51);
        int r52 = com.yy.appbase.yyuri.a.x0;
        g(this, r52, true, null, DiscoverPageType.SQUARE, r210, false, 36, null);
        r0.addURI("firstLoginBBS", "detail", r52);
        r0.addURI("bbs", "post/publishtool", com.yy.appbase.yyuri.a.y0);
        int r53 = com.yy.appbase.yyuri.a.A0;
        g(this, r53, false, null, null, null, false, 60, null);
        r0.addURI("bbs", "tag/square", r53);
        int r54 = com.yy.appbase.yyuri.a.B0;
        g(this, r54, false, null, null, null, true, 28, null);
        r0.addURI("user", "level", r54);
        r0.addURI("user", "family", com.yy.appbase.yyuri.a.D0);
        int r55 = com.yy.appbase.yyuri.a.E0;
        g(this, r55, false, null, null, null, false, 60, null);
        r0.addURI("platform", "friend", r55);
        int r56 = com.yy.appbase.yyuri.a.G0;
        g(this, r56, false, null, null, null, false, 60, null);
        r0.addURI("channel", "amongUs", r56);
        int r57 = com.yy.appbase.yyuri.a.H0;
        g(this, r57, true, null, null, null, true, 28, null);
        r0.addURI("recharge", "dialog", r57);
        int r58 = com.yy.appbase.yyuri.a.J0;
        g(this, r58, false, null, null, null, false, 60, null);
        r0.addURI("channel", "broadFriendsList", r58);
        r0.addURI("account", "pwdManage", com.yy.appbase.yyuri.a.K0);
        r0.addURI("user", "familyCall", com.yy.appbase.yyuri.a.L0);
        r0.addURI("channel", "teamUpChannel", com.yy.appbase.yyuri.a.M0);
        int r59 = com.yy.appbase.yyuri.a.N0;
        g(this, r59, true, r40, null, null, false, 56, null);
        r0.addURI("channel", "toGuideQuickJoin", r59);
        r0.addURI("play", "subTab", com.yy.appbase.yyuri.a.U0);
        r0.addURI("channel", "noticeStart", com.yy.appbase.yyuri.a.V0);
        r0.addURI("channel", "createMyRoom", com.yy.appbase.yyuri.a.W0);
        r0.addURI("channel", "create3dParty", com.yy.appbase.yyuri.a.X0);
        r0.addURI("channel", "openSecretCallPage", com.yy.appbase.yyuri.a.Y0);
        r0.addURI("channel", "openGiftPanel", com.yy.appbase.yyuri.a.Z0);
        r0.addURI("channel", "openEmojiPanel", com.yy.appbase.yyuri.a.e1);
        r0.addURI("channel", "openToolsPanel", com.yy.appbase.yyuri.a.f1);
        r0.addURI("channel", "openSharePanel", com.yy.appbase.yyuri.a.b1);
        r0.addURI("channel", "openPaidLivePanel", com.yy.appbase.yyuri.a.c1);
        r0.addURI("channel", "party", com.yy.appbase.yyuri.a.j0);
        int r60 = com.yy.appbase.yyuri.a.O0;
        g(this, r60, false, null, null, null, false, 60, null);
        r0.addURI("channel", "teamUpList", r60);
        r0.addURI("channel", "profileCard", com.yy.appbase.yyuri.a.g1);
        r0.addURI("channel", "roomRecordPage", com.yy.appbase.yyuri.a.h1);
        r0.addURI("game", "shareLanding", com.yy.appbase.yyuri.a.d1);
        r0.addURI("game", "openDressPanel", com.yy.appbase.yyuri.a.i1);
        r0.addURI("game", "openSoloshowPvp", com.yy.appbase.yyuri.a.n1);
        r0.addURI("game", "openDiyPanel", com.yy.appbase.yyuri.a.j1);
        r0.addURI("channel", "openCampRoom", com.yy.appbase.yyuri.a.k1);
        r0.addURI("channel", "themeroom/openActPanel", com.yy.appbase.yyuri.a.l1);
        r0.addURI("matchlist", "openSoulTest", com.yy.appbase.yyuri.a.m1);
        r0.addURI("channel", "openVoterPanel", com.yy.appbase.yyuri.a.o1);
        r0.addURI("channel", "toChannelMemInvite", com.yy.appbase.yyuri.a.p1);
        r0.addURI("channel", "toTopChannelActList", com.yy.appbase.yyuri.a.q1);
        r0.addURI("channel", "toFamilyMemList", com.yy.appbase.yyuri.a.r1);
        r0.addURI("channel", "receiveActivityAward", com.yy.appbase.yyuri.a.s1);
        r0.addURI("channel", "toMyFamilyInfo", com.yy.appbase.yyuri.a.t1);
        return r0;
    }

    @Override // com.yy.appbase.deeplink.i
    @Nullable
    public com.yy.appbase.deeplink.data.a a(int r2) {
        return h().g(r2);
    }

    @Override // com.yy.appbase.deeplink.i
    public int d(@Nullable Uri r7) {
        boolean r1 = false;
        if (r7 != null) goto L5;
    L31:
        com.yy.base.logger.m.d("UriMatcherDelegate", "match fail, uri: " + r7, new Object[0]);
        return -1;
    L5:
        if (r7.isOpaque() == true) goto L31;
        String r2 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "uri.toString()");
        if (kotlin.text.h.U(r2, "hago-family/index", false, 2, null) == false) goto L20;
        if (kotlin.text.h.U(r2, "page=detail", false, 2, null) == false) goto L20;
        String r3 = r7.getQueryParameter("familyId");
        if (r3 != null) goto L14;
    L15:
        r1 = true;
    L16:
        if (r1 == true) goto L20;
        return com.yy.appbase.yyuri.a.C0;
    L14:
        if (r3.length() != 0) goto L16;
    L20:
        if (Intrinsics.c(r7.getScheme(), "http") == true) goto L30;
        if (Intrinsics.c(r7.getScheme(), "https") == true) goto L30;
        int r8 = i().match(r7);
        if (r8 != (-1)) goto L28;
        return -1;
    L28:
        return r8;
    L30:
        return com.yy.appbase.yyuri.a.b;
    }
}
