package com.yy.hiyo.cp.base.bean.cpmicprivilege;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CpMicPrivilegeData extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private com.yy.hiyo.cp.base.bean.cpmicprivilege.a cpMicConfigData;

    @KvoFieldAnnotation(name = "kvo_cp_effect_map")
    @NotNull
    private Map<Integer, CpMicHeadSvga> cpSeatEffectMap;

    @Nullable
    private List<CpMicHeadSvga> cpUidEffctList;

    @KvoFieldAnnotation(name = "kvo_gift_tab_id")
    @NotNull
    private String giftTabId;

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

    public CpMicPrivilegeData() {
        this.giftTabId = "";
        this.cpSeatEffectMap = new LinkedHashMap();
    }

    @Nullable
    public final com.yy.hiyo.cp.base.bean.cpmicprivilege.a getCpMicConfigData() {
        return this.cpMicConfigData;
    }

    @NotNull
    public final Map<Integer, CpMicHeadSvga> getCpSeatEffectMap() {
        return this.cpSeatEffectMap;
    }

    @Nullable
    public final List<CpMicHeadSvga> getCpUidEffctList() {
        return this.cpUidEffctList;
    }

    @NotNull
    public final String getGiftTabId() {
        return this.giftTabId;
    }

    public final void reset() {
        setGiftTabId("");
        List<CpMicHeadSvga> r0 = this.cpUidEffctList;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        this.cpMicConfigData = null;
        this.cpSeatEffectMap.clear();
    }

    public final void setCpMicConfigData(@Nullable com.yy.hiyo.cp.base.bean.cpmicprivilege.a r1) {
        this.cpMicConfigData = r1;
    }

    public final void setCpSeatEffectMap(@NotNull Map<Integer, CpMicHeadSvga> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cp_effect_map", r2);
    }

    public final void setCpUidEffctList(@Nullable List<CpMicHeadSvga> r1) {
        this.cpUidEffctList = r1;
    }

    public final void setGiftTabId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_gift_tab_id", r2);
    }
}
