package com.yy.hiyo.search.base.data;

import com.yy.appbase.recommend.bean.d;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.search.base.data.bean.b;
import com.yy.hiyo.search.base.data.bean.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class HomeSearchModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "getHistoryData")
    @NotNull
    private final com.yy.base.event.kvo.list.a<String> historyData;

    @KvoFieldAnnotation(name = "recommendChannels")
    @NotNull
    private final com.yy.base.event.kvo.list.a<d> recChannels;

    @KvoFieldAnnotation(name = "recommendVoiceRoom")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> recVoiceRoom;
    private int searchClickFrom;

    @KvoFieldAnnotation(name = "searchConfig")
    @Nullable
    private c searchConfigData;

    @KvoFieldAnnotation(name = "hotTagList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<TagBean> tagList;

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

    public HomeSearchModuleData() {
        this.tagList = new com.yy.base.event.kvo.list.a(this, "hotTagList");
        this.recVoiceRoom = new com.yy.base.event.kvo.list.a(this, "recommendVoiceRoom");
        this.recChannels = new com.yy.base.event.kvo.list.a(this, "recommendChannels");
        this.historyData = new com.yy.base.event.kvo.list.a(this, "getHistoryData");
        this.searchClickFrom = 2;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getHistoryData() {
        return this.historyData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<d> getRecChannels() {
        return this.recChannels;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getRecVoiceRoom() {
        return this.recVoiceRoom;
    }

    public final int getSearchClickFrom() {
        return this.searchClickFrom;
    }

    @Nullable
    public final c getSearchConfigData() {
        return this.searchConfigData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<TagBean> getTagList() {
        return this.tagList;
    }

    public final void setSearchClickFrom(int r1) {
        this.searchClickFrom = r1;
    }

    public final void setSearchConfigData(@Nullable c r1) {
        this.searchConfigData = r1;
    }
}
