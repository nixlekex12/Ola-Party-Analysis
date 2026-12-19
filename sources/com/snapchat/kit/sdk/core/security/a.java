package com.snapchat.kit.sdk.core.security;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonParseException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class a implements EncryptDecryptAlgorithm {
    private final SecretKey a;
    private final com.google.gson.e b;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.core.security.a$a, reason: collision with other inner class name */
    private static class C0610a {
        String a;
        String b;

        C0610a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public a(SecretKey r1, com.google.gson.e r2) {
        this.a = r1;
        this.b = r2;
    }

    private C0610a a(@NonNull String r4) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        Cipher r0 = Cipher.getInstance("AES/GCM/NoPadding");
        r0.init(1, this.a);
        byte[] r1 = r0.getIV();
        byte[] r5 = r0.doFinal(r4.getBytes());
        return new C0610a(Base64.encodeToString(r1, 0), Base64.encodeToString(r5, 0));
    }

    private String a(@NonNull C0610a r5) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        byte[] r0 = Base64.decode(r5.a, 0);
        byte[] r6 = Base64.decode(r5.b, 0);
        Cipher r1 = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec r2 = new GCMParameterSpec(TJ.FLAG_FORCESSE3, r0);
        r1.init(2, this.a, r2);
        return new String(r1.doFinal(r6));
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String decrypt(@Nullable String r4) {
        C0610a r5 = (C0610a) this.b.l(r4, C0610a.class);     // Catch: JsonParseException -> L5
    L6:
        if (r5 != null) goto L8;
    L14:
        return null;
    L8:
        if (r5.b == null) goto L14;
        if (r5.a == null) goto L14;
        return a(r5);
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String encrypt(@Nullable String r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return this.b.u(a(r3));
    L7:
        return null;
    }
}
