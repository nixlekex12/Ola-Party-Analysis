package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.SinceKotlin;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CallableReference implements kotlin.reflect.b, Serializable {

    @SinceKotlin
    public static final Object NO_RECEIVER = null;

    @SinceKotlin
    private final boolean isTopLevel;

    @SinceKotlin
    private final String name;

    @SinceKotlin
    private final Class owner;

    @SinceKotlin
    protected final Object receiver;
    private transient kotlin.reflect.b reflected;

    @SinceKotlin
    private final String signature;

    @SinceKotlin
    private static class NoReceiver implements Serializable {
        private static final NoReceiver INSTANCE = null;

        static {
            INSTANCE = new NoReceiver();
        }

        private NoReceiver() {
        }

        static /* synthetic */ NoReceiver access$000() {
            return INSTANCE;
        }

        private Object readResolve() throws ObjectStreamException {
            return INSTANCE;
        }
    }

    static {
        NO_RECEIVER = NoReceiver.access$000();
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @SinceKotlin
    protected CallableReference(Object r7) {
        this(r7, null, null, null, false);
    }

    @SinceKotlin
    protected CallableReference(Object r1, Class r2, String r3, String r4, boolean r5) {
        this.receiver = r1;
        this.owner = r2;
        this.name = r3;
        this.signature = r4;
        this.isTopLevel = r5;
    }

    @Override // kotlin.reflect.b
    public Object call(Object... r2) {
        return getReflected().call(r2);
    }

    @Override // kotlin.reflect.b
    public Object callBy(Map r2) {
        return getReflected().callBy(r2);
    }

    @SinceKotlin
    public kotlin.reflect.b compute() {
        kotlin.reflect.b r0 = this.reflected;
        if (r0 != null) goto L6;
        kotlin.reflect.b r1 = computeReflected();
        this.reflected = r1;
        return r1;
    L6:
        return r0;
    }

    protected abstract kotlin.reflect.b computeReflected();

    @Override // kotlin.reflect.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @SinceKotlin
    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public kotlin.reflect.f getOwner() {
        Class r0 = this.owner;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (this.isTopLevel == false) goto L9;
        return z.c(r0);
    L9:
        return z.b(r0);
    }

    @Override // kotlin.reflect.b
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    @SinceKotlin
    protected kotlin.reflect.b getReflected() {
        kotlin.reflect.b r0 = compute();
        if (r0 == this) goto L6;
        return r0;
    L6:
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.b
    public kotlin.reflect.p getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.b
    @SinceKotlin
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
