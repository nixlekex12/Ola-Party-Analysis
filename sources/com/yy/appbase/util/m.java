package com.yy.appbase.util;

import android.app.Activity;
import android.view.Window;
import javax.annotation.Nonnull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    public m() {
    }

    public void a(@Nonnull Activity r2) {
        com.yy.base.logger.m.o();
        if (r2 == null) goto L8;
        Window r3 = r2.getWindow();
        if (r3 == null) goto L9;
        r3.addFlags(TJ.FLAG_FORCESSE3);
        com.yy.base.logger.m.o();
        return;
    L9:
        return;
    }

    public void b(@Nonnull Activity r2) {
        com.yy.base.logger.m.o();
        if (r2 == null) goto L8;
        Window r3 = r2.getWindow();
        if (r3 == null) goto L9;
        r3.clearFlags(TJ.FLAG_FORCESSE3);
        com.yy.base.logger.m.o();
        return;
    L9:
        return;
    }
}
