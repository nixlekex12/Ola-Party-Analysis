package com.yy.appbase.resource;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ResourcePreLoadDBBean;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.n0;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ResourcePreLoadDB {

    @NotNull
    public static final ResourcePreLoadDB a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new ResourcePreLoadDB();
        b = k.b(ResourcePreLoadDB$dbService$2.INSTANCE);
    }

    private ResourcePreLoadDB() {
    }

    public static /* synthetic */ void a(Ref$ObjectRef r0, com.yy.appbase.data.j r1, ArrayList r2) {
        e(r0, r1, r2);
    }

    private final o b() {
        return (o) b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void e(Ref$ObjectRef r4, com.yy.appbase.data.j r5, ArrayList r6) {
        Intrinsics.checkNotNullParameter(r4, "$md5");
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        ResourcePreLoadDBBean r7 = new ResourcePreLoadDBBean((String) r4.element, System.currentTimeMillis());
    L11:
        r5.U(r7, true);
        return;
    L12:
        Object r8 = r6.get(0);
        if ((r8 instanceof ResourcePreLoadDBBean) == false) goto L15;
        r7 = (ResourcePreLoadDBBean) r8;
    L16:
        if (r7 == null) goto L18;
        r7.setLastUpdatedTime(System.currentTimeMillis());
        goto L11
    L18:
        r7 = new ResourcePreLoadDBBean((String) r4.element, System.currentTimeMillis());
        goto L11
    L15:
        r7 = null;
        goto L16
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public final void c(@NotNull List<String> r3, @NotNull com.yy.appbase.data.j.l<ResourcePreLoadDBBean> r4) {
        Intrinsics.checkNotNullParameter(r3, "urlMd5List");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.data.j r0 = b().Pk(ResourcePreLoadDBBean.class);
        if (r0 != null) goto L6;
        m.d(ResPersistUtils.a, "DBService is not available.", new Object[0]);
        r4.a(null);
        return;
    L6:
        r0.I(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.String] */
    public final void d(@NotNull String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r4;
        if (TextUtils.isEmpty(r4) == false) goto L5;
        r0.element = n0.i(r3);
    L5:
        final com.yy.appbase.data.j r5 = b().Pk(ResourcePreLoadDBBean.class);
        if (r5 != null) goto L9;
        m.d(ResPersistUtils.a, "DBService is not available.", new Object[0]);
        return;
    L9:
        r5.H(r0.element, new a(r0, r5));
    }
}
