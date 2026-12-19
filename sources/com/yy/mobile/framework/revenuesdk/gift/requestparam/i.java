package com.yy.mobile.framework.revenuesdk.gift.requestparam;

import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i {

    @NotNull
    private final List<Integer> a;
    private final int b;
    private final int c;

    @NotNull
    private final List<GiftListFrom> d;
    private final long e;

    @NotNull
    private String f;

    @Metadata
    public static final class a {

        @NotNull
        private final List<Integer> a;
        private int b;
        private int c;

        @NotNull
        private List<? extends GiftListFrom> d;
        private long e;

        public a(@NotNull List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r3, "propsIdList");
            this.a = r3;
            this.d = r.p(new GiftListFrom[]{GiftListFrom.MEMORY, GiftListFrom.FILE, GiftListFrom.REMOTE});
        }

        @NotNull
        public final i a() {
            if (this.d.isEmpty() == true) goto L7;
            return new i(r.U0(r.Z0(this.a)), this.b, this.c, this.d, this.e);
        L7:
            throw new IllegalArgumentException("giftListFromList must not empty");
        }

        @NotNull
        public final a b(int r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a c(int r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a d(long r1) {
            this.e = r1;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull List<Integer> r2, int r3, int r4, @NotNull List<? extends GiftListFrom> r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "propsIdList");
        Intrinsics.checkNotNullParameter(r5, "giftListFromList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = "";
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    @NotNull
    public final List<GiftListFrom> c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    @NotNull
    public final List<Integer> e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof i) == true) goto L8;
        return false;
    L8:
        i r9 = (i) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final long f() {
        return this.e;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "LoadGiftFromIdListParam(propsIdList=" + this.a + ", channelId=" + this.b + ", currencyType=" + this.c + ", giftListFromList=" + this.d + ", uid=" + this.e + ')';
    }
}
