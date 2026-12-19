package com.yy.hiyo.user.profile;

import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.moduledata.UserInfoModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class x2 extends com.yy.appbase.kvomodule.c<UserInfoModuleData> implements com.yy.appbase.kvomodule.module.c {

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.service.callback.a0 b;
        final /* synthetic */ x2 c;

        a(x2 r1, List r2, com.yy.appbase.service.callback.a0 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.z(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.a0 a;
        final /* synthetic */ List b;
        final /* synthetic */ x2 c;

        b(x2 r1, com.yy.appbase.service.callback.a0 r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.callback.a0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r0.id(), this.b);
            return;
        }
    }

    class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ com.yy.appbase.service.callback.a0 a;
        final /* synthetic */ x2 b;

        c(x2 r1, com.yy.appbase.service.callback.a0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r3, long r4) {
            StringBuilder r5 = new StringBuilder();
            r5.append("getUserInfos onError ");
            if (r3 == null) goto L5;
            String r0 = r3;
        L6:
            r5.append(r0);
            com.yy.base.logger.m.l("UserInfoModuleImpl", r5.toString(), new Object[0]);
            com.yy.appbase.service.callback.a0 r6 = this.a;
            if (r6 == null) goto L14;
            int r1 = r6.id();
            if (r3 != null) goto L12;
            r3 = "";
        L12:
            r6.a(r1, r3, "");
            return;
        L14:
            return;
        L5:
            r0 = "";
            goto L6
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r3) {
            com.yy.appbase.service.callback.a0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r0.id(), r3);
            return;
        }
    }

    public x2(UserInfoModuleData r1) {
        super(r1);
    }

    @Override // com.yy.appbase.kvomodule.module.c
    public void S(long r2) {
        ((UserInfoModuleData) this.d).headFrameType.setValue("headFrameType", Long.valueOf(r2));
    }

    @Override // com.yy.appbase.kvomodule.module.c
    public UserInfoKS p(long r3, com.yy.appbase.service.callback.a0 r5) {
        ArrayList r0 = new ArrayList(1);
        r0.add(Long.valueOf(r3));
        List<UserInfoKS> r4 = z(r0, r5);
        if (r4 != null) goto L5;
    L7:
        return null;
    L5:
        if (r4.isEmpty() == true) goto L7;
        return r4.get(0);
    }

    @Override // com.yy.appbase.kvomodule.module.c
    public HeadFrameType p0() {
        return ((UserInfoModuleData) this.d).headFrameType;
    }

    @Override // com.yy.appbase.kvomodule.module.c
    public List<UserInfoKS> z(List<Long> r11, com.yy.appbase.service.callback.a0 r12) {
        if (r11 != null) goto L5;
    L29:
        if (r12 == null) goto L40;
        r12.a(r12.id(), "input params empty", "");
        return null;
    L40:
        return null;
    L5:
        if (r11.isEmpty() == true) goto L29;
        ArrayList r1 = new ArrayList(r11.size());
        Iterator<Long> r2 = r11.iterator();
    L9:
        if (r2.hasNext() == false) goto L14;
        Long r3 = r2.next();
        if (r3 == null) goto L9;
        r1.add(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r3.longValue()));
        goto L9
    L14:
        if (this.b == true) goto L17;
        w0(new a(this, r11, r12));
        com.yy.base.logger.m.l("UserInfoModuleImpl", "cache getUserInfos task", new Object[0]);
        return r1;
    L17:
        ArrayList r4 = new ArrayList();
        Iterator<Long> r5 = r11.iterator();
    L19:
        if (r5.hasNext() == false) goto L25;
        Long r6 = r5.next();
        UserInfoKS r7 = ((com.yy.appbase.service.g0) z0().U(com.yy.appbase.service.g0.class)).u3(r6.longValue());
        if (r7.ver <= 0) goto L25;
        r4.add(r7);
    L25:
        if (r4.size() != r11.size()) goto L27;
        com.yy.base.taskexecutor.u.W(new b(this, r12, r4));
    L28:
        return r1;
    L27:
        ((com.yy.appbase.service.g0) z0().U(com.yy.appbase.service.g0.class)).O6(r11, new c(this, r12));
        goto L28
    }
}
