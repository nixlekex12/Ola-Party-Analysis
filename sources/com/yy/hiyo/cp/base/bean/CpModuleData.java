package com.yy.hiyo.cp.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CpModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    private String applyPageUrl;

    @KvoFieldAnnotation(name = "kvo_cp_apply_count")
    private long cpApplyCount;

    @KvoFieldAnnotation(name = "kvo_cp_count")
    private int cpCount;

    @KvoFieldAnnotation(name = "kvo_cp_gift_list")
    @Nullable
    private List<Integer> cpGiftList;

    @KvoFieldAnnotation(name = "kvo_cp_info")
    @Nullable
    private a cpInfo;

    @NotNull
    private final CpSeatData cpSeatData;

    @KvoFieldAnnotation(name = "kvo_cp_map")
    @Nullable
    private Map<Long, Long> cpUidMap;

    @KvoFieldAnnotation(name = "kvo_hasMore")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_is_cp")
    private boolean isCp;

    @KvoFieldAnnotation(name = "kvo_is_over_age")
    private boolean isOverAge;

    @KvoFieldAnnotation(name = "kvo_jump_url")
    @NotNull
    private String jumpUrl;

    @NotNull
    private String mainPageUrl;

    @KvoFieldAnnotation(name = "kvo_totalList")
    @NotNull
    private List<f> totalList;

    public CpModuleData() {
        this.isOverAge = true;
        this.cpSeatData = new CpSeatData();
        this.totalList = new ArrayList();
        this.hasMore = true;
        this.isCp = true;
        this.jumpUrl = "";
        this.applyPageUrl = "";
        this.mainPageUrl = "";
    }

    public final void clean() {
        setCpCount(0);
        this.cpSeatData.reset();
        setCpInfo(null);
        setCp(true);
        setCpGiftList(null);
    }

    @NotNull
    public final String getApplyPageUrl() {
        return this.applyPageUrl;
    }

    public final long getCpApplyCount() {
        return this.cpApplyCount;
    }

    public final int getCpCount() {
        return this.cpCount;
    }

    @Nullable
    public final List<Integer> getCpGiftList() {
        return this.cpGiftList;
    }

    @Nullable
    public final a getCpInfo() {
        return this.cpInfo;
    }

    @NotNull
    public final CpSeatData getCpSeatData() {
        return this.cpSeatData;
    }

    @Nullable
    public final Map<Long, Long> getCpUidMap() {
        return this.cpUidMap;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getMainPageUrl() {
        return this.mainPageUrl;
    }

    @NotNull
    public final List<f> getTotalList() {
        return this.totalList;
    }

    public final boolean isCp() {
        return this.isCp;
    }

    public final boolean isOverAge() {
        return this.isOverAge;
    }

    public final void setApplyPageUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.applyPageUrl = r2;
    }

    public final void setCp(boolean r2) {
        setValue("kvo_is_cp", Boolean.valueOf(r2));
    }

    public final void setCpApplyCount(long r1) {
        setValue("kvo_cp_apply_count", Long.valueOf(r1));
    }

    public final void setCpCount(int r2) {
        setValue("kvo_cp_count", Integer.valueOf(r2));
    }

    public final void setCpGiftList(@Nullable List<Integer> r2) {
        setValue("kvo_cp_gift_list", r2);
    }

    public final void setCpInfo(@Nullable a r2) {
        setValue("kvo_cp_info", r2);
    }

    public final void setCpUidMap(@Nullable Map<Long, Long> r2) {
        setValue("kvo_cp_map", r2);
    }

    public final void setHasMore(boolean r2) {
        setValue("kvo_hasMore", Boolean.valueOf(r2));
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_jump_url", r2);
    }

    public final void setMainPageUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mainPageUrl = r2;
    }

    public final void setOverAge(boolean r2) {
        setValue("kvo_is_over_age", Boolean.valueOf(r2));
    }

    public final void setTotalList(@NotNull List<f> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_totalList", r2);
    }
}
