package com.bykv.vk.openvk.component.video.pvs.icD;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Mxy {
    public final List<icD> icD;
    public final vG pvs;
    public final pvs vG;

    static final class Jd extends Exception {
        Jd(String r1) {
            super(r1);
        }
    }

    public static final class icD {
        public final String icD;
        public final String pvs;

        public icD(String r1, String r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        static icD pvs(String r4) throws Jd {
            int r0 = r4.indexOf(":");
            if (r0 == (-1)) goto L13;
            String r2 = r4.substring(0, r0).trim();
            String r1 = r4.substring(r0 + 1).trim();
            if (r2.length() == 0) goto L11;
            if (r1.length() == 0) goto L11;
            return new icD(r2, r1);
        L11:
            throw new Jd("request header format error, header: ".concat(r4));
        L13:
            throw new Jd("request header format error, header: ".concat(r4));
        }

        public String toString() {
            return "Header{name='" + this.pvs + "', value='" + this.icD + "'}";
        }
    }

    static final class pvs {
        final int Jd;
        final int NB;
        final String icD;
        final int pvs;
        final String sUS;
        final String vG;
        final List<String> yiw;

        private pvs(int r1, String r2, String r3, int r4, int r5, String r6, List<String> r7) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
            this.Jd = r4;
            this.NB = r5;
            this.sUS = r6;
            this.yiw = r7;
        }

        static pvs pvs(vG r14, List<icD> r15) throws Jd {
            int r0 = r14.icD.indexOf("?");
            if (r0 == (-1)) goto L77;
            ArrayList r9 = new ArrayList();
            String[] r1 = r14.icD.substring(r0 + 1).split(ContainerUtils.FIELD_DELIMITER);
            int r2 = r1.length;
            String r4 = null;
            String r7 = null;
            String r8 = null;
            int r6 = 0;
            int r10 = 0;
        L6:
            if (r10 >= r2) goto L25;
            String[] r11 = r1[r10].split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (r11.length != 2) goto L23;
            if ("rk".equals(r11[0]) == false) goto L13;
            r7 = Uri.decode(r11[1]);
            goto L23
        L13:
            if ("k".equals(r11[0]) == false) goto L16;
            r8 = Uri.decode(r11[1]);
            goto L23
        L16:
            if (r11[0].startsWith("u") == false) goto L19;
            r9.add(Uri.decode(r11[1]));
            goto L23
        L19:
            if ("f".equals(r11[0]) == false) goto L23;
            if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD(r11[1]) != 1) goto L23;
            r6 = 1;
        L23:
            r10 = r10 + 1;
            goto L6
        L25:
            if (TextUtils.isEmpty(r7) == true) goto L75;
            if (TextUtils.isEmpty(r8) == true) goto L75;
            if (r15 == null) goto L67;
            Iterator<icD> r16 = r15.iterator();
            int r3 = 0;
            int r5 = 0;
        L31:
            if (r16.hasNext() == false) goto L66;
            icD r12 = r16.next();
            if (r12 == null) goto L31;
            if ("Range".equalsIgnoreCase(r12.pvs) == false) goto L31;
            int r13 = r12.icD.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
            if (r13 == (-1)) goto L65;
            if ("bytes".equalsIgnoreCase(r12.icD.substring(0, r13).trim()) == false) goto L63;
            String r17 = r12.icD.substring(r13 + 1);
            if (r17.contains(",") == true) goto L61;
            int r18 = r17.indexOf("-");
            if (r18 == (-1)) goto L59;
            String r19 = r17.substring(0, r18).trim();
            String r20 = r17.substring(r18 + 1).trim();
            if (r19.length() <= 0) goto L49;
            r3 = Integer.parseInt(r19);     // Catch: NumberFormatException -> L56
        L49:
            if (r20.length() <= 0) goto L55;
            r5 = Integer.parseInt(r20);     // Catch: NumberFormatException -> L56
            if (r3 <= r5) goto L55;
            throw new Jd("Range format error, Range: " + r12.icD);     // Catch: NumberFormatException -> L56
        L55:
            r4 = r12.icD;
        L57:
            throw new Jd("Range format error, Range: " + r12.icD);
        L59:
            throw new Jd("Range format error, Range: " + r12.icD);
        L61:
            throw new Jd("Range format error, Range: " + r12.icD);
        L63:
            throw new Jd("Range format error, Range: " + r12.icD);
        L65:
            throw new Jd("Range format error, Range: " + r12.icD);
        L66:
            int r110 = r5;
            String r21 = r4;
        L69:
            if (r9.isEmpty() == true) goto L73;
            return new pvs(r6, r7, r8, r3, r110, r21, r9);
        L73:
            throw new Jd("no url found: path: " + r14.icD);
        L67:
            r21 = null;
            r110 = 0;
            r3 = 0;
        L75:
            throw new Jd("rawKey or key is empty, path: " + r14.icD);
        L77:
            throw new Jd("path format error, path: " + r14.icD);
        }

        public String toString() {
            return "Extra{flag=" + this.pvs + ", rawKey='" + this.icD + "', key='" + this.vG + "', from=" + this.Jd + ", to=" + this.NB + ", urls=" + this.yiw + '}';
        }
    }

    static final class vG {
        final String icD;
        final String pvs;
        final String vG;

        private vG(String r1, String r2, String r3) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
        }

        static vG pvs(String r5) throws Jd {
            int r1 = r5.indexOf(32);
            if (r1 == (-1)) goto L19;
            int r0 = r5.lastIndexOf(32);
            if (r0 <= r1) goto L17;
            String r3 = r5.substring(0, r1).trim();
            String r2 = r5.substring(r1 + 1, r0).trim();
            String r4 = r5.substring(r0 + 1).trim();
            if (r3.length() == 0) goto L15;
            if (r2.length() == 0) goto L15;
            if (r4.length() == 0) goto L15;
            return new vG(r3, r2, r4);
        L15:
            throw new Jd("request line format error, line: ".concat(r5));
        L17:
            throw new Jd("request line format error, line: ".concat(r5));
        L19:
            throw new Jd("request line format error, line: ".concat(r5));
        }

        public String toString() {
            return "RequestLine{method='" + this.pvs + "', path='" + this.icD + "', version='" + this.vG + "'}";
        }
    }

    public Mxy(vG r1, List<icD> r2, pvs r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    public static Mxy pvs(InputStream r4) throws IOException, Jd {
        BufferedReader r0 = new BufferedReader(new InputStreamReader(r4, com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs));
        ArrayList r5 = new ArrayList();
        vG r1 = null;
    L3:
        String r2 = r0.readLine();
        if (TextUtils.isEmpty(r2) == true) goto L9;
        String r3 = r2.trim();
        if (r1 == null) goto L7;
        r5.add(icD.pvs(r3));
        goto L3
    L7:
        r1 = vG.pvs(r3);
        goto L3
    L9:
        if (r1 == null) goto L13;
        return new Mxy(r1, r5, pvs.pvs(r1, r5));
    L13:
        throw new Jd("request line is null");
    }

    static String pvs(String r5, String r6, List<String> r7) {
        StringBuilder r0 = new StringBuilder(512);
        String r2 = null;
    L3:
        if (r2 != null) goto L5;
    L8:
        r2 = pvs(r0, r5, r6, r7);
        if (r2.length() > 3072) goto L3;
        return r2;
    L5:
        if (r7.size() == 1) goto L6;
        r7.remove(r7.size() - 1);
        goto L8
    L6:
        return null;
    }

    private static String pvs(StringBuilder r2, String r3, String r4, List<String> r5) {
        int r1 = 0;
        r2.delete(0, r2.length());
        r2.append("rk=");
        r2.append(Uri.encode(r3));
        r2.append("&k=");
        r2.append(Uri.encode(r4));
        int r6 = r5.size();
    L3:
        if (r1 >= r6) goto L6;
        r2.append("&u");
        r2.append(r1);
        r2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r2.append(Uri.encode(r5.get(r1)));
        r1 = r1 + 1;
        goto L3
    L6:
        return r2.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.pvs + ", headers=" + this.icD + ", extra=" + this.vG + '}';
    }
}
