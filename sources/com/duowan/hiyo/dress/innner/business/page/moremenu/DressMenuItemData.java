package com.duowan.hiyo.dress.innner.business.page.moremenu;

import com.live.party.R;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressMenuItemData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "ext")
    @Nullable
    private SoftReference<Object> ext;

    @NotNull
    private final DressMenuId id;

    @KvoFieldAnnotation(name = "redDot")
    private boolean redDot;

    @KvoFieldAnnotation(name = "redNum")
    private long redNum;

    @KvoFieldAnnotation(name = "rightIconRes")
    private int rightIconRes;

    @KvoFieldAnnotation(name = "rightIconUrl")
    @NotNull
    private String rightIconUrl;

    @KvoFieldAnnotation(name = "title")
    @NotNull
    private String title;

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

    public DressMenuItemData(@NotNull DressMenuId r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.id = r2;
        this.title = "";
        this.rightIconUrl = "";
        this.rightIconRes = R.drawable.icon_my_virtual_setting;
    }

    @Nullable
    public final SoftReference<Object> getExt() {
        return this.ext;
    }

    @NotNull
    public final DressMenuId getId() {
        return this.id;
    }

    public final boolean getRedDot() {
        return this.redDot;
    }

    public final long getRedNum() {
        return this.redNum;
    }

    public final int getRightIconRes() {
        return this.rightIconRes;
    }

    @NotNull
    public final String getRightIconUrl() {
        return this.rightIconUrl;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setExt(@Nullable SoftReference<Object> r2) {
        setValue("ext", r2);
    }

    public final void setRedDot(boolean r2) {
        setValue("redDot", Boolean.valueOf(r2));
    }

    public final void setRedNum(long r1) {
        setValue("redNum", Long.valueOf(r1));
    }

    public final void setRightIconRes(int r2) {
        setValue("rightIconRes", Integer.valueOf(r2));
    }

    public final void setRightIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("rightIconUrl", r2);
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("title", r2);
    }
}
