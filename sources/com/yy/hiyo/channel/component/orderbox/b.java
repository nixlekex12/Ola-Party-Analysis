package com.yy.hiyo.channel.component.orderbox;

import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.orderbox.FinishOrderReq;
import net.ihago.money.api.orderbox.FinishOrderRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class b implements v0.b {

    @NotNull
    private final com.yy.hiyo.channel.component.orderbox.a a;

    @NotNull
    private final j b;

    @NotNull
    private final Function1<b, Unit> c;
    private boolean d;

    @NotNull
    private final String f;

    public static final class a extends k<FinishOrderRes> {
        final /* synthetic */ b g;

        a(b r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((FinishOrderRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("FTChannel.OrderBox", "finishOrderBox fail " + r3 + ", " + r4, new Object[0]);
            ToastUtils.m(g.b, R.string.tips_unknown_error, 0);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((FinishOrderRes) r1, r2, r4);
        }

        public void x(@NotNull FinishOrderRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            m.l("FTChannel.OrderBox", "finishOrderBox success", new Object[0]);
            b.b(this.g, true);
            b.a(this.g).invoke(this.g);
            this.g.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull com.yy.hiyo.channel.component.orderbox.a r2, @NotNull j r3, @NotNull Function1<? super b, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "onFinish");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = r2.a();
    }

    public static final /* synthetic */ Function1 a(b r0) {
        return r0.c;
    }

    public static final /* synthetic */ void b(b r0, boolean r1) {
        r0.d = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
        w0.f(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
        w0.e(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void S(boolean r1) {
        w0.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
        return w0.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public void W(@Nullable BaseImMsg r7, int r8) {
        boolean r0 = r7 instanceof PureTextMsg;
        Long r1 = null;
        if (r0 == false) goto L5;
        PureTextMsg r2 = (PureTextMsg) r7;
    L6:
        if (r2 == null) goto L8;
        CharSequence r3 = r2.getMsgText();
    L9:
        String r4 = String.valueOf(r3);
        StringBuilder r5 = new StringBuilder();
        r5.append("onMsgStatuChanged ");
        if (r7 == null) goto L12;
        r1 = Long.valueOf(r7.getFrom());
    L12:
        r5.append(r1);
        r5.append(", ");
        r5.append(r8);
        r5.append(", ");
        r5.append(r4);
        m.b("FTChannel.OrderBox", r5.toString(), new Object[0]);
        if (this.d == false) goto L15;
        return;
    L15:
        if (r8 != 1) goto L24;
        if (r0 == true) goto L18;
        return;
    L18:
        if (((PureTextMsg) r7).getFrom() == com.yy.appbase.account.b.n()) goto L20;
        return;
    L20:
        if (p1.m(this.a.b(), r4) == false) goto L27;
        c();
        return;
    L27:
        return;
    L24:
        return;
    L8:
        r3 = null;
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void af(String r1, long r2) {
        w0.i(this, r1, r2);
    }

    public final void c() {
        m.l("FTChannel.OrderBox", "finishOrderBox begin", new Object[0]);
        FinishOrderReq r0 = new FinishOrderReq.Builder().sequence(Long.valueOf(System.nanoTime())).cid(this.a.a()).build();
        r.o().I(this.a.a(), r0, new a(this, "FTChannel.OrderBox.FinishOrder"));
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final void e() {
        m.l("FTChannel.OrderBox", "monitorMsg", new Object[0]);
        this.b.u3().n0(this);
    }

    public final void f() {
        this.b.u3().Fc(this);
    }

    public final void g() {
        m.l("FTChannel.OrderBox", "start", new Object[0]);
        e();
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void lg(String r1, String r2) {
        w0.c(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ boolean y(int r1) {
        return w0.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.v0.b
    public /* synthetic */ void ye(BaseImMsg r1) {
        w0.h(this, r1);
    }
}
