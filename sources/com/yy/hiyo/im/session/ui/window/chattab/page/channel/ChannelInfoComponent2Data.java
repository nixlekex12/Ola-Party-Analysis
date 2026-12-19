package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelInfoComponent2Data extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "channel_cover")
    @NotNull
    private String channelCover;

    @KvoFieldAnnotation(name = "channel_member")
    @NotNull
    private List<? extends UserInfoKS> channelMember;

    @KvoFieldAnnotation(name = "channel_name")
    @NotNull
    private String channelName;

    @KvoFieldAnnotation(name = "do_not_disturb")
    private boolean doNotDisturb;

    @KvoFieldAnnotation(name = "msg_content")
    @NotNull
    private CharSequence msgContent;

    @KvoFieldAnnotation(name = "msg_tag")
    @NotNull
    private CharSequence msgTag;

    @KvoFieldAnnotation(name = "unread_number")
    private int unreadNumber;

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

    public ChannelInfoComponent2Data() {
        this.channelName = "";
        this.channelCover = "";
        this.channelMember = kotlin.collections.r.m();
        this.msgTag = "";
        this.msgContent = "";
    }

    @NotNull
    public final String getChannelCover() {
        return this.channelCover;
    }

    @NotNull
    public final List<UserInfoKS> getChannelMember() {
        return this.channelMember;
    }

    @NotNull
    public final String getChannelName() {
        return this.channelName;
    }

    public final boolean getDoNotDisturb() {
        return this.doNotDisturb;
    }

    @NotNull
    public final CharSequence getMsgContent() {
        return this.msgContent;
    }

    @NotNull
    public final CharSequence getMsgTag() {
        return this.msgTag;
    }

    public final int getUnreadNumber() {
        return this.unreadNumber;
    }

    public final void setChannelCover(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("channel_cover", r2);
    }

    public final void setChannelMember(@NotNull List<? extends UserInfoKS> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("channel_member", r2);
    }

    public final void setChannelName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("channel_name", r2);
    }

    public final void setDoNotDisturb(boolean r2) {
        setValue("do_not_disturb", Boolean.valueOf(r2));
    }

    public final void setMsgContent(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("msg_content", r2);
    }

    public final void setMsgTag(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("msg_tag", r2);
    }

    public final void setUnreadNumber(int r2) {
        setValue("unread_number", Integer.valueOf(r2));
    }
}
