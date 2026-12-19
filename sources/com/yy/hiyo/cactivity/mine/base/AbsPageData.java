package com.yy.hiyo.cactivity.mine.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class AbsPageData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private Page curPage;
    private final int flag;

    @KvoFieldAnnotation(name = "kvo_has_more")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_page_data_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> list;

    @NotNull
    private final String tabId;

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

    /* JADX WARN: Multi-variable type inference failed */
    public AbsPageData() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public AbsPageData(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "tabId");
        this.tabId = r3;
        this.flag = r4;
        this.list = new com.yy.base.event.kvo.list.a(this, "kvo_page_data_list");
        Page r5 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n        .limit….snap(0)\n        .build()");
        this.curPage = r5;
        this.hasMore = true;
    }

    public /* synthetic */ AbsPageData(String r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 0;
    L8:
        this(r1, r2);
    }

    @NotNull
    public final Page getCurPage() {
        return this.curPage;
    }

    public final int getFlag() {
        return this.flag;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getList() {
        return this.list;
    }

    @NotNull
    public final String getTabId() {
        return this.tabId;
    }

    public final void setCurPage(@NotNull Page r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curPage = r2;
    }

    public final void setHasMore(boolean r2) {
        setValue("kvo_has_more", Boolean.valueOf(r2));
    }
}
