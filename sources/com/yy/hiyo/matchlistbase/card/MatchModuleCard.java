package com.yy.hiyo.matchlistbase.card;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.matchlistbase.matchlist.UpdateType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchModuleCard extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_match_card_module_has_auth")
    private boolean auth;

    @NotNull
    private final MatchAuthTime authTime;

    @KvoFieldAnnotation(name = "kvo_match_card_module_auth_times")
    @NotNull
    private Object authUpdate;

    @KvoFieldAnnotation(name = "kvo_match_card_module_background")
    @NotNull
    private String bg;

    @KvoFieldAnnotation(name = "kvo_match_card_module_card_title")
    @NotNull
    private String cardTitle;

    @NotNull
    private final MatchType cardType;

    @KvoFieldAnnotation(name = "kvo_match_card_module_has_data")
    private boolean hasData;

    @KvoFieldAnnotation(name = "kvo_match_card_module_icon")
    @NotNull
    private String icon;

    @KvoFieldAnnotation(name = "kvo_match_card_module_match_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.user.a> matchList;

    @KvoFieldAnnotation(name = "kvo_match_card_module_text_bg_color")
    @NotNull
    private String textBgColor;

    @NotNull
    private UpdateType updateType;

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

    public MatchModuleCard(@NotNull MatchType r2) {
        Intrinsics.checkNotNullParameter(r2, "cardType");
        this.cardType = r2;
        this.matchList = new com.yy.base.event.kvo.list.a(this, "kvo_match_card_module_match_list");
        this.cardTitle = "";
        this.bg = "";
        this.authUpdate = new Object();
        this.authTime = new MatchAuthTime();
        this.icon = "";
        this.textBgColor = "";
        this.updateType = UpdateType.UNKNOW;
    }

    public final boolean getAuth() {
        return this.auth;
    }

    @NotNull
    public final MatchAuthTime getAuthTime() {
        return this.authTime;
    }

    @NotNull
    public final Object getAuthUpdate() {
        return this.authUpdate;
    }

    @NotNull
    public final String getBg() {
        return this.bg;
    }

    @NotNull
    public final String getCardTitle() {
        return this.cardTitle;
    }

    @NotNull
    public final MatchType getCardType() {
        return this.cardType;
    }

    public final boolean getHasData() {
        return this.hasData;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.user.a> getMatchList() {
        return this.matchList;
    }

    @NotNull
    public final String getTextBgColor() {
        return this.textBgColor;
    }

    @NotNull
    public final UpdateType getUpdateType() {
        return this.updateType;
    }

    public final void resetData() {
        this.matchList.clear();
        setAuth(false);
        this.authTime.resetData();
        this.updateType = UpdateType.UNKNOW;
        setHasData(false);
    }

    public final void setAuth(boolean r2) {
        setValue("kvo_match_card_module_has_auth", Boolean.valueOf(r2));
    }

    public final void setAuthUpdate(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_auth_times", r2);
    }

    public final void setBg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_background", r2);
    }

    public final void setCardTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_card_title", r2);
    }

    public final void setHasData(boolean r2) {
        setValue("kvo_match_card_module_has_data", Boolean.valueOf(r2));
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_icon", r2);
    }

    public final void setTextBgColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_match_card_module_text_bg_color", r2);
    }

    public final void setUpdateType(@NotNull UpdateType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.updateType = r2;
    }
}
