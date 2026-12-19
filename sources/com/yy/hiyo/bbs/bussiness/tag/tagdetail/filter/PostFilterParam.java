package com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter;

import com.yy.appbase.util.p;
import kotlin.j;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PostFilterParam {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final j<com.yy.hiyo.bbs.base.bean.b> e = null;

    @JvmField
    public static final int f = 0;

    @JvmField
    public static final int g = 0;

    @NotNull
    private final p<Integer> a;

    @NotNull
    private final SexOption b;
    private final boolean c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ com.yy.hiyo.bbs.base.bean.b a(a r0) {
            return r0.b();
        }

        private final com.yy.hiyo.bbs.base.bean.b b() {
            return (com.yy.hiyo.bbs.base.bean.b) PostFilterParam.a().getValue();
        }
    }

    static {
        a r0 = new a(null);
        d = r0;
        e = k.b(PostFilterParam$Companion$bbsConfig$2.INSTANCE);
        com.yy.hiyo.bbs.base.bean.b r1 = a.a(r0);
        if (r1 == null) goto L5;
        int r2 = r1.p();
    L6:
        f = r2;
        com.yy.hiyo.bbs.base.bean.b r3 = a.a(r0);
        if (r3 == null) goto L9;
        int r4 = r3.o();
    L10:
        g = r4;
        return;
    L9:
        r4 = 99;
        goto L10
    L5:
        r2 = 16;
        goto L6
    }

    public PostFilterParam(@NotNull p<Integer> r2, @NotNull SexOption r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "ageRangeOption");
        Intrinsics.checkNotNullParameter(r3, "genderOption");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ j a() {
        return e;
    }

    @NotNull
    public final p<Integer> b() {
        return this.a;
    }

    @NotNull
    public final SexOption c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }
}
