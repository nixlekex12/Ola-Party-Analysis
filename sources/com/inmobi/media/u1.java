package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u1<T> {

    @NotNull
    public final String a;

    public u1(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "tableName");
        Intrinsics.checkNotNullParameter(r3, "tableSchema");
        this.a = r2;
        o3.a.a(r2, r3);     // Catch: Exception -> L5
        return;
    L5:
        Intrinsics.o("Exception while creating table ", this.a);
    }

    public static /* synthetic */ int a(u1 r0, String r1, String[] r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        return r0.a(r1, null);
    }

    public static List a(u1 r11, String r12, String[] r13, String r14, String r15, String r16, Integer r17, int r18, Object r19) {
        String r2 = null;
        if ((r18 & 1) == 0) goto L5;
        String r1 = null;
    L7:
        if ((r18 & 2) == 0) goto L9;
        String[] r3 = null;
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r5 = null;
    L19:
        if ((r18 & 16) == 0) goto L21;
        String r6 = null;
    L23:
        if ((r18 & 32) == 0) goto L25;
        Integer r7 = null;
    L26:
        r11.getClass();
        ArrayList r8 = new ArrayList();     // Catch: Exception -> L38
        String r9 = r11.a;     // Catch: Exception -> L38
        if (r7 == null) goto L31;
        r2 = r7.toString();     // Catch: Exception -> L38
    L31:
        List<ContentValues> r10 = o3.b(r9, null, r1, r3, r4, r5, r6, r2);     // Catch: Exception -> L38
        if ((!r10.isEmpty()) == false) goto L43;
        Iterator<ContentValues> r20 = r10.iterator();     // Catch: Exception -> L38
    L34:
        if (r20.hasNext() == false) goto L44;
        r8.add(r11.a(r20.next()));     // Catch: Exception -> L38
        goto L34
    L44:
        return r8;
    L43:
        return r8;
    L38:
        Intrinsics.o("Exception while inserting raw to table ", r11.a);
        return new ArrayList();
    L25:
        r7 = r17;
        goto L26
    L21:
        r6 = r16;
        goto L23
    L17:
        r5 = r15;
        goto L19
    L13:
        r4 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    public static int b(u1 r0, String r1, String[] r2, String r3, String r4, String r5, Integer r6, int r7, Object r8) {
        r0.getClass();
        return o3.a(r0.a, null, null, null, null, null, null, null);
    L5:
        Intrinsics.o("Exception while fetching count of rows from table ", r0.a);
        return 0;
    }

    public final int a(@Nullable String r2, @Nullable String[] r3) {
        return o3.a(this.a, r2, r3);
    L4:
        Intrinsics.o("Exception while deleting from table ", this.a);
        return 0;
    }

    @Nullable
    public abstract T a(@NotNull ContentValues r1);

    public final void a(T r3) {
        o3.a(this.a, b(r3));     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue("u1", "TAG");     // Catch: Exception -> L4
        Objects.toString(r3);     // Catch: Exception -> L4
        return;
    L4:
        Intrinsics.o("Exception while inserting raw to table ", this.a);
    }

    public final void a(T r3, @Nullable String r4, @Nullable String[] r5) {
        o3.a(this.a, b(r3), r4, r5);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue("u1", "TAG");     // Catch: Exception -> L4
        Objects.toString(r3);     // Catch: Exception -> L4
        return;
    L4:
        Intrinsics.o("Exception while inserting raw to table ", this.a);
    }

    public final boolean a() {
        if (b(this, null, null, null, null, null, null, 63, null) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public abstract ContentValues b(T r1);

    @Nullable
    public final T b(@Nullable String r10, @Nullable String[] r11) {
        List<ContentValues> r12 = o3.b(this.a, null, r10, r11, null, null, null, null);     // Catch: Exception -> L7
        if ((!r12.isEmpty()) == false) goto L11;
        return a(r12.get(0));
    L11:
        return null;
    L7:
        Intrinsics.o("Exception while getting raw to table ", this.a);
        return null;
    }

    public final void b(T r3, @Nullable String r4, @Nullable String[] r5) {
        o3.b(this.a, b(r3), r4, r5);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue("u1", "TAG");     // Catch: Exception -> L4
        Objects.toString(r3);     // Catch: Exception -> L4
        return;
    L4:
        Intrinsics.o("Exception while updating raw to table ", this.a);
    }
}
