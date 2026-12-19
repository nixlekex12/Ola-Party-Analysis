package com.yy.hiyo.newhome.homgdialog.birthupdate;

import android.app.Dialog;
import android.content.Context;
import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    @NotNull
    public static final C2193a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.birthupdate.a$a, reason: collision with other inner class name */
    public static final class C2193a {
        private C2193a() {
        }

        public /* synthetic */ C2193a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull h r3) {
            Intrinsics.checkNotNullParameter(r3, "dialogManager");
            d1.u("key_show_birth_dialog", true);
            r3.x(new a());
        }
    }

    public static final class b implements BirthUpdatePage.c {
        final /* synthetic */ Dialog a;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.birthupdate.a$b$a, reason: collision with other inner class name */
        public static final class C2194a implements v {
            final /* synthetic */ Dialog a;
            final /* synthetic */ String b;

            C2194a(Dialog r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.callback.v
            public void a(@Nullable String r3, long r4) {
                m.d("BirthUpdateDialog", "uploadUserInfo failed " + this.b + ", " + r4 + ", " + r3, new Object[0]);
            }

            @Override // com.yy.appbase.service.callback.v
            public void b(@NotNull UserInfoKS r2) {
                Intrinsics.checkNotNullParameter(r2, "userInfo");
                this.a.dismiss();
                d1.u("key_show_birth_dialog", false);
            }
        }

        b(Dialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.newhome.homgdialog.birthupdate.BirthUpdatePage.c
        public void a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "birthday");
            ((g0) ServiceManagerProxy.getService(g0.class)).ar(new UserInfo.Builder().birthday("1").build(), new UserInfo.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).birthday(r6).build(), new C2194a(this.a, r6));
        }
    }

    static {
        a = new C2193a(null);
    }

    public a() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.o1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        BirthUpdatePage r6 = new BirthUpdatePage(r1, null, 0, 6, null);
        r8.setContentView(r6);
        r8.setCancelable(false);
        r8.setCanceledOnTouchOutside(false);
        r6.setBirthCallback(new b(r8));
    }
}
