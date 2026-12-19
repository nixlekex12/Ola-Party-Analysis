package com.yy.game.module.gameroom.expressionbar;

import android.view.View;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b extends com.yy.game.gamemodule.base.ui.a implements e {
    private GameInfo b;
    private a c;
    private final HashMap<Integer, a> d;
    private d f;

    public b(d r1, m r2) {
        super(r1, r2);
        this.d = new HashMap();
        this.f = r1;
    }

    @Override // com.yy.game.module.gameroom.expressionbar.e
    public void A3(EmojiBean r2) {
        d r0 = this.f;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public View tO() {
        return new f(this).a(this.mContext);
    }

    public View uO(GameInfo r6) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.w("ExpressBarController", "create top bar with template is null", new Object[0]);
        return null;
    L6:
        this.b = r6;
        com.yy.base.logger.m.l("ExpressBarController", "create top bar with mCurrentType type: %s, mCurrentTemplate: %s", new Object[]{r6.toString(), this.b.toString()});
        if (r6.getRoomTemplate() != 1) goto L17;
        a r0 = this.d.get(Integer.valueOf(r6.getScreenDire()));
        if (r0 == null) goto L11;
    L18:
        View r7 = r0.a(this.mContext);
        this.c = r0;
        return r7;
    L11:
        if (r6.getScreenDire() != 1) goto L14;
        r0 = new f(this);
    L16:
        this.d.put(Integer.valueOf(r6.getScreenDire()), r0);
        goto L18
    L14:
        if (r6.getScreenDire() != 2) goto L16;
        r0 = new c(this);
        goto L16
    L17:
        r0 = new f(this);
        goto L18
    }

    public View vO() {
        return new c(this).a(this.mContext);
    }
}
