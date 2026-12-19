package com.apm.insight.l;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static DateFormat a;

    static {
    }

    public static DateFormat a() {
        if (a != null) goto L6;
        a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    L6:
        return a;
    }
}
