package com.duowan.hiyo.dress.innner.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TopMallTab extends com.yy.base.event.kvo.e implements g {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = RemoteMessageConst.Notification.ICON)
    @NotNull
    private String icon;

    @KvoFieldAnnotation(name = "icon_selected")
    @NotNull
    private String icon_selected;

    @NotNull
    private final c key;

    @KvoFieldAnnotation(name = "name")
    @NotNull
    private String name;

    @KvoFieldAnnotation(name = "subTabs")
    @NotNull
    private List<SubMallTab> subTabs;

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

    private TopMallTab(c r1) {
        this.key = r1;
        this.name = "";
        this.icon = "";
        this.icon_selected = "";
        this.subTabs = r.m();
    }

    public /* synthetic */ TopMallTab(c r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getIcon_selected() {
        return this.icon_selected;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public c getKey() {
        return this.key;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public String getName() {
        return this.name;
    }

    @NotNull
    public final List<SubMallTab> getSubTabs() {
        return this.subTabs;
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue(RemoteMessageConst.Notification.ICON, r2);
    }

    public final void setIcon_selected(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("icon_selected", r2);
    }

    public void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("name", r2);
    }

    public final void setSubTabs(@NotNull List<SubMallTab> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("subTabs", r2);
    }

    @NotNull
    public String toString() {
        return "TopMallTab(name='" + getName() + "', icon='" + this.icon + "', icon_selected='" + this.icon_selected + "', id=" + getKey() + ", subTabs=" + this.subTabs + ')';
    }
}
