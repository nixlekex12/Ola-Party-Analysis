package com.yy.hiyo.bbs.home.model;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.service.m;
import com.yy.hiyo.bbs.d1;
import com.yy.hiyo.bbs.g1;
import common.Page;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.entity.Post;
import net.ihago.bbs.srv.mgr.FollowNotice;
import net.ihago.bbs.srv.mgr.GetTabPageReq;
import net.ihago.bbs.srv.mgr.GetTabPageRes;
import net.ihago.bbs.srv.mgr.PageItem;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.PullFollowNoticeReq;
import net.ihago.bbs.srv.mgr.PullFollowNoticeRes;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public interface a {
        void a(@NotNull List<PageItem> r1, @Nullable List<TagBean> r2, @NotNull Page r3, @NotNull String r4);

        void b(long r1, @Nullable String r3);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.model.b$b, reason: collision with other inner class name */
    public interface InterfaceC1172b {
        void a(@NotNull List<com.yy.hiyo.bbs.home.bean.b> r1, @NotNull List<String> r2);

        void b(long r1, @Nullable String r3);
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetTabPageRes> {
        final /* synthetic */ g1 d;
        final /* synthetic */ a f;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ GetTabPageRes a;
            final /* synthetic */ a b;

            public a(GetTabPageRes r1, a r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<PageItem> r0 = this.a.items;
                Intrinsics.checkNotNullExpressionValue(r0, "message.items");
                ArrayList r1 = new ArrayList();
                Iterator<T> r2 = r0.iterator();
            L3:
                List<Tag> r3 = null;
                if (r2.hasNext() == false) goto L14;
                PostInfo r4 = ((PageItem) r2.next()).post;
                if (r4 == null) goto L10;
                Post r5 = r4.post;
                if (r5 == null) goto L10;
                r3 = r5.tags;
            L10:
                if (r3 != null) goto L12;
                r3 = r.m();
            L13:
                r.A(r1, r3);
                goto L3
            L12:
                Intrinsics.checkNotNullExpressionValue(r3, "pageItem.post?.post?.tags ?: emptyList()");
                goto L13
            L14:
                List r6 = r.e0(r1);
                HashSet r7 = new HashSet();
                ArrayList r8 = new ArrayList();
                Iterator r9 = r6.iterator();
            L16:
                if (r9.hasNext() == false) goto L20;
                Object r10 = r9.next();
                if (r7.add(((Tag) r10).tid) == false) goto L16;
                r8.add(r10);
                goto L16
            L20:
                ArrayList r11 = new ArrayList(r.w(r8, 10));
                Iterator r12 = r8.iterator();
            L22:
                if (r12.hasNext() == false) goto L28;
                Tag r13 = (Tag) r12.next();
                TagBean.a r14 = TagBean.Companion.a();
                String r15 = r13.tid;
                Intrinsics.checkNotNullExpressionValue(r15, "tag.tid");
                TagBean.a r16 = r14.Y(r15);
                Long r17 = r13.mode;
                Intrinsics.checkNotNullExpressionValue(r17, "tag.mode");
                TagBean.a r18 = r16.h0(r17.longValue());
                ByteString r19 = r13.blur_thumb;
                if (r19 == null) goto L26;
                byte[] r20 = r19.toByteArray();
            L27:
                r11.add(r18.g(r20).h());
                goto L22
            L26:
                r20 = null;
                goto L27
            L28:
                ArrayList r21 = new ArrayList(r.w(r11, 10));
                Iterator r22 = r11.iterator();
            L30:
                if (r22.hasNext() == false) goto L32;
                r21.add(((TagBean) r22.next()).getMId());
                goto L30
            L32:
                m.a.j(r21, new C1173b(this.b, this.a, r11));
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.model.b$c$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1173b implements com.yy.appbase.callback.b<List<? extends Boolean>> {
            final /* synthetic */ a a;
            final /* synthetic */ GetTabPageRes b;
            final /* synthetic */ List<TagBean> c;

            C1173b(a r1, GetTabPageRes r2, List<TagBean> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<? extends Boolean> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                a r6 = this.a;
                List<PageItem> r7 = this.b.items;
                Intrinsics.checkNotNullExpressionValue(r7, "message.items");
                Page r8 = this.b.page;
                Intrinsics.checkNotNullExpressionValue(r8, "message.page");
                String r0 = this.b.token;
                Intrinsics.checkNotNullExpressionValue(r0, "message.token");
                r6.a(r7, null, r8, r0);
            }

            public void a(@Nullable List<Boolean> r5, @NotNull Object... r6) {
                Intrinsics.checkNotNullParameter(r6, "ext");
                if (r5 == null) goto L11;
                List<TagBean> r7 = this.c;
                int r0 = 0;
                Iterator<T> r8 = r5.iterator();
            L6:
                if (r8.hasNext() == false) goto L11;
                Object r1 = r8.next();
                int r2 = r0 + 1;
                if (r0 >= 0) goto L10;
                r.v();
            L10:
                boolean r3 = ((Boolean) r1).booleanValue();
                r7.get(r0).setMIsFollowing(r3);
                r0 = r2;
            L11:
                a r9 = this.a;
                List<PageItem> r10 = this.b.items;
                Intrinsics.checkNotNullExpressionValue(r10, "message.items");
                List<TagBean> r4 = this.c;
                Page r11 = this.b.page;
                Intrinsics.checkNotNullExpressionValue(r11, "message.page");
                String r12 = this.b.token;
                Intrinsics.checkNotNullExpressionValue(r12, "message.token");
                r9.a(r10, r4, r11, r12);
            }
        }

        c(g1 r1, a r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            long r0 = r5;
            this.f.b(r0, r4);
            this.d.a(false, r0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.f.b(-1, "");
            this.d.a(false, 99);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetTabPageRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetTabPageRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            super.l(r10, r11, r13);
            if (com.yy.hiyo.proto.r.u(r11) == false) goto L45;
            List<PageItem> r0 = r10.items;
            if (r0 == null) goto L45;
            Intrinsics.checkNotNullExpressionValue(r0, "message.items");
            if ((!r0.isEmpty()) == false) goto L45;
            if (r10.page == null) goto L45;
            a r14 = this.f;
            if (u.O() == false) goto L13;
            u.S(new a(r10, r14));
        L44:
            this.d.a(true, r11);
            return;
        L13:
            List<PageItem> r1 = r10.items;
            Intrinsics.checkNotNullExpressionValue(r1, "message.items");
            ArrayList r2 = new ArrayList();
            Iterator<T> r3 = r1.iterator();
        L14:
            List<Tag> r4 = null;
            if (r3.hasNext() == false) goto L25;
            PostInfo r5 = ((PageItem) r3.next()).post;
            if (r5 == null) goto L21;
            Post r6 = r5.post;
            if (r6 == null) goto L21;
            r4 = r6.tags;
        L21:
            if (r4 != null) goto L23;
            r4 = r.m();
        L24:
            r.A(r2, r4);
            goto L14
        L23:
            Intrinsics.checkNotNullExpressionValue(r4, "pageItem.post?.post?.tags ?: emptyList()");
            goto L24
        L25:
            List r7 = r.e0(r2);
            HashSet r8 = new HashSet();
            ArrayList r9 = new ArrayList();
            Iterator r12 = r7.iterator();
        L27:
            if (r12.hasNext() == false) goto L31;
            Object r15 = r12.next();
            if (r8.add(((Tag) r15).tid) == false) goto L27;
            r9.add(r15);
            goto L27
        L31:
            ArrayList r16 = new ArrayList(r.w(r9, 10));
            Iterator r17 = r9.iterator();
        L33:
            if (r17.hasNext() == false) goto L39;
            Tag r18 = (Tag) r17.next();
            TagBean.a r19 = TagBean.Companion.a();
            String r20 = r18.tid;
            Intrinsics.checkNotNullExpressionValue(r20, "tag.tid");
            TagBean.a r21 = r19.Y(r20);
            Long r22 = r18.mode;
            Intrinsics.checkNotNullExpressionValue(r22, "tag.mode");
            TagBean.a r23 = r21.h0(r22.longValue());
            ByteString r24 = r18.blur_thumb;
            if (r24 == null) goto L37;
            byte[] r25 = r24.toByteArray();
        L38:
            r16.add(r23.g(r25).h());
            goto L33
        L37:
            r25 = null;
            goto L38
        L39:
            ArrayList r26 = new ArrayList(r.w(r16, 10));
            Iterator r27 = r16.iterator();
        L41:
            if (r27.hasNext() == false) goto L43;
            r26.add(((TagBean) r27.next()).getMId());
            goto L41
        L43:
            m.a.j(r26, new C1173b(r14, r10, r16));
        L45:
            this.f.b(r11, r13);
            this.d.a(false, r11);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.d<PullFollowNoticeRes> {
        final /* synthetic */ InterfaceC1172b d;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ InterfaceC1172b a;
            final /* synthetic */ List b;
            final /* synthetic */ PullFollowNoticeRes c;

            public a(InterfaceC1172b r1, List r2, PullFollowNoticeRes r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1172b r0 = this.a;
                List<com.yy.hiyo.bbs.home.bean.b> r1 = this.b;
                List<String> r2 = this.c.ids;
                Intrinsics.checkNotNullExpressionValue(r2, "message.ids");
                r0.a(r1, r2);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.model.b$d$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1174b implements Runnable {
            final /* synthetic */ InterfaceC1172b a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            public RunnableC1174b(InterfaceC1172b r1, long r2, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(this.b, this.c);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ InterfaceC1172b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public c(InterfaceC1172b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(this.b, this.c);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.model.b$d$d, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1175d implements Runnable {
            final /* synthetic */ InterfaceC1172b a;

            public RunnableC1175d(InterfaceC1172b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(-1, "");
            }
        }

        d(InterfaceC1172b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            com.yy.base.logger.m.l("DiscoveryFollowModel", "pullFollowNoticeReq retryWhenError", new Object[0]);
            InterfaceC1172b r0 = this.d;
            if (u.O() == false) goto L5;
            r0.b(r6, r5);
        L6:
            return false;
        L5:
            u.W(new c(r0, r6, r5));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("DiscoveryFollowModel", "pullFollowNoticeReq timeout", new Object[0]);
            InterfaceC1172b r0 = this.d;
            if (u.O() == false) goto L5;
            r0.b(-1, "");
        L6:
            return false;
        L5:
            u.W(new RunnableC1175d(r0));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(PullFollowNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull PullFollowNoticeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L12;
            com.yy.base.logger.m.l("DiscoveryFollowModel", "pullFollowNoticeReq " + r3.users + ", " + r3.uids, new Object[0]);
            ArrayList r5 = new ArrayList();
            List<FollowNotice> r7 = r3.users;
            Intrinsics.checkNotNullExpressionValue(r7, "message.users");
            Iterator<T> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L8;
            FollowNotice r9 = (FollowNotice) r8.next();
            com.yy.hiyo.bbs.home.model.a r0 = com.yy.hiyo.bbs.home.model.a.a;
            Intrinsics.checkNotNullExpressionValue(r9, "it");
            r5.add(r0.b(r9));
            goto L6
        L8:
            InterfaceC1172b r10 = this.d;
            if (u.O() == false) goto L11;
            List<String> r11 = r3.ids;
            Intrinsics.checkNotNullExpressionValue(r11, "message.ids");
            r10.a(r5, r11);
            return;
        L11:
            u.W(new a(r10, r5, r3));
            return;
        L12:
            InterfaceC1172b r12 = this.d;
            if (u.O() == false) goto L15;
            r12.b(r4, r6);
            return;
        L15:
            u.W(new RunnableC1174b(r12, r4, r6));
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(boolean r4, @NotNull com.yy.hiyo.bbs.home.page.a r5, @NotNull a r6) {
        Intrinsics.checkNotNullParameter(r5, "pageInfo");
        Intrinsics.checkNotNullParameter(r6, "callback");
        int r0 = 3;
        if (r4 == true) goto L5;
    L8:
        Page r7 = new Page.Builder().offset(Long.valueOf(r5.a())).snap(Long.valueOf(r5.b())).build();
        GetTabPageReq r8 = new GetTabPageReq.Builder().page(r7).markType(Integer.valueOf(TopicMarkType.TOPIC_MARK_TYPE_FOLLOW.getValue())).follow_tab_ab(Integer.valueOf(r0)).build();
        g1 r9 = com.yy.hiyo.bbs.b.a.a("DiscoveryFollowModel", "bbs/fetchTopicTypeData");
        com.yy.hiyo.proto.r.o().H(r8, new c(r9, r6));
        return;
    L5:
        if (d1.a.a() == true) goto L8;
        r0 = 1;
        goto L8
    }

    public final void b(@NotNull List<String> r4, @NotNull InterfaceC1172b r5) {
        Intrinsics.checkNotNullParameter(r4, "ids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        PullFollowNoticeReq r6 = new PullFollowNoticeReq.Builder().ids(r4).build();
        com.yy.base.logger.m.l("DiscoveryFollowModel", "pullFollowNoticeReq start!", new Object[0]);
        com.yy.hiyo.proto.r.o().H(r6, new d(r5));
    }
}
