package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ABTestBean {

    @NotNull
    private String key;

    @NotNull
    private String value;

    public ABTestBean(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.key = r2;
        this.value = r3;
    }

    public static /* synthetic */ ABTestBean copy$default(ABTestBean r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.key;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.value;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.key;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final ABTestBean copy(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        return new ABTestBean(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ABTestBean) == true) goto L8;
        return false;
    L8:
        ABTestBean r6 = (ABTestBean) r5;
        if (Intrinsics.c(this.key, r6.key) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.value, r6.value) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    public final void setKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.key = r2;
    }

    public final void setValue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.value = r2;
    }

    @NotNull
    public String toString() {
        return "ABTestBean(key=" + this.key + ", value=" + this.value + ')';
    }
}
