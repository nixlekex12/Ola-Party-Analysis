package com.yy.hiyo.emotion.base.gif.provider.tenor;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.yy.hiyo.emotion.base.gif.provider.a {

    @NotNull
    public static final C1813a a = null;

    @NotNull
    private static final Map<String, String> b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.gif.provider.tenor.a$a, reason: collision with other inner class name */
    public static final class C1813a {
        private C1813a() {
        }

        public /* synthetic */ C1813a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements INetRespCallback<String> {
        b() {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r2, @Nullable BaseResponseBean<String> r3, int r4) {
            d1.y("key_tenor_anon_id", com.yy.base.utils.json.a.f(r2).optString("anon_id"));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            m.c("TenorGifProvider", "getAnonymousId fail", e, new Object[0]);
        }
    }

    public static final class c implements INetRespCallback<String> {
        final /* synthetic */ com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> a;
        final /* synthetic */ a b;

        c(com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
            com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r4 = this.a;
            if (r2 == null) goto L5;
            String r5 = r2.getMessage();
        L6:
            r4.onFailed(r3, r5);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r2, @Nullable BaseResponseBean<String> r3, int r4) {
            JSONObject r5 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L4
            String r6 = r5.optString("next");     // Catch: Exception -> L4
            a r7 = this.b;     // Catch: Exception -> L4
            Intrinsics.checkNotNullExpressionValue(r5, "jsonObject");     // Catch: Exception -> L4
            List<GifSet> r8 = a.c(r7, r5);     // Catch: Exception -> L4
            this.a.a(r8, r6);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            this.a.onFailed(-1, e.getMessage());
        }
    }

    public static final class d implements INetRespCallback<String> {
        final /* synthetic */ com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> a;
        final /* synthetic */ a b;

        d(com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r1, @Nullable Exception r2, int r3) {
            com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r4 = this.a;
            if (r2 == null) goto L5;
            String r5 = r2.getMessage();
        L6:
            r4.onFailed(r3, r5);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r2, @Nullable BaseResponseBean<String> r3, int r4) {
            JSONObject r5 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L4
            String r6 = r5.optString("next");     // Catch: Exception -> L4
            a r7 = this.b;     // Catch: Exception -> L4
            Intrinsics.checkNotNullExpressionValue(r5, "jsonObject");     // Catch: Exception -> L4
            List<GifSet> r8 = a.c(r7, r5);     // Catch: Exception -> L4
            this.a.a(r8, r6);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            this.a.onFailed(-1, e.getMessage());
        }
    }

    static {
        a = new C1813a(null);
        b = j0.m(new Pair[]{o.a("key", "89LBLS756K9I"), o.a("locale", SystemUtils.g()), o.a("contentfilter", "high"), o.a("ar_range", "standard")});
    }

    public a() {
        d();
    }

    public static final /* synthetic */ List c(a r0, JSONObject r1) {
        return r0.e(r1);
    }

    private final void d() {
        if (p1.G(d1.o("key_tenor_anon_id")) == false) goto L5;
        return;
    L5:
        HttpUtil.httpReq("https://api.tenor.com/v1/anonid", j0.e(o.a("key", "89LBLS756K9I")), 1, new b());
    }

    private final List<GifSet> e(JSONObject r18) {
        ArrayList r1 = new ArrayList();
        JSONArray r2 = r18.getJSONArray("results");
        int r3 = r2.length();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L38;
        JSONObject r6 = r2.getJSONObject(r5).getJSONArray("media").getJSONObject(r4);
        JSONObject r0 = r6.getJSONObject("gif");
        JSONArray r8 = r0.optJSONArray("dims");
        String r11 = r0.optString(RemoteMessageConst.Notification.URL);
        int r7 = r0.optInt("size");
        if (r8 == null) goto L7;
        Object r14 = r8.get(r4);
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.Int");
        int r15 = ((Integer) r14).intValue();
    L9:
        if (r8 == null) goto L11;
        Object r9 = r8.get(1);
        Intrinsics.f(r9, "null cannot be cast to non-null type kotlin.Int");
        int r10 = ((Integer) r9).intValue();
    L12:
        Gif r12 = new Gif(r11, r7, r15, r10);
        if (r6.has("tinygif") == true) goto L39;
        JSONArray r16 = r2;
    L28:
        Gif r13 = r12;
    L30:
        if (r6.has("nanogif") == false) goto L36;
        JSONObject r17 = r6.getJSONObject("nanogif");     // Catch: Exception -> L33
        String r19 = r17.getString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L33
        int r20 = r17.getInt("size");     // Catch: Exception -> L33
        Object r110 = r17.getJSONArray("dims").get(0);     // Catch: Exception -> L33
        Intrinsics.f(r110, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L33
        int r111 = ((Integer) r110).intValue();     // Catch: Exception -> L33
        Object r21 = r17.getJSONArray("dims").get(1);     // Catch: Exception -> L33
        Intrinsics.f(r21, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L33
        Gif r22 = new Gif(r19, r20, r111, ((Integer) r21).intValue());     // Catch: Exception -> L33
    L37:
        r1.add(new GifSet(1, r12, r13, r22));
        r5 = r5 + 1;
        r2 = r16;
        r4 = 0;
    L33:
        e = move-exception;
        m.c("TenorGifProvider", "parse tenor nanogif fail", e, new Object[0]);
    L36:
        r22 = r13;
        goto L37
    L39:
        JSONObject r23 = r6.getJSONObject("tinygif");     // Catch: Exception -> L23
        String r112 = r23.getString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L23
        int r113 = r23.getInt("size");     // Catch: Exception -> L23
        r16 = r2;
        int r24 = 0;
        Object r25 = r23.getJSONArray("dims").get(0);     // Catch: Exception -> L21
        Intrinsics.f(r25, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L19
        int r26 = ((Integer) r25).intValue();     // Catch: Exception -> L19
        Object r27 = r23.getJSONArray("dims").get(1);     // Catch: Exception -> L19
        Intrinsics.f(r27, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L19
        r13 = new Gif(r112, r113, r26, ((Integer) r27).intValue());     // Catch: Exception -> L19
    L19:
        e = e;
    L25:
        r24 = 0;
    L26:
        m.c("TenorGifProvider", "parse tenor tinygif fail", e, new Object[r24]);
    L21:
        e = e;
    L23:
        e = e;
        r16 = r2;
        goto L25
    L11:
        r10 = 0;
        goto L12
    L7:
        r15 = 0;
        goto L9
    L38:
        return r1;
    }

    private final void f() {
        String r0 = d1.o("key_tenor_anon_id");
        if (p1.G(r0) == false) goto L6;
        Map<String, String> r1 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "anonymousId");
        r1.put("anon_id", r0);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.gif.provider.a
    public void a(int r3, @Nullable String r4, @NotNull String r5, @NotNull com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r6) {
        Intrinsics.checkNotNullParameter(r5, SearchIntents.EXTRA_QUERY);
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (r3 <= 0) goto L16;
        if (p1.E(r5) == true) goto L14;
        f();
        Map<String, String> r0 = b;
        r0.put("q", r5);
        r0.put("limit", String.valueOf(r3));
        if (r4 != null) goto L9;
    L11:
        HttpUtil.httpReq("https://api.tenor.com/v1/search", r0, 1, new d(r6, this));
        return;
    L9:
        if (Intrinsics.c(r4, "0") == true) goto L11;
        r0.put("pos", r4);
        goto L11
    L14:
        throw new IllegalArgumentException("query length can not be 0");
    L16:
        throw new IllegalArgumentException("limit <= 0");
    }

    @Override // com.yy.hiyo.emotion.base.gif.provider.a
    public void b(int r3, @Nullable String r4, @NotNull com.yy.hiyo.emotion.base.gif.provider.b<List<GifSet>> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (r3 <= 0) goto L12;
        f();
        Map<String, String> r0 = b;
        r0.put("limit", String.valueOf(r3));
        r0.remove("pos");
        r0.remove("q");
        if (r4 != null) goto L7;
    L9:
        HttpUtil.httpReq("https://api.tenor.com/v1/trending", r0, 1, new c(r5, this));
        return;
    L7:
        if (Intrinsics.c(r4, "0") == true) goto L9;
        r0.put("pos", r4);
        goto L9
    L12:
        throw new IllegalArgumentException("limit <= 0");
    }
}
