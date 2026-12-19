package com.yy.hiyo.channel.component.seat.widget;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e implements f {

    @Nullable
    private final a a;

    @Nullable
    private RoundImageView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;
    public Dialog g;

    public interface a {
        void a();

        void b();

        long getUid();
    }

    public static final class b implements t {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if ((!r3.isEmpty()) == false) goto L6;
            e.c(this.a, r3.get(0));
            return;
        }
    }

    public e(@Nullable a r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(e r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(e r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ void c(e r0, UserInfoKS r1) {
        r0.h(r1);
    }

    private final void e() {
        YYTextView r0 = this.d;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new c(this));
    L5:
        YYTextView r1 = this.f;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new d(this));
        return;
    }

    private static final void f(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d().dismiss();
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    private static final void g(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d().dismiss();
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    private final void h(UserInfoKS r4) {
        g.C(this.b, r4.avatar, 70, 70);
        YYTextView r0 = this.c;
        if (r0 == null) goto L7;
        r0.setText(r4.nick);
        return;
    }

    private final void i() {
        a r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.getUid() <= 0) goto L12;
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r1.getUid());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…etUserInfo(this.getUid())");
        if (r2.ver <= 0) goto L9;
        h(r2);
        return;
    L9:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r1.getUid(), new b(this));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final Dialog d() {
        Dialog r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.s2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        Intrinsics.e(r2);
        j(r2);
        r2.setContentView(R.layout.dialog_sit_down_plz_layout);
        r2.setCancelable(false);
        this.b = (RoundImageView) r2.findViewById(R.id.avatarIv);
        this.c = (YYTextView) r2.findViewById(R.id.nickTv);
        this.d = (YYTextView) r2.findViewById(R.id.rejectBtn);
        this.f = (YYTextView) r2.findViewById(R.id.acceptBtn);
        i();
        e();
    }

    public final void j(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }
}
