package com.yy.hiyo.festival.base;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ScreenData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cur_room_bg")
    @NotNull
    private String bgRoom;

    @NotNull
    private List<String> bgSerials;

    @KvoFieldAnnotation(name = "kvo_cur_bg_type")
    private int bgType;

    @KvoFieldAnnotation(name = "kvo_cur_bg_urls")
    @NotNull
    private List<String> bgUrls;

    @NotNull
    private String curCid;

    @NotNull
    private List<String> customBgUrls;

    @KvoFieldAnnotation(name = "kvo_cur_text_content")
    @NotNull
    private String text;

    @KvoFieldAnnotation(name = "kvo_cur_text_color")
    private int textColor;

    @NotNull
    private List<String> textSerials;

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

    public ScreenData() {
        this.curCid = "";
        this.text = "";
        this.textColor = -1;
        this.bgUrls = new ArrayList();
        this.bgRoom = "";
        this.textSerials = new ArrayList();
        this.bgSerials = new ArrayList();
        this.customBgUrls = new ArrayList();
    }

    public final void applyFrom(@NotNull ScreenData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        notifyText(r2.text);
        setTextColor(r2.textColor);
        setBgType(r2.bgType);
        setBgUrls(r2.bgUrls);
    }

    @NotNull
    public final ScreenData copy() {
        ScreenData r0 = new ScreenData();
        r0.curCid = this.curCid;
        r0.text = this.text;
        r0.setTextColor(this.textColor);
        r0.setBgType(this.bgType);
        r0.setBgUrls(this.bgUrls);
        r0.setBgRoom(this.bgRoom);
        return r0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(ScreenData.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.festival.base.ScreenData");
        ScreenData r6 = (ScreenData) r5;
        if (Intrinsics.c(this.text, r6.text) == true) goto L16;
        return false;
    L16:
        if (this.textColor == r6.textColor) goto L19;
        return false;
    L19:
        if (this.bgType == r6.bgType) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.bgUrls, r6.bgUrls) == true) goto L24;
        return false;
    L24:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final String getBgRoom() {
        return this.bgRoom;
    }

    @NotNull
    public final List<String> getBgSerials() {
        return this.bgSerials;
    }

    public final int getBgType() {
        return this.bgType;
    }

    @NotNull
    public final List<String> getBgUrls() {
        return this.bgUrls;
    }

    @NotNull
    public final String getCurCid() {
        return this.curCid;
    }

    @NotNull
    public final List<String> getCustomBgUrls() {
        return this.customBgUrls;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final List<String> getTextSerials() {
        return this.textSerials;
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + this.textColor) * 31) + this.bgType) * 31) + this.bgUrls.hashCode();
    }

    public final void notifyText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        setValue("kvo_cur_text_content", r2);
    }

    public final void reset() {
        this.curCid = "";
        this.text = "";
        setTextColor(-1);
        setBgType(0);
        setBgUrls(new ArrayList());
        setBgRoom("");
        this.textSerials = new ArrayList();
        this.bgSerials = new ArrayList();
        this.customBgUrls = new ArrayList();
    }

    public final void setBgRoom(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cur_room_bg", r2);
    }

    public final void setBgSerials(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.bgSerials = r2;
    }

    public final void setBgType(int r2) {
        setValue("kvo_cur_bg_type", Integer.valueOf(r2));
    }

    public final void setBgUrls(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_cur_bg_urls", r2);
    }

    public final void setCurCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curCid = r2;
    }

    public final void setCustomBgUrls(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.customBgUrls = r2;
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.text = r2;
    }

    public final void setTextColor(int r2) {
        setValue("kvo_cur_text_color", Integer.valueOf(r2));
    }

    public final void setTextSerials(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.textSerials = r2;
    }
}
