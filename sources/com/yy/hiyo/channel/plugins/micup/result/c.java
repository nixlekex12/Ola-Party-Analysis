package com.yy.hiyo.channel.plugins.micup.result;

import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.ihago.room.srv.micup.ExtendInfo;
import net.ihago.room.srv.micup.ExtendKey;
import net.ihago.room.srv.micup.GetResultsReq;
import net.ihago.room.srv.micup.GetResultsRes;
import net.ihago.room.srv.micup.PlayerInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    class a extends com.yy.hiyo.proto.callback.k<GetResultsRes> {
        final /* synthetic */ b g;
        final /* synthetic */ c h;

        a(c r1, b r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetResultsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.featurelog.d.a("FTMicUpResult", "proto send rpc onError: %s,code: %s", new Object[]{r3, Integer.valueOf(r4)});
            b r5 = this.g;
            if (r5 == null) goto L6;
            r5.a();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetResultsRes) r1, r2, r4);
        }

        public void x(@NonNull GetResultsRes r5, long r6, String r8) {
            super.w(r5, r6, r8);
            int r7 = 0;
            if (r5 != null) goto L8;
            com.yy.base.featurelog.d.a("FTMicUpResult", "fetch result error message == null.", new Object[0]);
            b r9 = this.g;
            if (r9 == null) goto L22;
            r9.a();
            return;
        L22:
            return;
        L8:
            com.yy.hiyo.channel.plugins.micup.impl.k.p("fetchResult", r5.res);
            com.yy.base.featurelog.d.b("FTMicUpResult", "proto send rpc had received response: %s", new Object[]{Boolean.valueOf(true ^ r5.res.__isDefaultInstance())});
            List<PlayerInfo> r10 = r5.players;
            if (r.f(r10) == false) goto L14;
            com.yy.base.featurelog.d.a("FTMicUpResult", "fetch result error playerInfoList is empty or null.", new Object[0]);
            b r11 = this.g;
            if (r11 == null) goto L23;
            r11.a();
            return;
        L23:
            return;
        L14:
            ArrayList r12 = new ArrayList(r10.size());
            int r13 = r10.size();
        L15:
            if (r7 >= r13) goto L17;
            PlayerInfo r0 = r10.get(r7);
            com.yy.hiyo.channel.plugins.micup.bean.d r1 = new com.yy.hiyo.channel.plugins.micup.bean.d();
            r1.a = r0.uid.longValue();
            ExtendInfo r2 = r0.extra;
            r1.c = r2.Avatar;
            r1.d = r2.Nick;
            r7 = r7 + 1;
            r1.b = r7;
            r1.e = r0.total.intValue();
            r1.f = r0.score.intValue();
            r12.add(r1);
            goto L15
        L17:
            b r14 = this.g;
            if (r14 == null) goto L24;
            r14.onSuccess(r12);
            return;
        }
    }

    public interface b {
        void a();

        void onSuccess(List<com.yy.hiyo.channel.plugins.micup.bean.d> r1);
    }

    public c() {
    }

    public void a(@NonNull String r4, int r5, b r6) {
        com.yy.hiyo.proto.r.o().N(r4, new GetResultsReq.Builder().keys(Arrays.asList(new ExtendKey[]{ExtendKey.Avatar, ExtendKey.Nick})).term(Integer.valueOf(r5)).build(), new a(this, r6));
    }
}
