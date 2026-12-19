package com.bykv.vk.openvk.component.video.pvs.vG;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.vk.openvk.component.video.pvs.icD.Mxy;
import com.bykv.vk.openvk.component.video.pvs.icD.NB.NB;
import com.bykv.vk.openvk.component.video.pvs.icD.icD.vG;
import com.bytedance.sdk.component.so.sUS;
import com.bytedance.sdk.component.so.so;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pvs {
    private static final Handler icD = null;
    public static final Charset pvs = null;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.pvs.vG.pvs$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {
        private Pattern pvs;

        AnonymousClass1() {
            this.pvs = Pattern.compile("^cpu[0-9]+$");
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, String r2) {
            return this.pvs.matcher(r2).matches();
        }
    }

    static {
        icD = new Handler(Looper.getMainLooper());
        pvs = Charset.forName("UTF-8");
    }

    public static int icD(String r1) {
        return pvs(r1, 0);
    }

    public static String icD(int r2, int r3) {
        if (r2 < 0) goto L7;
        if (r3 <= 0) goto L7;
        return r2 + "-" + r3;
    L7:
        if (r2 > 0) goto L9;
        if (r2 >= 0) goto L14;
        if (r3 > 0) goto L13;
        return null;
    L13:
        return "-".concat(String.valueOf(r3));
    L14:
        return null;
    L9:
        return r2 + "-";
    }

    public static String icD(List<Mxy.icD> r6) {
        if (r6 != null) goto L4;
        return "";
    L4:
        if (r6.size() == 0) goto L19;
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.size();
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L13;
        Mxy.icD r4 = r6.get(0);
        if (r4 == null) goto L11;
        r0.append(r4.pvs);
        r0.append(": ");
        r0.append(r4.icD);
        r0.append("\r\n");
    L11:
        r3 = r3 + 1;
        goto L7
    L13:
        return r0.toString();
    L19:
        return "";
    }

    public static String icD(Map<String, String> r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.size() == 0) goto L15;
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<String, String> r1 = r4.next();
        r0.append(r1.getKey());
        r0.append(": ");
        r0.append(r1.getValue());
        r0.append("\r\n");
        goto L8
    L11:
        return r0.toString();
    L15:
        return "";
    }

    public static boolean icD() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L6;
        return true;
    L6:
        return false;
    }

    public static int pvs() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    public static int pvs(com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r4) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        if (r4.pvs() != 200) goto L11;
        String r5 = r4.pvs("Content-Length", null);
    L9:
        return pvs(r5, -1);
    L11:
        if (r4.pvs() != 206) goto L19;
        String r6 = r4.pvs("Content-Range", null);
        if (TextUtils.isEmpty(r6) == true) goto L19;
        int r1 = r6.lastIndexOf("/");
        if (r1 < 0) goto L19;
        if (r1 >= (r6.length() - 1)) goto L19;
        r5 = r6.substring(r1 + 1);
    L19:
        return -1;
    }

    public static int pvs(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return r2;
    L8:
        return Integer.parseInt(r1);
    L7:
        return r2;
    }

    public static com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs pvs(com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r7, vG r8, String r9, int r10) {
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r0 = r8.pvs(r9, r10);
        if (r0 != null) goto L20;
        int r4 = pvs(r7);
        String r3 = r7.pvs("Content-Type", null);
        if (r4 > 0) goto L7;
        return r0;
    L7:
        if (TextUtils.isEmpty(r3) == true) goto L22;
        NB r1 = r7.yiw();
        if (r1 == null) goto L11;
        String r2 = r1.icD;
        String r5 = icD(r1.NB);
    L12:
        String r11 = icD(r7.vG());
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L15
        r6.put("requestUrl", r2);     // Catch: Throwable -> L15
        r6.put("requestHeaders", r5);     // Catch: Throwable -> L15
        r6.put("responseHeaders", r11);     // Catch: Throwable -> L15
        String r12 = r6.toString();     // Catch: Throwable -> L15
    L16:
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r13 = new com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs(r9, r3, r4, r10, r12);
        r8.pvs(r13);
        return r13;
    L15:
        r12 = "";
        goto L16
    L11:
        r5 = "";
        r2 = r5;
        goto L12
    L22:
        return r0;
    L20:
        return r0;
    }

    public static String pvs(int r0, int r1) {
        String r2 = icD(r0, r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return "bytes=".concat(r2);
    }

    public static String pvs(com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r10, int r11) {
        if (r10 != null) goto L4;
        return null;
    L4:
        if (r10.icD() == false) goto L39;
        StringBuilder r0 = new StringBuilder();
        r0.append(r10.NB().toUpperCase());
        r0.append(' ');
        r0.append(r10.pvs());
        r0.append(' ');
        r0.append(r10.sUS());
        r0.append("\r\n");
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L9;
        Log.i("TAG_PROXY_headers", r10.NB().toUpperCase() + " " + r10.pvs() + " " + r10.sUS());
    L9:
        List<Mxy.icD> r2 = pvs(r10.vG());
        boolean r3 = true;
        if (r2 == null) goto L24;
        int r5 = r2.size();
        int r6 = 0;
    L12:
        if (r6 >= r5) goto L24;
        Mxy.icD r7 = r2.get(r6);
        if (r7 == null) goto L23;
        String r8 = r7.pvs;
        String r9 = r7.icD;
        r0.append(r8);
        r0.append(": ");
        r0.append(r9);
        r0.append("\r\n");
        if ("Content-Range".equalsIgnoreCase(r8) == false) goto L19;
    L17:
        r3 = false;
        goto L23
    L19:
        if ("Accept-Ranges".equalsIgnoreCase(r8) == false) goto L23;
        if ("bytes".equalsIgnoreCase(r9) == true) goto L17;
    L23:
        r6 = r6 + 1;
    L24:
        if (r3 == false) goto L28;
        int r12 = pvs(r10);
        if (r12 <= 0) goto L28;
        r0.append("Content-Range: bytes ");
        r0.append(Math.max(r11, 0));
        r0.append("-");
        r0.append(r12 - 1);
        r0.append("/");
        r0.append(r12);
        r0.append("\r\n");
    L28:
        r0.append("Connection: close\r\n");
        r0.append("\r\n");
        String r13 = r0.toString();
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L31;
        Log.i("TAG_PROXY_WRITE_TO_MP", r13);
    L31:
        return r13;
    L39:
        return null;
    }

    public static String pvs(com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r4, boolean r5, boolean r6) {
        if (r4 != null) goto L9;
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L7;
        Log.e("TAG_PROXY_Response", "response null");
    L7:
        return "response null";
    L9:
        if (r4.icD() == false) goto L11;
        String r1 = r4.pvs("Content-Type", null);
        if (vG(r1) == false) goto L18;
        int r2 = pvs(r4);
        if (r2 <= 0) goto L25;
        if (r5 == false) goto L39;
        String r7 = r4.pvs("Accept-Ranges", null);
        if (r7 == null) goto L35;
        if (r7.contains("bytes") == true) goto L39;
    L35:
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L38;
        Log.e("TAG_PROXY_Response", "Accept-Ranges: ".concat(String.valueOf(r7)));
    L38:
        return "Accept-Ranges: ".concat(String.valueOf(r7));
    L39:
        if (r6 == true) goto L41;
    L46:
        return null;
    L41:
        if (r4.Jd() != null) goto L46;
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L45;
        Log.e("TAG_PROXY_Response", "response body null");
    L45:
        return "response body null";
    L25:
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L28;
        Log.e("TAG_PROXY_Response", "Content-Length: ".concat(String.valueOf(r2)));
    L28:
        return "Content-Length: ".concat(String.valueOf(r2));
    L18:
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L21;
        Log.e("TAG_PROXY_Response", "Content-Type: ".concat(String.valueOf(r1)));
    L21:
        return "Content-Type: ".concat(String.valueOf(r1));
    L11:
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L14;
        Log.e("TAG_PROXY_Response", "response code: " + r4.pvs());
    L14:
        return "response code: " + r4.pvs();
    }

    public static String pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r4, int r5) {
        StringBuilder r0 = new StringBuilder();
        if (r5 > 0) goto L5;
        String r1 = "HTTP/1.1 200 OK\r\n";
    L6:
        r0.append(r1);
        r0.append("Accept-Ranges: bytes\r\n");
        r0.append("Content-Type: ");
        r0.append(r4.icD);
        r0.append("\r\n");
        if (r5 > 0) goto L9;
        r0.append("Content-Length: ");
        int r6 = r4.vG;
    L10:
        r0.append(r6);
        r0.append("\r\n");
        r0.append("Connection: close\r\n");
        r0.append("\r\n");
        String r7 = r0.toString();
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L13;
        Log.i("TAG_PROXY_WRITE_TO_MP", r7);
    L13:
        return r7;
    L9:
        r0.append("Content-Range: bytes ");
        r0.append(r5);
        r0.append("-");
        r0.append(r4.vG - 1);
        r0.append("/");
        r0.append(r4.vG);
        r0.append("\r\n");
        r0.append("Content-Length: ");
        r6 = r4.vG - r5;
        goto L10
    L5:
        r1 = "HTTP/1.1 206 Partial Content\r\n";
        goto L6
    }

    public static List<Mxy.icD> pvs(List<Mxy.icD> r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.size() == 0) goto L51;
        int r2 = 0;
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L14;
        int r0 = r7.size();
        int r3 = 0;
    L9:
        if (r3 >= r0) goto L14;
        Mxy.icD r4 = r7.get(r3);
        if (r4 == null) goto L13;
        Log.i("TAG_PROXY_PRE_FILTER", r4.pvs + ": " + r4.pvs);
    L13:
        r3 = r3 + 1;
    L14:
        ArrayList r1 = new ArrayList();
        Iterator<Mxy.icD> r5 = r7.iterator();
    L16:
        if (r5.hasNext() == false) goto L26;
        Mxy.icD r6 = r5.next();
        if ("Host".equals(r6.pvs) == true) goto L25;
        if ("Keep-Alive".equals(r6.pvs) == true) goto L25;
        if ("Connection".equals(r6.pvs) == true) goto L25;
        if ("Proxy-Connection".equals(r6.pvs) == false) goto L16;
    L25:
        r1.add(r6);
        goto L16
    L26:
        r7.removeAll(r1);
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L34;
        int r8 = r7.size();
    L29:
        if (r2 >= r8) goto L34;
        Mxy.icD r9 = r7.get(r2);
        if (r9 == null) goto L33;
        Log.i("TAG_PROXY_POST_FILTER", r9.pvs + ": " + r9.icD);
    L33:
        r2 = r2 + 1;
    L34:
        return r7;
    L51:
        return null;
    }

    public static List<Mxy.icD> pvs(Map<String, String> r5) {
        if (r5 != null) goto L5;
    L13:
        return null;
    L5:
        if (r5.isEmpty() == true) goto L13;
        Set<Map.Entry<String, String>> r6 = r5.entrySet();     // Catch: Throwable -> L14
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L14
        Iterator<Map.Entry<String, String>> r7 = r6.iterator();     // Catch: Throwable -> L14
    L9:
        if (r7.hasNext() == false) goto L12;
        Map.Entry<String, String> r2 = r7.next();     // Catch: Throwable -> L14
        r1.add(new Mxy.icD(r2.getKey(), r2.getValue()));     // Catch: Throwable -> L14
    L12:
        return r1;
    }

    public static List<String> pvs(String... r6) {
        if (r6 != null) goto L5;
    L17:
        return null;
    L5:
        if (r6.length == 0) goto L17;
        ArrayList r1 = new ArrayList(r6.length);
        int r2 = r6.length;
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L14;
        String r4 = r6[r3];
        if (pvs(r4) == false) goto L12;
        r1.add(r4);
    L12:
        r3 = r3 + 1;
        goto L8
    L14:
        if (r1.isEmpty() == false) goto L16;
        return null;
    L16:
        return r1;
    }

    public static void pvs(so r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (icD() == false) goto L9;
        sUS.icD(r2);
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L14;
        Log.e("TAG_PROXY_UTIL", "invoke in pool thread");
        return;
    L14:
        return;
    L9:
        r2.run();
        if (com.bykv.vk.openvk.component.video.pvs.icD.NB.vG == false) goto L15;
        Log.e("TAG_PROXY_UTIL", "invoke calling thread");
        return;
    }

    public static void pvs(Closeable r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void pvs(RandomAccessFile r1) {
        if (r1 == null) goto L8;
        r1.getFD().sync();     // Catch: Throwable -> L5
        r1.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void pvs(Runnable r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (icD() == false) goto L7;
        r1.run();
        return;
    L7:
        icD.post(r1);
    }

    public static void pvs(ServerSocket r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static void pvs(Socket r0) {
        if (r0 == null) goto L8;
        r0.close();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public static boolean pvs(String r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.startsWith("http://") == false) goto L6;
        return true;
    L6:
        if (r1.startsWith("https://") == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean vG(String r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.startsWith("video/") == false) goto L6;
        return true;
    L6:
        if ("application/octet-stream".equals(r1) == false) goto L8;
        return true;
    L8:
        if ("binary/octet-stream".equals(r1) == false) goto L15;
        return true;
    L15:
        return false;
    }
}
