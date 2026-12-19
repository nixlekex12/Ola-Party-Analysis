package com.joyy.hiyo.setting.security.password.ui;

import android.content.Context;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.Question;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import com.joyy.hiyo.setting.security.password.ui.setpassword.SecurityQuestionPage;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class FindPasswordVerifyQuestionWindow extends BasePasswordWindow {
    public FindPasswordVerifyQuestionWindow() {
        super("FindPasswordVerifyQuestion", null, null, null, 14, null);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        final SecurityQuestionPage r0 = new SecurityQuestionPage(r1, null, 2, null);
        r0.setDoneBtn(true);
        r0.setHelpCenterVisible(true);
        String r2 = x0.k(R.string.account_security_security_find_pwd_tips);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.accou…y_security_find_pwd_tips)");
        r0.setTopTips(r2);
        r0.setOnNextClick(new AnonymousClass1(this));
        r0.setBtnEnable(AnonymousClass2.INSTANCE);
        getBaseLayer().addView(r0);
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).u7(new AnonymousClass3(r0));
    }

    public static final /* synthetic */ void Cc(FindPasswordVerifyQuestionWindow r0, List r1) {
        r0.Ec(r1);
    }

    private final void Ec(List<Question> r4) {
        ((ISecurityPasswordService) ServiceManagerProxy.getService(ISecurityPasswordService.class)).jN(r4, new FindPasswordVerifyQuestionWindow$verifyQuestion$1(this), FindPasswordVerifyQuestionWindow$verifyQuestion$2.INSTANCE);
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.joyy.hiyo.setting.a.b("securityquestion_verify_pg_show", null, 2, null);
    }
}
