package com.yy.hiyo.bbs.bussiness.tag.square;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 implements androidx.lifecycle.u<DeepLinkBundle> {

    @NotNull
    public static final a o = null;

    @NotNull
    private final TopicMarkType a;
    private final boolean b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a> c;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.bean.v d;

    @Nullable
    private com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>> f;
    private boolean g;
    private boolean h;

    @NotNull
    private com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> i;

    @NotNull
    private com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> j;
    private int k;
    private long l;
    private long m;

    @Nullable
    private Uri n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements androidx.lifecycle.u<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> {
        final /* synthetic */ n1 a;
        final /* synthetic */ n1 b;

        b(n1 r1, n1 r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>> r3) {
            m1.a.a();
            n1.n(this.a, n1.a(this.b));
            this.a.p().n(this.b.p().f());
            n1.c(this.a).n(r3);
            n1.c(this.b).o(this);
            n1.j(this.a, false);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>> r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.common.f<Triple<? extends com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, ? extends com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, ? extends Boolean>> {
        final /* synthetic */ com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> a;
        final /* synthetic */ n1 b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v d;
        final /* synthetic */ String e;

        c(com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r1, n1 r2, boolean r3, com.yy.hiyo.bbs.bussiness.tag.bean.v r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            if (this.c == true) goto L5;
            com.yy.hiyo.bbs.common.b.a.e();
        L5:
            n1 r0 = this.b;
            n1.k(r0, n1.d(r0) + 1);
            if (n1.d(this.b) > 2) goto L9;
            n1.f(this.b, this.a, this.d, this.e, this.c);
        L17:
            if (this.d.f() == false) goto L20;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_loading_failed").p("language", SystemUtils.f()).p("country_code", com.yy.appbase.account.b.v()).p("region_code", com.yy.appbase.account.b.w()));
            return;
        L20:
            return;
        L9:
            if (this.a == n1.c(this.b)) goto L11;
            n1.h(this.b, 9);
            n1.i(this.b, false);
        L15:
            this.a.q(com.yy.appbase.common.m.a.a(r6, r8));
            goto L17
        L11:
            if (this.c == true) goto L13;
            n1.l(this.b, 0);
        L13:
            n1.j(this.b, false);
            goto L15
        }

        public void b(@Nullable Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean> r11) {
            String r2 = "no_token";
            boolean r6 = true;
            if (this.a != n1.c(this.b)) goto L31;
            if (n1.e(this.b) != 0) goto L7;
        L29:
            n1.j(this.b, false);
        L42:
            if (r11 != null) goto L44;
        L46:
            boolean r0 = false;
        L47:
            List<com.yy.hiyo.bbs.base.bean.e0> r1 = null;
            if (r0 == false) goto L50;
            n1.g(this.b, null);
        L50:
            boolean r3 = this.d.f();
            if (r11 == null) goto L55;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r4 = r11.getSecond();
            if (r4 == null) goto L55;
            n1.n(this.b, r4.b());
        L55:
            if (r3 == false) goto L80;
            if (r11 == null) goto L60;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r5 = r11.getSecond();
            if (r5 == null) goto L60;
            List<com.yy.hiyo.bbs.base.bean.e0> r7 = r5.a();
        L61:
            if (r7 != null) goto L63;
        L66:
            if (r6 == true) goto L71;
            if (r11 == null) goto L72;
            com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a r8 = r11.getFirst();
            if (r8 == null) goto L72;
            this.b.p().q(r8);
        L72:
            com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r9 = this.a;
            com.yy.appbase.common.m.a r10 = com.yy.appbase.common.m.a;
            if (r11 == null) goto L77;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r12 = r11.getSecond();
            if (r12 == null) goto L77;
            r1 = r12.a();
        L77:
            if (r1 != null) goto L79;
            r1 = kotlin.collections.r.m();
        L79:
            r9.q(r10.b(new com.yy.appbase.common.j(r1, n1.a(this.b).e())));
            n1.m(this.b, this.a.f());
            return;
        L71:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "square_loading_failed").p("language", SystemUtils.g()).p("country_code", com.yy.appbase.account.b.v()).p("region_code", com.yy.appbase.account.b.w()));
            goto L72
        L63:
            if (r7.isEmpty() == true) goto L66;
            r6 = false;
        L60:
            r7 = null;
            goto L61
        L80:
            ArrayList r13 = new ArrayList();
            if (r11 == null) goto L85;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r14 = r11.getSecond();
            if (r14 == null) goto L85;
            r1 = r14.a();
        L85:
            if (r1 != null) goto L87;
        L90:
            if (r6 == true) goto L105;
            LinkedHashSet r15 = new LinkedHashSet();
            if (r11 == null) goto L105;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r16 = r11.getSecond();
            if (r16 == null) goto L105;
            List<com.yy.hiyo.bbs.base.bean.e0> r17 = r16.a();
            if (r17 == null) goto L105;
            Iterator<T> r18 = r17.iterator();
        L99:
            if (r18.hasNext() == false) goto L105;
            com.yy.hiyo.bbs.base.bean.e0 r19 = (com.yy.hiyo.bbs.base.bean.e0) r18.next();
            if ((r19 instanceof BasePostInfo) == false) goto L104;
            if (kotlin.collections.r.Y(r15, ((BasePostInfo) r19).getPostId()) == true) goto L99;
        L104:
            r13.add(r19);
        L105:
            this.a.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r13, n1.a(this.b).e())));
            return;
        L87:
            if (r1.isEmpty() == true) goto L90;
            r6 = false;
            goto L90
        L44:
            if (r11.getThird().booleanValue() != true) goto L46;
            r0 = true;
            goto L47
        L7:
            if (this.c == true) goto L17;
            com.yy.hiyo.bbs.base.a r20 = com.yy.hiyo.bbs.base.a.a;
            long r21 = n1.e(this.b);
            if (r11 == null) goto L16;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r22 = r11.getSecond();
            if (r22 == null) goto L16;
            String r23 = r22.c();
            if (r23 == null) goto L16;
            r2 = r23;
        L16:
            r20.j(2, r21, r2);
        L17:
            if (r11 == null) goto L25;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r24 = r11.getSecond();
            if (r24 == null) goto L25;
            List<com.yy.hiyo.bbs.base.bean.e0> r25 = r24.a();
            if (r25 == null) goto L25;
            if (r25.isEmpty() != true) goto L25;
            boolean r26 = true;
        L26:
            if (r26 == false) goto L28;
            com.yy.hiyo.bbs.common.b.a.e();
        L28:
            n1.l(this.b, 0);
        L25:
            r26 = false;
            goto L26
        L31:
            if (n1.b(this.b) == 0) goto L41;
            System.currentTimeMillis();
            n1.b(this.b);
            com.yy.hiyo.bbs.base.a r27 = com.yy.hiyo.bbs.base.a.a;
            long r28 = n1.b(this.b);
            if (r11 == null) goto L40;
            com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0> r29 = r11.getSecond();
            if (r29 == null) goto L40;
            String r30 = r29.c();
            if (r30 == null) goto L40;
            r2 = r30;
        L40:
            r27.h(2, r28, r2);
            n1.h(this.b, 0);
        L41:
            n1.i(this.b, false);
            goto L42
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(Triple<? extends com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, ? extends com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, ? extends Boolean> r1) {
            b(r1);
        }
    }

    static {
        o = new a(null);
    }

    public n1(@NotNull TopicMarkType r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.a = r2;
        this.b = r3;
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        this.i = new com.yy.appbase.safelivedata.a();
        this.j = new com.yy.appbase.safelivedata.a();
        DeepLinkService.a.C(this);
    }

    private final void A(com.yy.hiyo.bbs.bussiness.tag.bean.v r4) {
        com.yy.base.logger.m.l("TopicTypeRepository", "updatePaging from " + this.d + ", to " + r4, new Object[0]);
        this.d.g(r4.b());
        this.d.h(r4.c());
        this.d.i(r4.d());
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v a(n1 r0) {
        return r0.d;
    }

    public static final /* synthetic */ long b(n1 r2) {
        return r2.m;
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a c(n1 r0) {
        return r0.i;
    }

    public static final /* synthetic */ int d(n1 r0) {
        return r0.k;
    }

    public static final /* synthetic */ long e(n1 r2) {
        return r2.l;
    }

    public static final /* synthetic */ LiveData f(n1 r0, com.yy.appbase.safelivedata.a r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, String r3, boolean r4) {
        return r0.x(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void g(n1 r0, Uri r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void h(n1 r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void i(n1 r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void j(n1 r0, boolean r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void k(n1 r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void l(n1 r0, long r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void m(n1 r0, com.yy.appbase.common.m r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void n(n1 r0, com.yy.hiyo.bbs.bussiness.tag.bean.v r1) {
        r0.A(r1);
    }

    private final synchronized String o() {
        monitor-enter(this);
        Uri r0 = this.n;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        String r1 = r0.toString();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r1;
    L7:
        r1 = null;
    L10:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ LiveData w(n1 r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.v(r1);
    }

    private final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> x(com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r12, com.yy.hiyo.bbs.bussiness.tag.bean.v r13, String r14, boolean r15) {
        com.yy.base.logger.m.l("TopicTypeRepository", "requestData " + r13 + " isPreload: " + r15 + ", deeplink: " + r14, new Object[0]);
        SquareDataFetcher.a.o(this.a, r13, r14, new c(r12, this, r15, r13, r14), r15);
        return r12;
    }

    static /* synthetic */ LiveData y(n1 r0, com.yy.appbase.safelivedata.a r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, String r3, boolean r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L6;
        r4 = false;
    L6:
        return r0.x(r1, r2, r3, r4);
    }

    private final synchronized void z(Uri r1) {
        monitor-enter(this);
        this.n = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(DeepLinkBundle r1) {
        u(r1);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a> p() {
        return this.c;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> q() {
        return this.j;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r() {
        return this.i;
    }

    @NotNull
    public final TopicMarkType s() {
        return this.a;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> t() {
        if (this.h == true) goto L10;
        if (this.g == true) goto L10;
        long r0 = System.currentTimeMillis();
        this.m = r0;
        com.yy.hiyo.bbs.base.a.a.g(2, r0);
        this.h = true;
        com.yy.base.logger.m.l("TopicTypeRepository", "loadMore begin", new Object[0]);
        this.k = 0;
        return y(this, this.j, this.d, o(), false, 8, null);
    L10:
        return this.j;
    }

    public void u(@Nullable DeepLinkBundle r3) {
        if (r3 == null) goto L12;
        Uri r4 = r3.getUri();
        if (DeepLinkService.a.y(r4) != com.yy.appbase.yyuri.a.x0) goto L15;
        monitor-enter(this);
        z(r4);     // Catch: Throwable -> L9
        Unit r5 = Unit.a;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L15:
        return;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> v(boolean r9) {
        com.yy.hiyo.bbs.common.b.a.a();
        if (this.g == false) goto L8;
        com.yy.base.logger.m.l("TopicTypeRepository", "isRefreshing", new Object[0]);
    L6:
        return this.i;
    L8:
        if (this.b == true) goto L11;
        if (r9 == false) goto L11;
        long r3 = System.currentTimeMillis();
        this.l = r3;
        com.yy.hiyo.bbs.base.a.a.i(2, r3);
    L11:
        boolean r10 = true;
        this.g = true;
        String r0 = o();
        boolean r4 = this.b;
        if (r4 == false) goto L15;
        com.yy.base.logger.m.l("TopicTypeRepository", "refresh request remote data, current isPreload", new Object[0]);
        this.k = 0;
        com.yy.appbase.safelivedata.a<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0>>> r1 = this.i;
        com.yy.hiyo.bbs.bussiness.tag.bean.v r2 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
    L14:
        r2.h(this.d.c());
        r2.g(0);
        Unit r5 = Unit.a;
        x(r1, r2, r0, r10);
        return this.i;
    L15:
        m1 r6 = m1.a;
        n1 r7 = r6.b(this.a);
        if (r7 != null) goto L18;
        r10 = r4;
    L25:
        this.k = 0;
        r1 = this.i;
        r2 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        goto L14
    L18:
        if (r7.f == null) goto L21;
        com.yy.base.logger.m.l("TopicTypeRepository", "refresh return, has preloadCache", new Object[0]);
        r6.a();
        A(r7.d);
        this.c.n(r7.c.f());
        this.i.n(r7.f);
        this.g = false;
        goto L6
    L21:
        if (r7.g == false) goto L23;
        com.yy.base.logger.m.l("TopicTypeRepository", "refresh wait for preloadCache, preloadCache is refreshing", new Object[0]);
        r7.i.k(new b(this, r7));
        goto L6
    L23:
        com.yy.base.logger.m.l("TopicTypeRepository", "preloadCache has not begin, just clear", new Object[0]);
        r6.a();
        goto L25
    }
}
