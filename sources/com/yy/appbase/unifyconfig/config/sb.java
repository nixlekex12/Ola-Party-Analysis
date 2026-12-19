package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class sb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private rb a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_COMMON_CONFIG);
            if ((r0 instanceof sb) == false) goto L13;
            UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
            Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
            String r2 = r1.country;
            rb r3 = sb.a((sb) r0);
            if (r3 == null) goto L14;
            Map<String, String> r4 = r3.a();
            if (r4 == null) goto L15;
            String r5 = r4.get(r2);
            if (r5 != null) goto L12;
            return "MLBB";
        L12:
            return r5;
        L15:
            return "MLBB";
        L14:
            return "MLBB";
        L13:
            return "MLBB";
        }

        public final int b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            if (TextUtils.isEmpty(r4) == false) goto L5;
            return 5;
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_COMMON_CONFIG);
            if ((r0 instanceof sb) == false) goto L15;
            rb r1 = sb.a((sb) r0);
            if (r1 == null) goto L16;
            Map<String, Integer> r2 = r1.b();
            if (r2 == null) goto L17;
            Integer r5 = r2.get(r4);
            if (r5 != null) goto L14;
            return 5;
        L14:
            return r5.intValue();
        L17:
            return 5;
        L16:
            return 5;
        L15:
            return 5;
        }

        public final long c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_COMMON_CONFIG);
            if ((r0 instanceof sb) == false) goto L10;
            rb r1 = sb.a((sb) r0);
            if (r1 == null) goto L7;
            int r2 = r1.c();
        L9:
            return com.yy.base.utils.s1.d.c(r2);
        L7:
            r2 = 0;
            goto L9
        L10:
            return 0;
        }

        public final int d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_COMMON_CONFIG);
            if ((r0 instanceof sb) == false) goto L8;
            rb r1 = sb.a((sb) r0);
            if (r1 != null) goto L7;
            return 0;
        L7:
            return r1.d();
        L8:
            return 0;
        }

        public final int e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_COMMON_CONFIG);
            if ((r0 instanceof sb) == false) goto L8;
            rb r1 = sb.a((sb) r0);
            if (r1 != null) goto L7;
            return 0;
        L7:
            return r1.e();
        L8:
            return 0;
        }
    }

    static {
        b = new a(null);
    }

    public sb() {
    }

    public static final /* synthetic */ rb a(sb r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (kotlin.text.h.C(r3) == true) goto L13;
        this.a = (rb) com.yy.base.utils.json.a.j(r3, rb.class);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpCommonConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    }
}
