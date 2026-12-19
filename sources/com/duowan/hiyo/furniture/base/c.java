package com.duowan.hiyo.furniture.base;

import android.content.Context;
import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.duowan.hiyo.furniture.base.model.bean.FurnitureResourceInfo;
import com.yy.framework.core.ui.e0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(c r9, String r10, long r11, int r13, Function1 r14, Function2 r15, int r16, Object r17) {
            if (r17 != null) goto L14;
            if ((r16 & 8) == 0) goto L6;
            Function1 r7 = null;
        L8:
            if ((r16 & 16) == 0) goto L10;
            Function2 r8 = null;
        L11:
            r9.nD(r10, r11, r13, r7, r8);
            return;
        L10:
            r8 = r15;
            goto L11
        L6:
            r7 = r14;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFurnitureShowLv");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(c r7, long r8, String r10, Function1 r11, Function2 r12, int r13, Object r14) {
            if (r14 != null) goto L14;
            if ((r13 & 4) == 0) goto L6;
            Function1 r5 = null;
        L8:
            if ((r13 & 8) == 0) goto L10;
            Function2 r6 = null;
        L11:
            r7.T5(r8, r10, r5, r6);
            return;
        L10:
            r6 = r12;
            goto L11
        L6:
            r5 = r11;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgradeFurniture");
        }
    }

    void Kq(long r1, @Nullable Function2<? super Long, ? super Long, Unit> r3, @Nullable Function2<? super Integer, ? super String, Unit> r4);

    void Ku(@NotNull Context r1, long r2);

    @NotNull
    FurnitureModuleData M();

    void T5(long r1, @NotNull String r3, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r4, @Nullable Function2<? super Integer, ? super String, Unit> r5);

    void Vz(@NotNull String r1);

    void XE(long r1, @NotNull String r3, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r4, @Nullable Function2<? super Integer, ? super String, Unit> r5);

    @NotNull
    String b3();

    void bJ(@NotNull Context r1, @NotNull String r2);

    void e4(long r1, @NotNull String r3, boolean r4, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r5, @Nullable Function2<? super Integer, ? super String, Unit> r6);

    @Nullable
    FurnitureInfo ex(long r1, @NotNull String r3);

    void j4(@NotNull e0 r1);

    void jg(@Nullable Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> r1);

    @NotNull
    List<FurnitureResourceInfo> l2(@NotNull List<String> r1);

    void m7(long r1);

    void nD(@NotNull String r1, long r2, int r4, @Nullable Function1<? super List<? extends FurnitureInfo>, Unit> r5, @Nullable Function2<? super Integer, ? super String, Unit> r6);

    void sk(@NotNull String r1, @Nullable b r2);
}
