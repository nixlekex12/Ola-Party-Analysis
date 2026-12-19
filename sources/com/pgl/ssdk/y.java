package com.pgl.ssdk;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class y {
    private static final FileFilter a = null;

    static class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r2) {
            return Pattern.matches("cpu[0-9]", r2.getName());
        }
    }

    static {
        a = new a();
    }

    private static String a(String r2) {
        String r0 = null;
        FileReader r1 = new FileReader(r2);     // Catch: Throwable -> L10
        BufferedReader r3 = new BufferedReader(r1);     // Catch: Throwable -> L9
        r0 = r3.readLine();     // Catch: Throwable -> L8
        r3.close();     // Catch: Throwable -> L24
    L33:
        r1.close();     // Catch: Throwable -> L18
    L19:
        if (r0 != null) goto L23;
        return "0";
    L23:
        return r0.trim();
    L11:
        if (r3 != null) goto L25;
    L15:
        if (r1 == null) goto L19;
    L25:
        r3.close();     // Catch: Throwable -> L14
    L9:
        r3 = null;
    L10:
        r3 = null;
        r1 = null;
        goto L11
    }

    private static HashMap<String, String> a() {
        HashMap<String, String> r0 = new HashMap();
        BufferedReader r1 = null;
        FileReader r2 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L17
        BufferedReader r3 = new BufferedReader(r2);     // Catch: Throwable -> L16
    L36:
        String r4 = r3.readLine();     // Catch: Throwable -> L15
        if (r4 == null) goto L38;
        String[] r5 = r4.split(":", 2);     // Catch: Throwable -> L15
        if (r5.length < 2) goto L36;
        String r6 = r5[0].trim();     // Catch: Throwable -> L15
        String r7 = r5[1].trim();     // Catch: Throwable -> L15
        if (r0.get(r6) != null) goto L36;
        r0.put(r6, r7);     // Catch: Throwable -> L15
        goto L36
    L38:
        r3.close();     // Catch: Throwable -> L26
    L30:
        r2.close();     // Catch: Throwable -> L27
    L25:
        return r0;
    L15:
        r1 = r3;
    L18:
        if (r1 != null) goto L34;
    L22:
        if (r2 != null) goto L30;
    L34:
        r1.close();     // Catch: Throwable -> L21
    L17:
        r2 = null;
        goto L18
    }

    public static String b() {
        JSONObject r0 = new JSONObject();
        HashMap<String, String> r1 = a();     // Catch: Throwable -> L31
        int r3 = new File("/sys/devices/system/cpu/").listFiles(a).length;     // Catch: Throwable -> L7
    L8:
        r0.put("core", r3);     // Catch: Throwable -> L31
        String r4 = null;
        String r2 = r1.get("Hardware");     // Catch: Throwable -> L12
    L13:
        String r5 = "";
        if (r2 != null) goto L16;
        String r6 = "";
    L17:
        r0.put("hw", r6);     // Catch: Throwable -> L31
        r0.put("max", a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));     // Catch: Throwable -> L31
        r0.put("min", a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq"));     // Catch: Throwable -> L31
        r4 = r1.get("Features");     // Catch: Throwable -> L25
    L26:
        if (r4 == null) goto L29;
        r5 = r4.trim();     // Catch: Throwable -> L31
    L29:
        r0.put("ft", r5);     // Catch: Throwable -> L31
        goto L32
    L16:
        r6 = r2.trim();     // Catch: Throwable -> L31
    L12:
        r2 = null;
    L7:
        r3 = -1;
    L32:
        String r7 = r0.toString();
        if (r7 != null) goto L37;
        return "{}";
    L37:
        return r7.trim();
    }
}
