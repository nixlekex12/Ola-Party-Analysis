package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class FriendBroadcastVH$refreshRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ FriendBroadcastVH this$0;

    public static final class a implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c> {
        final /* synthetic */ FriendBroadcastVH a;

        a(FriendBroadcastVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            FriendBroadcastVH.I(this.a);
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r6) {
            if (ViewExtensionsKt.g(this.a.itemView) == false) goto L5;
            return;
        L5:
            int r0 = 0;
            if (r6 == null) goto L20;
            List<PublishedItem> r7 = r6.a();
            ArrayList r1 = new ArrayList();
            if (FriendBroadcastVH.D(this.a).size() > 3) goto L11;
            r1.addAll(FriendBroadcastVH.D(this.a));
        L10:
            FriendBroadcastVH.A(this.a, r7, r1);
            FriendBroadcastVH.H(this.a, r1);
        L21:
            FriendBroadcastVH.I(this.a);
            return;
        L11:
            int r2 = FriendBroadcastVH.C(this.a).findFirstCompletelyVisibleItemPosition();
            int r3 = FriendBroadcastVH.C(this.a).findLastCompletelyVisibleItemPosition();
            if (r2 < 0) goto L15;
            r0 = r2;
        L15:
            if (r0 > r3) goto L10;
        L16:
            r1.add(FriendBroadcastVH.D(this.a).get(r0 % FriendBroadcastVH.D(this.a).size()));
            if (r0 == r3) goto L10;
            r0 = r0 + 1;
            goto L16
        L20:
            com.yy.base.logger.m.l("FriendBroadcastVH", "refreshRunnable data is empty", new Object[0]);
            goto L21
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.friendbroadcast.data.c r1) {
            b(r1);
        }
    }

    FriendBroadcastVH$refreshRunnable$2(FriendBroadcastVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(FriendBroadcastVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(FriendBroadcastVH r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        FriendBroadcastVH.F(r9).c(new com.yy.hiyo.channel.module.recommend.friendbroadcast.data.b(0, 0, 0), new a(r9));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final FriendBroadcastVH r0 = this.this$0;
        return new f0(r0);
    }
}
