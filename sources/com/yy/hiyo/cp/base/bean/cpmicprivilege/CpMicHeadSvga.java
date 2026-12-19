package com.yy.hiyo.cp.base.bean.cpmicprivilege;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class CpMicHeadSvga extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cp_avatar_url")
    @NotNull
    private String cpHeadUrl;
    private long cpUid;

    @KvoFieldAnnotation(name = "kvo_cp_effect_id")
    private long effectId;

    @KvoFieldAnnotation(name = "kvo_cp_effect_url")
    @NotNull
    private String effectSvgaUrl;

    @KvoFieldAnnotation(name = "kvo_cp_effect_remain")
    private long exprire;
    private long refreshTime;

    @KvoFieldAnnotation(name = "kvo_cp_avatar_remain")
    private long remain;

    @KvoFieldAnnotation(name = "kvo_cp_effect_uid")
    private long uid;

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

    public CpMicHeadSvga() {
        this.effectSvgaUrl = "";
        this.cpHeadUrl = "";
    }

    public final void copy(@NotNull CpMicHeadSvga r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        setUid(r3.uid);
        setCpHeadUrl(r3.cpHeadUrl);
        setRemain(r3.remain);
        setExprire(r3.exprire);
        setEffectId(r3.effectId);
        setEffectSvgaUrl(r3.effectSvgaUrl);
        this.cpUid = r3.cpUid;
    }

    @NotNull
    public final String getCpHeadUrl() {
        return this.cpHeadUrl;
    }

    public final long getCpUid() {
        return this.cpUid;
    }

    public final long getEffectId() {
        return this.effectId;
    }

    @NotNull
    public final String getEffectSvgaUrl() {
        return this.effectSvgaUrl;
    }

    public final long getExprire() {
        return this.exprire;
    }

    public final long getRefreshTime() {
        return this.refreshTime;
    }

    public final long getRemain() {
        return this.remain;
    }

    public final long getUid() {
        return this.uid;
    }

    public final boolean isExpire() {
        if (((this.remain * ((long) 1000)) + this.refreshTime) > System.currentTimeMillis()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void reset() {
        setRemain(0);
        setExprire(0);
        setEffectId(0);
        this.cpUid = 0;
        setEffectSvgaUrl("");
        setCpHeadUrl("");
    }

    public final void setCpHeadUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cp_avatar_url", r2);
    }

    public final void setCpUid(long r1) {
        this.cpUid = r1;
    }

    public final void setEffectId(long r1) {
        setValue("kvo_cp_effect_id", Long.valueOf(r1));
    }

    public final void setEffectSvgaUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cp_effect_url", r2);
    }

    public final void setExprire(long r1) {
        setValue("kvo_cp_effect_remain", Long.valueOf(r1));
    }

    public final void setRefreshTime(long r1) {
        this.refreshTime = r1;
    }

    public final void setRemain(long r3) {
        this.refreshTime = System.currentTimeMillis();
        setValue("kvo_cp_avatar_remain", Long.valueOf(r3));
    }

    public final void setUid(long r1) {
        setValue("kvo_cp_effect_uid", Long.valueOf(r1));
    }

    @NotNull
    public String toString() {
        return "{remain = " + this.remain + ", uid = " + this.uid + ", exprire = " + this.exprire + ", effectId = " + this.effectId + ", effectSvgaUrl = " + this.effectSvgaUrl + ",  cpUid = " + this.cpUid + '}';
    }
}
