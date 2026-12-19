package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabs extends zzafz implements zzahi {
    private static final zzabs zzb = null;
    private zzagh zzd;

    static {
        zzabs r0 = new zzabs();
        zzb = r0;
        zzafz.zzI(zzabs.class, r0);
    }

    private zzabs() {
        this.zzd = zzafz.zzB();
    }

    public static zzabr zza() {
        return (zzabr) zzb.zzw();
    }

    static /* synthetic */ zzabs zzc() {
        return zzb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static /* synthetic */ void zzd(zzabs r3, Iterable r4) {
        zzagh r0 = r3.zzd;
        if (r0.zzc() == true) goto L5;
        r3.zzd = zzafz.zzC(r0);
    L5:
        List r5 = r3.zzd;
        byte[] r1 = zzagi.zzd;
        if ((r5 instanceof ArrayList) == false) goto L8;
        ((ArrayList) r5).ensureCapacity(r5.size() + r4.size());
    L8:
        int r2 = r5.size();
        Iterator r6 = r4.iterator();
    L10:
        if (r6.hasNext() == false) goto L20;
        Object r7 = r6.next();
        if (r7 == null) goto L13;
        r5.add(r7);
        goto L10
    L13:
        String r8 = "Element at index " + (r5.size() - r2) + " is null.";
        int r9 = r5.size();
    L14:
        r9 = r9 - 1;
        if (r9 < r2) goto L18;
        r5.remove(r9);
        goto L14
    L18:
        throw new NullPointerException(r8);
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r1, Object r2, Object r3) {
        int r4 = r1 - 1;
        if (r4 == 0) goto L22;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        zzya r5 = null;
        if (r4 == 4) goto L16;
        if (r4 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzabr(r5);
    L18:
        return new zzabs();
    L20:
        return zzafz.zzF(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
    L22:
        return (byte) 1;
    }
}
