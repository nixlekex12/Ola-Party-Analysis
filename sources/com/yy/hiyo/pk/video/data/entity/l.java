package com.yy.hiyo.pk.video.data.entity;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import moneycom.yy.hiyo.proto.EPrizeType;
import net.ihago.money.api.activitycenter.ListBasePrizeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    @NotNull
    public static final a d = null;
    private final int a;

    @NotNull
    private final EPrizeType b;

    @Nullable
    private final ListBasePrizeRes.prizeItem c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull l r9) {
            Intrinsics.checkNotNullParameter(r9, "res");
            ListBasePrizeRes.prizeItem r0 = r9.a();
            String r5 = "";
            if (r0 != null) goto L6;
            com.yy.base.logger.m.d("PkRewardRes", "getPkRewardIcon error: " + r9.b() + ", " + r9.c(), new Object[0]);
            return "";
        L6:
            String r6 = r0.prize_icon_url;
            if (TextUtils.isEmpty(r6) == false) goto L12;
            r6 = r0.icon_url;
            if (r6 != null) goto L12;
            r6 = "";
        L12:
            if (TextUtils.isEmpty(r6) == false) goto L19;
            String r1 = r0.h5_icon_url;
            if (r1 == null) goto L17;
            r5 = r1;
        L17:
            r6 = r5;
        L19:
            if (TextUtils.isEmpty(r6) == false) goto L21;
            com.yy.base.logger.m.d("PkRewardRes", "getPkRewardIcon error: " + r9.b() + ", " + r9.c(), new Object[0]);
        L21:
            Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.Notification.ICON);
            return r6;
        }
    }

    static {
        d = new a(null);
    }

    public l(int r2, @NotNull EPrizeType r3, @Nullable ListBasePrizeRes.prizeItem r4) {
        Intrinsics.checkNotNullParameter(r3, "rewardType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final ListBasePrizeRes.prizeItem a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final EPrizeType c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.b.hashCode()) * 31;
        ListBasePrizeRes.prizeItem r1 = this.c;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "PkRewardRes(rewardId=" + this.a + ", rewardType=" + this.b + ", res=" + this.c + ')';
    }
}
