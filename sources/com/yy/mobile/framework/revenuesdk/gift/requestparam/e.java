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
public final class e {
    private final int a;
    private final int b;

    @NotNull
    private final List<GiftListFrom> c;

    @NotNull
    private final String d;

    @Metadata
    public static final class a {
        private int a;
        private int b;

        @NotNull
        private List<? extends GiftListFrom> c;

        @NotNull
        private String d;

        public a() {
            this.c = r.p(new GiftListFrom[]{GiftListFrom.MEMORY, GiftListFrom.FILE});
            this.d = "";
        }

        @NotNull
        public final e a() {
            if (this.c.isEmpty() == true) goto L7;
            return new e(this.a, this.b, this.c, this.d);
        L7:
            throw new IllegalArgumentException("giftListFromList must not empty");
        }

        @NotNull
        public final a b(int r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final a c(int r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final a d(@NotNull List<? extends GiftListFrom> r2) {
            Intrinsics.checkNotNullParameter(r2, "giftListFromList");
            this.c = r2;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int r2, int r3, @NotNull List<? extends GiftListFrom> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "giftListFromList");
        Intrinsics.checkNotNullParameter(r5, "language");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    @NotNull
    public final List<GiftListFrom> c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoadAllGiftFromCacheParam(channelId=" + this.a + ", currencyType=" + this.b + ", giftListFromList=" + this.c + ", language=" + this.d + ')';
    }
}
