package com.yy.hiyo.user.base.profilesource;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProfileReportBean implements Serializable {
    private static final int Activity = 0;
    private static final int AddNewFriends = 0;
    private static final int Bbs = 0;
    private static final int BbsLike = 0;
    private static final int BbsNearBy = 0;
    private static final int BbsPostDetail = 0;
    private static final int CP = 0;
    private static final int Channel = 0;
    private static final int Chat = 0;
    private static final int ChatList = 0;
    private static final int CommonFollow = 0;
    private static final int ContactsFriends = 0;
    private static final int DiscoverPeople = 0;
    private static final int DiscoverPeopleArrow = 0;
    private static final int DiscoverPeopleAvatar = 0;
    private static final int DiscoverPeopleGame = 0;
    private static final int DiscoverPeopleSpace = 0;
    private static final int FacebookFriends = 0;
    private static final int Friends = 0;
    private static final int Game = 0;
    private static final int GameHiistory = 0;
    private static final int HistoryRecordPage = 0;
    private static final int HomeDiscoverTab = 0;
    private static final int PlayWithFriends = 0;
    private static final int PostDetailLeftSwipe = 0;
    private static final int RoomGameMatch = 0;
    private static final int Search = 0;

    @NotNull
    public static final a ShowSource = null;
    private static final int TeamUpList = 0;
    private static final int Voter = 0;
    private static final int WhoHasSeenMe = 0;
    private static final int ZaloFriends = 0;

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private static final int f798default = 0;

    @Nullable
    private String actId;

    @Nullable
    private String channelId;

    @Nullable
    private Integer discoverTabBlockItemIndex;

    @Nullable
    private Integer discoverTabBlockType;

    @Nullable
    private Object extObject;

    @Nullable
    private String gid;

    @Nullable
    private Boolean hadShowTip;

    @Nullable
    private Long hidLocation;
    private boolean isVideoMode;

    @Nullable
    private BasePostInfo postInfo;
    private boolean postTab;

    @Nullable
    private Integer showSource;
    private int source;

    @Nullable
    private Long uid;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int A() {
            return ProfileReportBean.access$getSearch$cp();
        }

        public final int B() {
            return ProfileReportBean.access$getTeamUpList$cp();
        }

        public final int C() {
            return ProfileReportBean.access$getWhoHasSeenMe$cp();
        }

        public final int D() {
            return ProfileReportBean.access$getZaloFriends$cp();
        }

        public final int a() {
            return ProfileReportBean.access$getActivity$cp();
        }

        public final int b() {
            return ProfileReportBean.access$getAddNewFriends$cp();
        }

        public final int c() {
            return ProfileReportBean.access$getBbs$cp();
        }

        public final int d() {
            return ProfileReportBean.access$getBbsLike$cp();
        }

        public final int e() {
            return ProfileReportBean.access$getBbsNearBy$cp();
        }

        public final int f() {
            return ProfileReportBean.access$getBbsPostDetail$cp();
        }

        public final int g() {
            return ProfileReportBean.access$getCP$cp();
        }

        public final int h() {
            return ProfileReportBean.access$getChannel$cp();
        }

        public final int i() {
            return ProfileReportBean.access$getChat$cp();
        }

        public final int j() {
            return ProfileReportBean.access$getChatList$cp();
        }

        public final int k() {
            return ProfileReportBean.access$getCommonFollow$cp();
        }

        public final int l() {
            return ProfileReportBean.access$getContactsFriends$cp();
        }

        public final int m() {
            return ProfileReportBean.access$getDefault$cp();
        }

        public final int n() {
            return ProfileReportBean.access$getDiscoverPeople$cp();
        }

        public final int o() {
            return ProfileReportBean.access$getDiscoverPeopleArrow$cp();
        }

        public final int p() {
            return ProfileReportBean.access$getDiscoverPeopleAvatar$cp();
        }

        public final int q() {
            return ProfileReportBean.access$getDiscoverPeopleGame$cp();
        }

        public final int r() {
            return ProfileReportBean.access$getDiscoverPeopleSpace$cp();
        }

        public final int s() {
            return ProfileReportBean.access$getFacebookFriends$cp();
        }

        public final int t() {
            return ProfileReportBean.access$getFriends$cp();
        }

        public final int u() {
            return ProfileReportBean.access$getGame$cp();
        }

        public final int v() {
            return ProfileReportBean.access$getGameHiistory$cp();
        }

        public final int w() {
            return ProfileReportBean.access$getHomeDiscoverTab$cp();
        }

        public final int x() {
            return ProfileReportBean.access$getPlayWithFriends$cp();
        }

        public final int y() {
            return ProfileReportBean.access$getPostDetailLeftSwipe$cp();
        }

        public final int z() {
            return ProfileReportBean.access$getRoomGameMatch$cp();
        }
    }

    static {
        ShowSource = new a(null);
        PlayWithFriends = 1;
        DiscoverPeople = 2;
        Game = 3;
        Channel = 4;
        Search = 5;
        ChatList = 6;
        Chat = 7;
        Bbs = 8;
        Friends = 9;
        Activity = 10;
        BbsNearBy = 14;
        BbsLike = 15;
        BbsPostDetail = 17;
        WhoHasSeenMe = 19;
        RoomGameMatch = 20;
        DiscoverPeopleAvatar = 21;
        DiscoverPeopleArrow = 22;
        DiscoverPeopleGame = 23;
        DiscoverPeopleSpace = 24;
        PostDetailLeftSwipe = 25;
        AddNewFriends = 26;
        FacebookFriends = 27;
        ContactsFriends = 28;
        ZaloFriends = 29;
        TeamUpList = 30;
        HistoryRecordPage = 31;
        HomeDiscoverTab = 32;
        CP = 33;
        CommonFollow = 34;
        Voter = 35;
        GameHiistory = 36;
    }

    public ProfileReportBean() {
        this.showSource = -1;
        this.uid = 0L;
        this.hadShowTip = Boolean.FALSE;
        this.gid = "";
        this.channelId = "";
        this.hidLocation = 0L;
        this.discoverTabBlockType = 0;
        this.discoverTabBlockItemIndex = 0;
    }

    public static final /* synthetic */ int access$getActivity$cp() {
        return Activity;
    }

    public static final /* synthetic */ int access$getAddNewFriends$cp() {
        return AddNewFriends;
    }

    public static final /* synthetic */ int access$getBbs$cp() {
        return Bbs;
    }

    public static final /* synthetic */ int access$getBbsLike$cp() {
        return BbsLike;
    }

    public static final /* synthetic */ int access$getBbsNearBy$cp() {
        return BbsNearBy;
    }

    public static final /* synthetic */ int access$getBbsPostDetail$cp() {
        return BbsPostDetail;
    }

    public static final /* synthetic */ int access$getCP$cp() {
        return CP;
    }

    public static final /* synthetic */ int access$getChannel$cp() {
        return Channel;
    }

    public static final /* synthetic */ int access$getChat$cp() {
        return Chat;
    }

    public static final /* synthetic */ int access$getChatList$cp() {
        return ChatList;
    }

    public static final /* synthetic */ int access$getCommonFollow$cp() {
        return CommonFollow;
    }

    public static final /* synthetic */ int access$getContactsFriends$cp() {
        return ContactsFriends;
    }

    public static final /* synthetic */ int access$getDefault$cp() {
        return f798default;
    }

    public static final /* synthetic */ int access$getDiscoverPeople$cp() {
        return DiscoverPeople;
    }

    public static final /* synthetic */ int access$getDiscoverPeopleArrow$cp() {
        return DiscoverPeopleArrow;
    }

    public static final /* synthetic */ int access$getDiscoverPeopleAvatar$cp() {
        return DiscoverPeopleAvatar;
    }

    public static final /* synthetic */ int access$getDiscoverPeopleGame$cp() {
        return DiscoverPeopleGame;
    }

    public static final /* synthetic */ int access$getDiscoverPeopleSpace$cp() {
        return DiscoverPeopleSpace;
    }

    public static final /* synthetic */ int access$getFacebookFriends$cp() {
        return FacebookFriends;
    }

    public static final /* synthetic */ int access$getFriends$cp() {
        return Friends;
    }

    public static final /* synthetic */ int access$getGame$cp() {
        return Game;
    }

    public static final /* synthetic */ int access$getGameHiistory$cp() {
        return GameHiistory;
    }

    public static final /* synthetic */ int access$getHistoryRecordPage$cp() {
        return HistoryRecordPage;
    }

    public static final /* synthetic */ int access$getHomeDiscoverTab$cp() {
        return HomeDiscoverTab;
    }

    public static final /* synthetic */ int access$getPlayWithFriends$cp() {
        return PlayWithFriends;
    }

    public static final /* synthetic */ int access$getPostDetailLeftSwipe$cp() {
        return PostDetailLeftSwipe;
    }

    public static final /* synthetic */ int access$getRoomGameMatch$cp() {
        return RoomGameMatch;
    }

    public static final /* synthetic */ int access$getSearch$cp() {
        return Search;
    }

    public static final /* synthetic */ int access$getTeamUpList$cp() {
        return TeamUpList;
    }

    public static final /* synthetic */ int access$getVoter$cp() {
        return Voter;
    }

    public static final /* synthetic */ int access$getWhoHasSeenMe$cp() {
        return WhoHasSeenMe;
    }

    public static final /* synthetic */ int access$getZaloFriends$cp() {
        return ZaloFriends;
    }

    public final boolean fromBBS() {
        Integer r0 = this.showSource;
        int r1 = Bbs;
        if (r0 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0.intValue() != r1) goto L8;
        return true;
    }

    public final boolean fromChannel() {
        Integer r0 = this.showSource;
        int r1 = Channel;
        if (r0 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0.intValue() != r1) goto L8;
        return true;
    }

    public final boolean fromGame() {
        Integer r0 = this.showSource;
        int r1 = Game;
        if (r0 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0.intValue() != r1) goto L8;
        return true;
    }

    @Nullable
    public final String getActId() {
        return this.actId;
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final Integer getDiscoverTabBlockItemIndex() {
        return this.discoverTabBlockItemIndex;
    }

    @Nullable
    public final Integer getDiscoverTabBlockType() {
        return this.discoverTabBlockType;
    }

    @Nullable
    public final Object getExtObject() {
        return this.extObject;
    }

    @Nullable
    public final String getGid() {
        return this.gid;
    }

    @Nullable
    public final Boolean getHadShowTip() {
        return this.hadShowTip;
    }

    @Nullable
    public final Long getHidLocation() {
        return this.hidLocation;
    }

    @Nullable
    public final BasePostInfo getPostInfo() {
        return this.postInfo;
    }

    public final boolean getPostTab() {
        return this.postTab;
    }

    @Nullable
    public final Integer getShowSource() {
        return this.showSource;
    }

    public final int getSource() {
        return this.source;
    }

    @Nullable
    public final Long getUid() {
        return this.uid;
    }

    public final boolean isVideoMode() {
        return this.isVideoMode;
    }

    public final void setActId(@Nullable String r1) {
        this.actId = r1;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    public final void setDiscoverTabBlockItemIndex(@Nullable Integer r1) {
        this.discoverTabBlockItemIndex = r1;
    }

    public final void setDiscoverTabBlockType(@Nullable Integer r1) {
        this.discoverTabBlockType = r1;
    }

    public final void setExtObject(@Nullable Object r1) {
        this.extObject = r1;
    }

    public final void setGid(@Nullable String r1) {
        this.gid = r1;
    }

    public final void setHadShowTip(@Nullable Boolean r1) {
        this.hadShowTip = r1;
    }

    public final void setHidLocation(@Nullable Long r1) {
        this.hidLocation = r1;
    }

    public final void setPostInfo(@Nullable BasePostInfo r1) {
        this.postInfo = r1;
    }

    public final void setPostTab(boolean r1) {
        this.postTab = r1;
    }

    public final void setShowSource(@Nullable Integer r1) {
        this.showSource = r1;
    }

    public final void setSource(int r1) {
        this.source = r1;
    }

    public final void setUid(@Nullable Long r1) {
        this.uid = r1;
    }

    public final void setVideoMode(boolean r1) {
        this.isVideoMode = r1;
    }
}
