package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.yy.appbase.service.x;
import common.Page;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.dressup.DressLog;
import net.ihago.money.api.dressup.ItemResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface o extends x<DressData> {

    public static final class a {
        @NotNull
        public static DressMallData a(@NotNull o r0, long r1) {
            return r0.M().dressMallOf(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(o r6, int r7, boolean r8, long r9, Function1 r11, int r12, Object r13) {
            if (r13 != null) goto L13;
            if ((r12 & 2) == 0) goto L6;
            boolean r2 = false;
        L8:
            if ((r12 & 8) == 0) goto L10;
            r11 = null;
        L10:
            r6.Mp(r7, r2, r9, r11);
            return;
        L6:
            r2 = r8;
            goto L8
        L13:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestData");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(o r0, int r1, boolean r2, Function1 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = false;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.mf(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestData");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void d(o r0, List r1, boolean r2, Function0 r3, int r4, Object r5) {
            if (r5 != null) goto L12;
            if ((r4 & 2) == 0) goto L7;
            r2 = false;
        L7:
            if ((r4 & 4) == 0) goto L9;
            r3 = null;
        L9:
            r0.Ev(r1, r2, r3);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestItemInfo");
        }
    }

    @NotNull
    DressMallData BJ(long r1);

    void Ev(@NotNull List<? extends MallBaseItem> r1, boolean r2, @Nullable Function0<Unit> r3);

    @Nullable
    DressUpListInfo GB();

    void LN(boolean r1);

    void Lf(@NotNull Page r1, @NotNull Function2<? super Page, ? super List<DressLog>, Unit> r2);

    void Mp(int r1, boolean r2, long r3, @Nullable Function1<? super Integer, Unit> r5);

    void TL(@NotNull DressUpListInfo r1, @Nullable kotlin.jvm.functions.o<? super Integer, ? super String, ? super DressUpListInfo, ? super List<ItemResult>, Unit> r2);

    void c2(@NotNull com.duowan.hiyo.dress.base.bean.b r1, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super com.duowan.hiyo.dress.base.bean.c, Unit> r2);

    void cm(@Nullable Function1<? super DressUpListInfo, Unit> r1);

    void mf(int r1, boolean r2, @Nullable Function1<? super Integer, Unit> r3);

    void r6(@NotNull com.yy.base.callback.a<List<com.duowan.hiyo.dress.innner.business.face.bean.a>> r1);
}
