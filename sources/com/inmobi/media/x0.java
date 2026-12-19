package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x0 {

    @NotNull
    public static final x0 a = null;

    @Nullable
    public static AppSetIdInfo b;

    static {
        x0 r0 = new x0();
        a = r0;
        r0.a();
    }

    public x0() {
    }

    public static final void a(AppSetIdInfo r0) {
        b = r0;
    }

    public final void a() {
        Context r0 = vc.d();
        if (r0 != null) goto L12;
        return;
    L12:
        kotlin.jvm.internal.z.b(AppSetIdInfo.class).f();     // Catch: NoClassDefFoundError -> L7
        kotlin.jvm.internal.z.b(Task.class).f();     // Catch: NoClassDefFoundError -> L7
        boolean r1 = true;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        AppSetIdClient r2 = AppSet.getClient(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getClient(context)");
        Task<AppSetIdInfo> r3 = r2.getAppSetIdInfo();
        Intrinsics.checkNotNullExpressionValue(r3, "client.appSetIdInfo");
        r3.addOnSuccessListener(new im());
        return;
    L7:
        r1 = false;
        goto L8
    }

    public final void a(@NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r4, "mutableMap");
        kotlin.jvm.internal.z.b(AppSetIdInfo.class).f();     // Catch: NoClassDefFoundError -> L5
        kotlin.jvm.internal.z.b(Task.class).f();     // Catch: NoClassDefFoundError -> L5
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return;
    L8:
        AppSetIdInfo r1 = b;
        if (r1 == null) goto L15;
        String r2 = r1.getId();
        Intrinsics.checkNotNullExpressionValue(r2, "appSetIdInfo.id");
        r4.put("d-app-set-id", r2);
        String r5 = r4.put("d-app-set-scope", Intrinsics.o("", Integer.valueOf(r1.getScope())));
        return;
    L15:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
