package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.ChannelListLocalStatHelper;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.module.recommend.base.bean.d0;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.g1;
import com.yy.hiyo.channel.module.recommend.base.bean.q;
import com.yy.hiyo.channel.module.recommend.base.bean.q0;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.base.bean.v0;
import com.yy.hiyo.channel.module.recommend.base.bean.w0;
import com.yy.hiyo.channel.module.recommend.base.bean.x;
import com.yy.hiyo.channel.module.recommend.v2.main.ChannelSuppressor;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fleettask.EntranceInfo;
import net.ihago.money.api.fleettask.GetEntranceInfoRes;
import net.ihago.room.api.rrec.DeepLinkParam;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class TabDataRepository {

    @NotNull
    public static final a p = null;

    @NotNull
    private static final Map<Long, TabDataRepository> q = null;

    @NotNull
    private final com.yy.appbase.recommend.bean.p a;

    @Nullable
    private final com.yy.hiyo.channel.module.recommend.videoguide.f b;
    private boolean c;
    private boolean d;

    @NotNull
    private final t<Boolean> e;

    @NotNull
    private final t<Boolean> f;

    @Nullable
    private Map<Integer, ? extends Object> g;

    @NotNull
    private final List<Object> h;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> i;

    @NotNull
    private final t<Boolean> j;

    @NotNull
    private final t<Boolean> k;
    private long l;

    @NotNull
    private final t<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> m;

    @NotNull
    private final kotlin.j n;

    @Nullable
    private String o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ TabDataRepository c(a r0, com.yy.appbase.recommend.bean.p r1, com.yy.hiyo.channel.module.recommend.videoguide.f r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            return r0.b(r1, r2);
        }

        public final void a() {
            d().clear();
        }

        @NotNull
        public final TabDataRepository b(@NotNull com.yy.appbase.recommend.bean.p r4, @Nullable com.yy.hiyo.channel.module.recommend.videoguide.f r5) {
            Intrinsics.checkNotNullParameter(r4, "tab");
            TabDataRepository r0 = d().get(Long.valueOf(r4.k()));
            if (r0 != null) goto L16;
            int r1 = r4.q();
            if (r1 != 1) goto L7;
            TabDataRepository r6 = new com.yy.hiyo.channel.module.recommend.partymaster.f(r4);
        L14:
            r0 = r6;
        L15:
            d().put(Long.valueOf(r4.k()), r0);
            goto L16
        L7:
            if (r1 != 2) goto L9;
            r6 = new i(r4);
            goto L14
        L9:
            if (r1 == 5) goto L11;
            r0 = new TabDataRepository(r4, r5);
            goto L15
        L11:
            r0 = new k(r4, r5);
        L16:
            return r0;
        }

        @NotNull
        public final Map<Long, TabDataRepository> d() {
            return TabDataRepository.g();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((Integer) ((Map.Entry) r1).getKey(), (Integer) ((Map.Entry) r2).getKey());
        }
    }

    public static final class c implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.o> {
        final /* synthetic */ com.yy.hiyo.channel.module.recommend.base.bean.n a;
        final /* synthetic */ TabDataRepository b;
        final /* synthetic */ t<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.c>>> c;

        c(com.yy.hiyo.channel.module.recommend.base.bean.n r1, TabDataRepository r2, t<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.c>>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FTChannelNewListTabDataRepository", "requestGroupChannels(groupId=" + this.a.c() + ") onFailure", new Object[0]);
            this.c.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.o r4) {
            com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestGroupChannels(groupId=" + this.a.c() + ") onSuccess", new Object[0]);
            com.yy.base.logger.m.o();
            if (r4 == null) goto L5;
            TabDataRepository.c(this.b, r4.a().a());
            this.c.q(com.yy.appbase.common.m.a.b(r4.a().a()));
            return;
        L5:
            this.c.q(com.yy.appbase.common.m.a.b(r.m()));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.o r1) {
            b(r1);
        }
    }

    public static final class d implements com.yy.appbase.common.f<q0<com.yy.appbase.recommend.bean.c>> {
        final /* synthetic */ TabDataRepository a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> b;

        d(TabDataRepository r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestLoadMore(tabId=" + this.a.w().k() + ", currOffset=" + this.a.q() + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.v().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable q0<com.yy.appbase.recommend.bean.c> r5) {
            com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestLoadMore(tabId=" + this.a.w().k() + ", currOffset=" + this.a.q() + ") onSuccess", new Object[0]);
            com.yy.base.logger.m.o();
            t<Boolean> r0 = this.a.v();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r5 == null) goto L5;
            this.a.I(r5.c());
            this.a.y().q(Boolean.valueOf(r5.b()));
            this.a.p().q(Boolean.valueOf(r5.b()));
            List r1 = TabDataRepository.b(this.a, r5.a(), false, !r5.b());
            TabDataRepository.a(this.a, r1);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r1, r5.b())));
            return;
        L5:
            this.a.y().q(r2);
            this.a.p().q(r2);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(q0<com.yy.appbase.recommend.bean.c> r1) {
            b(r1);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.common.f<f1> {
        final /* synthetic */ TabDataRepository a;
        final /* synthetic */ boolean b;
        final /* synthetic */ com.yy.appbase.common.c c;

        public static final class a implements com.yy.appbase.common.e<List<? extends v0>> {
            final /* synthetic */ TabDataRepository a;
            final /* synthetic */ f1 b;
            final /* synthetic */ boolean c;

            a(TabDataRepository r1, f1 r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            public void a(@Nullable List<v0> r3) {
                TabDataRepository.d(this.a, r3, this.b.d().e());
                TabDataRepository.h(this.a, this.c, this.b);
            }

            @Override // com.yy.appbase.common.e
            public /* bridge */ /* synthetic */ void onResult(List<? extends v0> r1) {
                a(r1);
            }
        }

        public static final class b implements com.yy.appbase.common.e<List<? extends v0>> {
            final /* synthetic */ TabDataRepository a;
            final /* synthetic */ f1 b;
            final /* synthetic */ boolean c;

            b(TabDataRepository r1, f1 r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            public void a(@Nullable List<v0> r3) {
                TabDataRepository.d(this.a, r3, this.b.d().e());
                TabDataRepository.h(this.a, this.c, this.b);
            }

            @Override // com.yy.appbase.common.e
            public /* bridge */ /* synthetic */ void onResult(List<? extends v0> r1) {
                a(r1);
            }
        }

        public static final class c implements com.yy.appbase.common.e<GetEntranceInfoRes> {
            final /* synthetic */ TabDataRepository a;
            final /* synthetic */ f1 b;
            final /* synthetic */ boolean c;

            c(TabDataRepository r1, f1 r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            public void a(@Nullable GetEntranceInfoRes r3) {
                TabDataRepository.e(this.a, this.b.d().e(), r3);
                TabDataRepository.h(this.a, this.c, this.b);
            }

            @Override // com.yy.appbase.common.e
            public /* bridge */ /* synthetic */ void onResult(GetEntranceInfoRes r1) {
                a(r1);
            }
        }

        e(TabDataRepository r1, boolean r2, com.yy.appbase.common.c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void b(TabDataRepository r0, f1 r1, LiveData r2, boolean r3, Integer r4) {
            d(r0, r1, r2, r3, r4);
        }

        private static final void d(TabDataRepository r4, f1 r5, LiveData r6, boolean r7, Integer r8) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$userFavTabLiveData");
            TabDataRepository.f(r4).d();
            if (r5.a().size() < 7) goto L10;
            if (r8 == null) goto L10;
            int r0 = r4.w().q();
            if (r8.intValue() == r0) goto L10;
            if (com.yy.hiyo.channel.module.recommend.v6.f.a.w(r8.intValue()) == false) goto L10;
            List<com.yy.appbase.recommend.bean.c> r1 = r5.a();
            com.yy.appbase.recommend.bean.e r2 = new com.yy.appbase.recommend.bean.e("guide");
            r2.b(r8.intValue());
            Unit r9 = Unit.a;
            r1.add(7, r2);
        L10:
            l.a.b(new a(r4, r5, r7));
            r6.p(TabDataRepository.f(r4).b());
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FTChannelNewListTabDataRepository", "requestRefresh onFailure", new Object[0]);
            this.a.u().q(Boolean.FALSE);
            this.a.r().q(com.yy.appbase.common.m.a.a(r4, r6));
            com.yy.appbase.common.c r5 = this.c;
            if (r5 == null) goto L6;
            r5.onFinish();
            return;
        }

        public void c(@Nullable final f1 r7) {
            com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestRefresh onSuccess", new Object[0]);
            com.yy.base.logger.m.o();
            this.a.J(true);
            t<Boolean> r1 = this.a.u();
            Boolean r3 = Boolean.FALSE;
            r1.q(r3);
            this.a.K(null);
            this.a.z().clear();
            this.a.x().clear();
            if (r7 == null) goto L9;
            g1 r2 = r7.d();
            if (r2 == null) goto L9;
            List<String> r4 = r2.b();
            if (r4 == null) goto L9;
            this.a.w().D(r4);
        L9:
            if (r7 == null) goto L15;
            g1 r5 = r7.d();
            if (r5 == null) goto L15;
            List<String> r6 = r5.c();
            if (r6 == null) goto L15;
            this.a.w().y(r6);
        L15:
            final LiveData<Integer> r8 = ChannelListLocalStatHelper.a.g();
            if (r7 != null) goto L18;
            this.a.y().q(r3);
            this.a.p().q(r3);
            this.a.I(0);
            com.yy.appbase.common.j r9 = new com.yy.appbase.common.j(r.m(), false, 2, null);
            if (this.b == true) goto L33;
        L34:
            this.a.r().q(com.yy.appbase.common.m.a.b(r9));
        L35:
            com.yy.appbase.common.c r10 = this.c;
            if (r10 == null) goto L39;
            r10.onFinish();
            return;
        L39:
            return;
        L33:
            if ((this.a.r().f() instanceof com.yy.appbase.common.n) == true) goto L35;
        L18:
            if (this.a.w().f() == true) goto L20;
        L24:
            l.a.b(new b(this.a, r7, this.b));
        L26:
            if (this.a.w().p() != 0) goto L35;
            if (this.a.w().q() != 1) goto L35;
            h.a.p(new c(this.a, r7, this.b));
            goto L35
        L20:
            if (this.a.w().q() != 1) goto L22;
        L23:
            TabDataRepository.f(this.a).c();
            androidx.lifecycle.n r0 = TabDataRepository.f(this.a).b();
            final TabDataRepository r11 = this.a;
            final boolean r12 = this.b;
            r8.j(r0, new o(r11, r7, r8, r12));
            goto L26
        L22:
            if (this.a.w().q() != 11) goto L24;
            goto L23
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(f1 r1) {
            c(r1);
        }
    }

    static {
        p = new a(null);
        q = new LinkedHashMap();
    }

    public TabDataRepository(@NotNull com.yy.appbase.recommend.bean.p r2, @Nullable com.yy.hiyo.channel.module.recommend.videoguide.f r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.a = r2;
        this.b = r3;
        this.e = new t();
        this.f = new t();
        this.h = new ArrayList();
        this.i = new ArrayList();
        t<Boolean> r4 = new t();
        this.j = r4;
        t<Boolean> r5 = new t();
        this.k = r5;
        this.m = new t();
        this.n = kotlin.k.b(TabDataRepository$lifeCycleHolder$2.INSTANCE);
        Boolean r0 = Boolean.FALSE;
        r4.q(r0);
        r5.q(r0);
    }

    public /* synthetic */ TabDataRepository(com.yy.appbase.recommend.bean.p r1, com.yy.hiyo.channel.module.recommend.videoguide.f r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void A(boolean r4, f1 r5) {
        this.j.q(Boolean.valueOf(r5.b()));
        this.k.q(Boolean.valueOf(r5.b()));
        this.l = r5.c();
        g1 r0 = D(r5.d());
        com.yy.hiyo.channel.module.recommend.videoguide.f r1 = this.b;
        if (r1 == null) goto L5;
        boolean r2 = r1.a(r5, this.a);
    L6:
        this.g = r0.d(r2);
        this.h.clear();
        this.i.clear();
        List<Object> r3 = j(r5.a(), true, !r5.b());
        i(r3);
        com.yy.appbase.common.j r6 = new com.yy.appbase.common.j(r3, r5.b());
        if (r4 == true) goto L9;
    L12:
        this.d = true;
        this.m.q(com.yy.appbase.common.m.a.b(r6));
        return;
    L9:
        if ((this.m.f() instanceof com.yy.appbase.common.n) == false) goto L12;
        if (this.d == true) goto L12;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public static /* synthetic */ LiveData H(TabDataRepository r6, boolean r7, String r8, String r9, int r10, com.yy.appbase.common.c r11, int r12, Object r13) {
        if (r13 != null) goto L13;
        if ((r12 & 8) == 0) goto L6;
        int r4 = -1;
    L8:
        if ((r12 & 16) == 0) goto L11;
        r11 = null;
    L11:
        return r6.G(r7, r8, r9, r4, r11);
    L6:
        r4 = r10;
        goto L8
    L13:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestRefresh");
    }

    public static final /* synthetic */ void a(TabDataRepository r0, List r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ List b(TabDataRepository r0, List r1, boolean r2, boolean r3) {
        return r0.j(r1, r2, r3);
    }

    public static final /* synthetic */ void c(TabDataRepository r0, List r1) {
        r0.k(r1);
    }

    public static final /* synthetic */ void d(TabDataRepository r0, List r1, List r2) {
        r0.l(r1, r2);
    }

    public static final /* synthetic */ void e(TabDataRepository r0, List r1, GetEntranceInfoRes r2) {
        r0.m(r1, r2);
    }

    public static final /* synthetic */ w f(TabDataRepository r0) {
        return r0.t();
    }

    public static final /* synthetic */ Map g() {
        return q;
    }

    public static final /* synthetic */ void h(TabDataRepository r0, boolean r1, f1 r2) {
        r0.A(r1, r2);
    }

    private final void i(List<? extends Object> r3) {
        int r0 = o();
        if (r0 == (-1)) goto L5;
        this.h.addAll(r0, r3);
        return;
    L5:
        this.h.addAll(r3);
    }

    private final List<Object> j(List<? extends com.yy.appbase.recommend.bean.c> r11, boolean r12, boolean r13) {
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<T> r14 = r11.iterator();
    L4:
        if (r14.hasNext() == false) goto L6;
        Object r2 = r14.next();
        r1.put(((com.yy.appbase.recommend.bean.c) r2).getId(), r2);
        goto L4
    L6:
        Iterator<T> r15 = this.i.iterator();
    L8:
        if (r15.hasNext() == false) goto L12;
        com.yy.appbase.recommend.bean.c r3 = (com.yy.appbase.recommend.bean.c) r15.next();
        if ((r3 instanceof com.yy.appbase.recommend.bean.n) == true) goto L8;
        r1.remove(r3.getId());
        goto L8
    L12:
        Collection r16 = r1.values();
        Intrinsics.checkNotNullExpressionValue(r16, "channelMap.values");
        List<com.yy.appbase.recommend.bean.c> r17 = B(r.U0(r16), r12, r13);
        Map<Integer, ? extends Object> r4 = this.g;
        if (r4 != null) goto L15;
        r4 = j0.h();
    L15:
        int r5 = this.h.size();
        LinkedList r6 = new LinkedList();
        ArrayList r7 = new ArrayList();
        Iterator<T> r18 = r17.iterator();
        int r8 = 0;
    L17:
        if (r18.hasNext() == false) goto L22;
        Object r9 = r18.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L21;
        r.v();
    L21:
        com.yy.appbase.recommend.bean.c r19 = (com.yy.appbase.recommend.bean.c) r9;
        r19.setTabCatId(this.a.d());
        r19.setTopTabType(this.a.p());
        r19.setColor(com.yy.appbase.recommend.data.a.a.d(r8 + r5));
        r6.add(r19);
        r7.add(r19);
        r8 = r10;
        goto L17
    L22:
        int r110 = n();
        if (r110 == (-1)) goto L25;
        this.i.addAll(r110, r7);
    L26:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).jp(!r12, Long.valueOf(this.a.k()), r7);
        int r111 = r5;
    L28:
        if (r111 > (r6.size() + r5)) goto L50;
        Object r112 = r4.get(Integer.valueOf(r111));
        if (r112 == null) goto L49;
        if ((r112 instanceof com.yy.hiyo.channel.module.recommend.base.bean.k) == false) goto L37;
        com.yy.hiyo.channel.module.recommend.base.bean.n r20 = (com.yy.hiyo.channel.module.recommend.base.bean.k) r112;
    L34:
        List<? extends com.yy.appbase.recommend.bean.c> r21 = r20.a();
    L35:
        k(r21);
    L48:
        r6.add(r111 - r5, r112);
        goto L49
    L37:
        if ((r112 instanceof d1) == false) goto L40;
        r21 = ((d1) r112).q();
        goto L35
    L40:
        if ((r112 instanceof q) == false) goto L43;
        r20 = (q) r112;
        goto L34
    L43:
        if ((r112 instanceof x) == false) goto L48;
        x r22 = (x) r112;
        r22.n(this.a.q());
        Iterator<T> r23 = r22.a().iterator();
    L46:
        if (r23.hasNext() == false) goto L48;
        com.yy.appbase.recommend.bean.c r24 = (com.yy.appbase.recommend.bean.c) r23.next();
        r24.setTabCatId(this.a.d());
        r24.setTopTabType(this.a.p());
    L49:
        r111 = r111 + 1;
        goto L28
    L50:
        if (r13 == false) goto L89;
        int r25 = r5 + r6.size();
        LinkedHashMap r113 = new LinkedHashMap();
        Iterator<Map.Entry<Integer, ? extends Object>> r114 = r4.entrySet().iterator();
    L53:
        if (r114.hasNext() == false) goto L60;
        Map.Entry<Integer, ? extends Object> r115 = r114.next();
        if (r115.getKey().intValue() < r25) goto L57;
        boolean r26 = true;
    L58:
        if (r26 == false) goto L53;
        r113.put(r115.getKey(), r115.getValue());
        goto L53
    L57:
        r26 = false;
        goto L58
    L60:
        List r116 = r.J0(r113.entrySet(), new b());
        ArrayList r117 = new ArrayList(r.w(r116, 10));
        Iterator r118 = r116.iterator();
    L62:
        if (r118.hasNext() == false) goto L64;
        r117.add(((Map.Entry) r118.next()).getValue());
        goto L62
    L64:
        Iterator r119 = r117.iterator();
    L66:
        if (r119.hasNext() == false) goto L87;
        Object r120 = r119.next();
        if ((r120 instanceof com.yy.hiyo.channel.module.recommend.base.bean.k) == false) goto L73;
        com.yy.hiyo.channel.module.recommend.base.bean.n r27 = (com.yy.hiyo.channel.module.recommend.base.bean.k) r120;
    L70:
        List<? extends com.yy.appbase.recommend.bean.c> r28 = r27.a();
    L71:
        k(r28);
    L85:
        if ((r120 instanceof com.yy.hiyo.channel.module.recommend.base.bean.n) == false) goto L66;
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).jp(false, Long.valueOf(this.a.k()), ((com.yy.hiyo.channel.module.recommend.base.bean.n) r120).a());
        goto L66
    L73:
        if ((r120 instanceof d1) == false) goto L76;
        r28 = ((d1) r120).q();
        goto L71
    L76:
        if ((r120 instanceof q) == false) goto L79;
        r27 = (q) r120;
        goto L70
    L79:
        if ((r120 instanceof x) == false) goto L85;
        x r29 = (x) r120;
        r29.n(this.a.q());
        Iterator<T> r30 = r29.a().iterator();
    L82:
        if (r30.hasNext() == false) goto L85;
        com.yy.appbase.recommend.bean.c r31 = (com.yy.appbase.recommend.bean.c) r30.next();
        r31.setTabCatId(this.a.d());
        r31.setTopTabType(this.a.p());
        goto L82
    L87:
        r6.addAll(r117);
    L89:
        return C(r6);
    L25:
        this.i.addAll(r7);
        goto L26
    }

    private final void k(List<? extends com.yy.appbase.recommend.bean.c> r5) {
        Iterator<T> r6 = r5.iterator();
        int r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L9;
        Object r1 = r6.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        r.v();
    L8:
        ((com.yy.appbase.recommend.bean.c) r1).setColor(com.yy.appbase.recommend.data.a.a.d(r0));
        r0 = r2;
        goto L4
    }

    private final void l(List<v0> r6, List<com.yy.hiyo.channel.module.recommend.base.bean.n> r7) {
        if (r6 == null) goto L11;
        Map r1 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r6, 10)), 16));
        Iterator<T> r8 = r6.iterator();
    L5:
        if (r8.hasNext() == false) goto L12;
        Object r0 = r8.next();
        GameInfo r2 = ((v0) r0).a();
        if (r2 == null) goto L9;
        String r3 = r2.gid;
    L10:
        r1.put(r3, r0);
        goto L5
    L9:
        r3 = null;
    L12:
        ArrayList r9 = new ArrayList();
        Iterator<T> r4 = r7.iterator();
    L14:
        if (r4.hasNext() == false) goto L21;
        com.yy.hiyo.channel.module.recommend.base.bean.n r5 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r4.next();
        if ((r5 instanceof w0) == false) goto L14;
        w0 r10 = (w0) r5;
        v0 r11 = (v0) r1.get(r10.r());
        if (r11 != null) goto L19;
        r9.add(r5);
        goto L14
    L19:
        r10.t(r11.a());
        goto L14
    L21:
        Iterator r12 = r9.iterator();
    L23:
        if (r12.hasNext() == false) goto L25;
        r7.remove((com.yy.hiyo.channel.module.recommend.base.bean.n) r12.next());
        goto L23
    L25:
        return;
    L11:
        r1 = j0.h();
        goto L12
    }

    private final void m(List<com.yy.hiyo.channel.module.recommend.base.bean.n> r8, GetEntranceInfoRes r9) {
        if (r9 == null) goto L12;
        Iterator<T> r10 = r8.iterator();
    L5:
        if (r10.hasNext() == false) goto L27;
        com.yy.hiyo.channel.module.recommend.base.bean.n r0 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r10.next();
        if ((r0 instanceof d0) == false) goto L5;
        String r1 = r9.left_text;
        Intrinsics.checkNotNullExpressionValue(r1, "res.left_text");
        r0.k(r1);
        d0 r2 = (d0) r0;
        String r3 = r9.right_text;
        Intrinsics.checkNotNullExpressionValue(r3, "res.right_text");
        r2.u(r3);
        String r4 = r9.jump_url;
        Intrinsics.checkNotNullExpressionValue(r4, "res.jump_url");
        r2.v(r4);
        Integer r5 = r9.status;
        Intrinsics.checkNotNullExpressionValue(r5, "res.status");
        r2.w(r5.intValue());
        List<EntranceInfo> r6 = r9.acts;
        Intrinsics.checkNotNullExpressionValue(r6, "res.acts");
        Iterator<T> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L5;
        EntranceInfo r11 = (EntranceInfo) r7.next();
        List<d0.a> r12 = r2.s();
        d0.a r13 = new d0.a();
        String r14 = r11.icon_url;
        Intrinsics.checkNotNullExpressionValue(r14, "it.icon_url");
        r13.g(r14);
        String r15 = r11.name;
        Intrinsics.checkNotNullExpressionValue(r15, "it.name");
        r13.i(r15);
        Long r16 = r11.player_num;
        Intrinsics.checkNotNullExpressionValue(r16, "it.player_num");
        r13.j(r16.longValue());
        String r17 = r11.jump_url;
        Intrinsics.checkNotNullExpressionValue(r17, "it.jump_url");
        r13.h(r17);
        r13.f(r2);
        r12.add(r13);
        goto L10
    L27:
        return;
    L12:
        Iterator<T> r18 = r8.iterator();
    L14:
        if (r18.hasNext() == false) goto L28;
        com.yy.hiyo.channel.module.recommend.base.bean.n r19 = (com.yy.hiyo.channel.module.recommend.base.bean.n) r18.next();
        if ((r19 instanceof d0) == false) goto L14;
        r8.remove(r19);
        return;
    }

    private final int n() {
        if (com.yy.base.utils.r.f(this.i) == true) goto L10;
        int r0 = 0;
        int r1 = this.i.size();
    L5:
        if (r0 >= r1) goto L10;
        if ((this.i.get(r0) instanceof com.yy.appbase.recommend.bean.n) == true) goto L14;
        r0 = r0 + 1;
        goto L5
    L14:
        return r0;
    L10:
        return -1;
    }

    private final int o() {
        if (com.yy.base.utils.r.f(this.h) == true) goto L10;
        int r0 = 0;
        int r1 = this.h.size();
    L5:
        if (r0 >= r1) goto L10;
        if ((this.h.get(r0) instanceof t0) == true) goto L14;
        r0 = r0 + 1;
        goto L5
    L14:
        return r0;
    L10:
        return -1;
    }

    private final w t() {
        return (w) this.n.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public List<com.yy.appbase.recommend.bean.c> B(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "channels");
        List r6 = r3;
        if (r4 == false) goto L5;
        r6 = ChannelSuppressor.a.f(r3, this.a.p());
    L5:
        if (r4 == true) goto L7;
    L24:
        return r6;
    L7:
        if (this.a.q() != 9) goto L9;
    L13:
        ArrayList r7 = new ArrayList();
        r7.addAll(r6);
        int r8 = 0;
        Iterator r9 = r.N0(r6, 2).iterator();
    L15:
        if (r9.hasNext() == false) goto L23;
        Object r0 = r9.next();
        int r1 = r8 + 1;
        if (r8 >= 0) goto L20;
        r.v();
    L20:
        if ((((com.yy.appbase.recommend.bean.c) r0) instanceof com.yy.appbase.recommend.bean.g) == false) goto L22;
        ((com.yy.appbase.recommend.bean.c) r7.get(r8)).setStyle(1);
    L22:
        r8 = r1;
        goto L15
    L23:
        return r7;
    L9:
        if (this.a.q() == 10) goto L13;
        if (this.a.q() == 8) goto L13;
        goto L13
    }

    @NotNull
    public List<Object> C(@NotNull List<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        return r2;
    }

    @NotNull
    public g1 D(@NotNull g1 r2) {
        Intrinsics.checkNotNullParameter(r2, "extraData");
        r2.i(null);
        r2.l(null);
        return r2;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.c>>> E(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r11) {
        Intrinsics.checkNotNullParameter(r11, "group");
        com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestGroupChannels(groupId=" + r11.c() + ')', new Object[0]);
        t r0 = new t();
        DataFetcher.k(DataFetcher.a, r11.c(), 0, new c(r11, this, r0), null, 8, null);
        return r0;
    }

    @Nullable
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> F() {
        if (com.yy.appbase.extension.a.a(this.f.f()) == false) goto L6;
        return null;
    L6:
        com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestLoadMore(tabId=" + this.a.k() + ", currOffset=" + this.l + ')', new Object[0]);
        t r0 = new t();
        this.f.q(Boolean.TRUE);
        DataFetcher.a.p(this.a.k(), this.l, this.o, this.a.o(), new d(this, r0));
        return r0;
    }

    @NotNull
    public final LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> G(boolean r6, @NotNull String r7, @Nullable String r8, int r9, @Nullable com.yy.appbase.common.c r10) {
        Intrinsics.checkNotNullParameter(r7, "gameId");
        com.yy.base.logger.m.l("FTChannelNewListTabDataRepository", "requestRefresh " + r8, new Object[0]);
        this.e.q(Boolean.TRUE);
        String r2 = null;
        if (ServiceManagerProxy.e() == true) goto L5;
    L7:
        com.hgrouter.service.b r0 = null;
    L8:
        c0 r1 = (c0) r0;
        if (this.a.q() != 5) goto L12;
        if (r1 == null) goto L12;
        DeepLinkParam r3 = r1.vA();
    L13:
        if (r1 == null) goto L15;
        r2 = r1.CM();
    L15:
        if (r8 == null) goto L17;
        Locale r4 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r4, "US");
        String r11 = r8.toLowerCase(r4);
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase(locale)");
        this.o = r11;
    L17:
        com.yy.hiyo.channel.module.recommend.base.bean.d r12 = new com.yy.hiyo.channel.module.recommend.base.bean.d();
        r12.r(this.a.k());
        r12.s(this.a.p());
        r12.n(r7);
        r12.p(r3);
        r12.o(this.o);
        r12.q(this.a.o());
        r12.k(r9);
        r12.l(r2);
        h.a.n(new e(this, r6, r10), r6, r12);
        return this.m;
    L12:
        r3 = null;
        goto L13
    L5:
        if (ServiceManagerProxy.c().b(c0.class) == false) goto L7;
        r0 = ServiceManagerProxy.getService(c0.class);
        goto L8
    }

    public final void I(long r1) {
        this.l = r1;
    }

    public final void J(boolean r1) {
        this.c = r1;
    }

    public final void K(@Nullable Map<Integer, ? extends Object> r1) {
        this.g = r1;
    }

    @NotNull
    public final t<Boolean> p() {
        return this.k;
    }

    public final long q() {
        return this.l;
    }

    @NotNull
    public final t<com.yy.appbase.common.m<com.yy.appbase.common.k<Object>>> r() {
        return this.m;
    }

    public final boolean s() {
        return this.c;
    }

    @NotNull
    public final t<Boolean> u() {
        return this.e;
    }

    @NotNull
    public final t<Boolean> v() {
        return this.f;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.p w() {
        return this.a;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> x() {
        return this.i;
    }

    @NotNull
    public final t<Boolean> y() {
        return this.j;
    }

    @NotNull
    public final List<Object> z() {
        return this.h;
    }
}
