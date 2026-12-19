package org.apache.commons.io;

import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final char a = 0;
    private static final char b = 0;

    static {
        a = File.separatorChar;
        if (a() == false) goto L5;
        char r0 = '/';
    L6:
        b = r0;
        return;
    L5:
        r0 = '\\';
        goto L6
    }

    static boolean a() {
        if (a != '\\') goto L5;
        return true;
    L5:
        return false;
    }
}
