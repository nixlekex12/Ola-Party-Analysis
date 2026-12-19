package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class CampData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_football_max_player")
    private int maxPlayer;

    @KvoFieldAnnotation(name = "kvo_football_max_score")
    private int maxScore;

    @KvoFieldAnnotation(name = "kvo_football_score")
    @NotNull
    private l1 score;

    @KvoFieldAnnotation(name = "kvo_show_football_ui")
    private boolean showFootballUI;

    @KvoFieldAnnotation(name = "kvo_football_team")
    @NotNull
    private y1 team;

    @KvoFieldAnnotation(name = "kvo_football_tip_score")
    private int tipScore;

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

    public CampData() {
        this.score = new l1(0, 0);
        this.team = new y1(kotlin.collections.r.m(), kotlin.collections.r.m());
    }

    public final int getMaxPlayer() {
        return this.maxPlayer;
    }

    public final int getMaxScore() {
        return this.maxScore;
    }

    @NotNull
    public final l1 getScore() {
        return this.score;
    }

    public final boolean getShowFootballUI() {
        return this.showFootballUI;
    }

    @NotNull
    public final y1 getTeam() {
        return this.team;
    }

    public final int getTipScore() {
        return this.tipScore;
    }

    public final void reset() {
        setShowFootballUI(false);
        setScore(new l1(0, 0));
        setTeam(new y1(kotlin.collections.r.m(), kotlin.collections.r.m()));
        setMaxPlayer(0);
        setMaxScore(0);
        setTipScore(0);
    }

    public final void setMaxPlayer(int r2) {
        setValue("kvo_football_max_player", Integer.valueOf(r2));
    }

    public final void setMaxScore(int r2) {
        setValue("kvo_football_max_score", Integer.valueOf(r2));
    }

    public final void setScore(@NotNull l1 r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_football_score", r2);
    }

    public final void setShowFootballUI(boolean r2) {
        setValue("kvo_show_football_ui", Boolean.valueOf(r2));
    }

    public final void setTeam(@NotNull y1 r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_football_team", r2);
    }

    public final void setTipScore(int r2) {
        setValue("kvo_football_tip_score", Integer.valueOf(r2));
    }
}
