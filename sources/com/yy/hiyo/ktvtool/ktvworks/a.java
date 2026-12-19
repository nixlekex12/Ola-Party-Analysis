package com.yy.hiyo.ktvtool.ktvworks;

import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.ktvtool.model.record.l;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.bbs.srv.mgr.KTVDraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C1985a b = null;

    @NotNull
    private final t<List<KTVDraft>> a;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.ktvworks.a$a, reason: collision with other inner class name */
    public static final class C1985a {
        private C1985a() {
        }

        public /* synthetic */ C1985a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.b<List<? extends KTVDraft>, String> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(String r1) {
            b(r1);
        }

        public void b(@Nullable String r3) {
            m.l("KtvWorksVM", "getKtvWorksList error: " + r3, new Object[0]);
        }

        public void c(@Nullable List<KTVDraft> r4) {
            m.l("KtvWorksVM", "getKtvWorksList success " + r4, new Object[0]);
            if (r4 == null) goto L6;
            a.a(this.a).q(r4);
            return;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends KTVDraft> r1) {
            c(r1);
        }
    }

    static {
        b = new C1985a(null);
    }

    public a() {
        this.a = new t();
    }

    public static final /* synthetic */ t a(a r0) {
        return r0.a;
    }

    public final void b() {
        l.a.o(new b(this));
    }

    @NotNull
    public final t<List<KTVDraft>> c() {
        return this.a;
    }
}
