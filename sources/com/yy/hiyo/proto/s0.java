package com.yy.hiyo.proto;

import com.squareup.wire.AndroidMessage;
import com.squareup.wire.ProtoAdapter;
import java.util.Collection;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoReq;
import net.ihago.room.srv.micup.GetBoardReq;
import net.ihago.room.srv.micup.GetResultsReq;
import net.ihago.room.srv.micup.GetRoundInfoReq;
import net.ihago.room.srv.micup.GetSongListReq;

/* JADX INFO: loaded from: classes9.dex */
public class s0 {

    class a implements Runnable {
        final /* synthetic */ AndroidMessage a;
        final /* synthetic */ int b;

        a(AndroidMessage r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProtoAdapter<M> r0 = this.a.adapter();
            byte[] r1 = this.a.encode();
            if (r0 == 0) goto L5;
            AndroidMessage r2 = t.k(r0, r1);
        L6:
            int r3 = s0.a(r2);
            com.yy.base.logger.m.l("WireEnumCheckHelper", "req: %s, payload.size: %d, size: %d, backSize: %d", new Object[]{this.a.getClass().getName(), Integer.valueOf(r1.length), Integer.valueOf(this.b), Integer.valueOf(r3)});
            if (this.b != r3) goto L9;
            return;
        L9:
            com.yy.base.logger.m.d("WireEnumCheckHelper", "bytes base64: %s", new Object[]{com.yy.base.utils.b.f(r1, 0)});
            throw new IllegalStateException("wire enum encode error size: " + this.b + ", backSize: " + r3);
        L5:
            r2 = null;
            goto L6
        }
    }

    static /* synthetic */ int a(AndroidMessage r0) {
        return d(r0);
    }

    private static <REQ extends AndroidMessage<REQ, ?>> void b(REQ r1, int r2) {
        com.yy.base.taskexecutor.u.q(new a(r1, r2));
    }

    public static <REQ extends AndroidMessage<REQ, ?>> void c(REQ r1) {
        int r0 = d(r1);
        if (r0 <= 0) goto L6;
        b(r1, r0);
        return;
    }

    private static <REQ extends AndroidMessage<REQ, ?>> int d(REQ r1) {
        if ((r1 instanceof GetRoomKaraokeInfoReq) == false) goto L8;
        Collection r2 = ((GetRoomKaraokeInfoReq) r1).keys;
    L6:
        return com.yy.base.utils.r.t(r2);
    L8:
        if ((r1 instanceof GetSongListReq) == false) goto L11;
        r2 = ((GetSongListReq) r1).keys;
        goto L6
    L11:
        if ((r1 instanceof GetRoundInfoReq) == false) goto L14;
        r2 = ((GetRoundInfoReq) r1).keys;
        goto L6
    L14:
        if ((r1 instanceof GetResultsReq) == false) goto L17;
        r2 = ((GetResultsReq) r1).keys;
        goto L6
    L17:
        if ((r1 instanceof GetBoardReq) == false) goto L19;
        r2 = ((GetBoardReq) r1).keys;
        goto L6
    L19:
        return 0;
    }
}
