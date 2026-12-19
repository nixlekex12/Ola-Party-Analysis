package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface a {
    @Nullable
    com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a a();

    @Nullable
    Object b();

    @Nullable
    String getMessage();

    int getResponseCode();

    boolean isSuccess();
}
