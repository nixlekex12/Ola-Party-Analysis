package com.yy.hiyo.invitation.code.model;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.d;
import com.yy.appbase.common.e;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.internalinvite.SetInviteCodeReq;
import net.ihago.base.srv.internalinvite.SetInviteCodeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.invitation.code.model.a$a, reason: collision with other inner class name */
    public static final class C1978a extends k<SetInviteCodeRes> {
        final /* synthetic */ e<d<Boolean>> g;

        C1978a(e<d<Boolean>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetInviteCodeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            this.g.onResult(new d(Boolean.FALSE, r5, r4));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetInviteCodeRes) r1, r2, r4);
        }

        public void x(@NotNull SetInviteCodeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            d<Boolean> r5 = new d(0, null, 3, null);
            if (r.u(r4) == false) goto L5;
            r5.c(0);
            r5.d(Boolean.TRUE);
        L6:
            this.g.onResult(r5);
            return;
        L5:
            r5.d(Boolean.FALSE);
            r5.c((int) r4);
            goto L6
        }
    }

    public a() {
    }

    public final void a(int r2, @NotNull String r3, @NotNull e<d<Boolean>> r4) {
        Intrinsics.checkNotNullParameter(r3, "codeS");
        Intrinsics.checkNotNullParameter(r4, "callback");
        SetInviteCodeReq.Builder r0 = new SetInviteCodeReq.Builder();
        r0.scene_type = r2;
        r0.code = r3;
        SetInviteCodeReq r5 = r0.build();
        r.o().M(r5, new C1978a(r4));
    }
}
