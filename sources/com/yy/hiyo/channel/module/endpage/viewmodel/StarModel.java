package com.yy.hiyo.channel.module.endpage.viewmodel;

import androidx.lifecycle.LiveData;
import com.hiyo.grace.g;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.SimpleNetRespCallback;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.money.api.starry.GetConfigReq;
import net.ihago.money.api.starry.TaskConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class StarModel implements t {

    @NotNull
    public static final StarModel a = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<List<e>> b = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<List<RewardResource>> c = null;

    @NotNull
    private static final LiveData<Boolean> d = null;

    @NotNull
    private static final com.yy.appbase.safelivedata.a<Map<Integer, TaskConfig>> f = null;

    @SourceDebugExtension
    public static final class a extends SimpleNetRespCallback<String> {
        final /* synthetic */ Function1<List<RewardResource>, Unit> a;
        final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.endpage.viewmodel.StarModel$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1398a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ Function1 c;

            public RunnableC1398a(String r1, String r2, Function1 r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                JSONObject r2 = com.yy.base.utils.json.a.f(this.a).optJSONObject(this.b);     // Catch: Exception -> L9
                if (r2 == null) goto L6;
                String r3 = r2.optString("value");     // Catch: Exception -> L9
            L7:
                List r4 = com.yy.base.utils.json.a.i(r3, RewardResource.class);     // Catch: Exception -> L9
                Intrinsics.checkNotNullExpressionValue(r4, "parseJsonList(json,\n    …wardResource::class.java)");     // Catch: Exception -> L9
                u.X(new b(r4, this.c), 0);     // Catch: Exception -> L9
                return;
            L6:
                r3 = null;
            L9:
                e = move-exception;
                m.c("StarModel", "onResponse " + this.a, e, new Object[0]);
                u.X(new c(this.c), 0);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ Function1 b;

            public b(List r1, Function1 r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                StarModel.a.b().q(this.a);
                this.b.invoke(this.a);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ Function1 a;

            public c(Function1 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invoke(r.m());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super List<RewardResource>, Unit> r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            super(r3);
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
            super.onError(r1, r2, r3);
            this.a.invoke(r.m());
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r5, @Nullable BaseResponseBean<String> r6, int r7) {
            super.onResponse(r5, r6, r7);
            if (CommonExtensionsKt.k(r5) == false) goto L5;
            String r8 = this.b;
            Function1<List<RewardResource>, Unit> r9 = this.a;
            com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
            u.T(new RunnableC1398a(r5, r8, r9), 0, r2.a());
            return;
        L5:
            this.a.invoke(r.m());
        }
    }

    static {
        StarModel r0 = new StarModel();
        a = r0;
        b = new com.yy.appbase.safelivedata.a();
        c = new com.yy.appbase.safelivedata.a();
        d = new com.yy.appbase.safelivedata.a();
        f = new com.yy.appbase.safelivedata.a();
        z.i().p(com.yy.framework.core.e.q, r0);
    }

    private StarModel() {
    }

    public static /* synthetic */ void f(StarModel r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.e(r1);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<e>> a() {
        return b;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<RewardResource>> b() {
        return c;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Map<Integer, TaskConfig>> c() {
        return f;
    }

    @NotNull
    public final LiveData<Boolean> d() {
        return d;
    }

    public final void e(boolean r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("requestConfig force ");
        r0.append(r6);
        r0.append(", empty: ");
        com.yy.appbase.safelivedata.a<List<e>> r1 = b;
        List<e> r2 = r1.f();
        if (r2 == null) goto L5;
        Boolean r3 = Boolean.valueOf(r2.isEmpty());
    L6:
        r0.append(r3);
        r0.append(", isOpen ");
        r0.append(d.f());
        boolean r4 = false;
        m.l("StarModel", r0.toString(), new Object[0]);
        List<e> r5 = r1.f();
        if (r5 != null) goto L9;
    L10:
        r4 = true;
    L11:
        if (r4 == true) goto L14;
        if (r6 == true) goto L14;
        return;
    L14:
        GetConfigReq r7 = new GetConfigReq.Builder().build();
        final String r8 = "StarModel.requestConfig";
        com.yy.hiyo.proto.r.o().H(r7, new StarModel$requestConfig$1(r8));
        return;
    L9:
        if (r5.isEmpty() == false) goto L11;
    L5:
        r3 = null;
        goto L6
    }

    public final void g(@NotNull List<Integer> r7, @NotNull Function1<? super List<RewardResource>, Unit> r8) {
        Intrinsics.checkNotNullParameter(r7, "rewardId");
        Intrinsics.checkNotNullParameter(r8, "next");
        m.l("StarModel", "requestRewardResource " + r7, new Object[0]);
        com.yy.appbase.safelivedata.a<List<RewardResource>> r9 = c;
        List<RewardResource> r1 = r9.f();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L14;
        Map<String, String> r3 = j0.m(new Pair[]{o.a("app", "hago")});
        if (l.J() == false) goto L13;
        String r4 = l.t();
        Intrinsics.checkNotNullExpressionValue(r4, "getLastAppVersion()");
        r3.put("X-Last-Config-App-Ver", r4);
    L13:
        CommonHttpHeader.fillHttpHeaderMap(UriProvider.v(), r3, null);
        HttpUtil.get().param(j0.k(new Pair[]{o.a("key", "host_level"), o.a("group", "actweb")})).header(r3).url(UriProvider.v()).execute(new a(r8, "host_level", "StarModel.requestReward"));
        return;
    L14:
        List<RewardResource> r10 = r9.f();
        if (r10 != null) goto L17;
        r10 = r.m();
    L17:
        r8.invoke(r10);
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        e(true);
        return;
    }
}
