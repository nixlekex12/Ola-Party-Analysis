package com.yy.hiyo.gamelist.home.videoplayer;

import android.content.Context;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.gamelist.home.adapter.item.single.SingleItemData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import net.ihago.rec.srv.home.ECode;
import net.ihago.rec.srv.home.ReserveReq;
import net.ihago.rec.srv.home.ReserveRes;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static String a = "GameReservationModel";

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.videoplayer.a$a, reason: collision with other inner class name */
    class C1933a extends k<ReserveRes> {
        final /* synthetic */ SingleItemData g;
        final /* synthetic */ a h;

        C1933a(a r1, SingleItemData r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((ReserveRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            m.d(a.a(), "onResponse error code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            ToastUtils.m(g.b, R.string.tips_reserved_fail, 0);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((ReserveRes) r1, r2, r4);
        }

        public void x(@NonNull ReserveRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l(a.a(), "onResponse success code: %d, msg: %s", new Object[]{Long.valueOf(r5), r7});
            if (q(r5) == false) goto L7;
            SingleItemData r6 = this.g;
            r6.reserved = true;
            r6.notifyItemDataChange();
            Context r8 = g.b;
            int r9 = R.string.tips_reserved_success;
        L5:
            ToastUtils.m(r8, r9, 0);
            return;
        L7:
            if (r5 != ECode.EReserveStop.getValue()) goto L9;
            r8 = g.b;
            r9 = R.string.tips_reserved_end;
            goto L5
        L9:
            r8 = g.b;
            r9 = R.string.tips_reserved_fail;
            goto L5
        }
    }

    private static class b {
        static a a;

        static {
            a = new a();
        }
    }

    static {
    }

    public a() {
    }

    static /* synthetic */ String a() {
        return a;
    }

    public static a b() {
        return b.a;
    }

    public void c(SingleItemData r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ReserveReq r0 = new ReserveReq.Builder().ID(Long.valueOf(r4.id)).build();
        r.o().H(r0, new C1933a(this, r4));
    }
}
