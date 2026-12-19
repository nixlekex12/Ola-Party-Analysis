package com.yy.hiyo.channel.module.recommend.base.bean;

import android.content.Context;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseClassifyChannelTab extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private int categoryId;

    @KvoFieldAnnotation(name = "kvo_tab_channel_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> group;

    @NotNull
    private String icon;

    @KvoFieldAnnotation(name = "kvo_tab_is_select")
    private boolean isSelect;

    @NotNull
    private String name;

    @Nullable
    private Page page;

    @Nullable
    private z pageView;
    private long tabId;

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

    public BaseClassifyChannelTab() {
        this.name = "";
        this.group = new com.yy.base.event.kvo.list.a(this, "kvo_tab_channel_list");
        this.icon = "";
    }

    @NotNull
    public abstract z createPageView(@NotNull Context r1);

    public final void destroyView() {
        this.pageView = null;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> getGroup() {
        return this.group;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Page getPage() {
        return this.page;
    }

    @NotNull
    public final z getPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (this.pageView != null) goto L5;
        this.pageView = createPageView(r2);
    L5:
        z r3 = this.pageView;
        Intrinsics.e(r3);
        return r3;
    }

    public final long getTabId() {
        return this.tabId;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setCategoryId(int r1) {
        this.categoryId = r1;
    }

    public final void setGroup(@NotNull com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.group = r2;
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.icon = r2;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setPage(@Nullable Page r1) {
        this.page = r1;
    }

    public final void setSelect(boolean r2) {
        setValue("kvo_tab_is_select", Boolean.valueOf(r2));
    }

    public final void setTabId(long r1) {
        this.tabId = r1;
    }
}
