package com.hiyo.kmm.feedback;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b implements h {
    public b() {
    }

    @Override // com.hiyo.kmm.feedback.h
    public void a(@NotNull String r2, @NotNull String r3, @NotNull Map<String, String> r4, @NotNull n<? super Boolean, ? super Integer, ? super Throwable, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "filePath");
        Intrinsics.checkNotNullParameter(r4, "partList");
        Intrinsics.checkNotNullParameter(r5, "callback");
        r5.invoke(Boolean.FALSE, -1, null);
    }
}
