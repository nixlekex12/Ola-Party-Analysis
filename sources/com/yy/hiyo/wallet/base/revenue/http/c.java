package com.yy.hiyo.wallet.base.revenue.http;

import android.text.TextUtils;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.revenue.RevenueUri;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final a a = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.http.c$a$a, reason: collision with other inner class name */
        public static final class C2465a implements INetOriginRespStringCallback {
            final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<T> a;

            C2465a(com.yy.hiyo.wallet.base.pay.callback.a<T> r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(String r0, com.yy.hiyo.wallet.base.pay.callback.a r1) {
                b(r0, r1);
            }

            private static final void b(String r1, com.yy.hiyo.wallet.base.pay.callback.a r2) {
                a r0 = c.a;
                Intrinsics.e(r1);
                a.b(r0, r1, r2);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public long getCacheEffectiveTime() {
                return 0;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ v1 getRetryStrategy() {
                return f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ boolean needToken() {
                return f.c(this);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
                m.e("RevenueHttp", r2);
                com.yy.hiyo.wallet.base.pay.callback.a<T> r4 = this.a;
                if (r4 == 0) goto L11;
                int r5 = com.yy.base.utils.network.g.s(r2);
                if (r2 == null) goto L8;
                String r6 = r2.getMessage();
                if (r6 == null) goto L8;
            L9:
                r4.onFailed(r5, r6);
                return;
            L8:
                r6 = "";
                goto L9
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(@Nullable final String r1, @Nullable BaseResponseBean<String> r2, int r3) {
                if (TextUtils.isEmpty(r1) == false) goto L8;
                com.yy.hiyo.wallet.base.pay.callback.a<T> r4 = this.a;
                if (r4 == 0) goto L10;
                r4.onFailed(-1, "response is empty");
                return;
            L10:
                return;
            L8:
                final com.yy.hiyo.wallet.base.pay.callback.a<T> r5 = this.a;
                u.q(new b(r1, r5));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(RevenueHttpRes r0, com.yy.hiyo.wallet.base.pay.callback.a r1) {
            f(r0, r1);
        }

        public static final /* synthetic */ void b(a r0, String r1, com.yy.hiyo.wallet.base.pay.callback.a r2) {
            r0.e(r1, r2);
        }

        private final Type[] c(Class<?> r5) {
            Type[] r0 = r5.getGenericInterfaces();
            Intrinsics.checkNotNullExpressionValue(r0, "types");
            if (r0.length != 0) goto L5;
            boolean r1 = true;
        L7:
            if ((!r1) == false) goto L11;
            Type r6 = r0[0];
            if ((r6 instanceof ParameterizedType) == true) goto L13;
        L14:
            ParameterizedType r7 = null;
        L15:
            if (r7 != null) goto L17;
            return null;
        L17:
            return r7.getActualTypeArguments();
        L13:
            r7 = (ParameterizedType) r6;
            goto L15
        L11:
            r6 = r5.getGenericSuperclass();
            if ((r6 instanceof ParameterizedType) == false) goto L14;
        L5:
            r1 = false;
            goto L7
        }

        private final <T> void e(String r4, final com.yy.hiyo.wallet.base.pay.callback.a<T> r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            Type[] r0 = c(r5.getClass());
            if (r0 == null) goto L7;
            final RevenueHttpRes r6 = (RevenueHttpRes) com.yy.base.utils.json.a.k(r4, new HttpUtil.ParameterizedTypeImpl(RevenueHttpRes.class, r0));
            u.W(new com.yy.hiyo.wallet.base.revenue.http.a(r6, r5));
            return;
        L7:
            if (com.yy.base.g.f == true) goto L11;
            r5.onFailed(-1, "illegal callback type");
            return;
        L11:
            throw new IllegalArgumentException("检查 callback 类型");
        }

        private static final void f(RevenueHttpRes r3, com.yy.hiyo.wallet.base.pay.callback.a r4) {
            int r0 = -1;
            if (r3 != null) goto L7;
            r4.onFailed(-1, "parse response is null");
            return;
        L7:
            if (r3.getCode() == 1) goto L9;
            r0 = r3.getCode();
            String r5 = r3.getMsg();
        L13:
            r4.onFailed(r0, r5);
            return;
        L9:
            if (r3.getData() == null) goto L11;
            r4.b(r3.getData());
            return;
        L11:
            r5 = "parse response data is null";
            goto L13
        }

        @Nullable
        public final String d(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "uriPath");
            return p1.p("%s/%s", new Object[]{RevenueUri.a(), r4});
        }

        public final <T> void g(@NotNull String r3, @NotNull d r4, int r5, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<T> r6) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r4, HiAnalyticsConstant.Direction.REQUEST);
            HttpUtil.httpReq(r3, r4.e(), r5, new C2465a(r6), r4.d());
        }

        public final <T> void h(@NotNull String r2, @NotNull d r3, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<T> r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
            g(r2, r3, 2, r4);
        }
    }

    static {
        a = new a(null);
    }
}
