package com.yy.hiyo.channel.service.media;

import biz.MediaToken;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.proto.r;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetMediaTokenReq;
import net.ihago.channel.srv.mgr.GetMediaTokenRes;
import net.ihago.channel.srv.mgr.SetMicReq;
import net.ihago.channel.srv.mgr.SetMicRes;

/* JADX INFO: loaded from: classes7.dex */
class m {
    private String a;

    class a extends com.yy.hiyo.proto.callback.k<GetMediaTokenRes> {
        final /* synthetic */ com.yy.base.callback.a g;
        final /* synthetic */ m h;

        a(m r1, String r2, com.yy.base.callback.a r3) {
            this.h = r1;
            this.g = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMediaTokenRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            com.yy.base.callback.a r3 = this.g;
            if (r3 == null) goto L6;
            r3.onResponse(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMediaTokenRes) r1, r2, r4);
        }

        public void x(GetMediaTokenRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            if (r1.media_token.__isDefaultInstance() == true) goto L7;
            com.yy.base.callback.a r3 = this.g;
            if (r3 == null) goto L11;
            r3.onResponse(r1.media_token);
            return;
        L11:
            return;
        L7:
            com.yy.base.callback.a r5 = this.g;
            if (r5 == null) goto L13;
            r5.onResponse(null);
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.k<SetMicRes> {
        final /* synthetic */ int g;
        final /* synthetic */ long h;
        final /* synthetic */ z0 i;
        final /* synthetic */ m j;

        b(m r1, String r2, int r3, long r4, z0 r6) {
            this.j = r1;
            this.g = r3;
            this.h = r4;
            this.i = r6;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.featurelog.d.a("FTVoiceRoom", "code: %s, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            z0 r6 = this.i;
            if (r6 != null) goto L5;
            return;
        L5:
            if (ECode.NO_ARROW.getValue() != r5) goto L7;
            long r0 = 1;
        L8:
            r6.R(r0);
            return;
        L7:
            r0 = 2;
            goto L8
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetMicRes) r1, r2, r4);
        }

        public void x(SetMicRes r3, long r4, String r6) {
            super.v(r3);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "房主修改index:%s, uid:%s用户的麦状态,code:%s", new Object[]{Integer.valueOf(this.g), Long.valueOf(this.h), Long.valueOf(r4)});
            if (r3 == null) goto L8;
            if (com.yy.hiyo.proto.callback.d.k(r3.result) == true) goto L8;
            com.yy.hiyo.channel.component.base.util.d.a(Long.valueOf(r4));
        L8:
            if (r.u(r4) == false) goto L12;
            z0 r5 = this.i;
            if (r5 == null) goto L20;
            r5.onSuccess();
            return;
        L20:
            return;
        L12:
            z0 r7 = this.i;
            if (r7 != null) goto L15;
            return;
        L15:
            if (ECode.NO_ARROW.getValue() != r4) goto L17;
            long r8 = 1;
        L18:
            r7.R(r8);
            return;
        L17:
            r8 = 2;
            goto L18
        }
    }

    m() {
    }

    public void a(int r10, long r11, boolean r13, z0 r14, boolean r15) {
        int r2 = 1;
        com.yy.base.logger.m.l("VoiceModel", "changeMic index %s, uid %s, turnOn %b", new Object[]{Integer.valueOf(r10), Long.valueOf(r11), Boolean.valueOf(r13)});
        SetMicReq.Builder r0 = new SetMicReq.Builder().cid(this.a).seat(Integer.valueOf(r10)).uid(Long.valueOf(r11));
        if (r15 == false) goto L7;
        if (r13 == false) goto L6;
        r2 = 2;
    L6:
        r0.mic_close(Integer.valueOf(r2));
    L10:
        r.o().N(this.a, r0.build(), new b(this, "VoiceModel", r10, r11, r14));
        return;
    L7:
        if (r13 == false) goto L9;
        r2 = 2;
    L9:
        r0.mic_ban(Integer.valueOf(r2));
        goto L10
    }

    public void b(String r5, com.yy.base.callback.a<MediaToken> r6) {
        GetMediaTokenReq r0 = new GetMediaTokenReq.Builder().cid(this.a).build();
        r.o().N(r5, r0, new a(this, "fetchMediaToken", r6));
    }

    public void c(String r1) {
        this.a = r1;
    }
}
