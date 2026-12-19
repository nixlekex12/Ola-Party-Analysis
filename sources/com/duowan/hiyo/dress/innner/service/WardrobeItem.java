package com.duowan.hiyo.dress.innner.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class WardrobeItem extends MallBaseItem {

    @NotNull
    public static final a Companion = null;
    private final long buyTimeStamp;
    private final long expireTime;

    @NotNull
    private final c key;

    @Nullable
    private SubMallTab parentTab;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final WardrobeItem a(@NotNull net.ihago.money.api.dressup.WardrobeItem r9, @NotNull SubMallTab r10) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.FROM);
            Intrinsics.checkNotNullParameter(r10, "subTab");
            Long r1 = r9.id;
            Intrinsics.checkNotNullExpressionValue(r1, "from.id");
            c r2 = new c(r1.longValue(), r10.getKey().a());
            Long r3 = r9.buy_timestamp;
            Intrinsics.checkNotNullExpressionValue(r3, "from.buy_timestamp");
            long r4 = r3.longValue();
            Long r5 = r9.expire_at;
            Intrinsics.checkNotNullExpressionValue(r5, "from.expire_at");
            WardrobeItem r0 = new WardrobeItem(r2, r4, r5.longValue(), r10);
            List<Integer> r11 = r9.labels;
            Intrinsics.checkNotNullExpressionValue(r11, "from.labels");
            ArrayList r12 = new ArrayList(r.w(r11, 10));
            Iterator<T> r13 = r11.iterator();
        L4:
            if (r13.hasNext() == false) goto L6;
            r12.add(Long.valueOf(((Integer) r13.next()).intValue()));
            goto L4
        L6:
            r0.setLabels(r12);
            return r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public WardrobeItem(@NotNull c r2, long r3, long r5, @Nullable SubMallTab r7) {
        Intrinsics.checkNotNullParameter(r2, "key");
        super(r2);
        this.key = r2;
        this.buyTimeStamp = r3;
        this.expireTime = r5;
        this.parentTab = r7;
    }

    public final long getBuyTimeStamp() {
        return this.buyTimeStamp;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    @NotNull
    public c getKey() {
        return this.key;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    @Nullable
    public SubMallTab getParentTab() {
        return this.parentTab;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    public void setParentTab(@Nullable SubMallTab r1) {
        this.parentTab = r1;
    }
}
