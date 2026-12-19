package com.yy.hiyo.bigface.base.data.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.bigemoji.ETabType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class BigFaceTabTipBean extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "bg_color")
    @NotNull
    private String bgColor;

    @KvoFieldAnnotation(name = "kvo_btn_bg_color")
    @NotNull
    private String btnBgColor;

    @KvoFieldAnnotation(name = "kvo_btn_text_color")
    @NotNull
    private String btnTextColor;

    @KvoFieldAnnotation(name = "button")
    @NotNull
    private String button;

    @KvoFieldAnnotation(name = "kvo_countdown")
    private long countdown;

    @KvoFieldAnnotation(name = "desc")
    @NotNull
    private String desc;

    @KvoFieldAnnotation(name = "kvo_extend")
    @NotNull
    private String extend;

    @KvoFieldAnnotation(name = "icon_url")
    @NotNull
    private String iconUrl;

    @KvoFieldAnnotation(name = "jump_url")
    @NotNull
    private String jumpUrl;

    @KvoFieldAnnotation(name = "kvo_progress")
    private long progress;

    @KvoFieldAnnotation(name = "kvo_progress_target")
    private long progressTarget;

    @KvoFieldAnnotation(name = "tabId")
    private int tabId;

    @KvoFieldAnnotation(name = "tabType")
    private int tabType;

    @KvoFieldAnnotation(name = "text_color")
    @NotNull
    private String textColor;

    @KvoFieldAnnotation(name = "title")
    @NotNull
    private String title;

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

    public BigFaceTabTipBean() {
        this.title = "";
        this.desc = "";
        this.button = "";
        this.jumpUrl = "";
        this.bgColor = "";
        this.textColor = "";
        this.btnBgColor = "";
        this.btnTextColor = "";
        this.iconUrl = "";
        this.extend = "";
        this.tabType = ETabType.UNRECOGNIZED.getValue();
    }

    @NotNull
    public final String getBgColor() {
        return this.bgColor;
    }

    @NotNull
    public final String getBtnBgColor() {
        return this.btnBgColor;
    }

    @NotNull
    public final String getBtnTextColor() {
        return this.btnTextColor;
    }

    @NotNull
    public final String getButton() {
        return this.button;
    }

    public final long getCountdown() {
        return this.countdown;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final String getExtend() {
        return this.extend;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getProgressTarget() {
        return this.progressTarget;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final int getTabType() {
        return this.tabType;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setBgColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.bgColor = r2;
    }

    public final void setBtnBgColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.btnBgColor = r2;
    }

    public final void setBtnTextColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.btnTextColor = r2;
    }

    public final void setButton(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.button = r2;
    }

    public final void setCountdown(long r1) {
        this.countdown = r1;
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    public final void setExtend(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extend = r2;
    }

    public final void setIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.iconUrl = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setProgress(long r1) {
        this.progress = r1;
    }

    public final void setProgressTarget(long r1) {
        this.progressTarget = r1;
    }

    public final void setTabId(int r1) {
        this.tabId = r1;
    }

    public final void setTabType(int r1) {
        this.tabType = r1;
    }

    public final void setTextColor(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.textColor = r2;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.title = r2;
    }

    @NotNull
    public String toString() {
        return "BigFaceTabTipBean(tabId=" + this.tabId + ", title='" + this.title + "', desc='" + this.desc + "', button='" + this.button + "', jumpUrl='" + this.jumpUrl + "', bgColor='" + this.bgColor + "', textColor='" + this.textColor + "', btnBgColor='" + this.btnBgColor + "', btnTextColor='" + this.btnTextColor + "', iconUrl='" + this.iconUrl + "', progress=" + this.progress + ", progressTarget=" + this.progressTarget + ", countdown=" + this.countdown + ", extend='" + this.extend + "', tabType=" + this.tabType + ')';
    }
}
