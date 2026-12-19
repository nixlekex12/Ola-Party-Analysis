package org.conscrypt;

import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedKeyManager;

/* JADX INFO: loaded from: classes12.dex */
class KeyManagerImpl extends X509ExtendedKeyManager {
    private final HashMap<String, KeyStore.PrivateKeyEntry> hash;

    KeyManagerImpl(KeyStore r6, char[] r7) {
        this.hash = new HashMap();
        Enumeration<String> r0 = r6.aliases();     // Catch: KeyStoreException -> L16
    L5:
        if (r0.hasMoreElements() == false) goto L29;
        String r1 = r0.nextElement();
        if (r6.entryInstanceOf(r1, KeyStore.PrivateKeyEntry.class) == false) goto L5;
        KeyStore.PrivateKeyEntry r2 = (KeyStore.PrivateKeyEntry) r6.getEntry(r1, new KeyStore.PasswordProtection(r7));     // Catch: UnsupportedOperationException -> L11 Throwable -> L14 Throwable -> L14 Throwable -> L14
    L12:
        this.hash.put(r1, r2);     // Catch: Throwable -> L14 Throwable -> L14 Throwable -> L14
    L11:
        r2 = new KeyStore.PrivateKeyEntry((PrivateKey) r6.getKey(r1, r7), r6.getCertificateChain(r1));     // Catch: Throwable -> L14 Throwable -> L14 Throwable -> L14
        goto L12
    L29:
        return;
    }

    private String[] chooseAlias(String[] r17, Principal[] r18) {
        if (r17 == null) goto L56;
        if (r17.length == 0) goto L56;
        if (r18 != null) goto L9;
        List r3 = null;
    L10:
        ArrayList r4 = new ArrayList();
        Iterator<Map.Entry<String, KeyStore.PrivateKeyEntry>> r6 = this.hash.entrySet().iterator();
    L12:
        if (r6.hasNext() == false) goto L50;
        Map.Entry<String, KeyStore.PrivateKeyEntry> r7 = r6.next();
        String r8 = r7.getKey();
        Certificate[] r9 = r7.getValue().getCertificateChain();
        int r10 = 0;
        Certificate r11 = r9[0];
        String r12 = r11.getPublicKey().getAlgorithm();
        if ((r11 instanceof X509Certificate) == false) goto L16;
        String r13 = ((X509Certificate) r11).getSigAlgName().toUpperCase(Locale.US);
    L17:
        int r14 = r17.length;
        int r15 = 0;
    L18:
        if (r15 >= r14) goto L12;
        String r16 = r17[r15];
        if (r16 == null) goto L48;
        int r19 = r16.indexOf(95);
        if (r19 != (-1)) goto L25;
        String r2 = null;
    L27:
        if (r12.equals(r16) == false) goto L48;
        if (r2 == null) goto L34;
        if (r13 == null) goto L34;
        if (r13.contains(r2) == false) goto L48;
    L34:
        if (r18 != null) goto L36;
    L47:
        r4.add(r8);
        goto L48
    L36:
        if (r18.length == 0) goto L47;
        int r5 = r9.length;
        int r110 = 0;
    L39:
        if (r110 >= r5) goto L48;
        Certificate r111 = r9[r110];
        if ((r111 instanceof X509Certificate) == false) goto L46;
        if (r3.contains(((X509Certificate) r111).getIssuerX500Principal()) == false) goto L46;
        r4.add(r8);
    L46:
        r110 = r110 + 1;
        goto L39
    L25:
        r2 = r16.substring(r19 + 1);
        r16 = r16.substring(r10, r19);
    L48:
        r15 = r15 + 1;
        r10 = 0;
        goto L18
    L16:
        r13 = null;
        goto L17
    L50:
        if (r4.isEmpty() == false) goto L52;
        return null;
    L52:
        return (String[]) r4.toArray(new String[r4.size()]);
    L9:
        r3 = Arrays.asList(r18);
    L56:
        return null;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseClientAlias(String[] r1, Principal[] r2, Socket r3) {
        String[] r4 = chooseAlias(r1, r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        return r4[0];
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public String chooseEngineClientAlias(String[] r1, Principal[] r2, SSLEngine r3) {
        String[] r4 = chooseAlias(r1, r2);
        if (r4 != null) goto L6;
        return null;
    L6:
        return r4[0];
    }

    @Override // javax.net.ssl.X509ExtendedKeyManager
    public String chooseEngineServerAlias(String r2, Principal[] r3, SSLEngine r4) {
        String[] r5 = chooseAlias(new String[]{r2}, r3);
        if (r5 != null) goto L6;
        return null;
    L6:
        return r5[0];
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseServerAlias(String r2, Principal[] r3, Socket r4) {
        String[] r5 = chooseAlias(new String[]{r2}, r3);
        if (r5 != null) goto L6;
        return null;
    L6:
        return r5[0];
    }

    @Override // javax.net.ssl.X509KeyManager
    public X509Certificate[] getCertificateChain(String r4) {
        X509Certificate[] r0 = null;
        if (r4 != null) goto L6;
        return null;
    L6:
        if (this.hash.containsKey(r4) == false) goto L13;
        Certificate[] r5 = this.hash.get(r4).getCertificateChain();
        int r1 = 0;
        if ((r5[0] instanceof X509Certificate) == false) goto L13;
        r0 = new X509Certificate[r5.length];
    L11:
        if (r1 >= r5.length) goto L13;
        r0[r1] = (X509Certificate) r5[r1];
        r1 = r1 + 1;
    L13:
        return r0;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getClientAliases(String r3, Principal[] r4) {
        return chooseAlias(new String[]{r3}, r4);
    }

    @Override // javax.net.ssl.X509KeyManager
    public PrivateKey getPrivateKey(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (this.hash.containsKey(r3) == true) goto L8;
        return null;
    L8:
        return this.hash.get(r3).getPrivateKey();
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getServerAliases(String r3, Principal[] r4) {
        return chooseAlias(new String[]{r3}, r4);
    }
}
