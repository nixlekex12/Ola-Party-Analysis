package com.duowan.hiyo.dress.base.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.yy.base.logger.m;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DressFaceBSInfo {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String key;
    private int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@Nullable List<DressFaceBSInfo> r2) {
            if (r2 != null) goto L4;
        L7:
            boolean r0 = true;
        L8:
            if (r0 == false) goto L11;
            return "";
        L11:
            String r3 = com.yy.base.utils.json.a.o(r2);
            Intrinsics.checkNotNullExpressionValue(r3, "toJson(list)");
            return r3;
        L4:
            if (r2.isEmpty() == true) goto L7;
            r0 = false;
            goto L8
        }

        @Nullable
        public final List<DressFaceBSInfo> b(@Nullable String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L9;
            return null;
        L9:
            return com.yy.base.utils.json.a.i(r4, DressFaceBSInfo.class);
        L7:
            m.d("DressBSInfo", "str2DressBSList error!", new Object[0]);
            return null;
        }
    }

    static {
        Companion = new a(null);
    }

    public DressFaceBSInfo() {
        this.key = "";
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(DressFaceBSInfo.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.duowan.hiyo.dress.base.bean.DressFaceBSInfo");
        DressFaceBSInfo r6 = (DressFaceBSInfo) r5;
        if (Intrinsics.c(this.key, r6.key) == true) goto L16;
        return false;
    L16:
        if (this.value == r6.value) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value * 31) + this.key.hashCode();
    }

    public final void setKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.key = r2;
    }

    public final void setValue(int r1) {
        this.value = r1;
    }
}
