package com.duowan.hiyo.dress.innner.business.diy;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final ResDownloadUtils b = null;

    @NotNull
    private static final Map<String, String> c = null;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ com.yy.appbase.callback.b<String> a;
        final /* synthetic */ String b;

        a(com.yy.appbase.callback.b<String> r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            m.d("DiyPicDownload", "errCode" + r4 + ", msg:" + r5, new Object[0]);
            com.yy.appbase.callback.b<String> r7 = this.a;
            if (r7 == null) goto L6;
            r7.W8(r4, r5, new Object[0]);
            return;
        }

        public void a(@Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 == null) goto L5;
            b.a().put(this.b, r3);
        L5:
            com.yy.appbase.callback.b<String> r5 = this.a;
            if (r5 == null) goto L8;
            r5.O1(r3, new Object[0]);
        L8:
            m.l("DiyPicDownload", "onSuccess, data:" + r3, new Object[0]);
        }
    }

    static {
        a = new b();
        b = ResDownloadUtils.a.b(ResDownloadUtils.d, null, 1, null);
        c = new LinkedHashMap();
    }

    private b() {
    }

    public static final /* synthetic */ Map a() {
        return c;
    }

    private final String c(String r8) {
        if (r.e(r8) == false) goto L5;
        return "";
    L5:
        if (h.U(r8, ".", false, 2, null) == false) goto L11;
        String r9 = r8.substring(h.n0(r8, ".", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
        return r9;
    L11:
        return "";
    }

    public final void b(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r4) == false) goto L7;
        if (r5 == null) goto L14;
        r5.W8(-1, "loadArEffect error! url is empty", new Object[0]);
        return;
    L14:
        return;
    L7:
        Map<String, String> r0 = c;
        if (r0.containsKey(r4) == false) goto L12;
        if (r5 == null) goto L15;
        r5.O1(r0.get(r4), new Object[0]);
        return;
    L15:
        return;
    L12:
        b.w(r4, c(r4), new a(r5, r4));
    }
}
