package com.yy.appbase.util;

import com.yy.appbase.http.dns.HTTPDnsUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements com.yy.hiidostatis.api.dns.a {
    public l() {
    }

    @Override // com.yy.hiidostatis.api.dns.a
    @NotNull
    public List<String> lookup(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "host");
        return kotlin.collections.r.X0(HTTPDnsUtils.INSTANCE.lookupAsString(r2));
    }
}
