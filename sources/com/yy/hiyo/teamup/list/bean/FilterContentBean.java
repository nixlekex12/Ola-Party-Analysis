package com.yy.hiyo.teamup.list.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class FilterContentBean extends com.yy.base.event.kvo.e {

    @NotNull
    private final String filed;

    @KvoFieldAnnotation(name = "kvo_filter_content_bean_is_select")
    private boolean isSelect;
    private boolean limitless;

    @KvoFieldAnnotation(name = "kvo_filter_content_bean_name")
    @NotNull
    private final String name;

    public FilterContentBean(@NotNull String r2, @NotNull String r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "filed");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.filed = r2;
        this.name = r3;
        this.isSelect = r4;
        this.limitless = r5;
    }

    public /* synthetic */ FilterContentBean(String r2, String r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = false;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = false;
    L8:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public FilterContentBean copy() {
        return new FilterContentBean(this.filed, this.name, this.isSelect, this.limitless);
    }

    @NotNull
    public final String getFiled() {
        return this.filed;
    }

    public final boolean getLimitless() {
        return this.limitless;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void name(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        setValue("kvo_filter_content_bean_name", r2);
    }

    public final void select(boolean r2) {
        setValue("kvo_filter_content_bean_is_select", Boolean.valueOf(r2));
    }

    public final void setLimitless(boolean r1) {
        this.limitless = r1;
    }

    public final void setSelect(boolean r1) {
        this.isSelect = r1;
    }
}
