package com.yy.hiyo.newchannellist;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.newchannellist.data.TabItemInfo;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NewChannelListData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_all_follow_count")
    private int allFollowCount;

    @KvoFieldAnnotation(name = "countries")
    @NotNull
    private List<d> countries;

    @KvoFieldAnnotation(name = "kvo_follow_in_room_user")
    @NotNull
    private final com.yy.base.event.kvo.list.a<com.yy.hiyo.newchannellist.data.a> followInRoomUsers;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> hasTabs;

    @KvoFieldAnnotation(name = "divideLine")
    private boolean isShowDivideLine;

    @KvoFieldAnnotation(name = "kvo_label")
    @NotNull
    private List<k> labelList;

    @KvoFieldAnnotation(name = "nearByCountry")
    @Nullable
    private d nearByCountry;

    @KvoFieldAnnotation(name = "nearByStatus")
    @NotNull
    private i0 nearbyStatus;

    @KvoFieldAnnotation(name = "kvo_recommend_tag")
    @NotNull
    private List<c0> recomTagList;

    @KvoFieldAnnotation(name = "selectedItem")
    @Nullable
    private ListTab selectedItem;

    @KvoFieldAnnotation(name = "kvo_sliding_tab")
    @NotNull
    private List<TabItemInfo> slidingTabInfoList;

    @KvoFieldAnnotation(name = "tabs")
    @NotNull
    private List<ListTab> tabs;

    @NotNull
    private final kotlin.j teamUpFilter$delegate;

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

    public NewChannelListData() {
        this.labelList = r.m();
        this.recomTagList = r.m();
        this.countries = r.m();
        this.hasTabs = com.yy.appbase.safelivedata.a.m.a(Boolean.FALSE);
        this.tabs = r.m();
        this.followInRoomUsers = new com.yy.base.event.kvo.list.a(this, "kvo_follow_in_room_user");
        this.slidingTabInfoList = r.m();
        this.teamUpFilter$delegate = kotlin.k.b(NewChannelListData$teamUpFilter$2.INSTANCE);
        this.nearbyStatus = new i0(false, false, 3, null);
    }

    public static final /* synthetic */ void access$setSlidingTabInfoList(NewChannelListData r0, List r1) {
        r0.setSlidingTabInfoList(r1);
    }

    private final void setSlidingTabInfoList(List<TabItemInfo> r2) {
        setValue("kvo_sliding_tab", r2);
    }

    public final int getAllFollowCount() {
        return this.allFollowCount;
    }

    @NotNull
    public final List<d> getCountries() {
        return this.countries;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.newchannellist.data.a> getFollowInRoomUsers() {
        return this.followInRoomUsers;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Boolean> getHasTabs() {
        return this.hasTabs;
    }

    @NotNull
    public final List<k> getLabelList() {
        return this.labelList;
    }

    @Nullable
    public final d getNearByCountry() {
        return this.nearByCountry;
    }

    @NotNull
    public final i0 getNearbyStatus() {
        return this.nearbyStatus;
    }

    @NotNull
    public final List<c0> getRecomTagList() {
        return this.recomTagList;
    }

    @Nullable
    public final ListTab getSelectedItem() {
        return this.selectedItem;
    }

    @NotNull
    public final List<TabItemInfo> getSlidingTabInfoList() {
        return this.slidingTabInfoList;
    }

    @NotNull
    public final List<ListTab> getTabs() {
        return this.tabs;
    }

    @NotNull
    public final TeamUpFilter getTeamUpFilter() {
        return (TeamUpFilter) this.teamUpFilter$delegate.getValue();
    }

    public final boolean isShowDivideLine() {
        return this.isShowDivideLine;
    }

    public final void setAllFollowCount(int r2) {
        setValue("kvo_all_follow_count", Integer.valueOf(r2));
    }

    public final void setCountries(@NotNull List<d> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("countries", r2);
    }

    public final void setLabelList(@NotNull List<k> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_label", r2);
    }

    public final void setNearByCountry(@Nullable d r4) {
        Iterator<T> r0 = this.slidingTabInfoList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((TabItemInfo) r1).getTab().isNearByV5() == false) goto L4;
    L9:
        TabItemInfo r2 = (TabItemInfo) r1;
        if (r2 == null) goto L16;
        if (r4 == null) goto L14;
        String r3 = r4.c();
        if (r3 == null) goto L14;
    L15:
        r2.setName(r3);
    L14:
        r3 = "";
    L16:
        setValue("nearByCountry", r4);
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void setNearbyStatus(@NotNull i0 r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        com.yy.base.logger.m.l("NewChannelListService", "setNearbyStatus " + r4, new Object[0]);
        setValue("nearByStatus", r4);
    }

    public final void setRecomTagList(@NotNull List<c0> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_recommend_tag", r2);
    }

    public final void setSelectedItem(@Nullable ListTab r4) {
        com.yy.base.logger.m.l("NewChannelListService", "setSelectedItem from " + this.selectedItem + ", to " + r4, new Object[0]);
        setValue("selectedItem", r4);
    }

    public final void setShowDivideLine(boolean r2) {
        setValue("divideLine", Boolean.valueOf(r2));
    }

    public final void setTabs(@NotNull final List<ListTab> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        com.yy.weight.extensions.k.w(this, new NewChannelListData$tabs$1(r2, this));
    }
}
