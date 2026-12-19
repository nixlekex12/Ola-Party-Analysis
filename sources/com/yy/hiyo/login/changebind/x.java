package com.yy.hiyo.login.changebind;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface x extends com.yy.appbase.service.n0 {

    public static final class a {
        @NotNull
        public static com.yy.framework.core.m a(@NotNull x r0) {
            return com.yy.appbase.service.n0.a.a(r0);
        }
    }

    void Gi();

    void LE();

    void SL(@NotNull String r1);

    void b0();

    void b7(@NotNull ChangedBindAccount.PayPlatform r1);

    void nJ(@NotNull String r1, @NotNull String r2, @NotNull QueryAccountClaimResp r3);

    void pk(@NotNull Function1<? super String, Unit> r1);

    void uM();
}
