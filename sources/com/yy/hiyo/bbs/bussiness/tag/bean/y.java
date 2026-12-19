package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements e0 {

    @NotNull
    private final List<TagBean> a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public y(@NotNull List<TagBean> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "tagList");
        Intrinsics.checkNotNullParameter(r3, "token");
        this.a = r2;
        this.b = r3;
        String r4 = x1.v(CommonExtensionsKt.d(160).intValue(), CommonExtensionsKt.d(90).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(16…p2Px(), 90.dp2Px(), true)");
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final List<TagBean> b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof y) == true) goto L8;
        return false;
    L8:
        y r6 = (y) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "TagModuleBean(tagList=" + this.a + ", token=" + this.b + ')';
    }
}
