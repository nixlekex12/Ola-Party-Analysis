package com.yy.hiyo.invitation.code.servic;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.common.d;
import com.yy.appbase.common.e;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.invitation.code.base.bean.InternalTestStatusKvoData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.internalinvite.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.hiyo.invitation.code.base.service.a, t {

    @NotNull
    private final ConcurrentHashMap<Integer, InternalTestStatusKvoData> a;

    @NotNull
    private final com.yy.hiyo.invitation.code.model.a b;

    /* JADX INFO: renamed from: com.yy.hiyo.invitation.code.servic.a$a, reason: collision with other inner class name */
    public static final class C1979a implements e<d<Boolean>> {
        final /* synthetic */ a a;
        final /* synthetic */ int b;
        final /* synthetic */ e<d<Boolean>> c;

        C1979a(a r1, int r2, e<d<Boolean>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable d<Boolean> r7) {
            if (r7 == null) goto L5;
            boolean r1 = Intrinsics.c(r7.b(), Boolean.TRUE);
        L6:
            if (r1 == true) goto L8;
            Intrinsics.e(r7);
            if (r7.a() != ECode.E_CODE_INVITE_CODE_NOT_EXIST.getValue()) goto L16;
            Context r0 = g.b;
            int r2 = R.string.invitation_code_does_not_exist;
        L14:
            ToastUtils.l(r0, r2);
        L18:
            this.c.onResult(r7);
            return;
        L16:
            if (r7.a() != ECode.E_CODE_INVITE_CODE_USED.getValue()) goto L18;
            r0 = g.b;
            r2 = R.string.invitation_code_used;
            goto L14
        L8:
            if (a.b(this.a).get(Integer.valueOf(this.b)) == null) goto L10;
            Object r3 = a.b(this.a).get(Integer.valueOf(this.b));
            Intrinsics.e(r3);
            ((InternalTestStatusKvoData) r3).setStatusData(new com.yy.hiyo.invitation.code.base.bean.a(true, false));
            goto L18
        L10:
            ConcurrentHashMap r4 = a.b(this.a);
            Integer r5 = Integer.valueOf(this.b);
            InternalTestStatusKvoData r6 = new InternalTestStatusKvoData();
            r6.setStatusData(new com.yy.hiyo.invitation.code.base.bean.a(true, false));
            r4.put(r5, r6);
            goto L18
        L5:
            r1 = false;
            goto L6
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(d<Boolean> r1) {
            a(r1);
        }
    }

    public a() {
        this.a = new ConcurrentHashMap();
        this.b = new com.yy.hiyo.invitation.code.model.a();
        z.i().p(com.yy.framework.core.e.s, this);
    }

    public static final /* synthetic */ ConcurrentHashMap b(a r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r1) {
        this.a.clear();
    }

    @Override // com.yy.hiyo.invitation.code.base.service.a
    public void o7(int r3, @NotNull String r4, @NotNull e<d<Boolean>> r5) {
        Intrinsics.checkNotNullParameter(r4, "code");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.b.a(r3, r4, new C1979a(this, r3, r5));
    }
}
