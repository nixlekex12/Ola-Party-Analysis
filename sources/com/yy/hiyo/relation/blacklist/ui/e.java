package com.yy.hiyo.relation.blacklist.ui;

import android.os.Message;
import androidx.annotation.NonNull;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.relation.base.RelationModuleData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e extends l {
    private BlacklistWindow a;
    private final com.yy.base.event.kvo.helper.a b;

    class a implements t {
        final /* synthetic */ List a;
        final /* synthetic */ e b;

        a(e r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(a r0) {
            r0.d();
        }

        private /* synthetic */ void d() {
            e.tO(this.b, Collections.emptyList());
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r2, long r3) {
            m.d("BlacklistController", "request user info error code: %s , msg: %s", new Object[]{Long.valueOf(r3), r2});
            u.W(new d(this));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r10) {
            if (r10.isEmpty() == false) goto L7;
            e r11 = this.b;
            List r0 = Collections.emptyList();
        L5:
            e.tO(r11, r0);
            return;
        L7:
            r0 = new ArrayList(r10.size());
            Iterator<UserInfoKS> r12 = r10.iterator();
        L9:
            if (r12.hasNext() == false) goto L16;
            UserInfoKS r1 = r12.next();
            Iterator r2 = this.a.iterator();
        L12:
            if (r2.hasNext() == false) goto L9;
            BlacklistInfo r3 = (BlacklistInfo) r2.next();
            if (r1.uid != r3.getUid()) goto L12;
            r0.add(new com.yy.hiyo.relation.base.blacklist.data.a(r3, r1));
            goto L12
        L16:
            Collections.sort(r0, new b());
            r11 = this.b;
            goto L5
        }
    }

    static class b implements Comparator<com.yy.hiyo.relation.base.blacklist.data.a> {
        b() {
        }

        public int a(com.yy.hiyo.relation.base.blacklist.data.a r4, com.yy.hiyo.relation.base.blacklist.data.a r5) {
            long r0 = r5.a().getTimestamp() - r4.a().getTimestamp();
            if (r0 >= 0) goto L5;
            return -1;
        L5:
            if (r0 <= 0) goto L7;
            return 1;
        L7:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.relation.base.blacklist.data.a r1, com.yy.hiyo.relation.base.blacklist.data.a r2) {
            return a(r1, r2);
        }
    }

    public e(com.yy.framework.core.m r1) {
        super(r1);
        this.b = new com.yy.base.event.kvo.helper.a(this);
    }

    static /* synthetic */ void tO(e r0, List r1) {
        r0.vO(r1);
    }

    private void uO(List<BlacklistInfo> r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator<BlacklistInfo> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        BlacklistInfo r2 = r1.next();
        if (r2 == null) goto L4;
        r0.add(Long.valueOf(r2.getUid()));
        goto L4
    L9:
        ((g0) getServiceManager().U(g0.class)).O6(r0, new a(this, r5));
    }

    private void vO(List<com.yy.hiyo.relation.base.blacklist.data.a> r2) {
        BlacklistWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPager() == null) goto L9;
        this.a.getPager().pc(r2);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 != com.yy.hiyo.user.base.e.a) goto L12;
        if (this.a != this.mWindowMgr.f()) goto L8;
        return;
    L8:
        if (this.a != null) goto L10;
        this.a = new BlacklistWindow(this.mContext, this);
    L10:
        this.mWindowMgr.r(this.a, true);
        return;
    L12:
        if (r4 != com.yy.hiyo.user.base.e.b) goto L18;
        BlacklistWindow r5 = this.a;
        if (r5 == null) goto L19;
        this.mWindowMgr.p(true, r5);
        this.a = null;
        return;
    L19:
        return;
    }

    @KvoMethodAnnotation(name = "blacklist", sourceClass = RelationModuleData.class)
    public void onBlacklistUpdate(com.yy.base.event.kvo.b r2) {
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
    L9:
        vO(Collections.emptyList());
        return;
    L5:
        if (r3.isEmpty() == true) goto L9;
        uO(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        RelationModuleData r3 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).M();
        this.b.d(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.b.a();
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }

    public void t() {
        sendMessage(com.yy.hiyo.user.base.e.b);
    }
}
