package com.yy.hiyo.component.publicscreen.publicscreen.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.h;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.setting.report.ChannelReportPresenter;
import com.yy.hiyo.translate.base.data.bean.JTransTextData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class g implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final PureTextMsg b;
    private final boolean c;
    private HeadFrameImageView d;
    private YYTextView f;
    private YYTextView g;
    private TranslateButton h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @Nullable
    private JTransTextData j;

    public static final class a implements j0 {
        final /* synthetic */ g a;
        final /* synthetic */ long b;

        a(g r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            if (r.f(r3) == true) goto L9;
            c0 r0 = ServiceManagerProxy.d();
            Intrinsics.e(r0);
            String r4 = ((t) r0.U(t.class)).JD(r3.get(0).intValue());
            HeadFrameImageView r1 = g.g(this.a);
            if (r1 != null) goto L7;
            Intrinsics.x("ivAvatar");
            r1 = null;
        L7:
            r1.setHeadFrame(r4);
            return;
        }
    }

    public g(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull PureTextMsg r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void a(g r0, Dialog r1, View r2) {
        p(r0, r1, r2);
    }

    public static /* synthetic */ void b(g r0, Dialog r1, View r2) {
        m(r0, r1, r2);
    }

    public static /* synthetic */ void c(g r0, Dialog r1, View r2) {
        o(r0, r1, r2);
    }

    public static /* synthetic */ void d(g r0, View r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void e(Dialog r0, View r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void f(g r0, DialogInterface r1) {
        r(r0, r1);
    }

    public static final /* synthetic */ HeadFrameImageView g(g r0) {
        return r0.d;
    }

    private final void h() {
        YYTextView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("tvTranslate");
        r0 = null;
    L5:
        r0.setText(this.b.getMsgText());
        u();
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.yy.hiyo.translate.base.a r2 = (com.yy.hiyo.translate.base.a) r1.U(com.yy.hiyo.translate.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r2, "service");
        JTransTextData r3 = com.yy.hiyo.translate.base.a.C2386a.a(r2, this.b.getMsgText().toString(), null, 2, null);
        this.j = r3;
        this.i.d(r3);
        if (this.c == false) goto L9;
        s();
        return;
    }

    private final void i() {
        YYTextView r0 = this.g;     // Catch: SecurityException -> L7
        if (r0 != null) goto L5;
        Intrinsics.x("tvTranslate");     // Catch: SecurityException -> L7
        r0 = null;
    L5:
        h.a(r0.getText().toString());     // Catch: SecurityException -> L7
        ToastUtils.l(com.yy.base.g.b, R.string.tips_copylink_ok);     // Catch: SecurityException -> L7
    L9:
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.c();
        return;
    L7:
        e = move-exception;
        m.e("PublicScreenTranslatePresenter_TAG", e);
        goto L9
    }

    private final void j() {
        String r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.b.getFrom()).nick;
        Intrinsics.checkNotNullExpressionValue(r4, "serviceOf<IUserInfoServi…etUserInfo(msg.from).nick");
        long r5 = this.b.getFrom();
        com.yy.hiyo.channel.component.bottombar.e.a.d((com.yy.hiyo.channel.component.bottombar.e) this.a.getPresenter(BottomPresenter.class), '@' + r4 + ' ', true, r4, r5, null, 16, null);
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.e();
    }

    private final void k() {
        ChannelReportPresenter r1 = (ChannelReportPresenter) this.a.getPresenter(ChannelReportPresenter.class);
        FragmentActivity r2 = this.a.getContext();
        long r3 = this.b.getFrom();
        String r5 = this.b.getMsgId();
        String r0 = this.b.getNoAtContent();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r1.sf(r2, r3, r5, r0, this.b.getTs());
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.f();
    }

    private final void l(final Dialog r3) {
        ((YYImageView) r3.findViewById(R.id.iv_report)).setOnClickListener(new com.yy.hiyo.component.publicscreen.publicscreen.widget.a(this, r3));
        ((YYImageView) r3.findViewById(R.id.iv_close)).setOnClickListener(new b(r3));
        r3.findViewById(R.id.iv_copy).setOnClickListener(new c(this, r3));
        r3.findViewById(R.id.btn_mention).setOnClickListener(new d(this, r3));
        View r0 = r3.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.findViewById(R.id.iv_avatar)");
        this.d = (HeadFrameImageView) r0;
        View r1 = r3.findViewById(R.id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.findViewById(R.id.tv_user_name)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_translate);
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.findViewById(R.id.tv_translate)");
        this.g = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.btn_translate);
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.findViewById(R.id.btn_translate)");
        TranslateButton r5 = (TranslateButton) r4;
        this.h = r5;
        if (r5 != null) goto L5;
        Intrinsics.x("btnTranslate");
        r5 = null;
    L5:
        r5.setOnClickListener(new e(this));
        r3.setOnDismissListener(new f(this));
    }

    private static final void m(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        r0.k();
        r1.dismiss();
    }

    private static final void n(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.b();
        r0.dismiss();
    }

    private static final void o(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        r0.i();
        r1.dismiss();
    }

    private static final void p(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        r0.j();
        r1.dismiss();
    }

    private static final void q(g r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.s();
    }

    private static final void r(g r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i.a();
    }

    private final void s() {
        if (this.b.isLocalMsg() == false) goto L16;
        JTransTextData r0 = this.j;
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.isTranslated());
    L9:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L16;
        JTransTextData r2 = this.j;
        if (r2 == null) goto L13;
        r2.setValue("transText", this.b.getMsgText());
    L13:
        JTransTextData r3 = this.j;
        if (r3 == null) goto L17;
        r3.setValue("transState", 2);
    L17:
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.g();
        return;
    L7:
        r1 = null;
    L16:
        c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        com.yy.hiyo.translate.base.a r5 = (com.yy.hiyo.translate.base.a) r4.U(com.yy.hiyo.translate.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r5, "service");
        com.yy.hiyo.translate.base.a.C2386a.b(r5, this.b.getMsgText().toString(), null, null, 2, null);
        goto L17
    }

    private final void t() {
        long r0 = this.b.getFrom();
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((t) r2.U(t.class)).at(r0, new a(this, r0));
    }

    private final void u() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.b.getFrom());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…>().getUserInfo(msg.from)");
        YYTextView r1 = this.f;
        HeadFrameImageView r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("tvNick");
        r1 = null;
    L5:
        r1.setText(r0.nick + " :");
        HeadFrameImageView r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("ivAvatar");
    L9:
        com.yy.base.imageloader.g.R(r2.getCircleImageView(), r0.avatar + x1.s(75), R.drawable.icon_avatar_default_male);
        t();
        return;
    L8:
        r2 = r3;
        goto L9
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.H0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        r2.setContentView(R.layout.publicscreen_translate_dialog);
        r2.setCancelable(true);
        l(r2);
        h();
    }

    @KvoMethodAnnotation(name = "transState", sourceClass = JTransTextData.class, thread = 1)
    public final void updateState(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Integer r3 = (Integer) r2.o();
        if (r3 == null) goto L9;
        TranslateButton r0 = this.h;
        if (r0 != null) goto L7;
        Intrinsics.x("btnTranslate");
        r0 = null;
    L7:
        r0.r(r3.intValue());
        return;
    }

    @KvoMethodAnnotation(name = "transText", sourceClass = JTransTextData.class, thread = 1)
    public final void updateText(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        CharSequence r3 = (CharSequence) r2.o();
        if (TextUtils.isEmpty(r3) == true) goto L9;
        YYTextView r0 = this.g;
        if (r0 != null) goto L7;
        Intrinsics.x("tvTranslate");
        r0 = null;
    L7:
        r0.setText(r3);
        return;
    }
}
