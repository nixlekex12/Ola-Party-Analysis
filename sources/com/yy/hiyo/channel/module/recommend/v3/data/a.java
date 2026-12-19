package com.yy.hiyo.channel.module.recommend.v3.data;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.f;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.base.b;
import com.yy.hiyo.channel.module.recommend.base.bean.h;
import com.yy.hiyo.channel.module.recommend.base.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements p {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<h> b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v3.data.a$a, reason: collision with other inner class name */
    public static final class C1490a implements f<h> {
        final /* synthetic */ boolean a;
        final /* synthetic */ f<h> b;

        C1490a(boolean r1, f<h> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            f<h> r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        public void b(@Nullable h r4) {
            if (this.a == true) goto L6;
            a r0 = a.a;
        L5:
            r0.c().q(r4);
        L9:
            if (r4 == null) goto L11;
            v.r().e(b.f, Boolean.valueOf(this.a));
        L11:
            f<h> r1 = this.b;
            if (r1 == null) goto L15;
            r1.onSuccess(r4);
            return;
        L15:
            return;
        L6:
            r0 = a.a;
            if (Intrinsics.c(r0.c().f(), r4) == true) goto L9;
            goto L9
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(h r1) {
            b(r1);
        }
    }

    static {
        a = new a();
        b = new com.yy.appbase.safelivedata.a();
    }

    private a() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.p
    public /* bridge */ /* synthetic */ LiveData a() {
        return c();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.p
    public void b(@Nullable f<h> r7, boolean r8) {
        com.yy.hiyo.channel.module.recommend.v2.data.h.l(com.yy.hiyo.channel.module.recommend.v2.data.h.a, new C1490a(r8, r7), r8, false, 4, null);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<h> c() {
        return b;
    }
}
