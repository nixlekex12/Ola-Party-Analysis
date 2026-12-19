package com.yy.hiyo.search.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.hiyo.search.base.NSearchRecommendType;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.elastic.SearchUser;
import net.ihago.base.tag.Tag;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "curSearchContent")
    @NotNull
    private String curSearchContent;

    @NotNull
    private final KvoPageList<HomeEntranceStatic> nGameResultList;

    @NotNull
    private final KvoPageList<ChannelResult> nJiayuanResultList;

    @KvoFieldAnnotation(name = "nRecommendMap")
    @NotNull
    private TreeMap<NSearchRecommendType, Object> nRecommendMap;

    @NotNull
    private final KvoPageList<ChannelResult> nRoomResultList;

    @KvoFieldAnnotation(name = "nRoomTypeResultList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<HomeEntranceStatic> nRoomTypeResultList;

    @KvoFieldAnnotation(name = "nTopicResultList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Tag> nTopicResultList;

    @NotNull
    private final KvoPageList<SearchUser> nUserResultList;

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

    public NSearchModuleData() {
        this.curSearchContent = "";
        this.nUserResultList = new KvoPageList();
        this.nGameResultList = new KvoPageList();
        this.nJiayuanResultList = new KvoPageList();
        this.nRoomResultList = new KvoPageList();
        this.nRoomTypeResultList = new com.yy.base.event.kvo.list.a(this, "nRoomTypeResultList");
        this.nTopicResultList = new com.yy.base.event.kvo.list.a(this, "nTopicResultList");
        this.nRecommendMap = new TreeMap();
    }

    @NotNull
    public final String getCurSearchContent() {
        return this.curSearchContent;
    }

    @NotNull
    public final KvoPageList<HomeEntranceStatic> getNGameResultList() {
        return this.nGameResultList;
    }

    @NotNull
    public final KvoPageList<ChannelResult> getNJiayuanResultList() {
        return this.nJiayuanResultList;
    }

    @NotNull
    public final TreeMap<NSearchRecommendType, Object> getNRecommendMap() {
        return this.nRecommendMap;
    }

    @NotNull
    public final KvoPageList<ChannelResult> getNRoomResultList() {
        return this.nRoomResultList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<HomeEntranceStatic> getNRoomTypeResultList() {
        return this.nRoomTypeResultList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Tag> getNTopicResultList() {
        return this.nTopicResultList;
    }

    @NotNull
    public final KvoPageList<SearchUser> getNUserResultList() {
        return this.nUserResultList;
    }

    public final void setCurSearchContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.curSearchContent = r2;
    }

    public final void setNRecommendMap(@NotNull TreeMap<NSearchRecommendType, Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nRecommendMap = r2;
    }
}
