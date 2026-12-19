package com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget;

import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget.a$a, reason: collision with other inner class name */
    public static final class C1139a implements t {
        final /* synthetic */ a a;

        C1139a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            a.a(this.a).n("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            UserInfoKS r3 = (UserInfoKS) r.j0(r2);
            if (r3 == null) goto L6;
            a.a(this.a).n(r3.avatar);
            return;
        }
    }

    public a(@NotNull TagBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = new com.yy.appbase.safelivedata.a();
        com.yy.appbase.safelivedata.a<Boolean> r0 = new com.yy.appbase.safelivedata.a();
        this.b = r0;
        r0.q(Boolean.valueOf(r2.isAvailable()));
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a a(a r0) {
        return r0.a;
    }

    @NotNull
    public final LiveData<String> b() {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(b.n(), new C1139a(this));
        return this.a;
    }

    @NotNull
    public final LiveData<Boolean> c() {
        return this.b;
    }
}
