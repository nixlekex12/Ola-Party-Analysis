package com.yy.hiyo.im.session.model;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.ImModuleData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class r extends ChatSession<s> {
    private ChatSession V;
    private boolean W;
    private com.yy.base.event.kvo.helper.a X;

    public r(s r2) {
        super(8, r2);
    }

    private void E0() {
        ChatSession r2 = this.V;
        if (com.yy.base.utils.r.a(new Object[]{r2, r2.getTitle(), this.V.B()}) == true) goto L6;
        t0(TextUtils.concat(new CharSequence[]{this.V.getTitle(), ": ", this.V.B()}));
        return;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        if (this.X != null) goto L5;
        this.X = new com.yy.base.event.kvo.helper.a(this);
    L5:
        T(1);
        List<ChatSession> r1 = q().a;
        new ArrayList();
        v0(x0.k(R.string.im_game_entrance_session));
        w0(true);
        Z(R.drawable.icon_game_entrance_session);
        o0("-6");
        n0("0");
        if (com.yy.base.utils.r.f(r1) == true) goto L13;
        ChatSession r2 = r1.get(0);
        this.V = r2;
        E0();
        u0(r2.C());
        l0(r2.w());
        ImModuleData r3 = (ImModuleData) com.yy.appbase.kvomodule.e.k(ImModule.class);
        if (r3 != null) goto L10;
        return;
    L10:
        if (this.W == true) goto L15;
        this.X.d(r3.mGamePublicSessionUnread);
        this.W = true;
        return;
    L15:
        return;
    }

    @KvoMethodAnnotation(name = "count", sourceClass = SessionUnread.class, thread = 1)
    public void onUnReadChange(com.yy.base.event.kvo.b r4) {
        Integer r5 = (Integer) r4.n(0);
        com.yy.base.logger.m.l("GamePublicEntranceSession", "onUnReadChange %s", new Object[]{r5});
        x0(r5.intValue());
    }

    @KvoMethodAnnotation(name = "redPoints", sourceClass = SessionUnread.class, thread = 1)
    public void onUnReadTypeChange(com.yy.base.event.kvo.b r6) {
        Boolean r7 = (Boolean) r6.n(Boolean.FALSE);
        com.yy.base.logger.m.l("GamePublicEntranceSession", "onUnReadType %s", new Object[]{r7});
        if (r7.booleanValue() == false) goto L5;
        y0(1);
        return;
    L5:
        y0(0);
    }
}
