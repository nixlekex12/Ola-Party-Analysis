package com.yy.hiyo.wallet.floatplay.handler;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.floatplay.StartPlayResultCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b<T> {
        void a(T r1);

        void z();
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.floatplay.handler.c$c, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2478c implements h0 {
        final /* synthetic */ b<com.yy.hiyo.wallet.base.floatplay.f> a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b;
        final /* synthetic */ List<f> c;

        /* JADX WARN: Multi-variable type inference failed */
        C2478c(b<com.yy.hiyo.wallet.base.floatplay.f> r1, com.yy.framework.core.ui.dialog.frame.h r2, List<? extends f> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.a(new com.yy.hiyo.wallet.base.floatplay.f(StartPlayResultCode.CONFLICT, "config"));
            this.b.a();
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            Iterator<T> r0 = this.c.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            f r1 = (f) r0.next();
            m.l("FloatPlayFilter", "filter stop play: %s", new Object[]{r1});
            r1.a();
            goto L4
        L6:
            this.a.z();
            this.b.a();
        }
    }

    static {
        a = new a(null);
    }

    public c() {
    }

    private final void b(Context r9, List<? extends f> r10, b<com.yy.hiyo.wallet.base.floatplay.f> r11) {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r9);
        r0.x(new f0(x0.k(R.string.tips_game_float_change), x0.k(R.string.contact_dialog_ok), x0.k(R.string.contact_dialog_cancel), true, false, new C2478c(r11, r0, r10)));
    }

    public final void a(@NotNull List<? extends f> r2, @NotNull com.yy.hiyo.wallet.base.floatplay.a r3, @NotNull Context r4, @NotNull b<com.yy.hiyo.wallet.base.floatplay.f> r5) {
        Intrinsics.checkNotNullParameter(r2, "playList");
        Intrinsics.checkNotNullParameter(r3, "intentParam");
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (r2.isEmpty() == false) goto L6;
        r5.z();
        return;
    L6:
        b(r4, r2, r5);
    }
}
