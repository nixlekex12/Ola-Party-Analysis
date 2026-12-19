package com.yy.hiyo.channel.component.profile.profilecard.voiceroom;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.GetUserBeansInfoReq;
import net.ihago.money.api.anchorlevel.GetUserBeansInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    public static final class a extends com.yy.hiyo.proto.callback.k<GetUserBeansInfoRes> {
        final /* synthetic */ kotlin.jvm.functions.o<Boolean, Long, Boolean, Long, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.jvm.functions.o<? super Boolean, ? super Long, ? super Boolean, ? super Long, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserBeansInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            kotlin.jvm.functions.o<Boolean, Long, Boolean, Long, Unit> r5 = this.g;
            Boolean r6 = Boolean.FALSE;
            r5.invoke(r6, 0L, r6, 0L);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserBeansInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserBeansInfoRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            super.w(r8, r9, r11);
            if (q(r9) == false) goto L13;
            kotlin.jvm.functions.o<Boolean, Long, Boolean, Long, Unit> r10 = this.g;
            Long r0 = r8.history_beans;
            Intrinsics.checkNotNullExpressionValue(r0, "res.history_beans");
            boolean r2 = true;
            if (r0.longValue() <= 0) goto L7;
            boolean r1 = true;
        L8:
            Boolean r3 = Boolean.valueOf(r1);
            Long r4 = r8.available_beans;
            Intrinsics.checkNotNullExpressionValue(r4, "res.available_beans");
            Long r5 = r8.history_super_bean;
            Intrinsics.checkNotNullExpressionValue(r5, "res.history_super_bean");
            if (r5.longValue() > 0) goto L12;
            r2 = false;
        L12:
            Boolean r12 = Boolean.valueOf(r2);
            Long r13 = r8.available_super_bean;
            Intrinsics.checkNotNullExpressionValue(r13, "res.available_super_bean");
            r10.invoke(r3, r4, r12, r13);
            return;
        L7:
            r1 = false;
            goto L8
        L13:
            kotlin.jvm.functions.o<Boolean, Long, Boolean, Long, Unit> r14 = this.g;
            Boolean r15 = Boolean.FALSE;
            r14.invoke(r15, 0L, r15, 0L);
        }
    }

    public c() {
    }

    public final void a(@NotNull String r4, @NotNull kotlin.jvm.functions.o<? super Boolean, ? super Long, ? super Boolean, ? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "next");
        GetUserBeansInfoReq r0 = new GetUserBeansInfoReq.Builder().sequence(Long.valueOf(System.nanoTime())).build();
        com.yy.hiyo.proto.r.o().I(r4, r0, new a(r5));
    }
}
