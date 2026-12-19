package com.yy.im.chatim.adapter;

import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.s;
import com.yy.im.MsgProtocolHelper;
import com.yy.weight.extensions.k;
import ikxd.msg.IM;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class AbsMsgAdapter implements com.yy.im.chatim.inter.b, com.yy.im.chatim.inter.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.im.chatim.e a;

    @NotNull
    private final List<com.yy.hiyo.im.base.e> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ AbsMsgAdapter b;
        final /* synthetic */ com.yy.hiyo.im.base.d c;

        public b(m r1, AbsMsgAdapter r2, com.yy.hiyo.im.base.d r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IM r0 = MsgProtocolHelper.Instance.initMsgReq(this.a);
            AbsMsgAdapter r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r0, "messageBytes");
            r1.h(r0, this.a, null, this.c);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ AbsMsgAdapter a;
        final /* synthetic */ ImMessageDBBean b;
        final /* synthetic */ m c;
        final /* synthetic */ com.yy.hiyo.im.base.d d;

        public c(AbsMsgAdapter r1, ImMessageDBBean r2, m r3, com.yy.hiyo.im.base.d r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.g(this.b);
            this.a.b(this.b);
            m r0 = this.c;
            if (r0 == null) goto L6;
            IM r1 = MsgProtocolHelper.Instance.initMsgReq(r0);
            AbsMsgAdapter r2 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "messageBytes");
            r2.h(r1, this.c, this.b, this.d);
            return;
        }
    }

    static {
        c = new a(null);
    }

    public AbsMsgAdapter(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ void d(AbsMsgAdapter r0, long r1) {
        r0.e(r1);
    }

    private final void e(long r4) {
        com.yy.im.model.a r5 = com.yy.im.module.room.utils.b.k(x0.k(R.string.tips_im_sensitive_word), r4);
        r5.a.setContentType(13);
        b(r5.a);
        z.i().l(new y(com.yy.im.msg.b.K, r.r(new ImMessageDBBean[]{r5.a})));
    }

    @Override // com.yy.im.chatim.inter.b
    public void a(@NotNull m r3, @Nullable com.yy.hiyo.im.base.d<s> r4) {
        Intrinsics.checkNotNullParameter(r3, "imMsgResParam");
        if (u.O() == false) goto L5;
        u.S(new b(r3, this, r4));
        return;
    L5:
        IM r0 = MsgProtocolHelper.Instance.initMsgReq(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "messageBytes");
        h(r0, r3, null, r4);
    }

    @Override // com.yy.im.chatim.inter.a
    public void b(@Nullable ImMessageDBBean r3) {
        if (r3 != null) goto L5;
        com.yy.base.logger.m.d("AbsSendMsgAdapter", "addMessageToDb error, message is null", new Object[0]);
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L14;
        j r2 = r1.Pk(ImMessageDBBean.class);
        if (r2 == null) goto L15;
        r2.U(r3, true);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.im.chatim.inter.b
    public void c(@Nullable final m r3, @Nullable final ImMessageDBBean r4, @Nullable com.yy.hiyo.im.base.d<s> r5) {
        if (u.O() == false) goto L5;
        u.S(new c(this, r4, r3, r5));
    L8:
        k.w(this, new AbsMsgAdapter$sendOldIMToDbMsg$2(this, r3, r4));
        return;
    L5:
        g(r4);
        b(r4);
        if (r3 == null) goto L8;
        IM r0 = MsgProtocolHelper.Instance.initMsgReq(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "messageBytes");
        h(r0, r3, r4, r5);
        goto L8
    }

    @NotNull
    protected final List<com.yy.hiyo.im.base.e> f() {
        return this.b;
    }

    public void g(@Nullable final ImMessageDBBean r3) {
        if (r3 != null) goto L5;
        com.yy.base.logger.m.d("AbsSendMsgAdapter", "notifyNewMessage error, message is null", new Object[0]);
        return;
    L5:
        k.w(this, new AbsMsgAdapter$notifyNewMessage$1(r3));
    }

    public final void h(@NotNull IM r3, @NotNull m r4, @Nullable ImMessageDBBean r5, @Nullable com.yy.hiyo.im.base.d<s> r6) {
        Intrinsics.checkNotNullParameter(r3, "messageBytes");
        Intrinsics.checkNotNullParameter(r4, "msgParm");
        this.a.a(r3, r4, new AbsMsgAdapter$sendImMessage$1(r5, this, r6, r4));
    }

    public void i(@Nullable final ImMessageDBBean r2, int r3) {
        if (r2 != null) goto L5;
        com.yy.base.logger.m.d("AbsSendMsgAdapter", "updateMessage error, message is null", new Object[0]);
        return;
    L5:
        r2.setStatus(r3);
        b(r2);
        k.w(this, new AbsMsgAdapter$updateMessage$1(r2));
    }
}
