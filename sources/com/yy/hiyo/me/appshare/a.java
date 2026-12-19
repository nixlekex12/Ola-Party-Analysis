package com.yy.hiyo.me.appshare;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import net.ihago.diamond.srv.share.CheckDiamondNotifyReq;
import net.ihago.diamond.srv.share.CheckDiamondNotifyRes;
import net.ihago.diamond.srv.share.GetCurrencyReq;
import net.ihago.diamond.srv.share.GetCurrencyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private final String a;

    /* JADX INFO: renamed from: com.yy.hiyo.me.appshare.a$a, reason: collision with other inner class name */
    public static final class C2082a {
        private boolean a;
        private boolean b;
        private long c;
        private long d;
        private int e;

        public C2082a() {
            this(false, false, 0, 0, 0, 31, null);
        }

        public C2082a(boolean r1, boolean r2, long r3, long r5, int r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r7;
        }

        public /* synthetic */ C2082a(boolean r7, boolean r8, long r9, long r11, int r13, int r14, DefaultConstructorMarker r15) {
            if ((r14 & 1) == 0) goto L5;
            boolean r16 = false;
        L7:
            if ((r14 & 2) == 0) goto L9;
            boolean r1 = false;
        L10:
            long r2 = 0;
            if ((r14 & 4) == 0) goto L13;
            long r4 = 0;
        L15:
            if ((r14 & 8) != 0) goto L19;
            r2 = r11;
        L19:
            if ((r14 & 16) == 0) goto L21;
            int r17 = 0;
        L22:
            this(r16, r1, r4, r2, r17);
            return;
        L21:
            r17 = r13;
            goto L22
        L13:
            r4 = r9;
            goto L15
        L9:
            r1 = r8;
            goto L10
        L5:
            r16 = r7;
            goto L7
        }

        public final long a() {
            return this.c;
        }

        public final long b() {
            return this.d;
        }

        public final boolean c() {
            return this.a;
        }

        public final int d() {
            return this.e;
        }

        public final boolean e() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof C2082a) == true) goto L8;
            return false;
        L8:
            C2082a r9 = (C2082a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L23;
            return false;
        L23:
            return true;
        }

        public final void f(long r1) {
            this.c = r1;
        }

        public final void g(long r1) {
            this.d = r1;
        }

        public final void h(boolean r1) {
            this.b = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = r2 * 31;
            boolean r4 = this.b;
            if (r4 == true) goto L10;
            r1 = r4;
        L10:
            return ((((((r3 + r1) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e;
        }

        public final void i(boolean r1) {
            this.a = r1;
        }

        public final void j(int r1) {
            this.e = r1;
        }

        @NotNull
        public String toString() {
            return "ActivityShareData(showEntrance=" + this.a + ", isRead=" + this.b + ", diamondIncrease=" + this.c + ", keyAmount=" + this.d + ", version=" + this.e + ')';
        }
    }

    public static final class b extends k<CheckDiamondNotifyRes> {
        final /* synthetic */ a g;
        final /* synthetic */ com.yy.appbase.callback.b<CheckDiamondNotifyRes> h;

        b(a r1, com.yy.appbase.callback.b<CheckDiamondNotifyRes> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CheckDiamondNotifyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            m.d(a.b(this.g), "onResponse error code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
            this.h.W8(r6, r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CheckDiamondNotifyRes) r1, r2, r4);
        }

        public void x(@NotNull CheckDiamondNotifyRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            m.l(a.b(this.g), "onResponse success code: %d, msg: %s", new Object[]{Long.valueOf(r6), r8});
            if (r.u(r6) == false) goto L5;
            this.h.O1(r5, new Object[0]);
            return;
        L5:
            this.h.W8((int) r5.result.errcode.longValue(), r5.result.errmsg, new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<CheckDiamondNotifyRes> {
        final /* synthetic */ a a;
        final /* synthetic */ C2082a b;
        final /* synthetic */ Ref$IntRef c;
        final /* synthetic */ Ref$BooleanRef d;
        final /* synthetic */ com.yy.appbase.callback.b<C2082a> f;

        c(a r1, C2082a r2, Ref$IntRef r3, Ref$BooleanRef r4, com.yy.appbase.callback.b<C2082a> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(CheckDiamondNotifyRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(a.b(this.a), "checkDiamondNotify fail, errorCode: " + r3 + ", msg: " + r4, new Object[0]);
            a.a(this.c, this.d, this.f, this.b, false);
        }

        public void a(@NotNull CheckDiamondNotifyRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            C2082a r6 = this.b;
            Long r0 = r4.incrDiamonds;
            Intrinsics.checkNotNullExpressionValue(r0, "data.incrDiamonds");
            r6.f(r0.longValue());
            C2082a r7 = this.b;
            Boolean r1 = r4.needNotify;
            Intrinsics.checkNotNullExpressionValue(r1, "data.needNotify");
            r7.h(r1.booleanValue());
            C2082a r8 = this.b;
            Boolean r2 = r4.gray;
            Intrinsics.checkNotNullExpressionValue(r2, "data.gray");
            r8.i(r2.booleanValue());
            C2082a r9 = this.b;
            Integer r10 = r4.version;
            Intrinsics.checkNotNullExpressionValue(r10, "data.version");
            r9.j(r10.intValue());
            a.a(this.c, this.d, this.f, this.b, true);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<GetCurrencyRes> {
        final /* synthetic */ a a;
        final /* synthetic */ C2082a b;
        final /* synthetic */ Ref$IntRef c;
        final /* synthetic */ Ref$BooleanRef d;
        final /* synthetic */ com.yy.appbase.callback.b<C2082a> f;

        d(a r1, C2082a r2, Ref$IntRef r3, Ref$BooleanRef r4, com.yy.appbase.callback.b<C2082a> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetCurrencyRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(a.b(this.a), "getDiamondAmount fail, errorCode: " + r3 + ", msg: " + r4, new Object[0]);
            a.a(this.c, this.d, this.f, this.b, false);
        }

        public void a(@NotNull GetCurrencyRes r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            C2082a r6 = this.b;
            Long r7 = r4.amount;
            Intrinsics.checkNotNullExpressionValue(r7, "data.amount");
            r6.g(r7.longValue());
            a.a(this.c, this.d, this.f, this.b, true);
        }
    }

    public static final class e extends k<GetCurrencyRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetCurrencyRes> g;

        e(com.yy.appbase.callback.b<GetCurrencyRes> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetCurrencyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.W8(r4, r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetCurrencyRes) r1, r2, r4);
        }

        public void x(@NotNull GetCurrencyRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            this.g.O1(r3, new Object[0]);
            return;
        L5:
            this.g.W8((int) r3.result.errcode.longValue(), r3.result.errmsg, new Object[0]);
        }
    }

    public a() {
        this.a = "AppShareDataModel";
    }

    public static final /* synthetic */ void a(Ref$IntRef r0, Ref$BooleanRef r1, com.yy.appbase.callback.b r2, C2082a r3, boolean r4) {
        e(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ String b(a r0) {
        return r0.a;
    }

    private static final void e(Ref$IntRef r1, Ref$BooleanRef r2, com.yy.appbase.callback.b<C2082a> r3, C2082a r4, boolean r5) {
        int r0 = r1.element + 1;
        r1.element = r0;
        if (r5 == true) goto L6;
        r2.element = false;
    L6:
        if (r0 < 2) goto L9;
        r3.O1(r4, new Object[0]);
        return;
    }

    public final void c(long r2, @NotNull com.yy.appbase.callback.b<CheckDiamondNotifyRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "iCommonCallback");
        CheckDiamondNotifyReq r3 = new CheckDiamondNotifyReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new b(this, r4));
    }

    public final void d(@NotNull com.yy.appbase.callback.b<C2082a> r13) {
        Intrinsics.checkNotNullParameter(r13, "callback");
        C2082a r0 = new C2082a(false, false, 0, 0, 0, 31, null);
        Ref$IntRef r7 = new Ref$IntRef();
        Ref$BooleanRef r8 = new Ref$BooleanRef();
        r8.element = true;
        c(com.yy.appbase.account.b.n(), new c(this, r0, r7, r8, r13));
        f(com.yy.appbase.account.b.n(), new d(this, r0, r7, r8, r13));
    }

    public final void f(long r2, @NotNull com.yy.appbase.callback.b<GetCurrencyRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetCurrencyReq r3 = new GetCurrencyReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new e(r4));
    }
}
