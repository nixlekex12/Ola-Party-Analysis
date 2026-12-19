package com.duowan.hiyo.soloshow.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class SoloPageData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_solo_has_mount")
    private boolean hasMount;

    @Nullable
    private SoloShowType lastPageType;

    @KvoFieldAnnotation(name = "kvo_solo_page_load_game_completed")
    private boolean loadGameCompleted;
    private boolean needTrain;

    @KvoFieldAnnotation(name = "kvo_solo_page_type")
    @NotNull
    private SoloShowType pageType;

    @Nullable
    private AvatarPoint point;
    private long uid;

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

    public SoloPageData() {
        this.pageType = SoloShowType.OpenFashionShow;
        this.hasMount = true;
    }

    public final boolean getHasMount() {
        return this.hasMount;
    }

    @Nullable
    public final SoloShowType getLastPageType() {
        return this.lastPageType;
    }

    public final boolean getLoadGameCompleted() {
        return this.loadGameCompleted;
    }

    public final boolean getNeedTrain() {
        return this.needTrain;
    }

    @NotNull
    public final SoloShowType getPageType() {
        return this.pageType;
    }

    @Nullable
    public final AvatarPoint getPoint() {
        return this.point;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void initPageData(@NotNull g r3) {
        Intrinsics.checkNotNullParameter(r3, "soloParam");
        setPageType(r3.m());
        this.uid = r3.n();
        this.needTrain = r3.f();
        this.point = r3.h();
    }

    public final void setHasMount(boolean r2) {
        setValue("kvo_solo_has_mount", Boolean.valueOf(r2));
    }

    public final void setLastPageType(@Nullable SoloShowType r1) {
        this.lastPageType = r1;
    }

    public final void setLoadGameCompleted(boolean r2) {
        setValue("kvo_solo_page_load_game_completed", Boolean.valueOf(r2));
    }

    public final void setNeedTrain(boolean r1) {
        this.needTrain = r1;
    }

    public final void setPageType(@NotNull SoloShowType r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_solo_page_type", r2);
    }

    public final void setPoint(@Nullable AvatarPoint r1) {
        this.point = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
