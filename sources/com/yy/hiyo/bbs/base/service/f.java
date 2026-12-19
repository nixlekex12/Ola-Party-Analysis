package com.yy.hiyo.bbs.base.service;

import androidx.annotation.MainThread;
import com.yy.appbase.service.x;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleModuleData;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverPeopleSource;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface f extends x<DiscoverPeopleModuleData> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(f r1, DiscoverPeopleSource r2, n r3, Function0 r4, int r5, Object r6) {
            if (r6 != null) goto L12;
            if ((r5 & 2) == 0) goto L7;
            r3 = null;
        L7:
            if ((r5 & 4) == 0) goto L9;
            r4 = null;
        L9:
            r1.ya(r2, r3, r4);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(f r1, Function1 r2, Function0 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 1) == 0) goto L7;
            r2 = null;
        L7:
            if ((r4 & 2) == 0) goto L9;
            r3 = null;
        L9:
            r1.k9(r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestHotChannelAvatarList");
        }
    }

    void Jm(@NotNull String r1);

    @MainThread
    void R5(@NotNull DiscoverPeopleSource r1, @MainThread @Nullable n<? super List<Object>, ? super Boolean, ? super String, Unit> r2, @MainThread @Nullable Function0<Unit> r3);

    @MainThread
    void k9(@MainThread @Nullable Function1<? super List<String>, Unit> r1, @MainThread @Nullable Function0<Unit> r2);

    @MainThread
    void x8(long r1);

    @MainThread
    void ya(@NotNull DiscoverPeopleSource r1, @MainThread @Nullable n<? super List<Object>, ? super Boolean, ? super String, Unit> r2, @MainThread @Nullable Function0<Unit> r3);
}
