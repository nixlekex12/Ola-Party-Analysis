package com.yy.hiyo.share.panel.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SharePanelGroupPageData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "groupList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.group.a> groupList;

    @KvoFieldAnnotation(name = "groupRequestStatus")
    @NotNull
    private RequestStatus groupRequestStatus;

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

    public SharePanelGroupPageData() {
        this.groupList = new com.yy.base.event.kvo.list.a(this, "groupList");
        this.groupRequestStatus = RequestStatus.IDLE;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.share.panel.group.a> getGroupList() {
        return this.groupList;
    }

    @NotNull
    public final RequestStatus getGroupRequestStatus() {
        return this.groupRequestStatus;
    }

    public final void setGroupRequestStatus(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("groupRequestStatus", r2);
    }
}
