package com.yy.appbase.recommend.bean;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.GameConveneStatus;
import net.ihago.room.api.rrec.GameStatus;
import net.ihago.room.api.rrec.GangupRoomInfo;
import net.ihago.room.api.rrec.RoomTabItemExtra;
import net.ihago.room.api.rrec.RoomTabItemStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    private int activeLabel;
    private int allGameSeatNum;
    private long allPlayerNum;

    @NotNull
    private String anchorAvatar;

    @NotNull
    private final List<String> avatarList;

    @NotNull
    private final List<String> avatarOnGameSeat;

    @NotNull
    private String backgroundColor;

    @NotNull
    private final List<String> boysOnSeatAvatar;

    @NotNull
    private String brief;
    private int cardLabelId;

    @Nullable
    private String cardLabelMsg;
    private int carouselType;

    @NotNull
    private String channelAvatar;
    private long channelLevel;
    private long channelOnlineCount;
    private int channelVersion;

    @NotNull
    private String city;

    @NotNull
    private String cityIcon;

    @Nullable
    private GroupChatClassificationData classificationData;

    @NotNull
    private final List<String> cmemberAvatars;
    private long cmemberJoined;
    private long cmemberTotal;

    @Nullable
    private h color;
    private long contentTagId;

    @NotNull
    private String contentTagName;
    private long distance;
    private int eventTracking;

    @Nullable
    private i familyUserInfo;
    private int firstType;
    private int freeSeatNum;

    @NotNull
    private String friendAvatar;

    @NotNull
    private final List<String> friendAvatarList;

    @NotNull
    private String friendMsg;
    private boolean fromColdStart;

    @NotNull
    private String gameBackground;

    @NotNull
    private String gameBackgroundPic;
    private int gameConveneStatus;

    @NotNull
    private String gameHeadPic;
    private int gameStatus;

    @Nullable
    private GangupRoomInfo gangupRoomInfo;

    @NotNull
    private final List<String> girlsOnSeatAvatar;

    @NotNull
    private String groupBgUrl;
    private boolean isCityChannel;
    private boolean isDeepLinkFlag;
    private boolean isFixedChannel;
    private boolean isJoined;
    private boolean isOfficialChannel;
    private boolean isRadio;
    private boolean isSameState;
    private boolean isScreenLiving;
    private boolean isUserLinkMic;
    private boolean isVideoPkConnected;

    @Nullable
    private k ktvData;
    private int label;

    @Nullable
    private Object listItem;

    @NotNull
    private final List<String> memberAvatars;

    @NotNull
    private String micConnectAvatar;
    private long micConnectUid;

    @NotNull
    private String middlewareInfo;

    @NotNull
    private String name;
    private int onGameSeatNum;
    private int onSeatNum;

    @NotNull
    private String ownerAvatar;

    @NotNull
    private String ownerBirthday;

    @Nullable
    private String ownerCountry;
    private long ownerGender;

    @NotNull
    private String ownerNick;
    private long ownerUid;
    private boolean pking;
    private long playerNum;
    private int pluginLabelId;

    @Nullable
    private String pluginLabelMsg;
    private int pluginType;
    private int radioRtc;
    private long recomTagId;
    private int roomShowType;
    private int roomStyle;

    @Nullable
    private RoomTabItemExtra roomTabItemExtra;
    private int secondType;

    @NotNull
    private String source;
    private int style;
    private int tabCatId;

    @NotNull
    private String tagId;

    @NotNull
    private String text;
    private int textLabel;

    @Nullable
    private String token;
    private int topTabType;
    private int totalSeatNum;
    private boolean video;

    private c() {
        this.name = "";
        this.ownerNick = "";
        this.ownerAvatar = "";
        this.ownerBirthday = "";
        this.anchorAvatar = "";
        this.city = "";
        this.cityIcon = "";
        this.text = "";
        this.avatarList = new ArrayList();
        this.friendMsg = "";
        this.friendAvatar = "";
        this.tabCatId = -1;
        this.channelAvatar = "";
        this.memberAvatars = new ArrayList();
        this.backgroundColor = "";
        this.friendAvatarList = new ArrayList();
        this.tagId = "";
        this.contentTagName = "";
        this.micConnectAvatar = "";
        this.boysOnSeatAvatar = new ArrayList();
        this.girlsOnSeatAvatar = new ArrayList();
        this.avatarOnGameSeat = new ArrayList();
        this.cmemberAvatars = new ArrayList();
        this.gameHeadPic = "";
        this.gameBackgroundPic = "";
        this.gameBackground = "";
        this.carouselType = -1;
        this.groupBgUrl = "";
        this.brief = "";
        this.middlewareInfo = "";
        this.source = "";
        this.roomStyle = RoomTabItemStyle.GAME_TAB_STYLE.getValue();
        this.gameStatus = GameStatus.GAME_STATUS_NONE.getValue();
        this.gameConveneStatus = GameConveneStatus.GAME_CONVENE_STATUS_NONE.getValue();
        this.channelLevel = -1;
    }

    public /* synthetic */ c(DefaultConstructorMarker r1) {
        this();
    }

    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof c) == false) goto L12;
        c r6 = (c) r5;
        if (Intrinsics.c(getId(), r6.getId()) == true) goto L7;
    L9:
        return false;
    L7:
        if (this.ownerUid != r6.ownerUid) goto L9;
        return true;
    L12:
        return super.equals(r5);
    }

    public final int getActiveLabel() {
        return this.activeLabel;
    }

    public final int getAllGameSeatNum() {
        return this.allGameSeatNum;
    }

    public final long getAllPlayerNum() {
        return this.allPlayerNum;
    }

    @NotNull
    public final String getAnchorAvatar() {
        return this.anchorAvatar;
    }

    @NotNull
    public final List<String> getAvatarList() {
        return this.avatarList;
    }

    @NotNull
    public final List<String> getAvatarOnGameSeat() {
        return this.avatarOnGameSeat;
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final List<String> getBoysOnSeatAvatar() {
        return this.boysOnSeatAvatar;
    }

    @NotNull
    public final String getBrief() {
        return this.brief;
    }

    public final int getCardLabelId() {
        return this.cardLabelId;
    }

    @Nullable
    public final String getCardLabelMsg() {
        return this.cardLabelMsg;
    }

    public final int getCarouselType() {
        return this.carouselType;
    }

    @NotNull
    public final String getChannelAvatar() {
        return this.channelAvatar;
    }

    public final long getChannelLevel() {
        return this.channelLevel;
    }

    public final long getChannelOnlineCount() {
        return this.channelOnlineCount;
    }

    public final int getChannelVersion() {
        return this.channelVersion;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getCityIcon() {
        return this.cityIcon;
    }

    @Nullable
    public final GroupChatClassificationData getClassificationData() {
        return this.classificationData;
    }

    @NotNull
    public final List<String> getCmemberAvatars() {
        return this.cmemberAvatars;
    }

    public final long getCmemberJoined() {
        return this.cmemberJoined;
    }

    public final long getCmemberTotal() {
        return this.cmemberTotal;
    }

    @Nullable
    public final h getColor() {
        return this.color;
    }

    public final long getContentTagId() {
        return this.contentTagId;
    }

    @NotNull
    public final String getContentTagName() {
        return this.contentTagName;
    }

    public final long getDistance() {
        return this.distance;
    }

    public final int getEventTracking() {
        return this.eventTracking;
    }

    @Nullable
    public final i getFamilyUserInfo() {
        return this.familyUserInfo;
    }

    public final int getFirstType() {
        return this.firstType;
    }

    public final int getFreeSeatNum() {
        return this.freeSeatNum;
    }

    @NotNull
    public final String getFriendAvatar() {
        return this.friendAvatar;
    }

    @NotNull
    public final List<String> getFriendAvatarList() {
        return this.friendAvatarList;
    }

    @NotNull
    public final String getFriendMsg() {
        return this.friendMsg;
    }

    public final boolean getFromColdStart() {
        return this.fromColdStart;
    }

    @NotNull
    public final String getGameBackground() {
        return this.gameBackground;
    }

    @NotNull
    public final String getGameBackgroundPic() {
        return this.gameBackgroundPic;
    }

    public final int getGameConveneStatus() {
        return this.gameConveneStatus;
    }

    @NotNull
    public final String getGameHeadPic() {
        return this.gameHeadPic;
    }

    public final int getGameStatus() {
        return this.gameStatus;
    }

    @Nullable
    public final GangupRoomInfo getGangupRoomInfo() {
        return this.gangupRoomInfo;
    }

    @NotNull
    public final List<String> getGirlsOnSeatAvatar() {
        return this.girlsOnSeatAvatar;
    }

    @NotNull
    public final String getGroupBgUrl() {
        return this.groupBgUrl;
    }

    @NotNull
    public abstract String getId();

    @Nullable
    public final k getKtvData() {
        return this.ktvData;
    }

    public final int getLabel() {
        return this.label;
    }

    @Nullable
    public final Object getListItem() {
        return this.listItem;
    }

    @NotNull
    public final List<String> getMemberAvatars() {
        return this.memberAvatars;
    }

    @NotNull
    public final String getMicConnectAvatar() {
        return this.micConnectAvatar;
    }

    public final long getMicConnectUid() {
        return this.micConnectUid;
    }

    @NotNull
    public final String getMiddlewareInfo() {
        return this.middlewareInfo;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getOnGameSeatNum() {
        return this.onGameSeatNum;
    }

    public final int getOnSeatNum() {
        return this.onSeatNum;
    }

    @NotNull
    public final String getOwnerAvatar() {
        return this.ownerAvatar;
    }

    @NotNull
    public final String getOwnerBirthday() {
        return this.ownerBirthday;
    }

    @Nullable
    public final String getOwnerCountry() {
        return this.ownerCountry;
    }

    public final long getOwnerGender() {
        return this.ownerGender;
    }

    @NotNull
    public final String getOwnerNick() {
        return this.ownerNick;
    }

    public final long getOwnerUid() {
        return this.ownerUid;
    }

    public final boolean getPking() {
        return this.pking;
    }

    public final long getPlayerNum() {
        return this.playerNum;
    }

    public final int getPluginLabelId() {
        return this.pluginLabelId;
    }

    @Nullable
    public final String getPluginLabelMsg() {
        return this.pluginLabelMsg;
    }

    public final int getPluginType() {
        return this.pluginType;
    }

    public final int getRadioRtc() {
        return this.radioRtc;
    }

    public final long getRecomTagId() {
        return this.recomTagId;
    }

    public final int getRoomShowType() {
        return this.roomShowType;
    }

    public final int getRoomStyle() {
        return this.roomStyle;
    }

    @Nullable
    public final RoomTabItemExtra getRoomTabItemExtra() {
        return this.roomTabItemExtra;
    }

    public final int getSecondType() {
        return this.secondType;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getTabCatId() {
        return this.tabCatId;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTextLabel() {
        return this.textLabel;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public final int getTopTabType() {
        return this.topTabType;
    }

    public final int getTotalSeatNum() {
        return this.totalSeatNum;
    }

    public final boolean getVideo() {
        return this.video;
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public final boolean isCityChannel() {
        return this.isCityChannel;
    }

    public final boolean isDeepLinkFlag() {
        return this.isDeepLinkFlag;
    }

    public final boolean isFixedChannel() {
        return this.isFixedChannel;
    }

    public final boolean isJoined() {
        return this.isJoined;
    }

    public final boolean isOfficialChannel() {
        return this.isOfficialChannel;
    }

    public final boolean isRadio() {
        return this.isRadio;
    }

    public final boolean isSameState() {
        return this.isSameState;
    }

    public final boolean isScreenLiving() {
        return this.isScreenLiving;
    }

    public final boolean isUserLinkMic() {
        return this.isUserLinkMic;
    }

    public final boolean isVideoPkConnected() {
        return this.isVideoPkConnected;
    }

    public final void setActiveLabel(int r1) {
        this.activeLabel = r1;
    }

    public final void setAllGameSeatNum(int r1) {
        this.allGameSeatNum = r1;
    }

    public final void setAllPlayerNum(long r1) {
        this.allPlayerNum = r1;
    }

    public final void setAnchorAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.anchorAvatar = r2;
    }

    public final void setBackgroundColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.backgroundColor = r2;
    }

    public final void setBrief(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.brief = r2;
    }

    public final void setCardLabelId(int r1) {
        this.cardLabelId = r1;
    }

    public final void setCardLabelMsg(@Nullable String r1) {
        this.cardLabelMsg = r1;
    }

    public final void setCarouselType(int r1) {
        this.carouselType = r1;
    }

    public final void setChannelAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelAvatar = r2;
    }

    public final void setChannelLevel(long r1) {
        this.channelLevel = r1;
    }

    public final void setChannelOnlineCount(long r1) {
        this.channelOnlineCount = r1;
    }

    public final void setChannelVersion(int r1) {
        this.channelVersion = r1;
    }

    public final void setCity(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.city = r2;
    }

    public final void setCityChannel(boolean r1) {
        this.isCityChannel = r1;
    }

    public final void setCityIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cityIcon = r2;
    }

    public final void setClassificationData(@Nullable GroupChatClassificationData r1) {
        this.classificationData = r1;
    }

    public final void setCmemberJoined(long r1) {
        this.cmemberJoined = r1;
    }

    public final void setCmemberTotal(long r1) {
        this.cmemberTotal = r1;
    }

    public final void setColor(@Nullable h r1) {
        this.color = r1;
    }

    public final void setContentTagId(long r1) {
        this.contentTagId = r1;
    }

    public final void setContentTagName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.contentTagName = r2;
    }

    public final void setDeepLinkFlag(boolean r1) {
        this.isDeepLinkFlag = r1;
    }

    public final void setDistance(long r1) {
        this.distance = r1;
    }

    public final void setEventTracking(int r1) {
        this.eventTracking = r1;
    }

    public final void setFamilyUserInfo(@Nullable i r1) {
        this.familyUserInfo = r1;
    }

    public final void setFirstType(int r1) {
        this.firstType = r1;
    }

    public final void setFixedChannel(boolean r1) {
        this.isFixedChannel = r1;
    }

    public final void setFreeSeatNum(int r1) {
        this.freeSeatNum = r1;
    }

    public final void setFriendAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.friendAvatar = r2;
    }

    public final void setFriendMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.friendMsg = r2;
    }

    public final void setFromColdStart(boolean r1) {
        this.fromColdStart = r1;
    }

    public final void setGameBackground(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameBackground = r2;
    }

    public final void setGameBackgroundPic(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameBackgroundPic = r2;
    }

    public final void setGameConveneStatus(int r1) {
        this.gameConveneStatus = r1;
    }

    public final void setGameHeadPic(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameHeadPic = r2;
    }

    public final void setGameStatus(int r1) {
        this.gameStatus = r1;
    }

    public final void setGangupRoomInfo(@Nullable GangupRoomInfo r1) {
        this.gangupRoomInfo = r1;
    }

    public final void setGroupBgUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.groupBgUrl = r2;
    }

    public final void setJoined(boolean r1) {
        this.isJoined = r1;
    }

    public final void setKtvData(@Nullable k r1) {
        this.ktvData = r1;
    }

    public final void setLabel(int r1) {
        this.label = r1;
    }

    public final void setListItem(@Nullable Object r1) {
        this.listItem = r1;
    }

    public final void setMicConnectAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.micConnectAvatar = r2;
    }

    public final void setMicConnectUid(long r1) {
        this.micConnectUid = r1;
    }

    public final void setMiddlewareInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.middlewareInfo = r2;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setOfficialChannel(boolean r1) {
        this.isOfficialChannel = r1;
    }

    public final void setOnGameSeatNum(int r1) {
        this.onGameSeatNum = r1;
    }

    public final void setOnSeatNum(int r1) {
        this.onSeatNum = r1;
    }

    public final void setOwnerAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerAvatar = r2;
    }

    public final void setOwnerBirthday(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerBirthday = r2;
    }

    public final void setOwnerCountry(@Nullable String r1) {
        this.ownerCountry = r1;
    }

    public final void setOwnerGender(long r1) {
        this.ownerGender = r1;
    }

    public final void setOwnerNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerNick = r2;
    }

    public final void setOwnerUid(long r1) {
        this.ownerUid = r1;
    }

    public final void setPking(boolean r1) {
        this.pking = r1;
    }

    public final void setPlayerNum(long r1) {
        this.playerNum = r1;
    }

    public final void setPluginLabelId(int r1) {
        this.pluginLabelId = r1;
    }

    public final void setPluginLabelMsg(@Nullable String r1) {
        this.pluginLabelMsg = r1;
    }

    public final void setPluginType(int r1) {
        this.pluginType = r1;
    }

    public final void setRadio(boolean r1) {
        this.isRadio = r1;
    }

    public final void setRadioRtc(int r1) {
        this.radioRtc = r1;
    }

    public final void setRecomTagId(long r1) {
        this.recomTagId = r1;
    }

    public final void setRoomShowType(int r1) {
        this.roomShowType = r1;
    }

    public final void setRoomStyle(int r1) {
        this.roomStyle = r1;
    }

    public final void setRoomTabItemExtra(@Nullable RoomTabItemExtra r1) {
        this.roomTabItemExtra = r1;
    }

    public final void setSameState(boolean r1) {
        this.isSameState = r1;
    }

    public final void setScreenLiving(boolean r1) {
        this.isScreenLiving = r1;
    }

    public final void setSecondType(int r1) {
        this.secondType = r1;
    }

    public final void setSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.source = r2;
    }

    public final void setStyle(int r1) {
        this.style = r1;
    }

    public final void setTabCatId(int r1) {
        this.tabCatId = r1;
    }

    public final void setTagId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tagId = r2;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }

    public final void setTextLabel(int r1) {
        this.textLabel = r1;
    }

    public final void setToken(@Nullable String r1) {
        this.token = r1;
    }

    public final void setTopTabType(int r1) {
        this.topTabType = r1;
    }

    public final void setTotalSeatNum(int r1) {
        this.totalSeatNum = r1;
    }

    public final void setUserLinkMic(boolean r1) {
        this.isUserLinkMic = r1;
    }

    public final void setVideo(boolean r1) {
        this.video = r1;
    }

    public final void setVideoPkConnected(boolean r1) {
        this.isVideoPkConnected = r1;
    }

    @NotNull
    public String toString() {
        return "Channel(id='" + getId() + "', name='" + this.name + "', label=" + this.label + ", ownerUid=" + this.ownerUid + ", playerNum=" + this.playerNum + ", pluginType=" + this.pluginType + ", cardLabelMsg=" + this.cardLabelMsg + ", cardLabelId=" + this.cardLabelId + ", pluginLabelMsg=" + this.pluginLabelMsg + ",pluginLabelId=" + this.pluginLabelId + ",contentTagId=" + this.contentTagId + ")isSameState=" + this.isSameState + ") textLabel=" + this.textLabel;
    }
}
