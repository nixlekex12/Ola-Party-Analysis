package com.yy.hiyo.user.profile.online;

import androidx.lifecycle.t;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.j;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class OnlineModel$getUserStatus$inflateDataAction$1 extends Lambda implements Function1<t<UserOnlineDBBean>, Unit> {
    final /* synthetic */ j<UserOnlineDBBean> $box;
    final /* synthetic */ long $uid;
    final /* synthetic */ OnlineModel this$0;

    @SourceDebugExtension
    static final class a<T> implements j.l {
        final /* synthetic */ OnlineModel a;
        final /* synthetic */ t<UserOnlineDBBean> b;
        final /* synthetic */ long c;

        a(OnlineModel r1, t<UserOnlineDBBean> r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.data.j.l
        public final void a(ArrayList<Object> r21) {
            if (r21 == null) goto L17;
            Object r1 = r.j0(r21);
            if (r1 == null) goto L17;
            OnlineModel r2 = this.a;
            UserOnlineDBBean r4 = null;
            if ((r1 instanceof UserOnlineDBBean) == false) goto L9;
            UserOnlineDBBean r3 = (UserOnlineDBBean) r1;
        L10:
            if (r3 != null) goto L12;
        L15:
            if (r4 == null) goto L17;
            this.b.q(r4);
            return;
        L12:
            if (OnlineModel.m(r2, r3) == true) goto L15;
            r4 = r3;
            goto L15
        L9:
            r3 = null;
        L17:
            this.b.q(new UserOnlineDBBean(0, this.c, false, false, false, null, false, null, null, 0, 1017, null));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ j a;
        final /* synthetic */ long b;
        final /* synthetic */ OnlineModel c;
        final /* synthetic */ t d;

        public b(j r1, long r2, OnlineModel r4, t r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.H(Long.valueOf(this.b), new a(this.c, this.d, this.b));
        }
    }

    OnlineModel$getUserStatus$inflateDataAction$1(OnlineModel r1, j<UserOnlineDBBean> r2, long r3) {
        this.this$0 = r1;
        this.$box = r2;
        this.$uid = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(t<UserOnlineDBBean> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull t<UserOnlineDBBean> r9) {
        Intrinsics.checkNotNullParameter(r9, "transformLiveData");
        if (OnlineModel.k(this.this$0) == false) goto L6;
        m.w("OnlineModel", "Model is close", new Object[0]);
        return;
    L6:
        j<UserOnlineDBBean> r3 = this.$box;
        long r4 = this.$uid;
        OnlineModel r6 = this.this$0;
        if (u.O() == false) goto L9;
        u.S(new b(r3, r4, r6, r9));
        return;
    L9:
        r3.H(Long.valueOf(r4), new a(r6, r9, r4));
    }
}
