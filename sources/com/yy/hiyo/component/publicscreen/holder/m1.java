package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyUpgradeMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeImageView;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends d<FamilyUpgradeMsg> {

    @NotNull
    private final View r;
    private final boolean s;

    @NotNull
    private String t;

    @Nullable
    private com.yy.hiyo.mvp.base.x u;

    @NotNull
    private final String v;

    @Nullable
    private final YYThemeTextView w;

    @Nullable
    private final YYThemeImageView x;

    @Nullable
    private final YYThemeImageView y;

    @Nullable
    private final YYThemeTextView z;

    public m1(@NotNull View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "rootView");
        super(r3, false);
        this.r = r3;
        this.s = r4;
        this.t = "";
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        this.v = r5;
        YYThemeTextView r6 = (YYThemeTextView) r3.findViewById(R.id.msg_view_family_credits);
        this.w = r6;
        YYThemeImageView r0 = (YYThemeImageView) r3.findViewById(R.id.msg_enter);
        this.x = r0;
        this.y = (YYThemeImageView) r3.findViewById(R.id.msg_icon);
        this.z = (YYThemeTextView) r3.findViewById(R.id.msg_title);
        if (r6 == null) goto L9;
        r6.setOnClickListener(new j1(this));
    L9:
        if (r0 == null) goto L12;
        r0.setOnClickListener(new k1(this));
        return;
    L12:
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public static /* synthetic */ void e0(m1 r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void f0(m1 r0, FamilyLvConf r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void g0(m1 r0, View r1) {
        h0(r0, r1);
    }

    private static final void h0(m1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    private static final void i0(m1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    private static final void k0(m1 r5, FamilyLvConf r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        YYThemeImageView r0 = r5.y;
        String r1 = null;
        if (r6 == null) goto L5;
        String r2 = r6.icon;
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        com.yy.base.imageloader.g.Q(r0, r2);
        YYThemeTextView r7 = r5.z;
        if (r7 == null) goto L20;
        Object[] r4 = new Object[1];
        if (r6 == null) goto L15;
        r1 = r6.name;
    L15:
        if (r1 == null) goto L18;
        r3 = r1;
    L18:
        r4[0] = r3;
        r7.setText(com.yy.base.utils.x0.l(R.string.title_family_upgrade_msg, r4));
        return;
    L20:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void l0() {
        com.yy.hiyo.mvp.base.x r0 = new com.yy.hiyo.mvp.base.x("FamilyUpgradeHolder");
        r0.E0(Lifecycle.Event.ON_START);
        r0.E0(Lifecycle.Event.ON_RESUME);
        this.u = r0;
    }

    private final LiveData<FamilyLvConf> m0(int r3) {
        androidx.lifecycle.t r0 = new androidx.lifecycle.t();
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r1 != null) goto L7;
        r0.q(null);
        return r0;
    L7:
        return r1.E3().wf(r3);
    }

    private final void n0() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.V(this.t);
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_upgrade_message_click").p("pg_location", this.v));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        j0((FamilyUpgradeMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        com.yy.hiyo.mvp.base.x r0 = this.u;
        if (r0 == null) goto L5;
        r0.E0(Lifecycle.Event.ON_DESTROY);
    L5:
        this.u = null;
    }

    public void j0(@NotNull FamilyUpgradeMsg r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "newData");
        super.A(r2, r3);
        if (this.u != null) goto L5;
        l0();
    L5:
        this.t = r2.getFamilyId();
        com.yy.hiyo.mvp.base.x r4 = this.u;
        if (r4 == null) goto L8;
        m0(r2.getFamilyLevel()).j(r4, new l1(this));
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_upgrade_message_show").p("pg_location", this.v));
    }
}
