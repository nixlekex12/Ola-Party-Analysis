package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a9 extends com.yy.appbase.unifyconfig.config.a {
    public a a;

    public static class a {

        @SerializedName("list")
        public List<Object> a;

        public a() {
        }
    }

    public a9() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.PK_PUNISH_TEXT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        this.a = (a) com.yy.base.utils.json.a.j(r2, a.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
