package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
final class zzll {
    static String zza(zzlj r2, String r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("# ");
        r0.append(r3);
        zzd(r2, r0, 0);
        return r0.toString();
    }

    static final void zzb(StringBuilder r6, int r7, String r8, Object r9) {
        if ((r9 instanceof List) == false) goto L10;
        Iterator r10 = ((List) r9).iterator();
    L6:
        if (r10.hasNext() == false) goto L8;
        zzb(r6, r7, r8, r10.next());
        goto L6
    L8:
        return;
    L10:
        if ((r9 instanceof Map) == false) goto L16;
        Iterator r11 = ((Map) r9).entrySet().iterator();
    L13:
        if (r11.hasNext() == false) goto L15;
        zzb(r6, r7, r8, (Map.Entry) r11.next());
        goto L13
    L15:
        return;
    L16:
        r6.append('\n');
        int r0 = 0;
        int r1 = 0;
    L18:
        if (r1 >= r7) goto L20;
        r6.append(' ');
        r1 = r1 + 1;
        goto L18
    L20:
        r6.append(r8);
        if ((r9 instanceof String) == false) goto L25;
        r6.append(": \"");
        r6.append(zzmj.zza(zzjb.zzm((String) r9)));
        r6.append('\"');
        return;
    L25:
        if ((r9 instanceof zzjb) == false) goto L29;
        r6.append(": \"");
        r6.append(zzmj.zza((zzjb) r9));
        r6.append('\"');
        return;
    L29:
        if ((r9 instanceof zzkc) == false) goto L36;
        r6.append(" {");
        zzd((zzkc) r9, r6, r7 + 2);
        r6.append("\n");
    L31:
        if (r0 >= r7) goto L33;
        r6.append(' ');
        r0 = r0 + 1;
        goto L31
    L33:
        r6.append("}");
        return;
    L36:
        if ((r9 instanceof Map.Entry) == false) goto L42;
        r6.append(" {");
        Map.Entry r12 = (Map.Entry) r9;
        int r13 = r7 + 2;
        zzb(r6, r13, "key", r12.getKey());
        zzb(r6, r13, "value", r12.getValue());
        r6.append("\n");
    L38:
        if (r0 >= r7) goto L40;
        r6.append(' ');
        r0 = r0 + 1;
        goto L38
    L40:
        r6.append("}");
        return;
    L42:
        r6.append(": ");
        r6.append(r9);
    }

    private static final String zzc(String r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L10;
        char r2 = r4.charAt(r1);
        if (Character.isUpperCase(r2) == false) goto L8;
        r0.append("_");
    L8:
        r0.append(Character.toLowerCase(r2));
        r1 = r1 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    private static void zzd(zzlj r12, StringBuilder r13, int r14) {
        HashMap r0 = new HashMap();
        HashMap r1 = new HashMap();
        TreeSet r2 = new TreeSet();
        Method[] r3 = r12.getClass().getDeclaredMethods();
        int r4 = r3.length;
        int r6 = 0;
    L4:
        if (r6 >= r4) goto L11;
        Method r8 = r3[r6];
        r1.put(r8.getName(), r8);
        if (r8.getParameterTypes().length != 0) goto L10;
        r0.put(r8.getName(), r8);
        if (r8.getName().startsWith("get") == false) goto L10;
        r2.add(r8.getName());
    L10:
        r6 = r6 + 1;
        goto L4
    L11:
        Iterator r5 = r2.iterator();
    L13:
        if (r5.hasNext() == false) goto L95;
        String r7 = (String) r5.next();
        if (r7.startsWith("get") == false) goto L17;
        String r9 = r7.substring(3);
    L19:
        if (r9.endsWith("List") == false) goto L30;
        if (r9.endsWith("OrBuilderList") == true) goto L30;
        if (r9.equals("List") == true) goto L30;
        String r10 = String.valueOf(r9.substring(0, 1).toLowerCase()).concat(String.valueOf(r9.substring(1, r9.length() - 4)));
        Method r11 = (Method) r0.get(r7);
        if (r11 == null) goto L30;
        if (r11.getReturnType().equals(List.class) == false) goto L30;
        zzb(r13, r14, zzc(r10), zzkc.zzbK(r11, r12, new Object[0]));
    L30:
        if (r9.endsWith("Map") == false) goto L43;
        if (r9.equals("Map") == true) goto L43;
        String r15 = String.valueOf(r9.substring(0, 1).toLowerCase()).concat(String.valueOf(r9.substring(1, r9.length() - 3)));
        Method r16 = (Method) r0.get(r7);
        if (r16 == null) goto L43;
        if (r16.getReturnType().equals(Map.class) == false) goto L43;
        if (r16.isAnnotationPresent(Deprecated.class) == true) goto L43;
        if (Modifier.isPublic(r16.getModifiers()) == false) goto L43;
        zzb(r13, r14, zzc(r15), zzkc.zzbK(r16, r12, new Object[0]));
    L43:
        if (((Method) r1.get("set".concat(r9))) == null) goto L13;
        if (r9.endsWith("Bytes") == false) goto L48;
        if (r0.containsKey("get".concat(String.valueOf(r9.substring(0, r9.length() - 5)))) == true) goto L13;
    L48:
        String r17 = String.valueOf(r9.substring(0, 1).toLowerCase()).concat(String.valueOf(r9.substring(1)));
        Method r18 = (Method) r0.get("get".concat(r9));
        Method r19 = (Method) r0.get("has".concat(r9));
        if (r18 == null) goto L13;
        Object r20 = zzkc.zzbK(r18, r12, new Object[0]);
        if (r19 == null) goto L53;
        if (((Boolean) zzkc.zzbK(r19, r12, new Object[0])).booleanValue() == false) goto L13;
    L93:
        zzb(r13, r14, zzc(r17), r20);
        goto L13
    L53:
        if ((r20 instanceof Boolean) == true) goto L55;
        if ((r20 instanceof Integer) == true) goto L60;
        if ((r20 instanceof Float) == true) goto L65;
        if ((r20 instanceof Double) == true) goto L70;
        if ((r20 instanceof String) == true) goto L74;
        if ((r20 instanceof zzjb) == true) goto L78;
        if ((r20 instanceof zzlj) == true) goto L84;
        if ((r20 instanceof Enum) == false) goto L93;
        if (((Enum) r20).ordinal() == 0) goto L13;
    L84:
        if (r20 == ((zzlj) r20).zzbR()) goto L13;
    L78:
        Object r21 = zzjb.zzb;
    L79:
        if (r20.equals(r21) == true) goto L13;
    L74:
        r21 = "";
        goto L79
    L70:
        if (Double.doubleToRawLongBits(((Double) r20).doubleValue()) == 0) goto L13;
    L65:
        if (Float.floatToRawIntBits(((Float) r20).floatValue()) == 0) goto L13;
    L60:
        if (((Integer) r20).intValue() == 0) goto L13;
    L55:
        if (((Boolean) r20).booleanValue() == false) goto L13;
    L17:
        r9 = r7;
        goto L19
    L95:
        if ((r12 instanceof zzjz) == true) goto L100;
        zzmm r110 = ((zzkc) r12).zzc;
        if (r110 == null) goto L163;
        r110.zzg(r13, r14);
        return;
    L163:
        return;
    L100:
        zzjz r111 = (zzjz) r12;
        throw null;
    }
}
