package com.yy.hiyo.relation.addfriend;

import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.addrlist.AddrNotify;
import net.ihago.base.srv.addrlist.EAddrNotifyUri;
import net.ihago.base.srv.addrlist.RedNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends com.yy.framework.core.k implements com.yy.hiyo.relation.base.addfriend.c {

    @NotNull
    public static final C2275a g = null;

    @NotNull
    private List<com.yy.hiyo.relation.base.addfriend.d> a;

    @NotNull
    private com.yy.hiyo.relation.base.addfriend.b b;

    @Nullable
    private g c;
    private boolean d;

    @NotNull
    private final b f;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.addfriend.a$a, reason: collision with other inner class name */
    public static final class C2275a {
        private C2275a() {
        }

        public /* synthetic */ C2275a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<AddrNotify> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull AddrNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            if (r13.uri != EAddrNotifyUri.kAddrUriRedPoint) goto L8;
            m.l("AddFriendService", "kAddrUriRedPoint", new Object[0]);
            RedNotify r14 = r13.red;
            if (r14 == null) goto L9;
            a r1 = this.a;
            m.l("AddFriendService", "kAddrUriRedPoint " + r14.all_count + ' ' + r14.phone_count + ' ' + r14.fb_count + ' ' + r14.zalo_count, new Object[0]);
            Long r0 = r14.all_count;
            Intrinsics.checkNotNullExpressionValue(r0, "it.all_count");
            long r4 = r0.longValue();
            Long r2 = r14.phone_count;
            Intrinsics.checkNotNullExpressionValue(r2, "it.phone_count");
            long r6 = r2.longValue();
            Long r3 = r14.fb_count;
            Intrinsics.checkNotNullExpressionValue(r3, "it.fb_count");
            long r8 = r3.longValue();
            Long r15 = r14.zalo_count;
            Intrinsics.checkNotNullExpressionValue(r15, "it.zalo_count");
            r1.wO(r4, r6, r8, r15.longValue());
            a.tO(r1);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.base.srv.addrlist";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AddrNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.relation.addfriend.b {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.addfriend.b
        public void a(@NotNull com.yy.hiyo.relation.base.addfriend.b r13) {
            Intrinsics.checkNotNullParameter(r13, "bean");
            m.l("AddFriendService", "requestConcatRedPoint " + r13.a() + ' ' + r13.c() + ' ' + r13.b() + ' ' + r13.d(), new Object[0]);
            this.a.wO(r13.a(), r13.c(), r13.b(), r13.d());
            a.tO(this.a);
        }
    }

    static {
        g = new C2275a(null);
    }

    public a(@NotNull com.yy.framework.core.m r12) {
        Intrinsics.checkNotNullParameter(r12, "env");
        super(r12);
        this.a = new ArrayList();
        this.b = new com.yy.hiyo.relation.base.addfriend.b(0, 0, 0, 0, 15, null);
        this.f = new b(this);
    }

    private final void m() {
        r.o().B(this.f);
    }

    public static final /* synthetic */ void tO(a r0) {
        r0.uO();
    }

    private final void uO() {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.relation.base.addfriend.d) r0.next()).b6(this.b);
        goto L4
    }

    private final void vO() {
        if (this.c != null) goto L5;
        this.c = new g();
    L5:
        g r0 = this.c;
        if (r0 == null) goto L9;
        r0.a(new c(this));
        return;
    }

    @Override // com.yy.hiyo.relation.base.addfriend.c
    public void H9(int r8) {
        if (r8 != 1) goto L5;
        com.yy.hiyo.relation.base.addfriend.b r9 = this.b;
        r9.e(r9.a() - r9.c());
        r9.g(0);
    L12:
        com.yy.hiyo.relation.base.addfriend.b r10 = this.b;
        if (r10 == null) goto L15;
        m.l("AddFriendService", "resetRedPoint " + r10.a() + ' ' + r10.c() + ' ' + r10.b() + ' ' + r10.d(), new Object[0]);
    L15:
        uO();
        return;
    L5:
        if (r8 != 2) goto L7;
        com.yy.hiyo.relation.base.addfriend.b r11 = this.b;
        r11.e(r11.a() - r11.b());
        r11.f(0);
        goto L12
    L7:
        if (r8 != 3) goto L12;
        com.yy.hiyo.relation.base.addfriend.b r12 = this.b;
        r12.e(r12.a() - r12.d());
        r12.h(0);
        goto L12
    }

    @Override // com.yy.hiyo.relation.base.addfriend.c
    public void er(@NotNull com.yy.hiyo.relation.base.addfriend.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }

    @Override // com.yy.hiyo.relation.base.addfriend.c
    public void g2() {
        if (this.d == true) goto L5;
        m();
        vO();
        this.d = true;
        return;
    L5:
        uO();
    }

    public void wO(long r2, long r4, long r6, long r8) {
        this.b.e(r2);
        this.b.g(r4);
        this.b.f(r6);
        this.b.h(r8);
    }

    @Override // com.yy.hiyo.relation.base.addfriend.c
    public void x7(@NotNull com.yy.hiyo.relation.base.addfriend.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.remove(r2);
    }
}
