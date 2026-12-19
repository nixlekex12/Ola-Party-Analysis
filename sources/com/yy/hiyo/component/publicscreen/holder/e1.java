package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCommonClickMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeImageView;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends d<FamilyCommonClickMsg> {

    @NotNull
    private static final a z = null;

    @NotNull
    private final View r;
    private final boolean s;

    @Nullable
    private String t;

    @Nullable
    private String u;

    @Nullable
    private final YYThemeTextView v;

    @Nullable
    private final YYThemeTextView w;

    @Nullable
    private final YYThemeTextView x;

    @Nullable
    private final YYThemeImageView y;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public e1(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        super(r2, false);
        this.r = r2;
        this.s = r3;
        YYThemeTextView r4 = (YYThemeTextView) r2.findViewById(R.id.mTvJumpBtn);
        this.v = r4;
        this.w = (YYThemeTextView) r2.findViewById(R.id.mTvTitle);
        this.x = (YYThemeTextView) r2.findViewById(R.id.mTvDesc);
        this.y = (YYThemeImageView) r2.findViewById(R.id.mIvIcon);
        if (r4 == null) goto L6;
        r4.setOnClickListener(new d1(this));
        return;
    }

    public static /* synthetic */ void e0(e1 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(e1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i0();
        r0.j0("embedded_message_type_click");
    }

    private final void h0(String r2) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r2;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
    }

    private final void i0() {
        String r0 = this.t;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L13;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(this.t);
        return;
    L13:
        String r3 = this.u;
        if (r3 != null) goto L16;
    L21:
        r1 = false;
    L22:
        if (r1 == false) goto L26;
        h0(this.u);
        return;
    L26:
        return;
    L16:
        if (r3.length() <= 0) goto L18;
        boolean r4 = true;
    L19:
        if (r4 != true) goto L21;
    L18:
        r4 = false;
        goto L19
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 != true) goto L10;
        r2 = true;
        goto L11
    L7:
        r5 = false;
        goto L8
    }

    private final void j0(String r4) {
        if (this.s == false) goto L5;
        String r0 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086793").p("function_id", r4).p("pg_location", r0).p("message_id", E().getMsgId()));
        return;
    L5:
        r0 = "3";
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((FamilyCommonClickMsg) r1, r2);
    }

    public void g0(@Nullable FamilyCommonClickMsg r3, int r4) {
        super.A(r3, r4);
        String r5 = null;
        if (r3 == null) goto L5;
        String r0 = r3.getJumpUri();
    L6:
        this.t = r0;
        if (r3 == null) goto L9;
        String r1 = r3.getJumpUrl();
    L10:
        this.u = r1;
        YYThemeTextView r2 = this.v;
        if (r2 == null) goto L17;
        if (r3 == null) goto L15;
        String r6 = r3.getJumpText();
    L16:
        r2.setText(r6);
        goto L17
    L15:
        r6 = null;
    L17:
        YYThemeTextView r7 = this.w;
        if (r7 == null) goto L24;
        if (r3 == null) goto L22;
        String r8 = r3.getTitle();
    L23:
        r7.setText(r8);
        goto L24
    L22:
        r8 = null;
    L24:
        YYThemeTextView r9 = this.x;
        if (r9 == null) goto L31;
        if (r3 == null) goto L29;
        String r10 = r3.getDesc();
    L30:
        r9.setText(r10);
        goto L31
    L29:
        r10 = null;
    L31:
        YYThemeImageView r11 = this.y;
        StringBuilder r12 = new StringBuilder();
        if (r3 == null) goto L34;
        r5 = r3.getIcon();
    L34:
        r12.append(r5);
        r12.append(com.yy.base.utils.x1.r());
        com.yy.base.imageloader.g.Q(r11, r12.toString());
        j0("embedded_message_type_show");
        return;
    L9:
        r1 = null;
        goto L10
    L5:
        r0 = null;
        goto L6
    }
}
