package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MutablePropertyReference extends PropertyReference {
    public MutablePropertyReference() {
    }

    @SinceKotlin
    public MutablePropertyReference(Object r1) {
        super(r1);
    }

    @SinceKotlin
    public MutablePropertyReference(Object r1, Class r2, String r3, String r4, int r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    @NotNull
    public abstract /* synthetic */ kotlin.reflect.l.a getGetter();

    @NotNull
    public abstract /* synthetic */ kotlin.reflect.h getSetter();
}
