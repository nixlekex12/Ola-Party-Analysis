package com.hiyo.netquality.monitor.helper;

import android.util.SparseLongArray;
import com.hiyo.netquality.config.NetworkTesterConfig;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements com.hiyo.netquality.monitor.helper.a {

    @NotNull
    private static final a b = null;

    @Deprecated
    @NotNull
    private static final ArrayList<String> c = null;

    @NotNull
    private final SparseLongArray a;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = r.g(new String[]{"o-gl-static.ihago.net"});
    }

    public b() {
        this.a = new SparseLongArray();
    }

    private final synchronized boolean b(int r8, com.hiyo.netquality.api.c r9) {
        monitor-enter(this);
        long r0 = this.a.get(r8);     // Catch: Throwable -> L22
        if (r0 <= 0) goto L19;
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L22
        if (r8 == 0) goto L13;
        if (r8 != 1) goto L9;
        long r5 = c(r9).getNetCheckPoorInterval();     // Catch: Throwable -> L22
    L15:
        if ((r2 - r5) > r0) goto L19;
        monitor-exit(this);
        return false;
    L9:
        if (r8 == 2) goto L11;
        r5 = r2;
        goto L15
    L11:
        r5 = c(r9).getNetCheckGoodInterval();     // Catch: Throwable -> L22
        goto L15
    L13:
        r5 = c(r9).getErrorOutOfLimitInterval();     // Catch: Throwable -> L22
    L19:
        this.a.put(r8, System.currentTimeMillis());     // Catch: Throwable -> L22
        monitor-exit(this);
        return true;
    L22:
        th = move-exception;
        throw th;
    }

    private final NetworkTesterConfig c(com.hiyo.netquality.api.c r1) {
        return r1.t().getTesterConfig();
    }

    @Override // com.hiyo.netquality.monitor.helper.a
    @Nullable
    public c a(@NotNull com.hiyo.netquality.api.c r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        if (b(r6, r5) == false) goto L6;
        return null;
    L6:
        List<String> r7 = c(r5).getPingHostList();
        if (r7 != null) goto L10;
        r7 = c;
    L10:
        return new com.hiyo.netquality.detect.a(r5, r7, r.g(new CheckNetworkType[]{CheckNetworkType.NS_LOOKUP, CheckNetworkType.PING})).g();
    }
}
