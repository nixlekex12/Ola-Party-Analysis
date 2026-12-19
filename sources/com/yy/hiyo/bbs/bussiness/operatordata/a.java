package com.yy.hiyo.bbs.bussiness.operatordata;

import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.DeleteSongPostReq;
import net.ihago.bbs.srv.mgr.DeleteSongPostRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.operatordata.a$a, reason: collision with other inner class name */
    public interface InterfaceC1089a {
        void a();

        void b(@Nullable Integer r1);
    }

    public static final class b extends k<DeleteSongPostRes> {
        final /* synthetic */ InterfaceC1089a g;
        final /* synthetic */ Integer h;

        b(InterfaceC1089a r1, Integer r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((DeleteSongPostRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            InterfaceC1089a r3 = this.g;
            if (r3 == null) goto L6;
            r3.a();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((DeleteSongPostRes) r1, r2, r4);
        }

        public void x(@NotNull DeleteSongPostRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (this.g != null) goto L5;
            return;
        L5:
            if (q(r3) == false) goto L7;
            this.g.b(this.h);
            return;
        L7:
            this.g.a();
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@Nullable String r2, @Nullable String r3, @Nullable InterfaceC1089a r4, @Nullable Integer r5) {
        DeleteSongPostReq.Builder r6 = new DeleteSongPostReq.Builder().song_id(r2).post_id(r3);
        r.o().M(r6.build(), new b(r4, r5));
    }
}
