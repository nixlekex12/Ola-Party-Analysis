package com.yy.hiyo.tools.revenue.diypush;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.SendDIYPushReq;
import net.ihago.channel.srv.mgr.SendDIYPushRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class DiyPushPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @Nullable
    private g h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.cbase.module.radio.push.a {
        final /* synthetic */ DiyPushPresenter a;

        b(DiyPushPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.module.radio.push.a
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            DiyPushPresenter.jf(this.a, r2);
        }
    }

    public static final class c extends k<SendDIYPushRes> {
        final /* synthetic */ DiyPushPresenter g;

        c(DiyPushPresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendDIYPushRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            m.d("DiyPushPresenter", "sendDiyPushMessage:" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendDIYPushRes) r1, r2, r4);
        }

        public void x(@NotNull SendDIYPushRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == true) goto L8;
            m.d("DiyPushPresenter", "sendDiyPushMessage:" + r5, new Object[0]);
            if (((int) r2.result.errcode.longValue()) != ECode.SENSITIVE.getValue()) goto L9;
            ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) this.g.getMvpContext()).getContext(), R.string.radio_live_diy_push_error_text, 0);
            return;
        L9:
            return;
        }
    }

    static {
        i = new a(null);
    }

    public DiyPushPresenter() {
    }

    public static final /* synthetic */ void jf(DiyPushPresenter r0, String r1) {
        r0.lf(r1);
    }

    private final void lf(String r4) {
        SendDIYPushReq r5 = new SendDIYPushReq.Builder().text(r4).cid(e()).build();
        r.o().N(e(), r5, new c(this));
    }

    public final void kf() {
        if (this.h != null) goto L9;
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L9;
        FragmentActivity r1 = r0.getContext();
        if (r1 == null) goto L9;
        this.h = new g(r1, new b(this));
    L9:
        g r2 = this.h;
        if (r2 == null) goto L13;
        r2.r0(ef());
        return;
    }
}
