package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class va extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private wa a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SECRET_CALL_ENTRANCE_CONFIG);
            if ((r0 instanceof va) == false) goto L24;
            UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
            va r2 = (va) r0;
            wa r3 = r2.a();
            if (r3 == null) goto L11;
            List<String> r4 = r3.a();
            if (r4 == null) goto L11;
            if (r4.contains(r1.country) != true) goto L11;
            boolean r5 = true;
        L12:
            if (r5 == false) goto L14;
            return true;
        L14:
            wa r6 = r2.a();
            if (r6 == null) goto L21;
            List<String> r7 = r6.b();
            if (r7 == null) goto L21;
            if (r7.contains(r1.region) != true) goto L21;
            boolean r8 = true;
        L22:
            if (r8 == false) goto L24;
            return true;
        L21:
            r8 = false;
        L11:
            r5 = false;
        L24:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public va() {
    }

    @Nullable
    public final wa a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SECRET_CALL_ENTRANCE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (wa) com.yy.base.utils.json.a.j(r5, wa.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("SecretCallEntranceConfig", "SecretCallEntranceConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("SecretCallEntranceConfig", "SecretCallEntranceConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("SecretCallEntranceConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
