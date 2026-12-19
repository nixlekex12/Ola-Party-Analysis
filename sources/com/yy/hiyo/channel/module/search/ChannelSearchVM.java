package com.yy.hiyo.channel.module.search;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.csearch.ChannelResult;
import net.ihago.channel.srv.csearch.EFilterType;
import net.ihago.channel.srv.csearch.SearchChannelReq;
import net.ihago.channel.srv.csearch.SearchChannelRes;
import net.ihago.room.api.rrec.ECategory;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelSearchVM {

    @NotNull
    private final EFilterType a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @NotNull
    private Page d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @NotNull
    private final t<Boolean> g;

    @NotNull
    private final t<Boolean> h;

    @NotNull
    private final t<Boolean> i;

    @NotNull
    private final t<List<com.yy.hiyo.channel.module.search.data.a>> j;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.d<SearchChannelRes> {
        final /* synthetic */ String d;
        final /* synthetic */ ChannelSearchVM f;
        final /* synthetic */ boolean g;

        a(String r1, ChannelSearchVM r2, boolean r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.l(ChannelSearchVM.e(this.f), "requestChannelSearch retryWhenError, code: " + r5 + " reason: " + r4, new Object[0]);
            ChannelSearchVM.a(this.f).n(new ArrayList());
            if (this.g == true) goto L5;
            ChannelSearchVM.c(this.f).n(Boolean.TRUE);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l(ChannelSearchVM.e(this.f), "requestChannelSearch retryWhenTimeout", new Object[0]);
            ChannelSearchVM.a(this.f).n(new ArrayList());
            if (this.g == true) goto L5;
            ChannelSearchVM.c(this.f).n(Boolean.TRUE);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SearchChannelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SearchChannelRes r27, long r28, @Nullable String r30) {
            Intrinsics.checkNotNullParameter(r27, CrashHianalyticsData.MESSAGE);
            if (r.u(r28) == true) goto L5;
            ChannelSearchVM.a(this.f).n(new ArrayList());
            if (this.g == true) goto L40;
            ChannelSearchVM.c(this.f).n(Boolean.TRUE);
        L40:
            m.l(ChannelSearchVM.e(this.f), "requestChannelSearch failed, code: " + r28, new Object[0]);
            return;
        L5:
            if (Intrinsics.c(this.d, ChannelSearchVM.b(this.f)) == true) goto L7;
            return;
        L7:
            ChannelSearchVM r2 = this.f;
            boolean r4 = this.g;
            Page r5 = r27.page;
            Intrinsics.checkNotNullExpressionValue(r5, "message.page");
            ChannelSearchVM.f(r2, r5);
            ArrayList r6 = new ArrayList();
            List<ChannelResult> r1 = r27.channels;
            if (r1 == null) goto L31;
            Intrinsics.checkNotNullExpressionValue(r1, "channels");
            Iterator r3 = r1.iterator();
        L11:
            if (r3.hasNext() == false) goto L31;
            ChannelResult r7 = (ChannelResult) r3.next();
            String r8 = r7.cid;
            Intrinsics.checkNotNullExpressionValue(r8, "data.cid");
            String r9 = r7.vcid;
            Intrinsics.checkNotNullExpressionValue(r9, "data.vcid");
            String r10 = r7.avatar;
            Intrinsics.checkNotNullExpressionValue(r10, "data.avatar");
            String r11 = r7.name;
            Intrinsics.checkNotNullExpressionValue(r11, "data.name");
            Integer r12 = r7.onlines;
            Intrinsics.checkNotNullExpressionValue(r12, "data.onlines");
            int r13 = r12.intValue();
            Boolean r14 = r7.joined;
            Intrinsics.checkNotNullExpressionValue(r14, "data.joined");
            boolean r15 = r14.booleanValue();
            Long r16 = r7.dist;
            Intrinsics.checkNotNullExpressionValue(r16, "data.dist");
            if (r16.longValue() <= 0) goto L15;
            Integer r17 = Integer.valueOf(ECategory.ESameCity.getValue());
        L16:
            Integer r25 = r17;
            String r18 = r7.channel_avatar;
            Intrinsics.checkNotNullExpressionValue(r18, "data.channel_avatar");
            Iterator r29 = r3;
            long r0 = r7.top_onlines.intValue();
            Integer r19 = r7.version;
            Intrinsics.checkNotNullExpressionValue(r19, "data.version");
            int r110 = r19.intValue();
            Integer r20 = r7.role_limit;
            Intrinsics.checkNotNullExpressionValue(r20, "data.role_limit");
            int r21 = r20.intValue();
            Integer r22 = r7.role_count;
            Intrinsics.checkNotNullExpressionValue(r22, "data.role_count");
            com.yy.hiyo.channel.module.search.data.a r111 = new com.yy.hiyo.channel.module.search.data.a(r8, r9, r10, r11, r13, r15, r16, r25, r18, r0, r110, r21, r22.intValue(), null, Segment.SIZE, null);
            Integer r23 = r7.first_type;
            if (r23 != null) goto L20;
        L21:
            Integer r24 = r7.first_type;
            String r26 = "data.first_type";
        L22:
            Intrinsics.checkNotNullExpressionValue(r24, r26);
            int r31 = r24.intValue();
        L30:
            r111.h(((l) ServiceManagerProxy.getService(l.class)).Lg(r31));
            r6.add(r111);
            r3 = r29;
            goto L11
        L20:
            if (r23.intValue() != 0) goto L21;
            Integer r32 = r7.second_type;
            if (r32 != null) goto L27;
        L28:
            r24 = r7.second_type;
            r26 = "data.second_type";
            goto L22
        L27:
            if (r32.intValue() != 0) goto L28;
            r31 = 0;
            goto L30
        L15:
            r17 = null;
        L31:
            ChannelSearchVM.a(r2).q(r6);
            if (r4 == true) goto L45;
            if (r6.isEmpty() == false) goto L45;
            ChannelSearchVM.d(r2).q(Boolean.TRUE);
        }
    }

    public ChannelSearchVM(@NotNull EFilterType r3) {
        Intrinsics.checkNotNullParameter(r3, "filterType");
        this.a = r3;
        this.b = "ChannelSearchVM";
        this.c = k.b(ChannelSearchVM$locationInfo$2.INSTANCE);
        Page r4 = new Page.Builder().offset(-1L).limit(-1L).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().offset(-1).limit(-1).build()");
        this.d = r4;
        this.e = "";
        this.f = "";
        this.g = new t();
        this.h = new t();
        this.i = new t();
        this.j = new t();
    }

    public static final /* synthetic */ t a(ChannelSearchVM r0) {
        return r0.j;
    }

    public static final /* synthetic */ String b(ChannelSearchVM r0) {
        return r0.e;
    }

    public static final /* synthetic */ t c(ChannelSearchVM r0) {
        return r0.g;
    }

    public static final /* synthetic */ t d(ChannelSearchVM r0) {
        return r0.h;
    }

    public static final /* synthetic */ String e(ChannelSearchVM r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(ChannelSearchVM r0, Page r1) {
        r0.d = r1;
    }

    private final com.yy.location.e i() {
        return (com.yy.location.e) this.c.getValue();
    }

    private final void m(String r6, boolean r7) {
        if (r7 == false) goto L4;
    L7:
        if (r7 == false) goto L12;
        Long r0 = this.d.offset;
        Intrinsics.checkNotNullExpressionValue(r0, "mPage.offset");
        long r1 = r0.longValue();
        Long r2 = this.d.total;
        Intrinsics.checkNotNullExpressionValue(r2, "mPage.total");
        if (r1 < r2.longValue()) goto L12;
        this.i.q(Boolean.TRUE);
        return;
    L12:
        n(r6, this.d, this.a, r7);
        return;
    L4:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        this.g.q(Boolean.TRUE);
    }

    private final void n(String r3, Page r4, EFilterType r5, boolean r6) {
        SearchChannelReq.Builder r7 = new SearchChannelReq.Builder().keyword(kotlin.text.h.f1(r3).toString()).page(r4).filter_type(Integer.valueOf(r5.getValue()));
        com.yy.location.e r8 = i();
        if (r8 == null) goto L5;
        r7.latitude = r8.e();
        r7.longitude = r8.f();
    L5:
        r.o().M(r7.build(), new a(r3, this, r6));
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "searchContent");
        Page r0 = new Page.Builder().offset(-1L).limit(-1L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(-1).limit(-1).build()");
        this.d = r0;
        this.e = r4;
        m(r4, false);
    }

    @NotNull
    public final t<List<com.yy.hiyo.channel.module.search.data.a>> h() {
        return this.j;
    }

    @NotNull
    public final t<Boolean> j() {
        return this.g;
    }

    @NotNull
    public final t<Boolean> k() {
        return this.i;
    }

    @NotNull
    public final t<Boolean> l() {
        return this.h;
    }
}
