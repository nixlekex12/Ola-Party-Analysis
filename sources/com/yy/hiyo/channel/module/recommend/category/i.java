package com.yy.hiyo.channel.module.recommend.category;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.module.recommend.v2.data.DataBeanFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetChannelsByCategoryReq;
import net.ihago.room.api.rrec.GetChannelsByCategoryRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private int a;
    private final int b;
    private int c;
    private boolean d;

    @NotNull
    private final t<List<com.yy.appbase.recommend.bean.c>> e;

    @NotNull
    private final t<List<com.yy.appbase.recommend.bean.c>> f;

    @NotNull
    private final t<Boolean> g;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.d<GetChannelsByCategoryRes> {
        final /* synthetic */ int d;
        final /* synthetic */ boolean f;
        final /* synthetic */ i g;

        a(int r1, boolean r2, i r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.l("ChannelCategoryModel", "requestCategoryChannels retryWhenError, code: " + r4 + " reason: " + r3 + " moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L5;
            LiveData r5 = this.g.f();
            Object r6 = Boolean.TRUE;
        L6:
            r5.n(r6);
            return false;
        L5:
            r5 = this.g.g();
            r6 = r.m();
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("ChannelCategoryModel", "requestCategoryChannels retryWhenTimeout, moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L5;
            LiveData r5 = this.g.f();
            Object r1 = Boolean.TRUE;
        L6:
            r5.n(r1);
            return false;
        L5:
            r5 = this.g.g();
            r1 = r.m();
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelsByCategoryRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetChannelsByCategoryRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            int r1 = 0;
            if (com.yy.hiyo.proto.r.u(r7) == false) goto L15;
            i r8 = this.g;
            boolean r10 = this.f;
            int r11 = i.a(r8);
            Integer r0 = r6.offset;
            Intrinsics.checkNotNullExpressionValue(r0, "this.offset");
            i.c(r8, r11 + r0.intValue());
            Boolean r12 = r6.has_more;
            Intrinsics.checkNotNullExpressionValue(r12, "has_more");
            i.b(r8, r12.booleanValue());
            ArrayList r13 = new ArrayList();
            new ArrayList();
            List<RoomTabItem> r14 = r6.channels;
            Intrinsics.checkNotNullExpressionValue(r14, "channels");
            Iterator<T> r15 = r14.iterator();
        L6:
            if (r15.hasNext() == false) goto L11;
            Object r2 = r15.next();
            int r3 = r1 + 1;
            if (r1 >= 0) goto L10;
            r.v();
        L10:
            RoomTabItem r4 = (RoomTabItem) r2;
            DataBeanFactory r5 = DataBeanFactory.a;
            Intrinsics.checkNotNullExpressionValue(r4, "roomTabItem");
            com.yy.appbase.recommend.bean.c r16 = r5.d(r4);
            r16.setColor(com.yy.appbase.recommend.data.a.a.d(r1));
            r13.add(r16);
            r1 = r3;
            goto L6
        L11:
            if (r10 == false) goto L13;
            t<List<com.yy.appbase.recommend.bean.c>> r17 = r8.g();
        L14:
            r17.q(r13);
            return;
        L13:
            r17 = r8.e();
            goto L14
        L15:
            m.l("ChannelCategoryModel", "requestCategoryChannels failed, code: " + r7 + " msg: " + r9 + " moduleId: " + this.d, new Object[0]);
            if (this.f == true) goto L18;
            LiveData r18 = this.g.f();
            Object r19 = Boolean.TRUE;
        L19:
            r18.q(r19);
            return;
        L18:
            r18 = this.g.g();
            r19 = r.m();
            goto L19
        }
    }

    public i() {
        this.b = 20;
        this.c = -1;
        this.d = true;
        this.e = new t();
        this.f = new t();
        this.g = new t();
    }

    public static final /* synthetic */ int a(i r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(i r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void c(i r0, int r1) {
        r0.a = r1;
    }

    private final void i(int r3, int r4, boolean r5) {
        GetChannelsByCategoryReq r6 = new GetChannelsByCategoryReq.Builder().cat_id(Integer.valueOf(r3)).offset(Integer.valueOf(r4)).ret_num(Integer.valueOf(this.b)).build();
        com.yy.hiyo.proto.r.o().M(r6, new a(r3, r5, this));
    }

    public final void d(int r2) {
        this.a = 0;
        this.c = r2;
        i(r2, 0, false);
    }

    @NotNull
    public final t<List<com.yy.appbase.recommend.bean.c>> e() {
        return this.e;
    }

    @NotNull
    public final t<Boolean> f() {
        return this.g;
    }

    @NotNull
    public final t<List<com.yy.appbase.recommend.bean.c>> g() {
        return this.f;
    }

    public final void h() {
        if (this.d == false) goto L5;
        i(this.c, this.a, true);
        return;
    L5:
        this.f.q(r.m());
    }
}
