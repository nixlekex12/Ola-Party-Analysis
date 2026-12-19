package kotlin.jvm.internal;

import kotlin.KotlinNothingValueException;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public class LocalVariableReference extends PropertyReference0 {
    public LocalVariableReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference0
    @Nullable
    public Object get() {
        w.a();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.internal.CallableReference
    @NotNull
    public kotlin.reflect.f getOwner() {
        w.a();
        throw new KotlinNothingValueException();
    }
}
