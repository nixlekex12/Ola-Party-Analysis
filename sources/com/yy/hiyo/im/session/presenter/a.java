package com.yy.hiyo.im.session.presenter;

import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    public a() {
        this.d = new com.yy.hiyo.im.session.bean.f(1, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(5, com.yy.hiyo.im.session.model.a.class, com.yy.hiyo.im.session.model.b.class);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.d, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.e, this);
    }

    public void D(List<ChatSession> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L21;
        int r0 = ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.h.class)).Zv(5);
        if (r0 == (-1)) goto L20;
        ChatSession r1 = v("-4");
        if (r1 != null) goto L11;
        return;
    L11:
        r4.remove(r1);
        if (r0 >= 0) goto L15;
        r0 = 0;
    L15:
        if (r4.size() >= r0) goto L17;
        r0 = r4.size();
    L17:
        r4.add(r0, r1);
        return;
    L20:
        return;
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(@NotNull ChatSession r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    @NotNull
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        int r4 = r3.a;
        if (r4 != com.yy.hiyo.im.session.constant.b.d) goto L16;
        int r5 = ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.h.class)).Zv(5);
        if (r5 != (-1)) goto L7;
        return;
    L7:
        ChatSession r0 = v("-4");
        Object r1 = r0;
        if (r0 != null) goto L13;
        com.yy.hiyo.im.session.model.b r2 = new com.yy.hiyo.im.session.model.b();
        r2.H0(ServiceManagerProxy.d());
        com.yy.hiyo.im.session.h.a r6 = this.b;
        r1 = r2;
        if (r6 == null) goto L13;
        r6.m(r2, r5);
        r1 = r2;
    L13:
        if ((r1 instanceof com.yy.hiyo.im.session.model.b) == false) goto L31;
        ((com.yy.hiyo.im.session.model.b) r1).G0("");
        return;
    L31:
        return;
    L16:
        if (r4 != com.yy.hiyo.im.session.constant.b.e) goto L33;
        ChatSession r7 = v("-4");
        if ((r7 instanceof com.yy.hiyo.im.session.model.b) == false) goto L34;
        com.yy.base.event.kvo.e r8 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r8 instanceof ImModuleData) == false) goto L35;
        List<ChatSession> r9 = ((ImModuleData) r8).normalChatSessions.f();
        if (r9 != null) goto L24;
        return;
    L24:
        if (r9.contains(r7) == true) goto L26;
        return;
    L26:
        if (r9.size() != 1) goto L38;
        com.yy.hiyo.im.session.h.a r10 = this.b;
        if (r10 == null) goto L39;
        r10.l(r7, false);
        return;
    L39:
        return;
    L38:
        return;
    L35:
        return;
    L34:
        return;
    }
}
