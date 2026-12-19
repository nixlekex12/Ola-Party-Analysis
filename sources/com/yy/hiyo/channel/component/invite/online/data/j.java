package com.yy.hiyo.channel.component.invite.online.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.l;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class j extends e {

    @NotNull
    public static final a c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.channel.component.invite.base.b) r4).t), Long.valueOf(((com.yy.hiyo.channel.component.invite.base.b) r3).t));
        }
    }

    public static final class c implements d1.d {
        final /* synthetic */ j a;
        final /* synthetic */ r.d b;
        final /* synthetic */ com.yy.appbase.common.e<g> c;

        public static final class a implements com.yy.appbase.common.g<List<com.yy.hiyo.channel.component.invite.base.b>> {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<com.yy.hiyo.channel.component.invite.base.b> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<com.yy.hiyo.channel.component.invite.base.b> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                this.a.i(r2, r3);
            }
        }

        public static final class b implements com.yy.appbase.common.g<List<com.yy.hiyo.channel.component.invite.base.b>> {
            final /* synthetic */ j a;

            b(j r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<com.yy.hiyo.channel.component.invite.base.b> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<com.yy.hiyo.channel.component.invite.base.b> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                this.a.h(r2, r3);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.data.j$c$c, reason: collision with other inner class name */
        public static final class C1312c implements com.yy.appbase.common.g<List<com.yy.hiyo.channel.component.invite.base.b>> {
            final /* synthetic */ j a;

            C1312c(j r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<com.yy.hiyo.channel.component.invite.base.b> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<com.yy.hiyo.channel.component.invite.base.b> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                this.a.g(r2, r3);
            }
        }

        public static final class d implements com.yy.appbase.common.c {
            final /* synthetic */ j a;
            final /* synthetic */ g b;
            final /* synthetic */ com.yy.appbase.common.e<g> c;

            d(j r1, g r2, com.yy.appbase.common.e<g> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                this.a.e(this.b, this.c);
            }
        }

        c(j r1, r.d r2, com.yy.appbase.common.e<g> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void a(@NotNull String r1, int r2, @NotNull String r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r1, "channel");
            Intrinsics.checkNotNullParameter(r3, "errorTips");
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.appbase.common.e<g> r5 = this.c;
            if (r5 == null) goto L6;
            r5.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void b(@NotNull String r10, @NotNull r.d r11, @NotNull y0 r12) {
            Intrinsics.checkNotNullParameter(r10, "channel");
            Intrinsics.checkNotNullParameter(r11, "resultPage");
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.DATA);
            if (com.yy.base.utils.g.e() == false) goto L5;
            m.l("PotentialOnlineDataProvider", "onlineUids = " + r12.c(), new Object[0]);
            m.l("PotentialOnlineDataProvider", "potentialUids = " + r12.d(), new Object[0]);
        L5:
            ArrayList r13 = new ArrayList();
            if (r12.c() == null) goto L23;
            Iterator<Long> r0 = r12.c().iterator();
        L9:
            if (r0.hasNext() == false) goto L23;
            Long r1 = r0.next();
            Intrinsics.checkNotNullExpressionValue(r1, "uid");
            if (r1.longValue() <= 0) goto L9;
            if (r12.d().f(r1.longValue()) == false) goto L9;
            if (r1.longValue() == com.yy.appbase.account.b.n()) goto L9;
            com.yy.hiyo.channel.component.invite.base.b r2 = new com.yy.hiyo.channel.component.invite.base.b();
            r2.a = r1.longValue();
            if (r12.f() != null) goto L19;
        L21:
            boolean r3 = false;
        L22:
            r2.d = r3;
            r2.i = this.a.f(r12.g().i(r1.longValue()));
            r2.j = ((l) ServiceManagerProxy.getService(l.class)).OE(r12.e().i(r1.longValue()));
            r2.r = this.a.a.t3().ig(r1.longValue());
            Long r4 = r12.d().j(r1.longValue(), 0L);
            Intrinsics.checkNotNullExpressionValue(r4, "data.potentialMap[uid, 0]");
            r2.t = r4.longValue();
            r2.v = this.a.a.e();
            r13.add(r2);
            goto L9
        L19:
            if (r12.f().contains(r1) == false) goto L21;
            r3 = true;
        L23:
            this.a.b.q(Long.valueOf(r13.size()));
            g r14 = new g(this.b, r13);
            if (com.yy.base.utils.r.f(r13) == false) goto L26;
            this.a.e(r14, this.c);
            return;
        L26:
            DataTransformGroup.f.a(r13).h(new a(this.a)).h(new b(this.a)).h(new C1312c(this.a)).o(new d(this.a, r14, this.c));
        }
    }

    static {
        c = new a(null);
    }

    public j(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.e, com.yy.hiyo.channel.component.invite.online.data.f
    public void c(@Nullable r.d r3, @Nullable com.yy.appbase.common.e<g> r4) {
        this.a.t3().E4(r3, new c(this, r3, r4));
    }

    public final void k(@NotNull List<com.yy.hiyo.channel.component.invite.base.b> r9, @NotNull List<Object> r10) {
        Intrinsics.checkNotNullParameter(r9, "onlineList");
        Intrinsics.checkNotNullParameter(r10, "tempList");
        if (r9.size() <= 1) goto L5;
        kotlin.collections.r.z(r9, new b());
    L5:
        List<Long> r0 = this.a.T2().d6();
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L13;
        com.yy.hiyo.channel.component.invite.base.b r4 = (com.yy.hiyo.channel.component.invite.base.b) r11.next();
        boolean r5 = r0.contains(Long.valueOf(r4.a));
        r4.p = r5;
        if (r5 == false) goto L11;
        r2.add(r4);
        r4.u = this.a.T2().Eb(r4.a);
    L12:
        r4.k = this.a.R2().yf().mode;
        goto L7
    L11:
        r3.add(r4);
        goto L12
    L13:
        r10.clear();
        if ((!r2.isEmpty()) == false) goto L17;
        com.yy.hiyo.channel.component.invite.online.viewholder.b.a r12 = new com.yy.hiyo.channel.component.invite.online.viewholder.b.a(x0.k(R.string.title_potential_on_seat), r2.size());
        r12.a = 1;
        r10.add(r12);
        r10.addAll(r2);
    L17:
        if ((!r3.isEmpty()) == false) goto L23;
        com.yy.hiyo.channel.component.invite.online.viewholder.b.a r13 = new com.yy.hiyo.channel.component.invite.online.viewholder.b.a(x0.k(R.string.title_potential_off_seat), r3.size());
        r13.a = 1;
        r10.add(r13);
        r10.addAll(r3);
        return;
    }
}
