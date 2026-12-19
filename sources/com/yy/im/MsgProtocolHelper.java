package com.yy.im;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.base.q;
import com.yy.hiyo.im.v;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.msg.AckMsgReq;
import ikxd.msg.ERet;
import ikxd.msg.IM;
import ikxd.msg.PullMsgReq;
import ikxd.msg.SendMsgReq;
import ikxd.msg.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final enum MsgProtocolHelper extends Enum<MsgProtocolHelper> {
    private static final /* synthetic */ MsgProtocolHelper[] $VALUES = null;
    public static final MsgProtocolHelper Instance = null;

    class a extends com.yy.hiyo.proto.callback.d<IM> {
        final /* synthetic */ com.yy.hiyo.im.base.d d;
        final /* synthetic */ boolean f;
        final /* synthetic */ MsgProtocolHelper g;

        a(MsgProtocolHelper r1, com.yy.hiyo.im.base.d r2, boolean r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IM) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            com.yy.hiyo.im.base.d r6 = this.d;
            if (r6 == null) goto L6;
            r6.a(r5, r4);
        L6:
            if (r5 != 4000) goto L8;
        L17:
            return false;
        L8:
            if (r5 == 4004) goto L17;
            if (r5 == 4002) goto L17;
            if (r5 != 4901) goto L16;
            return false;
        L16:
            return this.f;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.hiyo.im.base.d r5 = this.d;
            if (r5 == null) goto L6;
            r5.a(-10000, "超時错误");
        L6:
            return this.f;
        }

        public void m(@Nullable IM r8) {
            if (r8 == null) goto L22;
            Header r2 = r8.header;
            if (r2 == null) goto L22;
            com.yy.base.featurelog.d.b("FTMessage", "消息发送:" + r.o().p(com.yy.base.utils.r.p(r2.code)), new Object[0]);
            if (r2.code.longValue() != 0) goto L10;
        L18:
            com.yy.hiyo.im.base.d r0 = this.d;
            if (r0 == null) goto L26;
            r0.b(r8);
            return;
        L26:
            return;
        L10:
            if (r2.code.longValue() == ERet.kRetAIIllegalImage.getValue()) goto L18;
            if (r2.code.longValue() != 7) goto L15;
            com.yy.appbase.ui.toast.h.i(x0.k(R.string.tip_im_server_overloaded), 0, x0.b(R.color.error_toast_bg), false);
        L15:
            com.yy.hiyo.im.base.d r9 = this.d;
            if (r9 == null) goto L24;
            r9.a(r2.code.longValue(), r.o().p(com.yy.base.utils.r.p(r2.code)));
            return;
        L24:
            return;
        L22:
            com.yy.base.featurelog.d.a("FTMessage", "转换Header出错:", new Object[0]);
        }
    }

    static {
        MsgProtocolHelper r0 = new MsgProtocolHelper("Instance", 0);
        Instance = r0;
        $VALUES = new MsgProtocolHelper[]{r0};
    }

    private MsgProtocolHelper(String r1, int r2) {
        super(r1, r2);
    }

    public static MsgProtocolHelper valueOf(String r1) {
        return (MsgProtocolHelper) Enum.valueOf(MsgProtocolHelper.class, r1);
    }

    public static MsgProtocolHelper[] values() {
        return (MsgProtocolHelper[]) $VALUES.clone();
    }

    public IM initAckMsgReq(List<String> r2, Header r3) {
        AckMsgReq.Builder r0 = new AckMsgReq.Builder();
        r0.seqs(r2);
        AckMsgReq r4 = r0.front(Boolean.TRUE).build();
        return new IM.Builder().header(r3).uri(Uri.kUriAckMsgReq).ack_msg_req(r4).build();
    }

    public IM initMsgReq(m r3) {
        return initMsgReq(r3, System.currentTimeMillis());
    }

    public IM initMsgReq(m r7, long r8) {
        Header r0 = r.o().l("ikxd_msg_d");
        SendMsgReq.Builder r1 = new SendMsgReq.Builder().msg_type(Long.valueOf(r7.e())).msg_innertype(Long.valueOf(r7.c()));
        if (TextUtils.isEmpty(r7.j()) == false) goto L5;
        String r2 = v.e(r7.b(), r7.l());
    L6:
        IM r3 = new IM.Builder().header(r0).uri(Uri.kUriSendMsgReq).send_msg_req(r1.session_id(r2).msg(r7.d()).seq("" + r8).push_title(r7.h()).nopush(Boolean.valueOf(r7.n())).push_content(r7.f()).push_payload(r7.g()).build()).build();
        com.yy.base.featurelog.d.b("FTMessage", "sendMessage:%s ts:%s", new Object[]{r7.d(), Long.valueOf(r8)});
        return r3;
    L5:
        r2 = r7.j();
        goto L6
    }

    public IM initPullMsgReq(long r3) {
        List<String> r0 = q.c();
        if (r0 != null) goto L5;
        ArrayList r1 = new ArrayList();
    L6:
        PullMsgReq r4 = new PullMsgReq.Builder().tags(r1).pull_type(Long.valueOf(r3)).build();
        Header r5 = r.o().l("ikxd_msg_d");
        return new IM.Builder().header(r5).uri(Uri.kUriPullMsgReq).pull_msg_req(r4).build();
    L5:
        r1 = new ArrayList(r0);
        goto L6
    }

    public void sendRequest(IM r3, com.yy.hiyo.im.base.d<IM> r4, boolean r5) {
        r.o().G(r3, new a(this, r4, r5));
    }
}
