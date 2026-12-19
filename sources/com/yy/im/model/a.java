package com.yy.im.model;

import androidx.annotation.Nullable;
import com.yy.appbase.data.ImMessageDBBean;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class a implements com.yy.hiyo.im.base.data.c {
    public ImMessageDBBean a;

    @Nullable
    private Object b;

    /* JADX INFO: renamed from: com.yy.im.model.a$a, reason: collision with other inner class name */
    class C2563a implements Comparator<a> {
        C2563a() {
        }

        public int a(a r4, a r5) {
            if (a.b(r4) == false) goto L8;
            if (a.b(r5) == false) goto L8;
            return 0;
        L8:
            if (a.b(r4) == true) goto L14;
            if (a.b(r5) == false) goto L14;
            return 1;
        L14:
            if (a.b(r4) == false) goto L17;
            return -1;
        L17:
            if (r4 == r5) goto L26;
            ImMessageDBBean r0 = r4.a;
            if (r0 == r5.a) goto L26;
            if (r0.getMsgType() == 11) goto L25;
            r5.a.getMsgType();
        L25:
            return Long.compare(r4.a.getSendTime(), r5.a.getSendTime());
        L26:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(a r1, a r2) {
            return a(r1, r2);
        }
    }

    public a() {
    }

    public a(ImMessageDBBean r1) {
        this.a = r1;
    }

    static /* synthetic */ boolean b(a r0) {
        return e(r0);
    }

    public static Comparator<a> d() {
        return new C2563a();
    }

    private static boolean e(a r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.a == null) goto L7;
        return false;
    }

    @Override // com.yy.hiyo.im.base.data.c
    @org.jetbrains.annotations.Nullable
    public ImMessageDBBean a() {
        return this.a;
    }

    @Nullable
    public Object c() {
        return this.b;
    }

    public void f(@Nullable Object r1) {
        this.b = r1;
    }
}
