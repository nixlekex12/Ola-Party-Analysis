package com.yy.hiyo.relation.addfriend.detail;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.addrlist.EFriendTypes;
import net.ihago.base.srv.addrlist.GetReccFriendsReq;
import net.ihago.base.srv.addrlist.GetReccFriendsRsp;
import net.ihago.base.srv.addrlist.ReccUsers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final a b = null;

    @NotNull
    private final t<List<com.yy.hiyo.relation.addfriend.detail.bean.a>> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetReccFriendsRsp> {
        final /* synthetic */ int g;
        final /* synthetic */ d h;

        b(int r1, d r2) {
            this.g = r1;
            this.h = r2;
            super("GetReccFriendsRsp");
        }

        private static final void A(GetReccFriendsRsp r3, List r4) {
            Intrinsics.checkNotNullParameter(r3, "$data");
            Intrinsics.checkNotNullParameter(r4, "$friendList");
            List<ReccUsers> r5 = r3.users;
            if (r5 == null) goto L8;
            Iterator<T> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L10;
            ReccUsers r0 = (ReccUsers) r6.next();
            com.yy.hiyo.relation.addfriend.detail.bean.a.C2276a r1 = com.yy.hiyo.relation.addfriend.detail.bean.a.f;
            Intrinsics.checkNotNullExpressionValue(r0, "reccUsers");
            r4.add(r1.a(r0));
            goto L6
        L10:
            return;
        }

        private static final void B(d r1, List r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$friendList");
            r1.a().q(r2);
        }

        public static /* synthetic */ void x(d r0, List r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(GetReccFriendsRsp r0, List r1) {
            A(r0, r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            z((GetReccFriendsRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("NewAddFriendDetailModel", "onError reason=" + r3 + ", code=" + r4, new Object[0]);
            this.h.a().n(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            z((GetReccFriendsRsp) r1, r2, r4);
        }

        public void z(@NotNull final GetReccFriendsRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L10;
            StringBuilder r4 = new StringBuilder();
            r4.append("getReccFriends ");
            r4.append(this.g);
            r4.append(", ");
            List<ReccUsers> r6 = r2.users;
            if (r6 == null) goto L7;
            int r7 = r6.size();
        L8:
            r4.append(r7);
            m.l("NewAddFriendDetailModel", r4.toString(), new Object[0]);
            final ArrayList r8 = new ArrayList();
            Runnable r9 = new e(r2, r8);
            final d r10 = this.h;
            u.t(r9, new f(r10, r8));
            return;
        L7:
            r7 = 0;
            goto L8
        }
    }

    static {
        b = new a(null);
    }

    public d() {
        this.a = new t();
    }

    @NotNull
    public final t<List<com.yy.hiyo.relation.addfriend.detail.bean.a>> a() {
        return this.a;
    }

    public final void b(int r4) {
        GetReccFriendsReq r0 = new GetReccFriendsReq.Builder().type(EFriendTypes.fromValue(r4)).build();
        r.o().M(r0, new b(r4, this));
    }
}
