package com.linecorp.a.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.channels.SocketChannel;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends SSLSocketFactory {
    private static final String[] e = null;

    @NonNull
    private final SSLSocketFactory a;
    private boolean b;

    @NonNull
    private Class<?> c;

    @Nullable
    private Method d;

    /* JADX INFO: renamed from: com.linecorp.a.a.a$a, reason: collision with other inner class name */
    private static class C0591a extends SSLSocket {
        protected final SSLSocket a;

        C0591a(SSLSocket r1) {
            this.a = r1;
        }

        @Override // javax.net.ssl.SSLSocket
        public void addHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.a.addHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void bind(SocketAddress r2) {
            this.a.bind(r2);
        }

        @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            monitor-enter(this);
            this.a.close();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2) {
            this.a.connect(r2);
        }

        @Override // java.net.Socket
        public void connect(SocketAddress r2, int r3) {
            this.a.connect(r2, r3);
        }

        public boolean equals(Object r2) {
            return this.a.equals(r2);
        }

        @Override // java.net.Socket
        public SocketChannel getChannel() {
            return this.a.getChannel();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getEnableSessionCreation() {
            return this.a.getEnableSessionCreation();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledCipherSuites() {
            return this.a.getEnabledCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getEnabledProtocols() {
            return this.a.getEnabledProtocols();
        }

        @Override // java.net.Socket
        public InetAddress getInetAddress() {
            return this.a.getInetAddress();
        }

        @Override // java.net.Socket
        public InputStream getInputStream() {
            return this.a.getInputStream();
        }

        @Override // java.net.Socket
        public boolean getKeepAlive() {
            return this.a.getKeepAlive();
        }

        @Override // java.net.Socket
        public InetAddress getLocalAddress() {
            return this.a.getLocalAddress();
        }

        @Override // java.net.Socket
        public int getLocalPort() {
            return this.a.getLocalPort();
        }

        @Override // java.net.Socket
        public SocketAddress getLocalSocketAddress() {
            return this.a.getLocalSocketAddress();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getNeedClientAuth() {
            return this.a.getNeedClientAuth();
        }

        @Override // java.net.Socket
        public boolean getOOBInline() {
            return this.a.getOOBInline();
        }

        @Override // java.net.Socket
        public OutputStream getOutputStream() {
            return this.a.getOutputStream();
        }

        @Override // java.net.Socket
        public int getPort() {
            return this.a.getPort();
        }

        @Override // java.net.Socket
        public synchronized int getReceiveBufferSize() {
            monitor-enter(this);
            int r0 = this.a.getReceiveBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public SocketAddress getRemoteSocketAddress() {
            return this.a.getRemoteSocketAddress();
        }

        @Override // java.net.Socket
        public boolean getReuseAddress() {
            return this.a.getReuseAddress();
        }

        @Override // java.net.Socket
        public synchronized int getSendBufferSize() {
            monitor-enter(this);
            int r0 = this.a.getSendBufferSize();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public SSLSession getSession() {
            return this.a.getSession();
        }

        @Override // java.net.Socket
        public int getSoLinger() {
            return this.a.getSoLinger();
        }

        @Override // java.net.Socket
        public synchronized int getSoTimeout() {
            monitor-enter(this);
            int r0 = this.a.getSoTimeout();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedCipherSuites() {
            return this.a.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocket
        public String[] getSupportedProtocols() {
            return this.a.getSupportedProtocols();
        }

        @Override // java.net.Socket
        public boolean getTcpNoDelay() {
            return this.a.getTcpNoDelay();
        }

        @Override // java.net.Socket
        public int getTrafficClass() {
            return this.a.getTrafficClass();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getUseClientMode() {
            return this.a.getUseClientMode();
        }

        @Override // javax.net.ssl.SSLSocket
        public boolean getWantClientAuth() {
            return this.a.getWantClientAuth();
        }

        @Override // java.net.Socket
        public boolean isBound() {
            return this.a.isBound();
        }

        @Override // java.net.Socket
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // java.net.Socket
        public boolean isConnected() {
            return this.a.isConnected();
        }

        @Override // java.net.Socket
        public boolean isInputShutdown() {
            return this.a.isInputShutdown();
        }

        @Override // java.net.Socket
        public boolean isOutputShutdown() {
            return this.a.isOutputShutdown();
        }

        @Override // javax.net.ssl.SSLSocket
        public void removeHandshakeCompletedListener(HandshakeCompletedListener r2) {
            this.a.removeHandshakeCompletedListener(r2);
        }

        @Override // java.net.Socket
        public void sendUrgentData(int r2) {
            this.a.sendUrgentData(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnableSessionCreation(boolean r2) {
            this.a.setEnableSessionCreation(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledCipherSuites(String[] r2) {
            this.a.setEnabledCipherSuites(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setEnabledProtocols(String[] r2) {
            this.a.setEnabledProtocols(r2);
        }

        @Override // java.net.Socket
        public void setKeepAlive(boolean r2) {
            this.a.setKeepAlive(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setNeedClientAuth(boolean r2) {
            this.a.setNeedClientAuth(r2);
        }

        @Override // java.net.Socket
        public void setOOBInline(boolean r2) {
            this.a.setOOBInline(r2);
        }

        @Override // java.net.Socket
        public void setPerformancePreferences(int r2, int r3, int r4) {
            this.a.setPerformancePreferences(r2, r3, r4);
        }

        @Override // java.net.Socket
        public synchronized void setReceiveBufferSize(int r2) {
            monitor-enter(this);
            this.a.setReceiveBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setReuseAddress(boolean r2) {
            this.a.setReuseAddress(r2);
        }

        @Override // java.net.Socket
        public synchronized void setSendBufferSize(int r2) {
            monitor-enter(this);
            this.a.setSendBufferSize(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setSoLinger(boolean r2, int r3) {
            this.a.setSoLinger(r2, r3);
        }

        @Override // java.net.Socket
        public synchronized void setSoTimeout(int r2) {
            monitor-enter(this);
            this.a.setSoTimeout(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.net.Socket
        public void setTcpNoDelay(boolean r2) {
            this.a.setTcpNoDelay(r2);
        }

        @Override // java.net.Socket
        public void setTrafficClass(int r2) {
            this.a.setTrafficClass(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setUseClientMode(boolean r2) {
            this.a.setUseClientMode(r2);
        }

        @Override // javax.net.ssl.SSLSocket
        public void setWantClientAuth(boolean r2) {
            this.a.setWantClientAuth(r2);
        }

        @Override // java.net.Socket
        public void shutdownInput() {
            this.a.shutdownInput();
        }

        @Override // java.net.Socket
        public void shutdownOutput() {
            this.a.shutdownOutput();
        }

        @Override // javax.net.ssl.SSLSocket
        public void startHandshake() {
            this.a.startHandshake();
        }

        @Override // javax.net.ssl.SSLSocket, java.net.Socket
        public String toString() {
            return this.a.toString();
        }
    }

    private static class b extends C0591a {
        private b(SSLSocket r1) {
            super(r1);
        }

        /* synthetic */ b(SSLSocket r1, byte r2) {
            this(r1);
        }

        @Override // com.linecorp.a.a.a.C0591a, javax.net.ssl.SSLSocket
        public final void setEnabledProtocols(String[] r4) {
            if (r4 != null) goto L4;
        L11:
            super.setEnabledProtocols(r4);
            return;
        L4:
            if (r4.length != 1) goto L11;
            if ("SSLv3".equals(r4[0]) == false) goto L11;
            ArrayList r5 = new ArrayList(Arrays.asList(this.a.getEnabledProtocols()));
            if (r5.size() <= 1) goto L10;
            r5.remove("SSLv3");
        L10:
            r4 = (String[]) r5.toArray(new String[r5.size()]);
            goto L11
        }
    }

    @WorkerThread
    public final class c {

        @NonNull
        private final Object a;

        @NonNull
        private final String b;
        private final int c;

        @NonNull
        private final SecureRandom d;

        @NonNull
        private final SecretKeyFactory e;

        @NonNull
        private final Cipher f;

        @NonNull
        private final Mac g;

        @Nullable
        private C0592a h;

        /* JADX INFO: renamed from: com.linecorp.a.a.a$c$a, reason: collision with other inner class name */
        private static class C0592a {

            @NonNull
            final SecretKey a;

            @NonNull
            final SecretKey b;

            C0592a(@NonNull SecretKey r1, @NonNull SecretKey r2) {
                this.a = r1;
                this.b = r2;
            }
        }

        public c(@NonNull String r2) {
            this.a = new Object();
            this.b = r2;
            this.c = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
            this.d = new SecureRandom();     // Catch: Throwable -> L5 NoSuchAlgorithmException -> L7
            this.e = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");     // Catch: Throwable -> L5 NoSuchAlgorithmException -> L7
            this.f = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L5 NoSuchAlgorithmException -> L7
            this.g = Mac.getInstance("HmacSHA256");     // Catch: Throwable -> L5 NoSuchAlgorithmException -> L7
            return;
        L5:
            e = move-exception;
            throw new RuntimeException(e);
        }

        @NonNull
        private C0592a c(@NonNull Context r6) {
            String r0 = Build.MODEL + Build.MANUFACTURER + Build.SERIAL + Settings.Secure.getString(r6.getContentResolver(), "android_id") + r6.getPackageName();
            SharedPreferences r7 = r6.getSharedPreferences(this.b, 0);
            String r3 = r7.getString("salt", null);
            if (TextUtils.isEmpty(r3) == true) goto L5;
            byte[] r8 = Base64.decode(r3, 0);
        L13:
            byte[] r9 = this.e.generateSecret(new PBEKeySpec(r0.toCharArray(), r8, this.c, 512)).getEncoded();     // Catch: InvalidKeySpecException -> L10
            return new C0592a(new SecretKeySpec(Arrays.copyOfRange(r9, 0, 32), "AES"), new SecretKeySpec(Arrays.copyOfRange(r9, 32, r9.length), "HmacSHA256"));
        L10:
            e = move-exception;
            throw new RuntimeException(e);
        L5:
            byte[] r4 = new byte[16];
            this.d.nextBytes(r4);
            r7.edit().putString("salt", Base64.encodeToString(r4, 0)).apply();
            r8 = r4;
            goto L13
        }

        @NonNull
        public final String a(@NonNull Context r7, @NonNull String r8) {
            Object r0 = this.a;
            monitor-enter(r0);
            b(r7);     // Catch: Throwable -> L20
            int r9 = this.f.getBlockSize();     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            byte[] r1 = new byte[r9];     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            this.d.nextBytes(r1);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            IvParameterSpec r2 = new IvParameterSpec(r1);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            this.f.init(1, this.h.a, r2);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            byte[] r10 = this.f.doFinal(r8.getBytes("UTF-8"));     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            byte[] r3 = new byte[(r10.length + r9) + 32];     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            System.arraycopy(r1, 0, r3, 0, r9);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            int r4 = r9 + 0;     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            System.arraycopy(r10, 0, r3, r4, r10.length);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            this.g.init(this.h.b);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            this.g.update(r3, 0, r9 + r10.length);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            byte[] r11 = this.g.doFinal();     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            System.arraycopy(r11, 0, r3, r4 + r10.length, r11.length);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            String r12 = Base64.encodeToString(r3, 0);     // Catch: InvalidAlgorithmParameterException -> L8 IllegalBlockSizeException -> L10 InvalidKeyException -> L12 UnsupportedEncodingException -> L14 BadPaddingException -> L17 Throwable -> L20
            monitor-exit(r0);     // Catch: Throwable -> L20
            return r12;
        L14:
            e = e;
        L16:
            throw new RuntimeException(e);     // Catch: Throwable -> L20
        L8:
            e = e;
        L12:
            e = e;
        L17:
            e = move-exception;
            throw new com.linecorp.a.a.a.a(e);     // Catch: Throwable -> L20
        L10:
            e = e;
        L20:
            th = move-exception;
            throw th;
        }

        public final void b(@NonNull Context r3) {
            Object r0 = this.a;
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (this.h != null) goto L7;
            this.h = c(r3);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }

        @NonNull
        public final String d(@NonNull Context r6, @NonNull String r7) {
            Object r0 = this.a;
            monitor-enter(r0);
            b(r6);     // Catch: Throwable -> L25
            byte[] r8 = Base64.decode(r7, 0);     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            byte[] r1 = Arrays.copyOfRange(r8, r8.length - 32, r8.length);     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            this.g.init(this.h.b);     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            this.g.update(r8, 0, r8.length - 32);     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            if (MessageDigest.isEqual(this.g.doFinal(), r1) == false) goto L12;
            this.f.init(2, this.h.a, new IvParameterSpec(r8, 0, 16));     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            String r9 = new String(this.f.doFinal(r8, 16, (r8.length - 16) - 32), "UTF-8");     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            return r9;
        L12:
            throw new com.linecorp.a.a.a.a("Cipher text has been tampered with.");     // Catch: InvalidAlgorithmParameterException -> L13 IllegalBlockSizeException -> L15 InvalidKeyException -> L17 UnsupportedEncodingException -> L19 BadPaddingException -> L22 Throwable -> L25
        L19:
            e = e;
        L21:
            throw new RuntimeException(e);     // Catch: Throwable -> L25
        L13:
            e = e;
        L17:
            e = e;
        L22:
            e = move-exception;
            throw new com.linecorp.a.a.a.a(e);     // Catch: Throwable -> L25
        L15:
            e = e;
        L25:
            th = move-exception;
            throw th;
        }
    }

    static {
        e = new String[]{"RC4", "DES", "PSK", "_DHE_"};
    }

    public a(@NonNull SSLSocketFactory r2) {
        this(r2, (byte) 0);
    }

    private a(@NonNull SSLSocketFactory r4, byte r5) {
        this.a = r4;
        this.b = true;
        this.c = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");     // Catch: ClassNotFoundException -> L5 Throwable -> L8
    L6:
        this.d = this.c.getMethod("setHostname", new Class[]{String.class});     // Catch: Throwable -> L8
        return;
    L5:
        this.c = Class.forName("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");     // Catch: Throwable -> L8
    }

    private Socket a(Socket r3) {
        if ((r3 instanceof SSLSocket) == false) goto L9;
        SSLSocket r4 = (SSLSocket) r3;
        r4.setEnabledProtocols(new String[]{"TLSv1.2"});
        if (this.b == false) goto L8;
        r4.setEnabledCipherSuites(c(r4.getEnabledCipherSuites()));
    L8:
        return new b(r4, 0);
    L9:
        return r3;
    }

    private void b(Socket r4, String r5) {
        if (this.c.isInstance(r4) == false) goto L16;
        Method r0 = this.d;
        if (r0 != null) goto L17;
        return;
    L17:
        r0.invoke(r4, new Object[]{r5});     // Catch: IllegalAccessException -> L10 InvocationTargetException -> L13
        return;
    L10:
        e = move-exception;
        throw new RuntimeException(e);
    L13:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private static String[] c(String[] r9) {
        ArrayList r0 = new ArrayList(Arrays.asList(r9));
        int r1 = r9.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L12;
        String r4 = r9[r3];
        String[] r5 = e;
        int r6 = r5.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L10;
        if (r4.contains(r5[r7]) == false) goto L9;
        r0.remove(r4);
    L9:
        r7 = r7 + 1;
        goto L5
    L10:
        r3 = r3 + 1;
        goto L3
    L12:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        return a(this.a.createSocket());
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String r2, int r3) {
        Socket r4 = this.a.createSocket(r2, r3);
        b(r4, r2);
        return a(r4);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String r2, int r3, InetAddress r4, int r5) {
        Socket r6 = this.a.createSocket(r2, r3, r4, r5);
        b(r6, r2);
        return a(r6);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress r2, int r3) {
        return a(this.a.createSocket(r2, r3));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress r2, int r3, InetAddress r4, int r5) {
        return a(this.a.createSocket(r2, r3, r4, r5));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket r2, String r3, int r4, boolean r5) {
        Socket r6 = this.a.createSocket(r2, r3, r4, r5);
        b(r6, r3);
        return a(r6);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        if (this.b == false) goto L7;
        return c(this.a.getDefaultCipherSuites());
    L7:
        return this.a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        if (this.b == false) goto L7;
        return c(this.a.getSupportedCipherSuites());
    L7:
        return this.a.getSupportedCipherSuites();
    }
}
