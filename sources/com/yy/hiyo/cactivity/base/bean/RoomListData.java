package com.yy.hiyo.cactivity.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomListData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String cid;

    @NotNull
    private Page curPage;

    @KvoFieldAnnotation(name = "kvo_has_more")
    private boolean hasMore;

    @KvoFieldAnnotation(name = "kvo_act_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.cactivity.base.bean.a> list;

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

    public RoomListData(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.cid = r3;
        this.list = new com.yy.base.event.kvo.list.a(this, "kvo_act_list");
        Page r4 = new Page.Builder().limit(20L).offset(0L).snap(0L).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder()\n        .limit….snap(0)\n        .build()");
        this.curPage = r4;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final Page getCurPage() {
        return this.curPage;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.cactivity.base.bean.a> getList() {
        return this.list;
    }

    public final void setCurPage(@NotNull Page r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curPage = r2;
    }

    public final void setHasMore(boolean r2) {
        setValue("kvo_has_more", Boolean.valueOf(r2));
    }
}
