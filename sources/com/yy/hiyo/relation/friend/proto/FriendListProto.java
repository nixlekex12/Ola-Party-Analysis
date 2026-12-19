package com.yy.hiyo.relation.friend.proto;

import com.yy.appbase.account.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.relation.friend.data.FriendListRepository;
import com.yy.hiyo.relation.friend.data.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FriendListProto {

    @NotNull
    private final FriendListRepository a;

    public static final class a implements com.yy.hiyo.relation.base.data.a<h> {
        final /* synthetic */ FriendListProto a;
        final /* synthetic */ boolean b;

        a(FriendListProto r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.relation.base.data.a
        public /* bridge */ /* synthetic */ void a(h r1) {
            b(r1);
        }

        public void b(@Nullable h r9) {
            if (r9 == null) goto L4;
            long r0 = r9.c();
        L5:
            long r4 = r0;
            StringBuilder r1 = new StringBuilder();
            r1.append("reqFriendList onFinish version: ");
            r1.append(r4);
            r1.append(", ");
            if (r9 == null) goto L10;
            List<Long> r2 = r9.f();
            if (r2 == null) goto L10;
            Integer r3 = Integer.valueOf(r2.size());
        L11:
            r1.append(r3);
            m.l("FriendListProto", r1.toString(), new Object[0]);
            if (r9 == null) goto L16;
            List<Long> r5 = r9.d();
            if (r5 == null) goto L16;
            int r6 = r5.size();
        L17:
            FriendListProto.b(this.a, this.b, r4, r6, r9);
            return;
        L16:
            r6 = 0;
        L10:
            r3 = null;
            goto L11
        L4:
            r0 = -1;
            goto L5
        }
    }

    public FriendListProto(@NotNull FriendListRepository r2) {
        Intrinsics.checkNotNullParameter(r2, "repository");
        this.a = r2;
    }

    public static final /* synthetic */ FriendListRepository a(FriendListProto r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(FriendListProto r0, boolean r1, long r2, int r4, h r5) {
        r0.f(r1, r2, r4, r5);
    }

    public static final /* synthetic */ void c(FriendListProto r0, long r1) {
        r0.g(r1);
    }

    private final long d() {
        return ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Sz(b.n()).d();
    }

    private final void f(final boolean r14, final long r15, final int r17, final h r18) {
        if (r14 == false) goto L4;
        long r0 = d();
    L5:
        long r7 = r0;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).h9(b.n(), r15, r7, new FriendListProto$reqFriendList$2(r18, r14, r17, r15, this), FriendListProto$reqFriendList$3.INSTANCE);
        return;
    L4:
        r0 = -1;
        goto L5
    }

    private final void g(long r4) {
        ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Sz(b.n()).g(r4);
    }

    public final void e(boolean r3) {
        this.a.I(new a(this, r3));
    }
}
