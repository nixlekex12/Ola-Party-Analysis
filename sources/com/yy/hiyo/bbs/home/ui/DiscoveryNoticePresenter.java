package com.yy.hiyo.bbs.home.ui;

import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetRedDotNoticeReq;
import net.ihago.bbs.srv.mgr.GetRedDotNoticeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoveryNoticePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements g, com.yy.framework.core.t {
    private long a;

    @NotNull
    private final LiveData<Integer> b;

    @NotNull
    private com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.home.bean.c> c;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetRedDotNoticeRes> {
        final /* synthetic */ DiscoveryNoticePresenter d;

        a(DiscoveryNoticePresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.l("DiscoveryNotice", "GetRedDotNoticeReq retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("DiscoveryNotice", "GetRedDotNoticeReq timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRedDotNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetRedDotNoticeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L8;
            com.yy.base.logger.m.l("DiscoveryFollowModel", "GetRedDotNoticeReq count: " + r3.count + ",user count " + r3.users.size(), new Object[0]);
            Long r5 = r3.count;
            Intrinsics.checkNotNullExpressionValue(r5, "message.count");
            if (r5.longValue() <= 0) goto L7;
            z.i().l(y.a(com.yy.hiyo.home.base.a.a.a()));
        L7:
            DiscoveryNoticePresenter.Ye(this.d, r3);
            return;
        L8:
            com.yy.base.logger.m.l("DiscoveryNotice", "GetRedDotNoticeReq failed", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DiscoveryNoticePresenter a;
        final /* synthetic */ Function1 b;

        public b(DiscoveryNoticePresenter r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L6;
            r0.d(com.yy.appbase.service.o.class, new c(this.a, this.b));
            return;
        }
    }

    static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ DiscoveryNoticePresenter a;
        final /* synthetic */ Function1<Integer, Unit> b;

        @SourceDebugExtension
        static final class a<T> implements com.yy.appbase.data.j.l {
            final /* synthetic */ DiscoveryNoticePresenter a;
            final /* synthetic */ Function1<Integer, Unit> b;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.ui.DiscoveryNoticePresenter$c$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1176a implements Runnable {
                final /* synthetic */ Function1 a;
                final /* synthetic */ int b;

                public RunnableC1176a(Function1 r1, int r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 r0 = this.a;
                    int r1 = this.b;
                    if (r1 > 0) goto L6;
                    r1 = -1;
                L6:
                    r0.invoke(Integer.valueOf(r1));
                }
            }

            @SourceDebugExtension
            public static final class b<T> implements Comparator {
                public b() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T r3, T r4) {
                    return kotlin.comparisons.a.d(Long.valueOf(((BbsNoticeDBBean) r3).H()), Long.valueOf(((BbsNoticeDBBean) r4).H()));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(DiscoveryNoticePresenter r1, Function1<? super Integer, Unit> r2) {
                this.a = r1;
                this.b = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.appbase.data.j.l
            public final void a(ArrayList<Object> r9) {
                long r0 = d1.n("main__DISCOVER_TOP_RIGHT_NOTICE_AT", -1);
                List r10 = r9;
                if (r9 != null) goto L5;
                r10 = kotlin.collections.r.m();
            L5:
                ArrayList r2 = new ArrayList();
                Iterator<T> r11 = r10.iterator();
            L7:
                if (r11.hasNext() == false) goto L14;
                T r3 = r11.next();
                if ((r3 instanceof BbsNoticeDBBean) == false) goto L11;
                BbsNoticeDBBean r4 = (BbsNoticeDBBean) r3;
            L12:
                if (r4 == null) goto L7;
                r2.add(r4);
                goto L7
            L11:
                r4 = null;
                goto L12
            L14:
                ArrayList r12 = new ArrayList();
                Iterator<T> r5 = r2.iterator();
            L15:
                boolean r6 = true;
                if (r5.hasNext() == false) goto L25;
                T r7 = r5.next();
                BbsNoticeDBBean r8 = (BbsNoticeDBBean) r7;
                if (r8.R() == false) goto L20;
            L22:
                r6 = false;
            L23:
                if (r6 == false) goto L15;
                r12.add(r7);
                goto L15
            L20:
                if (r8.H() <= r0) goto L22;
            L25:
                List r13 = kotlin.collections.r.J0(r12, new b());
                int r1 = r13.size();
                if ((!r13.isEmpty()) == false) goto L28;
                DiscoveryNoticePresenter.Ze(this.a, ((BbsNoticeDBBean) kotlin.collections.r.t0(r13)).H());
            L28:
                com.yy.base.taskexecutor.u.X(new RunnableC1176a(this.b, r1), 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(DiscoveryNoticePresenter r1, Function1<? super Integer, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public final void a(com.yy.appbase.service.o r4) {
            com.yy.appbase.data.j r5 = r4.Pk(BbsNoticeDBBean.class);
            if (r5 == null) goto L6;
            r5.F(new a(this.a, this.b));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.o) r1);
        }
    }

    public DiscoveryNoticePresenter() {
        this.a = -1;
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(DiscoveryNoticePresenter r0) {
        ff(r0);
    }

    public static final /* synthetic */ void Ye(DiscoveryNoticePresenter r0, GetRedDotNoticeRes r1) {
        r0.ef(r1);
    }

    public static final /* synthetic */ void Ze(DiscoveryNoticePresenter r0, long r1) {
        r0.a = r1;
    }

    private final void af() {
        long r0 = this.a;
        if (r0 <= 0) goto L5;
        d1.x("main__DISCOVER_TOP_RIGHT_NOTICE_AT", r0);
    L5:
        LiveData<Integer> r1 = r1();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Int>");
        ((androidx.lifecycle.t) r1).q(-1);
    }

    private final void df(Function1<? super Integer, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(this, r5), 0, r0.a());
    }

    private final void ef(GetRedDotNoticeRes r6) {
        Integer r0 = r6.type;
        String r1 = "";
        if (r0 == null) goto L10;
        if (r0.intValue() != 1) goto L10;
        String r2 = x0.k(R.string.follow_person_voice_update);
        String r3 = "getString(R.string.follow_person_voice_update)";
    L8:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
    L23:
        if (r6.users.size() <= 0) goto L25;
        r1 = r6.users.get(0).avatar;
    L25:
        com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.home.bean.c> r4 = bf();
        Intrinsics.checkNotNullExpressionValue(r1, "imageUrl");
        r4.q(new com.yy.hiyo.bbs.home.bean.c(r2, r1, r6.users.size()));
        return;
    L10:
        if (r0 == null) goto L16;
        if (r0.intValue() != 2) goto L16;
        r2 = x0.k(R.string.tips_post_list_refresh_updated);
        r3 = "getString(R.string.tips_post_list_refresh_updated)";
    L16:
        if (r0 != null) goto L19;
    L21:
        r2 = "";
        goto L23
    L19:
        if (r0.intValue() != 3) goto L21;
        r2 = x0.k(R.string.follow_person_tag_update);
        r3 = "getString(R.string.follow_person_tag_update)";
        goto L8
    }

    private static final void ff(DiscoveryNoticePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.L();
        r1.cf();
    }

    @Override // com.yy.hiyo.bbs.home.ui.g
    public void L() {
        df(new DiscoveryNoticePresenter$checkUnReadNotice$1(this));
    }

    @Override // com.yy.hiyo.bbs.home.ui.g
    public void Y0() {
        v.r().a(com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST);
        af();
        z.i().l(y.a(com.yy.appbase.notify.a.j0));
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.home.bean.c> bf() {
        return this.c;
    }

    public final void cf() {
        GetRedDotNoticeReq r0 = new GetRedDotNoticeReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new a(this));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        int r3 = r2.a;
        if (r3 != com.yy.appbase.notify.a.n0) goto L6;
        L();
        return;
    L6:
        if (r3 != com.yy.appbase.notify.a.t0) goto L10;
        af();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        z.i().p(com.yy.appbase.notify.a.n0, this);
        z.i().p(com.yy.appbase.notify.a.t0, this);
        com.yy.base.taskexecutor.u.X(new h(this), 2000);
    }

    @Override // com.yy.hiyo.bbs.home.ui.g
    @NotNull
    public LiveData<Integer> r1() {
        return this.b;
    }
}
