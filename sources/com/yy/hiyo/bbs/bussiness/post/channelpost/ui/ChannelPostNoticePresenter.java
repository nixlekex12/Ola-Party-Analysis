package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelPostNoticePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements n, t {
    private long a;

    @NotNull
    private final LiveData<Integer> b;
    private boolean c;

    @NotNull
    private String d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ChannelPostNoticePresenter a;
        final /* synthetic */ Function1 b;

        public a(ChannelPostNoticePresenter r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L6;
            r0.d(com.yy.appbase.service.o.class, new b(this.a, this.b));
            return;
        }
    }

    static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ ChannelPostNoticePresenter a;
        final /* synthetic */ Function1<Integer, Unit> b;

        @SourceDebugExtension
        static final class a<T> implements com.yy.appbase.data.j.l {
            final /* synthetic */ ChannelPostNoticePresenter a;
            final /* synthetic */ Function1<Integer, Unit> b;

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostNoticePresenter$b$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class RunnableC1093a implements Runnable {
                final /* synthetic */ Function1 a;
                final /* synthetic */ int b;
                final /* synthetic */ ChannelPostNoticePresenter c;

                public RunnableC1093a(Function1 r1, int r2, ChannelPostNoticePresenter r3) {
                    this.a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Function1 r0 = this.a;
                    int r1 = this.b;
                    if (r1 > 0) goto L6;
                    r1 = -1;
                L6:
                    r0.invoke(Integer.valueOf(r1));
                    if (ChannelPostNoticePresenter.Ze(this.c) == true) goto L14;
                    com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r2 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
                    if (this.b <= 0) goto L11;
                    String r3 = "1";
                L12:
                    r2.b(r3, ChannelPostNoticePresenter.Ye(this.c));
                    ChannelPostNoticePresenter.bf(this.c, true);
                    return;
                L11:
                    r3 = "0";
                    goto L12
                }
            }

            /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostNoticePresenter$b$a$b, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class C1094b<T> implements Comparator {
                public C1094b() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T r3, T r4) {
                    return kotlin.comparisons.a.d(Long.valueOf(((BbsNoticeDBBean) r3).H()), Long.valueOf(((BbsNoticeDBBean) r4).H()));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(ChannelPostNoticePresenter r1, Function1<? super Integer, Unit> r2) {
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
                List r13 = kotlin.collections.r.J0(r12, new C1094b());
                int r1 = r13.size();
                if ((!r13.isEmpty()) == false) goto L28;
                ChannelPostNoticePresenter.af(this.a, ((BbsNoticeDBBean) kotlin.collections.r.t0(r13)).H());
            L28:
                u.X(new RunnableC1093a(this.b, r1, this.a), 0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(ChannelPostNoticePresenter r1, Function1<? super Integer, Unit> r2) {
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

    public ChannelPostNoticePresenter() {
        this.a = -1;
        this.b = new com.yy.appbase.safelivedata.a();
        this.d = "";
    }

    public static /* synthetic */ void Xe(ChannelPostNoticePresenter r0) {
        df(r0);
    }

    public static final /* synthetic */ String Ye(ChannelPostNoticePresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean Ze(ChannelPostNoticePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ void af(ChannelPostNoticePresenter r0, long r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void bf(ChannelPostNoticePresenter r0, boolean r1) {
        r0.c = r1;
    }

    private final void cf(Function1<? super Integer, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this, r5), 0, r0.a());
    }

    private static final void df(ChannelPostNoticePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.L();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.channelpost.ui.n
    public void L() {
        cf(new ChannelPostNoticePresenter$checkUnReadNotice$1(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.channelpost.ui.n
    public void Y0() {
        v.r().a(com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST);
        long r0 = this.a;
        if (r0 <= 0) goto L5;
        d1.x("main__DISCOVER_TOP_RIGHT_NOTICE_AT", r0);
    L5:
        LiveData<Integer> r1 = r1();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Int>");
        ((androidx.lifecycle.t) r1).q(-1);
        z.i().l(new y(com.yy.appbase.notify.a.r0));
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.appbase.notify.a.n0) goto L6;
        L();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        z.i().p(com.yy.appbase.notify.a.n0, this);
        u.X(new o(this), 2000);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.channelpost.ui.n
    @NotNull
    public LiveData<Integer> r1() {
        return this.b;
    }

    public void setChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.d = r2;
    }
}
