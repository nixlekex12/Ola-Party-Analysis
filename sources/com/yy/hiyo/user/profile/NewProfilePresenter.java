package com.yy.hiyo.user.profile;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.online.srv.online.GetOnlineStatusReq;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.room.srv.follow.GetCommonFollowListReq;
import net.ihago.room.srv.follow.GetCommonFollowListRes;
import net.ihago.room.srv.follow.GetSecondaryRelationReq;
import net.ihago.room.srv.follow.GetSecondaryRelationRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewProfilePresenter {

    @NotNull
    private final androidx.lifecycle.t<GetSecondaryRelationRes> a;

    @NotNull
    private final androidx.lifecycle.t<GetOnlineStatusRes> b;

    public static final class a extends com.yy.hiyo.proto.callback.k<GetOnlineStatusRes> {
        final /* synthetic */ NewProfilePresenter g;

        a(NewProfilePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOnlineStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOnlineStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetOnlineStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L6;
            this.g.a().q(r2);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetSecondaryRelationRes> {
        final /* synthetic */ NewProfilePresenter g;

        b(NewProfilePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSecondaryRelationRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSecondaryRelationRes) r1, r2, r4);
        }

        public void x(@NotNull GetSecondaryRelationRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L6;
            this.g.e().q(r2);
            return;
        }
    }

    public NewProfilePresenter() {
        this.a = new androidx.lifecycle.t();
        this.b = new androidx.lifecycle.t();
    }

    @NotNull
    public final androidx.lifecycle.t<GetOnlineStatusRes> a() {
        return this.b;
    }

    @NotNull
    public final androidx.lifecycle.t<GetOnlineStatusRes> b(long r3) {
        com.yy.hiyo.proto.r.o().H(new GetOnlineStatusReq.Builder().uids(kotlin.collections.r.r(new Long[]{Long.valueOf(r3)})).build(), new a(this));
        return this.b;
    }

    public final void c(long r2, long r4, @Nullable final com.yy.appbase.callback.b<GetCommonFollowListRes> r6) {
        GetCommonFollowListReq r3 = new GetCommonFollowListReq.Builder().uid(Long.valueOf(r2)).target(Long.valueOf(r4)).build();
        com.yy.hiyo.proto.p0.a r5 = com.yy.hiyo.proto.p0.a;
        Object r7 = net.ihago.room.srv.follow.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r7, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r3, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.srv.follow.b) ((com.yy.hiyo.proto.l) r7)).b(r3).a().a(new NewProfilePresenter$getCommonFollow$1(r6)).a(new NewProfilePresenter$getCommonFollow$2(r6));
    }

    @NotNull
    public final androidx.lifecycle.t<GetSecondaryRelationRes> d(long r2, long r4) {
        GetSecondaryRelationReq.Builder r3 = new GetSecondaryRelationReq.Builder().uid(Long.valueOf(r2)).target(Long.valueOf(r4));
        com.yy.hiyo.proto.r.o().H(r3.build(), new b(this));
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<GetSecondaryRelationRes> e() {
        return this.a;
    }
}
