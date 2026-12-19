package org.conscrypt;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;
import dalvik.system.BlockGuard;
import dalvik.system.CloseGuard;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketImpl;
import java.security.AlgorithmParameters;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Security;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SNIMatcher;
import javax.net.ssl.SNIServerName;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.ct.CTLogStore;
import org.conscrypt.ct.CTPolicy;

/* JADX INFO: loaded from: classes12.dex */
final class Platform {
    private static Method m_getCurveName;

    static {
        Method r0 = ECParameterSpec.class.getDeclaredMethod("getCurveName", new Class[0]);     // Catch: Exception -> L4
        m_getCurveName = r0;     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        return;
    }

    private Platform() {
    }

    public static void blockGuardOnNetwork() {
        BlockGuard.getThreadPolicy().onNetwork();
    }

    @SuppressLint({"NewApi"})
    public static void checkClientTrusted(X509TrustManager r7, X509Certificate[] r8, String r9, AbstractConscryptSocket r10) throws CertificateException {
        if (checkTrusted("checkClientTrusted", r7, r8, r9, Socket.class, r10) == false) goto L5;
        return;
    L5:
        if (checkTrusted("checkClientTrusted", r7, r8, r9, String.class, r10.getHandshakeSession().getPeerHost()) == true) goto L9;
        r7.checkClientTrusted(r8, r9);
        return;
    }

    @SuppressLint({"NewApi"})
    public static void checkClientTrusted(X509TrustManager r7, X509Certificate[] r8, String r9, ConscryptEngine r10) throws CertificateException {
        if (checkTrusted("checkClientTrusted", r7, r8, r9, SSLEngine.class, r10) == false) goto L5;
        return;
    L5:
        if (checkTrusted("checkClientTrusted", r7, r8, r9, String.class, r10.getHandshakeSession().getPeerHost()) == true) goto L9;
        r7.checkClientTrusted(r8, r9);
        return;
    }

    @SuppressLint({"NewApi"})
    public static void checkServerTrusted(X509TrustManager r7, X509Certificate[] r8, String r9, AbstractConscryptSocket r10) throws CertificateException {
        if (checkTrusted("checkServerTrusted", r7, r8, r9, Socket.class, r10) == false) goto L5;
        return;
    L5:
        if (checkTrusted("checkServerTrusted", r7, r8, r9, String.class, r10.getHandshakeSession().getPeerHost()) == true) goto L9;
        r7.checkServerTrusted(r8, r9);
        return;
    }

    @SuppressLint({"NewApi"})
    public static void checkServerTrusted(X509TrustManager r7, X509Certificate[] r8, String r9, ConscryptEngine r10) throws CertificateException {
        if (checkTrusted("checkServerTrusted", r7, r8, r9, SSLEngine.class, r10) == false) goto L5;
        return;
    L5:
        if (checkTrusted("checkServerTrusted", r7, r8, r9, String.class, r10.getHandshakeSession().getPeerHost()) == true) goto L9;
        r7.checkServerTrusted(r8, r9);
        return;
    }

    private static boolean checkTrusted(String r6, X509TrustManager r7, X509Certificate[] r8, String r9, Class<?> r10, Object r11) throws CertificateException {
        r7.getClass().getMethod(r6, new Class[]{X509Certificate[].class, String.class, r10}).invoke(r7, new Object[]{r8, r9, r11});     // Catch: InvocationTargetException -> L5 Throwable -> L12
        return true;
    L12:
        return false;
    L5:
        e = move-exception;
        if ((e.getCause() instanceof CertificateException) == false) goto L11;
        throw ((CertificateException) e.getCause());
    L11:
        throw new RuntimeException(e.getCause());
    }

    public static void closeGuardClose(Object r0) {
        ((CloseGuard) r0).close();
    }

    public static CloseGuard closeGuardGet() {
        return CloseGuard.get();
    }

    public static void closeGuardOpen(Object r0, String r1) {
        ((CloseGuard) r0).open(r1);
    }

    public static void closeGuardWarnIfOpen(Object r0) {
        ((CloseGuard) r0).warnIfOpen();
    }

    static ConscryptEngineSocket createEngineSocket(String r8, int r9, InetAddress r10, int r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptEngineSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptEngineSocket createEngineSocket(String r2, int r3, SSLParametersImpl r4) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r2, r3, r4);
    L7:
        return new ConscryptEngineSocket(r2, r3, r4);
    }

    static ConscryptEngineSocket createEngineSocket(InetAddress r8, int r9, InetAddress r10, int r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptEngineSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptEngineSocket createEngineSocket(InetAddress r2, int r3, SSLParametersImpl r4) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r2, r3, r4);
    L7:
        return new ConscryptEngineSocket(r2, r3, r4);
    }

    static ConscryptEngineSocket createEngineSocket(Socket r8, String r9, int r10, boolean r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptEngineSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptEngineSocket createEngineSocket(SSLParametersImpl r2) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8EngineSocket(r2);
    L7:
        return new ConscryptEngineSocket(r2);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(String r8, int r9, InetAddress r10, int r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptFileDescriptorSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(String r2, int r3, SSLParametersImpl r4) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r2, r3, r4);
    L7:
        return new ConscryptFileDescriptorSocket(r2, r3, r4);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(InetAddress r8, int r9, InetAddress r10, int r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptFileDescriptorSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(InetAddress r2, int r3, SSLParametersImpl r4) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r2, r3, r4);
    L7:
        return new ConscryptFileDescriptorSocket(r2, r3, r4);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(Socket r8, String r9, int r10, boolean r11, SSLParametersImpl r12) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r8, r9, r10, r11, r12);
    L7:
        return new ConscryptFileDescriptorSocket(r8, r9, r10, r11, r12);
    }

    static ConscryptFileDescriptorSocket createFileDescriptorSocket(SSLParametersImpl r2) throws IOException {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new Java8FileDescriptorSocket(r2);
    L7:
        return new ConscryptFileDescriptorSocket(r2);
    }

    public static GCMParameters fromGCMParameterSpec(AlgorithmParameterSpec r6) {
        Class<?> r2 = Class.forName("javax.crypto.spec.GCMParameterSpec");     // Catch: ClassNotFoundException -> L5
    L6:
        if (r2 != null) goto L8;
    L20:
        return null;
    L8:
        if (r2.isAssignableFrom(r6.getClass()) == false) goto L20;
        return new GCMParameters(((Integer) r2.getMethod("getTLen", new Class[0]).invoke(r6, new Object[0])).intValue(), (byte[]) r2.getMethod("getIV", new Class[0]).invoke(r6, new Object[0]));
    L14:
        e = move-exception;
        throw new RuntimeException("GCMParameterSpec lacks expected methods", e);
    L17:
        e = move-exception;
        throw new RuntimeException("GCMParameterSpec lacks expected methods", e);
    L11:
        e = move-exception;
        throw new RuntimeException("Could not fetch GCM parameters", e.getTargetException());
    L5:
        r2 = null;
        goto L6
    }

    static AlgorithmParameterSpec fromGCMParameters(AlgorithmParameters r2) {
        Class<?> r1 = Class.forName("javax.crypto.spec.GCMParameterSpec");     // Catch: ClassNotFoundException -> L5
    L6:
        if (r1 != null) goto L13;
    L9:
        return null;
    L13:
        return r2.getParameterSpec(r1);
    L5:
        r1 = null;
        goto L6
    }

    private static Class<?> getClass(String... r3) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        return Class.forName(r3[r1]);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return null;
    }

    public static String getCurveName(ECParameterSpec r3) {
        Method r0 = m_getCurveName;
        if (r0 != null) goto L9;
        return null;
    L9:
        return (String) r0.invoke(r3, new Object[0]);
    L8:
        return null;
    }

    static KeyStore getDefaultCertKeyStore() throws KeyStoreException {
        KeyStore r0 = KeyStore.getInstance("AndroidCAStore");
        r0.load(null, null);     // Catch: NoSuchAlgorithmException -> L5 CertificateException -> L8 IOException -> L11
        return r0;
    L11:
        e = move-exception;
        throw new KeyStoreException(e);
    L5:
        e = move-exception;
        throw new KeyStoreException(e);
    L8:
        e = move-exception;
        throw new KeyStoreException(e);
    }

    public static ConscryptHostnameVerifier getDefaultHostnameVerifier() {
        return OkHostnameVerifier.strictInstance();
    }

    public static String getDefaultProviderName() {
        return "Conscrypt";
    }

    public static String getEndpointIdentificationAlgorithm(SSLParameters r0) {
        return null;
    }

    public static FileDescriptor getFileDescriptor(Socket r3) {
        Field r0 = Socket.class.getDeclaredField("impl");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        Object r4 = r0.get(r3);     // Catch: Exception -> L4
        Field r1 = SocketImpl.class.getDeclaredField("fd");     // Catch: Exception -> L4
        r1.setAccessible(true);     // Catch: Exception -> L4
        return (FileDescriptor) r1.get(r4);
    L4:
        e = move-exception;
        throw new RuntimeException("Can't get FileDescriptor from socket", e);
    }

    public static FileDescriptor getFileDescriptorFromSSLSocket(AbstractConscryptSocket r0) {
        return getFileDescriptor(r0);
    }

    public static String getHostStringFromInetSocketAddress(InetSocketAddress r4) {
        if (Build.VERSION.SDK_INT > 23) goto L12;
        return null;
    L12:
        return (String) InetSocketAddress.class.getDeclaredMethod("getHostString", new Class[0]).invoke(r4, new Object[0]);
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    L14:
        return null;
    }

    public static String getOriginalHostNameFromInetAddress(InetAddress r6) {
        if (Build.VERSION.SDK_INT <= 27) goto L13;
        Method r0 = InetAddress.class.getDeclaredMethod("holder", new Class[0]);     // Catch: InvocationTargetException -> L9 Throwable -> L14
        r0.setAccessible(true);     // Catch: InvocationTargetException -> L9 Throwable -> L14
        Method r3 = Class.forName("java.net.InetAddress$InetAddressHolder").getDeclaredMethod("getOriginalHostName", new Class[0]);     // Catch: InvocationTargetException -> L9 Throwable -> L14
        r3.setAccessible(true);     // Catch: InvocationTargetException -> L9 Throwable -> L14
        String r1 = (String) r3.invoke(r0.invoke(r6, new Object[0]), new Object[0]);     // Catch: InvocationTargetException -> L9 Throwable -> L14
        if (r1 != null) goto L8;
        return r6.getHostAddress();
        goto L13
    L8:
        return r1;
    L9:
        e = move-exception;
        throw new RuntimeException("Failed to get originalHostName", e);
    L13:
        return r6.getHostAddress();
    }

    public static void getSSLParameters(SSLParameters r2, SSLParametersImpl r3, AbstractConscryptSocket r4) {
        getSSLParametersFromImpl(r2, r3);     // Catch: InvocationTargetException -> L6 Throwable -> L10
        if (Build.VERSION.SDK_INT < 24) goto L9;
        setParametersSniHostname(r2, r3, r4);     // Catch: InvocationTargetException -> L6 Throwable -> L10
        goto L14
    L13:
        return;
    L9:
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    public static void getSSLParameters(SSLParameters r2, SSLParametersImpl r3, ConscryptEngine r4) {
        getSSLParametersFromImpl(r2, r3);     // Catch: InvocationTargetException -> L6 Throwable -> L10
        if (Build.VERSION.SDK_INT < 24) goto L9;
        setParametersSniHostname(r2, r3, r4);     // Catch: InvocationTargetException -> L6 Throwable -> L10
        goto L14
    L13:
        return;
    L9:
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    private static void getSSLParametersFromImpl(SSLParameters r5, SSLParametersImpl r6) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        r5.getClass().getMethod("setEndpointIdentificationAlgorithm", new Class[]{String.class}).invoke(r5, new Object[]{r6.getEndpointIdentificationAlgorithm()});
        r5.getClass().getMethod("setUseCipherSuitesOrder", new Class[]{Boolean.TYPE}).invoke(r5, new Object[]{Boolean.valueOf(r6.getUseCipherSuitesOrder())});
    }

    @TargetApi(24)
    private static String getSniHostnameFromParams(SSLParameters r4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        List r5 = (List) r4.getClass().getMethod("getServerNames", new Class[0]).invoke(r4, new Object[0]);
        if (r5 == null) goto L11;
        Iterator r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L16;
        SNIServerName r0 = (SNIServerName) r6.next();
        if (e.a(r0) != 0) goto L6;
        return f.a((SNIHostName) r0);
    L16:
        return null;
    L11:
        return null;
    }

    public static boolean isCTVerificationRequired(String r5) {
        boolean r0 = false;
        if (r5 != null) goto L5;
        return false;
    L5:
        String r1 = Security.getProperty("conscrypt.ct.enable");
        if (r1 != null) goto L8;
        return false;
    L8:
        if (Boolean.valueOf(r1).booleanValue() == false) goto L26;
        List r6 = Arrays.asList(r5.split("\\."));
        Collections.reverse(r6);
        Iterator r7 = r6.iterator();
        String r2 = "conscrypt.ct.enforce";
    L12:
        if (r7.hasNext() == false) goto L17;
        String r3 = (String) r7.next();
        String r4 = Security.getProperty(r2 + ".*");
        if (r4 == null) goto L16;
        r0 = Boolean.valueOf(r4).booleanValue();
    L16:
        r2 = r2 + "." + r3;
        goto L12
    L17:
        String r8 = Security.getProperty(r2);
        if (r8 != null) goto L20;
        return r0;
    L20:
        return Boolean.valueOf(r8).booleanValue();
    L26:
        return false;
    }

    public static void logEvent(String r9) {
        Class<?> r0 = Class.forName("android.os.Process");     // Catch: Exception -> L4
        int r1 = ((Integer) r0.getMethod("myUid", null).invoke(r0.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0])).intValue();     // Catch: Exception -> L4
        Class<?> r2 = Class.forName("android.util.EventLog");     // Catch: Exception -> L4
        Object r3 = r2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L4
        r2.getMethod("writeEvent", new Class[]{Integer.TYPE, Object[].class}).invoke(r3, new Object[]{1397638484, new Object[]{"conscrypt", Integer.valueOf(r1), r9}});     // Catch: Exception -> L4
        return;
    }

    private static void logStackTraceSnippet(String r3, Throwable r4) {
        Log.w("Conscrypt", r3);
        StackTraceElement[] r5 = r4.getStackTrace();
        int r6 = 0;
    L4:
        if (r6 >= 2) goto L8;
        if (r6 >= r5.length) goto L11;
        Log.w("Conscrypt", "\tat " + r5[r6].toString());
        r6 = r6 + 1;
        goto L4
    L11:
        return;
    }

    static CertBlocklist newDefaultBlocklist() {
        return null;
    }

    static ConscryptCertStore newDefaultCertStore() {
        return null;
    }

    static CTLogStore newDefaultLogStore() {
        return null;
    }

    static CTPolicy newDefaultPolicy(CTLogStore r0) {
        return null;
    }

    public static String oidToAlgorithmName(String r7) {
        Method r4 = Class.forName("org.apache.harmony.security.utils.AlgNameMapper").getDeclaredMethod("map2AlgName", new Class[]{String.class});     // Catch: Exception -> L5 InvocationTargetException -> L19
        r4.setAccessible(true);     // Catch: Exception -> L5 InvocationTargetException -> L19
        return (String) r4.invoke(null, new Object[]{r7});
    L19:
        e = move-exception;
        Throwable r0 = e.getCause();
        if ((r0 instanceof RuntimeException) == true) goto L29;
        if ((r0 instanceof Error) == false) goto L27;
        throw ((Error) r0);
    L27:
        throw new RuntimeException(e);
    L29:
        throw ((RuntimeException) r0);
    L5:
        Class<?> r5 = Class.forName("sun.security.x509.AlgorithmId");     // Catch: Exception -> L7 InvocationTargetException -> L8
        Method r1 = r5.getDeclaredMethod("get", new Class[]{String.class});     // Catch: Exception -> L7 InvocationTargetException -> L8
        r1.setAccessible(true);     // Catch: Exception -> L7 InvocationTargetException -> L8
        Method r6 = r5.getDeclaredMethod("getName", new Class[0]);     // Catch: Exception -> L7 InvocationTargetException -> L8
        r6.setAccessible(true);     // Catch: Exception -> L7 InvocationTargetException -> L8
        return (String) r6.invoke(r1.invoke(null, new Object[]{r7}), new Object[0]);
    L8:
        e = move-exception;
        Throwable r2 = e.getCause();
        if ((r2 instanceof RuntimeException) == true) goto L18;
        if ((r2 instanceof Error) == false) goto L16;
        throw ((Error) r2);
    L16:
        throw new RuntimeException(e);
    L18:
        throw ((RuntimeException) r2);
    L7:
        return r7;
    }

    static boolean provideTrustManagerByDefault() {
        return false;
    }

    static boolean serverNamePermitted(SSLParametersImpl r2, String r3) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return true;
    L5:
        return serverNamePermittedInternal(r2, r3);
    }

    @TargetApi(24)
    private static boolean serverNamePermittedInternal(SSLParametersImpl r3, String r4) {
        Collection<SNIMatcher> r5 = r3.getSNIMatchers();
        if (r5 != null) goto L5;
    L15:
        return true;
    L5:
        if (r5.isEmpty() == true) goto L15;
        Iterator<SNIMatcher> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L13;
        if (d.a(r6.next(), new SNIHostName(r4)) == false) goto L9;
        return true;
    L13:
        return false;
    }

    public static void setCurveName(ECParameterSpec r6, String r7) {
        r6.getClass().getDeclaredMethod("setCurveName", new Class[]{String.class}).invoke(r6, new Object[]{r7});     // Catch: Exception -> L4
        return;
    }

    public static void setEndpointIdentificationAlgorithm(SSLParameters r0, String r1) {
    }

    @TargetApi(24)
    private static void setParametersSniHostname(SSLParameters r4, SSLParametersImpl r5, AbstractConscryptSocket r6) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (r5.getUseSni() == true) goto L5;
        return;
    L5:
        if (AddressUtils.isValidSniHostname(r6.getHostname()) == false) goto L9;
        r4.getClass().getMethod("setServerNames", new Class[]{List.class}).invoke(r4, new Object[]{Collections.singletonList(new SNIHostName(r6.getHostname()))});
        return;
    }

    @TargetApi(24)
    private static void setParametersSniHostname(SSLParameters r4, SSLParametersImpl r5, ConscryptEngine r6) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (r5.getUseSni() == true) goto L5;
        return;
    L5:
        if (AddressUtils.isValidSniHostname(r6.getHostname()) == false) goto L9;
        r4.getClass().getMethod("setServerNames", new Class[]{List.class}).invoke(r4, new Object[]{Collections.singletonList(new SNIHostName(r6.getHostname()))});
        return;
    }

    public static void setSSLParameters(SSLParameters r1, SSLParametersImpl r2, AbstractConscryptSocket r3) {
        setSSLParametersOnImpl(r1, r2);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        if (Build.VERSION.SDK_INT < 24) goto L11;
        String r4 = getSniHostnameFromParams(r1);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        if (r4 == null) goto L15;
        r3.setHostname(r4);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        goto L17
    L16:
        return;
    L15:
        return;
    L11:
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    public static void setSSLParameters(SSLParameters r1, SSLParametersImpl r2, ConscryptEngine r3) {
        setSSLParametersOnImpl(r1, r2);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        if (Build.VERSION.SDK_INT < 24) goto L11;
        String r4 = getSniHostnameFromParams(r1);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        if (r4 == null) goto L15;
        r3.setHostname(r4);     // Catch: InvocationTargetException -> L8 Throwable -> L12
        goto L17
    L16:
        return;
    L15:
        return;
    L11:
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    private static void setSSLParametersOnImpl(SSLParameters r4, SSLParametersImpl r5) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        r5.setEndpointIdentificationAlgorithm((String) r4.getClass().getMethod("getEndpointIdentificationAlgorithm", new Class[0]).invoke(r4, new Object[0]));
        r5.setUseCipherSuitesOrder(((Boolean) r4.getClass().getMethod("getUseCipherSuitesOrder", new Class[0]).invoke(r4, new Object[0])).booleanValue());
    }

    public static void setSocketWriteTimeout(Socket r13, long r14) throws SocketException {
        FileDescriptor r15 = getFileDescriptor(r13);     // Catch: Exception -> L42
        if (r15 == null) goto L41;
        if (r15.valid() == false) goto L41;
        Class<?> r0 = getClass(new String[]{"android.system.StructTimeval", "libcore.io.StructTimeval"});     // Catch: Exception -> L42
        if (r0 != null) goto L11;
        Log.w("Conscrypt", "StructTimeval == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L11:
        Method r2 = r0.getDeclaredMethod("fromMillis", new Class[]{Long.TYPE});     // Catch: Exception -> L42
        if (r2 != null) goto L15;
        Log.w("Conscrypt", "fromMillis == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L15:
        Object r16 = r2.invoke(null, new Object[]{Long.valueOf(r14)});     // Catch: Exception -> L42
        Field r3 = Class.forName("libcore.io.Libcore").getField("os");     // Catch: Exception -> L42
        if (r3 != null) goto L19;
        Log.w("Conscrypt", "os == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L19:
        Object r4 = r3.get(null);     // Catch: Exception -> L42
        if (r4 != null) goto L23;
        Log.w("Conscrypt", "instance_os == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L23:
        Class<?> r5 = getClass(new String[]{"android.system.OsConstants", "libcore.io.OsConstants"});     // Catch: Exception -> L42
        if (r5 != null) goto L27;
        Log.w("Conscrypt", "OsConstants == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L27:
        Field r6 = r5.getField("SOL_SOCKET");     // Catch: Exception -> L42
        if (r6 != null) goto L31;
        Log.w("Conscrypt", "SOL_SOCKET == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L31:
        Field r7 = r5.getField("SO_SNDTIMEO");     // Catch: Exception -> L42
        if (r7 != null) goto L35;
        Log.w("Conscrypt", "SO_SNDTIMEO == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L35:
        Class<?> r8 = r4.getClass();     // Catch: Exception -> L42
        Class<?> r11 = Integer.TYPE;     // Catch: Exception -> L42
        Method r1 = r8.getMethod("setsockoptTimeval", new Class[]{FileDescriptor.class, r11, r11, r0});     // Catch: Exception -> L42
        if (r1 != null) goto L39;
        Log.w("Conscrypt", "setsockoptTimeval == null; not setting socket write timeout");     // Catch: Exception -> L42
        return;
    L39:
        r1.invoke(r4, new Object[]{r15, r6.get(null), r7.get(null), r16});     // Catch: Exception -> L42
        return;
    L41:
        throw new SocketException("Socket closed");     // Catch: Exception -> L42
    L42:
        e = e;
        StringBuilder r17 = new StringBuilder();
        String r18 = "Could not set socket write timeout: ";
    L44:
        r17.append(r18);
        r17.append(e);
        logStackTraceSnippet(r17.toString(), e);
        e = e.getCause();
        if (e == null) goto L50;
        r17 = new StringBuilder();
        r18 = "Caused by: ";
        goto L44
    }

    public static void setup() {
    }

    static boolean supportsConscryptCertStore() {
        return false;
    }

    static boolean supportsX509ExtendedTrustManager() {
        if (Build.VERSION.SDK_INT <= 23) goto L5;
        return true;
    L5:
        return false;
    }

    public static AlgorithmParameterSpec toGCMParameterSpec(int r8, byte[] r9) {
        Class<?> r2 = Class.forName("javax.crypto.spec.GCMParameterSpec");     // Catch: ClassNotFoundException -> L5
    L6:
        if (r2 != null) goto L23;
    L20:
        return null;
    L23:
        return (AlgorithmParameterSpec) r2.getConstructor(new Class[]{Integer.TYPE, byte[].class}).newInstance(new Object[]{Integer.valueOf(r8), r9});
    L14:
        Throwable e = e;
    L19:
        logStackTraceSnippet("Can't find GCMParameterSpec class", e);
    L12:
        e = e;
    L16:
        e = e;
    L18:
        e = e;
    L10:
        e = move-exception;
        e = e.getCause();
    L5:
        r2 = null;
        goto L6
    }

    static SSLEngine unwrapEngine(SSLEngine r0) {
        return r0;
    }

    static SSLEngine wrapEngine(ConscryptEngine r0) {
        return r0;
    }

    public static OpenSSLKey wrapRsaKey(PrivateKey r0) {
        return null;
    }

    public static SSLSession wrapSSLSession(ExternalSession r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return r2;
    L5:
        return new Java8ExtendedSSLSession(r2);
    }

    public static SSLSocketFactory wrapSocketFactoryIfNeeded(OpenSSLSocketFactoryImpl r2) {
        if (Build.VERSION.SDK_INT < 22) goto L5;
        return r2;
    L5:
        return new KitKatPlatformOpenSSLSocketAdapterFactory(r2);
    }
}
