package com.yy.hiyo.matchlistbase.screening;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FilterConfig extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_filter_end_age")
    private int ageEnd;

    @KvoFieldAnnotation(name = "kvo_filter_start_age")
    private int ageStart;

    @KvoFieldAnnotation(name = "kvo_filter_all_city_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> allCitys;

    @KvoFieldAnnotation(name = "kvo_filter_popular_city_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> popularCitys;

    @KvoFieldAnnotation(name = "kvo_filter_tag_list")
    @NotNull
    private com.yy.base.event.kvo.list.a<Integer> screenUserTags;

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

    public FilterConfig() {
        this.ageStart = 18;
        this.ageEnd = 100;
        this.screenUserTags = new com.yy.base.event.kvo.list.a(this, "kvo_filter_tag_list");
        this.popularCitys = new com.yy.base.event.kvo.list.a(this, "kvo_filter_popular_city_list");
        this.allCitys = new com.yy.base.event.kvo.list.a(this, "kvo_filter_all_city_list");
    }

    public final int getAgeEnd() {
        return this.ageEnd;
    }

    public final int getAgeStart() {
        return this.ageStart;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> getAllCitys() {
        return this.allCitys;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> getPopularCitys() {
        return this.popularCitys;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Integer> getScreenUserTags() {
        return this.screenUserTags;
    }

    public final void setAgeEnd(int r2) {
        setValue("kvo_filter_end_age", Integer.valueOf(r2));
    }

    public final void setAgeStart(int r2) {
        setValue("kvo_filter_start_age", Integer.valueOf(r2));
    }

    public final void setAllCitys(@NotNull com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.allCitys = r2;
    }

    public final void setPopularCitys(@NotNull com.yy.base.event.kvo.list.a<com.yy.hiyo.matchlistbase.screening.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.popularCitys = r2;
    }

    public final void setScreenUserTags(@NotNull com.yy.base.event.kvo.list.a<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.screenUserTags = r2;
    }
}
