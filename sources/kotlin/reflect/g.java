package kotlin.reflect;

/* JADX INFO: loaded from: classes10.dex */
public interface g<R> extends b<R>, kotlin.g<R> {
    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override // kotlin.reflect.b
    boolean isSuspend();
}
