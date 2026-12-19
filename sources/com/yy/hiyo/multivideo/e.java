package com.yy.hiyo.multivideo;

import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private ArrayList<com.yy.hiyo.voice.base.bean.d> a;

    @NotNull
    private ArrayList<MicStatusBean> b;

    public e(@NotNull ArrayList<com.yy.hiyo.voice.base.bean.d> r2, @NotNull ArrayList<MicStatusBean> r3) {
        Intrinsics.checkNotNullParameter(r2, "micInfoList");
        Intrinsics.checkNotNullParameter(r3, "micStatusList");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.voice.base.bean.d> a() {
        return this.a;
    }

    @NotNull
    public final ArrayList<MicStatusBean> b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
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
        return "MultiVideoSeatInfo(micInfoList=" + this.a + ", micStatusList=" + this.b + ')';
    }
}
