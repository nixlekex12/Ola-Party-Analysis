package org.apache.commons.lang3.exception;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static final String[] a = null;

    static {
        a = new String[]{"getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable"};
    }

    public static String a(Throwable r3) {
        StringWriter r0 = new StringWriter();
        r3.printStackTrace(new PrintWriter(r0, true));
        return r0.getBuffer().toString();
    }
}
