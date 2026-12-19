package com.yy.hiyo.relation.addfriend;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.addrlist.GetConcatRedPointReq;
import net.ihago.base.srv.addrlist.GetConcatRedPointRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetConcatRedPointRsp> {
        final /* synthetic */ com.yy.hiyo.relation.addfriend.b g;

        b(com.yy.hiyo.relation.addfriend.b r1) {
            this.g = r1;
            super("GetConcatRedPointRsp");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetConcatRedPointRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("NewAddFriendDetailModel", "onError reason=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetConcatRedPointRsp) r1, r2, r4);
        }

        public void x(@NotNull GetConcatRedPointRsp r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
            super.w(r10, r11, r13);
            m.l("NewAddFriendDetailModel", "onResponse msg=" + r13 + ", code=" + r11, new Object[0]);
            if (r.u(r11) == false) goto L6;
            com.yy.hiyo.relation.addfriend.b r12 = this.g;
            Long r14 = r10.all_count;
            Intrinsics.checkNotNullExpressionValue(r14, "data.all_count");
            long r1 = r14.longValue();
            Long r15 = r10.phone_count;
            Intrinsics.checkNotNullExpressionValue(r15, "data.phone_count");
            long r3 = r15.longValue();
            Long r16 = r10.fb_count;
            Intrinsics.checkNotNullExpressionValue(r16, "data.fb_count");
            long r5 = r16.longValue();
            Long r17 = r10.zalo_count;
            Intrinsics.checkNotNullExpressionValue(r17, "data.zalo_count");
            r12.a(new com.yy.hiyo.relation.base.addfriend.b(r1, r3, r5, r17.longValue()));
            return;
        }
    }

    static {
        a = new a(null);
    }

    public g() {
    }

    public final void a(@NotNull com.yy.hiyo.relation.addfriend.b r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetConcatRedPointReq r0 = new GetConcatRedPointReq.Builder().build();
        r.o().M(r0, new b(r4));
    }
}
