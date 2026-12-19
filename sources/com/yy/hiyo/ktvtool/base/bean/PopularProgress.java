package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class PopularProgress extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cur_level")
    private int curLevel;

    @KvoFieldAnnotation(name = "kvo_cur_score")
    private long curScore;

    @KvoFieldAnnotation(name = "kvo_cur_singer")
    private long curSinger;

    @KvoFieldAnnotation(name = "kvo_jump_h5")
    @NotNull
    private String jumpH5;

    @KvoFieldAnnotation(name = "kvo_add_score")
    private boolean levelUpgrade;

    @KvoFieldAnnotation(name = "kvo_lower")
    private long lower;
    private boolean notifyAnim;

    @KvoFieldAnnotation(name = "kvo_upper")
    private long upper;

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

    public PopularProgress() {
        this.curLevel = 1;
        this.jumpH5 = "";
    }

    public final int getCurLevel() {
        return this.curLevel;
    }

    public final long getCurScore() {
        return this.curScore;
    }

    public final long getCurSinger() {
        return this.curSinger;
    }

    @NotNull
    public final String getJumpH5() {
        return this.jumpH5;
    }

    public final boolean getLevelUpgrade() {
        return this.levelUpgrade;
    }

    public final long getLower() {
        return this.lower;
    }

    public final boolean getNotifyAnim() {
        return this.notifyAnim;
    }

    public final long getUpper() {
        return this.upper;
    }

    public final void notifyUpgrade() {
        notifyKvoEvent("kvo_add_score", Boolean.TRUE);
    }

    public final void reset() {
        this.notifyAnim = false;
        setCurLevel(1);
        setLower(0);
        setUpper(0);
        setCurScore(0);
    }

    public final void setCurLevel(int r2) {
        setValue("kvo_cur_level", Integer.valueOf(r2));
    }

    public final void setCurScore(long r1) {
        setValue("kvo_cur_score", Long.valueOf(r1));
    }

    public final void setCurSinger(long r1) {
        setValue("kvo_cur_singer", Long.valueOf(r1));
    }

    public final void setJumpH5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_jump_h5", r2);
    }

    public final void setLevelUpgrade(boolean r1) {
        this.levelUpgrade = r1;
    }

    public final void setLower(long r1) {
        setValue("kvo_lower", Long.valueOf(r1));
    }

    public final void setNotifyAnim(boolean r1) {
        this.notifyAnim = r1;
    }

    public final void setUpper(long r1) {
        setValue("kvo_upper", Long.valueOf(r1));
    }
}
