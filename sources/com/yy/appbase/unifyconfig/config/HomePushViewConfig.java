package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HomePushViewConfig extends a {
    public HomePushViewConfigData a;

    @DontProguardClass
    public class HomePushViewConfigData {
        public int autoDismiss;
        public int interval;
        public int stayHome;
        public List<GameTextData> textList;
        final /* synthetic */ HomePushViewConfig this$0;

        @DontProguardClass
        public class GameTextData {
            public String gid;
            public String text;
            final /* synthetic */ HomePushViewConfigData this$1;

            public GameTextData(HomePushViewConfigData r1) {
                this.this$1 = r1;
            }
        }

        public HomePushViewConfigData(HomePushViewConfig r1) {
            this.this$0 = r1;
        }
    }

    public HomePushViewConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.HOME_PUSH_VIEW_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r6) {
        if (com.yy.base.g.f == false) goto L7;
        if (r6 == null) goto L7;
        com.yy.base.logger.m.l("HomePushViewConfig", "configs = " + r6, new Object[0]);
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L9;
        return;
    L9:
        if (com.yy.appbase.account.b.n() <= 0) goto L19;
        this.a = (HomePushViewConfigData) com.yy.base.utils.json.a.j(r6, HomePushViewConfigData.class);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
