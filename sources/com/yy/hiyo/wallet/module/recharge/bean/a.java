package com.yy.hiyo.wallet.module.recharge.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.rechargepoint.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2487a e = null;
    private final boolean a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final Map<String, String> d;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.module.recharge.bean.a$a, reason: collision with other inner class name */
    public static final class C2487a {
        private C2487a() {
        }

        public /* synthetic */ C2487a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull GetGuideInfoRsp r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            Boolean r1 = r6.visible;
            Intrinsics.checkNotNullExpressionValue(r1, "data.visible");
            boolean r2 = r1.booleanValue();
            String r3 = r6.prompt;
            Intrinsics.checkNotNullExpressionValue(r3, "data.prompt");
            String r4 = r6.url;
            Intrinsics.checkNotNullExpressionValue(r4, "data.url");
            Map<String, String> r7 = r6.icon;
            Intrinsics.checkNotNullExpressionValue(r7, "data.icon");
            return new a(r2, r3, r4, r7);
        }
    }

    static {
        e = new C2487a(null);
    }

    public a(boolean r2, @NotNull String r3, @NotNull String r4, @NotNull Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r3, "prompt");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.ICON);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final Map<String, String> a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final boolean d() {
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
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "RechargeTaskGuideData(visible=" + this.a + ", prompt=" + this.b + ", url=" + this.c + ", icon=" + this.d + ')';
    }
}
