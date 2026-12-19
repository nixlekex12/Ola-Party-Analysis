package com.duowan.sword.core;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c implements com.duowan.sword.plugin.a {
    private volatile boolean a;

    public c() {
    }

    public static /* synthetic */ void d(String r0, c r1, Function1 r2) {
        e(r0, r1, r2);
    }

    private static final void e(String r16, c r17, Function1 r18) {
        Intrinsics.checkNotNullParameter(r16, "$jsonConfig");
        Intrinsics.checkNotNullParameter(r17, "this$0");
        Intrinsics.checkNotNullParameter(r18, "$callback");
        s.f("Config", "setConfigJson:" + r16, new Object[0]);     // Catch: Exception -> L25
        com.google.gson.m r0 = new com.google.gson.n().a(r16).e();     // Catch: Exception -> L25
        Intrinsics.checkNotNullExpressionValue(r0, "jsonParser.parse(jsonConfig).asJsonObject");     // Catch: Exception -> L25
        boolean r7 = r0.p("enable").a();     // Catch: Exception -> L25
        int r8 = r0.p("downgrade_multiple_low").c();     // Catch: Exception -> L25
        int r9 = r0.p("downgrade_multiple_mid").c();     // Catch: Exception -> L25
        int r10 = r0.p("downgrade_multiple_high").c();     // Catch: Exception -> L25
        com.google.gson.h r1 = r0.p("plugins").d();     // Catch: Exception -> L25
        Intrinsics.checkNotNullExpressionValue(r1, "jsonArray");     // Catch: Exception -> L25
        Iterator<com.google.gson.k> r2 = r1.iterator();     // Catch: Exception -> L25
    L5:
        if (r2.hasNext() == false) goto L12;
        com.google.gson.k r11 = r2.next();     // Catch: Exception -> L25
        String r12 = r11.e().p("name").g();     // Catch: Exception -> L25
        boolean r13 = r11.e().p("enable").a();     // Catch: Exception -> L25
        com.google.gson.k r14 = r11.e().p("sampleRate");     // Catch: Exception -> L25
        com.google.gson.k r5 = r11.e().p("sampleLevel");     // Catch: Exception -> L25
        if (r14 == null) goto L9;
        com.duowan.sword.utils.i.l("sampling_rate_" + r12, r14.b());     // Catch: Exception -> L25
    L9:
        if (r5 == null) goto L11;
        com.duowan.sword.utils.i.n("sampling_level_" + r12, r5.c());     // Catch: Exception -> L25
    L11:
        String r6 = r11.e().toString();     // Catch: Exception -> L25
        Intrinsics.checkNotNullExpressionValue(r6, "it.asJsonObject.toString()");     // Catch: Exception -> L25
        com.duowan.sword.utils.i.r("plugin_config_" + r12, r6);     // Catch: Exception -> L25
        com.duowan.sword.utils.i.t("plugin_enable_" + r12, r13);     // Catch: Exception -> L25
        goto L5
    L12:
        com.duowan.sword.utils.i.t("global_enable", r7);     // Catch: Exception -> L25
        int r3 = t.s;     // Catch: Exception -> L25
        if (r3 != 1) goto L16;
        com.duowan.sword.utils.i.n("machine_multiple", r8);     // Catch: Exception -> L25
    L23:
        r17.a = true;     // Catch: Exception -> L25
        r18.invoke(Boolean.TRUE);     // Catch: Exception -> L25
        return;
    L16:
        if (r3 != 2) goto L18;
        com.duowan.sword.utils.i.n("machine_multiple", r9);     // Catch: Exception -> L25
        goto L23
    L18:
        if (r3 != 3) goto L23;
        com.duowan.sword.utils.i.n("machine_multiple", r10);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        if (t.f() == true) goto L30;
        s.b("Config", "setConfigInner error", new Object[]{e});
        r18.invoke(Boolean.FALSE);
        return;
    L30:
        throw e;
    }

    @Override // com.duowan.sword.plugin.a
    public void a(@NotNull final String r3, @NotNull final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "jsonConfig");
        Intrinsics.checkNotNullParameter(r4, "callback");
        SwordExecutor.a.execute(new b(r3, this, r4));
    }

    @Override // com.duowan.sword.plugin.a
    public boolean b(@NotNull Plugin<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "plugin");
        if (t.f() == false) goto L11;
        if (Intrinsics.c(r3.getName(), "dashboard") == false) goto L7;
        return true;
    L7:
        if (Intrinsics.c(r3.getName(), "java-leak") == false) goto L11;
        return true;
    L11:
        return com.duowan.sword.utils.i.a("plugin_enable_" + r3.getName(), false);
    }

    @Override // com.duowan.sword.plugin.a
    @Nullable
    public String c(@NotNull Plugin<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "plugin");
        return com.duowan.sword.utils.i.j("plugin_config_" + r3.getName(), "");
    }
}
