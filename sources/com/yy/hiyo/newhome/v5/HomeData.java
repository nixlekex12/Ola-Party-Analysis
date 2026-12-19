package com.yy.hiyo.newhome.v5;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "naviItems")
    @NotNull
    private List<NaviItemV5> naviItems;

    @KvoFieldAnnotation(name = "naviModules")
    @NotNull
    private List<? extends IHomeTabModule> naviModules;

    @KvoFieldAnnotation(name = "realShowingNaviType")
    @Nullable
    private HomeNaviType realShowingNaviType;

    @KvoFieldAnnotation(name = "selectedItem")
    @Nullable
    private NaviItemV5 selectedItem;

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

    public HomeData() {
        this.naviItems = r.m();
        this.naviModules = r.m();
    }

    @NotNull
    public final HomeNaviType getCurrentNaviType() {
        NaviItemV5 r0 = this.selectedItem;
        if (r0 == null) goto L7;
        HomeNaviType r1 = r0.getType();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return HomeNaviType.CHANNEL;
    }

    @NotNull
    public final List<NaviItemV5> getNaviItems() {
        return this.naviItems;
    }

    @NotNull
    public final List<IHomeTabModule> getNaviModules() {
        return this.naviModules;
    }

    @Nullable
    public final HomeNaviType getRealShowingNaviType() {
        return this.realShowingNaviType;
    }

    @Nullable
    public final NaviItemV5 getSelectedItem() {
        return this.selectedItem;
    }

    public final void setNaviItems(@NotNull List<NaviItemV5> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("naviItems", r2);
    }

    public final void setNaviModules(@NotNull List<? extends IHomeTabModule> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("naviModules", r2);
    }

    public final void setRealShowingNaviType(@Nullable HomeNaviType r2) {
        setValue("realShowingNaviType", r2);
    }

    public final void setSelectedItem(@Nullable NaviItemV5 r2) {
        setValue("selectedItem", r2);
    }
}
