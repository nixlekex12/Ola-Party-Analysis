package com.yy.hiyo.channel.service.themeroom;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.UpgradeData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e extends com.yy.hiyo.channel.service.a {
    public e(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Ni(e r0, int r1, int r2, Function2 r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        r0.Mi(r1, r2, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openThemeActTask");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Qi(e r0, int r1, Function2 r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        r0.Pi(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openThemeRoom");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Vi(e r0, n r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.Ui(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqRoomInfo");
    }

    public static /* synthetic */ ThemeInfo ki(e r0, int r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L7;
        r1 = 0;
    L7:
        return r0.hi(r1);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getThemeConfig");
    }

    public abstract boolean Bi();

    public abstract boolean Fi();

    public abstract boolean Hi();

    public abstract void Mi(int r1, int r2, @Nullable Function2<? super Integer, ? super String, Unit> r3);

    public abstract void Nh(int r1);

    public abstract void Pi(int r1, @Nullable Function2<? super Integer, ? super String, Unit> r2);

    public abstract void Ri(int r1, int r2);

    @NotNull
    public abstract ChatThemeRoomData Th();

    public abstract void Ui(@Nullable n<? super UpgradeData, ? super Boolean, ? super ThemeOpenTask, Unit> r1);

    @NotNull
    public abstract String Wh();

    public abstract void Yi(boolean r1, @Nullable Function1<? super Boolean, Unit> r2);

    @NotNull
    public abstract b Zh();

    public abstract int bi();

    @NotNull
    public abstract a ci();

    public abstract void cj(@Nullable Function1<? super Boolean, Unit> r1);

    public abstract int fi();

    @Nullable
    public abstract ThemeLevel gi();

    @Nullable
    public abstract ThemeInfo hi(int r1);

    public abstract void ij(long r1, @NotNull Function2<? super Boolean, ? super Integer, Unit> r3);

    public abstract void m();

    public abstract void mj();

    public abstract void oi(int r1, @NotNull com.yy.appbase.callback.b<List<GiftItemInfo>> r2);

    public abstract void resetData();

    public abstract void rj();

    public abstract int si(int r1);

    public abstract void ui(@NotNull Function1<? super Boolean, Unit> r1);

    public abstract boolean vi();
}
