package com.yy.hiyo.aab;

import android.app.Application;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DFMService implements IDFMService, t {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final DFMService d = null;

    @NotNull
    private final List<DFMInfo> a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final IDFMService a() {
            return DFMService.b();
        }
    }

    static {
        c = new a(null);
        d = new DFMService();
    }

    public DFMService() {
        this.a = new ArrayList();
        this.b = k.b(DFMService$installer$2.INSTANCE);
    }

    public static final /* synthetic */ DFMService b() {
        return d;
    }

    @JvmStatic
    @NotNull
    public static final IDFMService c() {
        return c.a();
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public void Lt(@NotNull DFM r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
        Intrinsics.checkNotNullParameter(r3, "installCallback");
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public boolean NK() {
        return false;
    }

    @Override // com.yy.hiyo.aab.IDFMService
    @NotNull
    public DFMInfo SN(@NotNull DFM r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
        return new DFMInfo(r2, DFMInfo.State.Complete);
    }

    @Override // com.yy.hiyo.aab.IDFMService
    @NotNull
    public DFMInfo Yl(@NotNull DFM r3) {
        Intrinsics.checkNotNullParameter(r3, "dfm");
        return new DFMInfo(r3, DFMInfo.State.Complete);
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public void iM(@NotNull DFM r2) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public boolean kN(@NotNull DFM r2) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
        return true;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r1) {
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public void vv(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "app");
    }

    @Override // com.yy.hiyo.aab.IDFMService
    public void zo(@NotNull DFM r2) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
    }
}
