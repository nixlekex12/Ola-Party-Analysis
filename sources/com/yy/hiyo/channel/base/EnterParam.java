package com.yy.hiyo.channel.base;

import android.net.Uri;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.SourceEntry;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.w2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.ihago.channel.srv.mgr.EnterExt;
import net.ihago.channel.srv.mgr.ShowInfo;

/* JADX INFO: loaded from: classes6.dex */
public class EnterParam implements Serializable {
    public String activityExtend;
    public String activityId;
    public String backRoomId;
    public boolean backToChannelList;
    public String brctPublishId;
    public d callBack;
    public boolean canAutoOpenDrawerList;
    public long cardId;
    public int channelType;
    public long enterStartTime;
    public long enterUid;
    public int entry;

    @Nullable
    public EntryInfo entryInfo;
    public HashMap<String, Object> extra;
    public boolean forceExitGame;
    public boolean forceRePullMsg;
    public boolean forceShowHomePage;
    public com.yy.hiyo.channel.base.c gameInfo;
    public c guideGameConfig;
    public long headIcon;
    public boolean hideInfoPage;
    public String inGameId;
    public boolean isBackToList;
    public boolean isInvited;
    public boolean isLudoNewUser;
    public boolean isQuickMatch;
    public boolean isRejoin;
    public boolean isRoom;
    public boolean isShowGamePanel;
    public boolean isVipSeat;
    public boolean joinChannel;
    public boolean joinLoadingHasShown;
    public String joinMemberFrom;
    public w2 mChannelTimingStat;
    public com.yy.hiyo.channel.base.bean.create.a mFromCreateParams;
    public List<String> matchGameIds;
    public long matchedUid;
    private long msgEnterTime;
    public long myUid;
    public boolean openParty;
    public String password;
    public String postId;
    public String postPageSource;
    public String postToken;
    public String preSource;
    public String pwdToken;
    public List<EnterExt> reqExtra;
    public int roomDistributeType;
    public String roomGameMatchAvatar;
    public String roomGameMatchNick;
    public long roomGameMatchUid;
    public String roomId;
    public boolean savingStatesForTeamUp;
    public int sex;
    public ShowInfo showInfo;
    public long showShortTipsUid;
    public long showTipsUid;
    public boolean skipGroupInfoPage;
    public int subPage;
    public boolean swipeEnd;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String A;
        private String B;
        private List<String> C;
        private String D;
        private long E;
        private String F;
        private String G;
        private String H;
        private String I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private String f925J;
        private long K;
        private long L;
        private String M;
        private boolean N;
        private boolean O;
        private int P;
        private int a;
        private EntryInfo b;
        public com.yy.hiyo.channel.base.c c;
        private HashMap<String, Object> d;
        private String e;
        private String f;
        private String g;
        private boolean h;
        private long i;
        private boolean j;
        private boolean k;
        private int l;
        private boolean m;
        private long n;
        private long o;
        private d p;
        private boolean q;
        private boolean r;
        private boolean s;
        private boolean t;
        private long u;
        private long v;
        private ShowInfo w;
        private String x;
        private boolean y;
        private String z;

        private b() {
            this.s = true;
            this.F = "";
            this.H = "0";
            this.M = "";
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String A(b r0) {
            return r0.D;
        }

        static /* synthetic */ String B(b r0) {
            return r0.H;
        }

        static /* synthetic */ String C(b r0) {
            return r0.I;
        }

        static /* synthetic */ String D(b r0) {
            return r0.f925J;
        }

        static /* synthetic */ long E(b r2) {
            return r2.K;
        }

        static /* synthetic */ long F(b r2) {
            return r2.L;
        }

        static /* synthetic */ String G(b r0) {
            return r0.M;
        }

        static /* synthetic */ boolean H(b r0) {
            return r0.N;
        }

        static /* synthetic */ boolean I(b r0) {
            return r0.O;
        }

        static /* synthetic */ int J(b r0) {
            return r0.P;
        }

        static /* synthetic */ String K(b r0) {
            return r0.f;
        }

        static /* synthetic */ String L(b r0, String r1) {
            r0.f = r1;
            return r1;
        }

        static /* synthetic */ String M(b r0) {
            return r0.g;
        }

        static /* synthetic */ String N(b r0, String r1) {
            r0.g = r1;
            return r1;
        }

        static /* synthetic */ boolean O(b r0) {
            return r0.h;
        }

        static /* synthetic */ long P(b r2) {
            return r2.i;
        }

        static /* synthetic */ boolean Q(b r0) {
            return r0.j;
        }

        static /* synthetic */ boolean R(b r0) {
            return r0.k;
        }

        static /* synthetic */ String a(b r0) {
            return r0.e;
        }

        static /* synthetic */ int b(b r0) {
            return r0.a;
        }

        static /* synthetic */ int c(b r0) {
            return r0.l;
        }

        static /* synthetic */ int d(b r0, int r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.m;
        }

        static /* synthetic */ long f(b r2) {
            return r2.n;
        }

        static /* synthetic */ long g(b r2) {
            return r2.o;
        }

        static /* synthetic */ String h(b r0) {
            return r0.z;
        }

        static /* synthetic */ String i(b r0) {
            return r0.A;
        }

        static /* synthetic */ String j(b r0) {
            return r0.B;
        }

        static /* synthetic */ List k(b r0) {
            return r0.C;
        }

        static /* synthetic */ boolean l(b r0) {
            return r0.q;
        }

        static /* synthetic */ d m(b r0) {
            return r0.p;
        }

        static /* synthetic */ d n(b r0, d r1) {
            r0.p = r1;
            return r1;
        }

        static /* synthetic */ EntryInfo o(b r0) {
            return r0.b;
        }

        static /* synthetic */ boolean p(b r0) {
            return r0.r;
        }

        static /* synthetic */ boolean q(b r0) {
            return r0.t;
        }

        static /* synthetic */ long r(b r2) {
            return r2.u;
        }

        static /* synthetic */ long s(b r2) {
            return r2.v;
        }

        static /* synthetic */ ShowInfo t(b r0) {
            return r0.w;
        }

        static /* synthetic */ String u(b r0) {
            return r0.x;
        }

        static /* synthetic */ boolean v(b r0) {
            return r0.y;
        }

        static /* synthetic */ long w(b r2) {
            return r2.E;
        }

        static /* synthetic */ String x(b r0) {
            return r0.F;
        }

        static /* synthetic */ String y(b r0) {
            return r0.G;
        }

        static /* synthetic */ HashMap z(b r0) {
            return r0.d;
        }

        public b S(String r1) {
            this.I = r1;
            return this;
        }

        public b T(String r1) {
            this.f925J = r1;
            return this;
        }

        public b U(String r1) {
            this.x = r1;
            return this;
        }

        public EnterParam V() {
            return new EnterParam(this);
        }

        public b W(d r1) {
            this.p = r1;
            return this;
        }

        public b X(long r1) {
            this.o = r1;
            return this;
        }

        public b Y(long r1) {
            this.K = r1;
            return this;
        }

        public b Z(int r1) {
            this.a = r1;
            return this;
        }

        public b a0(EntryInfo r1) {
            this.b = r1;
            return this;
        }

        public b b0(boolean r1) {
            this.O = r1;
            return this;
        }

        public b c0(com.yy.hiyo.channel.base.c r1) {
            this.c = r1;
            return this;
        }

        public b d0(String r1) {
            this.D = r1;
            return this;
        }

        public b e0(boolean r1) {
            this.k = r1;
            return this;
        }

        public b f0(boolean r1) {
            this.y = r1;
            return this;
        }

        public b g0(boolean r1) {
            this.t = r1;
            return this;
        }

        public b h0(String r1) {
            this.H = r1;
            return this;
        }

        public b i0(List<String> r1) {
            this.C = r1;
            return this;
        }

        public b j0(long r1) {
            this.n = r1;
            return this;
        }

        public b k0(boolean r1) {
            this.r = r1;
            return this;
        }

        public b l0(boolean r1) {
            this.q = r1;
            return this;
        }

        public b m0(String r1) {
            this.f = r1;
            return this;
        }

        public b n0(String r1) {
            this.M = r1;
            return this;
        }

        public b o0(String r3, Object r4) {
            if (this.d != null) goto L5;
            this.d = new HashMap(2);
        L5:
            this.d.put(r3, r4);
            return this;
        }

        public b p0(Map<String, Object> r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            if (this.d != null) goto L8;
            this.d = new HashMap(2);
        L8:
            this.d.putAll(r3);
            return this;
        }

        public b q0(String r1) {
            this.g = r1;
            return this;
        }

        public b r0(int r1) {
            this.P = r1;
            return this;
        }

        public b s0(String r1) {
            this.e = r1;
            return this;
        }

        public b t0(String r1) {
            this.z = r1;
            return this;
        }

        public b u0(String r1) {
            this.B = r1;
            return this;
        }

        public b v0(String r1) {
            this.A = r1;
            return this;
        }

        public b w0(ShowInfo r1) {
            this.w = r1;
            return this;
        }

        public b x0(long r1) {
            this.v = r1;
            return this;
        }

        public b y0(long r1) {
            this.u = r1;
            return this;
        }

        public b z0(boolean r1) {
            this.N = r1;
            return this;
        }
    }

    public static class c {
        public String a;

        public c(String r1) {
            this.a = r1;
        }
    }

    public interface d {
        void onError(int r1, String r2);

        void onSuccess();
    }

    public static class e {
        public static final int A = 0;
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;
        public static final int d = 0;
        public static final int e = 0;
        public static final int f = 0;
        public static final int g = 0;
        public static final int h = 0;
        public static final int i = 0;
        public static final int j = 0;
        public static final int k = 0;
        public static final int l = 0;
        public static final int m = 0;
        public static final int n = 0;
        public static final int o = 0;
        public static final int p = 0;
        public static final int q = 0;
        public static final int r = 0;
        public static final int s = 0;
        public static final int t = 0;
        public static final int u = 0;
        public static final int v = 0;
        public static final int w = 0;
        public static final int x = 0;
        public static final int y = 0;
        public static final int z = 0;

        static {
            a = SourceEntry.SE_MULTIVIDEO_PREVIEW_PAGE.getValue();
            b = SourceEntry.SE_IM_PLUS.getValue();
            c = SourceEntry.SE_ADDRESS_BOOK_DISCOVERY.getValue();
            d = SourceEntry.SE_PLATFORM_FIND_GAME.getValue();
            e = SourceEntry.SE_MULTI_VIDEO_TAB_MODULE.getValue();
            f = SourceEntry.SE_MULTI_VIDEO_TAB_QUICK_JOIN.getValue();
            g = SourceEntry.SE_LUDO_GAME.getValue();
            h = SourceEntry.SE_TAG_DETAIL.getValue();
            i = SourceEntry.SE_CHAT_LIST.getValue();
            j = SourceEntry.SE_DATE_LIST.getValue();
            k = SourceEntry.SE_KTV_LIST.getValue();
            l = SourceEntry.SE_HOMEPAGE_FAMILY_LIST.getValue();
            m = SourceEntry.SE_TAB_GAME.getValue();
            n = SourceEntry.SE_MAIN_LISTEN_TOGETHER.getValue();
            o = SourceEntry.SE_FRIEND_BROADCAST.getValue();
            p = SourceEntry.SE_PARTY_GAME_PAGE_LIST.getValue();
            q = SourceEntry.SE_CHANNEL_BBS_POST.getValue();
            r = SourceEntry.SE_BBS_IMG_ENTER.getValue();
            s = SourceEntry.SE_BBS_VIDEO_ENTER.getValue();
            t = SourceEntry.SE_TEAM_UP_DDL.getValue();
            u = SourceEntry.SE_GAME_END_RECOM.getValue();
            v = SourceEntry.SE_GAME_UP_AGGREGATED_CARD.getValue();
            w = SourceEntry.SE_GAME_UP_PARTY_LIST_CARD.getValue();
            x = SourceEntry.SE_GAME_UP_REMIND.getValue();
            y = SourceEntry.SE_GAME_UP_HOME_BOTTOM_GUIDE.getValue();
            z = SourceEntry.SE_PARTY_SHOWING.getValue();
            A = SourceEntry.SE_IM_PAGE_RECOMMEND.getValue();
        }
    }

    @Deprecated
    public EnterParam() {
        this.roomId = "";
        this.canAutoOpenDrawerList = true;
        this.mChannelTimingStat = new w2();
        this.roomGameMatchUid = 0;
        this.inGameId = "";
        this.mFromCreateParams = null;
        this.forceExitGame = false;
        this.joinMemberFrom = "0";
        this.preSource = "";
        this.roomDistributeType = 0;
        this.savingStatesForTeamUp = false;
        this.skipGroupInfoPage = false;
        this.isLudoNewUser = false;
        this.forceShowHomePage = false;
        this.forceRePullMsg = false;
        this.msgEnterTime = 0;
        this.reqExtra = null;
    }

    public EnterParam(b r7) {
        this.roomId = "";
        this.canAutoOpenDrawerList = true;
        this.mChannelTimingStat = new w2();
        this.roomGameMatchUid = 0;
        this.inGameId = "";
        this.mFromCreateParams = null;
        this.forceExitGame = false;
        this.joinMemberFrom = "0";
        this.preSource = "";
        this.roomDistributeType = 0;
        this.savingStatesForTeamUp = false;
        this.skipGroupInfoPage = false;
        this.isLudoNewUser = false;
        this.forceShowHomePage = false;
        this.forceRePullMsg = false;
        this.msgEnterTime = 0;
        this.reqExtra = null;
        if (com.yy.base.g.f == false) goto L5;
        checkChannelLegality(b.a(r7));
    L5:
        this.gameInfo = r7.c;
        this.entry = b.b(r7);
        this.entryInfo = b.o(r7);
        if (b.z(r7) != null) goto L8;
        HashMap<String, Object> r0 = new HashMap(0);
    L9:
        this.extra = r0;
        this.roomId = p1.h(b.a(r7));
        this.password = p1.h(b.K(r7));
        this.pwdToken = p1.h(b.M(r7));
        this.isRejoin = b.O(r7);
        this.headIcon = b.P(r7);
        this.isQuickMatch = b.Q(r7);
        this.isBackToList = b.R(r7);
        this.sex = b.c(r7);
        this.isVipSeat = b.e(r7);
        this.matchedUid = b.f(r7);
        this.cardId = b.g(r7);
        this.postId = b.h(r7);
        this.postToken = b.i(r7);
        this.postPageSource = b.j(r7);
        this.matchGameIds = b.k(r7);
        this.openParty = b.l(r7);
        this.callBack = b.m(r7);
        this.backToChannelList = b.p(r7);
        this.joinChannel = b.q(r7);
        this.showTipsUid = b.r(r7);
        this.showShortTipsUid = b.s(r7);
        this.showInfo = b.t(r7);
        this.backRoomId = b.u(r7);
        this.isInvited = b.v(r7);
        this.roomGameMatchUid = b.w(r7);
        this.roomGameMatchNick = b.x(r7);
        this.roomGameMatchAvatar = b.y(r7);
        this.inGameId = b.A(r7);
        this.joinMemberFrom = b.B(r7);
        this.activityId = b.C(r7);
        this.activityExtend = b.D(r7);
        this.enterUid = b.E(r7);
        this.myUid = b.F(r7);
        this.preSource = b.G(r7);
        this.skipGroupInfoPage = b.H(r7);
        this.forceShowHomePage = b.I(r7);
        this.roomDistributeType = b.J(r7);
        return;
    L8:
        r0 = b.z(r7);
        goto L9
    }

    public EnterParam(EnterParam r7) {
        this.roomId = "";
        this.canAutoOpenDrawerList = true;
        this.mChannelTimingStat = new w2();
        this.roomGameMatchUid = 0;
        this.inGameId = "";
        this.mFromCreateParams = null;
        this.forceExitGame = false;
        this.joinMemberFrom = "0";
        this.preSource = "";
        this.roomDistributeType = 0;
        this.savingStatesForTeamUp = false;
        this.skipGroupInfoPage = false;
        this.isLudoNewUser = false;
        this.forceShowHomePage = false;
        this.forceRePullMsg = false;
        this.msgEnterTime = 0;
        this.reqExtra = null;
        if (com.yy.base.g.f == false) goto L5;
        checkChannelLegality(r7.roomId);
    L5:
        this.gameInfo = r7.gameInfo;
        this.entry = r7.entry;
        HashMap<String, Object> r0 = r7.extra;
        if (r0 != null) goto L8;
        r0 = new HashMap(0);
    L8:
        this.extra = r0;
        this.roomId = p1.h(r7.roomId);
        this.password = p1.h(r7.password);
        this.pwdToken = p1.h(r7.pwdToken);
        this.isRejoin = r7.isRejoin;
        this.headIcon = r7.headIcon;
        this.isQuickMatch = r7.isQuickMatch;
        this.isBackToList = r7.isBackToList;
        this.sex = r7.sex;
        this.isVipSeat = r7.isVipSeat;
        this.matchedUid = r7.matchedUid;
        this.enterStartTime = r7.enterStartTime;
        this.cardId = r7.cardId;
        this.postId = r7.postId;
        this.postToken = r7.postToken;
        this.postPageSource = r7.postPageSource;
        this.matchGameIds = r7.matchGameIds;
        this.openParty = r7.openParty;
        this.backToChannelList = r7.backToChannelList;
        this.canAutoOpenDrawerList = r7.canAutoOpenDrawerList;
        this.mChannelTimingStat = r7.mChannelTimingStat;
        this.joinChannel = r7.joinChannel;
        this.showTipsUid = r7.showTipsUid;
        this.showShortTipsUid = r7.showShortTipsUid;
        this.showInfo = r7.showInfo;
        this.backRoomId = r7.backRoomId;
        this.inGameId = r7.inGameId;
        this.joinMemberFrom = r7.joinMemberFrom;
        this.joinLoadingHasShown = r7.joinLoadingHasShown;
        this.activityId = r7.activityId;
        this.activityExtend = r7.activityExtend;
        this.skipGroupInfoPage = r7.skipGroupInfoPage;
        this.forceShowHomePage = r7.forceShowHomePage;
        this.roomDistributeType = r7.roomDistributeType;
        this.myUid = r7.myUid;
    }

    public static boolean checkChannelLegality(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.logger.m.d("checkChannelLegality", "channel id is null", new Object[0]);
        return false;
    L6:
        Matcher r0 = Pattern.compile("^[0-9]").matcher(r4);
        if (r4.startsWith("C") == false) goto L9;
        return true;
    L9:
        if (r4.startsWith("P") == false) goto L11;
        return true;
    L11:
        if (r0.find() == false) goto L13;
        return true;
    L13:
        if (com.yy.base.utils.g.e() == true) goto L15;
    L19:
        com.yy.base.logger.m.d("checkChannelLegality", "channel id 参数不合法 cid:" + r4, new Object[0]);
        return false;
    L15:
        if (com.yy.base.g.f == false) goto L19;
        throw new IllegalArgumentException("channel id 参数不合法 请联系黄蛟腾 cid:" + r4);
    }

    public static boolean checkChannelLegalityOrEmpty(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L5;
        Matcher r0 = Pattern.compile("^[0-9]").matcher(r4);
        if (r4.startsWith("C") == false) goto L16;
        return true;
    L16:
        if (r4.startsWith("P") == false) goto L18;
        return true;
    L18:
        if (r0.find() == false) goto L20;
        return true;
    L20:
        if (com.yy.base.utils.g.e() == true) goto L22;
    L26:
        com.yy.base.logger.m.d("checkChannelLegality", "channel id 参数不合法 cid:" + r4, new Object[0]);
        return false;
    L22:
        if (com.yy.base.g.f == false) goto L26;
        throw new IllegalArgumentException("channel id 参数不合法 请联系黄蛟腾 cid:" + r4);
    L5:
        if (com.yy.base.utils.g.e() == true) goto L7;
    L11:
        com.yy.base.logger.m.d("checkChannelLegality", "channel id is null", new Object[0]);
        return false;
    L7:
        if (com.yy.base.g.f == false) goto L11;
        throw new IllegalArgumentException("channel id is null 请联系黄蛟腾");
    }

    public static String createJoinSession() {
        int r1 = d1.l("joinrskey", 0) + 1;
        d1.w("joinrskey", r1);
        return "" + System.currentTimeMillis() + SystemClock.uptimeMillis() + r1;
    }

    public static boolean isGameOpenEntry(int r1) {
        if (r1 != e.g) goto L5;
    L10:
        return true;
    L5:
        if (r1 == 117) goto L10;
        if (r1 == 118) goto L10;
        return false;
    }

    public static boolean isGangupHallEntry(int r1) {
        if (r1 != e.v) goto L5;
    L10:
        return true;
    L5:
        if (r1 == e.w) goto L10;
        if (r1 == e.x) goto L10;
        return false;
    }

    public static boolean isValidCid(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        Matcher r0 = Pattern.compile("^[0-9]").matcher(r3);
        if (r3.startsWith("C") == false) goto L8;
    L11:
        return true;
    L8:
        if (r3.startsWith("P") == true) goto L11;
        if (r0.find() == true) goto L11;
        return false;
    }

    public static EnterParam obtain(String r1, int r2) {
        return obtain(r1, r2, null, null);
    }

    public static EnterParam obtain(String r1, int r2, String r3) {
        return obtain(r1, r2, r3, null);
    }

    public static EnterParam obtain(String r1, int r2, String r3, String r4) {
        return obtain(r1, r2, r3, r4, null);
    }

    public static EnterParam obtain(String r0, int r1, String r2, String r3, d r4) {
        b r5 = of(r0);
        b.d(r5, r1);
        b.L(r5, r2);
        b.N(r5, r3);
        b.n(r5, r4);
        return r5.V();
    }

    public static b of(@NonNull com.yy.hiyo.channel.base.c r2) {
        return new b(null).c0(r2).o0("JOIN_SESSION", createJoinSession());
    }

    public static b of(@NonNull String r2) {
        return new b(null).s0(r2).o0("JOIN_SESSION", createJoinSession());
    }

    public static b of(String r3, int r4, String r5) {
        if (p1.G(r3) == false) goto L5;
        com.yy.hiyo.channel.base.c r0 = new com.yy.hiyo.channel.base.c(r3, r4, r5);
    L7:
        return of(r0);
    L5:
        r0 = null;
        goto L7
    }

    public static b of(String r2, String r3, long r4) {
        return new b(null).s0(r2).t0(r3).j0(r4).o0("JOIN_SESSION", createJoinSession());
    }

    public static b of(String r2, String r3, String r4, long r5, String r7) {
        return new b(null).s0(r2).t0(r3).j0(r5).v0(r4).u0(r7).o0("JOIN_SESSION", createJoinSession());
    }

    public static b of(List<String> r2) {
        return new b(null).i0(r2).o0("JOIN_SESSION", createJoinSession());
    }

    public static void openBackChannelAndParty(com.yy.hiyo.channel.base.service.j r4, String r5, Boolean r6) {
        com.yy.base.logger.m.l("EnterParam", "openBackChannelAndParty backChannelId:%s, cid:%s , openParty:%s", new Object[]{r5, r4.e(), r6});
        if (r.e(r5) == true) goto L5;
        EnterParam r7 = of(r5).Z(47).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "4", "-1")).o0("show_window_animation", Boolean.FALSE).o0("subChannelId", r4.e()).l0(r6.booleanValue()).V();
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.f;
        r8.obj = r7;
        com.yy.framework.core.v.r().v(r8);
        return;
    L5:
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, 1, -1, r4.e());
    }

    public static boolean useTextChannelAndVoiceCoexistence() {
        return d1.g("keyvoiceandtextchannelExist", true);
    }

    public void callbackOnError(int r2, String r3) {
        d r0 = this.callBack;
        if (r0 == null) goto L5;
        r0.onError(r2, r3);
    L5:
        this.callBack = null;
    }

    public boolean checkChannelLegality() {
        if (TextUtils.isEmpty(this.roomId) == false) goto L7;
        return true;
    L7:
        return checkChannelLegality(this.roomId);
    }

    public void clear() {
        this.roomId = "";
        this.entry = 0;
        this.entryInfo = null;
        this.gameInfo = null;
        this.isBackToList = false;
        this.isQuickMatch = false;
        this.isVipSeat = false;
        this.matchedUid = 0;
        this.cardId = -1;
        this.matchGameIds = null;
        this.openParty = false;
        this.backToChannelList = false;
        this.callBack = null;
        this.showInfo = null;
        this.backRoomId = "";
        this.roomGameMatchUid = 0;
        this.roomGameMatchNick = "";
        this.roomGameMatchAvatar = null;
        this.inGameId = "";
        this.swipeEnd = false;
        this.enterUid = 0;
        this.myUid = 0;
        this.joinLoadingHasShown = false;
        this.activityId = null;
        this.activityExtend = null;
        this.brctPublishId = "";
        this.guideGameConfig = null;
        this.roomDistributeType = 0;
    }

    public <T> T getExtra(String r2, T r3) {
        HashMap<String, Object> r0 = this.extra;
        if (r0 != null) goto L5;
        return r3;
    L5:
        T r4 = (T) r0.get(r2);
        if (r4 == null) goto L11;
        if (r3 != null) goto L9;
    L10:
        return r4;
    L9:
        if (r4.getClass().isInstance(r3) == true) goto L10;
    L11:
        return r3;
    }

    public long getMsgEnterTime() {
        return this.msgEnterTime;
    }

    public boolean isFromChannelParty() {
        boolean r2 = true;
        if (this.entry != 45) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        Uri r4 = (Uri) getExtra("deep_link", null);
        if (r4 == null) goto L10;
        r0 = r4.getBooleanQueryParameter("isBackToGroup", false);
    L10:
        if (r0 == false) goto L12;
    L18:
        if (r0 == true) goto L27;
        EnterParam r5 = (EnterParam) getExtra("bring_to_front_params", new EnterParam());
        if (r5 != null) goto L22;
        return r0;
    L22:
        if (r5.entry == 45) goto L26;
        r2 = false;
    L26:
        return r2;
    L27:
        return r0;
    L12:
        if (this.entry != 23) goto L18;
        ShowInfo r6 = this.showInfo;
        if (r6 == null) goto L18;
        if (r6.show_type.intValue() != 2) goto L18;
        r0 = true;
        goto L18
    L5:
        r0 = false;
        goto L6
    }

    public boolean isFromMainListenTogether() {
        if (this.extra.containsKey("JOIN_GROUP_FROM") == true) goto L6;
        return false;
    L6:
        if (e.n != ((Integer) getExtra("JOIN_GROUP_FROM", 0)).intValue()) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean isFromMakeTeamUp() {
        if (this.entry != 192) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isFromTeamUpGuide() {
        if (this.entry != e.t) goto L5;
        return true;
    L5:
        return false;
    }

    public void setExtra(String r2, Object r3) {
        if (this.extra != null) goto L5;
        this.extra = new HashMap();
    L5:
        this.extra.put(r2, r3);
    }

    public void setMsgEnterTime(long r1) {
        this.msgEnterTime = r1;
    }

    public String toString() {
        if (com.yy.base.env.l.E() == true) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("EnterParam{roomId='");
        r0.append(this.roomId);
        r0.append('\'');
        r0.append(", isQuickMatch=");
        r0.append(this.isQuickMatch);
        r0.append(", gameId=");
        com.yy.hiyo.channel.base.c r2 = this.gameInfo;
        String r5 = "";
        if (r2 == null) goto L7;
        r5 = r2.a;
    L7:
        r0.append(r5);
        r0.append(", isRejoin=");
        r0.append(this.isRejoin);
        StringBuilder r1 = r0;
    L8:
        r1.append('}');
        return r1.toString();
    L10:
        StringBuilder r3 = new StringBuilder();
        r3.append("EnterParam{roomId='");
        r3.append(this.roomId);
        r3.append('\'');
        r3.append(", entry=");
        r3.append(this.entry);
        r3.append(", gameInfo=");
        r3.append(this.gameInfo);
        r3.append(", isBackToList=");
        r3.append(this.isBackToList);
        r3.append(", sex=");
        r3.append(this.sex);
        r3.append(", password='");
        r3.append(this.password);
        r3.append('\'');
        r3.append(", pwdToken='");
        r3.append(this.pwdToken);
        r3.append('\'');
        r3.append(", isRejoin=");
        r3.append(this.isRejoin);
        r3.append(", headIcon=");
        r3.append(this.headIcon);
        r3.append(", isQuickMatch=");
        r3.append(this.isQuickMatch);
        r3.append(", matchedUid=");
        r3.append(this.matchedUid);
        r3.append(", isVipSeat=");
        r3.append(this.isVipSeat);
        r3.append(", openParty=");
        r3.append(this.openParty);
        r3.append(", openChannelList=");
        r3.append(this.backToChannelList);
        r3.append(", postId=");
        r3.append(this.postId);
        r3.append(", postToken=");
        r3.append(this.postToken);
        r3.append(", postPageSource=");
        r3.append(this.postPageSource);
        r3.append(", matchedUid=");
        r3.append(this.matchedUid);
        r3.append(", pluginType=");
        r3.append(getExtra("pluginType", 0));
        r3.append(", subCId:%s");
        r3.append((String) getExtra("subChannelId", ""));
        r3.append(", mFromCreateParams=");
        r3.append(this.mFromCreateParams);
        r3.append(", swipeEnd=");
        r3.append(this.swipeEnd);
        r3.append(", activityId=");
        r3.append(this.activityId);
        r3.append(", activityExtend=");
        r3.append(this.activityExtend);
        r3.append(", backRoomId=");
        r3.append(this.backRoomId);
        r3.append(", backHandleUri=");
        HashMap<String, Object> r4 = this.extra;
        Object r6 = "";
        if (r4 == null) goto L14;
        r6 = r4.get("back_handle_uri");
    L14:
        r3.append(r6);
        r3.append(", roomDistributeType=");
        r3.append(this.roomDistributeType);
        r3.append(", myUid=");
        r3.append(this.myUid);
        r1 = r3;
        goto L8
    }
}
