package com.yy.appbase.unifyconfig.config.data;

import android.text.SpannableStringBuilder;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @Nullable
    private String a;

    @SerializedName("configList")
    @Nullable
    private List<g> b;

    @Nullable
    public final List<g> a() {
        return this.b;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final CharSequence c(@NotNull SpannableStringBuilder r10) {
        Intrinsics.checkNotNullParameter(r10, "spannableString");
        if (CommonExtensionsKt.k(this.a) == false) goto L20;
        com.yy.weight.utils.f r0 = new com.yy.weight.utils.f();
        List<g> r1 = this.b;
        if (r1 == null) goto L19;
        Iterator<T> r8 = r1.iterator();
    L8:
        if (r8.hasNext() == false) goto L19;
        g r2 = (g) r8.next();
        String r3 = r2.b();
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        String r4 = r2.e();
        if (r4 != null) goto L15;
        r4 = "";
    L15:
        String r5 = r2.a();
        if (r5 != null) goto L18;
        r5 = "";
    L18:
        String r6 = r4;
        r0.q(r3, r6, r10, r5, CommonExtensionsKt.o(Integer.valueOf(r2.c())), r2.d());
    L19:
        return r10;
    L20:
        return null;
    }
}
