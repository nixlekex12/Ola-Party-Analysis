package com.yy.hiyo.channel.module.recommend.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import common.Page;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class DiscoveryChannelData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_cur_selected_tab")
    @Nullable
    private BaseClassifyChannelTab curSelectedTab;

    @KvoFieldAnnotation(name = "kvo_discovery_channel_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<BaseClassifyChannelTab> discoveryChannelList;
    private int fromSource;

    @KvoFieldAnnotation(name = "kvo_label_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> labelList;

    @KvoFieldAnnotation(name = "kvo_recommend_channel_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> recommendChannelList;

    @KvoFieldAnnotation(name = "kvo_recommend_head_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b1> recommendHeadList;

    @NotNull
    private final Map<Long, Page> tabPage;

    @NotNull
    private final Map<Long, Boolean> tabPageLoadMore;

    @KvoFieldAnnotation(name = "kvo_discovery_channel_has_more")
    @NotNull
    private Object updateMoreValue;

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

    public DiscoveryChannelData() {
        this.discoveryChannelList = new com.yy.base.event.kvo.list.a(this, "kvo_discovery_channel_list");
        this.recommendChannelList = new com.yy.base.event.kvo.list.a(this, "kvo_recommend_channel_list");
        this.recommendHeadList = new com.yy.base.event.kvo.list.a(this, "kvo_recommend_head_list");
        this.labelList = new com.yy.base.event.kvo.list.a(this, "kvo_label_list");
        this.tabPage = new LinkedHashMap();
        this.tabPageLoadMore = new LinkedHashMap();
        this.updateMoreValue = new Object();
        this.fromSource = 3;
    }

    @Nullable
    public final BaseClassifyChannelTab getCurSelectedTab() {
        return this.curSelectedTab;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<BaseClassifyChannelTab> getDiscoveryChannelList() {
        return this.discoveryChannelList;
    }

    public final int getFromSource() {
        return this.fromSource;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getLabelList() {
        return this.labelList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> getRecommendChannelList() {
        return this.recommendChannelList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b1> getRecommendHeadList() {
        return this.recommendHeadList;
    }

    @NotNull
    public final Map<Long, Page> getTabPage() {
        return this.tabPage;
    }

    @NotNull
    public final Map<Long, Boolean> getTabPageLoadMore() {
        return this.tabPageLoadMore;
    }

    @NotNull
    public final Object getUpdateMoreValue() {
        return this.updateMoreValue;
    }

    public final void setCurSelectedTab(@Nullable BaseClassifyChannelTab r3) {
        BaseClassifyChannelTab r0 = this.curSelectedTab;
        if (r0 == null) goto L6;
        r0.setSelect(false);
    L6:
        if (r3 == null) goto L9;
        r3.setSelect(true);
    L9:
        setValue("kvo_cur_selected_tab", r3);
    }

    public final void setFromSource(int r1) {
        this.fromSource = r1;
    }

    public final void setUpdateMoreValue(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_discovery_channel_has_more", r2);
    }
}
