package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends GiftItemInfo.UrlPrefix {

    @NotNull
    public static final a f = null;

    @SerializedName("expireSecond")
    private long a;

    @SerializedName("singleSvgaList")
    @Nullable
    private List<String> b;

    @SerializedName("gradeSvgaList")
    @Nullable
    private List<n> c;

    @SerializedName("bgVideo")
    @NotNull
    private String d;

    @SerializedName("bgNum")
    private long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public b() {
        this.d = "";
    }

    public final long a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        String r0 = com.yy.hiyo.wallet.base.revenue.gift.c.C(this.d, this.urlPrefix);
        Intrinsics.checkNotNullExpressionValue(r0, "tryReplaceUrlPrefix(bgVideo, urlPrefix)");
        return r0;
    }

    @Nullable
    public final List<n> c() {
        return this.c;
    }

    @NotNull
    public final List<String> d() {
        ArrayList r0 = new ArrayList();
        List<String> r1 = this.b;
        if (r1 == null) goto L10;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        String r3 = (String) r2.next();
        if (CommonExtensionsKt.k(r3) == false) goto L6;
        String r4 = com.yy.hiyo.wallet.base.revenue.gift.c.C(r3, this.urlPrefix);
        Intrinsics.checkNotNullExpressionValue(r4, "tryReplaceUrlPrefix(it, urlPrefix)");
        r0.add(r4);
    L10:
        return r0;
    }

    @NotNull
    public final String e() {
        List<String> r0 = this.b;
        if (r0 == null) goto L5;
        int r1 = r0.size();
    L7:
        if (r1 > 0) goto L9;
        return "";
    L9:
        int r2 = Random.Default.nextInt(r1);
        List<String> r3 = this.b;
        String r4 = null;
        if (r3 == null) goto L12;
        String r5 = (String) r.j0(r3);
    L13:
        if (r2 >= r1) goto L21;
        List<String> r6 = this.b;
        if (r6 == null) goto L18;
        r4 = (String) r.k0(r6, r2);
    L18:
        if (CommonExtensionsKt.k(r4) == false) goto L21;
        r5 = r4;
    L21:
        if (CommonExtensionsKt.k(r5) == false) goto L24;
        String r7 = com.yy.hiyo.wallet.base.revenue.gift.c.C(r5, this.urlPrefix);
        Intrinsics.checkNotNullExpressionValue(r7, "tryReplaceUrlPrefix(url, urlPrefix)");
        return r7;
    L24:
        return "";
    L12:
        r5 = null;
        goto L13
    L5:
        r1 = 0;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
    public void urlPrefix(@Nullable String r1) {
        this.urlPrefix = r1;
    }
}
