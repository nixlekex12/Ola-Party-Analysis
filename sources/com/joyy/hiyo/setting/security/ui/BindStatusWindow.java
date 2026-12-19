package com.joyy.hiyo.setting.security.ui;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.LoginTypeData;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.login.security.setting.BindItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class BindStatusWindow extends DefaultWindow {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTypeData.values().length];
            r0[LoginTypeData.PHONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public BindStatusWindow(@Nullable Context r3, @Nullable g0 r4, @Nullable String r5) {
        super(r3, r4, "BindStatusWindow_" + r5);
        setBackgroundColor(-1);
    }

    private final void setOtherBindView(BindItem r5) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        OtherBindStatusView r0 = new OtherBindStatusView(r1, null, 2, null);
        r0.setData(r5);
        getBaseLayer().addView(r0);
    }

    private final void setPhoneBindView(BindItem r5) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        PhoneBindStatusView r0 = new PhoneBindStatusView(r1, null, 2, null);
        r0.setData(r5);
        getBaseLayer().addView(r0);
    }

    public final void setData(@NotNull BindItem r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        LoginTypeData r0 = r3.getType();
        if (a.a[r0.ordinal()] != 1) goto L5;
        setPhoneBindView(r3);
        return;
    L5:
        setOtherBindView(r3);
    }
}
