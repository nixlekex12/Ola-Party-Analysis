package com.yy.gslbsdk.util;

import android.annotation.SuppressLint;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"SimpleDateFormat"})
public class b {
    public static SimpleDateFormat a;
    public static SimpleDateFormat b;
    public static SimpleDateFormat c;
    public static SimpleDateFormat d;
    public static SimpleDateFormat e;
    public static SimpleDateFormat f;
    public static SimpleDateFormat g;
    public static SimpleDateFormat h;
    public static DecimalFormat i;

    static {
        a = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        b = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒");
        c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        d = new SimpleDateFormat("yyyy/MM/dd");
        e = new SimpleDateFormat("yyyy-MM-dd");
        f = new SimpleDateFormat("HH:mm:ss");
        g = new SimpleDateFormat("HH:mm");
        h = new SimpleDateFormat("yyyy");
        i = new DecimalFormat("0.00");
    }

    public static boolean a(List<?> r1, Object r2) {
        Iterator<?> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r3.next().equals(r2) == false) goto L4;
        return true;
    L9:
        return false;
    }
}
