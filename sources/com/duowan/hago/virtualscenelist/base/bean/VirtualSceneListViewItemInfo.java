package com.duowan.hago.virtualscenelist.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@DontProguardClass
public final class VirtualSceneListViewItemInfo extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String bannerUrl;
    private boolean isBanner;

    @KvoFieldAnnotation(name = "kvo_selected")
    private boolean isSelected;

    @NotNull
    private final VirtualSceneListItemInfo itemInfo;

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

    public VirtualSceneListViewItemInfo(@NotNull VirtualSceneListItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "itemInfo");
        this.itemInfo = r2;
    }

    @Nullable
    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    @NotNull
    public final VirtualSceneListItemInfo getItemInfo() {
        return this.itemInfo;
    }

    public final boolean isBanner() {
        return this.isBanner;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setBanner(boolean r1) {
        this.isBanner = r1;
    }

    public final void setBannerUrl(@Nullable String r1) {
        this.bannerUrl = r1;
    }

    public final void setSelected(boolean r1) {
        this.isSelected = r1;
    }
}
