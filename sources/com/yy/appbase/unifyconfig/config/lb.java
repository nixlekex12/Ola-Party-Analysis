package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import android.os.RemoteException;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class lb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private mb a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final mb i() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L5;
            lb r1 = (lb) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return lb.a(r1);
        L5:
            r1 = null;
            goto L6
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L5;
            lb r1 = (lb) r0;
        L6:
            if (r1 == null) goto L10;
            mb r2 = lb.a(r1);
            if (r2 == null) goto L10;
            return r2.k();
        L10:
            return false;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "pluginId");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L15;
            mb r1 = lb.a((lb) r0);
            if (r1 == null) goto L15;
            List<String> r2 = r1.e();
            if (r2 == null) goto L15;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L15;
            if (Intrinsics.c((String) r3.next(), r4) == false) goto L10;
            com.yy.base.logger.m.l("SoloShowConfig", "命中pluginId:" + r4 + ",房间不显示进场秀", new Object[0]);
            return true;
        L15:
            return false;
        }

        public final boolean c(int r4) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L15;
            mb r1 = lb.a((lb) r0);
            if (r1 == null) goto L15;
            List<Integer> r2 = r1.f();
            if (r2 == null) goto L15;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L15;
            if (((Number) r3.next()).intValue() != r4) goto L10;
            com.yy.base.logger.m.l("SoloShowConfig", "pluginMode:" + r4 + ", 房间不显示进场秀", new Object[0]);
            return true;
        L15:
            return false;
        }

        public final boolean d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L37;
            lb r1 = (lb) r0;
            mb r3 = lb.a(r1);
            if (r3 == null) goto L7;
            int r4 = r3.b();
        L8:
            int r5 = -1;
            if (r4 != (-1)) goto L15;
            if (com.yy.base.env.l.I() == false) goto L15;
            com.yy.base.logger.m.l("SoloShowConfig", "命中超低端机 level:" + r4 + ",在IM页不显示进场秀", new Object[0]);
            return true;
        L15:
            if (com.yy.base.g.e > r4) goto L18;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r4 + ",在IM页不显示进场秀", new Object[0]);
            return true;
        L18:
            mb r2 = lb.a(r1);
            if (r2 == null) goto L39;
            List<String> r6 = r2.g();
            if (r6 == null) goto L39;
            Iterator<T> r7 = r6.iterator();
        L24:
            if (r7.hasNext() == false) goto L39;
            String r8 = (String) r7.next();
            Locale r9 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r9, "ENGLISH");
            String r10 = r8.toLowerCase(r9);
            Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase(locale)");
            String r11 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(r11, "MODEL");
            Intrinsics.checkNotNullExpressionValue(r9, "ENGLISH");
            String r12 = r11.toLowerCase(r9);
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase(locale)");
            if (Intrinsics.c(r10, r12) == false) goto L24;
            com.yy.base.logger.m.l("SoloShowConfig", "命中机型 model:" + r11 + ",在IM页不显示进场秀", new Object[0]);
            return true;
        L39:
            mb r13 = lb.a((lb) r0);     // Catch: RemoteException -> L38
            if (r13 == null) goto L32;
            r5 = r13.h();     // Catch: RemoteException -> L38
        L32:
            if (r5 <= 0) goto L37;
            if (com.yy.base.utils.memory.b.a() >= (1048576 * r5)) goto L37;
            com.yy.base.logger.m.l("SoloShowConfig", "命中低内测 limitMemory:" + r5 + ",在IM页不显示进场秀", new Object[0]);     // Catch: RemoteException -> L38
            return true;
        L7:
            r4 = 0;
        L37:
            return false;
        }

        public final boolean e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L29;
            lb r1 = (lb) r0;
            mb r2 = lb.a(r1);
            if (r2 == null) goto L7;
            int r3 = r2.c();
        L9:
            if (r3 != (-1)) goto L15;
            if (com.yy.base.env.l.I() == false) goto L15;
            com.yy.base.logger.m.l("SoloShowConfig", "命中超低端机 level:" + r3 + ",在3d房间不显示进场秀", new Object[0]);
            return true;
        L15:
            if (com.yy.base.g.e > r3) goto L18;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r3 + ",在3d房间不显示进场秀", new Object[0]);
            return true;
        L18:
            mb r4 = lb.a(r1);
            if (r4 == null) goto L29;
            List<String> r5 = r4.j();
            if (r5 == null) goto L29;
            Iterator<T> r6 = r5.iterator();
        L24:
            if (r6.hasNext() == false) goto L29;
            String r7 = (String) r6.next();
            Locale r8 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r8, "ENGLISH");
            String r9 = r7.toLowerCase(r8);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
            String r10 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(r10, "MODEL");
            Intrinsics.checkNotNullExpressionValue(r8, "ENGLISH");
            String r11 = r10.toLowerCase(r8);
            Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase(locale)");
            if (Intrinsics.c(r9, r11) == false) goto L24;
            com.yy.base.logger.m.l("SoloShowConfig", "命中机型 model:" + r10 + ",在3d房间不显示进场秀", new Object[0]);
            return true;
        L7:
            r3 = 0;
        L29:
            return false;
        }

        public final boolean f() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L37;
            lb r1 = (lb) r0;
            mb r2 = lb.a(r1);
            if (r2 == null) goto L7;
            int r3 = r2.d();
        L8:
            int r4 = -1;
            if (r3 != (-1)) goto L15;
            if (com.yy.base.env.l.I() == false) goto L15;
            com.yy.base.logger.m.l("SoloShowConfig", "命中超低端机 level:" + r3 + ",在2d房间不显示进场秀", new Object[0]);
            return true;
        L15:
            if (com.yy.base.g.e > r3) goto L18;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r3 + ",在2d房间不显示进场秀", new Object[0]);
            return true;
        L18:
            mb r5 = lb.a(r1);
            if (r5 == null) goto L29;
            List<String> r6 = r5.n();
            if (r6 == null) goto L29;
            Iterator<T> r7 = r6.iterator();
        L24:
            if (r7.hasNext() == false) goto L29;
            String r8 = (String) r7.next();
            Locale r9 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r9, "ENGLISH");
            String r10 = r8.toLowerCase(r9);
            Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase(locale)");
            String r11 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(r11, "MODEL");
            Intrinsics.checkNotNullExpressionValue(r9, "ENGLISH");
            String r12 = r11.toLowerCase(r9);
            Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase(locale)");
            if (Intrinsics.c(r10, r12) == false) goto L24;
            com.yy.base.logger.m.l("SoloShowConfig", "命中机型 model:" + r11 + ",在2d房间不显示进场秀", new Object[0]);
            return true;
        L29:
            mb r13 = lb.a(r1);
            if (r13 == null) goto L32;
            r4 = r13.h();
        L32:
            if (r4 <= 0) goto L37;
            if (com.yy.base.utils.memory.b.a() >= (1048576 * r4)) goto L37;
            com.yy.base.logger.m.l("SoloShowConfig", "命中低内测 limitMemory:" + r4 + ",在2d房间不显示进场秀", new Object[0]);     // Catch: RemoteException -> L38
            return true;
        L7:
            r3 = 0;
        L37:
            return false;
        }

        public final boolean g() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L15;
            mb r1 = lb.a((lb) r0);
            if (r1 == null) goto L15;
            List<Long> r2 = r1.i();
            if (r2 == null) goto L15;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L15;
            if (((Number) r3.next()).longValue() != com.yy.appbase.account.b.n()) goto L10;
            com.yy.base.logger.m.l("SoloShowConfig", "命中uid,在房间和IM都不显示进场秀", new Object[0]);
            return true;
        L15:
            return false;
        }

        public final boolean h() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOLO_SHOW_CONFIG);
            if ((r0 instanceof lb) == false) goto L18;
            mb r1 = lb.a((lb) r0);
            if (r1 == null) goto L7;
            int r2 = r1.a();
        L9:
            if (r2 != (-1)) goto L15;
            if (com.yy.base.env.l.I() == false) goto L15;
            com.yy.base.logger.m.l("SoloShowConfig", "命中超低端机 level:" + r2 + ",个人页隐藏会自动退出游戏", new Object[0]);
            return true;
        L15:
            if (com.yy.base.g.e > r2) goto L18;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r2 + ",个人页隐藏会自动退出游戏", new Object[0]);
            return true;
        L7:
            r2 = 0;
        L18:
            return false;
        }

        public final boolean j() {
            mb r0 = i();
            if (r0 == null) goto L5;
            int r1 = r0.l();
        L7:
            if (com.yy.base.g.e > r1) goto L10;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r1 + ", 使用静态图片替代me soloshow", new Object[0]);
            return true;
        L10:
            return false;
        L5:
            r1 = -2;
            goto L7
        }

        public final boolean k() {
            mb r0 = i();
            if (r0 == null) goto L5;
            int r1 = r0.m();
        L7:
            if (com.yy.base.g.e > r1) goto L10;
            com.yy.base.logger.m.l("SoloShowConfig", "命中手机等级 level:" + r1 + ", 使用静态图片替代profile soloshow", new Object[0]);
            return true;
        L10:
            return false;
        L5:
            r1 = -2;
            goto L7
        }
    }

    static {
        b = new a(null);
    }

    public lb() {
    }

    public static final /* synthetic */ mb a(lb r0) {
        return r0.a;
    }

    private final void b(String r5) {
        this.a = (mb) com.yy.base.utils.json.a.j(r5, mb.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("SoloShowConfig", "SoloShowConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("SoloShowConfig", "SoloShowConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("SoloShowConfig", "parseConfig error, " + e, new Object[0]);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SOLO_SHOW_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("SoloShowConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        b(r3);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
