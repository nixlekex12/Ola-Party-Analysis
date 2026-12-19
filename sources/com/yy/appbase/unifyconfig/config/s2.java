package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class s2 extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    public static class a {

        @SerializedName("jumpUrl")
        private String a;

        @SerializedName("jumpLiveUrl")
        private String b;

        public a() {
            this.a = UriProvider.g + "/a/rank-aggregation/index.html?page=party";
            this.b = UriProvider.g + "/a/rank-aggregation/index.html?page=live";
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }
    }

    public s2() {
        this.a = new a();
    }

    public a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CONTRIBUTION_CHARSMA_JUMP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("ContributionCharismaJumpConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    L4:
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.logger.m.l("ContributionCharismaJumpConfig", "parseConfig:" + r5, new Object[0]);     // Catch: Exception -> L8
    L6:
        this.a = (a) com.yy.base.utils.json.a.j(r5, a.class);     // Catch: Exception -> L8
    }
}
