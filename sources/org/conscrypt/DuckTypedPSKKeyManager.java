package org.conscrypt;

import java.lang.reflect.Method;
import java.net.Socket;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLEngine;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class DuckTypedPSKKeyManager implements PSKKeyManager {
    private final Object mDelegate;

    private DuckTypedPSKKeyManager(Object r1) {
        this.mDelegate = r1;
    }

    static DuckTypedPSKKeyManager getInstance(Object r8) throws NoSuchMethodException {
        Class<?> r0 = r8.getClass();
        Method[] r1 = PSKKeyManager.class.getMethods();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L13;
        Method r4 = r1[r3];
        if (r4.isSynthetic() == true) goto L9;
        Method r5 = r0.getMethod(r4.getName(), r4.getParameterTypes());
        Class<?> r6 = r5.getReturnType();
        Class<?> r7 = r4.getReturnType();
        if (r7.isAssignableFrom(r6) == true) goto L9;
        throw new NoSuchMethodException(r5 + " return value (" + r6 + ") incompatible with target return value (" + r7 + ")");
    L9:
        r3 = r3 + 1;
        goto L3
    L13:
        return new DuckTypedPSKKeyManager(r8);
    }

    @Override // org.conscrypt.PSKKeyManager
    public String chooseClientKeyIdentity(String r8, Socket r9) {
        return (String) this.mDelegate.getClass().getMethod("chooseClientKeyIdentity", new Class[]{String.class, Socket.class}).invoke(this.mDelegate, new Object[]{r8, r9});
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to invoke chooseClientKeyIdentity", e);
    }

    @Override // org.conscrypt.PSKKeyManager
    public String chooseClientKeyIdentity(String r8, SSLEngine r9) {
        return (String) this.mDelegate.getClass().getMethod("chooseClientKeyIdentity", new Class[]{String.class, SSLEngine.class}).invoke(this.mDelegate, new Object[]{r8, r9});
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to invoke chooseClientKeyIdentity", e);
    }

    @Override // org.conscrypt.PSKKeyManager
    public String chooseServerKeyIdentityHint(Socket r7) {
        return (String) this.mDelegate.getClass().getMethod("chooseServerKeyIdentityHint", new Class[]{Socket.class}).invoke(this.mDelegate, new Object[]{r7});
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to invoke chooseServerKeyIdentityHint", e);
    }

    @Override // org.conscrypt.PSKKeyManager
    public String chooseServerKeyIdentityHint(SSLEngine r7) {
        return (String) this.mDelegate.getClass().getMethod("chooseServerKeyIdentityHint", new Class[]{SSLEngine.class}).invoke(this.mDelegate, new Object[]{r7});
    L4:
        e = move-exception;
        throw new RuntimeException("Failed to invoke chooseServerKeyIdentityHint", e);
    }

    @Override // org.conscrypt.PSKKeyManager
    public SecretKey getKey(String r9, String r10, Socket r11) {
        return (SecretKey) this.mDelegate.getClass().getMethod("getKey", new Class[]{String.class, String.class, Socket.class}).invoke(this.mDelegate, new Object[]{r9, r10, r11});
    L5:
        e = move-exception;
        throw new RuntimeException("Failed to invoke getKey", e);
    }

    @Override // org.conscrypt.PSKKeyManager
    public SecretKey getKey(String r9, String r10, SSLEngine r11) {
        return (SecretKey) this.mDelegate.getClass().getMethod("getKey", new Class[]{String.class, String.class, SSLEngine.class}).invoke(this.mDelegate, new Object[]{r9, r10, r11});
    L5:
        e = move-exception;
        throw new RuntimeException("Failed to invoke getKey", e);
    }
}
