package com.yy.hiyo.bbs.bussiness.location.more;

import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.entity.PostSecType;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.CityUser;
import net.ihago.bbs.srv.mgr.GetCityUsersRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationMoreVM {

    @NotNull
    public static final a i = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private String b;
    private boolean c;
    private v d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.q> e;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> f;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> g;

    @NotNull
    private final androidx.lifecycle.t<Integer> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<GetCityUsersRes> {
        final /* synthetic */ LocationMoreVM a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetCityUsersRes a;
            final /* synthetic */ String b;
            final /* synthetic */ LocationMoreVM c;
            final /* synthetic */ boolean d;

            public a(GetCityUsersRes r1, String r2, LocationMoreVM r3, boolean r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList r1 = new ArrayList();
                Iterator<CityUser> r0 = this.a.city_users.iterator();
            L3:
                Object r3 = null;
                if (r0.hasNext() == false) goto L65;
                CityUser r2 = r0.next();
                com.yy.hiyo.bbs.bussiness.tag.bean.q r6 = new com.yy.hiyo.bbs.bussiness.tag.bean.q();
                Long r7 = r2.user.uid;
                Intrinsics.checkNotNullExpressionValue(r7, "item.user.uid");
                r6.A(r7.longValue());
                r6.r(this.b);
                String r8 = r2.user.avatar;
                Intrinsics.checkNotNullExpressionValue(r8, "item.user.avatar");
                r6.u(r8);
                String r9 = r2.user.nick;
                Intrinsics.checkNotNullExpressionValue(r9, "item.user.nick");
                r6.v(r9);
                String r10 = r2.distance;
                Intrinsics.checkNotNullExpressionValue(r10, "item.distance");
                r6.s(r10);
                String r11 = r2.cid;
                Intrinsics.checkNotNullExpressionValue(r11, "item.cid");
                r6.q(r11);
                Boolean r12 = r2.on_mic;
                Intrinsics.checkNotNullExpressionValue(r12, "item.on_mic");
                r6.w(r12.booleanValue());
                Boolean r13 = r2.online;
                Intrinsics.checkNotNullExpressionValue(r13, "item.online");
                r6.x(r13.booleanValue());
                String r14 = r2.user.sign;
                Intrinsics.checkNotNullExpressionValue(r14, "item.user.sign");
                r6.z(r14);
                Long r15 = r2.user.sex;
                Intrinsics.checkNotNullExpressionValue(r15, "item.user.sex");
                r6.y(r15.longValue());
                String r16 = r2.user.birthday;
                Intrinsics.checkNotNullExpressionValue(r16, "item.user.birthday");
                r6.n(r16);
                r6.t(LocationMoreVM.b(this.c));
                r6.p(r2.user.birthday);
                ArrayList r17 = new ArrayList();
                List<AlbumInfo> r18 = r2.album;
                Intrinsics.checkNotNullExpressionValue(r18, "item.album");
                Iterator<T> r19 = r18.iterator();
            L7:
                if (r19.hasNext() == false) goto L51;
                AlbumInfo r20 = (AlbumInfo) r19.next();
                Integer r110 = r20.media.type;
                int r111 = PostSecType.POST_SEC_TYPE_IMAGES.getValue();
                if (r110 == null) goto L35;
                if (r110.intValue() != r111) goto L35;
                String r112 = r20.media.content;
                if (r112 != null) goto L16;
            L19:
                boolean r113 = true;
            L20:
                if (r113 == true) goto L7;
                List r21 = com.yy.hiyo.bbs.base.q.a.p(r20.media.content, PostImage.class);
                if (r21 == null) goto L7;
                Iterator r22 = r21.iterator();
            L25:
                if (r22.hasNext() == false) goto L7;
                PostImage r114 = (PostImage) r22.next();
                String r115 = r114.getMUrl();
                if (r115 != null) goto L29;
            L32:
                boolean r116 = true;
            L33:
                if (r116 == true) goto L25;
                String r117 = r114.getMUrl();
                Intrinsics.e(r117);
                r17.add(r117);
                goto L25
            L29:
                if (r115.length() == 0) goto L32;
                r116 = false;
                goto L33
            L16:
                if (r112.length() == 0) goto L19;
                r113 = false;
            L35:
                int r118 = PostSecType.POST_SEC_TYPE_VEDIO.getValue();
                if (r110 == null) goto L7;
                if (r110.intValue() != r118) goto L7;
                LocationMoreVM r119 = this.c;
                String r23 = r20.media.content;
                Intrinsics.checkNotNullExpressionValue(r23, "it.media.content");
                VideoSectionInfo r24 = LocationMoreVM.g(r119, r23);
                if (r24 == null) goto L7;
                String r120 = r24.getMSnap();
                if (r120 != null) goto L45;
            L48:
                boolean r121 = true;
            L49:
                if (r121 == true) goto L7;
                String r25 = r24.getMSnap();
                Intrinsics.e(r25);
                r17.add(r25);
                goto L7
            L45:
                if (r120.length() == 0) goto L48;
                r121 = false;
                goto L49
            L51:
                r6.o(r17);
                Iterator r26 = LocationMoreVM.f(this.c).iterator();
            L53:
                if (r26.hasNext() == false) goto L63;
                Object r27 = r26.next();
                long r28 = ((com.yy.hiyo.bbs.bussiness.tag.bean.q) r27).m();
                Long r122 = r2.user.uid;
                if (r122 != null) goto L58;
            L60:
                boolean r29 = false;
            L61:
                if (r29 == false) goto L53;
                r3 = r27;
                goto L63
            L58:
                if (r28 != r122.longValue()) goto L60;
                r29 = true;
            L63:
                if (r3 != null) goto L3;
                LocationMoreVM.f(this.c).add(r6);
                r1.add(r6);
                goto L3
            L65:
                Object[] r4 = new Object[2];
                r4[0] = r1;
                v r5 = LocationMoreVM.d(this.c);
                if (r5 != null) goto L68;
                Intrinsics.x("pageInfo");
                r5 = null;
            L68:
                r4[1] = r5;
                com.yy.base.logger.m.l("LocationMoreVM", "getData success:%s, pageInfo:%s", r4);
                if (this.d == false) goto L75;
                androidx.lifecycle.t r30 = LocationMoreVM.c(this.c);
                v r31 = LocationMoreVM.d(this.c);
                if (r31 != null) goto L73;
                Intrinsics.x("pageInfo");
                v r32 = null;
            L74:
                com.yy.hiyo.bbs.bussiness.tag.bean.u r33 = new com.yy.hiyo.bbs.bussiness.tag.bean.u(r1, r32, null, 4, null);
            L80:
                r30.n(r33);
                return;
            L73:
                r32 = r31;
                goto L74
            L75:
                r30 = LocationMoreVM.e(this.c);
                v r34 = LocationMoreVM.d(this.c);
                if (r34 != null) goto L78;
                Intrinsics.x("pageInfo");
                v r35 = null;
            L79:
                r33 = new com.yy.hiyo.bbs.bussiness.tag.bean.u(r1, r35, null, 4, null);
                goto L80
            L78:
                r35 = r34;
                goto L79
            }
        }

        b(LocationMoreVM r1, String r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetCityUsersRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r7, @Nullable String r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            com.yy.base.logger.m.l("LocationMoreVM", "getData fail, code:%s, msg:%s", new Object[]{Integer.valueOf(r7), r8});
            if (this.c == false) goto L5;
            LocationMoreVM.c(this.a).n(new com.yy.hiyo.bbs.bussiness.tag.bean.u(kotlin.collections.r.m(), new v(), null, 4, null));
            return;
        L5:
            LocationMoreVM.a(this.a).n(Integer.valueOf(r7));
        }

        public void a(@Nullable GetCityUsersRes r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (r8 == null) goto L9;
            LocationMoreVM r10 = this.a;
            String r0 = this.b;
            boolean r1 = this.c;
            v r2 = LocationMoreVM.d(r10);
            if (r2 != null) goto L7;
            Intrinsics.x("pageInfo");
            r2 = null;
        L7:
            Long r3 = r8.page.offset;
            Intrinsics.checkNotNullExpressionValue(r3, "it.page.offset");
            r2.g(r3.longValue());
            Long r4 = r8.page.total;
            Intrinsics.checkNotNullExpressionValue(r4, "it.page.total");
            r2.i(r4.longValue());
            Long r5 = r8.page.snap;
            Intrinsics.checkNotNullExpressionValue(r5, "it.page.snap");
            r2.h(r5.longValue());
            com.yy.base.logger.m.l("LocationMoreVM", "getData, offset:%s, total:%s", new Object[]{Long.valueOf(r2.b()), Long.valueOf(r2.d())});
            com.yy.base.taskexecutor.u.T(new a(r8, r0, r10, r1), 0, com.yy.weight.extensions.a.C2724a.b.a());
            return;
        }
    }

    static {
        i = new a(null);
    }

    public LocationMoreVM() {
        this.a = kotlin.k.b(LocationMoreVM$tagPageService$2.INSTANCE);
        this.b = "";
        this.c = true;
        this.e = new ArrayList();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
    }

    public static final /* synthetic */ androidx.lifecycle.t a(LocationMoreVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean b(LocationMoreVM r0) {
        return r0.c;
    }

    public static final /* synthetic */ androidx.lifecycle.t c(LocationMoreVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ v d(LocationMoreVM r0) {
        return r0.d;
    }

    public static final /* synthetic */ androidx.lifecycle.t e(LocationMoreVM r0) {
        return r0.f;
    }

    public static final /* synthetic */ List f(LocationMoreVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ VideoSectionInfo g(LocationMoreVM r0, String r1) {
        return r0.n(r1);
    }

    private final void h(String r10, int r11, boolean r12, boolean r13) {
        if (r13 == true) goto L4;
        this.e.clear();
    L4:
        com.yy.base.logger.m.l("LocationMoreVM", "getData, city:%s, gender:%s, online:%s, isLoadMore:%s, hasPermission:%s", new Object[]{r10, Integer.valueOf(r11), Boolean.valueOf(r12), Boolean.valueOf(r13), Boolean.valueOf(this.c)});
        o r3 = m();
        v r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("pageInfo");
        r0 = null;
    L7:
        r3.a(r10, r0, r11, r12, new b(this, r10, r13));
    }

    private final o m() {
        return (o) this.a.getValue();
    }

    private final VideoSectionInfo n(String r3) {
        Object r0 = com.yy.base.utils.json.a.l(r3, VideoSectionInfo.class);     // Catch: Exception -> L4
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo");     // Catch: Exception -> L4
        return (VideoSectionInfo) r0;
    L4:
        com.yy.base.logger.m.l("LocationMoreVM", "getVideoSectionInfo error:%s", new Object[]{r3});
        return null;
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> i() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> j() {
        return this.g;
    }

    public final void k(@NotNull String r2, int r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "city");
        p(r2);
        this.d = new v();
        this.c = r5;
        h(r2, r3, r4, false);
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.bean.u<e0>> l() {
        return this.f;
    }

    public final void o(@NotNull String r2, int r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "city");
        p(r2);
        this.c = r5;
        h(r2, r3, r4, true);
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "city");
        this.b = r2;
    }
}
