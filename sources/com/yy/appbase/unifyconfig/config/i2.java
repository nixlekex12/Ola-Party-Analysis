package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class i2 extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    public static class a {

        @SerializedName("dialogHeight")
        private float a;

        @SerializedName("heightUsePercent")
        private boolean b;

        @SerializedName("jumpUrl")
        private String c;

        @SerializedName("pJumpUrl")
        private String d;

        public a() {
        }

        public float a() {
            return this.a;
        }

        public String b() {
            return this.c;
        }

        public boolean c() {
            return this.b;
        }
    }

    public i2() {
    }

    public a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CHARM_VALUE_JUMP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        this.a = (a) com.yy.base.utils.json.a.j(r3, a.class);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d("CharmValueJumpConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
