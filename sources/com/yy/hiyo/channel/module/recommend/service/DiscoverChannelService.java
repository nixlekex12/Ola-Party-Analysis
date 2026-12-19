package com.yy.hiyo.channel.module.recommend.service;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.bean.b1;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.hiyo.channel.module.recommend.discoverychannel.tab.MoreClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.v2.data.DataBeanFactory;
import com.yy.hiyo.channel.module.recommend.v4.DiscoveryChannelTabPage;
import com.yy.hiyo.proto.callback.k;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GetLabelMetasReq;
import net.ihago.room.api.relationchainrrec.GetLabelMetasRes;
import net.ihago.room.api.relationchainrrec.GetSuperiorGroupsReq;
import net.ihago.room.api.relationchainrrec.GetSuperiorGroupsRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.relationchainrrec.Label;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoverChannelService implements n {

    @NotNull
    public static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final t<com.yy.hiyo.channel.module.recommend.base.widget.a> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends com.yy.appbase.recommend.bean.j>> {
        final /* synthetic */ DiscoverChannelService a;
        final /* synthetic */ boolean b;

        b(DiscoverChannelService r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.appbase.recommend.bean.j> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.d("DiscoverChannelService", "getDiscoveryChannelList onFail errCode:" + r1, new Object[0]);
        }

        public void a(@Nullable List<com.yy.appbase.recommend.bean.j> r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L7;
            DiscoverChannelService.d(this.a).getDiscoveryChannelList().d(DiscoverChannelService.f(this.a, r4));
            m.l("DiscoverChannelService", "getDiscoveryChannelList success head:" + this.b, new Object[0]);
            if (this.b == false) goto L9;
            DiscoverChannelService.c(this.a);
            return;
        L9:
            return;
        L7:
            m.d("DiscoverChannelService", "getDiscoveryChannelList success data null", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.callback.b<com.yy.appbase.recommend.bean.j> {
        final /* synthetic */ DiscoverChannelService a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;

        c(DiscoverChannelService r1, long r2, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.appbase.recommend.bean.j r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.a().getTabPageLoadMore().put(Long.valueOf(this.b), Boolean.FALSE);
            this.a.a().setUpdateMoreValue(new Object());
        }

        public void a(@Nullable com.yy.appbase.recommend.bean.j r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            this.a.a().getTabPageLoadMore().put(Long.valueOf(this.b), Boolean.FALSE);
            Map<Long, Page> r10 = this.a.a().getTabPage();
            Long r0 = Long.valueOf(this.b);
            if (r8 == null) goto L5;
            Page r1 = r8.f();
        L6:
            r10.put(r0, r1);
            com.yy.base.event.kvo.list.a<BaseClassifyChannelTab> r11 = DiscoverChannelService.d(this.a).getDiscoveryChannelList();
            long r2 = this.b;
            boolean r3 = this.c;
            Iterator<BaseClassifyChannelTab> r12 = r11.iterator();
        L8:
            if (r12.hasNext() == false) goto L23;
            BaseClassifyChannelTab r4 = r12.next();
            boolean r5 = false;
            if (r8 == null) goto L16;
            List<com.yy.appbase.recommend.bean.c> r6 = r8.b();
            if (r6 == null) goto L16;
            if ((!r6.isEmpty()) != true) goto L16;
            r5 = true;
        L16:
            if (r5 == false) goto L8;
            if (r4.getTabId() != r2) goto L8;
            com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> r7 = r4.getGroup();
            List<com.yy.appbase.recommend.bean.c> r13 = r8.b();
            Intrinsics.e(r13);
            if (r3 == true) goto L21;
            r7.d(r13);
            goto L8
        L21:
            r7.addAll(r13);
            goto L8
        L23:
            this.a.a().setUpdateMoreValue(new Object());
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class d extends k<GetLabelMetasRes> {
        final /* synthetic */ DiscoverChannelService g;

        d(DiscoverChannelService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetLabelMetasRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            m.d("DiscoverChannelService", "getLabelMetas onError code:" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetLabelMetasRes) r1, r2, r4);
        }

        public void x(@NotNull GetLabelMetasRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("DiscoverChannelService", "getLabelMetas success code:" + r4, new Object[0]);
            if (q(r4) == false) goto L11;
            ArrayList r5 = new ArrayList();
            List<Label> r7 = r3.labels;
            Intrinsics.checkNotNullExpressionValue(r7, "res.labels");
            Iterator<T> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L8;
            Label r9 = (Label) r8.next();
            Integer r0 = r9.id;
            Intrinsics.checkNotNullExpressionValue(r0, "it.id");
            int r1 = r0.intValue();
            String r10 = r9.label_text;
            Intrinsics.checkNotNullExpressionValue(r10, "it.label_text");
            r5.add(new com.yy.hiyo.channel.module.recommend.base.bean.c(r1, r10));
            goto L6
        L8:
            DiscoverChannelService.d(this.g).getLabelList().d(r5);
            return;
        }
    }

    public static final class e extends k<GetSuperiorGroupsRes> {
        final /* synthetic */ DiscoverChannelService g;

        public static final class a implements com.yy.appbase.callback.b<List<? extends GroupChatClassificationData>> {
            final /* synthetic */ DiscoverChannelService a;
            final /* synthetic */ GetSuperiorGroupsRes b;

            a(DiscoverChannelService r1, GetSuperiorGroupsRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<? extends GroupChatClassificationData> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
                Intrinsics.checkNotNullParameter(r5, "ext");
                DiscoverChannelService.e(this.a).q(DiscoverChannelService.t(this.a, this.b, null, 2, null));
            }

            public void a(@Nullable List<GroupChatClassificationData> r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                DiscoverChannelService.e(this.a).q(DiscoverChannelService.h(this.a, this.b, r3));
            }
        }

        e(DiscoverChannelService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSuperiorGroupsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("DiscoverChannelService", "getRecommendGroupData onError " + r4, new Object[0]);
            DiscoverChannelService.e(this.g).q(new com.yy.hiyo.channel.module.recommend.base.widget.a(null, new com.yy.hiyo.channel.module.recommend.base.widget.b(r.m())));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSuperiorGroupsRes) r1, r2, r4);
        }

        public void x(@NotNull GetSuperiorGroupsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("DiscoverChannelService", "getRecommendGroupData code[" + r4 + "], groups[" + r3.groups.size() + "], avatars[" + r3.slideshow_avatar.size() + ']', new Object[0]);
            if (q(r4) == false) goto L5;
            ((l) ServiceManagerProxy.c().U(l.class)).U8(new a(this.g, r3));
            return;
        L5:
            DiscoverChannelService.e(this.g).q(new com.yy.hiyo.channel.module.recommend.base.widget.a(null, new com.yy.hiyo.channel.module.recommend.base.widget.b(r.m())));
        }
    }

    public static final class f extends k<GetSuperiorGroupsRes> {
        final /* synthetic */ DiscoverChannelService g;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.callback.b<List<? extends GroupChatClassificationData>> {
            final /* synthetic */ DiscoverChannelService a;
            final /* synthetic */ GetSuperiorGroupsRes b;

            a(DiscoverChannelService r1, GetSuperiorGroupsRes r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<? extends GroupChatClassificationData> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable List<GroupChatClassificationData> r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                List<com.yy.appbase.recommend.bean.c> r4 = DiscoverChannelService.h(this.a, this.b, r2).a();
                if (r4 != null) goto L5;
            L8:
                boolean r5 = true;
            L9:
                if (r5 == true) goto L12;
                com.yy.base.event.kvo.list.a<com.yy.appbase.recommend.bean.c> r6 = DiscoverChannelService.d(this.a).getRecommendChannelList();
                Intrinsics.e(r4);
                r6.d(r4);
                return;
            L12:
                return;
            L5:
                if (r4.isEmpty() == true) goto L8;
                r5 = false;
                goto L9
            }
        }

        f(DiscoverChannelService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSuperiorGroupsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("DiscoverChannelService", "getRecommendList onError " + r4, new Object[0]);
            DiscoverChannelService.e(this.g).q(new com.yy.hiyo.channel.module.recommend.base.widget.a(null, new com.yy.hiyo.channel.module.recommend.base.widget.b(r.m())));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSuperiorGroupsRes) r1, r2, r4);
        }

        public void x(@NotNull GetSuperiorGroupsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            StringBuilder r7 = new StringBuilder();
            r7.append("getRecommendList code[");
            r7.append(r4);
            r7.append("], groups[");
            List<GroupInfo> r0 = r3.groups;
            Integer r1 = null;
            if (r0 == null) goto L5;
            Integer r2 = Integer.valueOf(r0.size());
        L6:
            r7.append(r2);
            r7.append("], avatars[");
            List<String> r5 = r3.slideshow_avatar;
            if (r5 == null) goto L9;
            r1 = Integer.valueOf(r5.size());
        L9:
            r7.append(r1);
            r7.append(']');
            m.l("DiscoverChannelService", r7.toString(), new Object[0]);
            if (q(r4) == false) goto L13;
            ((l) ServiceManagerProxy.c().U(l.class)).U8(new a(this.g, r3));
            return;
        L13:
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        c = new a(null);
    }

    public DiscoverChannelService() {
        this.a = kotlin.k.b(DiscoverChannelService$mData$2.INSTANCE);
        this.b = new t();
    }

    public static /* synthetic */ void b(DiscoverChannelService r0) {
        p(r0);
    }

    public static final /* synthetic */ void c(DiscoverChannelService r0) {
        r0.i();
    }

    public static final /* synthetic */ DiscoveryChannelData d(DiscoverChannelService r0) {
        return r0.n();
    }

    public static final /* synthetic */ t e(DiscoverChannelService r0) {
        return r0.b;
    }

    public static final /* synthetic */ List f(DiscoverChannelService r0, List r1) {
        return r0.q(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.base.widget.a h(DiscoverChannelService r0, GetSuperiorGroupsRes r1, List r2) {
        return r0.s(r1, r2);
    }

    private final void i() {
        com.yy.base.event.kvo.list.a<BaseClassifyChannelTab> r0 = n().getDiscoveryChannelList();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        ArrayList r2 = new ArrayList();
        Iterator<BaseClassifyChannelTab> r3 = n().getDiscoveryChannelList().iterator();
    L13:
        if (r3.hasNext() == false) goto L19;
        BaseClassifyChannelTab r4 = r3.next();
        if (r4.getTabId() == 1) goto L18;
        r2.add(new b1(r4.getIcon(), r4.getName(), r4.getTabId(), false));
    L18:
        if (r2.size() < 4) goto L13;
    L19:
        r2.add(new b1("", "", 1, true));
        n().getRecommendHeadList().d(r2);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final GroupChatClassificationData l(int r5, List<GroupChatClassificationData> r6) {
        Iterator<GroupChatClassificationData> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L17;
        GroupChatClassificationData r0 = r7.next();
        if (r0.getId() == r5) goto L7;
        List<GroupChatClassificationData> r1 = r0.getSubClassification();
        boolean r2 = false;
        if (r1 != null) goto L11;
    L13:
        if (r2 == false) goto L4;
        GroupChatClassificationData r3 = l(r5, r1);
        if (r3 == null) goto L4;
        return r3;
    L11:
        if ((!r1.isEmpty()) != true) goto L13;
        r2 = true;
        goto L13
    L7:
        return r0;
    L17:
        return null;
    }

    private final DiscoveryChannelData n() {
        return (DiscoveryChannelData) this.a.getValue();
    }

    private static final void p(DiscoverChannelService r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.proto.r.o().H(new GetSuperiorGroupsReq.Builder().build(), new e(r3));
    }

    private final List<MoreClassifyChannelTab> q(List<com.yy.appbase.recommend.bean.j> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        com.yy.appbase.recommend.bean.j r1 = (com.yy.appbase.recommend.bean.j) r7.next();
        MoreClassifyChannelTab r2 = new MoreClassifyChannelTab();
        r2.setTabId(r1.d());
        r2.setCategoryId(r1.a());
        r2.setName(r1.e());
        List<com.yy.appbase.recommend.bean.c> r3 = r1.b();
        if (r3 == null) goto L8;
        r2.getGroup().d(r3);
    L8:
        r2.setPage(r1.f());
        r2.setIcon(r1.c());
        r0.add(r2);
        goto L4
    L9:
        return r0;
    }

    private final com.yy.hiyo.channel.module.recommend.base.widget.a s(GetSuperiorGroupsRes r6, List<GroupChatClassificationData> r7) {
        ArrayList r0 = new ArrayList();
        List<GroupInfo> r1 = r6.groups;
        Intrinsics.checkNotNullExpressionValue(r1, "res.groups");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L14;
        GroupInfo r3 = (GroupInfo) r2.next();
        DataBeanFactory r4 = DataBeanFactory.a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        com.yy.appbase.recommend.bean.c r5 = r4.i(r3);
        if (r7 == null) goto L13;
        if (r5.getSecondType() == 0) goto L10;
        int r8 = r5.getSecondType();
    L11:
        if (r8 == 0) goto L13;
        r5.setClassificationData(l(r8, r7));
        goto L13
    L10:
        r8 = r5.getFirstType();
    L13:
        r0.add(r5);
        goto L4
    L14:
        List<String> r9 = r6.slideshow_avatar;
        Intrinsics.checkNotNullExpressionValue(r9, "res.slideshow_avatar");
        return new com.yy.hiyo.channel.module.recommend.base.widget.a(r0, new com.yy.hiyo.channel.module.recommend.base.widget.b(r9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.yy.hiyo.channel.module.recommend.base.widget.a t(DiscoverChannelService r0, GetSuperiorGroupsRes r1, List r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.s(r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public void AB(boolean r5) {
        m.l("DiscoverChannelService", "getDiscoveryChannelList head:" + r5, new Object[0]);
        if ((!n().getDiscoveryChannelList().isEmpty()) == false) goto L7;
        if (r5 == true) goto L7;
        m.l("DiscoverChannelService", "getDiscoveryChannelList discoveryChannelList isNotEmpty head:false", new Object[0]);
        return;
    L7:
        if (r5 == true) goto L9;
    L12:
        com.hgrouter.service.b r0 = ServiceManagerProxy.c().U(l.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance().getService…enterService::class.java)");
        ((l) r0).hx(new b(this, r5));
        return;
    L9:
        if ((!n().getDiscoveryChannelList().isEmpty()) == false) goto L12;
        m.l("DiscoverChannelService", "getDiscoveryChannelList discoveryChannelList isNotEmpty head:true", new Object[0]);
        i();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public void Dn(long r7, boolean r9) {
        if (r9 == true) goto L4;
    L6:
        Long r0 = Long.valueOf(r7);
        Boolean r1 = Boolean.valueOf(r9);
        a().getTabPageLoadMore().put(r0, r1);
        if (r9 == true) goto L10;
        Page.Builder r4 = new Page.Builder();
    L9:
        Page r2 = r4.limit(20L).offset(0L).snap(0L).build();
    L14:
        com.hgrouter.service.b r3 = ServiceManagerProxy.c().U(l.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getService…enterService::class.java)");
        ((l) r3).El(r7, r2, new c(this, r7, r9));
        return;
    L10:
        Page r5 = a().getTabPage().get(Long.valueOf(r7));
        if (r5 != null) goto L13;
        r4 = new Page.Builder();
        goto L9
    L13:
        r2 = r5;
        goto L14
    L4:
        if (Intrinsics.c(a().getTabPageLoadMore().get(Long.valueOf(r7)), Boolean.TRUE) == false) goto L6;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    @NotNull
    public DiscoveryChannelData a() {
        return n();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public boolean ai(long r5) {
        Page r6 = a().getTabPage().get(Long.valueOf(r5));
        if (r6 != null) goto L5;
        return true;
    L5:
        Long r0 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r0, "page.offset");
        long r1 = r0.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "page.total");
        if (r1 < r7.longValue()) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    @NotNull
    public LiveData<com.yy.hiyo.channel.module.recommend.base.widget.a> db() {
        if (this.b.f() != null) goto L6;
        u.W(new com.yy.hiyo.channel.module.recommend.service.d(this));
    L6:
        return this.b;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public void o5(@Nullable BaseClassifyChannelTab r2) {
        n().setCurSelectedTab(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public void v7() {
        m.l("DiscoverChannelService", "getLabelMetas", new Object[0]);
        if ((!n().getLabelList().isEmpty()) == false) goto L6;
        m.l("DiscoverChannelService", "getLabelMetas labelList isNotEmpty", new Object[0]);
        return;
    L6:
        com.yy.hiyo.proto.r.o().H(new GetLabelMetasReq.Builder().label_type(1).build(), new d(this));
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    @NotNull
    public com.yy.hiyo.channel.module.recommend.base.widget.c vE(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new DiscoveryChannelTabPage(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.n
    public void z2() {
        m.l("DiscoverChannelService", "getRecommendList", new Object[0]);
        if ((!n().getRecommendChannelList().isEmpty()) == false) goto L6;
        m.l("DiscoverChannelService", "getRecommendList recommendChannelList isNotEmpty", new Object[0]);
        return;
    L6:
        com.yy.hiyo.proto.r.o().H(new GetSuperiorGroupsReq.Builder().build(), new f(this));
    }
}
