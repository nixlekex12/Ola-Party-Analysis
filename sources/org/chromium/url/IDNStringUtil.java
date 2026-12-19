package org.chromium.url;

import java.net.IDN;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes11.dex */
@JNINamespace
public class IDNStringUtil {
    public IDNStringUtil() {
    }

    @CalledByNative
    private static String idnToASCII(String r1) {
        return IDN.toASCII(r1, 2);
    L5:
        return null;
    }
}
