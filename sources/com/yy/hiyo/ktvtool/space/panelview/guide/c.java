package com.yy.hiyo.ktvtool.space.panelview.guide;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.ktvtool.space.panelview.guide.a b;

    public static final class a implements com.yy.hiyo.ktvtool.space.panelview.guide.a {
        final /* synthetic */ c a;
        final /* synthetic */ Dialog b;

        a(c r1, Dialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void a() {
            com.yy.yylite.commonbase.hiido.a r0 = c.b(this.a, "20028823");
            if (r0 == null) goto L5;
            com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sing_guide_click");
        L6:
            i.O(r1);
            this.b.dismiss();     // Catch: Exception -> L9
            c.c(this.a).a();     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            e.printStackTrace();
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void onClick() {
            com.yy.yylite.commonbase.hiido.a r0 = c.b(this.a, "20028823");
            if (r0 == null) goto L5;
            com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "sing_button_click");
        L6:
            i.O(r1);
            this.b.dismiss();     // Catch: Exception -> L9
            c.c(this.a).onClick();     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            e.printStackTrace();
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public c(@NotNull String r2, @NotNull com.yy.hiyo.ktvtool.space.panelview.guide.a r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "mListener");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(DialogInterface r0) {
        e(r0);
    }

    public static final /* synthetic */ com.yy.yylite.commonbase.hiido.a b(c r0, String r1) {
        return r0.d(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.space.panelview.guide.a c(c r0) {
        return r0.b;
    }

    private final com.yy.yylite.commonbase.hiido.a d(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    private static final void e(DialogInterface r2) {
        m.l("KtvChooseGuideDialog", "dialog cancel", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.N1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        r5.setCancelable(false);
        r5.setCanceledOnTouchOutside(false);
        r5.setOnCancelListener(new b());
        a r0 = new a(this, r5);
        Window r1 = r5.getWindow();
        if (r1 != null) goto L5;
    L9:
        com.yy.yylite.commonbase.hiido.a r6 = d("20028823");
        if (r6 == null) goto L12;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("function_id", "sing_guide_expose");
    L13:
        i.O(r7);
        return;
    L12:
        r7 = null;
        goto L13
    L5:
        if (Intrinsics.c(this.a, "1") == false) goto L7;
        Context r8 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "dialog.context");
        View r2 = new NoSongGuideView(r8, r0);
    L8:
        r1.setContentView(r2);
        r1.setLayout(-1, -1);
        r1.setDimAmount(0.0f);
        goto L9
    L7:
        Context r9 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "dialog.context");
        r2 = new SingingGuideView(r9, r0);
        goto L8
    }
}
