package com.hago.android.discover.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.list.KvoPageList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final DiscoverBannerBlockData bannerBlockData;

    @KvoFieldAnnotation(name = "country_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<DiscoverCountryItem> countryList;

    @KvoFieldAnnotation(name = "discover_people_tab_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<DiscoverPeopleTab> discoverPeopleTabList;

    @NotNull
    private final KvoPageList<d> gameMasterList;

    @NotNull
    private final KvoPageList<e> ktvMasterList;

    @KvoFieldAnnotation(name = "master_block")
    @NotNull
    private final com.yy.base.event.kvo.list.a<m> masterBlockData;

    @KvoFieldAnnotation(name = "module_lists")
    @NotNull
    private final com.yy.base.event.kvo.list.a<DiscoverModuleType> moduleLists;

    @NotNull
    private final KvoPageList<g> partyMasterList;

    @NotNull
    private final DiscoverRankListBlockData rankListBlockData;

    @KvoFieldAnnotation(name = "rank_lists")
    @NotNull
    private final com.yy.base.event.kvo.list.a<DiscoverRankListType> rankLists;

    @NotNull
    private final DiscoverRevenueBlockData revenueBlockData;

    @NotNull
    private final DiscoverCountryItem selectedCountry;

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

    public DiscoverModuleData() {
        this.rankLists = new com.yy.base.event.kvo.list.a(this, "rank_lists");
        this.moduleLists = new com.yy.base.event.kvo.list.a(this, "module_lists");
        this.rankListBlockData = new DiscoverRankListBlockData();
        this.revenueBlockData = new DiscoverRevenueBlockData();
        this.bannerBlockData = new DiscoverBannerBlockData();
        this.masterBlockData = new com.yy.base.event.kvo.list.a(this, "master_block");
        this.discoverPeopleTabList = new com.yy.base.event.kvo.list.a(this, "discover_people_tab_list");
        this.selectedCountry = new DiscoverCountryItem();
        this.countryList = new com.yy.base.event.kvo.list.a(this, "country_list");
        this.gameMasterList = new KvoPageList();
        this.partyMasterList = new KvoPageList();
        this.ktvMasterList = new KvoPageList();
    }

    @NotNull
    public final DiscoverBannerBlockData getBannerBlockData() {
        return this.bannerBlockData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<DiscoverCountryItem> getCountryList() {
        return this.countryList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<DiscoverPeopleTab> getDiscoverPeopleTabList() {
        return this.discoverPeopleTabList;
    }

    @NotNull
    public final KvoPageList<d> getGameMasterList() {
        return this.gameMasterList;
    }

    @NotNull
    public final KvoPageList<e> getKtvMasterList() {
        return this.ktvMasterList;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<m> getMasterBlockData() {
        return this.masterBlockData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<DiscoverModuleType> getModuleLists() {
        return this.moduleLists;
    }

    @NotNull
    public final KvoPageList<g> getPartyMasterList() {
        return this.partyMasterList;
    }

    @NotNull
    public final DiscoverRankListBlockData getRankListBlockData() {
        return this.rankListBlockData;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<DiscoverRankListType> getRankLists() {
        return this.rankLists;
    }

    @NotNull
    public final DiscoverRevenueBlockData getRevenueBlockData() {
        return this.revenueBlockData;
    }

    @NotNull
    public final DiscoverCountryItem getSelectedCountry() {
        return this.selectedCountry;
    }
}
