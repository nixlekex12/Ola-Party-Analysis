package com.yy.hiyo.channel.module.recommend.v4;

import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.BBSTag;
import net.ihago.room.api.rrec.GetChannelsByCategoryReq;
import net.ihago.room.api.rrec.GetChannelsByCategoryRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CategoryChannelListVM {

    @NotNull
    public static final a k = null;
    private int a;
    private final long b;
    private int c;
    private boolean d;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> e;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> f;

    @NotNull
    private final androidx.lifecycle.t<Boolean> g;

    @NotNull
    private final androidx.lifecycle.t<Boolean> h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ CategoryChannelListVM a;

        b(CategoryChannelListVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
            this.a.h().q(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r1) {
            com.yy.hiyo.bbs.base.callback.h.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetChannelsByCategoryRes> {
        final /* synthetic */ int d;
        final /* synthetic */ boolean f;
        final /* synthetic */ CategoryChannelListVM g;

        c(int r1, boolean r2, CategoryChannelListVM r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.l("CategoryChannelListVM", "requestCategoryChannels retryWhenError, code: " + r4 + " reason: " + r3 + " moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L5;
            LiveData r5 = this.g.g();
            Object r6 = Boolean.TRUE;
        L6:
            r5.n(r6);
            return false;
        L5:
            r5 = this.g.i();
            r6 = kotlin.collections.r.m();
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("CategoryChannelListVM", "requestCategoryChannels retryWhenTimeout, moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L5;
            LiveData r5 = this.g.g();
            Object r1 = Boolean.TRUE;
        L6:
            r5.n(r1);
            return false;
        L5:
            r5 = this.g.i();
            r1 = kotlin.collections.r.m();
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelsByCategoryRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetChannelsByCategoryRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L24;
            CategoryChannelListVM r8 = this.g;
            boolean r10 = this.f;
            int r11 = CategoryChannelListVM.a(r8);
            Integer r0 = r6.offset;
            Intrinsics.checkNotNullExpressionValue(r0, "this.offset");
            CategoryChannelListVM.c(r8, r11 + r0.intValue());
            Boolean r12 = r6.has_more;
            Intrinsics.checkNotNullExpressionValue(r12, "has_more");
            CategoryChannelListVM.b(r8, r12.booleanValue());
            ArrayList r13 = new ArrayList();
            ArrayList r1 = new ArrayList();
            List<RoomTabItem> r14 = r6.channels;
            Intrinsics.checkNotNullExpressionValue(r14, "channels");
            Iterator<T> r15 = r14.iterator();
        L5:
            boolean r3 = true;
            if (r15.hasNext() == false) goto L18;
            RoomTabItem r2 = (RoomTabItem) r15.next();
            List<BBSTag> r4 = r2.bbs_tag;
            if (r4 != null) goto L10;
        L13:
            if (r3 == true) goto L17;
            if (r1.contains(r2.bbs_tag.get(0).tid) == true) goto L17;
            String r5 = r2.bbs_tag.get(0).tid;
            Intrinsics.checkNotNullExpressionValue(r5, "it.bbs_tag[0].tid");
            r1.add(r5);
        L17:
            com.yy.hiyo.channel.base.utils.b r16 = com.yy.hiyo.channel.base.utils.b.a;
            Intrinsics.checkNotNullExpressionValue(r2, "it");
            r13.add(r16.c(r2));
            goto L5
        L10:
            if (r4.isEmpty() == true) goto L13;
            r3 = false;
            goto L13
        L18:
            if (r10 == false) goto L20;
            androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> r17 = r8.i();
        L21:
            r17.q(r13);
            if ((!r1.isEmpty()) == false) goto L34;
            r8.e(r1);
            return;
        L34:
            return;
        L20:
            r17 = r8.f();
            goto L21
        L24:
            com.yy.base.logger.m.l("CategoryChannelListVM", "requestCategoryChannels failed, code: " + r7 + " msg: " + r9 + " moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L27;
            LiveData r18 = this.g.g();
            Object r19 = Boolean.TRUE;
        L28:
            r18.q(r19);
            return;
        L27:
            r18 = this.g.i();
            r19 = kotlin.collections.r.m();
            goto L28
        }
    }

    static {
        k = new a(null);
    }

    public CategoryChannelListVM() {
        this.b = 20;
        this.c = -1;
        this.d = true;
        this.e = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.i = kotlin.k.b(CategoryChannelListVM$locationInfo$2.INSTANCE);
        this.j = kotlin.k.a(LazyThreadSafetyMode.NONE, CategoryChannelListVM$tagInfoService$2.INSTANCE);
    }

    public static final /* synthetic */ int a(CategoryChannelListVM r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(CategoryChannelListVM r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void c(CategoryChannelListVM r0, int r1) {
        r0.a = r1;
    }

    private final com.yy.hiyo.bbs.base.service.j j() {
        return (com.yy.hiyo.bbs.base.service.j) this.j.getValue();
    }

    private final void l(int r3, int r4, boolean r5) {
        GetChannelsByCategoryReq r6 = new GetChannelsByCategoryReq.Builder().cat_id(Integer.valueOf(r3)).offset(Integer.valueOf(r4)).build();
        com.yy.hiyo.proto.r.o().M(r6, new c(r3, r5, this));
    }

    public final void d(int r2) {
        this.a = 0;
        this.c = r2;
        l(r2, 0, false);
    }

    public final void e(@NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "tagIds");
        com.yy.hiyo.bbs.base.service.j r0 = j();
        if (r0 == null) goto L6;
        r0.QK(r3, new b(this));
        return;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> f() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> g() {
        return this.g;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> h() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> i() {
        return this.f;
    }

    public final void k() {
        if (this.d == false) goto L5;
        l(this.c, this.a, true);
        return;
    L5:
        this.f.q(kotlin.collections.r.m());
    }
}
