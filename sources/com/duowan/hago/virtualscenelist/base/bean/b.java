package com.duowan.hago.virtualscenelist.base.bean;

import android.content.Context;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    private final Context a;

    @NotNull
    private final ThemeInfo b;

    @Nullable
    private Function2<? super ThemeInfo, ? super Boolean, Unit> c;

    @Nullable
    private String d;
    private int e;

    @Nullable
    private h f;

    public static final class a {

        @NotNull
        private final b a;

        public a(@NotNull Context r3, @NotNull ThemeInfo r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "themeInfo");
            this.a = new b(r3, r4, null);
        }

        @NotNull
        public final b a() {
            return this.a;
        }

        @NotNull
        public final a b(@NotNull Function2<? super ThemeInfo, ? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            b.a(this.a, r2);
            return this;
        }

        @NotNull
        public final a c(@Nullable String r2) {
            b.b(this.a, r2);
            return this;
        }

        @NotNull
        public final a d(@Nullable h r2) {
            b.c(this.a, r2);
            return this;
        }

        @NotNull
        public final a e(int r2) {
            b.d(this.a, r2);
            return this;
        }
    }

    private b(Context r1, ThemeInfo r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ b(Context r1, ThemeInfo r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static final /* synthetic */ void a(b r0, Function2 r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void b(b r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void c(b r0, h r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void d(b r0, int r1) {
        r0.e = r1;
    }

    @Nullable
    public final Function2<ThemeInfo, Boolean, Unit> e() {
        return this.c;
    }

    @Nullable
    public final String f() {
        return this.d;
    }

    @NotNull
    public final Context g() {
        return this.a;
    }

    @Nullable
    public final h h() {
        return this.f;
    }

    public final int i() {
        return this.e;
    }

    @NotNull
    public final ThemeInfo j() {
        return this.b;
    }
}
