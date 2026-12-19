package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseCImMsgBeanCursor extends Cursor<BaseCImMsgBean> {
    private static final int A = 0;
    private static final int B = 0;
    private static final BaseCImMsgBean_.a k = null;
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
    private static final int x = 0;
    private static final int y = 0;
    private static final int z = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<BaseCImMsgBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<BaseCImMsgBean> a(Transaction r2, long r3, BoxStore r5) {
            return new BaseCImMsgBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = BaseCImMsgBean_.__ID_GETTER;
        l = BaseCImMsgBean_.from.id;
        m = BaseCImMsgBean_.role.id;
        n = BaseCImMsgBean_.ts.id;
        o = BaseCImMsgBean_.msgId.id;
        p = BaseCImMsgBean_.flags.id;
        q = BaseCImMsgBean_.cid.id;
        r = BaseCImMsgBean_.cseq.id;
        s = BaseCImMsgBean_.msgState.id;
        t = BaseCImMsgBean_.sendTs.id;
        u = BaseCImMsgBean_.ext.id;
        v = BaseCImMsgBean_.extTwo.id;
        w = BaseCImMsgBean_.pid.id;
        x = BaseCImMsgBean_.cname.id;
        y = BaseCImMsgBean_.nick.id;
        z = BaseCImMsgBean_.avatar.id;
        A = BaseCImMsgBean_.sex.id;
        B = BaseCImMsgBean_.groupMsgsBeanId.id;
    }

    public BaseCImMsgBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, BaseCImMsgBean_.__INSTANCE, r10);
    }

    private void w(BaseCImMsgBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(BaseCImMsgBean r3) {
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
    public long C(BaseCImMsgBean r95) {
        ToOne<ChannelMsgsBean> r2 = r95.groupMsgsBean;
        if (r2 != 0) goto L5;
    L12:
        String r10 = r95.msgId;
        if (r10 == null) goto L15;
        int r9 = o;
    L16:
        String r12 = r95.cid;
        if (r12 == null) goto L19;
        int r11 = q;
    L20:
        String r14 = r95.cseq;
        if (r14 == null) goto L23;
        int r13 = r;
    L24:
        String r3 = r95.ext;
        if (r3 == null) goto L27;
        int r15 = u;
    L28:
        Cursor.collect400000(this.b, 0, 1, r9, r10, r11, r12, r13, r14, r15, r3);
        String r4 = r95.extTwo;
        if (r4 == null) goto L31;
        int r21 = v;
    L32:
        String r5 = r95.pid;
        if (r5 == null) goto L35;
        int r23 = w;
    L36:
        String r6 = r95.cname;
        if (r6 == null) goto L39;
        int r25 = x;
    L40:
        String r7 = r95.nick;
        if (r7 == null) goto L43;
        int r27 = y;
    L44:
        Cursor.collect400000(this.b, 0, 0, r21, r4, r23, r5, r25, r6, r27, r7);
        String r8 = r95.avatar;
        if (r8 == null) goto L47;
        int r33 = z;
    L48:
        Cursor.collect313311(this.b, 0, 0, r33, r8, 0, null, 0, null, 0, null, l, r95.from, n, r95.ts, p, r95.flags, m, r95.role, s, r95.msgState, A, r95.sex, 0, 0.0f, 0, 0.0d);
        long r16 = Cursor.collect313311(this.b, r95.id, 2, 0, null, 0, null, 0, null, 0, null, t, r95.sendTs, B, r95.groupMsgsBean.getTargetId(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r95.id = r16;
        w(r95);
        a(r95.sections, CMsgSectionBean.class);
        return r16;
    L47:
        r33 = 0;
        goto L48
    L43:
        r27 = 0;
        goto L44
    L39:
        r25 = 0;
        goto L40
    L35:
        r23 = 0;
        goto L36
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
        Closeable r17 = k(ChannelMsgsBean.class);
        r2.internalPutTarget(r17);     // Catch: Throwable -> L9
        r17.close();
    L9:
        th = move-exception;
        r17.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(BaseCImMsgBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(BaseCImMsgBean r3) {
        return C(r3);
    }
}
