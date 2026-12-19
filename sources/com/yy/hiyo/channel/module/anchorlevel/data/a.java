package com.yy.hiyo.channel.module.anchorlevel.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.PrizeInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1396a c = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.anchorlevel.data.a$a, reason: collision with other inner class name */
    public static final class C1396a {
        private C1396a() {
        }

        public /* synthetic */ C1396a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final a a(@Nullable PrizeInfo r4) {
            if (r4 == null) goto L5;
            String r1 = r4.prize_icon;
            Intrinsics.checkNotNullExpressionValue(r1, "info.prize_icon");
            String r5 = r4.prize_name;
            Intrinsics.checkNotNullExpressionValue(r5, "info.prize_name");
            return new a(r1, r5);
        L5:
            return null;
        }
    }

    static {
        c = new C1396a(null);
    }

    public a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "RewardDataBean(url=" + this.a + ", name=" + this.b + ')';
    }
}
