package com.yy.hiyo.search;

import android.util.Pair;
import androidx.annotation.MainThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.search.base.NSearchRecommendType;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.elastic.SearchUser;
import net.ihago.base.srv.elastic.SearchUsersReq;
import net.ihago.base.srv.elastic.SearchUsersRes;
import net.ihago.bbs.srv.mgr.ETagScene;
import net.ihago.bbs.srv.mgr.SearchTagReq;
import net.ihago.bbs.srv.mgr.SearchTagRes;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.channel.srv.csearch.EFilterType;
import net.ihago.channel.srv.csearch.SearchChannelReq;
import net.ihago.channel.srv.csearch.SearchChannelRes;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.SearchGameTabType;
import net.ihago.rec.srv.home.SearchGamesReq;
import net.ihago.rec.srv.home.SearchGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchService implements com.yy.hiyo.search.base.b, t {

    @NotNull
    public static final a b = null;

    @NotNull
    private final kotlin.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NSearchType.values().length];
            r0[NSearchType.USER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[NSearchType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[NSearchType.JIAYUAN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[NSearchType.TOPIC.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[NSearchType.ROOM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<SearchGamesRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchGamesRes> d;
        final /* synthetic */ NSearchService f;

        c(com.yy.hiyo.proto.callback.k<SearchGamesRes> r1, NSearchService r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchGamesRes r1) {
            o(r0, r1);
        }

        private static final void o(NSearchService r1, SearchGamesRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$data");
            NSearchService.c(r1).getNRoomTypeResultList().d(r2.HEStatic);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchGamesRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchGamesRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            if (r.u(r5) == false) goto L7;
            final NSearchService r1 = this.f;
            com.yy.base.thread.c.b(1, new com.yy.hiyo.search.e(r1, r4));
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r4, r5, r7);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r6 = this.d;
            if (r6 == null) goto L13;
            r6.u(r7, (int) r5);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<SearchGamesRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchGamesRes> d;
        final /* synthetic */ NSearchService f;
        final /* synthetic */ Page g;
        final /* synthetic */ String h;

        d(com.yy.hiyo.proto.callback.k<SearchGamesRes> r1, NSearchService r2, Page r3, String r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchGamesRes r1, Page r2, String r3) {
            o(r0, r1, r2, r3);
        }

        private static final void o(NSearchService r17, SearchGamesRes r18, Page r19, String r20) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r18, "$data");
            Intrinsics.checkNotNullParameter(r19, "$page");
            Intrinsics.checkNotNullParameter(r20, "$content");
            KvoPageList<HomeEntranceStatic> r5 = NSearchService.c(r17).getNGameResultList();
            List<HomeEntranceStatic> r6 = r18.HEStatic;
            Long r4 = r18.page.snap;
            Intrinsics.checkNotNullExpressionValue(r4, "data.page.snap");
            long r7 = r4.longValue();
            Long r8 = r18.page.limit;
            Intrinsics.checkNotNullExpressionValue(r8, "data.page.limit");
            long r9 = r8.longValue();
            Long r10 = r18.page.total;
            Intrinsics.checkNotNullExpressionValue(r10, "data.page.total");
            long r11 = r10.longValue();
            Long r2 = r19.offset;
            Intrinsics.checkNotNullExpressionValue(r2, "page.offset");
            long r13 = r2.longValue();
            Long r1 = r18.page.offset;
            Intrinsics.checkNotNullExpressionValue(r1, "data.page.offset");
            r5.combineList(r6, r7, r9, r11, r13, r1.longValue());
            NSearchService.d(r17, r20);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchGamesRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchGamesRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            if (r.u(r7) == false) goto L7;
            final NSearchService r1 = this.f;
            final Page r2 = this.g;
            final String r3 = this.h;
            com.yy.base.thread.c.b(1, new com.yy.hiyo.search.f(r1, r6, r2, r3));
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r6, r7, r9);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r8 = this.d;
            if (r8 == null) goto L13;
            r8.u(r9, (int) r7);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<SearchChannelRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchChannelRes> d;
        final /* synthetic */ NSearchService f;
        final /* synthetic */ Page g;
        final /* synthetic */ String h;

        e(com.yy.hiyo.proto.callback.k<SearchChannelRes> r1, NSearchService r2, Page r3, String r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchChannelRes r1, Page r2, String r3) {
            o(r0, r1, r2, r3);
        }

        private static final void o(NSearchService r17, SearchChannelRes r18, Page r19, String r20) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r18, "$data");
            Intrinsics.checkNotNullParameter(r19, "$page");
            Intrinsics.checkNotNullParameter(r20, "$content");
            KvoPageList<ChannelResult> r5 = NSearchService.c(r17).getNJiayuanResultList();
            List<ChannelResult> r6 = r18.channels;
            Long r4 = r18.page.snap;
            Intrinsics.checkNotNullExpressionValue(r4, "data.page.snap");
            long r7 = r4.longValue();
            Long r8 = r18.page.limit;
            Intrinsics.checkNotNullExpressionValue(r8, "data.page.limit");
            long r9 = r8.longValue();
            Long r10 = r18.page.total;
            Intrinsics.checkNotNullExpressionValue(r10, "data.page.total");
            long r11 = r10.longValue();
            Long r2 = r19.offset;
            Intrinsics.checkNotNullExpressionValue(r2, "page.offset");
            long r13 = r2.longValue();
            Long r1 = r18.page.offset;
            Intrinsics.checkNotNullExpressionValue(r1, "data.page.offset");
            r5.combineList(r6, r7, r9, r11, r13, r1.longValue());
            NSearchService.d(r17, r20);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchChannelRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchChannelRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            if (r.u(r7) == false) goto L7;
            final NSearchService r1 = this.f;
            final Page r2 = this.g;
            final String r3 = this.h;
            com.yy.base.thread.c.b(1, new com.yy.hiyo.search.g(r1, r6, r2, r3));
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r6, r7, r9);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r8 = this.d;
            if (r8 == null) goto L13;
            r8.u(r9, (int) r7);
            return;
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.d<SearchChannelRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchChannelRes> d;
        final /* synthetic */ NSearchService f;
        final /* synthetic */ Page g;
        final /* synthetic */ String h;

        f(com.yy.hiyo.proto.callback.k<SearchChannelRes> r1, NSearchService r2, Page r3, String r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchChannelRes r1, Page r2, String r3) {
            o(r0, r1, r2, r3);
        }

        private static final void o(NSearchService r17, SearchChannelRes r18, Page r19, String r20) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r18, "$data");
            Intrinsics.checkNotNullParameter(r19, "$page");
            Intrinsics.checkNotNullParameter(r20, "$content");
            KvoPageList<ChannelResult> r5 = NSearchService.c(r17).getNRoomResultList();
            List<ChannelResult> r6 = r18.channels;
            Long r4 = r18.page.snap;
            Intrinsics.checkNotNullExpressionValue(r4, "data.page.snap");
            long r7 = r4.longValue();
            Long r8 = r18.page.limit;
            Intrinsics.checkNotNullExpressionValue(r8, "data.page.limit");
            long r9 = r8.longValue();
            Long r10 = r18.page.total;
            Intrinsics.checkNotNullExpressionValue(r10, "data.page.total");
            long r11 = r10.longValue();
            Long r2 = r19.offset;
            Intrinsics.checkNotNullExpressionValue(r2, "page.offset");
            long r13 = r2.longValue();
            Long r1 = r18.page.offset;
            Intrinsics.checkNotNullExpressionValue(r1, "data.page.offset");
            r5.combineList(r6, r7, r9, r11, r13, r1.longValue());
            NSearchService.d(r17, r20);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchChannelRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchChannelRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            if (r.u(r7) == false) goto L7;
            final NSearchService r1 = this.f;
            final Page r2 = this.g;
            final String r3 = this.h;
            com.yy.base.thread.c.b(1, new com.yy.hiyo.search.h(r1, r6, r2, r3));
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r6, r7, r9);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchChannelRes> r8 = this.d;
            if (r8 == null) goto L13;
            r8.u(r9, (int) r7);
            return;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.d<SearchGamesRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchGamesRes> d;
        final /* synthetic */ NSearchService f;
        final /* synthetic */ String g;

        g(com.yy.hiyo.proto.callback.k<SearchGamesRes> r1, NSearchService r2, String r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchGamesRes r1, String r2) {
            o(r0, r1, r2);
        }

        private static final void o(NSearchService r1, SearchGamesRes r2, String r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$data");
            Intrinsics.checkNotNullParameter(r3, "$content");
            NSearchService.c(r1).getNRoomTypeResultList().d(r2.HEStatic);
            NSearchService.d(r1, r3);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchGamesRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchGamesRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            if (r.u(r6) == false) goto L7;
            final NSearchService r1 = this.f;
            final String r2 = this.g;
            com.yy.base.thread.c.b(1, new com.yy.hiyo.search.i(r1, r5, r2));
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r5, r6, r8);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchGamesRes> r7 = this.d;
            if (r7 == null) goto L13;
            r7.u(r8, (int) r6);
            return;
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.d<SearchTagRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchTagRes> d;
        final /* synthetic */ NSearchService f;

        h(com.yy.hiyo.proto.callback.k<SearchTagRes> r1, NSearchService r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(NSearchService r0, SearchTagRes r1) {
            o(r0, r1);
        }

        private static final void o(NSearchService r1, SearchTagRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$message");
            NSearchService.c(r1).getNTopicResultList().d(r2.list);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchTagRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchTagRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchTagRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final SearchTagRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (r.u(r5) == false) goto L7;
            final NSearchService r1 = this.f;
            com.yy.base.thread.c.b(1, new j(r1, r4));
            com.yy.hiyo.proto.callback.k<SearchTagRes> r0 = this.d;
            if (r0 == null) goto L11;
            r0.w(r4, r5, r7);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.proto.callback.k<SearchTagRes> r6 = this.d;
            if (r6 == null) goto L13;
            r6.u(r7, (int) r5);
            return;
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.d<SearchUsersRes> {
        final /* synthetic */ com.yy.hiyo.proto.callback.k<SearchUsersRes> d;
        final /* synthetic */ NSearchService f;
        final /* synthetic */ Page g;
        final /* synthetic */ String h;

        i(com.yy.hiyo.proto.callback.k<SearchUsersRes> r1, NSearchService r2, Page r3, String r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        public static /* synthetic */ void m(SearchUsersRes r0) {
            q(r0);
        }

        public static /* synthetic */ void n(SearchUsersRes r0, NSearchService r1, Page r2, String r3) {
            p(r0, r1, r2, r3);
        }

        private static final void p(SearchUsersRes r18, NSearchService r19, Page r20, String r21) {
            Intrinsics.checkNotNullParameter(r18, "$message");
            Intrinsics.checkNotNullParameter(r19, "this$0");
            Intrinsics.checkNotNullParameter(r20, "$page");
            Intrinsics.checkNotNullParameter(r21, "$content");
            Long r4 = r18.page.total;
            if (r4 != null) goto L6;
        L11:
            Long r5 = r18.page.total;
        L12:
            KvoPageList<SearchUser> r6 = NSearchService.c(r19).getNUserResultList();
            List<SearchUser> r7 = r18.list;
            Long r8 = r18.page.snap;
            Intrinsics.checkNotNullExpressionValue(r8, "message.page.snap");
            long r9 = r8.longValue();
            Long r10 = r18.page.limit;
            Intrinsics.checkNotNullExpressionValue(r10, "message.page.limit");
            long r11 = r10.longValue();
            Intrinsics.checkNotNullExpressionValue(r5, "total");
            long r12 = r5.longValue();
            Long r2 = r20.offset;
            Intrinsics.checkNotNullExpressionValue(r2, "page.offset");
            long r14 = r2.longValue();
            Long r0 = r18.page.offset;
            Intrinsics.checkNotNullExpressionValue(r0, "message.page.offset");
            r6.combineList(r7, r9, r11, r12, r14, r0.longValue());
            NSearchService.d(r19, r21);
            return;
        L6:
            if (r4.longValue() != (-1)) goto L11;
            if (r18.list.isEmpty() == false) goto L10;
            r5 = r18.page.offset;
            goto L12
        L10:
            r5 = 2147483647L;
            goto L12
        }

        private static final void q(SearchUsersRes r8) {
            Intrinsics.checkNotNullParameter(r8, "$message");
            List<SearchUser> r9 = r8.list;
            Intrinsics.checkNotNullExpressionValue(r9, "message.list");
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r9, 10));
            Iterator<T> r10 = r9.iterator();
        L4:
            if (r10.hasNext() == false) goto L6;
            r0.add(((SearchUser) r10.next()).uinfo.uid);
            goto L4
        L6:
            ArrayList r3 = new ArrayList();
            Iterator r11 = r0.iterator();
        L8:
            if (r11.hasNext() == false) goto L19;
            Object r1 = r11.next();
            Long r2 = (Long) r1;
            long r4 = com.yy.appbase.account.b.n();
            if (r2 != null) goto L13;
        L14:
            boolean r5 = true;
        L16:
            if (r5 == false) goto L8;
            r3.add(r1);
            goto L8
        L13:
            if (r2.longValue() != r4) goto L14;
            r5 = false;
            goto L16
        L19:
            if (com.yy.base.utils.r.f(r3) == true) goto L28;
            com.hgrouter.service.b r12 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Intrinsics.checkNotNullExpressionValue(r12, "getService(IRelationService::class.java)");
            com.yy.hiyo.relation.base.a.C2277a.e((com.yy.hiyo.relation.base.a) r12, r3, null, null, 6, null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            com.yy.hiyo.proto.callback.k<SearchUsersRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(r2, r3);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.proto.callback.k<SearchUsersRes> r4 = this.d;
            if (r4 == null) goto L7;
            r4.u(x0.k(R.string.title_net_work_error_tips), 99);
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchUsersRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull final SearchUsersRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            if (r.u(r7) == false) goto L8;
            final NSearchService r1 = this.f;
            final Page r2 = this.g;
            final String r3 = this.h;
            com.yy.base.thread.c.b(1, new k(r6, r1, r2, r3));
            com.yy.hiyo.proto.callback.k<SearchUsersRes> r0 = this.d;
            if (r0 == null) goto L7;
            r0.w(r6, r7, r9);
        L7:
            u.q(new l(r6));
            return;
        L8:
            com.yy.hiyo.proto.callback.k<SearchUsersRes> r8 = this.d;
            if (r8 == null) goto L13;
            r8.u(r9, (int) r7);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public NSearchService() {
        z.i().p(com.yy.appbase.notify.a.S0, this);
        this.a = kotlin.k.b(NSearchService$mData$2.INSTANCE);
    }

    public static /* synthetic */ void b(NSearchService r0) {
        q(r0);
    }

    public static final /* synthetic */ NSearchModuleData c(NSearchService r0) {
        return r0.e();
    }

    public static final /* synthetic */ void d(NSearchService r0, String r1) {
        r0.p(r1);
    }

    private final NSearchModuleData e() {
        return (NSearchModuleData) this.a.getValue();
    }

    private final void f(String r4, Page r5, com.yy.hiyo.proto.callback.k<SearchGamesRes> r6) {
        SearchGamesReq r0 = new SearchGamesReq.Builder().page(r5).searchGameType(Integer.valueOf(SearchGameTabType.SEARCH_GAME_GAME.getValue())).keyWords(r4).build();
        r.o().H(r0, new d(r6, this, r5, r4));
    }

    private final void h(String r4, Page r5, com.yy.hiyo.proto.callback.k<SearchChannelRes> r6) {
        SearchChannelReq r0 = new SearchChannelReq.Builder().keyword(kotlin.text.h.f1(r4).toString()).page(r5).filter_type(Integer.valueOf(EFilterType.FT_BASE.getValue())).build();
        r.o().M(r0, new e(r6, this, r5, r4));
    }

    private final void i(String r4, Page r5, com.yy.hiyo.proto.callback.k<SearchChannelRes> r6) {
        SearchChannelReq r0 = new SearchChannelReq.Builder().keyword(kotlin.text.h.f1(r4).toString()).page(r5).filter_type(Integer.valueOf(EFilterType.FT_CHAT.getValue())).build();
        r.o().M(r0, new f(r6, this, r5, r4));
    }

    private final void l(String r3, com.yy.hiyo.proto.callback.k<SearchTagRes> r4) {
        SearchTagReq r5 = new SearchTagReq.Builder().scene(Integer.valueOf(ETagScene.E_SCENE_COMMON_SEARCH.getValue())).name(r3).build();
        r.o().M(r5, new h(r4, this));
    }

    private final void n(String r4, Page r5, com.yy.hiyo.proto.callback.k<SearchUsersRes> r6) {
        SearchUsersReq r0 = new SearchUsersReq.Builder().keyword(kotlin.text.h.f1(r4).toString()).page(r5).build();
        r.o().M(r0, new i(r6, this, r5, r4));
    }

    private final void p(String r7) {
        Iterator<SearchUser> r0 = e().getNUserResultList().datas.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        SearchUser r1 = r0.next();
        if (Intrinsics.c(r7, String.valueOf(r1.uinfo.vid)) == false) goto L4;
        TreeMap<NSearchRecommendType, Object> r2 = e().getNRecommendMap();
        NSearchRecommendType r4 = NSearchRecommendType.USER;
        Intrinsics.checkNotNullExpressionValue(r1, "result");
        r2.put(r4, r1);
        boolean r3 = true;
    L9:
        if (r3 == true) goto L11;
        e().getNRecommendMap().remove(NSearchRecommendType.USER);
    L11:
        Iterator<ChannelResult> r5 = e().getNRoomResultList().datas.iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        if (Intrinsics.c(r7, r5.next().vcid) == false) goto L13;
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM);
        boolean r6 = true;
    L18:
        if (r6 == true) goto L20;
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM);
    L20:
        Iterator<ChannelResult> r8 = e().getNJiayuanResultList().datas.iterator();
    L22:
        if (r8.hasNext() == false) goto L26;
        ChannelResult r9 = r8.next();
        if (Intrinsics.c(r7, r9.vcid) == false) goto L22;
        e().getNRecommendMap().put(NSearchRecommendType.JIAYUAN, new Pair(r9.top_cid, r9));
        boolean r10 = true;
    L27:
        if (r10 == true) goto L30;
        e().getNRecommendMap().remove(NSearchRecommendType.JIAYUAN);
    L30:
        if (e().getNRecommendMap().containsKey(NSearchRecommendType.JIAYUAN) == false) goto L32;
    L52:
        e().getNRecommendMap().remove(NSearchRecommendType.JIAYUAN_FIRST);
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM_FIRST);
    L53:
        e().getNRecommendMap().remove(NSearchRecommendType.GAME_FIRST);
    L54:
        com.yy.base.thread.c.f(1, new com.yy.hiyo.search.d(this), 600);
        return;
    L32:
        if (e().getNRecommendMap().containsKey(NSearchRecommendType.ROOM) == true) goto L52;
        if (e().getNRecommendMap().containsKey(NSearchRecommendType.USER) == true) goto L52;
        if (e().getNJiayuanResultList().datas.isEmpty() == false) goto L39;
        e().getNRecommendMap().remove(NSearchRecommendType.JIAYUAN_FIRST);
    L41:
        if (e().getNRoomTypeResultList().isEmpty() == true) goto L43;
        TreeMap<NSearchRecommendType, Object> r11 = e().getNRecommendMap();
        NSearchRecommendType r12 = NSearchRecommendType.ROOM_FIRST;
        Object r13 = new Pair(e().getNRoomTypeResultList().get(0).GID, e().getNRoomTypeResultList().get(0));
    L47:
        r11.put(r12, r13);
    L49:
        if (e().getNGameResultList().datas.isEmpty() == true) goto L53;
        TreeMap<NSearchRecommendType, Object> r14 = e().getNRecommendMap();
        NSearchRecommendType r15 = NSearchRecommendType.GAME_FIRST;
        HomeEntranceStatic r16 = e().getNGameResultList().datas.get(0);
        Intrinsics.checkNotNullExpressionValue(r16, "mData.nGameResultList.datas[0]");
        r14.put(r15, r16);
        goto L54
    L43:
        if (e().getNRoomResultList().datas.isEmpty() == false) goto L45;
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM_FIRST);
        goto L49
    L45:
        r11 = e().getNRecommendMap();
        r12 = NSearchRecommendType.ROOM_FIRST;
        r13 = e().getNRoomResultList().datas.get(0);
        Intrinsics.checkNotNullExpressionValue(r13, "mData.nRoomResultList.datas[0]");
        goto L47
    L39:
        e().getNRecommendMap().put(NSearchRecommendType.JIAYUAN_FIRST, new Pair(e().getNJiayuanResultList().datas.get(0).top_cid, e().getNJiayuanResultList().datas.get(0)));
        goto L41
    L26:
        r10 = false;
        goto L27
    L17:
        r6 = false;
        goto L18
    L8:
        r3 = false;
        goto L9
    }

    private static final void q(NSearchService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e().notifyKvoEvent("nRecommendMap");
    }

    @Override // com.yy.hiyo.search.base.b
    public void De(@NotNull String r5, @Nullable com.yy.hiyo.proto.callback.k<SearchGamesRes> r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        e().getNRoomTypeResultList().clear();
        SearchGamesReq r0 = new SearchGamesReq.Builder().page(new Page.Builder().limit(50L).snap(0L).offset(0L).build()).searchGameType(Integer.valueOf(SearchGameTabType.SEARCH_GAME_PARTY.getValue())).keyWords(r5).build();
        r.o().H(r0, new g(r6, this, r5));
    }

    @Override // com.yy.hiyo.search.base.b
    public void P5(@NotNull NSearchType r7, @Nullable com.yy.hiyo.proto.callback.k<?> r8) {
        Intrinsics.checkNotNullParameter(r7, "searchType");
        int r9 = b.a[r7.ordinal()];
        if (r9 != 1) goto L5;
        String r10 = e().getCurSearchContent();
        Page r0 = new Page.Builder().offset(Long.valueOf(e().getNUserResultList().offset)).snap(Long.valueOf(e().getNUserResultList().snapshot)).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(mData.n…EARCH_PAGE_LIMIT).build()");
        n(r10, r0, r8);
        return;
    L5:
        if (r9 != 2) goto L7;
        String r11 = e().getCurSearchContent();
        Page r1 = new Page.Builder().offset(Long.valueOf(e().getNGameResultList().offset)).snap(Long.valueOf(e().getNUserResultList().snapshot)).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().offset(mData.n…EARCH_PAGE_LIMIT).build()");
        f(r11, r1, r8);
        return;
    L7:
        if (r9 != 3) goto L9;
        String r12 = e().getCurSearchContent();
        Page r2 = new Page.Builder().offset(Long.valueOf(e().getNJiayuanResultList().offset)).snap(Long.valueOf(e().getNUserResultList().snapshot)).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().offset(mData.n…EARCH_PAGE_LIMIT).build()");
        h(r12, r2, r8);
        return;
    L9:
        if (r9 != 5) goto L19;
        String r13 = e().getCurSearchContent();
        Page r3 = new Page.Builder().offset(Long.valueOf(e().getNRoomResultList().offset)).snap(Long.valueOf(e().getNUserResultList().snapshot)).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().offset(mData.n…EARCH_PAGE_LIMIT).build()");
        i(r13, r3, r8);
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    public void QE(@Nullable com.yy.hiyo.proto.callback.k<SearchGamesRes> r5) {
        SearchGamesReq r0 = new SearchGamesReq.Builder().page(new Page.Builder().limit(50L).snap(0L).offset(0L).build()).searchGameType(Integer.valueOf(SearchGameTabType.SEARCH_GAME_PARTY.getValue())).keyWords(e().getCurSearchContent()).build();
        r.o().H(r0, new c(r5, this));
    }

    @Override // com.yy.hiyo.search.base.b
    @NotNull
    public NSearchModuleData a() {
        return e();
    }

    @Override // com.yy.hiyo.search.base.b
    public void jC(@NotNull NSearchType r8, @NotNull String r9, @Nullable com.yy.hiyo.proto.callback.k<?> r10) {
        Intrinsics.checkNotNullParameter(r8, "searchType");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CONTENT);
        if (kotlin.text.h.C(r9) == false) goto L5;
        com.yy.base.logger.m.l("NSearchService", "searching content is blank. type " + r8, new Object[0]);
    L5:
        String r11 = kotlin.text.h.f1(r9).toString();
        e().setValue("curSearchContent", r11);
        int r12 = b.a[r8.ordinal()];
        if (r12 != 1) goto L8;
        e().getNUserResultList().reset();
        e().getNRecommendMap().remove(NSearchRecommendType.USER);
        e().notifyKvoEvent("nRecommendMap");
        Page r13 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder().offset(0L).sna…EARCH_PAGE_LIMIT).build()");
        n(r11, r13, r10);
        return;
    L8:
        if (r12 != 2) goto L10;
        e().getNGameResultList().reset();
        e().getNRecommendMap().remove(NSearchRecommendType.GAME_FIRST);
        e().notifyKvoEvent("nRecommendMap");
        Page r14 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r14, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        f(r11, r14, r10);
        return;
    L10:
        if (r12 != 3) goto L12;
        e().getNJiayuanResultList().reset();
        e().getNRecommendMap().remove(NSearchRecommendType.JIAYUAN);
        e().getNRecommendMap().remove(NSearchRecommendType.JIAYUAN_FIRST);
        e().notifyKvoEvent("nRecommendMap");
        Page r15 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r15, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        h(r11, r15, r10);
        return;
    L12:
        if (r12 != 4) goto L14;
        e().getNTopicResultList().clear();
        l(r11, r10);
        return;
    L14:
        if (r12 != 5) goto L26;
        e().getNRoomResultList().reset();
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM);
        e().getNRecommendMap().remove(NSearchRecommendType.ROOM_FIRST);
        e().notifyKvoEvent("nRecommendMap");
        Page r16 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r16, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        i(r11, r16, r10);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r7) {
        if (r7 == null) goto L23;
        Object r8 = r7.b;
        if ((r8 instanceof Pair) == false) goto L24;
        Intrinsics.f(r8, "null cannot be cast to non-null type android.util.Pair<kotlin.String?, kotlin.Boolean?>");
        Pair r9 = (Pair) r8;
        String r0 = (String) r9.first;
        int r1 = -1;
        Iterator<ChannelResult> r2 = e().getNJiayuanResultList().datas.iterator();
        int r3 = 0;
    L7:
        if (r2.hasNext() == false) goto L12;
        int r4 = r3 + 1;
        if (Intrinsics.c(r2.next().top_cid, r0) == true) goto L10;
        r3 = r4;
        goto L7
    L10:
        r1 = r3;
    L12:
        if (r1 < 0) goto L25;
        ChannelResult r5 = e().getNJiayuanResultList().datas.get(r1);
        if (r5.joined.booleanValue() == true) goto L26;
        Boolean r10 = (Boolean) r9.second;
        Boolean r6 = Boolean.TRUE;
        if (Intrinsics.c(r10, r6) == false) goto L18;
        com.yy.base.event.kvo.list.a<ChannelResult> r11 = e().getNJiayuanResultList().datas;
        ChannelResult.Builder r12 = new ChannelResult.Builder().cid(r5.cid).top_cid(r5.top_cid).name(r5.name).top_name(r5.top_name).party_count(r5.party_count).role_count(r5.role_count).vcid(r5.vcid).avatar(r5.avatar).channel_avatar(r5.channel_avatar).joined(Boolean.FALSE).join_apply_status(r6);
    L19:
        r11.set(r1, r12.onlines(r5.onlines).first_type(r5.first_type).second_type(r5.second_type).plugin_type(r5.plugin_type).build());
        return;
    L18:
        r11 = e().getNJiayuanResultList().datas;
        r12 = new ChannelResult.Builder().cid(r5.cid).top_cid(r5.top_cid).name(r5.name).top_name(r5.top_name).party_count(r5.party_count).role_count(r5.role_count).vcid(r5.vcid).avatar(r5.avatar).channel_avatar(r5.channel_avatar).joined(r6).join_apply_status(Boolean.FALSE);
        goto L19
    L26:
        return;
    L25:
        return;
    L24:
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    @MainThread
    public void resetData() {
        NSearchModuleData r0 = e();
        r0.setValue("curSearchContent", "");
        r0.getNGameResultList().reset();
        r0.getNUserResultList().reset();
        r0.getNJiayuanResultList().reset();
        r0.getNRoomResultList().reset();
        r0.getNTopicResultList().clear();
        r0.getNRoomTypeResultList().clear();
    }

    @Override // com.yy.hiyo.search.base.b
    public void rg(@NotNull NSearchType r8, @Nullable com.yy.hiyo.proto.callback.k<?> r9) {
        Intrinsics.checkNotNullParameter(r8, "searchType");
        int r10 = b.a[r8.ordinal()];
        if (r10 != 1) goto L5;
        String r11 = e().getCurSearchContent();
        Page r0 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        n(r11, r0, r9);
        return;
    L5:
        if (r10 != 2) goto L7;
        String r12 = e().getCurSearchContent();
        Page r1 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        f(r12, r1, r9);
        return;
    L7:
        if (r10 != 3) goto L9;
        String r13 = e().getCurSearchContent();
        Page r2 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        h(r13, r2, r9);
        return;
    L9:
        if (r10 != 4) goto L11;
        l(e().getCurSearchContent(), r9);
        return;
    L11:
        if (r10 != 5) goto L23;
        String r14 = e().getCurSearchContent();
        Page r3 = new Page.Builder().offset(0L).snap(0L).limit(15L).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().offset(0L)\n   …EARCH_PAGE_LIMIT).build()");
        i(r14, r3, r9);
        return;
    }
}
