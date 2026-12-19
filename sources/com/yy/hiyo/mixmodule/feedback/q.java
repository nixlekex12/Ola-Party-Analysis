package com.yy.hiyo.mixmodule.feedback;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.x3;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.framework.core.v;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.titlebar.WebTitleButton;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class q extends com.yy.framework.core.k {

    @NotNull
    private final View.OnClickListener a;

    public q(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.a = new p();
    }

    public static /* synthetic */ void tO(View r0) {
        yO(r0);
    }

    private final void uO(Message r10, String r11) {
        String r0 = d1.p("key_customer_service_url" + com.yy.appbase.account.b.n(), "");
        if (TextUtils.isEmpty(r0) == true) goto L6;
        com.yy.base.logger.m.l("FeedbackWrap", "newsUrl: %s", new Object[]{r0});
        d1.y("key_customer_service_url" + com.yy.appbase.account.b.n(), "");
    L6:
        if (TextUtils.isEmpty(r11) == false) goto L9;
        r11 = UriProvider.I();
    L9:
        HashMap r1 = new HashMap();
        Integer r2 = Integer.valueOf(r10.arg1);
        if (r2.intValue() <= 0) goto L12;
        boolean r3 = true;
    L13:
        if (r3 == true) goto L16;
        r2 = null;
    L16:
        if (r2 == null) goto L18;
        r2.intValue();
        r1.put("fbType", "" + r10.arg1);
    L18:
        Bundle r4 = r10.peekData();
        if (r4 != null) goto L21;
    L23:
        String r12 = t1.b(r11, r1);
        if (r10.arg1 != 12) goto L26;
        HashMap r13 = new HashMap();
        r13.put("openModal", "4.11");
        r12 = t1.b(r12, r13);
    L26:
        WebEnvSettings r14 = new WebEnvSettings();
        r14.url = r12;
        r14.disablePullRefresh = false;
        r14.useYYJsInterface = true;
        if (wO(r12) == false) goto L29;
        WebTitleButton r15 = new WebTitleButton();
        r15.iconType = 1;
        r15.iconResId = R.drawable.icon_customer_feedback;
        r15.setOnClickListener(this.a);
        r14.rightButton = r15;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "help_center_feedback_click"));
    L29:
        com.yy.base.logger.m.l("FeedbackWrap", "jumpUrl:" + r14.url, new Object[0]);
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L35;
        h0 r17 = (h0) r16.U(h0.class);
        if (r17 == null) goto L36;
        r17.loadUrl(r14);
        return;
    L36:
        return;
    L35:
        return;
    L21:
        if (r4.containsKey("feedback_content") == false) goto L23;
        String r5 = r4.getString("feedback_content", "");
        Intrinsics.checkNotNullExpressionValue(r5, "it.getString(AppbaseContant.FEEDBACK_CONTENT, \"\")");
        r1.put("fbInfo", r5);
        goto L23
    L12:
        r3 = false;
        goto L13
    }

    private final void vO(Message r2) {
        Message r3 = Message.obtain(r2);
        r3.what = com.yy.hiyo.mixmodule.base.b.i;
        v.r().v(r3);
    }

    private final boolean wO(String r5) {
        if (kotlin.text.h.U(r5, "fbbtn=1", false, 2, null) == false) goto L6;
        return true;
    L6:
        return false;
    }

    private final void xO(Message r5) {
        Bundle r0 = r5.peekData();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        vO(r5);
        return;
    L11:
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.FEEDBACK_ENTRY_SWITCH);
        Object[] r4 = new Object[1];
        if (r3 == null) goto L15;
        r1 = false;
    L15:
        r4[0] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("FeedbackWrap", "jumpHelpCenterOrFeedback config == null: %b", r4);
        if ((r3 instanceof x3) == false) goto L21;
        if (((x3) r3).b(com.yy.appbase.account.b.v()) == true) goto L22;
    L23:
        vO(r5);
        return;
    L22:
        uO(r5, "");
        return;
    L21:
        if (x3.a(com.yy.appbase.account.b.v()) == false) goto L23;
    L5:
        if (r0.containsKey("reportBug") != true) goto L7;
        r2 = true;
        goto L8
    }

    private static final void yO(View r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023807").p("function_id", "help_center_feedback_click"));
        v.r().c(com.yy.hiyo.mixmodule.base.b.i, -1, 10);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.mixmodule.base.b.g) goto L10;
        xO(r3);
    L8:
        sendMessage(com.yy.hiyo.mixmodule.base.b.k);
        return;
    L10:
        if (r0 != com.yy.hiyo.mixmodule.base.b.h) goto L13;
        uO(r3, r3.getData().getString("jump_url"));
        goto L8
    }
}
