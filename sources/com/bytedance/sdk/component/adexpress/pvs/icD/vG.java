package com.bytedance.sdk.component.adexpress.pvs.icD;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.utils.CvL;
import com.bytedance.sdk.component.utils.Ju;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class vG {
    public vG() {
    }

    public static void icD(File r1, com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r1 != null) goto L21;
        return;
    L21:
        new File(r1, r3).delete();     // Catch: Throwable -> L8
    L10:
        if (r2.sUS() == null) goto L18;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r4 = r2.sUS().iterator();
    L13:
        if (r4.hasNext() == false) goto L27;
        new File(r1, com.bytedance.sdk.component.utils.NB.pvs(r4.next().pvs())).delete();     // Catch: Throwable -> L17
        goto L13
    L27:
        return;
    }

    public static void pvs(File r2, com.bytedance.sdk.component.adexpress.pvs.vG.pvs r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r5 = r3.Mxy();
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return;
    L7:
        File r0 = new File(r2, r4);
        File r6 = new File(r0 + ".tmp");
        if (r6.exists() == false) goto L10;
        r6.delete();
    L10:
        FileOutputStream r7 = null;
        FileOutputStream r1 = new FileOutputStream(r6);     // Catch: Throwable -> L20
        r1.write(r5.getBytes("utf-8"));     // Catch: Throwable -> L18
        if (r0.exists() == false) goto L15;
        r0.delete();     // Catch: Throwable -> L18
    L15:
        r6.renameTo(r0);     // Catch: Throwable -> L18
        r1.close();     // Catch: IOException -> L29
        return;
    L44:
        return;
    L18:
        th = th;
        r7 = r1;
    L34:
        Ju.pvs("PlayComponentEngineCacheManager", "version save error3", th);     // Catch: Throwable -> L25
        if (r7 == null) goto L45;
        r7.close();     // Catch: IOException -> L30
        return;
    L46:
        return;
    L45:
        return;
    L25:
        th = move-exception;
        if (r7 != null) goto L36;
    L28:
        throw th;
    L36:
        r7.close();     // Catch: IOException -> L31
    L20:
        th = th;
        goto L34
    }

    @Deprecated
    public static boolean pvs(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2, String r3) {
        if (r2 != null) goto L15;
        return true;
    L15:
    L12:
        return false;
    L5:
        if (TextUtils.isEmpty(r2.vG()) == false) goto L8;
        return true;
    L8:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return false;
    L10:
        return pvs(r2.vG(), r3);
    }

    private static boolean pvs(String r6, String r7) {
        String[] r8 = r7.split("\\.");
        String[] r9 = r6.split("\\.");
        int r0 = Math.min(r8.length, r9.length);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L20;
        int r3 = r8[r2].length() - r9[r2].length();
        if (r3 != 0) goto L18;
        int r4 = r8[r2].compareTo(r9[r2]);
        if (r4 > 0) goto L8;
        if (r4 < 0) goto L10;
        if (r2 == (r0 - 1)) goto L14;
        r2 = r2 + 1;
        goto L3
    L14:
        if (r8.length <= r9.length) goto L16;
        return true;
    L16:
        return false;
    L10:
        return false;
    L8:
        return true;
    L18:
        if (r3 <= 0) goto L20;
        return true;
    L20:
        return false;
    }

    private boolean pvs(List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r8, List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r9) {
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L25;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r0 = r10.next();
        String r1 = r0.pvs();
        String r2 = com.bytedance.sdk.component.utils.NB.pvs(r1);
        File r3 = new File(pvs(), r2);
        File r4 = new File(r3 + ".tmp");
        if (r3.exists() == false) goto L11;
        r3.delete();     // Catch: Throwable -> L9
    L11:
        if (r4.exists() == true) goto L29;
    L15:
        com.bytedance.sdk.component.yiw.icD.pvs r5 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().sUS();
        r5.icD(r1);
        r5.pvs(pvs().getAbsolutePath(), r2);
        com.bytedance.sdk.component.yiw.icD r6 = r5.pvs();
        r9.add(r0);
        if (r6 == null) goto L23;
        if (r6.sUS() == false) goto L23;
        if (r6.NB() == null) goto L23;
        if (r6.NB().exists() == true) goto L4;
    L23:
        vG(r9);
        return false;
    L29:
        r4.delete();     // Catch: Throwable -> L14
        goto L15
    L25:
        return true;
    }

    private static boolean pvs(Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r5, Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r6) {
        if (r5.size() == r6.size()) goto L5;
        return true;
    L5:
        Iterator<String> r0 = r6.keySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L17;
        String r1 = r0.next();
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r4 = r5.get(r1);
        if (r4 == null) goto L10;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2 = r6.get(r1);
        if (r2 == null) goto L13;
        if (pvs(r4.vG(), r2.vG()) == false) goto L7;
        return true;
    L13:
        return false;
    L10:
        return true;
    L17:
        return false;
    }

    public static boolean vG(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r4, com.bytedance.sdk.component.adexpress.pvs.vG.pvs r5) {
        if (r4 != null) goto L28;
    L27:
        return true;
    L28:
    L24:
        th = move-exception;
        th.getMessage();
        return false;
    L6:
        if (TextUtils.isEmpty(r4.vG()) == true) goto L27;
        if (r5 != null) goto L11;
        return false;
    L11:
        if (pvs(r4.vG(), r5.vG()) == false) goto L13;
        return true;
    L13:
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r6 = r4.pvs();     // Catch: Throwable -> L24
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r7 = r5.pvs();     // Catch: Throwable -> L24
        if (r6.isEmpty() == false) goto L20;
        if (r7.isEmpty() == true) goto L18;
        return true;
    L18:
        return false;
    L20:
        if (r7.isEmpty() == false) goto L23;
        return false;
    L23:
        return pvs(r6, r7);
    }

    public List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> icD(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r7, com.bytedance.sdk.component.adexpress.pvs.vG.pvs r8) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        if (r8 != null) goto L5;
    L27:
        r1.addAll(r7.sUS());
    L29:
        if (pvs(r1, r2) == true) goto L32;
        return null;
    L32:
        return r0;
    L5:
        if (r8.sUS().isEmpty() == true) goto L27;
        if (r7.sUS().isEmpty() == false) goto L10;
        r0.addAll(r8.sUS());
        goto L29
    L10:
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r3 = r7.sUS().iterator();
    L12:
        if (r3.hasNext() == false) goto L21;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r4 = r3.next();
        if (r8.sUS().contains(r4) == true) goto L12;
        if (r4 == null) goto L12;
        if (r4.pvs() == null) goto L12;
        if (r4.icD() == null) goto L12;
        r1.add(r4);
        goto L12
    L21:
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r9 = r8.sUS().iterator();
    L23:
        if (r9.hasNext() == false) goto L29;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r5 = r9.next();
        if (r7.sUS().contains(r5) == true) goto L23;
        r0.add(r5);
        goto L23
    }

    public void icD(List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L29;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L30;
        File r1 = new File(pvs(), com.bytedance.sdk.component.utils.NB.pvs(r6.next().pvs()));
        File r0 = new File(r1 + ".tmp");
        if (r1.exists() == false) goto L15;
        r1.delete();     // Catch: Throwable -> L13
    L15:
        if (r0.exists() == false) goto L8;
        r0.delete();     // Catch: Throwable -> L18
        goto L8
    L30:
        return;
    }

    public abstract File pvs();

    public List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> pvs(com.bytedance.sdk.component.adexpress.pvs.vG.pvs r10, com.bytedance.sdk.component.adexpress.pvs.vG.pvs r11) {
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r12 = r10.pvs();
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        if (r12.size() != 0) goto L13;
        if (r11 == null) goto L57;
        if (r11.pvs().size() == 0) goto L57;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r13 = r11.pvs();
        Iterator<String> r14 = r13.keySet().iterator();
    L9:
        if (r14.hasNext() == false) goto L57;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r3 = r13.get(r14.next());
        if (r3 == null) goto L9;
        r0.addAll(r3.sUS());
    L57:
        if (pvs(r1, r2) == true) goto L60;
        return null;
    L60:
        return r0;
    L13:
        if (r11 == null) goto L49;
        if (r11.pvs().size() == 0) goto L49;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r15 = r11.pvs();
        Iterator<String> r4 = r12.keySet().iterator();
    L19:
        if (r4.hasNext() == false) goto L57;
        String r5 = r4.next();
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r6 = r12.get(r5);
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r7 = r15.get(r5);
        if (r7 != null) goto L24;
        if (r6 == null) goto L24;
        r1.addAll(r6.sUS());
    L24:
        if (r6 != null) goto L27;
        if (r7 == null) goto L27;
        r0.addAll(r7.sUS());
    L27:
        if (r6 == null) goto L19;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r8 = r6.sUS().iterator();
    L30:
        if (r8.hasNext() == false) goto L40;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r9 = r8.next();
        if (r9 == null) goto L30;
        if (r7.sUS().contains(r9) == true) goto L30;
        if (r9.icD() == null) goto L30;
        if (r9.pvs() == null) goto L30;
        r1.add(r9);
        goto L30
    L40:
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r16 = r7.sUS().iterator();
    L42:
        if (r16.hasNext() == false) goto L19;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r17 = r16.next();
        if (r17 == null) goto L42;
        if (r6.sUS().contains(r17) == true) goto L42;
        r0.add(r17);
    L49:
        if (r12.size() == 0) goto L57;
        Iterator<String> r18 = r12.keySet().iterator();
    L52:
        if (r18.hasNext() == false) goto L57;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r19 = r12.get(r18.next());
        if (r19 == null) goto L52;
        r1.addAll(r19.sUS());
        goto L52
    }

    public void pvs(int r2) {
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().Jd() == null) goto L6;
        com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().Jd().pvs(r2);
        return;
    }

    protected boolean pvs(com.bytedance.sdk.component.adexpress.pvs.vG.pvs.icD r5) {
        if (r5 != null) goto L5;
    L21:
        return false;
    L5:
        if (pvs() == null) goto L21;
        List<Pair<String, String>> r6 = r5.icD();
        if (r6 != null) goto L10;
        return true;
    L10:
        if (r6.size() <= 0) goto L26;
        Iterator<Pair<String, String>> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L27;
        Pair<String, String> r1 = r7.next();
        File r2 = new File(pvs(), (String) r1.first);
        if (r2.exists() == false) goto L18;
        if (r2.isFile() == true) goto L13;
    L18:
        return false;
    L27:
        return true;
    L26:
        return true;
    }

    public boolean pvs(String r5) {
        String r0 = com.bytedance.sdk.component.utils.NB.pvs(r5);
        File r1 = new File(pvs().getAbsoluteFile(), r0 + ".zip");
        com.bytedance.sdk.component.yiw.icD.pvs r2 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().sUS();
        r2.icD(r5);
        r2.pvs(r1.getParent(), r1.getName());
        com.bytedance.sdk.component.yiw.icD r6 = r2.pvs();
        if (r6.sUS() == true) goto L5;
    L15:
        return false;
    L5:
        if (r6.NB() == null) goto L15;
        if (r6.NB().exists() == false) goto L15;
        File r7 = r6.NB();
        CvL.pvs(r7.getAbsolutePath(), r1.getParent());     // Catch: Exception -> L16
        if (r7.exists() == false) goto L19;
        r7.delete();     // Catch: Exception -> L16
        return true;
    L19:
        return true;
    }

    protected boolean pvs(List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r6) {
        if (r6 != null) goto L5;
    L26:
        return false;
    L5:
        if (r6.size() <= 0) goto L26;
        if (pvs() == null) goto L26;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L24;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r1 = r7.next();
        String r2 = com.bytedance.sdk.component.utils.NB.pvs(r1.pvs());
        if (TextUtils.isEmpty(r2) == true) goto L14;
        File r3 = new File(pvs(), r2);
        String r4 = com.bytedance.sdk.component.utils.NB.pvs(r3);
        if (r3.exists() == false) goto L23;
        if (r3.isFile() == false) goto L23;
        if (r1.icD() == null) goto L23;
        if (r1.icD().equals(r4) == true) goto L11;
    L23:
        return false;
    L14:
        return false;
    L24:
        return true;
    }

    protected boolean pvs(Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r4) {
        if (r4 != null) goto L5;
    L17:
        return false;
    L5:
        if (r4.size() == 0) goto L17;
        Iterator<String> r1 = r4.keySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r2 = r4.get(r1.next());
        if (r2 == null) goto L9;
        if (pvs(r2.sUS()) == true) goto L9;
        return false;
    L15:
        return true;
    }

    public void vG(List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == true) goto L29;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L30;
        File r1 = new File(pvs(), com.bytedance.sdk.component.utils.NB.pvs(r6.next().pvs()));
        File r0 = new File(r1 + ".tmp");
        if (r1.exists() == false) goto L15;
        r1.delete();     // Catch: Throwable -> L13
    L15:
        if (r0.exists() == false) goto L8;
        r0.delete();     // Catch: Throwable -> L18
        goto L8
    L30:
        return;
    }
}
