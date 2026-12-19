package com.yy.hiyo.channel.component.invite.online.data;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataTransformGroup;
import com.yy.appbase.util.y;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends e {

    @NotNull
    public static final a c = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.d {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.appbase.common.e<g> b;

        public static final class a implements com.yy.appbase.common.g<List<? extends com.yy.hiyo.channel.component.invite.base.b>> {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.invite.base.b> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                this.a.i(r2, r3);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.online.data.i$b$b, reason: collision with other inner class name */
        public static final class C1311b implements com.yy.appbase.common.c {
            final /* synthetic */ i a;
            final /* synthetic */ g b;
            final /* synthetic */ com.yy.appbase.common.e<g> c;

            C1311b(i r1, g r2, com.yy.appbase.common.e<g> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                this.a.e(this.b, this.c);
            }
        }

        b(i r1, com.yy.appbase.common.e<g> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void a(@NotNull String r2, int r3, @NotNull String r4, @NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            Intrinsics.checkNotNullParameter(r4, "errorTips");
            Intrinsics.checkNotNullParameter(r5, "e");
            m.l("PartyOnlineDataProvider", "fetchOnlineData error code: " + r3, new Object[0]);
            com.yy.appbase.common.e<g> r6 = this.b;
            if (r6 == null) goto L6;
            r6.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void b(@NotNull String r5, @Nullable r.d r6, @Nullable y0 r7) {
            Intrinsics.checkNotNullParameter(r5, "channel");
            StringBuilder r8 = new StringBuilder();
            r8.append("fetchOnlineData size=");
            if (r7 == null) goto L7;
            List<Long> r0 = r7.c();
            if (r0 == null) goto L7;
            Integer r1 = Integer.valueOf(r0.size());
        L8:
            r8.append(r1);
            m.l("PartyOnlineDataProvider", r8.toString(), new Object[0]);
            t<Long> r9 = this.a.b;
            if (r6 == null) goto L11;
            long r2 = r6.d;
        L12:
            r9.q(Long.valueOf(r2));
            ArrayList r10 = new ArrayList();
            if (r7 != null) goto L15;
        L20:
            g r11 = new g(r6, r10);
            if (com.yy.base.utils.r.f(r10) == false) goto L23;
            this.a.e(r11, this.b);
            return;
        L23:
            DataTransformGroup.f.a(r10).h(new a(this.a)).o(new C1311b(this.a, r11, this.b));
            return;
        L15:
            if (r7.c() == null) goto L20;
            Iterator<Long> r12 = r7.c().iterator();
        L18:
            if (r12.hasNext() == false) goto L20;
            Long r3 = r12.next();
            com.yy.hiyo.channel.component.invite.base.b r4 = new com.yy.hiyo.channel.component.invite.base.b();
            Intrinsics.checkNotNullExpressionValue(r3, "uid");
            r4.a = r3.longValue();
            r10.add(r4);
            goto L18
        L11:
            r2 = 0;
        L7:
            r1 = null;
            goto L8
        }
    }

    public static final class c implements d1.e {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.appbase.common.e<h> b;

        public static final class a implements com.yy.appbase.common.g<List<? extends com.yy.hiyo.channel.component.invite.base.b>> {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.g
            public /* bridge */ /* synthetic */ void a(List<? extends com.yy.hiyo.channel.component.invite.base.b> r1, com.yy.appbase.common.c r2) {
                b(r1, r2);
            }

            public void b(@NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r2, @NotNull com.yy.appbase.common.c r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "callback");
                this.a.i(r2, r3);
            }
        }

        public static final class b implements com.yy.appbase.common.c {
            final /* synthetic */ i a;
            final /* synthetic */ h b;
            final /* synthetic */ com.yy.appbase.common.e<h> c;

            b(i r1, h r2, com.yy.appbase.common.e<h> r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.common.c
            public void onFinish() {
                this.a.k(this.b, this.c);
            }
        }

        c(i r1, com.yy.appbase.common.e<h> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.l("PartyOnlineDataProvider", "fetchOnlineWithStatusData error code: " + r2, new Object[0]);
            com.yy.appbase.common.e<h> r5 = this.b;
            if (r5 == null) goto L6;
            r5.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void b(@Nullable String r12, @Nullable r.d r13, @Nullable a1 r14) {
            StringBuilder r15 = new StringBuilder();
            r15.append("fetchOnlineData size=");
            if (r14 == null) goto L7;
            List<MemberWithStatus> r0 = r14.b();
            if (r0 == null) goto L7;
            Integer r1 = Integer.valueOf(r0.size());
        L8:
            r15.append(r1);
            m.l("PartyOnlineDataProvider", r15.toString(), new Object[0]);
            t<Long> r16 = this.a.b;
            if (r13 == null) goto L11;
            long r2 = r13.d;
        L12:
            r16.q(Long.valueOf(r2));
            ArrayList r17 = new ArrayList();
            ArrayList r3 = new ArrayList();
            ArrayList r4 = new ArrayList();
            if (r14 != null) goto L15;
        L26:
            h r18 = new h(r13, r3, r4);
            if (com.yy.base.utils.r.f(r17) == false) goto L29;
            this.a.k(r18, this.b);
            return;
        L29:
            DataTransformGroup.f.a(r17).h(new a(this.a)).o(new b(this.a, r18, this.b));
            return;
        L15:
            if (r14.d() == null) goto L21;
            Iterator<MemberWithStatus> r5 = r14.d().iterator();
        L18:
            if (r5.hasNext() == false) goto L21;
            MemberWithStatus r6 = r5.next();
            Long r7 = r6.party_status.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "member.party_status.uid");
            com.yy.hiyo.channel.component.invite.base.b r8 = new com.yy.hiyo.channel.component.invite.base.b(r7.longValue(), y.b(r6.party_status), true);
            r8.n = r6.party_status.cid;
            r17.add(r8);
            r3.add(r8);
        L21:
            if (r14.b() == null) goto L26;
            Iterator<MemberWithStatus> r19 = r14.b().iterator();
        L24:
            if (r19.hasNext() == false) goto L26;
            MemberWithStatus r9 = r19.next();
            Long r10 = r9.party_status.uid;
            Intrinsics.checkNotNullExpressionValue(r10, "member.party_status.uid");
            com.yy.hiyo.channel.component.invite.base.b r11 = new com.yy.hiyo.channel.component.invite.base.b(r10.longValue(), y.b(r9.party_status), false);
            r11.n = r9.party_status.cid;
            r4.add(r11);
            r17.add(r11);
            goto L24
        L11:
            r2 = 0;
        L7:
            r1 = null;
            goto L8
        }
    }

    static {
        c = new a(null);
    }

    public i(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.e, com.yy.hiyo.channel.component.invite.online.data.f
    public void b(@Nullable r.d r4, @Nullable com.yy.appbase.common.e<h> r5) {
        m.l("PartyOnlineDataProvider", "fetchOnlineWithStatusData page:" + r4, new Object[0]);
        this.a.t3().l7(r4, new c(this, r5));
    }

    @Override // com.yy.hiyo.channel.component.invite.online.data.e, com.yy.hiyo.channel.component.invite.online.data.f
    public void c(@Nullable r.d r4, @Nullable com.yy.appbase.common.e<g> r5) {
        m.l("PartyOnlineDataProvider", "fetchOnlineData page:" + r4, new Object[0]);
        this.a.t3().a2(r4, new b(this, r5));
    }

    public final void k(@NotNull h r2, @Nullable com.yy.appbase.common.e<h> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r3 == null) goto L6;
        r3.onResult(r2);
        return;
    }
}
