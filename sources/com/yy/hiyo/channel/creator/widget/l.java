package com.yy.hiyo.channel.creator.widget;

import android.app.Dialog;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.u;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class l implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a h = null;

    @NotNull
    private final String a;
    private final long b;
    public Dialog c;
    public RoundImageView d;
    public YYTextView f;
    public YYTextView g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("OtherOnMicDialog", "onUISuccess", new Object[0]);
            if ((!r5.isEmpty()) == false) goto L6;
            l.b(this.a, r5.get(0));
            return;
        }
    }

    static {
        h = new a(null);
    }

    public l(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "mCid");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(l r0, View r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ void b(l r0, UserInfoKS r1) {
        r0.p(r1);
    }

    private final void c(String r12) {
        if (TextUtils.isEmpty(r12) == true) goto L8;
        SpannableString r0 = new SpannableString(x0.l(R.string.room_has_host_tips, new Object[]{r12}));
        String r5 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "spanContent.toString()");
        Intrinsics.e(r12);
        int r4 = kotlin.text.h.h0(r5, r12, 0, false, 6, null);
        if (r4 < 0) goto L8;
        r0.setSpan(new ForegroundColorSpan(x0.b(R.color.color_ffc102)), r4, r12.length() + r4, 17);
        h().setText(r0);
        return;
    L8:
        h().setText(x0.l(R.string.room_has_host_tips, new Object[]{r12}));
    }

    private final void d() {
        EntryInfo r0 = new EntryInfo(FirstEntType.CREATE_CHANNEL, "1", "1");
        EnterParam r1 = EnterParam.of(this.a).Z(EnterParam.e.z).a0(r0).V();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        r2.obj = r1;
        v.r().v(r2);
        Dialog r3 = g();
        if (r3 == null) goto L5;
        r3.dismiss();
    L5:
        RoomTrack.INSTANCE.otherOnMyMicClickEnterReport();
    }

    private final void i() {
        f().setOnClickListener(new k(this));
    }

    private static final void j(l r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d();
    }

    private final void k() {
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.b);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…        .getUserInfo(uid)");
        if (r1.ver <= 0) goto L5;
        p(r1);
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(com.yy.appbase.account.b.n(), new b(this));
    }

    private final void p(UserInfoKS r4) {
        if (u.j(e()) == false) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.C(e(), r4.avatar, 81, 81);
        c(r4.nick);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final RoundImageView e() {
        RoundImageView r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("avatar");
        return null;
    }

    @NotNull
    public final YYTextView f() {
        YYTextView r0 = this.g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("btnEnter");
        return null;
    }

    @NotNull
    public final Dialog g() {
        Dialog r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.j1;
    }

    @NotNull
    public final YYTextView h() {
        YYTextView r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("tipContent");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        Intrinsics.e(r3);
        n(r3);
        r3.setContentView(R.layout.dialog_other_on_mic_layout);
        View r0 = r3.findViewById(R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.findViewById(R.id.avatar)");
        l((RoundImageView) r0);
        View r1 = r3.findViewById(R.id.tipContent);
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.findViewById(R.id.tipContent)");
        o((YYTextView) r1);
        View r4 = r3.findViewById(R.id.btnEnter);
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.findViewById(R.id.btnEnter)");
        m((YYTextView) r4);
        i();
        k();
    }

    public final void l(@NotNull RoundImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void m(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void n(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void o(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
