package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdg {
    private static final char[] zza = null;

    static {
        char[] r0 = new char[80];
        zza = r0;
        Arrays.fill(r0, ' ');
    }

    static String zza(zzhde r2, String r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("# ");
        r0.append(r3);
        zzd(r2, r0, 0);
        return r0.toString();
    }

    static void zzb(StringBuilder r4, int r5, String r6, Object r7) {
        if ((r7 instanceof List) == false) goto L9;
        Iterator r8 = ((List) r7).iterator();
    L6:
        if (r8.hasNext() == false) goto L14;
        zzb(r4, r5, r6, r8.next());
        goto L6
    L14:
        return;
    L9:
        if ((r7 instanceof Map) == false) goto L15;
        Iterator r9 = ((Map) r7).entrySet().iterator();
    L12:
        if (r9.hasNext() == false) goto L48;
        zzb(r4, r5, r6, (Map.Entry) r9.next());
        goto L12
    L48:
        return;
    L15:
        r4.append('\n');
        zzc(r5, r4);
        if (r6.isEmpty() == true) goto L25;
        StringBuilder r0 = new StringBuilder();
        r0.append(Character.toLowerCase(r6.charAt(0)));
        int r1 = 1;
    L19:
        if (r1 >= r6.length()) goto L24;
        char r2 = r6.charAt(r1);
        if (Character.isUpperCase(r2) == false) goto L23;
        r0.append("_");
    L23:
        r0.append(Character.toLowerCase(r2));
        r1 = r1 + 1;
        goto L19
    L24:
        r6 = r0.toString();
    L25:
        r4.append(r6);
        if ((r7 instanceof String) == false) goto L30;
        r4.append(": \"");
        r4.append(zzheo.zza(zzhac.zzw((String) r7)));
        r4.append('\"');
        return;
    L30:
        if ((r7 instanceof zzhac) == false) goto L34;
        r4.append(": \"");
        r4.append(zzheo.zza((zzhac) r7));
        r4.append('\"');
        return;
    L34:
        if ((r7 instanceof zzhbo) == false) goto L38;
        r4.append(" {");
        zzhbo r10 = (zzhbo) r7;
        zzd(r10, r4, r5 + 2);
        r4.append("\n");
        zzc(r5, r4);
        r4.append("}");
        return;
    L38:
        if ((r7 instanceof Map.Entry) == false) goto L41;
        int r11 = r5 + 2;
        r4.append(" {");
        Map.Entry r12 = (Map.Entry) r7;
        zzb(r4, r11, "key", r12.getKey());
        zzb(r4, r11, "value", r12.getValue());
        r4.append("\n");
        zzc(r5, r4);
        r4.append("}");
        return;
    L41:
        r4.append(": ");
        r4.append(r7);
    }

    private static void zzc(int r3, StringBuilder r4) {
    L2:
        if (r3 <= 0) goto L8;
        int r0 = 80;
        if (r3 > 80) goto L7;
        r0 = r3;
    L7:
        r4.append(zza, 0, r0);
        r3 = r3 - r0;
        goto L2
    }

    private static void zzd(zzhde r18, StringBuilder r19, int r20) {
        HashSet r3 = new HashSet();
        HashMap r4 = new HashMap();
        TreeMap r5 = new TreeMap();
        Method[] r6 = r18.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L24;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L23;
        if (r14.getName().length() < 3) goto L23;
        if (r14.getName().startsWith("set") == false) goto L14;
        r3.add(r14.getName());
        goto L23
    L14:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L23;
        if (r14.getParameterTypes().length != 0) goto L23;
        if (r14.getName().startsWith("has") == false) goto L21;
        r4.put(r14.getName(), r14);
        goto L23
    L21:
        if (r14.getName().startsWith("get") == false) goto L23;
        r5.put(r14.getName(), r14);
    L23:
        r9 = r9 + 1;
        goto L3
    L24:
        Iterator r8 = r5.entrySet().iterator();
    L26:
        if (r8.hasNext() == false) goto L106;
        Map.Entry r10 = (Map.Entry) r8.next();
        String r11 = ((String) r10.getKey()).substring(r13);
        if (r11.endsWith("List") == false) goto L40;
        if (r11.endsWith("OrBuilderList") == true) goto L40;
        if (r11.equals("List") == true) goto L40;
        Method r15 = (Method) r10.getValue();
        if (r15 == null) goto L40;
        if (r15.getReturnType().equals(List.class) == false) goto L40;
        String r12 = r11.substring(0, r11.length() - 4);
        Object r16 = zzhbo.zzbQ(r15, r18, new Object[0]);
    L38:
        zzb(r19, r20, r12, r16);
    L104:
        r13 = 3;
    L40:
        if (r11.endsWith("Map") == false) goto L53;
        if (r11.equals("Map") == true) goto L53;
        Method r17 = (Method) r10.getValue();
        if (r17 == null) goto L53;
        if (r17.getReturnType().equals(Map.class) == false) goto L53;
        if (r17.isAnnotationPresent(Deprecated.class) == true) goto L53;
        if (Modifier.isPublic(r17.getModifiers()) == false) goto L53;
        r12 = r11.substring(0, r11.length() - 3);
        r16 = zzhbo.zzbQ(r17, r18, new Object[0]);
    L53:
        if (r3.contains("set".concat(r11)) == false) goto L104;
        if (r11.endsWith("Bytes") == true) goto L57;
    L58:
        Method r21 = (Method) r10.getValue();
        Method r110 = (Method) r4.get("has".concat(r11));
        if (r21 == null) goto L104;
        Object r22 = zzhbo.zzbQ(r21, r18, new Object[0]);
        if (r110 != null) goto L102;
        if ((r22 instanceof Boolean) == false) goto L68;
        if (((Boolean) r22).booleanValue() == false) goto L104;
    L103:
        zzb(r19, r20, r11, r22);
        goto L104
    L68:
        if ((r22 instanceof Integer) == false) goto L73;
        if (((Integer) r22).intValue() == 0) goto L104;
    L73:
        if ((r22 instanceof Float) == false) goto L78;
        if (Float.floatToRawIntBits(((Float) r22).floatValue()) == 0) goto L104;
    L78:
        if ((r22 instanceof Double) == false) goto L83;
        if (Double.doubleToRawLongBits(((Double) r22).doubleValue()) == 0) goto L104;
    L83:
        if ((r22 instanceof String) == false) goto L87;
        Object r111 = "";
    L89:
        if (r22.equals(r111) == true) goto L104;
    L87:
        if ((r22 instanceof zzhac) == false) goto L92;
        r111 = zzhac.zzb;
        goto L89
    L92:
        if ((r22 instanceof zzhde) == false) goto L97;
        if (r22 == ((zzhde) r22).zzbt()) goto L104;
    L97:
        if ((r22 instanceof Enum) == false) goto L103;
        if (((Enum) r22).ordinal() == 0) goto L104;
    L102:
        if (((Boolean) zzhbo.zzbQ(r110, r18, new Object[0])).booleanValue() == false) goto L104;
    L57:
        if (r5.containsKey("get".concat(String.valueOf(r11.substring(0, r11.length() - 5)))) == true) goto L104;
    L106:
        if ((r18 instanceof zzhbk) == false) goto L111;
        Iterator r23 = ((zzhbk) r18).zza.zzg();
    L109:
        if (r23.hasNext() == false) goto L111;
        Map.Entry r24 = (Map.Entry) r23.next();
        zzb(r19, r20, "[" + ((zzhbl) r24.getKey()).zzb + "]", r24.getValue());
    L111:
        zzher r0 = ((zzhbo) r18).zzt;
        if (r0 == null) goto L139;
        r0.zzi(r19, r20);
        return;
    }
}
