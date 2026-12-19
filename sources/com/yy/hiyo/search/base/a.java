package com.yy.hiyo.search.base;

import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import net.ihago.bbs.srv.mgr.CheckIsTagRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a extends com.hgrouter.service.b {
    void PD(@NotNull String r1, @NotNull Function1<? super CheckIsTagRes, Unit> r2, @NotNull Function0<Unit> r3);

    void Ua();

    void Uz();

    @NotNull
    HomeSearchModuleData a();

    void aa(@NotNull String r1);

    void kd();

    void u5();

    void xD();
}
