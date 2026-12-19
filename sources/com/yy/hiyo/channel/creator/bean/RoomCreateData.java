package com.yy.hiyo.channel.creator.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.base.bean.b1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.FamilyTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomCreateData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_channel_avatar")
    @NotNull
    private String channelAvatar;

    @KvoFieldAnnotation(name = "kvo_channel_cover_data")
    @NotNull
    private ChannelCoverData channelCoverData;

    @KvoFieldAnnotation(name = "kvo_channel_template_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<ChannelTemplateData> channelTemplateList;

    @Nullable
    private com.yy.hiyo.channel.base.bean.create.a createChannelParam;

    @NotNull
    private final List<Integer> createChannelTabList;
    private boolean createFromHomeBottom;

    @KvoFieldAnnotation(name = "kvo_room_create_permission")
    @NotNull
    private RoomPermissionData createPermission;

    @KvoFieldAnnotation(name = "kvo_channel_cur_seat_pattern_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<e> curSeatPatternList;

    @KvoFieldAnnotation(name = "familyThemes")
    @NotNull
    private List<FamilyTheme> familyThemes;
    private int firstRoomType;

    @Nullable
    private Boolean firstShowBubble;
    private boolean hadShowExpireDialog;
    private boolean isCreateChannel;

    @NotNull
    private String lastCid;

    @NotNull
    private RoomPermissionData lastPermission;
    private int modifyChannelNameLimitTime;

    @Nullable
    private b1 paidLiveConfig;
    private int roleType;

    @KvoFieldAnnotation(name = "kvo_channel_support_seat_pattern_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<e> supportSeatPatternList;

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

    public RoomCreateData() {
        this.familyThemes = r.m();
        this.createPermission = new RoomPermissionData(false, false, false, false, false, false);
        this.lastPermission = new RoomPermissionData(false, false, false, false, false, false);
        this.channelCoverData = new ChannelCoverData("", null, false, 6, null);
        this.lastCid = "";
        this.channelAvatar = "https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png";
        this.channelTemplateList = new com.yy.base.event.kvo.list.a(this, "kvo_channel_template_list");
        this.createChannelTabList = new ArrayList();
        this.supportSeatPatternList = new com.yy.base.event.kvo.list.a(this, "kvo_channel_support_seat_pattern_list");
        this.curSeatPatternList = new com.yy.base.event.kvo.list.a(this, "kvo_channel_cur_seat_pattern_list");
    }

    @NotNull
    public final String getChannelAvatar() {
        return this.channelAvatar;
    }

    @NotNull
    public final ChannelCoverData getChannelCoverData() {
        return this.channelCoverData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<ChannelTemplateData> getChannelTemplateList() {
        return this.channelTemplateList;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.bean.create.a getCreateChannelParam() {
        return this.createChannelParam;
    }

    @NotNull
    public final List<Integer> getCreateChannelTabList() {
        return this.createChannelTabList;
    }

    public final boolean getCreateFromHomeBottom() {
        return this.createFromHomeBottom;
    }

    @NotNull
    public final RoomPermissionData getCreatePermission() {
        return this.createPermission;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<e> getCurSeatPatternList() {
        return this.curSeatPatternList;
    }

    @NotNull
    public final List<FamilyTheme> getFamilyThemes() {
        return this.familyThemes;
    }

    public final int getFirstRoomType() {
        return this.firstRoomType;
    }

    @Nullable
    public final Boolean getFirstShowBubble() {
        return this.firstShowBubble;
    }

    public final boolean getHadShowExpireDialog() {
        return this.hadShowExpireDialog;
    }

    @NotNull
    public final String getLastCid() {
        return this.lastCid;
    }

    @NotNull
    public final RoomPermissionData getLastPermission() {
        return this.lastPermission;
    }

    public final int getModifyChannelNameLimitTime() {
        return this.modifyChannelNameLimitTime;
    }

    @Nullable
    public final b1 getPaidLiveConfig() {
        return this.paidLiveConfig;
    }

    public final int getRoleType() {
        return this.roleType;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<e> getSupportSeatPatternList() {
        return this.supportSeatPatternList;
    }

    public final boolean isCreateChannel() {
        return this.isCreateChannel;
    }

    public final void setChannelAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_channel_avatar", r2);
    }

    public final void setChannelCoverData(@NotNull ChannelCoverData r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_channel_cover_data", r2);
    }

    public final void setCreateChannel(boolean r1) {
        this.isCreateChannel = r1;
    }

    public final void setCreateChannelParam(@Nullable com.yy.hiyo.channel.base.bean.create.a r1) {
        this.createChannelParam = r1;
    }

    public final void setCreateFromHomeBottom(boolean r1) {
        this.createFromHomeBottom = r1;
    }

    public final void setCreatePermission(@NotNull RoomPermissionData r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_room_create_permission", r2);
    }

    public final void setCurSeatPatternList(@NotNull com.yy.base.event.kvo.list.a<e> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_channel_cur_seat_pattern_list", r2);
    }

    public final void setFamilyThemes(@NotNull List<FamilyTheme> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("familyThemes", r2);
    }

    public final void setFirstRoomType(int r1) {
        this.firstRoomType = r1;
    }

    public final void setFirstShowBubble(@Nullable Boolean r1) {
        this.firstShowBubble = r1;
    }

    public final void setHadShowExpireDialog(boolean r1) {
        this.hadShowExpireDialog = r1;
    }

    public final void setLastCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.lastCid = r2;
    }

    public final void setLastPermission(@NotNull RoomPermissionData r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.lastPermission = r2;
    }

    public final void setModifyChannelNameLimitTime(int r1) {
        this.modifyChannelNameLimitTime = r1;
    }

    public final void setPaidLiveConfig(@Nullable b1 r1) {
        this.paidLiveConfig = r1;
    }

    public final void setRoleType(int r1) {
        this.roleType = r1;
    }

    public final void setSupportSeatPatternList(@NotNull com.yy.base.event.kvo.list.a<e> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_channel_support_seat_pattern_list", r2);
    }

    public final boolean supportMoreChatPattern() {
        Iterator<e> r0 = this.supportSeatPatternList.iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        e r1 = r0.next();
        if (Intrinsics.c(r1.b(), "chat") == false) goto L4;
        if (r1.a().contains(2) == true) goto L15;
        if (r1.a().contains(3) == true) goto L28;
        if (r1.a().contains(4) == true) goto L29;
        if (r1.a().contains(5) == false) goto L4;
        return true;
    L29:
        return true;
    L28:
        return true;
    L15:
        return true;
    L17:
        return false;
    }
}
