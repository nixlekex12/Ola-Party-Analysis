package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.VersionUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class TryCatchSwitchConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static Config b;

    @Keep
    private static final class Config {

        @Nullable
        private List<Item> list;

        /* JADX INFO: renamed from: switch, reason: not valid java name */
        private boolean f794switch;

        public Config() {
        }

        @Nullable
        public final List<Item> getList$appbase_release() {
            return this.list;
        }

        public final boolean getSwitch$appbase_release() {
            return this.f794switch;
        }

        public final void setList$appbase_release(@Nullable List<Item> r1) {
            this.list = r1;
        }

        public final void setSwitch$appbase_release(boolean r1) {
            this.f794switch = r1;
        }
    }

    @Keep
    private static final class Item {

        /* JADX INFO: renamed from: biz, reason: collision with root package name */
        @NotNull
        private final String f884biz;

        @Nullable
        private final List<Integer> blackVer;

        /* JADX INFO: renamed from: catch, reason: not valid java name */
        private final boolean f795catch;

        @Nullable
        private final List<Stack> crashStack;
        private final boolean report;
        private final int stack;

        public Item() {
            this.f884biz = "";
            this.stack = 5;
        }

        @NotNull
        public final String getBiz$appbase_release() {
            return this.f884biz;
        }

        @Nullable
        public final List<Integer> getBlackVer$appbase_release() {
            return this.blackVer;
        }

        public final boolean getCatch$appbase_release() {
            return this.f795catch;
        }

        @Nullable
        public final List<Stack> getCrashStack$appbase_release() {
            return this.crashStack;
        }

        public final boolean getReport$appbase_release() {
            return this.report;
        }

        public final int getStack$appbase_release() {
            return this.stack;
        }
    }

    @Keep
    private static final class Stack {

        @NotNull
        private final String clsName;

        @NotNull
        private final String fileName;
        private final int index;

        @NotNull
        private final String methodName;

        public Stack() {
            this.index = -1;
            this.clsName = "";
            this.methodName = "";
            this.fileName = "";
        }

        @NotNull
        public final String getClsName$appbase_release() {
            return this.clsName;
        }

        @NotNull
        public final String getFileName$appbase_release() {
            return this.fileName;
        }

        public final int getIndex$appbase_release() {
            return this.index;
        }

        @NotNull
        public final String getMethodName$appbase_release() {
            return this.methodName;
        }
    }

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final boolean a(Item r8, Throwable r9) {
            if (r8 != null) goto L5;
        L30:
            return true;
        L5:
            if (com.yy.base.utils.r.f(r8.getCrashStack$appbase_release()) == true) goto L30;
            StackTraceElement[] r10 = r9.getStackTrace();
            List<Stack> r11 = r8.getCrashStack$appbase_release();
            if (r11 == null) goto L30;
            Iterator<T> r12 = r11.iterator();
            int r2 = 0;
        L11:
            if (r12.hasNext() == false) goto L30;
            Object r3 = r12.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L15;
            kotlin.collections.r.v();
        L15:
            Stack r5 = (Stack) r3;
            if (r5.getIndex$appbase_release() >= 0) goto L18;
        L20:
            StackTraceElement r6 = r10[r2];
            String r7 = "{\n                    el…[index]\n                }";
        L21:
            Intrinsics.checkNotNullExpressionValue(r6, r7);
            if (TextUtils.equals(r6.getClassName(), r5.getClsName$appbase_release()) == false) goto L29;
            if (TextUtils.equals(r6.getFileName(), r5.getFileName$appbase_release()) == false) goto L29;
            if (TextUtils.equals(r6.getMethodName(), r5.getMethodName$appbase_release()) == false) goto L29;
            r2 = r4;
        L29:
            return false;
        L18:
            if (r5.getIndex$appbase_release() >= r10.length) goto L20;
            r6 = r10[r5.getIndex$appbase_release()];
            r7 = "{\n                    el….index]\n                }";
            goto L21
        }

        private final Item b(String r4) {
            Config r0 = TryCatchSwitchConfig.a();
            if (r0 == null) goto L12;
            List<Item> r1 = r0.getList$appbase_release();
            if (r1 == null) goto L17;
            Iterator<T> r2 = r1.iterator();
        L8:
            if (r2.hasNext() == false) goto L18;
            Item r3 = (Item) r2.next();
            if (Intrinsics.c(r4, r3.getBiz$appbase_release()) == false) goto L8;
            return r3;
        L18:
            return null;
        L17:
            return null;
        L12:
            return null;
        }

        private final boolean e(String r5) {
            int r0 = VersionUtils.a.h();
            Item r1 = b(r5);
            if (r1 == null) goto L8;
            List<Integer> r2 = r1.getBlackVer$appbase_release();
            if (r2 == null) goto L8;
            return r2.contains(Integer.valueOf(r0));
        L8:
            String r6 = com.yy.base.utils.d1.o("keytrycatchbizblackversions-" + r5);
            if (TextUtils.isEmpty(r6) == false) goto L11;
            return false;
        L11:
            Intrinsics.checkNotNullExpressionValue(r6, "versions");
            return kotlin.text.h.U(r6, "" + r0, false, 2, null);
        }

        @JvmStatic
        public final boolean c() {
            Config r0 = TryCatchSwitchConfig.a();
            if (r0 == null) goto L6;
            return r0.getSwitch$appbase_release();
        L6:
            return com.yy.base.utils.d1.g("keytrycatchswitch", false);
        }

        @JvmStatic
        public final boolean d(@NotNull String r5, @NotNull Throwable r6) {
            Intrinsics.checkNotNullParameter(r5, "biz");
            Intrinsics.checkNotNullParameter(r6, "e");
            Item r1 = b(r5);     // Catch: Exception -> L15
            if (c() == true) goto L6;
            return false;
        L6:
            if (e(r5) == true) goto L21;
            if (r1 == null) goto L9;
            boolean r7 = r1.getCatch$appbase_release();     // Catch: Exception -> L15
        L10:
            if (r7 == false) goto L22;
            if (a(r1, r6) == false) goto L23;
            return true;
        L23:
            return false;
        L22:
            return false;
        L9:
            r7 = com.yy.base.utils.d1.g("keytrycatchbizswitch-" + r5, false);     // Catch: Exception -> L15
            goto L10
        L21:
            return false;
        L15:
            e = move-exception;
            com.yy.base.logger.m.e("TryCatchSwitchConfig", e);
            return false;
        }

        @JvmStatic
        public final boolean f(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "biz");
            Item r0 = b(r3);
            if (r0 == null) goto L6;
            return r0.getReport$appbase_release();
        L6:
            return com.yy.base.utils.d1.g("keytrycatchreportbizswitch-" + r3, false);
        }

        @JvmStatic
        public final int g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "biz");
            Item r3 = b(r2);
            if (r3 != null) goto L7;
            return 5;
        L7:
            return r3.getStack$appbase_release();
        }
    }

    static {
        a = new a(null);
    }

    public TryCatchSwitchConfig() {
    }

    public static final /* synthetic */ Config a() {
        return b;
    }

    private final void b() {
        Map<String, ?> r0 = com.yy.base.utils.d1.h();
        if (r0 == null) goto L16;
        Set<String> r1 = r0.keySet();
        if (r1 == null) goto L24;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L25;
        String r3 = (String) r2.next();
        if (kotlin.text.h.P(r3, "keytrycatchbizswitch-", false, 2, null) == true) goto L15;
        if (kotlin.text.h.P(r3, "keytrycatchreportbizswitch-", false, 2, null) == true) goto L15;
        if (kotlin.text.h.P(r3, "keytrycatchbizblackversions-", false, 2, null) == false) goto L8;
    L15:
        com.yy.base.utils.d1.t(r3);
        goto L8
    L25:
        return;
    L24:
        return;
    }

    @JvmStatic
    public static final boolean c() {
        return a.c();
    }

    @JvmStatic
    public static final boolean d(@NotNull String r1, @NotNull Throwable r2) {
        return a.d(r1, r2);
    }

    @JvmStatic
    public static final boolean e(@NotNull String r1) {
        return a.f(r1);
    }

    private final void f(Item r6) {
        com.yy.base.utils.d1.u("keytrycatchbizswitch-" + r6.getBiz$appbase_release(), r6.getCatch$appbase_release());
        com.yy.base.utils.d1.u("keytrycatchreportbizswitch-" + r6.getBiz$appbase_release(), r6.getReport$appbase_release());
        StringBuffer r0 = new StringBuffer();
        List<Integer> r1 = r6.getBlackVer$appbase_release();
        if (r1 == null) goto L11;
        int r2 = 0;
        Iterator<T> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L11;
        int r4 = ((Number) r3.next()).intValue();
        if (r2 == 0) goto L10;
        r0.append(";");
    L10:
        r0.append(r4);
        r2 = r2 + 1;
    L11:
        com.yy.base.utils.d1.y("keytrycatchbizblackversions-" + r6.getBiz$appbase_release(), r0.toString());
    }

    @JvmStatic
    public static final int g(@NotNull String r1) {
        return a.g(r1);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CATCH_SWITCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        com.yy.base.logger.m.l("TryCatchSwitchConfig", "configs: %s", new Object[]{r4});
        b = (Config) com.yy.base.utils.json.a.j(r4, Config.class);
        b();
        Config r5 = b;
        if (r5 == null) goto L10;
        com.yy.base.utils.d1.u("keytrycatchswitch", r5.getSwitch$appbase_release());
        List<Item> r6 = r5.getList$appbase_release();
        if (r6 == null) goto L12;
        Iterator<T> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        f((Item) r7.next());
        goto L8
    L13:
        return;
    L12:
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
