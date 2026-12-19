package com.yy.hiyo.festival.screen.setting.custom;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomBgBean extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_is_selected")
    private boolean isSelected;

    @NotNull
    private String serialId;

    @KvoFieldAnnotation(name = "kvo_status")
    private int status;

    @KvoFieldAnnotation(name = "kvo_bg_url")
    @NotNull
    private String url;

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

    public CustomBgBean() {
        this.url = "";
        this.serialId = "";
    }

    @NotNull
    public final String getSerialId() {
        return this.serialId;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean r2) {
        setValue("kvo_is_selected", Boolean.valueOf(r2));
    }

    public final void setSerialId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.serialId = r2;
    }

    public final void setStatus(int r2) {
        setValue("kvo_status", Integer.valueOf(r2));
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_bg_url", r2);
    }
}
