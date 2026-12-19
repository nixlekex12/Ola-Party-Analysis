package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.push.PushControlConfig;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class n9 extends com.yy.appbase.unifyconfig.config.a {
    private PushControlConfig a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ n9 b;

        a(n9 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.filestorage.b.l().D(true, this.a, "PushClearBossConfig");
        }
    }

    public n9() {
    }

    public PushControlConfig a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.PUSH_CLEAR_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (com.yy.base.utils.p1.E(r4) == true) goto L9;
        PushControlConfig r0 = (PushControlConfig) com.yy.base.utils.json.a.j(r4, PushControlConfig.class);
        this.a = r0;
        if (r0 == null) goto L7;
        com.yy.base.utils.d1.u("push_token_report_opt", r0.pushTokenUploadOpt);
        com.yy.base.utils.d1.x("push_token_report_interval", this.a.pushTokenUploadInterval);
        com.yy.base.utils.d1.y("push_sdk_domain", this.a.pushSdkDomain);
        com.yy.base.utils.d1.y("push_sdk_domain_test", this.a.pushSdkDomainTest);
        com.yy.base.utils.d1.u("push_statistic_enable", this.a.pushStatisticEnable);
        com.yy.base.utils.d1.u("push_use_grace", this.a.pushUseGrace);
        com.yy.base.utils.d1.u("push_fetch_use_http", this.a.fetchOutlineHttp);
        com.yy.base.utils.d1.u("push_fetch_msg", this.a.fetchOutlineMsg);
        com.yy.base.utils.d1.u("push_login_report_opt", this.a.pushLoginReportOpt);
        com.yy.base.utils.d1.u("push_bind_account_opt", this.a.bindAccountOpt);
        com.yy.base.utils.d1.x("push_bind_account_interval", this.a.bindAccountInterval);
        com.yy.base.utils.d1.u("push_fetch_service_use_bind", this.a.pushFetchServiceUseBind);
        com.yy.base.utils.d1.w("push_sdk_new_stat_sample", this.a.pushSdkNewStatSample);
        com.yy.base.utils.d1.u("push_oppo_passthrough_enable", this.a.oppoPushPassthroughEnable);
    L7:
        com.yy.base.taskexecutor.u.A().execute(new a(this, r4));
        return;
    }
}
