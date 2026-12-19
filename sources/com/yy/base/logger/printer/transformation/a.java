package com.yy.base.logger.printer.transformation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private Date a;
    private SimpleDateFormat b;

    public a() {
        this(null);
    }

    public a(SimpleDateFormat r3) {
        this.a = new Date();
        if (r3 != null) goto L5;
        r3 = new SimpleDateFormat("HH:mm:ss.SSS", Locale.SIMPLIFIED_CHINESE);
    L5:
        this.b = r3;
    }

    public String a(long r2) {
        this.a.setTime(r2);
        return this.b.format(this.a);
    }
}
