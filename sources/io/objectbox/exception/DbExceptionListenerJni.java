package io.objectbox.exception;

/* JADX INFO: loaded from: classes10.dex */
class DbExceptionListenerJni {
    DbExceptionListenerJni() {
    }

    static native void nativeCancelCurrentException();

    static native void nativeThrowException(long r0, int r2);
}
