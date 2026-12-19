package com.yy.hiyo.gamelist.home.roogamematch.bean;

import com.yy.appbase.util.p;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a e = null;

    @NotNull
    private final com.yy.hiyo.gamelist.home.roogamematch.bean.a a;

    @NotNull
    private final p<Integer> b;

    @NotNull
    private final SexOption c;
    private final boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.a r2, @NotNull p<Integer> r3, @NotNull SexOption r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "gameOption");
        Intrinsics.checkNotNullParameter(r3, "ageRangeOption");
        Intrinsics.checkNotNullParameter(r4, "genderOption");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final p<Integer> a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.gamelist.home.roogamematch.bean.a b() {
        return this.a;
    }

    @NotNull
    public final SexOption c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }
}
