package com.yy.hiyo.gamelist.home.statistics;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import com.yy.base.env.l;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    public static final g a = null;

    @NotNull
    private static final ArrayList<Long> b = null;

    @NotNull
    private static final ArrayList<Long> c = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TabTypeEnum.values().length];
            r0[TabTypeEnum.TabFindPlayedUsers.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    static {
        a = new g();
        b = new ArrayList();
        c = new ArrayList();
    }

    private g() {
    }

    private final void c(String r1, int r2, long r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r1).p("content_num", String.valueOf(r2)));
    }

    @MainThread
    public final void a(@NotNull AModuleData r5) {
        Intrinsics.checkNotNullParameter(r5, "module");
        long r0 = r5.tabId;
        ArrayList<Long> r2 = c;
        if (r2.contains(Long.valueOf(r0)) == true) goto L6;
        r2.add(Long.valueOf(r0));
        c("module_click", r5.getItemSize(), r0);
        l.F();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LogUsage"})
    @MainThread
    public final void b(@NotNull com.yy.hiyo.gamelist.home.adapter.module.e r6) {
        Intrinsics.checkNotNullParameter(r6, "module");
        if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.module.b) == false) goto L5;
        com.yy.hiyo.gamelist.home.adapter.module.b r7 = (com.yy.hiyo.gamelist.home.adapter.module.b) r6;
    L6:
        if (r7 == null) goto L19;
        AModuleData r8 = (AModuleData) r7.w();
        if (r8 == null) goto L20;
        long r0 = r8.tabId;
        ArrayList<Long> r2 = b;
        if (r2.contains(Long.valueOf(r0)) == true) goto L21;
        r2.add(Long.valueOf(r0));
        int r3 = r8.getItemSize();
        a.c("module_show", r3, r0);
        l.F();
        TabTypeEnum r1 = r8.typeEnum;
        if (r1 != null) goto L14;
        int r4 = -1;
    L16:
        if (r4 != 1) goto L22;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "home_play_game_show").p("line", String.valueOf(r8.startRow + 1)));
        return;
    L22:
        return;
    L14:
        r4 = a.a[r1.ordinal()];
        goto L16
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L5:
        r7 = null;
        goto L6
    }
}
