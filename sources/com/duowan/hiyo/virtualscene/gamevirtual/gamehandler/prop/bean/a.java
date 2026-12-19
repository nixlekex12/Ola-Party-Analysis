package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final C0291a i = null;

    @SerializedName("propsId")
    private int a;

    @SerializedName("name")
    @NotNull
    private String b;

    @SerializedName("type")
    private int c;

    @SerializedName("appId")
    private int d;

    @SerializedName("visible")
    private boolean e;

    @SerializedName("usable")
    private boolean f;

    @SerializedName("pricingList")
    @Nullable
    private ArrayList<GiftItemInfo.Pricing> g;

    @SerializedName("desc")
    @Nullable
    private Map<String, ? extends Object> h;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.bean.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C0291a {
        private C0291a() {
        }

        public /* synthetic */ C0291a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull GiftItemInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "source");
            a r0 = new a();
            r0.e(r4.getPropsId());
            String r1 = r4.getName();
            Intrinsics.checkNotNullExpressionValue(r1, "source.name");
            r0.c(r1);
            r0.f(r4.getType());
            r0.a(r4.getAppId());
            r0.h(r4.isVisible());
            r0.g(r4.isUsable());
            r0.d(r4.getPricingList());
            r0.b(r4.getDesc());
            return r0;
        }

        @NotNull
        public final List<a> b(@Nullable List<? extends GiftItemInfo> r6) {
            ArrayList r0 = new ArrayList();
            if (r6 == null) goto L10;
            Iterator<T> r7 = r6.iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            GiftItemInfo r1 = (GiftItemInfo) r7.next();
            if (r1 == null) goto L6;
            a r2 = new a();
            r2.e(r1.getPropsId());
            String r3 = r1.getName();
            Intrinsics.checkNotNullExpressionValue(r3, "it.name");
            r2.c(r3);
            r2.f(r1.getType());
            r2.a(r1.getAppId());
            r2.h(r1.isVisible());
            r2.g(r1.isUsable());
            r2.d(r1.getPricingList());
            r2.b(r1.getDesc());
            r0.add(r2);
        L10:
            return r0;
        }
    }

    static {
        i = new C0291a(null);
    }

    public a() {
        this.b = "";
    }

    public final void a(int r1) {
        this.d = r1;
    }

    public final void b(@Nullable Map<String, ? extends Object> r1) {
        this.h = r1;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void d(@Nullable ArrayList<GiftItemInfo.Pricing> r1) {
        this.g = r1;
    }

    public final void e(int r1) {
        this.a = r1;
    }

    public final void f(int r1) {
        this.c = r1;
    }

    public final void g(boolean r1) {
        this.f = r1;
    }

    public final void h(boolean r1) {
        this.e = r1;
    }
}
