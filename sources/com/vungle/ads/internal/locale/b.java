package com.vungle.ads.internal.locale;

import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements a {
    public b() {
    }

    @Override // com.vungle.ads.internal.locale.a
    @NotNull
    public String getLanguage() {
        String r0 = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault().language");
        return r0;
    }

    @Override // com.vungle.ads.internal.locale.a
    @NotNull
    public String getTimeZoneId() {
        String r0 = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault().id");
        return r0;
    }
}
