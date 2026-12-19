package com.yy.appbase.paneldialog;

import android.os.Message;
import com.yy.framework.core.d;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes5.dex */
public class b extends l {
    public b(m r1) {
        super(r1);
    }

    private void tO(com.yy.framework.core.ui.l r5) {
        com.yy.base.logger.m.l("PanelDialogController", "showPanelDialog %s", new Object[]{r5});
        if ((getCurrentWindow() instanceof DefaultWindow) == false) goto L6;
        ((DefaultWindow) getCurrentWindow()).getPanelLayer().xc(r5, false);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != d.SHOW_PANEL_DIALOG) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof com.yy.framework.core.ui.l) == false) goto L13;
        tO((com.yy.framework.core.ui.l) r4);
        return;
    L13:
        return;
    L8:
        if (r0 != d.SHOW_PANEL_DIALOG_WEB_VIEW) goto L15;
        Object r5 = r3.obj;
        if ((r5 instanceof String) == false) goto L16;
        a r1 = new a(this.mContext);
        r1.setData((String) r5);
        tO(r1);
        return;
    L16:
        return;
    }
}
