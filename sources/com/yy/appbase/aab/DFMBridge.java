package com.yy.appbase.aab;

import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.aab.h;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.j;
import kotlin.io.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DFMBridge {

    @NotNull
    public static final DFMBridge a = null;

    @NotNull
    private static final List<String> b = null;

    public static final class a implements h.a {
        a() {
        }

        @Override // com.yy.hiyo.aab.h.a
        public void a(@NotNull String r2, @NotNull String r3, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r2, "libName");
            Intrinsics.checkNotNullParameter(r3, "loadFunc");
            DFMBridge.a(DFMBridge.a, r2, r3, r4);
        }
    }

    static {
        a = new DFMBridge();
        b = new ArrayList();
    }

    private DFMBridge() {
    }

    public static final /* synthetic */ void a(DFMBridge r0, String r1, String r2, String r3) {
        r0.b(r1, r2, r3);
    }

    private final void b(String r23, String r24, String r25) {
        com.yy.hiyo.aab.a.c("DFMBridge", "reportLoadSoError: libName = " + r23 + ", loadFunc = " + r24 + ", errorMsg = " + r25, new Object[0]);
        StatisContent r3 = new StatisContent();
        r3.h("act", "hagoperf");
        r3.h("perftype", "dfm_load_so");
        r3.h("sfield", r23);
        r3.h("sfieldtwo", r24);
        r3.h("sfieldthree", r25);
        int r7 = r24.hashCode();
        String r12 = "";
        if (r7 == (-552149034)) goto L16;
        if (r7 == (-494265503)) goto L13;
        if (r7 == 87243045) goto L10;
    L30:
        boolean r2 = false;
    L32:
        if (Intrinsics.c(r24, "System.loadLibrary") == false) goto L34;
    L35:
        String r8 = x0.c().getApplicationInfo().nativeLibraryDir;
        if (r8 == null) goto L52;
        r3.h("sfieldfour", r8);
        File r9 = new File(r8);
        if (r9.exists() == false) goto L51;
        r3.f("ifield", 1);
        Iterator r10 = k.o(g.p(r9, null, 1, null), DFMBridge$reportLoadSo$2$1.INSTANCE).iterator();
    L41:
        if (r10.hasNext() == false) goto L52;
        File r11 = (File) r10.next();
        com.yy.hiyo.aab.a.c("DFMBridge", "reportLoadSoError: scan so file = " + r11.getAbsolutePath() + ", name = " + r11.getName(), new Object[0]);
        if (Intrinsics.c(r11.getName(), "lib" + r23 + ".so") == false) goto L45;
        r3.f("ifieldtwo", 1);
    L46:
        if (r2 == false) goto L41;
        if (Intrinsics.c(r11.getName(), "lib" + r12 + ".so") == true) goto L49;
        r3.f("ifieldthree", 0);
        goto L41
    L49:
        r3.f("ifieldthree", 1);
        r3.h("sfield", r23 + ':' + r12);
        goto L41
    L45:
        r3.f("ifieldtwo", 0);
        goto L46
    L51:
        r3.f("ifield", 0);
        com.yy.hiyo.aab.a.a("DFMBridge", "reportLoadSoError: scan so file, Directory " + r8 + " does not exist ");
    L52:
        String[] r13 = x0.c().getApplicationInfo().splitSourceDirs;
        if (r13 == null) goto L55;
        r3.h("sfieldfive", j.U(r13, ",", null, null, 0, null, null, 62, null));
    L55:
        i.M(r3);
        if (AabDfmConfig.a.c() == false) goto L72;
        if (r2 == true) goto L59;
        return;
    L59:
        if (Intrinsics.c(r24, "ReLinker.loadLibrary") == false) goto L74;
        List<String> r1 = b;
        if (r1.contains(r23) == true) goto L75;
        r1.add(r23);
        m.l("DFMBridge", "reportLoadSoError: try to repair sub so not found, libName = " + r23 + ", subSoName = " + r12, new Object[0]);
        h r4 = h.a;
        r4.b(r12);
        r4.b(r23);
        return;
    L75:
        return;
    L74:
        return;
    L72:
        return;
    L34:
        if (Intrinsics.c(r24, "System.load") == false) goto L55;
    L10:
        if (r24.equals("System.load") == false) goto L30;
    L18:
        if (r25 == null) goto L30;
        if (kotlin.text.h.U(r25, "dlopen failed: library", false, 2, null) == true) goto L22;
    L24:
        boolean r14 = false;
    L25:
        if (r14 == false) goto L30;
        String r5 = kotlin.text.h.Y0(kotlin.text.h.S0(r25, "dlopen failed: library \"lib", ""), ".so\" not found", "");
        if (Intrinsics.c(r23, r5) == true) goto L30;
        r12 = r5;
        r2 = true;
        goto L32
    L22:
        if (kotlin.text.h.U(r25, "not found", false, 2, null) == false) goto L24;
        r14 = true;
        goto L25
    L13:
        if (r24.equals("ReLinker.loadLibrary") == false) goto L30;
    L16:
        if (r24.equals("System.loadLibrary") == true) goto L18;
        goto L18
    }

    @JvmStatic
    public static final void c() {
        com.yy.hiyo.aab.a.c("DFMBridge", "DFMBridge start", new Object[0]);
        h.a.e(new a());
    }
}
