package com.yy.hiyo.channel.plugins.radio.bubble;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.touchbubble.ClaimFreeGiftReq;
import net.ihago.money.api.touchbubble.ClaimFreeGiftRes;
import net.ihago.money.api.touchbubble.GetConfigReq;
import net.ihago.money.api.touchbubble.GetConfigRes;
import net.ihago.money.api.touchbubble.SendBubbleReq;
import net.ihago.money.api.touchbubble.SendBubbleRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<ClaimFreeGiftRes> {
        final /* synthetic */ Function2<ClaimFreeGiftRes, Long, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super ClaimFreeGiftRes, ? super Long, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ClaimFreeGiftRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ClaimFreeGiftRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            Function2<ClaimFreeGiftRes, Long, Unit> r6 = this.d;
            if (r6 == null) goto L6;
            r6.invoke(r2, Long.valueOf(r3));
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetConfigRes> {
        final /* synthetic */ Function1<GetConfigRes, Unit> d;
        final /* synthetic */ d f;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super GetConfigRes, Unit> r1, d r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(d r0, GetConfigRes r1) {
            o(r0, r1);
        }

        private static final void o(d r1, GetConfigRes r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$message");
            com.yy.base.utils.json.a.q(r1.g(), r2, GetConfigRes.class);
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
        public /* bridge */ /* synthetic */ void l(GetConfigRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void n(@NotNull final GetConfigRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            final d r4 = this.f;
            u.q(new e(r4, r2));
            Function1<GetConfigRes, Unit> r6 = this.d;
            if (r6 == null) goto L6;
            r6.invoke(r2);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.bubble.d$d, reason: collision with other inner class name */
    public static final class C1627d extends com.yy.hiyo.proto.callback.d<SendBubbleRes> {
        C1627d() {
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
        public long j() {
            return 0;
        }
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    public static /* synthetic */ void a(d r0, Function1 r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(Function1 r0, GetConfigRes r1) {
        f(r0, r1);
    }

    private static final void e(d r1, final Function1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final GetConfigRes r3 = (GetConfigRes) com.yy.base.utils.json.a.h(r1.g(), GetConfigRes.class);
        if (r3 == null) goto L6;
        u.W(new com.yy.hiyo.channel.plugins.radio.bubble.c(r2, r3));
        return;
    }

    private static final void f(Function1 r0, GetConfigRes r1) {
        if (r0 == null) goto L5;
        r0.invoke(r1);
        return;
    }

    public final void c(@Nullable Function2<? super ClaimFreeGiftRes, ? super Long, Unit> r4) {
        ClaimFreeGiftReq r0 = new ClaimFreeGiftReq.Builder().build();
        r.o().H(r0, new b(r4));
    }

    public final void d(@Nullable final Function1<? super GetConfigRes, Unit> r4) {
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        u.q(new com.yy.hiyo.channel.plugins.radio.bubble.b(this, r4));
        r.o().H(r0, new c(r4, this));
    }

    @NotNull
    public final String g() {
        return w1.H().getAbsolutePath() + "/channel/BubbleConfig.txt";
    }

    public final void h(int r2, int r3) {
        SendBubbleReq r4 = new SendBubbleReq.Builder().bubble_id(Integer.valueOf(r2)).times(Integer.valueOf(r3)).build();
        r.o().H(r4, new C1627d());
    }
}
