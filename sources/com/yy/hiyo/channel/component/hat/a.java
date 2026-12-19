package com.yy.hiyo.channel.component.hat;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilege.GetHatCfgReq;
import net.ihago.money.api.privilege.GetHatCfgRes;
import net.ihago.money.api.privilege.GetRoomSeatHatsReq;
import net.ihago.money.api.privilege.GetRoomSeatHatsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1291a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.hat.a$a, reason: collision with other inner class name */
    public static final class C1291a {
        private C1291a() {
        }

        public /* synthetic */ C1291a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<GetHatCfgRes> {
        final /* synthetic */ Function1<GetHatCfgRes, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super GetHatCfgRes, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetHatCfgRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetHatCfgRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (r.u(r3) == false) goto L6;
            this.d.invoke(r2);
            return;
        }
    }

    public static final class c extends d<GetRoomSeatHatsRes> {
        final /* synthetic */ Function1<GetRoomSeatHatsRes, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super GetRoomSeatHatsRes, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRoomSeatHatsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetRoomSeatHatsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            this.d.invoke(r2);
        L5:
            m.l("HatDataModel", "code " + r3 + " msgTip" + r5, new Object[0]);
        }
    }

    static {
        a = new C1291a(null);
    }

    public a() {
    }

    public final void a(@NotNull String r3, @NotNull Function1<? super GetHatCfgRes, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "version");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetHatCfgReq r5 = new GetHatCfgReq.Builder().version(r3).build();
        r.o().H(r5, new b(r4));
    }

    public final void b(@NotNull List<Long> r2, @NotNull String r3, @NotNull Function1<? super GetRoomSeatHatsRes, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "uids");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetRoomSeatHatsReq r5 = new GetRoomSeatHatsReq.Builder().uid(r2).cid(r3).build();
        r.o().H(r5, new c(r4));
    }
}
