package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_anchorProgramList")
    @NotNull
    private com.yy.base.event.kvo.list.a<AnchorScheduleInfo> anchorProgramList;

    @KvoFieldAnnotation(name = "kvo_anchorScheduleData")
    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.data.a anchorScheduleData;

    @KvoFieldAnnotation(name = "kvo_cacheVersion")
    @NotNull
    private String cacheVersion;

    @KvoFieldAnnotation(name = "kvo_isHasPermission")
    private boolean isHasPermission;

    @KvoFieldAnnotation(name = "kvo_nextAnchor")
    @Nullable
    private UserInfo nextAnchor;

    @KvoFieldAnnotation(name = "kvo_waitingCount")
    private long waitingAnchorCount;

    @KvoFieldAnnotation(name = "kvo_waitingAnchors")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> waitingAnchors;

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

    public LoopMicModuleData() {
        this.cacheVersion = "";
        this.waitingAnchors = new com.yy.base.event.kvo.list.a(this, "kvo_waitingAnchors");
        this.anchorProgramList = new com.yy.base.event.kvo.list.a(this, "kvo_anchorProgramList");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<AnchorScheduleInfo> getAnchorProgramList() {
        return this.anchorProgramList;
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.radio.lunmic.data.a getAnchorScheduleData() {
        return this.anchorScheduleData;
    }

    @NotNull
    public final String getCacheVersion() {
        return this.cacheVersion;
    }

    @Nullable
    public final UserInfo getNextAnchor() {
        return this.nextAnchor;
    }

    public final long getWaitingAnchorCount() {
        return this.waitingAnchorCount;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getWaitingAnchors() {
        return this.waitingAnchors;
    }

    public final boolean isHasPermission() {
        return this.isHasPermission;
    }

    public final void setAnchorProgramList(@NotNull com.yy.base.event.kvo.list.a<AnchorScheduleInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.anchorProgramList = r2;
    }

    public final void setAnchorScheduleData(@Nullable com.yy.hiyo.channel.plugins.radio.lunmic.data.a r1) {
        this.anchorScheduleData = r1;
    }

    public final void setCacheVersion(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cacheVersion = r2;
    }

    public final void setHasPermission(boolean r1) {
        this.isHasPermission = r1;
    }

    public final void setNextAnchor(@Nullable UserInfo r1) {
        this.nextAnchor = r1;
    }

    public final void setWaitingAnchorCount(long r1) {
        this.waitingAnchorCount = r1;
    }
}
