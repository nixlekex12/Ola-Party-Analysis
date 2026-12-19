package com.yy.hiyo.bigface.base.data.bean;

import com.yy.appbase.data.FaceDbBean;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class BigFaceTabInfoBean extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_emoji_buy_link")
    @NotNull
    private String buyLink;

    @KvoFieldAnnotation(name = "kvo_emoji_goods_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<b> emojiGoodsList;

    @KvoFieldAnnotation(name = "bigface_page_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<FaceDbBean> emojiList;

    @KvoFieldAnnotation(name = "kvo_emoji_has_available")
    private boolean hasAvailable;

    @KvoFieldAnnotation(name = "kvo_emoji_has_unavailable")
    private boolean hasUnAvailable;

    @KvoFieldAnnotation(name = "bigface_tag_icon")
    @NotNull
    private String iconUrl;

    @KvoFieldAnnotation(name = "kvo_tab_is_offline")
    private boolean isOffline;

    @KvoFieldAnnotation(name = "tab_red_point_version")
    private long redPointVersion;

    @KvoFieldAnnotation(name = "bigface_tag_id")
    private long tabId;
    private int tabType;
    private int themeId;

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

    public BigFaceTabInfoBean() {
        this.tabId = -1;
        this.iconUrl = "";
        this.buyLink = "";
        this.emojiList = new com.yy.base.event.kvo.list.a(this, "bigface_page_list");
        this.emojiGoodsList = new com.yy.base.event.kvo.list.a(this, "kvo_emoji_goods_list");
    }

    @NotNull
    public final String getBuyLink() {
        return this.buyLink;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getEmojiGoodsList() {
        return this.emojiGoodsList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<FaceDbBean> getEmojiList() {
        return this.emojiList;
    }

    public final boolean getHasAvailable() {
        return this.hasAvailable;
    }

    public final boolean getHasUnAvailable() {
        return this.hasUnAvailable;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final long getRedPointVersion() {
        return this.redPointVersion;
    }

    public final long getTabId() {
        return this.tabId;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final int getThemeId() {
        return this.themeId;
    }

    public final boolean isOffline() {
        return this.isOffline;
    }

    public final void setBuyLink(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.buyLink = r2;
    }

    public final void setEmojiGoodsList(@NotNull com.yy.base.event.kvo.list.a<b> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.emojiGoodsList = r2;
    }

    public final void setEmojiList(@NotNull com.yy.base.event.kvo.list.a<FaceDbBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.emojiList = r2;
    }

    public final void setHasAvailable(boolean r1) {
        this.hasAvailable = r1;
    }

    public final void setHasUnAvailable(boolean r1) {
        this.hasUnAvailable = r1;
    }

    public final void setIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.iconUrl = r2;
    }

    public final void setOffline(boolean r1) {
        this.isOffline = r1;
    }

    public final void setRedPointVersion(long r1) {
        this.redPointVersion = r1;
    }

    public final void setTabId(long r1) {
        this.tabId = r1;
    }

    public final void setTabType(int r1) {
        this.tabType = r1;
    }

    public final void setThemeId(int r1) {
        this.themeId = r1;
    }
}
