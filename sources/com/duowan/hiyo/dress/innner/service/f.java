package com.duowan.hiyo.dress.innner.service;

import commodity.CommodityType;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.globalmetadata.CommodityTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements g {

    @NotNull
    public static final a c = null;

    @NotNull
    private final c a;

    @NotNull
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final f a(@NotNull CommodityTab r7) {
            Intrinsics.checkNotNullParameter(r7, "tab");
            Long r2 = r7.id;
            Intrinsics.checkNotNullExpressionValue(r2, "tab.id");
            long r3 = r2.longValue();
            CommodityType r4 = r7.commodity_type;
            Intrinsics.checkNotNullExpressionValue(r4, "tab.commodity_type");
            c r1 = new c(r3, r4);
            Map<String, String> r5 = r7.languages;
            Intrinsics.checkNotNullExpressionValue(r5, "tab.languages");
            String r8 = r7.name;
            Intrinsics.checkNotNullExpressionValue(r8, "tab.name");
            return new f(r1, com.duowan.hiyo.virtualmall.resource.e.a(r5, r8));
        }
    }

    static {
        c = new a(null);
    }

    public f(@NotNull c r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public c getKey() {
        return this.a;
    }

    @Override // com.duowan.hiyo.dress.innner.service.g
    @NotNull
    public String getName() {
        return this.b;
    }
}
