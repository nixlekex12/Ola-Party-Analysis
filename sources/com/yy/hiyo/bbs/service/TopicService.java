package com.yy.hiyo.bbs.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.BbsTagEditCacheDBBean;
import com.yy.appbase.data.FollowedTagDBBean;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.z0;
import com.yy.hiyo.bbs.bussiness.post.postitem.ReportParamBean;
import com.yy.webservice.event.JsEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.base.tag.Topic;
import net.ihago.bbs.srv.mgr.ECode;
import net.ihago.bbs.srv.mgr.FollowTagReq;
import net.ihago.bbs.srv.mgr.FollowTagRes;
import net.ihago.bbs.srv.mgr.GetHotTagsReq;
import net.ihago.bbs.srv.mgr.GetTagListReq;
import net.ihago.bbs.srv.mgr.GetTagListRes;
import net.ihago.bbs.srv.mgr.GetTopicListReq;
import net.ihago.bbs.srv.mgr.GetTopicListRes;
import net.ihago.bbs.srv.mgr.HomePageTagItem;
import net.ihago.bbs.srv.mgr.ListHomePageTagReq;
import net.ihago.bbs.srv.mgr.ListHomePageTagRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.SearchTagReq;
import net.ihago.bbs.srv.mgr.SearchTagRes;
import net.ihago.bbs.srv.mgr.SetTagBottomReq;
import net.ihago.bbs.srv.mgr.SetTagBottomRes;
import net.ihago.bbs.srv.mgr.SetUgcTagReq;
import net.ihago.bbs.srv.mgr.SetUgcTagRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TopicService implements com.yy.hiyo.bbs.base.service.j {

    @NotNull
    private final HashMap<String, a1> a;

    @NotNull
    private final HashMap<String, TagBean> b;

    @NotNull
    private final HashMap<String, List<UserInfoKS>> c;

    @Nullable
    private com.yy.appbase.data.j<com.yy.appbase.data.b> d;

    @Nullable
    private String f;

    static final class a implements com.yy.framework.core.t {
        final /* synthetic */ TopicService a;

        a(TopicService r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public final void notify(com.yy.framework.core.y r4) {
            TopicService r1 = this.a;
            monitor-enter("key_follow_cache_init_88");
        L10:
            th = move-exception;
            throw th;
        L5:
            if (r4.a != com.yy.framework.core.e.q) goto L7;
            TopicService.h(r1, null);     // Catch: Throwable -> L10
        L7:
            Unit r5 = Unit.a;     // Catch: Throwable -> L10
            monitor-exit("key_follow_cache_init_88");
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<SetUgcTagRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.a d;

        b(com.yy.hiyo.bbs.base.callback.a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "createTag retryWhenError", new Object[0]);
            this.d.b(-1, "retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "createTag retryWhenTimeout", new Object[0]);
            this.d.b(-1, "retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetUgcTagRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetUgcTagRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            com.yy.hiyo.bbs.base.callback.a r6 = this.d;
            String r8 = r4.tid;
            Intrinsics.checkNotNullExpressionValue(r8, "message.tid");
            r6.onSuccess(r8);
            return;
        L5:
            com.yy.base.logger.m.l("TopicService", "createTag onResponse failed code:" + r5 + " message:" + r4, new Object[0]);
            if (r5 != ECode.E_CODE_UGC_TAG_EXISTS.getValue()) goto L8;
            this.d.c(r4.tid);
            return;
        L8:
            this.d.b(r5, r7);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<SetTagBottomRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Unit> d;

        c(com.yy.appbase.callback.b<Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "drownTag retryWhenError", new Object[0]);
            this.d.W8(-1, "retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "drownTag retryWhenTimeout", new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetTagBottomRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetTagBottomRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(Unit.a, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("TopicService", "drownTag onResponse failed code:" + r5 + " message:" + r4, new Object[0]);
            this.d.W8((int) r5, r7, new Object[0]);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<SetTagBottomRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Unit> d;

        d(com.yy.appbase.callback.b<Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "drownTag retryWhenError", new Object[0]);
            this.d.W8(-1, "retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "drownTag retryWhenTimeout", new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetTagBottomRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetTagBottomRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(Unit.a, new Object[0]);
            return;
        L5:
            com.yy.base.logger.m.l("TopicService", "drownTag onResponse failed code:" + r5 + " message:" + r4, new Object[0]);
            this.d.W8((int) r5, r7, new Object[0]);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<SetUgcTagRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.a d;
        final /* synthetic */ TopicService f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        e(com.yy.hiyo.bbs.base.callback.a r1, TopicService r2, String r3, String r4, String r5, String r6) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
            this.i = r5;
            this.j = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "editTag retryWhenError", new Object[0]);
            this.d.b(-1, "retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "editTag retryWhenTimeout", new Object[0]);
            this.d.b(-1, "retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetUgcTagRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetUgcTagRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L8;
            com.yy.hiyo.bbs.base.service.a r6 = com.yy.hiyo.bbs.base.service.a.a;
            BbsTagEditCacheDBBean r8 = new BbsTagEditCacheDBBean();
            String r9 = this.g;
            String r0 = this.h;
            String r1 = this.i;
            String r2 = this.j;
            r8.setIndex(r9);
            r8.setTagName(r0);
            r8.setTagDesc(r1);
            r8.setTagCover(r2);
            r6.b(r8);
            TagBean r10 = (TagBean) TopicService.e(this.f).get(this.g);
            if (r10 == null) goto L7;
            String r11 = this.i;
            String r12 = this.j;
            r10.setMDesc(r11);
            r10.setMImage(r12);
        L7:
            com.yy.hiyo.bbs.base.callback.a r13 = this.d;
            String r14 = r4.tid;
            Intrinsics.checkNotNullExpressionValue(r14, "message.tid");
            r13.onSuccess(r14);
            return;
        L8:
            com.yy.base.logger.m.l("TopicService", "editTag onResponse failed code:" + r5 + " message:" + r4, new Object[0]);
            this.d.b(r5, r7);
        }
    }

    @SourceDebugExtension
    public static final class f extends com.yy.hiyo.proto.callback.k<ListHomePageTagRes> {
        final /* synthetic */ TopicService g;
        final /* synthetic */ com.yy.appbase.callback.b<List<z0>> h;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ ListHomePageTagRes a;
            final /* synthetic */ Integer b;
            final /* synthetic */ TopicService c;
            final /* synthetic */ com.yy.appbase.callback.b d;

            public a(ListHomePageTagRes r1, Integer r2, TopicService r3, com.yy.appbase.callback.b r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List<HomePageTagItem> r0 = this.a.items;
                if (r0 != null) goto L5;
            L8:
                boolean r1 = true;
            L10:
                if (r1 == false) goto L15;
                List<Tag> r2 = this.a.tags;
                Intrinsics.checkNotNullExpressionValue(r2, "res.tags");
                ArrayList r5 = new ArrayList();
                Iterator<T> r3 = r2.iterator();
            L13:
                if (r3.hasNext() == false) goto L20;
                Tag r6 = (Tag) r3.next();
                com.yy.hiyo.bbs.bussiness.common.r r7 = com.yy.hiyo.bbs.bussiness.common.r.a;
                Intrinsics.checkNotNullExpressionValue(r6, "it");
                kotlin.collections.r.A(r5, kotlin.collections.r.e(new z0(com.yy.hiyo.bbs.bussiness.common.r.t(r7, r6, null, 2, null), null, 0, 6, null)));
            L20:
                if (com.yy.base.taskexecutor.u.O() == false) goto L22;
                TopicService.i(this.c, String.valueOf(this.a.total));
                this.d.O1(r5, new Object[]{TopicService.d(this.c)});
                return;
            L22:
                com.yy.base.taskexecutor.u.W(new b(this.c, this.a, this.d, r5));
                return;
            L15:
                List<HomePageTagItem> r4 = this.a.items;
                Intrinsics.checkNotNullExpressionValue(r4, "res.items");
                r5 = new ArrayList();
                Iterator<T> r8 = r4.iterator();
            L17:
                if (r8.hasNext() == false) goto L20;
                HomePageTagItem r9 = (HomePageTagItem) r8.next();
                com.yy.hiyo.bbs.bussiness.common.r r10 = com.yy.hiyo.bbs.bussiness.common.r.a;
                Tag r11 = r9.tag;
                Intrinsics.checkNotNullExpressionValue(r11, "it.tag");
                TagBean r12 = com.yy.hiyo.bbs.bussiness.common.r.t(r10, r11, null, 2, null);
                com.yy.hiyo.bbs.base.q r13 = com.yy.hiyo.bbs.base.q.a;
                PostInfo r14 = r9.post;
                Intrinsics.checkNotNullExpressionValue(r14, "it.post");
                BasePostInfo r15 = r13.e(r14);
                Intrinsics.checkNotNullExpressionValue(this.b, "homeAdjustAb");
                kotlin.collections.r.A(r5, kotlin.collections.r.e(new z0(r12, r15, this.b.intValue())));
                goto L17
            L5:
                if (r0.isEmpty() == true) goto L8;
                r1 = false;
                goto L10
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ TopicService a;
            final /* synthetic */ ListHomePageTagRes b;
            final /* synthetic */ com.yy.appbase.callback.b c;
            final /* synthetic */ List d;

            public b(TopicService r1, ListHomePageTagRes r2, com.yy.appbase.callback.b r3, List r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TopicService.i(this.a, String.valueOf(this.b.total));
                this.c.O1(this.d, new Object[]{TopicService.d(this.a)});
            }
        }

        f(TopicService r1, com.yy.appbase.callback.b<List<z0>> r2) {
            this.g = r1;
            this.h = r2;
            super("ListHomePageTagReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListHomePageTagRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.base.logger.m.d("TopicService", "ListHomePageTagReq onError code: " + r6, new Object[0]);
            com.yy.appbase.callback.b<List<z0>> r0 = this.h;
            if (r5 != null) goto L5;
            r5 = "unknown error";
        L5:
            r0.W8(r6, r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListHomePageTagRes) r1, r2, r4);
        }

        public void x(@NotNull ListHomePageTagRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            super.w(r20, r21, r23);
            com.yy.base.logger.m.l("TopicService", "ListHomePageTagReq onResponse code: " + r21, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r21) == false) goto L29;
            TopicService.i(this.g, String.valueOf(r20.total));
            Integer r2 = r20.bbs_home_adjust_ab;
            TopicService r3 = this.g;
            com.yy.appbase.callback.b<List<z0>> r4 = this.h;
            if (com.yy.base.taskexecutor.u.O() == false) goto L7;
            com.yy.base.taskexecutor.u.S(new a(r20, r2, r3, r4));
            return;
        L7:
            List<HomePageTagItem> r6 = r20.items;
            if (r6 != null) goto L10;
        L13:
            boolean r7 = true;
        L15:
            if (r7 == false) goto L20;
            List<Tag> r5 = r20.tags;
            Intrinsics.checkNotNullExpressionValue(r5, "res.tags");
            ArrayList r8 = new ArrayList();
            Iterator<T> r9 = r5.iterator();
        L18:
            if (r9.hasNext() == false) goto L26;
            Tag r10 = (Tag) r9.next();
            com.yy.hiyo.bbs.bussiness.common.r r11 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            kotlin.collections.r.A(r8, kotlin.collections.r.e(new z0(com.yy.hiyo.bbs.bussiness.common.r.t(r11, r10, null, 2, null), null, 0, 6, null)));
        L26:
            if (com.yy.base.taskexecutor.u.O() == false) goto L28;
            TopicService.i(r3, String.valueOf(r20.total));
            r4.O1(r8, new Object[]{TopicService.d(r3)});
            return;
        L28:
            com.yy.base.taskexecutor.u.W(new b(r3, r20, r4, r8));
            return;
        L20:
            List<HomePageTagItem> r12 = r20.items;
            Intrinsics.checkNotNullExpressionValue(r12, "res.items");
            ArrayList r13 = new ArrayList();
            Iterator<T> r14 = r12.iterator();
        L22:
            if (r14.hasNext() == false) goto L24;
            HomePageTagItem r15 = (HomePageTagItem) r14.next();
            com.yy.hiyo.bbs.bussiness.common.r r16 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Tag r17 = r15.tag;
            Intrinsics.checkNotNullExpressionValue(r17, "it.tag");
            TagBean r18 = com.yy.hiyo.bbs.bussiness.common.r.t(r16, r17, null, 2, null);
            com.yy.hiyo.bbs.base.q r19 = com.yy.hiyo.bbs.base.q.a;
            PostInfo r110 = r15.post;
            Intrinsics.checkNotNullExpressionValue(r110, "it.post");
            BasePostInfo r111 = r19.e(r110);
            Intrinsics.checkNotNullExpressionValue(r2, "homeAdjustAb");
            kotlin.collections.r.A(r13, kotlin.collections.r.e(new z0(r18, r111, r2.intValue())));
            goto L22
        L24:
            r8 = r13;
            goto L26
        L10:
            if (r6.isEmpty() == true) goto L13;
            r7 = false;
            goto L15
        L29:
            com.yy.appbase.callback.b<List<z0>> r1 = this.h;
            int r22 = (int) r21;
            if (r23 != null) goto L32;
            String r24 = "no response";
        L33:
            r1.W8(r22, r24, new Object[0]);
            return;
        L32:
            r24 = r23;
            goto L33
        }
    }

    @SourceDebugExtension
    public static final class g extends com.yy.hiyo.proto.callback.d<FollowTagRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Unit> d;
        final /* synthetic */ TopicService f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ TopicService a;
            final /* synthetic */ boolean b;
            final /* synthetic */ String c;
            final /* synthetic */ com.yy.appbase.callback.b d;

            public a(TopicService r1, boolean r2, String r3, com.yy.appbase.callback.b r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                monitor-enter("key_follow_cache_init_88");
                com.yy.appbase.data.j r1 = TopicService.c(this.a);     // Catch: Throwable -> L21
                if (r1 != null) goto L7;
            L12:
                monitor-exit("key_follow_cache_init_88");
                if (com.yy.base.taskexecutor.u.O() == false) goto L19;
                TagBean r0 = (TagBean) TopicService.e(this.a).get(this.c);
                if (r0 == null) goto L18;
                r0.setMIsFollowing(!this.b);
            L18:
                this.d.O1(Unit.a, new Object[0]);
                return;
            L19:
                com.yy.base.taskexecutor.u.W(new b(this.a, this.c, this.d, this.b));
                return;
            L7:
                if (com.yy.hiyo.bbs.base.service.m.a.n() == false) goto L12;
                if (this.b == false) goto L11;
                r1.x(kotlin.collections.r.g(new String[]{this.c}));     // Catch: Throwable -> L21
                goto L12
            L11:
                FollowedTagDBBean r4 = new FollowedTagDBBean();     // Catch: Throwable -> L21
                r4.setTid(this.c);     // Catch: Throwable -> L21
                r1.U(r4, true);     // Catch: Throwable -> L21
            L21:
                th = move-exception;
                throw th;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ TopicService a;
            final /* synthetic */ String b;
            final /* synthetic */ com.yy.appbase.callback.b c;
            final /* synthetic */ boolean d;

            public b(TopicService r1, String r2, com.yy.appbase.callback.b r3, boolean r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TagBean r0 = (TagBean) TopicService.e(this.a).get(this.b);
                if (r0 == null) goto L5;
                r0.setMIsFollowing(!this.d);
            L5:
                this.c.O1(Unit.a, new Object[0]);
            }
        }

        g(com.yy.appbase.callback.b<Unit> r1, TopicService r2, boolean r3, String r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "followTag retryWhenError", new Object[0]);
            this.d.W8(-1, "retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "followTag retryWhenTimeout", new Object[0]);
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(FollowTagRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull FollowTagRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L27;
            TopicService r8 = this.f;
            boolean r10 = this.g;
            String r11 = this.h;
            com.yy.appbase.callback.b<Unit> r12 = this.d;
            if (com.yy.base.taskexecutor.u.O() == false) goto L8;
            com.yy.base.taskexecutor.u.S(new a(r8, r10, r11, r12));
            return;
        L8:
            monitor-enter("key_follow_cache_init_88");
            com.yy.appbase.data.j r2 = TopicService.c(r8);     // Catch: Throwable -> L24
            if (r2 != null) goto L12;
        L16:
            monitor-exit("key_follow_cache_init_88");
            if (com.yy.base.taskexecutor.u.O() == false) goto L23;
            TagBean r13 = (TagBean) TopicService.e(r8).get(r11);
            if (r13 == null) goto L22;
            r13.setMIsFollowing(!r10);
        L22:
            r12.O1(Unit.a, new Object[0]);
            return;
        L23:
            com.yy.base.taskexecutor.u.W(new b(r8, r11, r12, r10));
            return;
        L12:
            if (com.yy.hiyo.bbs.base.service.m.a.n() == false) goto L16;
            if (r10 == false) goto L15;
            r2.x(kotlin.collections.r.g(new String[]{r11}));     // Catch: Throwable -> L24
            goto L16
        L15:
            FollowedTagDBBean r4 = new FollowedTagDBBean();     // Catch: Throwable -> L24
            r4.setTid(r11);     // Catch: Throwable -> L24
            r2.U(r4, true);     // Catch: Throwable -> L24
        L24:
            th = move-exception;
            throw th;
        L27:
            com.yy.base.logger.m.l("TopicService", "followTag onResponse failed code:" + r7 + " message:" + r6, new Object[0]);
            this.d.W8((int) r7, r9, new Object[0]);
        }
    }

    public static final class h implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.g a;

        h(com.yy.hiyo.bbs.base.callback.g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
            if ((!r1.isEmpty()) == false) goto L8;
            TagBean r3 = r1.get(0);
            com.yy.hiyo.bbs.base.callback.g r4 = this.a;
            if (r4 == null) goto L12;
            r4.a(r3);
            return;
        L12:
            return;
        L8:
            com.yy.hiyo.bbs.base.callback.g r5 = this.a;
            if (r5 == null) goto L13;
            r5.onError();
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r1) {
            com.yy.hiyo.bbs.base.callback.h.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
            com.yy.hiyo.bbs.base.callback.g r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError();
            return;
        }
    }

    public static final class i implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.g a;

        i(com.yy.hiyo.bbs.base.callback.g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
            if ((!r1.isEmpty()) == false) goto L8;
            TagBean r3 = r1.get(0);
            com.yy.hiyo.bbs.base.callback.g r4 = this.a;
            if (r4 == null) goto L12;
            r4.a(r3);
            return;
        L12:
            return;
        L8:
            com.yy.hiyo.bbs.base.callback.g r5 = this.a;
            if (r5 == null) goto L13;
            r5.onError();
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r1) {
            com.yy.hiyo.bbs.base.callback.h.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
            com.yy.hiyo.bbs.base.callback.g r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError();
            return;
        }
    }

    @SourceDebugExtension
    public static final class j extends com.yy.hiyo.proto.callback.k<GetTagListRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.h g;
        final /* synthetic */ TopicService h;

        j(com.yy.hiyo.bbs.base.callback.h r1, TopicService r2) {
            this.g = r1;
            this.h = r2;
            super("GetTagListReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTagListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            com.yy.hiyo.bbs.base.callback.h r3 = this.g;
            if (r3 == null) goto L6;
            r3.onError();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTagListRes) r1, r2, r4);
        }

        public void x(@NotNull GetTagListRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L14;
            List<Tag> r7 = r5.tags;
            ArrayList r9 = new ArrayList();
            if (r7 == null) goto L10;
            TopicService r10 = this.h;
            Iterator<T> r11 = r7.iterator();
        L8:
            if (r11.hasNext() == false) goto L10;
            Tag r0 = (Tag) r11.next();
            com.yy.hiyo.bbs.bussiness.common.r r1 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r0, "it");
            TagBean r2 = com.yy.hiyo.bbs.bussiness.common.r.t(r1, r0, null, 2, null);
            r9.add(r2);
            TopicService.e(r10).put(r2.getMId(), r2);
        L10:
            com.yy.hiyo.bbs.base.callback.h r12 = this.g;
            if (r12 == null) goto L19;
            r12.a(r9, r5.token);
            return;
        L19:
            return;
        L14:
            com.yy.hiyo.bbs.base.callback.h r13 = this.g;
            if (r13 == null) goto L20;
            r13.onError();
            return;
        }
    }

    public static final class k implements com.yy.hiyo.bbs.base.callback.j {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.i a;

        k(com.yy.hiyo.bbs.base.callback.i r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.j
        public void onError() {
            com.yy.hiyo.bbs.base.callback.i r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError();
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.j
        public void onSuccess(@NotNull List<a1> r2) {
            Intrinsics.checkNotNullParameter(r2, "topicInfoList");
            if (r2.size() <= 0) goto L10;
            a1 r3 = r2.get(0);
            if (r3 == null) goto L10;
            com.yy.hiyo.bbs.base.callback.i r0 = this.a;
            if (r0 == null) goto L14;
            r0.a(r3);
            return;
        L14:
            return;
        L10:
            com.yy.hiyo.bbs.base.callback.i r4 = this.a;
            if (r4 == null) goto L15;
            r4.onError();
            return;
        }
    }

    public static final class l implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ TopicService a;
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.i b;

        l(TopicService r1, com.yy.hiyo.bbs.base.callback.i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
            com.yy.base.logger.m.l("TopicService", "getTagInfo success tagInfo: " + r4, new Object[0]);
            this.a.t(r4.getMTopicId(), this.b);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            com.yy.base.logger.m.l("TopicService", "getTagInfo fail", new Object[0]);
            com.yy.hiyo.bbs.base.callback.i r0 = this.b;
            if (r0 == null) goto L6;
            r0.onError();
            return;
        }
    }

    @SourceDebugExtension
    public static final class m extends com.yy.hiyo.proto.callback.k<GetTopicListRes> {
        final /* synthetic */ com.yy.hiyo.bbs.base.callback.j g;
        final /* synthetic */ TopicService h;

        m(com.yy.hiyo.bbs.base.callback.j r1, TopicService r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTopicListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            com.yy.hiyo.bbs.base.callback.j r3 = this.g;
            if (r3 == null) goto L6;
            r3.onError();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTopicListRes) r1, r2, r4);
        }

        public void x(@NotNull GetTopicListRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L14;
            List<Topic> r5 = r3.topics;
            ArrayList r7 = new ArrayList();
            if (r5 == null) goto L10;
            TopicService r8 = this.h;
            Iterator<T> r9 = r5.iterator();
        L8:
            if (r9.hasNext() == false) goto L10;
            Topic r10 = (Topic) r9.next();
            com.yy.hiyo.bbs.bussiness.common.r r0 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            a1 r11 = r0.w(r10);
            r7.add(r11);
            TopicService.f(r8).put(r11.a(), r11);
        L10:
            com.yy.hiyo.bbs.base.callback.j r12 = this.g;
            if (r12 == null) goto L19;
            r12.onSuccess(r7);
            return;
        L19:
            return;
        L14:
            com.yy.hiyo.bbs.base.callback.j r13 = this.g;
            if (r13 == null) goto L20;
            r13.onError();
            return;
        }
    }

    public static final class n implements com.yy.hiyo.report.base.c {
        final /* synthetic */ com.yy.appbase.callback.b<Unit> a;

        n(com.yy.appbase.callback.b<Unit> r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(com.yy.appbase.callback.b r0, BaseResponseBean r1) {
            g(r0, r1);
        }

        public static /* synthetic */ void c(com.yy.appbase.callback.b r0) {
            f(r0);
        }

        public static /* synthetic */ void d(String r0, com.yy.appbase.callback.b r1) {
            e(r0, r1);
        }

        private static final void e(String r4, final com.yy.appbase.callback.b r5) {
            Intrinsics.checkNotNullParameter(r4, "$response");
            Intrinsics.checkNotNullParameter(r5, "$callback");
            final BaseResponseBean r6 = (BaseResponseBean) com.yy.base.utils.json.a.j(r4, BaseResponseBean.class);
            if (r6.isSuccess() == false) goto L5;
            com.yy.base.logger.m.l("TopicService", "reportTag onResponse success", new Object[0]);
            com.yy.base.taskexecutor.u.W(new o0(r5));
            return;
        L5:
            com.yy.base.logger.m.l("TopicService", "reportTag onResponse failed code:" + r6.code + " message:" + r6.message + " is empty", new Object[0]);
            com.yy.base.taskexecutor.u.W(new p0(r5, r6));
        }

        private static final void f(com.yy.appbase.callback.b r2) {
            Intrinsics.checkNotNullParameter(r2, "$callback");
            r2.O1(Unit.a, new Object[0]);
        }

        private static final void g(com.yy.appbase.callback.b r2, BaseResponseBean r3) {
            Intrinsics.checkNotNullParameter(r2, "$callback");
            r2.W8(r3.code, r3.message, new Object[0]);
        }

        @Override // com.yy.hiyo.report.base.c
        public void a(int r6, @Nullable Exception r7) {
            StringBuilder r0 = new StringBuilder();
            r0.append("reportTag onResponse failed code:");
            r0.append(r6);
            r0.append(" message:");
            String r1 = null;
            if (r7 == null) goto L5;
            String r2 = r7.getMessage();
        L6:
            r0.append(r2);
            com.yy.base.logger.m.l("TopicService", r0.toString(), new Object[0]);
            com.yy.appbase.callback.b<Unit> r3 = this.a;
            if (r7 == null) goto L9;
            r1 = r7.getMessage();
        L9:
            r3.W8(r6, r1, new Object[0]);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.report.base.c
        public void onSuccess(@NotNull final String r4) {
            Intrinsics.checkNotNullParameter(r4, "response");
            if (r4.length() != 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L9;
            com.yy.base.logger.m.l("TopicService", "reportTag onResponse failed code:-1 message:response is empty", new Object[0]);
            this.a.W8(-1, "response is emepty", new Object[0]);
            return;
        L9:
            final com.yy.appbase.callback.b<Unit> r1 = this.a;
            com.yy.base.taskexecutor.u.q(new n0(r4, r1));
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class o extends com.yy.hiyo.proto.callback.d<SearchTagRes> {
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.appbase.callback.b<List<TagBean>> f;
        final /* synthetic */ String g;
        final /* synthetic */ TopicService h;

        o(String r1, com.yy.appbase.callback.b<List<TagBean>> r2, String r3, TopicService r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("TopicService", "searchTag " + this.d + " retryWhenError", new Object[0]);
            this.f.W8(-1, "retryWhenError", new Object[]{this.d, this.g});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("TopicService", "searchTag " + this.d + " retryWhenTimeout", new Object[0]);
            this.f.W8(-1, "retryWhenTimeout", new Object[]{this.d, this.g});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchTagRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SearchTagRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L12;
            List<Tag> r8 = r6.list;
            if (r8 == null) goto L10;
            TopicService r10 = this.h;
            List<TagBean> r11 = new ArrayList(kotlin.collections.r.w(r8, 10));
            Iterator<T> r12 = r8.iterator();
        L8:
            if (r12.hasNext() == false) goto L11;
            Tag r13 = (Tag) r12.next();
            com.yy.hiyo.bbs.bussiness.common.r r0 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r13, "it");
            TagBean r14 = com.yy.hiyo.bbs.bussiness.common.r.t(r0, r13, null, 2, null);
            TopicService.e(r10).put(r14.getMId(), r14);
            r11.add(r14);
        L11:
            this.f.O1(r11, new Object[]{this.d, this.g});
            return;
        L10:
            r11 = kotlin.collections.r.m();
            goto L11
        L12:
            com.yy.base.logger.m.l("TopicService", "searchTag " + this.d + " onResponse failed code:" + r7 + " message:" + r6, new Object[0]);
            this.f.W8((int) r7, r9, new Object[]{this.d, this.g});
        }
    }

    @SourceDebugExtension
    public static final class p implements Runnable {
        final /* synthetic */ TopicService a;

        public p(TopicService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, new a(this.a));
        }
    }

    public TopicService() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, new a(this));
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new p(this));
    }

    public static /* synthetic */ void b(long r0, String r2, String r3, TagBean r4, com.yy.appbase.callback.b r5) {
        v(r0, r2, r3, r4, r5);
    }

    public static final /* synthetic */ com.yy.appbase.data.j c(TopicService r0) {
        return r0.n();
    }

    public static final /* synthetic */ String d(TopicService r0) {
        return r0.f;
    }

    public static final /* synthetic */ HashMap e(TopicService r0) {
        return r0.b;
    }

    public static final /* synthetic */ HashMap f(TopicService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void h(TopicService r0, com.yy.appbase.data.j r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void i(TopicService r0, String r1) {
        r0.f = r1;
    }

    private final void l(List<String> r3, com.yy.appbase.callback.b<List<z0>> r4) {
        ListHomePageTagReq r5 = new ListHomePageTagReq.Builder().ids(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new f(this, r4));
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> n() {
        if (this.d != null) goto L6;
        this.d = ((com.yy.appbase.service.o) ServiceManagerProxy.c().U(com.yy.appbase.service.o.class)).Pk(FollowedTagDBBean.class);
    L6:
        return this.d;
    }

    private final List<TagBean> p(List<String> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r1 = (String) r5.next();
        TagBean r2 = this.b.get(r1);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    private final void q(List<String> r3, com.yy.hiyo.bbs.base.callback.h r4) {
        GetTagListReq r5 = new GetTagListReq.Builder().ids(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new j(r4, this));
    }

    private final void u(List<String> r4, com.yy.hiyo.bbs.base.callback.j r5) {
        GetTopicListReq r6 = new GetTopicListReq.Builder().ids(r4).build();
        com.yy.hiyo.proto.r.o().M(r6, new m(r5, this, "TopicService_Ibbs.GetTopicListReq"));
    }

    private static final void v(long r3, String r5, String r6, TagBean r7, com.yy.appbase.callback.b r8) {
        Intrinsics.checkNotNullParameter(r5, "$reportName");
        Intrinsics.checkNotNullParameter(r6, "$reportAvatar");
        Intrinsics.checkNotNullParameter(r7, "$tagBean");
        Intrinsics.checkNotNullParameter(r8, "$callback");
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        ReportParamBean r1 = new ReportParamBean();
        r1.type = 40;
        r1.reportUserName = r0.nick;
        r1.reportedUid = r3;
        r1.reportedUserName = r5;
        r1.reportedAvatarUrl = r6;
        r1.reportPictures = kotlin.collections.r.r(new String[]{r7.getMImage()});
        com.google.gson.m r4 = new com.google.gson.m();
        r4.o("tag_id", r7.getMId());
        r4.o("text", r7.getMText());
        r4.o("desc", r7.getMDesc());
        Unit r9 = Unit.a;
        r1.reportTexts = kotlin.collections.r.r(new String[]{r4.toString()});
        r1.mac = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        r1.ip = com.yy.base.utils.network.g.u();
        r1.tagId = r7.getMId();
        r1.makeSign();
        String r10 = com.yy.base.utils.json.a.o(r1);
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L8;
        com.yy.hiyo.report.base.d r12 = (com.yy.hiyo.report.base.d) r11.U(com.yy.hiyo.report.base.d.class);
        if (r12 == null) goto L9;
        r12.hO(r10, new n(r8));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Bv(@NotNull String r2, @Nullable com.yy.hiyo.bbs.base.callback.i r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        tD(r2, new l(this, r3));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Fy(@NotNull String r4, boolean r5, @NotNull com.yy.appbase.callback.b<Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "tId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.hiyo.proto.r.o().M(new FollowTagReq(r4, Boolean.valueOf(r5)), new g(r6, this, r5, r4));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void GA(@NotNull String r3, @NotNull String r4, int r5, @NotNull com.yy.appbase.callback.b<List<TagBean>> r6) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "keyWords");
        Intrinsics.checkNotNullParameter(r6, "callback");
        SearchTagReq r0 = new SearchTagReq(r3, Integer.valueOf(r5), r4);
        com.yy.hiyo.proto.r.o().M(r0, new o(r3, r6, r4, this));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Ij(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.c.remove(r2);
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Jf(@NotNull String r2, @NotNull List<? extends UserInfoKS> r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        Intrinsics.checkNotNullParameter(r3, "list");
        this.c.put(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void La(@NotNull List<String> r2, @NotNull com.yy.appbase.callback.b<List<z0>> r3) {
        Intrinsics.checkNotNullParameter(r2, "tagIdList");
        Intrinsics.checkNotNullParameter(r3, "callback");
        l(r2, r3);
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Nb(@NotNull String r2, @Nullable com.yy.hiyo.bbs.base.callback.g r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        if (r2.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        if (r3 == null) goto L12;
        r3.onError();
        return;
    L12:
        return;
    L10:
        List<String> r4 = Collections.singletonList(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "singletonList(tagId)");
        q(r4, new i(r3));
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void QK(@NotNull List<String> r4, @Nullable com.yy.hiyo.bbs.base.callback.h r5) {
        Intrinsics.checkNotNullParameter(r4, "tagIdList");
        List<TagBean> r0 = s(r4);
        if (r0.size() >= r4.size()) goto L8;
        q(r4, r5);
        if ((!r0.isEmpty()) == false) goto L11;
        if (r5 == null) goto L12;
        r5.b(r0);
        return;
    L12:
        return;
    L11:
        return;
    L8:
        if (r5 == null) goto L14;
        r5.a(r0, "");
        return;
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    @NotNull
    public JsEvent[] WB(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        return new com.yy.hiyo.bbs.service.js.a(r2).tO();
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void Yp(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull com.yy.hiyo.bbs.base.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "introduction");
        Intrinsics.checkNotNullParameter(r4, "cover");
        Intrinsics.checkNotNullParameter(r5, "callback");
        SetUgcTagReq r6 = new SetUgcTagReq.Builder().name(r2).text(r3).image(r4).build();
        com.yy.hiyo.proto.r.o().M(r6, new b(r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void eI(@NotNull String r4, @NotNull com.yy.appbase.callback.b<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "tId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.proto.r.o().M(new SetTagBottomReq(r4, Boolean.TRUE), new c(r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public boolean hk(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        if (this.c.get(r4) == null) goto L13;
        List<UserInfoKS> r6 = this.c.get(r4);
        if (r6 == null) goto L18;
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L19;
        if (((UserInfoKS) r7.next()).uid != r5) goto L8;
        return true;
    L19:
        return false;
    L18:
        return false;
    L13:
        return false;
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void iC(final long r9, @NotNull final String r11, @NotNull final String r12, @NotNull final TagBean r13, @NotNull final com.yy.appbase.callback.b<Unit> r14) {
        Intrinsics.checkNotNullParameter(r11, "reportName");
        Intrinsics.checkNotNullParameter(r12, "reportAvatar");
        Intrinsics.checkNotNullParameter(r13, "tagBean");
        Intrinsics.checkNotNullParameter(r14, "callback");
        com.yy.base.taskexecutor.u.q(new m0(r9, r11, r12, r13, r14));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void iL(@NotNull String r4, @NotNull com.yy.appbase.callback.b<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "tId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.proto.r.o().M(new SetTagBottomReq(r4, Boolean.FALSE), new d(r5));
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    @Nullable
    public TagBean oN(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        return this.b.get(r2);
    }

    @NotNull
    public List<TagBean> s(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "tagIdList");
        return p(r2);
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void su(int r13, @NotNull final Function1<? super List<TagBean>, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "callback");
        com.yy.hiyo.proto.r r0 = com.yy.hiyo.proto.r.o();
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance()");
        com.yy.hiyo.mvp.base.k r3 = com.yy.hiyo.mvp.base.u.b(r0, null, 1, null);
        GetHotTagsReq r4 = new GetHotTagsReq.Builder().tagSize(Integer.valueOf(r13)).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().tagSize(size).build()");
        com.yy.hiyo.mvp.base.k.a.a(r3, r4, null, null, "fetchHotTag", new TopicService$fetchHotTag$1(this, r14), new TopicService$fetchHotTag$2(r14), 6, null);
    }

    public void t(@NotNull String r2, @Nullable com.yy.hiyo.bbs.base.callback.i r3) {
        Intrinsics.checkNotNullParameter(r2, "topicId");
        if (r2.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        if (r3 == null) goto L17;
        r3.onError();
        return;
    L17:
        return;
    L10:
        a1 r1 = this.a.get(r2);
        if (r1 == null) goto L15;
        if (r3 == null) goto L18;
        r3.a(r1);
        return;
    L18:
        return;
    L15:
        ArrayList r4 = new ArrayList();
        r4.add(r2);
        u(r4, new k(r3));
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void tD(@NotNull String r2, @Nullable com.yy.hiyo.bbs.base.callback.g r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        if (r2.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        if (r3 == null) goto L17;
        r3.onError();
        return;
    L17:
        return;
    L10:
        TagBean r1 = this.b.get(r2);
        if (r1 == null) goto L15;
        if (r3 == null) goto L18;
        r3.a(r1);
        return;
    L18:
        return;
    L15:
        ArrayList r4 = new ArrayList();
        r4.add(r2);
        q(r4, new h(r3));
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.base.service.j
    public void vF(@NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, @NotNull com.yy.hiyo.bbs.base.callback.a r15) {
        Intrinsics.checkNotNullParameter(r11, "tagId");
        Intrinsics.checkNotNullParameter(r12, "name");
        Intrinsics.checkNotNullParameter(r13, "introduction");
        Intrinsics.checkNotNullParameter(r14, "cover");
        Intrinsics.checkNotNullParameter(r15, "callback");
        SetUgcTagReq r0 = new SetUgcTagReq.Builder().tid(r11).name(r12).text(r13).image(r14).build();
        com.yy.hiyo.proto.r.o().M(r0, new e(r15, this, r11, r12, r13, r14));
    }
}
