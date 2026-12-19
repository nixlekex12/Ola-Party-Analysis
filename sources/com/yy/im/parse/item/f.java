package com.yy.im.parse.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<com.yy.im.model.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.im.databinding.g b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.parse.item.f$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2624a extends BaseItemBinder<com.yy.im.model.a, f> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2624a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected f q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = this.b.getContext();
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.im.databinding.g r8 = com.yy.im.databinding.g.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(context.c…iceLoginBinding::inflate)");
                return new f(r8);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.im.databinding.g.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, f> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2624a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public f(@NotNull com.yy.im.databinding.g r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    public static /* synthetic */ void s(View r0) {
        u(r0);
    }

    private final String t(int r4) {
        int r1 = R.string.login_other_ways;
        if (r4 != 1) goto L5;
    L30:
        r1 = R.string.line;
    L31:
        String r5 = com.yy.base.utils.x0.k(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(strId)");
        return r5;
    L5:
        if (r4 != 2) goto L7;
        r1 = R.string.share_platform_whatsapp;
        goto L31
    L7:
        if (r4 != 3) goto L9;
        r1 = R.string.share_platform_instagram;
        goto L31
    L9:
        if (r4 != 14) goto L11;
        r1 = R.string.snapchat;
        goto L31
    L11:
        if (r4 != 19) goto L13;
        r1 = R.string.login_huawei;
        goto L31
    L13:
        if (r4 != 21) goto L15;
        r1 = R.string.phone_number;
        goto L31
    L15:
        if (r4 != 31) goto L17;
        r1 = R.string.login_tiktok;
        goto L31
    L17:
        if (r4 == 102) goto L31;
        switch(r4) {
            case 5: goto L23;
            case 6: goto L22;
            case 7: goto L30;
            case 8: goto L21;
            case 9: goto L20;
            default: goto L31;
        };
    L20:
        r1 = R.string.share_platform_zalo;
        goto L31
    L21:
        r1 = R.string.vk;
        goto L31
    L22:
        r1 = R.string.login_google_btn;
        goto L31
    L23:
        r1 = R.string.fb;
        goto L31
    }

    private static final void u(View r0) {
        ((com.yy.hiyo.login.security.setting.f) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.f.class)).id();
    }

    /* JADX INFO: renamed from: setData, reason: avoid collision after fix types in other method */
    public void setData2(@NotNull com.yy.im.model.a r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
        super.setData(r13);
        com.yy.base.logger.m.l("LoginNewDeviceMsg", "setData " + r13, new Object[0]);
        g r14 = (g) com.yy.base.utils.json.a.j(r13.a.getExtra(), g.class);
        if (r14 != null) goto L5;
        r14 = new g(null, null, null, null, 0, 0, 63, null);
    L5:
        this.b.c.setText(com.yy.base.utils.x0.l(R.string.im_device_login_time, new Object[]{com.yy.base.utils.d.a.b(new Date(r14.c() * 1000), "yyyyMMdd HHmm")}));
        this.b.d.setText(com.yy.base.utils.x0.l(R.string.im_device_login_type, new Object[]{t(r14.b())}));
        this.b.b().setOnClickListener(new e());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.im.model.a r1) {
        setData2(r1);
    }
}
