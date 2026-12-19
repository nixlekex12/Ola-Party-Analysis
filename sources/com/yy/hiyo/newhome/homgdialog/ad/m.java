package com.yy.hiyo.newhome.homgdialog.ad;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class m extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final n a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private SVGAImageView c;

    @Nullable
    private View d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public m(@NotNull Context r2, @NotNull n r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "popupInfo");
        super(r2, R.style.Dialog_Trans_Fullscreen);
        this.a = r3;
        s(this);
    }

    private final void B(n r7, String r8) {
        com.yy.base.logger.m.l("PopupDialog", "setCover path: %s, item: %s", new Object[]{r8, r7});
        if (r7.a() != 3) goto L14;
        RecycleImageView r9 = this.b;
        if (r9 == null) goto L8;
        r9.setVisibility(8);
    L8:
        SVGAImageView r10 = this.c;
        if (r10 == null) goto L12;
        r10.setVisibility(0);
    L12:
        com.yy.framework.core.ui.svga.i.m(this.c, r8, true);
        return;
    L14:
        if (r7.a() != 2) goto L24;
        RecycleImageView r11 = this.b;
        if (r11 == null) goto L19;
        r11.setVisibility(0);
    L19:
        SVGAImageView r12 = this.c;
        if (r12 == null) goto L23;
        r12.setVisibility(8);
    L23:
        com.yy.base.imageloader.g.s0(this.b, r8).g(true).d(true).m();
        return;
    L24:
        RecycleImageView r13 = this.b;
        if (r13 == null) goto L28;
        r13.setVisibility(0);
    L28:
        SVGAImageView r14 = this.c;
        if (r14 == null) goto L32;
        r14.setVisibility(8);
    L32:
        com.yy.base.imageloader.g.Q(this.b, r8 + x1.q(275, 340));
    }

    public static /* synthetic */ void p(Dialog r0, m r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void r(Dialog r0, View r1) {
        z(r0, r1);
    }

    private static final void v(Dialog r0, m r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        if (r1.a.c().length() <= 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L9;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r1.a.c());
        return;
    L9:
        return;
    L5:
        r3 = false;
        goto L6
    }

    private static final void z(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    public final void s(@NotNull final Dialog r12) {
        Intrinsics.checkNotNullParameter(r12, "dialog");
        View r0 = View.inflate(r12.getContext(), R.layout.layout_home_ad_dialog, null);
        r12.setContentView(r0, new ViewGroup.LayoutParams(-1, -1));
        this.b = (RecycleImageView) r12.findViewById(R.id.riv_cover);
        this.d = r12.findViewById(R.id.iv_close);
        this.c = (SVGAImageView) r12.findViewById(R.id.cover_svga);
        RecycleImageView r1 = this.b;
        if (r1 == null) goto L5;
        r1.l(false);
    L5:
        View r2 = this.d;
        if (r2 == null) goto L8;
        r2.setVisibility(0);
    L8:
        r0.setBackgroundColor(Color.parseColor("#4d000000"));
        View.OnClickListener r3 = new k(r12, this);
        RecycleImageView r4 = this.b;
        if (r4 == null) goto L11;
        r4.setOnClickListener(r3);
    L11:
        SVGAImageView r5 = this.c;
        if (r5 == null) goto L14;
        r5.setOnClickListener(r3);
    L14:
        View.OnClickListener r6 = new l(r12);
        setCanceledOnTouchOutside(true);
        r0.setOnClickListener(r6);
        View r7 = this.d;
        if (r7 == null) goto L17;
        r7.setOnClickListener(r6);
    L17:
        r12.setCancelable(true);
        String r13 = this.a.b();
        com.yy.base.logger.m.l("PopupDialog", "show item: %s", new Object[]{this.a});
        new com.yy.appbase.resource.file.e(r13, "", null, -1, null);
        B(this.a, r13);
    }
}
