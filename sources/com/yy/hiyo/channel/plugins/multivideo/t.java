package com.yy.hiyo.channel.plugins.multivideo;

import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class t {

    @NotNull
    public static final t a = null;

    static {
        a = new t();
    }

    private t() {
    }

    @NotNull
    public final List<com.yy.hiyo.voice.base.bean.i> a(int r18, @NotNull List<com.yy.hiyo.voice.base.bean.d> r19) {
        Intrinsics.checkNotNullParameter(r19, "mic");
        int r0 = w0.d(34.0f);
        int r2 = w0.d(10.0f);
        StatusBarManager r3 = StatusBarManager.INSTANCE;
        if (r3.isTranslucent() == false) goto L5;
        int r4 = w0.d(61.0f) + r3.getStatusBarHeight(com.yy.base.g.b);
    L6:
        int r10 = w0.d(15.0f);
        int r11 = (r18 - r0) - r2;
        ArrayList r12 = new ArrayList();
        Iterator<T> r13 = r19.iterator();
        int r14 = r4;
        int r5 = 0;
    L8:
        if (r13.hasNext() == false) goto L13;
        Object r1 = r13.next();
        int r15 = r5 + 1;
        if (r5 >= 0) goto L12;
        r.v();
    L12:
        r12.add(new com.yy.hiyo.voice.base.bean.i(((com.yy.hiyo.voice.base.bean.d) r1).c(), r5, r11, r14, r0, r0, 2));
        r14 = r14 + (r0 + r10);
        r11 = r11;
        r5 = r15;
        goto L8
    L13:
        return r12;
    L5:
        r4 = w0.d(61.0f);
        goto L6
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.voice.base.bean.i> b(@NotNull List<com.yy.hiyo.voice.base.bean.d> r21, int r22, int r23) {
        Intrinsics.checkNotNullParameter(r21, "liveInfo");
        ArrayList<com.yy.hiyo.voice.base.bean.i> r0 = new ArrayList();
        if (r21.isEmpty() == false) goto L5;
        return r0;
    L5:
        int r15 = 0;
        if (r21.size() > 2) goto L20;
        Iterator<T> r1 = r21.iterator();
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r1.hasNext() == false) goto L47;
        Object r5 = r1.next();
        int r16 = r3 + 1;
        if (r3 >= 0) goto L13;
        r.v();
    L13:
        com.yy.hiyo.voice.base.bean.d r6 = (com.yy.hiyo.voice.base.bean.d) r5;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L19;
        int r11 = r2;
        r0.add(new com.yy.hiyo.voice.base.bean.i(r6.c(), r16, 0, r11, r22, r23 / 2, r6.b()));
    L19:
        r3 = r16;
        goto L9
    L18:
        int r14 = r23 / 2;
        int r10 = r2;
        r0.add(new com.yy.hiyo.voice.base.bean.i(r6.c(), r16, 0, r10, r22, r14, r6.b()));
        r2 = r2 + r14;
    L47:
        return r0;
    L20:
        Iterator<T> r4 = r21.iterator();
        int r7 = 0;
        int r17 = 0;
    L22:
        if (r4.hasNext() == false) goto L47;
        Object r8 = r4.next();
        int r18 = r7 + 1;
        if (r7 >= 0) goto L26;
        r.v();
    L26:
        com.yy.hiyo.voice.base.bean.d r9 = (com.yy.hiyo.voice.base.bean.d) r8;
        if (r7 != (r21.size() - 1)) goto L29;
        boolean r12 = true;
    L31:
        if ((r21.size() % 2) != 0) goto L33;
        int r13 = r21.size();
    L34:
        int r19 = r22 / 2;
        int r110 = r23 / (r13 / 2);
        if (r12 == false) goto L41;
        long r20 = r9.c();
        if ((r7 % 2) != 1) goto L39;
        int r111 = r19;
    L40:
        int r112 = r15;
        int r113 = r17;
        r0.add(new com.yy.hiyo.voice.base.bean.i(r20, r18, r112, r113, r111, r110, r9.b()));
    L46:
        r7 = r18;
        goto L22
    L39:
        r111 = r22;
        goto L40
    L41:
        int r24 = r7 % 2;
        if (r24 != 0) goto L44;
        int r114 = r15;
        int r115 = r17;
        r0.add(new com.yy.hiyo.voice.base.bean.i(r9.c(), r18, r114, r115, r19, r110, r9.b()));
        r15 = r15 + r19;
        goto L46
    L44:
        if (r24 != 1) goto L46;
        int r116 = r15;
        int r117 = r17;
        r0.add(new com.yy.hiyo.voice.base.bean.i(r9.c(), r18, r116, r117, r19, r110, r9.b()));
        r17 = r17 + r110;
        r15 = 0;
        goto L46
    L33:
        r13 = r21.size() + 1;
        goto L34
    L29:
        r12 = false;
        goto L31
    }

    @NotNull
    public final com.yy.hiyo.voice.base.bean.d c(@NotNull l0 r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "item");
        long r1 = r6.uid();
        if (e0.i(r6.status()) == false) goto L5;
        int r8 = 1;
    L7:
        return new com.yy.hiyo.voice.base.bean.d(r1, r7, r8);
    L5:
        r8 = 2;
        goto L7
    }

    @NotNull
    public final MicStatusBean d(@NotNull l0 r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "item");
        return new MicStatusBean(Long.valueOf(r4.uid()), (int) r4.status());
    }
}
