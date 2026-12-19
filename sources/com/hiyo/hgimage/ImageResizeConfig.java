package com.hiyo.hgimage;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ImageResizeConfig {
    private final boolean enable;

    @Nullable
    private final List<Integer> levelList;

    /* JADX WARN: Multi-variable type inference failed */
    public ImageResizeConfig() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public ImageResizeConfig(boolean r1, @Nullable List<Integer> r2) {
        this.enable = r1;
        this.levelList = r2;
    }

    public /* synthetic */ ImageResizeConfig(boolean r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        this(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageResizeConfig copy$default(ImageResizeConfig r0, boolean r1, List r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.enable;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.levelList;
    L9:
        return r0.copy(r1, r2);
    }

    public final boolean component1() {
        return this.enable;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.levelList;
    }

    @NotNull
    public final ImageResizeConfig copy(boolean r2, @Nullable List<Integer> r3) {
        return new ImageResizeConfig(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ImageResizeConfig) == true) goto L8;
        return false;
    L8:
        ImageResizeConfig r6 = (ImageResizeConfig) r5;
        if (this.enable == r6.enable) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.levelList, r6.levelList) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final List<Integer> getLevelList() {
        return this.levelList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean r0 = this.enable;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = r1 * 31;
        List<Integer> r3 = this.levelList;
        if (r3 != null) goto L8;
        int r4 = 0;
    L10:
        return r2 + r4;
    L8:
        r4 = r3.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "ImageResizeConfig(enable=" + this.enable + ", levelList=" + this.levelList + ')';
    }
}
