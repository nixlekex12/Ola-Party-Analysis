package com.yy.appbase.unifyconfig.config.opt.ani;

import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class OneAniOptConfigData {
    public OptStrategy active;
    public OptStrategy autoResume;
    public AniOptConfigItemMatchData matchData;
    public OptStrategy resLoad;
    public OptStrategy start;

    public OneAniOptConfigData() {
    }

    public boolean matchBaseContext(String r2, String r3, int r4) {
        AniOptConfigItemMatchData r0 = this.matchData;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isDataInValid() == false) goto L8;
        return false;
    L8:
        return this.matchData.matchBaseContext(r2, r3, r4);
    }
}
