package com.duowan.hiyo.soloshow.base;

import android.view.ViewGroup;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface e extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(e r0, g r1, ViewGroup r2, e0 r3, d r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L6;
            r4 = null;
        L6:
            r0.jt(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openSoloShow");
        }
    }

    void DG(@NotNull Function1<? super List<com.duowan.hiyo.soloshow.bean.b>, Unit> r1);

    void Dg(@NotNull SoloShowType r1, @NotNull String r2);

    void EJ(@NotNull f r1);

    void Q1(int r1, long r2, @NotNull String r4);

    boolean QL(@NotNull SoloSceneType r1);

    void Rf(long r1, @NotNull com.yy.base.callback.a<Boolean> r3);

    void Rm(@NotNull g r1);

    boolean TG();

    void U0(@NotNull String r1);

    void UN(long r1, @NotNull com.yy.base.callback.a<Long> r3);

    @NotNull
    ProfileSetData Y1(long r1);

    void ZH(@NotNull com.duowan.hiyo.dress.base.dresspage.a r1);

    void bh(@NotNull f r1);

    void hc(@NotNull String r1);

    void j0(@NotNull String r1, @NotNull com.duowan.hiyo.soloshow.base.a r2);

    void jt(@NotNull g r1, @Nullable ViewGroup r2, @NotNull e0 r3, @Nullable d r4);

    @NotNull
    String kO();

    void kz(@NotNull String r1, @Nullable c r2);

    @NotNull
    SoloPageData l1(@NotNull String r1);

    long m4(@NotNull String r1);

    void mi(@NotNull String r1, @NotNull IComGameCallAppCallBack r2);

    void qD(long r1, boolean r3);

    void sA(@Nullable com.duowan.hiyo.soloshow.bean.a r1);

    void vd(@NotNull SoloSceneType r1, boolean r2);

    void y2(@NotNull String r1, @NotNull EnterShowType r2, long r3, @NotNull String r5);

    @NotNull
    String zg(@NotNull g r1);

    @Nullable
    AvatarPoint zl(@NotNull String r1);

    void zp(@NotNull String r1);
}
