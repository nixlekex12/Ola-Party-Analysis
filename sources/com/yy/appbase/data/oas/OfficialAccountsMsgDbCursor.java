package com.yy.appbase.data.oas;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.internal.b;
import io.objectbox.relation.ToOne;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public final class OfficialAccountsMsgDbCursor extends Cursor<OfficialAccountsMsgDb> {
    private static final OfficialAccountsMsgDb_.a k = null;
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

    @Internal
    static final class a implements b<OfficialAccountsMsgDb> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<OfficialAccountsMsgDb> a(Transaction r2, long r3, BoxStore r5) {
            return new OfficialAccountsMsgDbCursor(r2, r3, r5);
        }
    }

    static {
        k = OfficialAccountsMsgDb_.__ID_GETTER;
        l = OfficialAccountsMsgDb_.msgId.id;
        m = OfficialAccountsMsgDb_.imgUrl.id;
        n = OfficialAccountsMsgDb_.text.id;
        o = OfficialAccountsMsgDb_.jumpUrl.id;
        p = OfficialAccountsMsgDb_.ownerId.id;
        q = OfficialAccountsMsgDb_.saType.id;
        r = OfficialAccountsMsgDb_.msgStyle.id;
        s = OfficialAccountsMsgDb_.payload.id;
        t = OfficialAccountsMsgDb_.ts.id;
        u = OfficialAccountsMsgDb_.param.id;
        v = OfficialAccountsMsgDb_.oaDbId.id;
    }

    public OfficialAccountsMsgDbCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, OfficialAccountsMsgDb_.__INSTANCE, r10);
    }

    private void w(OfficialAccountsMsgDb r2) {
        r2.__boxStore = this.d;
    }

    public long B(OfficialAccountsMsgDb r3) {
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
    public long C(OfficialAccountsMsgDb r50) {
        ToOne<OfficialAccountsDb> r2 = r50.oaDb;
        if (r2 != 0) goto L5;
    L12:
        String r10 = r50.msgId;
        if (r10 == null) goto L15;
        int r9 = l;
    L16:
        String r12 = r50.imgUrl;
        if (r12 == null) goto L19;
        int r11 = m;
    L20:
        String r14 = r50.text;
        if (r14 == null) goto L23;
        int r13 = n;
    L24:
        String r3 = r50.jumpUrl;
        if (r3 == null) goto L27;
        int r15 = o;
    L28:
        Cursor.collect400000(this.b, 0, 1, r9, r10, r11, r12, r13, r14, r15, r3);
        String r4 = r50.ownerId;
        if (r4 == null) goto L31;
        int r21 = p;
    L32:
        String r5 = r50.payload;
        if (r5 == null) goto L35;
        int r23 = s;
    L36:
        String r6 = r50.param;
        if (r6 == null) goto L39;
        int r25 = u;
    L40:
        long r7 = Cursor.collect313311(this.b, r50.id, 2, r21, r4, r23, r5, r25, r6, 0, null, t, r50.ts, v, r50.oaDb.getTargetId(), q, r50.saType, r, r50.msgStyle, 0, 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r50.id = r7;
        w(r50);
        return r7;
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
        Closeable r8 = k(OfficialAccountsDb.class);
        r2.internalPutTarget(r8);     // Catch: Throwable -> L9
        r8.close();
    L9:
        th = move-exception;
        r8.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(OfficialAccountsMsgDb r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(OfficialAccountsMsgDb r3) {
        return C(r3);
    }
}
