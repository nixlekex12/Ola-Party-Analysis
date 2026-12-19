package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PropertyReference extends CallableReference implements kotlin.reflect.l {
    private final boolean syntheticJavaProperty;

    public PropertyReference() {
    }

    @SinceKotlin
    public PropertyReference(Object r1) {
        super(r1);
    }

    @SinceKotlin
    public PropertyReference(Object r10, Class r11, String r12, String r13, int r14) {
        boolean r1 = false;
        if ((r14 & 1) != 1) goto L5;
        boolean r8 = true;
    L6:
        super(r10, r11, r12, r13, r8);
        if ((r14 & 2) != 2) goto L9;
        r1 = true;
    L9:
        this.syntheticJavaProperty = r1;
        return;
    L5:
        r8 = false;
        goto L6
    }

    @Override // kotlin.jvm.internal.CallableReference
    public kotlin.reflect.b compute() {
        if (this.syntheticJavaProperty == false) goto L6;
        return this;
    L6:
        return super.compute();
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PropertyReference) == false) goto L19;
        PropertyReference r6 = (PropertyReference) r5;
        if (getOwner().equals(r6.getOwner()) == true) goto L10;
    L16:
        return false;
    L10:
        if (getName().equals(r6.getName()) == false) goto L16;
        if (getSignature().equals(r6.getSignature()) == false) goto L16;
        if (Intrinsics.c(getBoundReceiver(), r6.getBoundReceiver()) == false) goto L16;
        return true;
    L19:
        if ((r5 instanceof kotlin.reflect.l) == true) goto L21;
        return false;
    L21:
        return r5.equals(compute());
    }

    @NotNull
    public abstract /* synthetic */ kotlin.reflect.l.a getGetter();

    @Override // kotlin.jvm.internal.CallableReference
    @SinceKotlin
    protected /* bridge */ /* synthetic */ kotlin.reflect.b getReflected() {
        return getReflected();
    }

    @Override // kotlin.jvm.internal.CallableReference
    @SinceKotlin
    protected kotlin.reflect.l getReflected() {
        if (this.syntheticJavaProperty == true) goto L7;
        return (kotlin.reflect.l) super.getReflected();
    L7:
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.reflect.l
    @SinceKotlin
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // kotlin.reflect.l
    @SinceKotlin
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        kotlin.reflect.b r0 = compute();
        if (r0 == this) goto L7;
        return r0.toString();
    L7:
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
