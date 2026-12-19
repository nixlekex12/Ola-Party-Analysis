package com.yy.mediaservice;

import com.yy.mediaservice.rtccomponent.TbComponentManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class r0 {

    @NotNull
    public static final r0 a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RtcProviderDef.values().length];
            r0[RtcProviderDef.Thunderbolt.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    static {
        a = new r0();
    }

    private r0() {
    }

    @NotNull
    public final z a(@NotNull RtcProviderDef r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        if (a.a[r2.ordinal()] != 1) goto L6;
        return new TbComponentManager();
    L6:
        return new TbComponentManager();
    }
}
