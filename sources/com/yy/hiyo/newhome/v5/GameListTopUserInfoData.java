package com.yy.hiyo.newhome.v5;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameListTopUserInfoData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "account_change")
    @NotNull
    private Object accountChange;

    @KvoFieldAnnotation(name = "activity")
    @Nullable
    private ActivityBannerInfo activityBannerInfo;

    @KvoFieldAnnotation(name = "bubble_content")
    @NotNull
    private String bubbleContent;

    @KvoFieldAnnotation(name = "coin")
    private long coin;

    @KvoFieldAnnotation(name = "game_anim")
    @NotNull
    private String gameIcon;

    @NotNull
    private String gameId;

    @KvoFieldAnnotation(name = "icon_url")
    @NotNull
    private String iconUrl;

    @KvoFieldAnnotation(name = "icon_jump_url")
    @NotNull
    private String jumpUrl;

    @KvoFieldAnnotation(name = "max_act_id")
    private int maxActId;

    @KvoFieldAnnotation(name = "red_point")
    private boolean redPoint;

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

    public GameListTopUserInfoData() {
        this.maxActId = -1;
        this.iconUrl = "";
        this.jumpUrl = "";
        this.bubbleContent = "";
        this.gameId = "";
        this.gameIcon = "";
        this.accountChange = new Object();
    }

    @NotNull
    public final Object getAccountChange() {
        return this.accountChange;
    }

    @Nullable
    public final ActivityBannerInfo getActivityBannerInfo() {
        return this.activityBannerInfo;
    }

    @NotNull
    public final String getBubbleContent() {
        return this.bubbleContent;
    }

    public final long getCoin() {
        return this.coin;
    }

    @NotNull
    public final String getGameIcon() {
        return this.gameIcon;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getMaxActId() {
        return this.maxActId;
    }

    public final boolean getRedPoint() {
        return this.redPoint;
    }

    public final void notifyAccountChange() {
        notifyKvoEvent("account_change");
    }

    public final void notifyGameIconChange() {
        notifyKvoEvent("game_anim");
    }

    public final void setAccountChange(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.accountChange = r2;
    }

    public final void setActivityBannerInfo(@Nullable ActivityBannerInfo r1) {
        this.activityBannerInfo = r1;
    }

    public final void setBubbleContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("bubble_content", r2);
    }

    public final void setCoin(long r1) {
        this.coin = r1;
    }

    public final void setGameIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameIcon = r2;
    }

    public final void setGameId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameId = r2;
    }

    public final void setIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("icon_url", r2);
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("icon_jump_url", r2);
    }

    public final void setMaxActId(int r2) {
        setValue("max_act_id", Integer.valueOf(r2));
    }

    public final void setRedPoint(boolean r2) {
        setValue("red_point", Boolean.valueOf(r2));
    }
}
