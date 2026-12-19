package com.yy.base.okhttp.quality;

import com.hiyo.netquality.detect.NetworkType;
import com.yy.base.metric.StatReporter;
import com.yy.base.utils.network.g;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.yy.base.okhttp.quality.a {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.base.okhttp.quality.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0818b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NetworkType.values().length];
            r0[NetworkType.NET_TYPE_OFFLINE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[NetworkType.NET_TYPE_POOR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[NetworkType.NET_TYPE_GOOD.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[NetworkType.NET_TYPE_UNKNOWN.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    private final void a(int r3, Map<String, ? extends Object> r4) {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("weak_monitor");
        r0.y(Integer.valueOf(r3));
        r0.A(Integer.valueOf(g.G(com.yy.base.g.b)));
        if (r4 == null) goto L5;
        r0.G(com.yy.base.utils.json.a.o(r4));
    L5:
        StatReporter.i(r0);
    }

    @Override // com.yy.base.okhttp.quality.a
    public void onNetTypeChange(@NotNull NetworkType r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "netType");
        int r5 = C0818b.a[r3.ordinal()];
        if (r5 == 1) goto L10;
        if (r5 != 2) goto L6;
        a(1, r4);
        return;
    L6:
        if (r5 != 3) goto L14;
        a(0, r4);
        return;
    L14:
        return;
    L10:
        a(2, r4);
    }
}
