package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.hiyo.apm.SwordBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public h8() {
    }

    public static /* synthetic */ void a(String r0) {
        c(r0);
    }

    public static /* synthetic */ void b(SVGAData r0) {
        d(r0);
    }

    private static final void c(String r1) {
        final SVGAData r2 = (SVGAData) com.yy.base.utils.json.a.j(r1, SVGAData.class);
        if (r2 == null) goto L6;
        com.yy.base.taskexecutor.u.W(new g8(r2));
        return;
    }

    private static final void d(SVGAData r3) {
        com.yy.base.logger.m.l("NewSVGAConfig", "updateImmediately", new Object[0]);
        SwordBridge.updateSVGAConfig(r3);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.NEW_SVGA_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable final String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L6;
        com.yy.base.taskexecutor.u.A().execute(new f8(r3));
        return;
    }
}
