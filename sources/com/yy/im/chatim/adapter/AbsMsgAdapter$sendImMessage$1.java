package com.yy.im.chatim.adapter;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.s;
import ikxd.msg.ERet;
import ikxd.msg.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AbsMsgAdapter$sendImMessage$1 implements com.yy.hiyo.im.base.d<com.yy.im.protocol.a> {
    final /* synthetic */ ImMessageDBBean a;
    final /* synthetic */ AbsMsgAdapter b;
    final /* synthetic */ com.yy.hiyo.im.base.d<s> c;
    final /* synthetic */ m d;

    AbsMsgAdapter$sendImMessage$1(ImMessageDBBean r1, AbsMsgAdapter r2, com.yy.hiyo.im.base.d<s> r3, m r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static /* synthetic */ void c() {
        e();
    }

    public static final /* synthetic */ void d(String r0) {
        f(r0);
    }

    private static final void e() {
        ToastUtils.l(g.b, R.string.tips_im_length_exceeds_limit);
    }

    private static final void f(String r2) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_BANNED_DIALOG;
        r0.obj = r2;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.im.base.d
    public void a(long r6, @Nullable final String r8) {
        this.b.i(this.a, 1);
        com.yy.hiyo.im.base.d<s> r1 = this.c;
        if (r1 == null) goto L6;
        r1.a(r6, r8);
    L6:
        if (r6 != 2007) goto L9;
        u.W(new a());
        return;
    L9:
        if (r6 != ERet.kRetSensitiveWord.getValue()) goto L12;
        AbsMsgAdapter.d(this.b, this.d.l());
        return;
    L12:
        if (r6 != ERet.kRetLimitSendMsg.getValue()) goto L18;
        if (CommonExtensionsKt.k(r8) == false) goto L16;
        com.yy.hiyo.report.base.a r7 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        String r9 = x0.k(R.string.tips_function_banned_vip);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_function_banned_vip)");
        r7.ME(r9, new AbsMsgAdapter$sendImMessage$1$onFailed$2(r8));
        return;
    L16:
        f(r8);
        return;
    L18:
        if (r6 != ERet.kRetLimitSendSys.getValue()) goto L22;
        Context r10 = g.b;
        int r11 = R.string.tips_im_banned;
    L20:
        ToastUtils.l(r10, r11);
        return;
    L22:
        if (r6 != ERet.kRetSessionExpired.getValue()) goto L25;
        r10 = g.b;
        r11 = R.string.tip_im_send_fail_session_expired;
        goto L20
    L25:
        if (r6 != ERet.kRetNoReplySendCountLimit.getValue()) goto L34;
        JSONObject r2 = new JSONObject(r8);     // Catch: Exception -> L32
        if (r2.has("limit_count") == false) goto L30;
        ToastUtils.n(g.b, x0.l(R.string.tips_im_no_reply_end_limit_num, new Object[]{Integer.valueOf(r2.optInt("limit_count"))}));     // Catch: Exception -> L32
    L42:
        return;
    L30:
        ToastUtils.l(g.b, R.string.tips_im_no_reply_end_limit);     // Catch: Exception -> L32
    L32:
        ToastUtils.l(g.b, R.string.tips_im_no_reply_end_limit);
        com.yy.base.logger.m.d("AbsSendMsgAdapter", "kRetNoReplySendCountLimit json exception:" + r8, new Object[0]);
        return;
    L34:
        if (r6 != 3001) goto L37;
        r10 = g.b;
        r11 = R.string.tip_im_black_limit;
        goto L20
    L37:
        if (r6 != ERet.kRetSensitiveWordNoWarn.getValue()) goto L52;
        ImMessageDBBean r12 = this.a;
        if (r12 == null) goto L53;
        this.b.i(r12, 4);
        return;
    L53:
        return;
    }

    @Override // com.yy.hiyo.im.base.d
    public /* bridge */ /* synthetic */ void b(com.yy.im.protocol.a r1) {
        g(r1);
    }

    public void g(@Nullable com.yy.im.protocol.a r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.d() != Uri.kUriSendMsgRes) goto L13;
        ImMessageDBBean r0 = this.a;
        if (r0 == null) goto L9;
        r0.setSendTime(r6.b());
        this.a.setMsgId(p1.P(r6.a()));
        this.a.setUuid(r6.e());
        this.b.i(this.a, 0);
    L9:
        if (this.c == null) goto L14;
        s r1 = new s(r6.a(), r6.c(), r6.b());
        this.c.b(r1);
        return;
    L14:
        return;
    }
}
