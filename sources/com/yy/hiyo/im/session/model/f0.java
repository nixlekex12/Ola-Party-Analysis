package com.yy.hiyo.im.session.model;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.ImModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f0 extends ChatSession<g0> {
    private ChatSession V;
    private com.yy.base.event.kvo.helper.a W;

    public f0(g0 r2) {
        super(4, r2);
    }

    private void E0(UserInfoKS r7) {
        ChatSession r2 = this.V;
        if (com.yy.base.utils.r.a(new Object[]{r7, r7.nick, r2, r2.B()}) == true) goto L6;
        t0(TextUtils.concat(new CharSequence[]{r7.nick, ":", this.V.B()}));
        return;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        if (this.W != null) goto L5;
        this.W = new com.yy.base.event.kvo.helper.a(this);
    L5:
        g0 r0 = q();
        T(2);
        y0(1);
        w0(true);
        V(R.drawable.shape_corner_59c1ff);
        Z(R.drawable.shape_corner_33000000);
        v0(x0.k(R.string.title_stranger_message));
        o0("-3");
        n0("0");
        List<ChatSession> r1 = r0.a;
        com.yy.appbase.service.g0 r3 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (com.yy.base.utils.r.f(r1) == true) goto L37;
        ArrayList r4 = new ArrayList(r1.size());
        Iterator<ChatSession> r5 = r1.iterator();
    L9:
        if (r5.hasNext() == false) goto L18;
        List<String> r6 = r5.next().e();
        if (r6 != null) goto L14;
        r6 = new ArrayList(1);
    L14:
        if (r6.isEmpty() == false) goto L16;
        r6.add("");
    L16:
        r4.add(r6.get(0));
        if (r4.size() < 4) goto L9;
    L18:
        U(r4);
        if (r4.size() <= 1) goto L21;
        T(2);
    L22:
        ChatSession r2 = r1.get(0);
        this.V = r2;
        u0(r2.C());
        l0(r2.C());
        UserInfoKS r7 = r2.c();
        if (r7 != null) goto L25;
        r7 = r3.u3(r2.getUid());
    L25:
        if (r7 != null) goto L27;
    L30:
        y0(1);
        ImModuleData r8 = (ImModuleData) com.yy.appbase.kvomodule.e.k(ImModule.class);
        if (r8 == null) goto L38;
        this.W.d(r8.mStrangerSessionUnread);
        return;
    L38:
        return;
    L27:
        if (r7.isLoadFinish() == false) goto L29;
        E0(r7);
        goto L30
    L29:
        this.W.d(r7);
        goto L30
    L21:
        T(0);
        goto L22
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void k0(int r2) {
        if (com.yy.base.utils.g.e() == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("Cannot Set present weight");
    }

    @KvoMethodAnnotation(name = "count", sourceClass = SessionUnread.class)
    public void onUnReadChange(com.yy.base.event.kvo.b r4) {
        Integer r5 = (Integer) r4.n(0);
        com.yy.base.logger.m.l("StrangerEntranceSession", "sender:%s", new Object[]{r5});
        x0(r5.intValue());
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void onUserInfoChange(com.yy.base.event.kvo.b r2) {
        if (this.V == null) goto L6;
        E0((UserInfoKS) r2.t());
        return;
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public int v() {
        return 3;
    }
}
