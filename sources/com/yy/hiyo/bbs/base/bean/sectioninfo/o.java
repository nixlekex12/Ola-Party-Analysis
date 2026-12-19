package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final a a(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof e) == true) goto L7;
        return null;
    L7:
        return ((e) r1).getBannerSectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final c b(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof f) == true) goto L7;
        return null;
    L7:
        return ((f) r1).getChannelPartySectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final d c(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof g) == true) goto L7;
        return null;
    L7:
        return ((g) r1).getFamilyPartySectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final m d(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof h) == true) goto L7;
        return null;
    L7:
        return ((h) r1).getImageSectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final KtvSectionInfo e(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof i) == true) goto L7;
        return null;
    L7:
        return ((i) r1).getKtvSectionInfo();
    }

    @NotNull
    public static final n f(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new n(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final p g(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof j) == true) goto L7;
        return null;
    L7:
        return ((j) r1).getShareChannelSectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final TextSectionInfo h(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof k) == true) goto L7;
        return null;
    L7:
        return ((k) r1).getTextSectionInfo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final VideoSectionInfo i(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof l) == true) goto L7;
        return null;
    L7:
        return ((l) r1).getVideoSectionInfo();
    }

    public static final boolean j(@NotNull BasePostInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (h(r1) != null) goto L5;
    L19:
        return false;
    L5:
        if (d(r1) != null) goto L19;
        if (i(r1) != null) goto L19;
        if (e(r1) != null) goto L19;
        if (g(r1) != null) goto L19;
        if (c(r1) != null) goto L19;
        if (a(r1) != null) goto L19;
        if (b(r1) != null) goto L19;
        return true;
    }
}
