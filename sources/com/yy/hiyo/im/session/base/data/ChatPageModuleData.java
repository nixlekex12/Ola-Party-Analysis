package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.map.s;
import com.yy.hiyo.channel.base.bean.f1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ChatPageModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Map<String, OnlineBean> channelOnLineMap;

    @KvoFieldAnnotation(name = "kvo_channel_tab_party_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<f1> channelPartyList;
    private boolean channelPartyListLimit;

    @NotNull
    private final Map<String, PartyResResultBean> channelPartyResultMap;

    @NotNull
    private final Map<String, WhiteBlackBean> channelWhiteBlackListPermissionMap;

    @KvoFieldAnnotation(name = "kvo_cur_selected_tab")
    @Nullable
    private BaseTab curSelectedTab;

    @KvoFieldAnnotation(name = "kvo_data_fetched")
    private boolean dataFetched;

    @Nullable
    private com.yy.hiyo.im.session.base.data.a enterChannelTabParam;

    @KvoFieldAnnotation(name = "kvo_friend_red_point")
    private int friendRedPoint;
    private boolean hasRequestMark;
    private boolean hasRequestPartyListMark;
    private boolean isShowingTabGuide;

    @KvoFieldAnnotation(name = "kvo_channel_max_party_num")
    private int maxPartyCount;

    @KvoFieldAnnotation(name = "kvo_my_role_map")
    @NotNull
    private final s<String, Integer> myRoleMap;
    private long partyCurrLimit;
    private long partyCurrOffset;
    private long partyCurrSnap;
    private boolean partyHasMore;

    @KvoFieldAnnotation(name = "kvo_party_loading_more")
    private boolean partyLoadingMore;

    @KvoFieldAnnotation(name = "kvo_local_rooms_history")
    @NotNull
    private com.yy.base.event.kvo.list.a<String> roomHistoryList;

    @NotNull
    private final Map<String, RoomKtvInfo> roomKtvMap;

    @KvoFieldAnnotation(name = "kvo_tab_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<BaseTab> tabList;

    @KvoFieldAnnotation(name = "kvo_party_has_more")
    @NotNull
    private Object updateMoreValue;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatPageModuleData() {
        this.tabList = new com.yy.base.event.kvo.list.a(this, "kvo_tab_list");
        this.channelPartyList = new com.yy.base.event.kvo.list.a(this, "kvo_channel_tab_party_list");
        this.updateMoreValue = new Object();
        this.partyHasMore = true;
        this.channelOnLineMap = new LinkedHashMap();
        this.channelPartyResultMap = new LinkedHashMap();
        this.channelWhiteBlackListPermissionMap = new LinkedHashMap();
        this.maxPartyCount = -1;
        this.friendRedPoint = -1;
        this.roomHistoryList = new com.yy.base.event.kvo.list.a(this, "kvo_local_rooms_history");
        this.roomKtvMap = new LinkedHashMap();
        this.myRoleMap = new s(this, "kvo_my_role_map");
    }

    @NotNull
    public final Map<String, OnlineBean> getChannelOnLineMap() {
        return this.channelOnLineMap;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<f1> getChannelPartyList() {
        return this.channelPartyList;
    }

    public final boolean getChannelPartyListLimit() {
        return this.channelPartyListLimit;
    }

    @NotNull
    public final Map<String, PartyResResultBean> getChannelPartyResultMap() {
        return this.channelPartyResultMap;
    }

    @NotNull
    public final Map<String, WhiteBlackBean> getChannelWhiteBlackListPermissionMap() {
        return this.channelWhiteBlackListPermissionMap;
    }

    @Nullable
    public final BaseTab getCurSelectedTab() {
        return this.curSelectedTab;
    }

    public final boolean getDataFetched() {
        return this.dataFetched;
    }

    @Nullable
    public final com.yy.hiyo.im.session.base.data.a getEnterChannelTabParam() {
        return this.enterChannelTabParam;
    }

    public final int getFriendRedPoint() {
        return this.friendRedPoint;
    }

    public final boolean getHasRequestMark() {
        return this.hasRequestMark;
    }

    public final boolean getHasRequestPartyListMark() {
        return this.hasRequestPartyListMark;
    }

    public final int getMaxPartyCount() {
        return this.maxPartyCount;
    }

    @NotNull
    public final s<String, Integer> getMyRoleMap() {
        return this.myRoleMap;
    }

    public final long getPartyCurrLimit() {
        return this.partyCurrLimit;
    }

    public final long getPartyCurrOffset() {
        return this.partyCurrOffset;
    }

    public final long getPartyCurrSnap() {
        return this.partyCurrSnap;
    }

    public final boolean getPartyHasMore() {
        return this.partyHasMore;
    }

    public final boolean getPartyLoadingMore() {
        return this.partyLoadingMore;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getRoomHistoryList() {
        return this.roomHistoryList;
    }

    @NotNull
    public final Map<String, RoomKtvInfo> getRoomKtvMap() {
        return this.roomKtvMap;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<BaseTab> getTabList() {
        return this.tabList;
    }

    @NotNull
    public final Object getUpdateMoreValue() {
        return this.updateMoreValue;
    }

    public final boolean isShowingTabGuide() {
        return this.isShowingTabGuide;
    }

    public final void setChannelPartyListLimit(boolean r1) {
        this.channelPartyListLimit = r1;
    }

    public final void setCurSelectedTab(@Nullable BaseTab r3) {
        BaseTab r0 = this.curSelectedTab;
        if (r0 == null) goto L6;
        r0.setSelect(false);
    L6:
        if (r3 == null) goto L9;
        r3.setSelect(true);
    L9:
        setValue("kvo_cur_selected_tab", r3);
    }

    public final void setDataFetched(boolean r2) {
        setValue("kvo_data_fetched", Boolean.valueOf(r2));
    }

    public final void setEnterChannelTabParam(@Nullable com.yy.hiyo.im.session.base.data.a r1) {
        this.enterChannelTabParam = r1;
    }

    public final void setFriendRedPoint(int r3) {
        if (this.friendRedPoint != r3) goto L5;
        notifyKvoEvent("kvo_friend_red_point");
        return;
    L5:
        setValue("kvo_friend_red_point", Integer.valueOf(r3));
    }

    public final void setHasRequestMark(boolean r1) {
        this.hasRequestMark = r1;
    }

    public final void setHasRequestPartyListMark(boolean r1) {
        this.hasRequestPartyListMark = r1;
    }

    public final void setMaxPartyCount(int r2) {
        setValue("kvo_channel_max_party_num", Integer.valueOf(r2));
    }

    public final void setPartyCurrLimit(long r1) {
        this.partyCurrLimit = r1;
    }

    public final void setPartyCurrOffset(long r1) {
        this.partyCurrOffset = r1;
    }

    public final void setPartyCurrSnap(long r1) {
        this.partyCurrSnap = r1;
    }

    public final void setPartyHasMore(boolean r1) {
        this.partyHasMore = r1;
    }

    public final void setPartyLoadingMore(boolean r2) {
        setValue("kvo_party_loading_more", Boolean.valueOf(r2));
    }

    public final void setRoomHistoryList(@NotNull com.yy.base.event.kvo.list.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomHistoryList = r2;
    }

    public final void setShowingTabGuide(boolean r1) {
        this.isShowingTabGuide = r1;
    }

    public final void setTabList(@NotNull com.yy.base.event.kvo.list.a<BaseTab> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tabList = r2;
    }

    public final void setUpdateMoreValue(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_party_has_more", r2);
    }
}
