package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.AccountClaimResult;
import net.ihago.ymicro.srv.uaasadmin.QueryAccountClaimResp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindStatusWindow extends BaseLoginWindow {

    @NotNull
    private final com.yy.hiyo.login.databinding.r b;

    @NotNull
    private final List<com.yy.hiyo.login.bean.b> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a implements a1.a {
        final /* synthetic */ ChangeBindStatusWindow a;

        a(ChangeBindStatusWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.changebind.a1.a
        public boolean a(int r3) {
            if (r3 != (ChangeBindStatusWindow.Jc(this.a).size() - 1)) goto L7;
            return false;
        L7:
            return true;
        }
    }

    public ChangeBindStatusWindow(@NotNull String r11, @NotNull String r12, @NotNull QueryAccountClaimResp r13) {
        Intrinsics.checkNotNullParameter(r11, "workId");
        Intrinsics.checkNotNullParameter(r12, "phone");
        Intrinsics.checkNotNullParameter(r13, "resp");
        super("LOGIN_CHANGE_BIND_STATUS", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.login.databinding.r r0 = com.yy.hiyo.login.databinding.r.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…ndStatusBinding::inflate)");
        this.b = r0;
        ArrayList r4 = new ArrayList();
        this.c = r4;
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f(r4);
        this.d = r7;
        r0.i.setNavOnClickListener(new n());
        AccountClaimResult r8 = r13.claim_result;
        r7.w(com.yy.hiyo.login.bean.b.class, b.f.a());
        r0.h.setText(com.yy.base.utils.x0.l(R.string.login_claim_title, new Object[]{r11}));
        YYTextView r14 = r0.g;
        Object[] r9 = new Object[1];
        String r10 = r8.evidence.old_mobile;
        Intrinsics.checkNotNullExpressionValue(r10, "data.evidence.old_mobile");
        if (r10.length() > 0) goto L19;
        r3 = false;
    L19:
        if (r3 == false) goto L21;
        int r15 = R.string.login_change_bind_phone;
    L22:
        r9[0] = com.yy.base.utils.x0.k(r15);
        r14.setText(com.yy.base.utils.x0.l(R.string.login_claim_sub_title, r9));
        r0.f.setAdapter(r7);
        r0.f.addItemDecoration(new a1(new a(this)));
        r0.b.setOnClickListener(new o());
        Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.DATA);
        r4.addAll(com.yy.hiyo.login.bean.c.b(r8, r12, String.valueOf(r13.vid)));
        r7.notifyDataSetChanged();
        t.b(t.a, "progress_result_exposure", null, 2, null);
        return;
    L21:
        r15 = R.string.login_change_bind_others;
        goto L22
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r16 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        if (r1 == null) goto L13;
        boolean r17 = true;
    L14:
        r0 = com.yy.hiyo.login.databinding.r.c(r16, r1, r17);
        goto L15
    L13:
        r17 = false;
        goto L14
    }

    public static /* synthetic */ void Cc(View r0) {
        Ic(r0);
    }

    public static /* synthetic */ void Ec(View r0) {
        Fc(r0);
    }

    private static final void Fc(View r0) {
        ((x) ServiceManagerProxy.getService(x.class)).LE();
    }

    private static final void Ic(View r0) {
        ((x) ServiceManagerProxy.getService(x.class)).LE();
    }

    public static final /* synthetic */ List Jc(ChangeBindStatusWindow r0) {
        return r0.c;
    }
}
