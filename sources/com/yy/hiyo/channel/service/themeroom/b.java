package com.yy.hiyo.channel.service.themeroom;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.CoThemeEntranceConf;
import net.ihago.channel.srv.themeroom.CoThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeCntInfo;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import net.ihago.channel.srv.themeroom.ThemeProgress;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final List<ThemeInfo> a;

    @NotNull
    private final List<CoThemeInfo> b;

    @NotNull
    private final SparseArray<Long> c;

    @NotNull
    private final SparseArray<Long> d;

    @NotNull
    private final List<ThemeLevel> e;

    @NotNull
    private final List<ThemeProgress> f;

    @Nullable
    private CoThemeEntranceConf g;
    private long h;
    private int i;

    @Nullable
    private List<ThemeLevel> j;

    public b() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public final void a(@NotNull List<ThemeCntInfo> r10) {
        Intrinsics.checkNotNullParameter(r10, "myCount");
        if (this.a.size() == r10.size()) goto L5;
        return;
    L5:
        this.c.clear();
        this.d.clear();
        int r1 = 0;
        Iterator<T> r0 = this.a.iterator();
    L7:
        if (r0.hasNext() == false) goto L23;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L11;
        r.v();
    L11:
        ThemeInfo r4 = (ThemeInfo) r2;
        Iterator<T> r5 = r10.iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        Object r6 = r5.next();
        if (Intrinsics.c(((ThemeCntInfo) r6).theme_id, r4.theme_id) == false) goto L13;
    L18:
        ThemeCntInfo r7 = (ThemeCntInfo) r6;
        if (r7 == null) goto L21;
        SparseArray<Long> r8 = this.c;
        Integer r9 = r4.theme_id;
        Intrinsics.checkNotNullExpressionValue(r9, "themeInfo.theme_id");
        r8.put(r9.intValue(), r7.left_counts);
        SparseArray<Long> r11 = this.d;
        Integer r12 = r4.theme_id;
        Intrinsics.checkNotNullExpressionValue(r12, "themeInfo.theme_id");
        r11.put(r12.intValue(), r7.FirstExpiredUnix);
    L22:
        r1 = r3;
        goto L7
    L21:
        SparseArray<Long> r13 = this.c;
        Integer r14 = r4.theme_id;
        Intrinsics.checkNotNullExpressionValue(r14, "themeInfo.theme_id");
        r13.put(r14.intValue(), 0L);
        SparseArray<Long> r15 = this.d;
        Integer r16 = r4.theme_id;
        Intrinsics.checkNotNullExpressionValue(r16, "themeInfo.theme_id");
        r15.put(r16.intValue(), 0L);
        goto L22
    L17:
        r6 = null;
        goto L18
    }

    public final void b(@NotNull List<CoThemeInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.b.clear();
        this.b.addAll(r2);
    }

    public final void c(@NotNull List<ThemeLevel> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.e.clear();
        this.e.addAll(r2);
        this.i = 0;
        this.j = null;
    }

    public final void d(@NotNull List<ThemeInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a.clear();
        this.a.addAll(r2);
    }

    public final void e(@NotNull List<ThemeProgress> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.f.clear();
        this.f.addAll(r2);
    }

    public final void f() {
        this.c.clear();
        this.d.clear();
    }

    @Nullable
    public final CoThemeEntranceConf g() {
        return this.g;
    }

    @NotNull
    public final SparseArray<Long> h() {
        return this.c;
    }

    @NotNull
    public final SparseArray<Long> i() {
        return this.d;
    }

    @NotNull
    public final List<CoThemeInfo> j() {
        return this.b;
    }

    @Nullable
    public final ThemeInfo k(int r4) {
        if (r4 <= 0) goto L22;
        Iterator<T> r0 = this.a.iterator();
    L5:
        if (r0.hasNext() == false) goto L12;
        ThemeInfo r1 = (ThemeInfo) r0.next();
        Integer r2 = r1.theme_id;
        if (r2 == null) goto L5;
        if (r4 != r2.intValue()) goto L5;
        return r1;
    L12:
        Iterator<T> r3 = this.b.iterator();
    L14:
        if (r3.hasNext() == false) goto L36;
        CoThemeInfo r5 = (CoThemeInfo) r3.next();
        Integer r6 = r5.theme_info.theme_id;
        if (r6 == null) goto L14;
        if (r4 != r6.intValue()) goto L14;
        return r5.theme_info;
    L36:
        return null;
    L22:
        return null;
    }

    @NotNull
    public final List<Integer> l() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Integer r2 = ((ThemeInfo) r1.next()).theme_id;
        Intrinsics.checkNotNullExpressionValue(r2, "it.theme_id");
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    @Nullable
    public final ThemeLevel m(int r4, int r5) {
        if (r4 <= 0) goto L17;
        Iterator<T> r0 = this.e.iterator();
    L5:
        if (r0.hasNext() == false) goto L29;
        ThemeLevel r1 = (ThemeLevel) r0.next();
        Integer r2 = r1.theme_id;
        if (r2 == null) goto L5;
        if (r4 != r2.intValue()) goto L5;
        Integer r3 = r1.lv;
        if (r3 == null) goto L5;
        if (r3.intValue() != r5) goto L5;
        return r1;
    L29:
        return null;
    L17:
        return null;
    }

    @NotNull
    public final List<ThemeLevel> n() {
        return this.e;
    }

    @Nullable
    public final List<ThemeLevel> o(int r5) {
        if (r5 > 0) goto L4;
        return null;
    L4:
        if (this.i == r5) goto L6;
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.e.iterator();
    L9:
        if (r1.hasNext() == false) goto L16;
        ThemeLevel r2 = (ThemeLevel) r1.next();
        Integer r3 = r2.theme_id;
        if (r3 == null) goto L9;
        if (r5 != r3.intValue()) goto L9;
        r0.add(r2);
        goto L9
    L16:
        this.i = r5;
        this.j = r0;
        return r0;
    L6:
        return this.j;
    }

    @NotNull
    public final List<ThemeInfo> p() {
        return this.a;
    }

    @Nullable
    public final ThemeOpenTask q(int r4) {
        if (r4 <= 0) goto L13;
        Iterator<T> r0 = this.b.iterator();
    L5:
        if (r0.hasNext() == false) goto L21;
        CoThemeInfo r1 = (CoThemeInfo) r0.next();
        Integer r2 = r1.theme_info.theme_id;
        if (r2 == null) goto L5;
        if (r2.intValue() != r4) goto L5;
        return r1.theme_task_info;
    L21:
        return null;
    L13:
        return null;
    }

    @Nullable
    public final ThemeProgress r(int r4) {
        if (r4 <= 0) goto L12;
        Iterator<T> r0 = this.f.iterator();
    L5:
        if (r0.hasNext() == false) goto L20;
        ThemeProgress r1 = (ThemeProgress) r0.next();
        Integer r2 = r1.theme_id;
        if (r2 == null) goto L5;
        if (r2.intValue() != r4) goto L5;
        return r1;
    L20:
        return null;
    L12:
        return null;
    }

    public final long s() {
        return this.h;
    }

    public final boolean t() {
        if ((!this.a.isEmpty()) == true) goto L5;
    L7:
        return false;
    L5:
        if ((!this.e.isEmpty()) == false) goto L7;
        return true;
    }

    public final void u(@Nullable CoThemeEntranceConf r1) {
        this.g = r1;
    }

    public final void v(long r1) {
        this.h = r1;
    }
}
