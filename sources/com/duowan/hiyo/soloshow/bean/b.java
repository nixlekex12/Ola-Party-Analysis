package com.duowan.hiyo.soloshow.bean;

import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final a e = null;
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final Map<DressUpItem, CommodityItem> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull Map<DressUpItem, CommodityItem> r2) {
            Intrinsics.checkNotNullParameter(r2, "mallList");
            String r3 = com.yy.base.utils.json.a.o(r.U0(r2.keySet()));
            if (TextUtils.isEmpty(r3) == true) goto L6;
            String r4 = URLEncoder.encode(r3, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(r4, "encode(text, \"UTF-8\")");
            return r4;
        L6:
            return "";
        }
    }

    static {
        e = new a(null);
    }

    public b(long r2, long r4, @NotNull String r6, @NotNull Map<DressUpItem, CommodityItem> r7) {
        Intrinsics.checkNotNullParameter(r6, "coverUrl");
        Intrinsics.checkNotNullParameter(r7, "mallList");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final Map<DressUpItem, CommodityItem> b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "DressRecommendMallItem(suitId=" + this.a + ", price=" + this.b + ", coverUrl=" + this.c + ", mallList=" + this.d + ')';
    }
}
