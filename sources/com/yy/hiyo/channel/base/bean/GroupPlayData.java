package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class GroupPlayData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_channel_group_check_role")
    private boolean hasCheckRole;

    @KvoFieldAnnotation(name = "kvo_first_create_channel_group")
    private boolean mFirstCreate;

    @KvoFieldAnnotation(name = "kvo_channel_group_panel_real_status")
    private boolean mIsPanelRealSpread;

    @KvoFieldAnnotation(name = "kvo_channel_group_panel_spread_status")
    private boolean mIsPannelSpread;

    @KvoFieldAnnotation(name = "kvo_channel_group_wait_seat_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<g2> mWaitSeatList;

    @KvoFieldAnnotation(name = "kvo_channel_group_room_panel_mode")
    @NotNull
    private RoomMode roomMode;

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

    public GroupPlayData() {
        this.roomMode = RoomMode.PUBLIC_SCREEN_MODE;
        this.mFirstCreate = true;
        this.mWaitSeatList = new com.yy.base.event.kvo.list.a(this, "kvo_channel_group_wait_seat_list");
    }

    public final boolean getHasCheckRole() {
        return this.hasCheckRole;
    }

    public final boolean getMFirstCreate() {
        return this.mFirstCreate;
    }

    public final boolean getMIsPanelRealSpread() {
        return this.mIsPanelRealSpread;
    }

    public final boolean getMIsPannelSpread() {
        return this.mIsPannelSpread;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<g2> getMWaitSeatList() {
        return this.mWaitSeatList;
    }

    @NotNull
    public final RoomMode getRoomMode() {
        return this.roomMode;
    }

    public final void setHasCheckRole(boolean r1) {
        this.hasCheckRole = r1;
    }

    public final void setMFirstCreate(boolean r1) {
        this.mFirstCreate = r1;
    }

    public final void setMIsPanelRealSpread(boolean r1) {
        this.mIsPanelRealSpread = r1;
    }

    public final void setMIsPannelSpread(boolean r1) {
        this.mIsPannelSpread = r1;
    }

    public final void setMWaitSeatList(@NotNull com.yy.base.event.kvo.list.a<g2> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mWaitSeatList = r2;
    }

    public final void setRoomMode(@NotNull RoomMode r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomMode = r2;
    }
}
