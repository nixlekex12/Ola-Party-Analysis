package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.format.DateFormat;
import com.live.party.R;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.t;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    private final Context a;
    private boolean b;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            Long r5 = kotlin.text.h.p((String) r3);
            Long r0 = 0L;
            if (r5 != null) goto L6;
            r5 = r0;
        L6:
            Long r6 = kotlin.text.h.p((String) r4);
            if (r6 == null) goto L10;
            r0 = r6;
        L10:
            return kotlin.comparisons.a.d(r5, r0);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((String) r1, (String) r2);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            Long r5 = kotlin.text.h.p((String) r4);
            Long r0 = 0L;
            if (r5 != null) goto L6;
            r5 = r0;
        L6:
            Long r6 = kotlin.text.h.p((String) r3);
            if (r6 == null) goto L10;
            r0 = r6;
        L10:
            return kotlin.comparisons.a.d(r5, r0);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        public d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((String) r2, (String) r1);
        }
    }

    public h(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    public static /* synthetic */ int a(int r0, Medium r1, Medium r2) {
        return r(r0, r1, r2);
    }

    private final void b(ArrayList<String> r5, String r6) {
        r5.add(r6);
        File[] r7 = new File(r6).listFiles();
        if (r7 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r7.length;
    L6:
        if (r0 >= r1) goto L11;
        File r2 = r7[r0];
        if (r2.isDirectory() == false) goto L10;
        String r3 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r3, "file.absolutePath");
        b(r5, r3);
    L10:
        r0 = r0 + 1;
        goto L6
    }

    private final String c(String r4, boolean r5) {
        if (c0.a(r4) == false) goto L9;
        Calendar r0 = Calendar.getInstance(Locale.ENGLISH);
        r0.setTimeInMillis(Long.parseLong(r4));
        if (r5 == false) goto L7;
        String r6 = "dd MMM yyyy";
    L11:
        return DateFormat.format(r6, r0).toString();
    L7:
        r6 = "MMM yyyy";
        goto L11
    L9:
        return "";
    }

    private final String d(String r2) {
        int r3 = Integer.parseInt(r2);
        if (r3 != 1) goto L5;
        int r4 = R.string.images;
    L15:
        String r5 = this.a.getString(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "context.getString(stringId)");
        return r5;
    L5:
        if (r3 != 2) goto L7;
        r4 = R.string.videos;
        goto L15
    L7:
        if (r3 != 4) goto L9;
        r4 = R.string.gifs;
        goto L15
    L9:
        if (r3 == 8) goto L11;
        r4 = R.string.svgs;
        goto L15
    L11:
        r4 = R.string.raw_images;
        goto L15
    }

    public static /* synthetic */ ArrayList f(h r10, String r11, boolean r12, boolean r13, boolean r14, boolean r15, ArrayList r16, boolean r17, boolean r18, int r19, Object r20) {
        if ((r19 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r9 = true;
    L7:
        return r10.e(r11, r12, r13, r14, r15, r16, r17, r9);
    L5:
        r9 = r18;
        goto L7
    }

    private final String g(String r1, String r2, String r3) {
        if (Intrinsics.c(r1, r2) == false) goto L7;
        r1 = this.a.getString(R.string.today);
        String r4 = "context.getString(R.string.today)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, r4);
    L9:
        return r1;
    L7:
        if (Intrinsics.c(r1, r3) == false) goto L9;
        r1 = this.a.getString(R.string.yesterday);
        r4 = "context.getString(R.string.yesterday)";
        goto L5
    }

    private final HashMap<String, Long> h(String r9) {
        Uri r3 = MediaStore.Files.getContentUri("external");
        String[] r6 = {r9 + "/%", r9 + "/%/%"};
        HashMap<String, Long> r10 = new HashMap();
        Cursor r2 = this.a.getContentResolver().query(r3, new String[]{"_display_name", "datetaken"}, "_data LIKE ? AND _data NOT LIKE ?", r6, null);
        if (r2 != null) goto L19;
    L17:
        return r10;
    L19:
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L6:
        if (r2.moveToFirst() == true) goto L23;
    L10:
        Unit r0 = Unit.a;     // Catch: Throwable -> L12
        kotlin.io.b.a(r2, null);
    L23:
        String r4 = t.c(r2, "_display_name");     // Catch: Exception -> L18 Throwable -> L12
        Long r5 = Long.valueOf(t.b(r2, "datetaken"));     // Catch: Exception -> L18 Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "path");     // Catch: Exception -> L18 Throwable -> L12
        r10.put(r4, r5);     // Catch: Exception -> L18 Throwable -> L12
    L9:
        if (r2.moveToNext() == true) goto L23;
        goto L10
    }

    private final String j(String r4, int r5, String r6, String r7) {
        boolean r1 = false;
        if ((r5 & 2) == 0) goto L5;
    L22:
        r4 = g(c(r4, true), r6, r7);
    L24:
        if (r4.length() != 0) goto L26;
        r1 = true;
    L26:
        if (r1 == false) goto L29;
        String r8 = this.a.getString(R.string.unknown);
        Intrinsics.checkNotNullExpressionValue(r8, "context.getString(R.string.unknown)");
        return r8;
    L29:
        return r4;
    L5:
        if ((r5 & 4) != 0) goto L22;
        if ((r5 & 64) == 0) goto L10;
    L21:
        r4 = c(r4, false);
        goto L24
    L10:
        if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L21;
        if ((r5 & 8) == 0) goto L16;
        r4 = d(r4);
        goto L24
    L16:
        if ((r5 & 16) == 0) goto L19;
        r4 = r4.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase()");
        goto L24
    L19:
        if ((r5 & 32) == 0) goto L24;
        r4 = Context_storageKt.p(this.a, r4);
        goto L24
    }

    private final LinkedHashSet<String> k() {
        Uri r2 = MediaStore.Files.getContentUri("external");
        String[] r3 = {"_data"};
        LinkedHashSet<String> r7 = new LinkedHashSet();
        Cursor r8 = null;
        Cursor r1 = this.a.getContentResolver().query(r2, r3, null, null, "_id DESC LIMIT 50");     // Catch: Throwable -> L21 Exception -> L23
        boolean r4 = true;
        if (r1 != null) goto L34;
    L11:
        r4 = false;
    L12:
        if (r4 == false) goto L19;
    L13:
        String r5 = t.c(r1, "_data");     // Catch: Exception -> L9 Throwable -> L29
        if (r5 == null) goto L18;
        r7.add(c0.s(r5));     // Catch: Exception -> L9 Throwable -> L29
    L18:
        if (r1.moveToNext() == true) goto L13;
    L9:
        e = e;
    L25:
        ContextKt.e0(this.a, e, 0, 2, null);     // Catch: Throwable -> L29
        if (r1 != null) goto L20;
    L28:
        return r7;
    L20:
        r1.close();
    L29:
        th = th;
        r8 = r1;
    L31:
        if (r8 == null) goto L33;
        r8.close();
    L33:
        throw th;
    L19:
        if (r1 == null) goto L28;
    L34:
        if (r1.moveToFirst() != true) goto L11;
    L23:
        e = e;
        r1 = null;
    L21:
        th = th;
        goto L31
    }

    private final ArrayList<Medium> l(String r34, boolean r35, boolean r36, int r37, boolean r38, boolean r39, ArrayList<String> r40, boolean r41) {
        h r0 = this;
        ArrayList<Medium> r2 = new ArrayList();
        boolean r4 = Intrinsics.c(r34, "recycle_bin");
        if (r4 == false) goto L5;
        Context r5 = r0.a;
        ArrayList<Medium> r6 = ContextKt.Q(r5, ContextKt.u(r5).D());
    L6:
        com.yy.hiyo.camera.album.helpers.d r7 = ContextKt.m(r0.a);
        if (r39 == false) goto L9;
    L12:
        boolean r9 = true;
    L14:
        if (r7.Z() != 2) goto L16;
        boolean r10 = true;
    L17:
        boolean r8 = r7.l0();
        if (r38 == true) goto L20;
    L23:
        HashMap<String, Long> r13 = new HashMap();
    L25:
        if (Intrinsics.c(r34, "favorites") == false) goto L45;
        ArrayList r1 = new ArrayList();
        Iterator<T> r3 = r40.iterator();
    L28:
        if (r3.hasNext() == false) goto L39;
        Object r12 = r3.next();
        String r11 = (String) r12;
        if (r8 == false) goto L32;
    L35:
        boolean r14 = true;
    L36:
        if (r14 == false) goto L28;
        r1.add(r12);
        goto L28
    L32:
        if (kotlin.text.h.U(r11, "/.", false, 2, null) == false) goto L35;
        r14 = false;
        goto L36
    L39:
        ArrayList r15 = new ArrayList(r.w(r1, 10));
        Iterator r16 = r1.iterator();
    L41:
        if (r16.hasNext() == false) goto L43;
        r15.add(new File((String) r16.next()));
        goto L41
    L43:
        Object[] r17 = r15.toArray(new File[0]);
    L51:
        File[] r18 = (File[]) r17;
    L55:
        int r19 = r18.length;
        int r20 = 0;
    L56:
        if (r20 >= r19) goto L166;
        File r110 = r18[r20];
        if (r0.b == true) goto L166;
        String r111 = r110.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r111, "path");
        boolean r21 = c0.y(r111);
        if (r21 == false) goto L63;
        boolean r112 = false;
    L64:
        if (r21 == true) goto L68;
        if (r112 == true) goto L68;
        boolean r113 = c0.x(r111);
    L69:
        if (r21 == true) goto L74;
        if (r112 == true) goto L74;
        if (r113 == true) goto L74;
        boolean r114 = c0.C(r111);
    L75:
        if (r21 == true) goto L81;
        if (r112 == true) goto L81;
        if (r113 == true) goto L81;
        if (r114 == true) goto L81;
        boolean r115 = c0.D(r111);
    L82:
        if (r21 == true) goto L88;
        if (r112 == true) goto L88;
        if (r113 == true) goto L88;
        if (r114 == true) goto L88;
        if (r115 == true) goto L88;
    L92:
        File[] r310 = r18;
        int r32 = r19;
    L165:
        r20 = r20 + 1;
        r0 = this;
        r18 = r310;
        r19 = r32;
    L88:
        if (r112 == false) goto L93;
        if (r35 == true) goto L92;
        if ((r37 & 2) == 0) goto L92;
    L93:
        if (r21 == false) goto L98;
        if (r36 == true) goto L92;
        if ((r37 & 1) == 0) goto L92;
    L98:
        if (r113 == true) goto L100;
    L102:
        if (r114 == true) goto L104;
    L106:
        if (r115 == true) goto L108;
    L110:
        String r22 = r110.getName();
        if (r8 == true) goto L115;
        Intrinsics.checkNotNullExpressionValue(r22, "filename");
        r310 = r18;
        r32 = r19;
        if (kotlin.text.h.O0(r22, '.', false, 2, null) == true) goto L165;
    L116:
        if (r9 == true) goto L120;
        if (r10 == true) goto L120;
        long r23 = 1;
    L121:
        long r25 = r23;
        if (r9 == true) goto L125;
        if (r10 == true) goto L125;
    L127:
        if (r10 == true) goto L129;
    L133:
        if (r4 == false) goto L144;
        Iterator<T> r24 = r6.iterator();
    L136:
        if (r24.hasNext() == false) goto L140;
        Object r26 = r24.next();
        if (Intrinsics.c(((Medium) r26).getPath(), r111) == false) goto L136;
    L141:
        Medium r27 = (Medium) r26;
        if (r27 == null) goto L165;
        r2.add(r27);
        goto L165
    L140:
        r26 = null;
        goto L141
    L144:
        long r28 = r110.lastModified();
        if (r41 == false) goto L148;
        if (r112 == false) goto L148;
        int r29 = c0.t(r111);
    L149:
        if (r38 == false) goto L154;
        Long r30 = r13.remove(r22);
        if (r30 == null) goto L154;
        long r210 = r30.longValue();
    L155:
        if (r112 == false) goto L157;
        int r211 = 2;
    L164:
        boolean r212 = r40.contains(r111);
        Intrinsics.checkNotNullExpressionValue(r22, "filename");
        String r116 = r110.getParent();
        Intrinsics.checkNotNullExpressionValue(r116, "file.parent");
        r2.add(new Medium(null, r22, r111, r116, r28, r210, r25, r211, r29, r212, 0));
        goto L165
    L157:
        if (r113 == false) goto L159;
        r211 = 4;
        goto L164
    L159:
        if (r114 == false) goto L161;
        r211 = 8;
        goto L164
    L161:
        if (r115 == false) goto L163;
        r211 = 16;
        goto L164
    L163:
        r211 = 1;
    L154:
        r210 = r28;
    L148:
        r29 = 0;
        goto L149
    L129:
        if (r110.exists() == false) goto L165;
        if (r110.isFile() == true) goto L133;
    L125:
        if (r25 > 0) goto L127;
    L120:
        r23 = r110.length();
        goto L121
    L115:
        r310 = r18;
        r32 = r19;
        goto L116
    L108:
        if ((r37 & 16) != 0) goto L110;
    L104:
        if ((r37 & 8) != 0) goto L106;
    L100:
        if ((r37 & 4) != 0) goto L102;
    L81:
        r115 = false;
    L74:
        r114 = false;
    L68:
        r113 = false;
        goto L69
    L63:
        r112 = c0.G(r111);
    L166:
        return r2;
    L45:
        if (Intrinsics.c(r34, "recycle_bin") == false) goto L52;
        ArrayList r31 = new ArrayList(r.w(r6, 10));
        Iterator<T> r33 = r6.iterator();
    L48:
        if (r33.hasNext() == false) goto L50;
        r31.add(new File(((Medium) r33.next()).getPath()));
        goto L48
    L50:
        r17 = r31.toArray(new File[0]);
        goto L51
    L52:
        r18 = new File(r34).listFiles();
        if (r18 != null) goto L55;
        return r2;
    L20:
        if (Intrinsics.c(r34, "favorites") == true) goto L23;
        if (r4 == true) goto L23;
        r13 = h(r34);
        goto L25
    L16:
        r10 = false;
        goto L17
    L9:
        if (r7.Z() == 1) goto L12;
        r9 = false;
        goto L14
    L5:
        r6 = new ArrayList();
        goto L6
    }

    private final ArrayList<String> m(int r9) {
        ArrayList<String> r0 = new ArrayList();
        int r3 = 0;
        if ((r9 & 1) == 0) goto L8;
        String[] r1 = com.yy.hiyo.camera.base.ablum.helpers.b.f();
        int r4 = r1.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L8;
        r0.add('%' + r1[r5]);
        r5 = r5 + 1;
    L8:
        if ((r9 & 2) == 0) goto L13;
        String[] r2 = com.yy.hiyo.camera.base.ablum.helpers.b.h();
        int r6 = r2.length;
        int r7 = 0;
    L10:
        if (r7 >= r6) goto L13;
        r0.add('%' + r2[r7]);
        r7 = r7 + 1;
    L13:
        if ((r9 & 4) == 0) goto L16;
        r0.add("%.gif");
    L16:
        if ((r9 & 8) == 0) goto L21;
        String[] r8 = com.yy.hiyo.camera.base.ablum.helpers.b.g();
        int r10 = r8.length;
    L18:
        if (r3 >= r10) goto L21;
        r0.add('%' + r8[r3]);
        r3 = r3 + 1;
    L21:
        if ((r9 & 16) == 0) goto L23;
        r0.add("%.svg");
    L23:
        return r0;
    }

    private final String n(int r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("(");
        int r2 = 0;
        if ((r8 & 1) == 0) goto L8;
        String[] r1 = com.yy.hiyo.camera.base.ablum.helpers.b.f();
        int r4 = r1.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L8;
        String r6 = r1[r5];
        r0.append("_data LIKE ? OR ");
        r5 = r5 + 1;
    L8:
        if ((r8 & 2) == 0) goto L13;
        String[] r3 = com.yy.hiyo.camera.base.ablum.helpers.b.h();
        int r7 = r3.length;
        int r9 = 0;
    L10:
        if (r9 >= r7) goto L13;
        String r10 = r3[r9];
        r0.append("_data LIKE ? OR ");
        r9 = r9 + 1;
    L13:
        if ((r8 & 4) == 0) goto L16;
        r0.append("_data LIKE ? OR ");
    L16:
        if ((r8 & 8) == 0) goto L21;
        String[] r11 = com.yy.hiyo.camera.base.ablum.helpers.b.g();
        int r12 = r11.length;
    L18:
        if (r2 >= r12) goto L21;
        String r13 = r11[r2];
        r0.append("_data LIKE ? OR ");
        r2 = r2 + 1;
    L21:
        if ((r8 & 16) == 0) goto L23;
        r0.append("_data LIKE ? OR ");
    L23:
        String r14 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r14, "query.toString()");
        return kotlin.text.h.A0(kotlin.text.h.f1(r14).toString(), "OR") + ") AND ";
    }

    private final LinkedHashSet<String> p(Cursor r9) {
        ArrayList r0 = r.g(new String[]{"/storage/emulated/legacy"});
        com.yy.hiyo.camera.album.helpers.d r1 = ContextKt.m(this.a);
        Set<String> r2 = r1.g0();
        Set<String> r3 = r1.W();
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        Object r6 = r5.next();
        String r7 = (String) r6;
        if (Intrinsics.c(r7, "favorites") == false) goto L8;
    L13:
        boolean r8 = true;
    L14:
        if (r8 == false) goto L4;
        r4.add(r6);
        goto L4
    L8:
        if (Intrinsics.c(r7, "recycle_bin") == true) goto L13;
        if (new File(r7).exists() == true) goto L13;
        r8 = false;
        goto L14
    L16:
        List r10 = r.X0(r4);
        Intrinsics.f(r10, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        ArrayList<String> r11 = (ArrayList) r10;
    L48:
        th = move-exception;
        throw th;     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        kotlin.io.b.a(r9, th);
        throw th;
    L18:
        if (r9.moveToFirst() == false) goto L29;
    L19:
        String r12 = new File(t.c(r9, "_data")).getParent();     // Catch: Throwable -> L48
        if (r12 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue(r12, "File(path).parent ?: continue");     // Catch: Throwable -> L48
        if (r2.contains(r12) == true) goto L28;
        if (r0.contains(r12) == true) goto L28;
        r11.add(r12);     // Catch: Throwable -> L48
    L28:
        if (r9.moveToNext() == true) goto L19;
    L29:
        Unit r13 = Unit.a;     // Catch: Throwable -> L48
        kotlin.io.b.a(r9, null);
        Iterator<T> r14 = r2.iterator();
    L32:
        if (r14.hasNext() == false) goto L34;
        b(r11, (String) r14.next());
        goto L32
    L34:
        boolean r15 = r1.l0();
        Set<String> r16 = r1.X();
        ArrayList r17 = new ArrayList();
        Iterator<T> r18 = r11.iterator();
    L36:
        if (r18.hasNext() == false) goto L40;
        Object r19 = r18.next();
        if (c0.I((String) r19, r16, r2, r15) == false) goto L36;
        r17.add(r19);
        goto L36
    L40:
        HashSet r20 = new HashSet();
        ArrayList r21 = new ArrayList();
        Iterator r22 = r17.iterator();
    L42:
        if (r22.hasNext() == false) goto L46;
        Object r23 = r22.next();
        if (r20.add(c0.f((String) r23)) == false) goto L42;
        r21.add(r23);
        goto L42
    L46:
        Set r24 = r.Z0(r21);
        Intrinsics.f(r24, "null cannot be cast to non-null type java.util.LinkedHashSet<kotlin.String>{ kotlin.collections.TypeAliasesKt.LinkedHashSet<kotlin.String> }");
        return (LinkedHashSet) r24;
    }

    private static final int r(int r3, Medium r4, Medium r5) {
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.camera.base.ablum.models.Medium");
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.camera.base.ablum.models.Medium");
        if ((r3 & 1) == 0) goto L11;
        if ((r3 & 32768) == 0) goto L8;
        com.yy.hiyo.camera.album.helpers.b r0 = new com.yy.hiyo.camera.album.helpers.b();
        String r6 = r4.getName().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase()");
        String r7 = r5.getName();
    L7:
        String r8 = r7.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase()");
        int r9 = r0.a(r6, r8);
    L25:
        if ((r3 & Segment.SHARE_MINIMUM) != 0) goto L27;
        return r9;
    L27:
        return r9 * (-1);
    L8:
        String r10 = r4.getName().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase()");
        String r11 = r5.getName();
    L9:
        String r12 = r11.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase()");
        r9 = r10.compareTo(r12);
        goto L25
    L11:
        if ((r3 & 32) == 0) goto L17;
        if ((r3 & 32768) == 0) goto L15;
        r0 = new com.yy.hiyo.camera.album.helpers.b();
        r6 = r4.getPath().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase()");
        r7 = r5.getPath();
        goto L7
    L15:
        r10 = r4.getPath().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase()");
        r11 = r5.getPath();
        goto L9
    L17:
        if ((r3 & 4) == 0) goto L21;
        long r1 = r4.getSize();
        long r13 = r5.getSize();
    L19:
        r9 = Intrinsics.i(r1, r13);
        goto L25
    L21:
        if ((r3 & 2) == 0) goto L23;
        r1 = r4.getModified();
        r13 = r5.getModified();
        goto L19
    L23:
        r1 = r4.getTaken();
        r13 = r5.getTaken();
        goto L19
    }

    @NotNull
    public final ArrayList<Medium> e(@NotNull String r13, boolean r14, boolean r15, boolean r16, boolean r17, @NotNull ArrayList<String> r18, boolean r19, boolean r20) {
        Intrinsics.checkNotNullParameter(r13, "curPath");
        Intrinsics.checkNotNullParameter(r18, "favoritePaths");
        int r4 = ContextKt.m(this.a).b0();
        if (r4 == 0) goto L5;
        ArrayList<Medium> r11 = new ArrayList();
        r11.addAll(l(r13, r14, r15, r4, r16, r17, r18, r19));
        if (r20 == false) goto L9;
        q(r11, ContextKt.m(this.a).a0(r13));
    L9:
        return r11;
    L5:
        return new ArrayList();
    }

    @NotNull
    public final ArrayList<String> i() {
        LinkedHashSet<String> r2 = k();     // Catch: Exception -> L20
        ArrayList r3 = r.g(new String[]{Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/Camera", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString()});     // Catch: Exception -> L20
        ArrayList r4 = new ArrayList();     // Catch: Exception -> L20
        Iterator r5 = r3.iterator();     // Catch: Exception -> L20
    L5:
        if (r5.hasNext() == false) goto L9;
        Object r6 = r5.next();     // Catch: Exception -> L20
        if (new File((String) r6).exists() == false) goto L5;
        r4.add(r6);     // Catch: Exception -> L20
        goto L5
    L9:
        r2.addAll(r4);     // Catch: Exception -> L20
        int r7 = ContextKt.m(this.a).b0();     // Catch: Exception -> L20
        Cursor r8 = this.a.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_data"}, n(r7) + " bucket_id IS NOT NULL) GROUP BY (bucket_id", (String[]) m(r7).toArray(new String[0]), null);     // Catch: Exception -> L20
        if (r8 == null) goto L12;
        r2.addAll(p(r8));     // Catch: Exception -> L20
    L12:
        com.yy.hiyo.camera.album.helpers.d r9 = ContextKt.m(this.a);     // Catch: Exception -> L20
        boolean r10 = r9.l0();     // Catch: Exception -> L20
        Set<String> r11 = r9.X();     // Catch: Exception -> L20
        Set<String> r12 = r9.g0();     // Catch: Exception -> L20
        ArrayList r13 = new ArrayList();     // Catch: Exception -> L20
        Iterator<T> r14 = r2.iterator();     // Catch: Exception -> L20
    L14:
        if (r14.hasNext() == false) goto L18;
        Object r15 = r14.next();     // Catch: Exception -> L20
        if (c0.I((String) r15, r11, r12, r10) == false) goto L14;
        r13.add(r15);     // Catch: Exception -> L20
        goto L14
    L18:
        List r16 = r.X0(r13);     // Catch: Exception -> L20
        Intrinsics.f(r16, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");     // Catch: Exception -> L20
        return (ArrayList) r16;
    L20:
        e = move-exception;
        ContextKt.e0(this.a, e, 0, 2, null);
        return new ArrayList();
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.camera.base.ablum.models.b> o(@NotNull ArrayList<Medium> r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "media");
        Intrinsics.checkNotNullParameter(r10, "path");
        LinkedHashMap r0 = new LinkedHashMap();
        boolean r2 = false;
        if (r10.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r10 = "show_all";
    L8:
        int r11 = ContextKt.m(this.a).c0(r10);
        if ((r11 & 1) == 0) goto L11;
        return r9;
    L11:
        ArrayList<com.yy.hiyo.camera.base.ablum.models.b> r3 = new ArrayList();
        boolean r4 = ContextKt.m(this.a).q();
        Iterator<T> r12 = r9.iterator();
        if (r4 == false) goto L18;
    L14:
        if (r12.hasNext() == false) goto L16;
        r3.add((Medium) r12.next());
        goto L14
    L16:
        return r3;
    L18:
        if (r12.hasNext() == false) goto L24;
        Medium r5 = (Medium) r12.next();
        String r6 = r5.getGroupingKey(r11);
        if (r0.containsKey(r6) == true) goto L22;
        r0.put(r6, new ArrayList());
    L22:
        Object r7 = r0.get(r6);
        Intrinsics.e(r7);
        ((ArrayList) r7).add(r5);
        goto L18
    L24:
        if ((r11 & Segment.SHARE_MINIMUM) == 0) goto L27;
        r2 = true;
    L27:
        if ((r11 & 2) == 0) goto L29;
    L38:
        if (r2 == false) goto L40;
        Comparator r13 = new c();
    L41:
        SortedMap r14 = j0.g(r0, r13);
        r0.clear();
        Iterator r15 = r14.entrySet().iterator();
    L43:
        if (r15.hasNext() == false) goto L45;
        Map.Entry r8 = (Map.Entry) r15.next();
        String r16 = (String) r8.getKey();
        ArrayList r17 = (ArrayList) r8.getValue();
        Intrinsics.checkNotNullExpressionValue(r16, "key");
        Intrinsics.checkNotNullExpressionValue(r17, "value");
        r0.put(r16, r17);
        goto L43
    L45:
        String r18 = c(String.valueOf(System.currentTimeMillis()), true);
        String r19 = c(String.valueOf(System.currentTimeMillis() - ((long) 86400000)), true);
        Iterator r20 = r0.entrySet().iterator();
    L47:
        if (r20.hasNext() == false) goto L49;
        Map.Entry r21 = (Map.Entry) r20.next();
        String r22 = (String) r21.getKey();
        ArrayList r23 = (ArrayList) r21.getValue();
        r3.add(new com.yy.hiyo.camera.album.models.d(j(r22, r11, r18, r19)));
        r3.addAll(r23);
        goto L47
    L49:
        return r3;
    L40:
        r13 = new a();
        goto L41
    L29:
        if ((r11 & 64) != 0) goto L38;
        if ((r11 & 4) != 0) goto L38;
        if ((r11 & TJ.FLAG_FORCESSE3) != 0) goto L38;
        if (r2 == false) goto L37;
        r13 = new d();
        goto L41
    L37:
        r13 = new b();
        goto L41
    L5:
        r1 = false;
        goto L6
    }

    public final void q(@NotNull ArrayList<Medium> r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, "media");
        if ((r3 & 16384) == 0) goto L6;
        Collections.shuffle(r2);
        return;
    L6:
        r.z(r2, new g(r3));
    }
}
