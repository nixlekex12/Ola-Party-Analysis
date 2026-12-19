package com.yy.hiyo.share.panel.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelFriendPageData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "panelCloseSignal")
    @NotNull
    private Object closePanelSignal;

    @KvoFieldAnnotation(name = "friendList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.friend.a> friendList;

    @KvoFieldAnnotation(name = "friendRequestStatus")
    @NotNull
    private RequestStatus friendRequestStatus;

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

    public SharePanelFriendPageData() {
        this.friendList = new com.yy.base.event.kvo.list.a(this, "friendList");
        this.friendRequestStatus = RequestStatus.IDLE;
        this.closePanelSignal = new Object();
    }

    @NotNull
    public final Object getClosePanelSignal() {
        return this.closePanelSignal;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.friend.a> getFriendList() {
        return this.friendList;
    }

    @NotNull
    public final RequestStatus getFriendRequestStatus() {
        return this.friendRequestStatus;
    }

    public final void setClosePanelSignal(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("panelCloseSignal", r2);
    }

    public final void setFriendRequestStatus(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("friendRequestStatus", r2);
    }
}
