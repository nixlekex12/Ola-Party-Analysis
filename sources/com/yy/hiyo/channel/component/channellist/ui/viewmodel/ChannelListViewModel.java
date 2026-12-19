package com.yy.hiyo.channel.component.channellist.ui.viewmodel;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.ui.PartyDataModel;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelListViewModel extends BasePresenter<ChannelDrawerContext> {

    @NotNull
    public static final a u = null;

    @NotNull
    private final t<UserInfoKS> a;
    private long b;

    @NotNull
    private final t<Boolean> c;

    @NotNull
    private final t<Boolean> d;

    @NotNull
    private final t<com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>>> f;

    @NotNull
    private final t<Pair<Integer, Long>> g;

    @NotNull
    private final t<Pair<Integer, Boolean>> h;

    @NotNull
    private final t<Pair<Integer, Long>> i;

    @NotNull
    private final t<Pair<Integer, Boolean>> j;

    @NotNull
    private final t<Pair<Integer, Boolean>> k;

    @NotNull
    private final t<Pair<Integer, String>> l;

    @NotNull
    private final t<Pair<Integer, ThemeItemBean>> m;

    @NotNull
    private final t<List<String>> n;
    private int o;

    @NotNull
    private final List<String> p;

    @NotNull
    private final t<com.yy.architecture.b<List<f1>>> q;

    @NotNull
    private final PartyDataModel r;

    @NotNull
    private final j s;

    @NotNull
    private final j t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.e {
        final /* synthetic */ ChannelListViewModel a;

        b(ChannelListViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("ChannelListViewModel", "getControlConfig onError errorCode: " + r2 + " , error: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r4) {
            if (r4 == null) goto L5;
            ChannelListViewModel.bf(this.a, r4.channelMaxNum);
            return;
        }
    }

    static {
        u = new a(null);
    }

    public ChannelListViewModel() {
        this.a = new t();
        this.c = new t();
        this.d = new t();
        this.f = new t();
        this.g = new t();
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.k = new t();
        this.l = new t();
        this.m = new t();
        this.n = new t();
        this.o = -1;
        this.p = new ArrayList();
        this.q = new t();
        this.r = new PartyDataModel();
        this.s = k.b(new ChannelListViewModel$dataUpdateListener$2(this));
        this.t = k.b(new ChannelListViewModel$myJoinedChannelChangedListener$2(this));
    }

    public static final /* synthetic */ void Xe(ChannelListViewModel r0, p r1, Function1 r2) {
        r0.df(r1, r2);
    }

    public static final /* synthetic */ void Ye(ChannelListViewModel r0, ChannelDetailInfo r1) {
        r0.ef(r1);
    }

    public static final /* synthetic */ void Ze(ChannelListViewModel r0, String r1, long r2) {
        r0.ff(r1, r2);
    }

    public static final /* synthetic */ void af(ChannelListViewModel r0, String r1, s0 r2) {
        r0.gf(r1, r2);
    }

    public static final /* synthetic */ void bf(ChannelListViewModel r0, long r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void cf(ChannelListViewModel r0, p r1, List r2, List r3) {
        r0.m755if(r1, r2, r3);
    }

    private final void df(final p r5, final Function1<? super p, Unit> r6) {
        ArrayList<ChannelDetailInfo> r0 = r5.a;
        Intrinsics.checkNotNullExpressionValue(r0, "data.channels");
        final Sequence r1 = kotlin.sequences.k.o(kotlin.sequences.k.x(kotlin.sequences.k.o(r.W(r0), ChannelListViewModel$loadTagList$tags$1.INSTANCE), ChannelListViewModel$loadTagList$tags$2.INSTANCE), ChannelListViewModel$loadTagList$tags$3.INSTANCE);
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((com.yy.hiyo.bbs.base.service.j) r2.U(com.yy.hiyo.bbs.base.service.j.class)).QK(r.U0(kotlin.sequences.k.E(kotlin.sequences.k.x(r1, ChannelListViewModel$loadTagList$1.INSTANCE))), new ChannelListViewModel$loadTagList$2(r1, r6, r5));
    }

    private final void ef(ChannelDetailInfo r6) {
        com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>> r0 = this.f.f();
        if (r0 == null) goto L17;
        List<com.yy.hiyo.channel.module.selectgroup.data.a> r1 = r0.b;
        if (r1 == null) goto L20;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L21;
        Object r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L13;
        r.v();
    L13:
        if (Intrinsics.c(((com.yy.hiyo.channel.module.selectgroup.data.a) r4).c(), r6.baseInfo.gid) == true) goto L14;
        r2 = r5;
        goto L8
    L14:
        this.j.q(new Pair(Integer.valueOf(r2), Boolean.valueOf(r6.baseInfo.isLock())));
        this.k.q(new Pair(Integer.valueOf(r2), Boolean.valueOf(r6.baseInfo.isPrivate)));
        this.l.q(new Pair(Integer.valueOf(r2), r6.baseInfo.name));
        return;
    L21:
        return;
    L20:
        return;
    }

    private final void ff(String r5, long r6) {
        com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>> r0 = this.f.f();
        if (r0 == null) goto L17;
        List<com.yy.hiyo.channel.module.selectgroup.data.a> r1 = r0.b;
        if (r1 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L21;
        Object r4 = r3.next();
        int r7 = r2 + 1;
        if (r2 >= 0) goto L13;
        r.v();
    L13:
        if (Intrinsics.c(r5, ((com.yy.hiyo.channel.module.selectgroup.data.a) r4).c()) == true) goto L14;
        r2 = r7;
        goto L8
    L14:
        this.i.q(new Pair(Integer.valueOf(r2), Long.valueOf(r6)));
        return;
    L21:
        return;
    L20:
        return;
    }

    private final void gf(String r5, s0 r6) {
        com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>> r0 = this.f.f();
        if (r0 == null) goto L17;
        List<com.yy.hiyo.channel.module.selectgroup.data.a> r1 = r0.b;
        if (r1 == null) goto L20;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L21;
        Object r4 = r3.next();
        int r7 = r2 + 1;
        if (r2 >= 0) goto L13;
        r.v();
    L13:
        if (Intrinsics.c(((com.yy.hiyo.channel.module.selectgroup.data.a) r4).c(), r5) == true) goto L14;
        r2 = r7;
        goto L8
    L14:
        this.g.q(new Pair(Integer.valueOf(r2), Long.valueOf(r6.a)));
        return;
    L21:
        return;
    L20:
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m755if(p r9, List<Integer> r10, List<Integer> r11) {
        t<com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>>> r0 = this.f;
        if (r9 != null) goto L5;
        com.yy.architecture.b<List<com.yy.hiyo.channel.module.selectgroup.data.a>> r12 = com.yy.architecture.b.a("no response", null);
    L34:
        r0.q(r12);
        return;
    L5:
        ArrayList<ChannelDetailInfo> r1 = r9.a;
        if (r1 != null) goto L9;
    L7:
        r12 = com.yy.architecture.b.c(r.m());
        goto L34
    L9:
        if (r1.isEmpty() == true) goto L7;
        ArrayList r2 = new ArrayList();
        ArrayList<ChannelDetailInfo> r13 = r9.a;
        Intrinsics.checkNotNullExpressionValue(r13, "data.channels");
        Iterator<T> r14 = r13.iterator();
        int r3 = 0;
    L13:
        if (r14.hasNext() == false) goto L33;
        Object r4 = r14.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L17;
        r.v();
    L17:
        ChannelDetailInfo r6 = (ChannelDetailInfo) r4;
        com.yy.hiyo.channel.module.selectgroup.data.a r7 = new com.yy.hiyo.channel.module.selectgroup.data.a();
        if (r10 != null) goto L20;
    L22:
        if (r11 != null) goto L24;
    L26:
        ChannelInfo r8 = r6.baseInfo;
        int r15 = r8.firstType;
        if (r15 == 0) goto L29;
        r7.t(r15);
    L32:
        r7.h();
        r7.s(((l) ServiceManagerProxy.getService(l.class)).Lg(r7.h()));
        String r16 = r6.baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r16, "channelDetailInfo.baseInfo.name");
        r7.n(r16);
        String r17 = r6.baseInfo.avatar;
        Intrinsics.checkNotNullExpressionValue(r17, "channelDetailInfo.baseInfo.avatar");
        r7.k(r17);
        String r18 = r6.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r18, "channelDetailInfo.baseInfo.channelId");
        r7.l(r18);
        String r19 = r6.baseInfo.password;
        Intrinsics.checkNotNullExpressionValue(r19, "channelDetailInfo.baseInfo.password");
        r7.o(r19);
        r7.r(false);
        r7.v(r6.baseInfo.version);
        String r20 = r6.baseInfo.pid;
        Intrinsics.checkNotNullExpressionValue(r20, "channelDetailInfo.baseInfo.pid");
        r7.p(r20);
        r2.add(r7);
        r3 = r5;
        goto L13
    L29:
        int r21 = r8.secondType;
        if (r21 == 0) goto L32;
        r7.t(r21);
        goto L32
    L24:
        if (r11.size() <= r3) goto L26;
        r7.m(r11.get(r3).intValue());
        goto L26
    L20:
        if (r10.size() <= r3) goto L22;
        r7.u(r10.get(r3).intValue());
        goto L22
    L33:
        r12 = com.yy.architecture.b.c(r2);
        goto L34
    }

    public void hf(@NotNull ChannelDrawerContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L8;
        l r4 = (l) r3.U(l.class);
        if (r4 == null) goto L9;
        r4.SJ(new b(this));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        hf((ChannelDrawerContext) r1);
    }
}
