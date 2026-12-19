package com.yy.appbase.unifyconfig.config.opt.ani;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class AniOptConfigItemMatchData {
    public String idName;
    public int idValue;
    public String listener;
    public int listenerMatchType;
    public String tag;
    public String uri;
    public String windowName;

    public AniOptConfigItemMatchData() {
    }

    public boolean isDataInValid() {
        if (p1.E(this.windowName) == true) goto L5;
    L15:
        return false;
    L5:
        if (p1.E(this.idName) == false) goto L15;
        if (this.idValue > 0) goto L15;
        if (p1.E(this.tag) == false) goto L15;
        if (p1.E(this.listener) == false) goto L15;
        if (this.listenerMatchType > 0) goto L15;
        return true;
    }

    public boolean matchBaseContext(String r3, String r4, int r5) {
        if (p1.G(this.windowName) == false) goto L8;
        if (p1.k(r3, this.windowName) == true) goto L8;
        return false;
    L8:
        if (p1.G(this.tag) == true) goto L10;
    L12:
        int r6 = this.idValue;
        if (r6 <= 0) goto L16;
        if (r6 == r5) goto L18;
        return false;
    L18:
        return true;
    L16:
        return true;
    L10:
        if (p1.k(r4, this.tag) == true) goto L12;
        return false;
    }

    public boolean matchId(String r2) {
        if (p1.G(this.idName) == true) goto L5;
        return true;
    L5:
        if (p1.k(r2, this.idName) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public boolean matchListener(String r5) {
        if (p1.E(this.listener) == false) goto L6;
        return true;
    L6:
        if (p1.E(r5) == false) goto L9;
        return false;
    L9:
        if (this.listenerMatchType != 1) goto L14;
        if (p1.k(this.listener, r5) == true) goto L14;
        return false;
    L14:
        if (this.listenerMatchType != 2) goto L19;
        if (r5.contains(this.listener) == true) goto L19;
        return false;
    L19:
        if (this.listenerMatchType != 3) goto L24;
        if (r5.startsWith(this.listener) == true) goto L24;
        return false;
    L24:
        if (this.listenerMatchType == 4) goto L26;
    L28:
        return true;
    L26:
        if (r5.endsWith(this.listener) == true) goto L28;
        return false;
    }
}
