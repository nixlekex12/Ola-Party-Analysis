package com.yy.hiyo.game.base.helper;

import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.u;
import com.yy.hiyo.game.base.GameDataBean;
import com.yy.hiyo.game.base.bean.SameScreenGameBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ModifyJsGameHelper {

    @NotNull
    private static final String CPU_ARMV7 = null;

    @NotNull
    private static final String CPU_X86 = null;

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final String TAG = null;

    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a() {
            isX86Modler$lambda$0();
        }

        public static final /* synthetic */ boolean access$isNotSupportInX86(Companion r0, Integer r1) {
            return r0.isNotSupportInX86(r1);
        }

        private final String getAndSaveCPUArch() {
            String r0 = u.e();
            Intrinsics.checkNotNullExpressionValue(r0, "getCpuArch()");
            if (p1.E(r0) == false) goto L5;
            r0 = getCPU_ARMV7();
        L5:
            d1.y("cpu_arch", r0);
            m.l(getTAG(), "cpuArch = " + r0, new Object[0]);
            return r0;
        }

        private final boolean isNotSupportInX86(Integer r3) {
            if (r3 == null) goto L8;
            if (1 != r3.intValue()) goto L8;
            return true;
        L8:
            if (r3 != null) goto L11;
        L13:
            return false;
        L11:
            if (r3.intValue() != 2) goto L13;
            return true;
        }

        private static final void isX86Modler$lambda$0() {
            ModifyJsGameHelper.Companion.getAndSaveCPUArch();
        }

        @NotNull
        public final String getCPU_ARMV7() {
            return ModifyJsGameHelper.access$getCPU_ARMV7$cp();
        }

        @NotNull
        public final String getCPU_X86() {
            return ModifyJsGameHelper.access$getCPU_X86$cp();
        }

        @NotNull
        public final String getTAG() {
            return ModifyJsGameHelper.access$getTAG$cp();
        }

        public final boolean isX86Modler(boolean r6) {
            String r0 = d1.o("cpu_arch");
            Intrinsics.checkNotNullExpressionValue(r0, "getStringValue(SettingFlagKeys.KEY_CPUARCH)");
            m.l(getTAG(), "cpuArch = " + r0, new Object[0]);
            if (p1.G(r0) == true) goto L5;
            if (r6 == false) goto L10;
            com.yy.base.taskexecutor.u.r(new a(), 1000);
            return false;
        L10:
            return Intrinsics.c(getCPU_X86(), getAndSaveCPUArch());
        L5:
            return getCPU_X86().equals(r0);
        }

        @NotNull
        public final <T> List<T> modifyJsGame(@NotNull List<T> r2, @NotNull final Function1<? super T, Integer> r3) {
            Intrinsics.checkNotNullParameter(r2, "originList");
            Intrinsics.checkNotNullParameter(r3, "checkGameType");
            if (isX86Modler(false) == false) goto L5;
            r.H(r2, new ModifyJsGameHelper$Companion$modifyJsGame$4(r3));
        L5:
            return r2;
        }

        public final <T> void modifyJsGame(@NotNull List<GameDataBean> r6, @NotNull List<T> r7) {
            Intrinsics.checkNotNullParameter(r6, "gameList");
            Intrinsics.checkNotNullParameter(r7, "orignList");
            if (l.E() == false) goto L5;
            m.l(getTAG(), "modifyJsGame " + r6, new Object[0]);
        L5:
            ArrayList r0 = new ArrayList();
            if (isX86Modler(false) == false) goto L17;
            Iterator<T> r1 = r6.iterator();
        L9:
            if (r1.hasNext() == false) goto L17;
            GameDataBean r2 = (GameDataBean) r1.next();
            Companion r3 = ModifyJsGameHelper.Companion;
            if (r2 == null) goto L13;
            Integer r4 = Integer.valueOf(r2.getGameType());
        L15:
            if (r3.isNotSupportInX86(r4) == false) goto L9;
            r0.add(Integer.valueOf(r6.indexOf(r2)));
            goto L9
        L13:
            r4 = null;
        L17:
            ArrayList r8 = new ArrayList();
            Iterator<T> r5 = r0.iterator();
        L19:
            if (r5.hasNext() == false) goto L21;
            r8.add(r7.get(((Number) r5.next()).intValue()));
            goto L19
        L21:
            Iterator<T> r9 = r8.iterator();
        L23:
            if (r9.hasNext() == false) goto L25;
            r7.remove(r9.next());
            goto L23
        }

        public final <T> void modifyJsSameScreenGame(@NotNull List<SameScreenGameBean> r6, @NotNull List<T> r7) {
            Intrinsics.checkNotNullParameter(r6, "gameList");
            Intrinsics.checkNotNullParameter(r7, "orignList");
            if (l.E() == false) goto L5;
            m.l(getTAG(), "modifyJsSameScreenGame " + r6, new Object[0]);
        L5:
            ArrayList r0 = new ArrayList();
            if (isX86Modler(false) == false) goto L13;
            Iterator<T> r1 = r6.iterator();
        L9:
            if (r1.hasNext() == false) goto L13;
            SameScreenGameBean r2 = (SameScreenGameBean) r1.next();
            if (ModifyJsGameHelper.Companion.isNotSupportInX86(Integer.valueOf(r2.gameType)) == false) goto L9;
            r0.add(Integer.valueOf(r6.indexOf(r2)));
        L13:
            ArrayList r8 = new ArrayList();
            Iterator<T> r3 = r0.iterator();
        L15:
            if (r3.hasNext() == false) goto L17;
            r8.add(r7.get(((Number) r3.next()).intValue()));
            goto L15
        L17:
            Iterator<T> r9 = r8.iterator();
        L19:
            if (r9.hasNext() == false) goto L21;
            r7.remove(r9.next());
            goto L19
        }
    }

    static {
        Companion = new Companion(null);
        TAG = "ModifyJsGameHelper";
        CPU_X86 = "x86";
        CPU_ARMV7 = "armv7";
    }

    public ModifyJsGameHelper() {
    }

    public static final /* synthetic */ String access$getCPU_ARMV7$cp() {
        return CPU_ARMV7;
    }

    public static final /* synthetic */ String access$getCPU_X86$cp() {
        return CPU_X86;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }
}
