package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseImMsgBeanCursor extends Cursor<BaseImMsgBean> {
    private static final BaseImMsgBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;
    private static final int t = 0;
    private static final int u = 0;
    private static final int v = 0;
    private static final int w = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<BaseImMsgBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BaseImMsgBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BaseImMsgBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BaseImMsgBean_.__ID_GETTER;
        l = BaseImMsgBean_.from.id;
        m = BaseImMsgBean_.role.id;
        n = BaseImMsgBean_.ts.id;
        o = BaseImMsgBean_.msgId.id;
        p = BaseImMsgBean_.flags.id;
        q = BaseImMsgBean_.gid.id;
        r = BaseImMsgBean_.cseq.id;
        s = BaseImMsgBean_.msgState.id;
        t = BaseImMsgBean_.sendTs.id;
        u = BaseImMsgBean_.ext.id;
        v = BaseImMsgBean_.extTwo.id;
        w = BaseImMsgBean_.groupMsgsBeanId.id;
    }

    public BaseImMsgBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BaseImMsgBean_.__INSTANCE, r10);
    }

    private void w(BaseImMsgBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(BaseImMsgBean r3) {
        return k.b(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public long C(BaseImMsgBean r83) {
        ToOne<GroupMsgsBean> r2 = r83.groupMsgsBean;
        if (r2 != 0) goto L5;
    L12:
        String r10 = r83.msgId;
        if (r10 == null) goto L15;
        int r9 = o;
    L16:
        String r12 = r83.gid;
        if (r12 == null) goto L19;
        int r11 = q;
    L20:
        String r14 = r83.cseq;
        if (r14 == null) goto L23;
        int r13 = r;
    L24:
        String r3 = r83.ext;
        if (r3 == null) goto L27;
        int r15 = u;
    L28:
        Cursor.collect400000(this.b, 0, 1, r9, r10, r11, r12, r13, r14, r15, r3);
        String r4 = r83.extTwo;
        if (r4 == null) goto L31;
        int r21 = v;
    L32:
        Cursor.collect313311(this.b, 0, 0, r21, r4, 0, null, 0, null, 0, null, l, r83.from, n, r83.ts, p, r83.flags, m, r83.role, s, r83.msgState, 0, 0, 0, 0.0f, 0, 0.0d);
        long r5 = Cursor.collect313311(this.b, r83.id, 2, 0, null, 0, null, 0, null, 0, null, t, r83.sendTs, w, r83.groupMsgsBean.getTargetId(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r83.id = r5;
        w(r83);
        a(r83.sections, MsgSectionBean.class);
        return r5;
    L31:
        r21 = 0;
        goto L32
    L27:
        r15 = 0;
        goto L28
    L23:
        r13 = 0;
        goto L24
    L19:
        r11 = 0;
        goto L20
    L15:
        r9 = 0;
        goto L16
    L5:
        if (r2.internalRequiresPutTarget() == false) goto L12;
        Closeable r6 = k(GroupMsgsBean.class);
        r2.internalPutTarget(r6);     // Catch: Throwable -> L9
        r6.close();
    L9:
        th = move-exception;
        r6.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(BaseImMsgBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BaseImMsgBean r3) {
        return C(r3);
    }
}
