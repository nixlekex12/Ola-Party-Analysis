package com.yy.im.parse.item;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i0 extends com.yy.im.parse.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.im.parse.b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public i0(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "parseCtlCallback");
        this.a = r2;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (com.yy.base.g.t == true) goto L8;
        this.a.a(r5, r5.g(), false);
    L8:
        return null;
    }
}
