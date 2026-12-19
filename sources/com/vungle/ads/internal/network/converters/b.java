package com.vungle.ads.internal.network.converters;

import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements a<ResponseBody, Void> {
    public b() {
    }

    @Override // com.vungle.ads.internal.network.converters.a
    public /* bridge */ /* synthetic */ Void convert(ResponseBody r1) {
        return convert2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public Void convert2(@Nullable ResponseBody r1) {
        if (r1 == null) goto L6;
        r1.close();
        return null;
    L6:
        return null;
    }
}
