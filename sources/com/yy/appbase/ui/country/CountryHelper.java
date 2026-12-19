package com.yy.appbase.ui.country;

import com.live.party.R;
import com.yy.appbase.unifyconfig.config.k7;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CountryHelper {
    private static List<CountryInfo> a;

    public static class CountryInfo implements Serializable {
        private static final long serialVersionUID = 1;
        public String code;
        public String englishName;
        public boolean isIndex;
        public String numberCode;

        public CountryInfo() {
            this.englishName = "";
            this.code = "";
            this.numberCode = "";
        }

        public static CountryInfo parseString(String r5) {
            if (r5 != null) goto L5;
        L16:
            m.d("CountryHelper", "获取国家区号出错：content为空", new Object[0]);
            return null;
        L5:
            if (r5.length() <= 0) goto L16;
            String[] r6 = r5.split("--");
            if (r6 != null) goto L10;
        L14:
            m.d("CountryHelper", "获取国家区号出错：无字段", new Object[0]);
            return null;
        L10:
            if (r6.length <= 2) goto L14;
            CountryInfo r0 = new CountryInfo();
            r0.englishName = r6[0];
            r0.code = r6[1];
            r0.numberCode = r6[2];
            return r0;
        }

        public String toString() {
            return "CountryInfo{englishName='" + this.englishName + "', code='" + this.code + "', numberCode='" + this.numberCode + "', isIndex=" + this.isIndex + '}';
        }
    }

    private static void a() {
        if (g.e() == true) goto L5;
        return;
    L5:
        if (d1.g("dev_enable_zh", false) == true) goto L7;
        return;
    L7:
        if (a.size() > 0) goto L9;
        return;
    L9:
        if (a.get(0).englishName.equals("测试") == true) goto L15;
        a.add(0, b("测试"));
        a.add(1, CountryInfo.parseString("China--CN--86"));
        return;
    }

    private static CountryInfo b(String r2) {
        CountryInfo r0 = new CountryInfo();
        r0.isIndex = true;
        r0.englishName = r2;
        return r0;
    }

    public static List<CountryInfo> c() {
        List<CountryInfo> r0 = a;
        if (r0 != null) goto L5;
    L8:
        InputStream r1 = null;
        InputStream r2 = com.yy.base.g.b.getResources().openRawResource(R.raw.country_new);     // Catch: Throwable -> L39 Exception -> L42
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r2));     // Catch: Throwable -> L35 Exception -> L37
    L72:
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L33 Exception -> L63
        String r5 = "";
    L12:
        String r6 = r3.readLine();     // Catch: Throwable -> L33 Exception -> L63
        if (r6 == null) goto L28;
        CountryInfo r7 = CountryInfo.parseString(r6);     // Catch: Throwable -> L33 Exception -> L63
        if (r7 == null) goto L12;
        if (e(r7) == true) goto L12;
        String r8 = r7.englishName;     // Catch: Throwable -> L33 Exception -> L63
        if (r8 != null) goto L21;
    L27:
        r4.add(r7);     // Catch: Throwable -> L33 Exception -> L63
        goto L12
    L21:
        if (r8.length() <= 0) goto L27;
        String r9 = r7.englishName.substring(0, 1);     // Catch: Throwable -> L33 Exception -> L63
        if (p1.E(r5) == false) goto L25;
    L26:
        r5 = r7.englishName.substring(0, 1);     // Catch: Throwable -> L33 Exception -> L63
        r4.add(b(r5));     // Catch: Throwable -> L33 Exception -> L63
        goto L27
    L25:
        if (p1.m(r5, r9) == true) goto L27;
    L28:
        a = r4;     // Catch: Throwable -> L33 Exception -> L63
        if (r2 == null) goto L31;
        r2.close();     // Catch: IOException -> L46
    L31:
        r3.close();     // Catch: IOException -> L46
    L6:
        a();
        return a;
    L33:
        Throwable th = th;
    L54:
        if (r2 != null) goto L67;
    L58:
        if (r3 == null) goto L62;
        r3.close();     // Catch: IOException -> L56
    L56:
        e = move-exception;
        e.printStackTrace();
    L62:
        throw th;
    L67:
        r2.close();     // Catch: IOException -> L56
    L38:
        r1 = r2;
    L64:
        a = new ArrayList(0);     // Catch: Throwable -> L52
        if (r1 == null) goto L48;
        r1.close();     // Catch: IOException -> L46
    L48:
        if (r3 == null) goto L6;
        r3.close();     // Catch: IOException -> L46
    L52:
        th = th;
        r2 = r1;
    L41:
        th = th;
    L37:
        r3 = null;
    L35:
        th = th;
        r3 = null;
        goto L41
    L46:
        e = move-exception;
        e.printStackTrace();
    L42:
        r3 = null;
    L39:
        th = th;
        r2 = null;
        r3 = null;
        goto L41
    L5:
        if (r0.size() <= 0) goto L8;
        goto L6
    }

    public static CountryInfo d(String r4) {
        List<CountryInfo> r0 = c();
        if (r.f(r0) == false) goto L5;
        return null;
    L5:
        Iterator<CountryInfo> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        CountryInfo r2 = r1.next();
        if (r2.code.equalsIgnoreCase(r4) == false) goto L7;
        return r2;
    L11:
        return null;
    }

    private static boolean e(CountryInfo r2) {
        if (k7.b() == false) goto L5;
    L13:
        return false;
    L5:
        if (r2.code.equals("CN") == false) goto L7;
    L12:
        return true;
    L7:
        if (r2.code.equals("HK") == true) goto L12;
        if (r2.code.equals("MO") == true) goto L12;
        if (r2.code.equals("TW") == false) goto L13;
        goto L12
    }

    public static boolean f(char r1, char r2) {
        if (r1 != r2) goto L4;
    L9:
        return true;
    L4:
        if ((r1 - ' ') == r2) goto L9;
        if ((r1 + ' ') == r2) goto L9;
        return false;
    }
}
