package com.yy.hiyo.bbs.bussiness.location;

import androidx.lifecycle.t;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.location.more.o;
import com.yy.hiyo.bbs.bussiness.tag.bean.q;
import com.yy.hiyo.bbs.bussiness.tag.bean.r;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.CityUser;
import net.ihago.bbs.srv.mgr.GetCityPostsRes;
import net.ihago.bbs.srv.mgr.GetCityUsersRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationDetailPageVM {

    @NotNull
    public static final a n = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;
    private v c;

    @NotNull
    private final t<u<e0>> d;

    @NotNull
    private final t<u<e0>> e;

    @NotNull
    private final t<Integer> f;

    @NotNull
    private String g;
    private boolean h;
    private long i;

    @NotNull
    private final CopyOnWriteArrayList<BasePostInfo> j;

    @NotNull
    private final t<Long> k;

    @NotNull
    private final t<r> l;

    @NotNull
    private final t<String> m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetCityUsersRes> {
        final /* synthetic */ LocationDetailPageVM a;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetCityUsersRes a;
            final /* synthetic */ LocationDetailPageVM b;

            public a(GetCityUsersRes r1, LocationDetailPageVM r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<CityUser> r0 = this.a.city_users;
                if (r0 == null) goto L11;
                Intrinsics.checkNotNullExpressionValue(r0, "city_users");
                r r1 = new r();
                r1.g(LocationDetailPageVM.b(this.b));
                r1.k(LocationDetailPageVM.k(this.b));
                r1.j(false);
                ArrayList r2 = new ArrayList();
                Iterator<T> r3 = r0.iterator();
            L6:
                if (r3.hasNext() == false) goto L8;
                CityUser r4 = (CityUser) r3.next();
                q r5 = new q();
                String r6 = r4.distance;
                Intrinsics.checkNotNullExpressionValue(r6, "it.distance");
                r5.s(r6);
                String r7 = r4.user.avatar;
                Intrinsics.checkNotNullExpressionValue(r7, "it.user.avatar");
                r5.u(r7);
                String r8 = r4.user.nick;
                Intrinsics.checkNotNullExpressionValue(r8, "it.user.nick");
                r5.v(r8);
                Long r9 = r4.user.uid;
                Intrinsics.checkNotNullExpressionValue(r9, "it.user.uid");
                r5.A(r9.longValue());
                r5.r(LocationDetailPageVM.b(this.b));
                r5.t(LocationDetailPageVM.d(this.b));
                r5.p(r4.user.birthday);
                r2.add(r5);
                goto L6
            L8:
                r1.l(r2);
                LocationDetailPageVM.i(this.b).n(r1);
                return;
            }
        }

        b(LocationDetailPageVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetCityUsersRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetCityUsersRes r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            if (r5 == null) goto L6;
            LocationDetailPageVM r7 = this.a;
            com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r5, r7), 0, r2.a());
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<GetCityPostsRes> {
        final /* synthetic */ LocationDetailPageVM a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetCityPostsRes a;
            final /* synthetic */ LocationDetailPageVM b;
            final /* synthetic */ boolean c;
            final /* synthetic */ String d;

            public a(GetCityPostsRes r1, LocationDetailPageVM r2, boolean r3, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String r0 = this.a.city;
                LocationDetailPageVM.a(this.b).n(this.a.city);
                LocationDetailPageVM.g(this.b).n(this.a.total_posts);
                ArrayList r4 = new ArrayList();
                ArrayList r1 = new ArrayList();
                Iterator<PostInfo> r2 = this.a.posts.iterator();
            L3:
                boolean r9 = true;
                v r5 = null;
                Object r6 = null;
                v r7 = null;
                if (r2.hasNext() == false) goto L26;
                PostInfo r3 = r2.next();
                com.yy.hiyo.bbs.base.q r8 = com.yy.hiyo.bbs.base.q.a;
                Intrinsics.checkNotNullExpressionValue(r3, "item");
                BasePostInfo r10 = r8.f(r3, "");
                if (r10 == null) goto L3;
                Iterator r11 = LocationDetailPageVM.h(this.b).iterator();
            L9:
                if (r11.hasNext() == false) goto L24;
                Object r12 = r11.next();
                BasePostInfo r13 = (BasePostInfo) r12;
                String r14 = r13.getPostId();
                if (r14 != null) goto L13;
            L16:
                boolean r15 = true;
            L17:
                if (r15 == false) goto L19;
            L21:
                boolean r16 = false;
            L22:
                if (r16 == false) goto L9;
                r6 = r12;
                goto L24
            L19:
                if (Intrinsics.c(r13.getPostId(), r10.getPostId()) == false) goto L21;
                r16 = true;
                goto L22
            L13:
                if (r14.length() == 0) goto L16;
                r15 = false;
            L24:
                if (r6 != null) goto L3;
                r10.setCanJumpToLocation(false);
                r4.add(r10);
                r1.add(r10);
                goto L3
            L26:
                LocationDetailPageVM.h(this.b).addAll(r1);
                if (this.c == false) goto L33;
                t r17 = LocationDetailPageVM.e(this.b);
                v r18 = LocationDetailPageVM.f(this.b);
                if (r18 != null) goto L31;
                Intrinsics.x("pageInfo");
            L32:
                u r19 = new u(r4, r7, null, 4, null);
            L38:
                r17.n(r19);
                long r20 = LocationDetailPageVM.k(this.b);
                Long r21 = this.a.total_users;
                if (r21 == null) goto L45;
                if (r20 != r21.longValue()) goto L45;
                r9 = false;
            L45:
                if (this.c == true) goto L48;
                LocationDetailPageVM r22 = this.b;
                Long r23 = this.a.total_users;
                Intrinsics.checkNotNullExpressionValue(r23, "it.total_users");
                LocationDetailPageVM.l(r22, r23.longValue());
            L48:
                if (this.c == true) goto L70;
                List<CityUser> r24 = this.a.city_users;
                if (r24 == null) goto L71;
                Intrinsics.checkNotNullExpressionValue(r24, "city_users");
                r r25 = new r();
                r25.i(LocationDetailPageVM.d(this.b));
                Intrinsics.checkNotNullExpressionValue(r0, "serviceCity");
                r25.g(r0);
                r25.k(LocationDetailPageVM.k(this.b));
                r25.j(r9);
                ArrayList r26 = new ArrayList();
                Iterator<T> r27 = r24.iterator();
            L53:
                if (r27.hasNext() == false) goto L55;
                CityUser r28 = (CityUser) r27.next();
                q r29 = new q();
                String r30 = r28.distance;
                Intrinsics.checkNotNullExpressionValue(r30, "it.distance");
                r29.s(r30);
                String r31 = r28.user.avatar;
                Intrinsics.checkNotNullExpressionValue(r31, "it.user.avatar");
                r29.u(r31);
                String r32 = r28.user.nick;
                Intrinsics.checkNotNullExpressionValue(r32, "it.user.nick");
                r29.v(r32);
                Long r33 = r28.user.uid;
                Intrinsics.checkNotNullExpressionValue(r33, "it.user.uid");
                r29.A(r33.longValue());
                r29.r(this.d);
                r29.t(LocationDetailPageVM.d(this.b));
                r29.p(r28.user.birthday);
                r26.add(r29);
                goto L53
            L55:
                r25.l(r26);
                LocationDetailPageVM.i(this.b).n(r25);
                return;
            L71:
                return;
            L70:
                return;
            L31:
                r7 = r18;
                goto L32
            L33:
                r17 = LocationDetailPageVM.j(this.b);
                v r34 = LocationDetailPageVM.f(this.b);
                if (r34 != null) goto L36;
                Intrinsics.x("pageInfo");
            L37:
                r19 = new u(r4, r5, null, 4, null);
                goto L38
            L36:
                r5 = r34;
                goto L37
            }
        }

        c(LocationDetailPageVM r1, boolean r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetCityPostsRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (this.b == false) goto L5;
            LocationDetailPageVM.e(this.a).n(new u(kotlin.collections.r.m(), new v(), null, 4, null));
            return;
        L5:
            LocationDetailPageVM.c(this.a).n(Integer.valueOf(r7));
        }

        public void a(@Nullable GetCityPostsRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 == null) goto L9;
            LocationDetailPageVM r9 = this.a;
            boolean r0 = this.b;
            String r1 = this.c;
            v r2 = LocationDetailPageVM.f(r9);
            if (r2 != null) goto L7;
            Intrinsics.x("pageInfo");
            r2 = null;
        L7:
            Long r3 = r7.page.offset;
            Intrinsics.checkNotNullExpressionValue(r3, "it.page.offset");
            r2.g(r3.longValue());
            Long r4 = r7.page.total;
            Intrinsics.checkNotNullExpressionValue(r4, "it.page.total");
            r2.i(r4.longValue());
            Long r5 = r7.page.snap;
            Intrinsics.checkNotNullExpressionValue(r5, "it.page.snap");
            r2.h(r5.longValue());
            com.yy.weight.extensions.a.C2724a r6 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r7, r9, r0, r1), 0, r6.a());
            return;
        }
    }

    static {
        n = new a(null);
    }

    public LocationDetailPageVM() {
        this.a = kotlin.k.b(LocationDetailPageVM$tagPageService$2.INSTANCE);
        this.b = kotlin.k.b(LocationDetailPageVM$userInoService$2.INSTANCE);
        this.d = new t();
        this.e = new t();
        this.f = new t();
        this.g = "";
        this.j = new CopyOnWriteArrayList();
        this.k = new t();
        this.l = new t();
        this.m = new t();
    }

    public static final /* synthetic */ t a(LocationDetailPageVM r0) {
        return r0.m;
    }

    public static final /* synthetic */ String b(LocationDetailPageVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ t c(LocationDetailPageVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean d(LocationDetailPageVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ t e(LocationDetailPageVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ v f(LocationDetailPageVM r0) {
        return r0.c;
    }

    public static final /* synthetic */ t g(LocationDetailPageVM r0) {
        return r0.k;
    }

    public static final /* synthetic */ CopyOnWriteArrayList h(LocationDetailPageVM r0) {
        return r0.j;
    }

    public static final /* synthetic */ t i(LocationDetailPageVM r0) {
        return r0.l;
    }

    public static final /* synthetic */ t j(LocationDetailPageVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ long k(LocationDetailPageVM r2) {
        return r2.i;
    }

    public static final /* synthetic */ void l(LocationDetailPageVM r0, long r1) {
        r0.i = r1;
    }

    private final void u(String r4, boolean r5) {
        if (r5 == true) goto L4;
        this.j.clear();
    L4:
        j r0 = v();
        v r1 = this.c;
        if (r1 != null) goto L7;
        Intrinsics.x("pageInfo");
        r1 = null;
    L7:
        r0.a(r4, r1, new c(this, r5, r4));
    }

    private final j v() {
        return (j) this.a.getValue();
    }

    private final o w() {
        return (o) this.b.getValue();
    }

    @NotNull
    public final t<String> m() {
        return this.m;
    }

    @NotNull
    public final t<Integer> n() {
        return this.f;
    }

    @NotNull
    public final t<u<e0>> o() {
        return this.e;
    }

    public final void p(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "city");
        y(r2);
        this.c = new v();
        this.h = r3;
        u(r2, false);
    }

    public final void q() {
        w().a(this.g, new v(), 0, false, new b(this));
    }

    @NotNull
    public final t<Long> r() {
        return this.k;
    }

    @NotNull
    public final t<r> s() {
        return this.l;
    }

    @NotNull
    public final t<u<e0>> t() {
        return this.d;
    }

    public final void x() {
        u(this.g, true);
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "city");
        this.g = r2;
    }
}
