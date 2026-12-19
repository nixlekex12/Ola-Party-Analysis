package com.yy.appbase.permission.helper;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class PermissionGuideDialog implements com.yy.framework.core.ui.dialog.frame.f {
    private YYImageView a;
    private RoundImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private int g;
    private d h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PermissionTipFromType {
    }

    class a implements View.OnClickListener {
        final /* synthetic */ PermissionGuideDialog a;

        a(PermissionGuideDialog r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (PermissionGuideDialog.c(this.a) == null) goto L6;
            PermissionGuideDialog.c(this.a).b();
        L6:
            if (PermissionGuideDialog.d(this.a) != 0) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_delete_click").p("click_source", String.valueOf(1)));
            return;
        }
    }

    class b implements DialogInterface.OnCancelListener {
        final /* synthetic */ PermissionGuideDialog a;

        b(PermissionGuideDialog r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r3) {
            if (PermissionGuideDialog.c(this.a) == null) goto L6;
            PermissionGuideDialog.c(this.a).b();
        L6:
            if (PermissionGuideDialog.d(this.a) != 0) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_delete_click").p("click_source", String.valueOf(1)));
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ PermissionGuideDialog a;

        c(PermissionGuideDialog r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (PermissionGuideDialog.c(this.a) == null) goto L6;
            PermissionGuideDialog.c(this.a).a();
        L6:
            if (PermissionGuideDialog.d(this.a) != 0) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_click").p("click_source", String.valueOf(1)));
            return;
        }
    }

    public interface d {
        void a();

        void b();
    }

    public PermissionGuideDialog(int r1, d r2) {
        this.g = r1;
        this.h = r2;
    }

    public static /* synthetic */ void a(PermissionGuideDialog r0, Spannable r1) {
        r0.f(r1);
    }

    public static /* synthetic */ void b(PermissionGuideDialog r0) {
        r0.e();
    }

    static /* synthetic */ d c(PermissionGuideDialog r0) {
        return r0.h;
    }

    static /* synthetic */ int d(PermissionGuideDialog r0) {
        return r0.g;
    }

    private /* synthetic */ void e() {
        d r0 = this.h;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        if (this.g != 0) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_delete_click").p("click_source", String.valueOf(1)));
        return;
    }

    private /* synthetic */ void f(Spannable r2) {
        YYTextView r0 = this.f;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.setText(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void g(String r2) {
        YYTextView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.n;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        Window r0 = r6.getWindow();
        r6.setCanceledOnTouchOutside(false);
        r6.setCancelable(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_dialog_permission_guide);
        this.a = (YYImageView) r0.findViewById(R.id.iv_close);
        this.b = (RoundImageView) r0.findViewById(R.id.iv_icon);
        this.c = (YYTextView) r0.findViewById(R.id.tv_tip);
        this.d = (YYTextView) r0.findViewById(R.id.tv_permission_agree);
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.tv_no_ask_again);
        this.f = r2;
        r2.setMovementMethod(LinkMovementMethod.getInstance());
        ChainSpan.L().e().append(x0.k(R.string.title_permisson_no_ask_again)).f(true, com.yy.base.utils.i.e("#185EFF"), new com.yy.appbase.permission.helper.b(this)).g().y(new com.yy.appbase.permission.helper.c(this)).build();
        this.a.setOnClickListener(new a(this));
        r6.setOnCancelListener(new b(this));
        this.d.setOnClickListener(new c(this));
        int r7 = this.g;
        if (r7 != 1) goto L9;
        this.b.setImageResource(R.drawable.permission_guide_dialog_location);
        YYTextView r8 = this.c;
        int r1 = R.string.permission_location_access_illustate;
    L8:
        r8.setText(r1);
    L28:
        r0.setWindowAnimations(R.style.DialogAnimationTopBottom);     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        m.e("PermissionGuideDialog", e);
        if (com.yy.base.g.f == true) goto L27;
        return;
    L27:
        throw e;
    L9:
        if (r7 != 0) goto L12;
        this.b.setImageResource(R.drawable.permission_guide_dialog_contact);
        r8 = this.c;
        r1 = R.string.contact_pemission_access_illustate;
        goto L8
    L12:
        if (r7 != 2) goto L15;
        this.b.setImageResource(R.drawable.icon_gang_up_guide);
        this.c.setText(R.string.tips_no_link);
        r8 = this.d;
        r1 = R.string.tips_no_link_detail;
        goto L8
    L15:
        if (r7 != 3) goto L18;
        this.b.setImageResource(R.drawable.icon_gang_up_permission);
        r8 = this.c;
        r1 = R.string.tips_no_alter_window_permission;
        goto L8
    L18:
        if (r7 != 4) goto L28;
        this.b.setImageResource(R.drawable.icon_gang_up_permission);
        r8 = this.c;
        r1 = R.string.tips_package_user_states_permission;
        goto L8
    }
}
