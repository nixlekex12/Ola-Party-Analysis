package com.yy.im.chatim.adapter;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.s;
import com.yy.im.MsgProtocolHelper;
import com.yy.weight.extensions.k;
import ikxd.msg.IM;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoiceMsgAdapter extends AbsMsgAdapter {

    @NotNull
    public static final a d = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ VoiceMsgAdapter a;
        final /* synthetic */ ImMessageDBBean b;
        final /* synthetic */ m c;
        final /* synthetic */ com.yy.hiyo.im.base.d d;

        public b(VoiceMsgAdapter r1, ImMessageDBBean r2, m r3, com.yy.hiyo.im.base.d r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b(this.b);
            m r0 = this.c;
            if (r0 == null) goto L6;
            IM r1 = MsgProtocolHelper.Instance.initMsgReq(r0);
            VoiceMsgAdapter r2 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "messageBytes");
            r2.h(r1, this.c, this.b, this.d);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public VoiceMsgAdapter(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        super(r2, r3);
    }

    @Override // com.yy.im.chatim.adapter.AbsMsgAdapter, com.yy.im.chatim.inter.b
    public void c(@Nullable final m r3, @Nullable final ImMessageDBBean r4, @Nullable com.yy.hiyo.im.base.d<s> r5) {
        if (u.O() == false) goto L5;
        u.S(new b(this, r4, r3, r5));
    L8:
        k.w(this, new VoiceMsgAdapter$sendOldIMToDbMsg$2(this, r3, r4));
        return;
    L5:
        b(r4);
        if (r3 == null) goto L8;
        IM r0 = MsgProtocolHelper.Instance.initMsgReq(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "messageBytes");
        h(r0, r3, r4, r5);
        goto L8
    }
}
