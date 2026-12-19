package com.yy.appbase.data;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalEffectMaskBDBeanCursor extends Cursor<LocalEffectMaskBDBean> {
    private static final LocalEffectMaskBDBean_.a k = null;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static final int o = 0;
    private static final int p = 0;
    private static final int q = 0;
    private static final int r = 0;
    private static final int s = 0;

    @Internal
    static final class a implements io.objectbox.internal.b<LocalEffectMaskBDBean> {
        a() {
        }

        @Override // io.objectbox.internal.b
        public Cursor<LocalEffectMaskBDBean> a(Transaction r2, long r3, BoxStore r5) {
            return new LocalEffectMaskBDBeanCursor(r2, r3, r5);
        }
    }

    static {
        k = LocalEffectMaskBDBean_.__ID_GETTER;
        l = LocalEffectMaskBDBean_.zipPath.id;
        m = LocalEffectMaskBDBean_.unzipPath.id;
        n = LocalEffectMaskBDBean_.effectPath.id;
        o = LocalEffectMaskBDBean_.id.id;
        p = LocalEffectMaskBDBean_.index.id;
        q = LocalEffectMaskBDBean_.isNew.id;
        r = LocalEffectMaskBDBean_.classify.id;
        s = LocalEffectMaskBDBean_.mEffectItemId.id;
    }

    public LocalEffectMaskBDBeanCursor(Transaction r7, long r8, BoxStore r10) {
        super(r7, r8, LocalEffectMaskBDBean_.__INSTANCE, r10);
    }

    private void w(LocalEffectMaskBDBean r2) {
        r2.__boxStore = this.d;
    }

    public long B(LocalEffectMaskBDBean r3) {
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
    public long C(LocalEffectMaskBDBean r40) {
        ToOne<EffectMaskDBBean> r2 = r40.mEffectItem;
        if (r2 != null) goto L5;
    L12:
        String r10 = r40.zipPath;
        if (r10 == null) goto L15;
        int r9 = l;
    L16:
        String r12 = r40.unzipPath;
        if (r12 == null) goto L19;
        int r11 = m;
    L20:
        String r14 = r40.effectPath;
        if (r14 == null) goto L23;
        int r13 = n;
    L24:
        long r3 = Cursor.collect313311(this.b, r40.entityId, 3, r9, r10, r11, r12, r13, r14, 0, null, p, r40.index, s, r40.mEffectItem.getTargetId(), o, r40.id, r, r40.classify, q, r40.isNew ? 1 : 0, 0, 0, 0, 0.0f, 0, 0.0d);
        r40.entityId = r3;
        w(r40);
        return r3;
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
        Cursor<TARGET> r4 = k(EffectMaskDBBean.class);
        r2.internalPutTarget(r4);     // Catch: Throwable -> L9
        r4.close();
    L9:
        th = move-exception;
        r4.close();
        throw th;
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long h(LocalEffectMaskBDBean r3) {
        return B(r3);
    }

    @Override // io.objectbox.Cursor
    public /* bridge */ /* synthetic */ long u(LocalEffectMaskBDBean r3) {
        return C(r3);
    }
}
