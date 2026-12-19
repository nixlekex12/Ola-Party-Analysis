package com.yy.hiyo.wallet.ad.v3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.matrix.advert.api.mgr.AdLocationInfo;
import net.matrix.advert.api.mgr.AdSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends com.yy.hiyo.wallet.base.bean.a {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String e;
    private final long f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    @Nullable
    private String i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a(@NotNull AdSource r9, @NotNull AdLocationInfo r10) {
            Intrinsics.checkNotNullParameter(r9, "<this>");
            Intrinsics.checkNotNullParameter(r10, "adLocationInfo");
            String r2 = String.valueOf(r10.cache_num);
            Long r1 = r9.priority;
            Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.Notification.PRIORITY);
            long r3 = r1.longValue();
            String r5 = r9.ad_id;
            Intrinsics.checkNotNullExpressionValue(r5, "ad_id");
            Integer r4 = r10.show_type;
            Intrinsics.checkNotNullExpressionValue(r4, "adLocationInfo.show_type");
            int r6 = r4.intValue();
            Integer r11 = r9.ad_platform;
            Intrinsics.checkNotNullExpressionValue(r11, "ad_platform");
            d r0 = new d(r2, r3, r5, r6, com.yy.hiyo.wallet.ad.f.b(r11.intValue()));
            r0.o(String.valueOf(r10.group_id));
            r0.p(String.valueOf(r10.location_id));
            r0.q(String.valueOf(r10.strategy_id));
            return r0;
        }
    }

    static {
        j = new a(null);
    }

    public d(@NotNull String r2, long r3, @NotNull String r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "configCacheNum");
        Intrinsics.checkNotNullParameter(r5, "placementId");
        super(r5, r6, r7);
        this.e = r2;
        this.f = r3;
    }

    @Nullable
    public final String k() {
        return this.g;
    }

    @Nullable
    public final String l() {
        return this.h;
    }

    @NotNull
    public final String m() {
        return this.e;
    }

    @Nullable
    public final String n() {
        return this.i;
    }

    public final void o(@Nullable String r1) {
        this.g = r1;
    }

    public final void p(@Nullable String r1) {
        this.h = r1;
    }

    public final void q(@Nullable String r1) {
        this.i = r1;
    }
}
