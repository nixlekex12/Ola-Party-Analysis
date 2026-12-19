package com.yy.hiyo.tools.revenue.argift;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.base.logger.m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2364a c = null;

    @NotNull
    private final ResDownloadUtils a;

    @NotNull
    private final Map<String, com.yy.hiyo.tools.revenue.argift.b> b;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.argift.a$a, reason: collision with other inner class name */
    public static final class C2364a {
        private C2364a() {
        }

        public /* synthetic */ C2364a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> d;

        b(int r1, String r2, a r3, com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            m.d("ArGiftDownload", "errCode" + r4 + ", msg:" + r5, new Object[0]);
            com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> r7 = this.d;
            if (r7 == null) goto L6;
            r7.W8(r4, r5, new Object[0]);
            return;
        }

        public void a(@Nullable String r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            if (r6 == null) goto L7;
            int r0 = this.a;
            String r1 = this.b;
            a r2 = this.c;
            com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> r3 = this.d;
            com.yy.hiyo.tools.revenue.argift.b r4 = new com.yy.hiyo.tools.revenue.argift.b(r0, r1, r6);
            a.a(r2).put(r1, r4);
            if (r3 == null) goto L7;
            r3.O1(r4, new Object[0]);
        L7:
            m.l("ArGiftDownload", "onSuccess, data:" + r6, new Object[0]);
        }
    }

    static {
        c = new C2364a(null);
    }

    public a() {
        ResDownloadUtils.a r0 = ResDownloadUtils.d;
        String r1 = ResPersistUtils.h(ResPersistUtils.Dir.AR_GIFT);
        Intrinsics.checkNotNullExpressionValue(r1, "getResDirPath(ResPersistUtils.Dir.AR_GIFT)");
        this.a = r0.a(r1);
        this.b = new LinkedHashMap();
    }

    public static final /* synthetic */ Map a(a r0) {
        return r0.b;
    }

    public final void b(int r3, @NotNull String r4, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.tools.revenue.argift.b> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        if (r5 == null) goto L14;
        r5.W8(-1, "loadArEffect error! url is empty", new Object[0]);
        return;
    L14:
        return;
    L8:
        if (this.b.containsKey(r4) == false) goto L12;
        if (r5 == null) goto L15;
        r5.O1(this.b.get(r4), new Object[0]);
        return;
    L15:
        return;
    L12:
        this.a.v(r4, new b(r3, r4, this, r5));
    }
}
