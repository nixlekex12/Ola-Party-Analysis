package com.hago.android.discover;

import com.hago.android.discover.data.DiscoverModuleData;
import com.yy.appbase.service.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface q extends x<DiscoverModuleData>, s {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(q r1, Function1 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.xi(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshGameMasterList");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(q r1, Function1 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.ll(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshKtvMasterList");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(q r1, Function1 r2, Function2 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.z8(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshPartyMasterList");
        }
    }

    void M6(@Nullable Function1<? super List<com.hago.android.discover.data.d>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void Rd(@Nullable Function1<? super List<com.hago.android.discover.data.g>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void jl(@Nullable Function1<? super List<com.hago.android.discover.data.e>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void ll(@Nullable Function1<? super List<com.hago.android.discover.data.e>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void xf();

    void xi(@Nullable Function1<? super List<com.hago.android.discover.data.d>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);

    void z8(@Nullable Function1<? super List<com.hago.android.discover.data.g>, Unit> r1, @Nullable Function2<? super Long, ? super String, Unit> r2);
}
