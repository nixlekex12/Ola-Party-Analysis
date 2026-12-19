package com.yy.hiyo.channel.plugins.party3d.action;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements f {

    @NotNull
    private final b a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.party3d.action.a$a, reason: collision with other inner class name */
    public static final class C1607a implements b {
        final /* synthetic */ a a;
        final /* synthetic */ Dialog b;

        C1607a(a r1, Dialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.action.b
        public void a() {
            com.yy.yylite.commonbase.hiido.a r0 = a.a(this.a, "20028823");
            if (r0 == null) goto L5;
            com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "action_guide_click");
        L6:
            i.O(r1);
            this.b.dismiss();     // Catch: Exception -> L9
            a.b(this.a).a();     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            e.printStackTrace();
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.action.b
        public void onClick() {
            com.yy.yylite.commonbase.hiido.a r0 = a.a(this.a, "20028823");
            if (r0 == null) goto L5;
            com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "action_button_click");
        L6:
            i.O(r1);
            this.b.dismiss();     // Catch: Exception -> L9
            a.b(this.a).onClick();     // Catch: Exception -> L9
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

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "mListener");
        this.a = r2;
    }

    public static final /* synthetic */ com.yy.yylite.commonbase.hiido.a a(a r0, String r1) {
        return r0.c(r1);
    }

    public static final /* synthetic */ b b(a r0) {
        return r0.a;
    }

    private final com.yy.yylite.commonbase.hiido.a c(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.O1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        r5.setCancelable(false);
        r5.setCanceledOnTouchOutside(false);
        Window r0 = r5.getWindow();
        if (r0 == null) goto L5;
        Context r2 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.context");
        r0.setContentView(new ActionGuideView(r2, new C1607a(this, r5)));
        r0.setLayout(-1, -1);
        r0.setDimAmount(0.0f);
    L5:
        com.yy.yylite.commonbase.hiido.a r6 = c("20028823");
        if (r6 == null) goto L8;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("function_id", "action_guide_expose");
    L9:
        i.O(r7);
        return;
    L8:
        r7 = null;
        goto L9
    }
}
