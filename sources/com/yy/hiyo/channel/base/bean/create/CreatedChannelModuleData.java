package com.yy.hiyo.channel.base.bean.create;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CreatedChannelModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_can_create_channel")
    private boolean canCreateChannel;

    @KvoFieldAnnotation(name = "kvo_created_channels")
    @NotNull
    private final com.yy.base.event.kvo.list.a<MyJoinChannelItem> createdChannels;

    @KvoFieldAnnotation(name = "kvo_boolean_data_fetched")
    private boolean dataFetched;

    @KvoFieldAnnotation(name = "kvo_my_created_channel_count")
    private int myChannelCount;

    @KvoFieldAnnotation(name = "kvo_channel_permission")
    @Nullable
    private ChannelPermissionData permissionData;

    @KvoFieldAnnotation(name = "kvo_select_channel")
    @NotNull
    private String selectChannel;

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

    public CreatedChannelModuleData() {
        this.createdChannels = new com.yy.base.event.kvo.list.a(this, "kvo_created_channels");
        this.myChannelCount = -1;
        this.selectChannel = "";
    }

    public final boolean getCanCreateChannel() {
        return this.canCreateChannel;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<MyJoinChannelItem> getCreatedChannels() {
        return this.createdChannels;
    }

    public final boolean getDataFetched() {
        return this.dataFetched;
    }

    public final int getMyChannelCount() {
        return this.myChannelCount;
    }

    @Nullable
    public final ChannelPermissionData getPermissionData() {
        return this.permissionData;
    }

    @NotNull
    public final String getSelectChannel() {
        return this.selectChannel;
    }

    public final void setCanCreateChannel(boolean r2) {
        setValue("kvo_can_create_channel", Boolean.valueOf(r2));
    }

    public final void setDataFetched(boolean r2) {
        setValue("kvo_boolean_data_fetched", Boolean.valueOf(r2));
    }

    public final void setMyChannelCount(int r2) {
        setValue("kvo_my_created_channel_count", Integer.valueOf(r2));
    }

    public final void setPermissionData(@Nullable ChannelPermissionData r2) {
        setValue("kvo_channel_permission", r2);
    }

    public final void setSelectChannel(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_select_channel", r2);
    }
}
