package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public final class CMsgSectionBeanCursor extends Cursor<CMsgSectionBean> {
    private static final CMsgSectionBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<CMsgSectionBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<CMsgSectionBean> a(Transaction r2, long r3, BoxStore r5) {
            return new CMsgSectionBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = CMsgSectionBean_.__ID_GETTER;
        l = CMsgSectionBean_.type.id;
        m = CMsgSectionBean_.color.id;
        n = CMsgSectionBean_.content.id;
        o = CMsgSectionBean_.extention.id;
        p = CMsgSectionBean_.jump.id;
        q = CMsgSectionBean_.ext.id;
        r = CMsgSectionBean_.extTwo.id;
        s = CMsgSectionBean_.groupMsgBeanId.id;
    }

    public CMsgSectionBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, CMsgSectionBean_.__INSTANCE, r10);
    }

    private void w(CMsgSectionBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(CMsgSectionBean r3) {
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
    public long C(CMsgSectionBean r50) {
        ToOne<BaseCImMsgBean> r2 = r50.groupMsgBean;
        if (r2 != 0) goto L5;
    L12:
        String r10 = r50.color;
        if (r10 == null) goto L15;
        int r9 = m;
    L16:
        String r12 = r50.content;
        if (r12 == null) goto L19;
        int r11 = n;
    L20:
        String r14 = r50.extention;
        if (r14 == null) goto L23;
        int r13 = o;
    L24:
        String r3 = r50.jump;
        if (r3 == null) goto L27;
        int r15 = p;
    L28:
        Cursor.collect400000(this.b, 0, 1, r9, r10, r11, r12, r13, r14, r15, r3);
        String r4 = r50.ext;
        if (r4 == null) goto L31;
        int r21 = q;
    L32:
        String r5 = r50.extTwo;
        if (r5 == null) goto L35;
        int r23 = r;
    L36:
        long r6 = Cursor.collect313311(this.b, r50.id, 2, r21, r4, r23, r5, 0, null, 0, null, s, r50.groupMsgBean.getTargetId(), l, r50.type, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r6;
        w(r50);
        return r6;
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
        Closeable r7 = k(BaseCImMsgBean.class);
        r2.internalPutTarget(r7);     // Catch: Throwable -> L9
        r7.close();
    L9:
        th = move-exception;
        r7.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(CMsgSectionBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(CMsgSectionBean r3) {
        return C(r3);
    }
}
