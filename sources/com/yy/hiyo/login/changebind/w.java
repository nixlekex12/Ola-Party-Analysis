package com.yy.hiyo.login.changebind;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.ymicro.srv.uaasadmin.AccountStatus;
import net.ihago.ymicro.srv.uaasadmin.ErrCode;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface w extends com.yy.appbase.service.x<ChangeBindData> {
    void JL(@NotNull String r1, @NotNull Function2<? super String, ? super String, Unit> r2, @NotNull Function1<? super String, Unit> r3);

    void SH(@NotNull String r1, @NotNull String r2, @NotNull Function1<? super QueryAccountClaimResp, Unit> r3, @NotNull Function1<? super ErrCode, Unit> r4);

    void bN(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull Function0<Unit> r5, @NotNull Function1<? super String, Unit> r6);

    void dp(@NotNull z0 r1, @NotNull Function1<? super String, Unit> r2, @NotNull Function1<? super ErrCode, Unit> r3);

    void gp(boolean r1, @NotNull String r2, @NotNull Function1<? super AccountStatus, Unit> r3);
}
