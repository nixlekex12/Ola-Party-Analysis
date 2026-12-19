package com.yy.hiyo.festival.screen.setting.predefined;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PredefinedBean extends e {

    @NotNull
    public static final a Companion = null;
    private int bgType;

    @KvoFieldAnnotation(name = "kvo_img")
    @NotNull
    private String imgBg;

    @KvoFieldAnnotation(name = "kvo_is_selected")
    private boolean isSelected;

    @KvoFieldAnnotation(name = "kvo_text")
    @NotNull
    private String text;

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

    public PredefinedBean() {
        this.imgBg = "";
        this.text = "";
    }

    public final int getBgType() {
        return this.bgType;
    }

    @NotNull
    public final String getImgBg() {
        return this.imgBg;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setBgType(int r1) {
        this.bgType = r1;
    }

    public final void setImgBg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_img", r2);
    }

    public final void setSelected(boolean r2) {
        setValue("kvo_is_selected", Boolean.valueOf(r2));
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_text", r2);
    }
}
