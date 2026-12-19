package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import biz.CInfo;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.plugins.family.base.component.FamilyBadgeView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareFamilyMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class k6 extends d<ShareFamilyMsg> {

    @NotNull
    public static final a t = null;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.l r;

    @Nullable
    private com.yy.hiyo.component.publicscreen.helper.d s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ k6 a;
        final /* synthetic */ ShareFamilyMsg b;

        public static final class a implements com.yy.appbase.callback.b<String> {
            final /* synthetic */ k6 a;

            a(k6 r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@NotNull String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "ext");
                k6.f0(this.a).i.setText(r2);
            }
        }

        b(k6 r1, ShareFamilyMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(ShareFamilyMsg r0, com.yy.hiyo.channel.plugins.family.base.c r1, k6 r2, View r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(ShareFamilyMsg r1, com.yy.hiyo.channel.plugins.family.base.c r2, k6 r3, View r4) {
            Intrinsics.checkNotNullParameter(r1, "$data");
            Intrinsics.checkNotNullParameter(r2, "$familyInfo");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Message r5 = Message.obtain();
            r5.what = com.yy.hiyo.channel.base.bean.a.h;
            r1.getJoinChannelState().setCid(r2.b());
            r5.obj = r1.getJoinChannelState();
            com.yy.hiyo.component.publicscreen.callback.e r6 = r3.d;
            if (r6 == null) goto L6;
            r6.b(r5);
            return;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @NotNull String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void b(@NotNull final com.yy.hiyo.channel.plugins.family.base.c r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r7, "familyInfo");
            Intrinsics.checkNotNullParameter(r8, "ext");
            YYTextView r9 = k6.f0(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r9, "binding.btnJoin");
            com.yy.weight.extensions.k.Y(r9);
            com.yy.hiyo.channel.plugins.family.base.q r10 = ((com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class)).p8();
            if (r10 == null) goto L9;
            com.yy.hiyo.channel.plugins.family.base.c r11 = r10.a();
            if (r11 == null) goto L9;
            CInfo r12 = r11.a();
            if (r12 == null) goto L9;
            String r13 = r12.cid;
        L11:
            if (Intrinsics.c(r13, r7.a().cid) == false) goto L14;
        L12:
            this.b.getJoinChannelState().setState(3);
        L17:
            RoundedImageView r14 = k6.f0(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r14, "binding.familyCover");
            String r3 = r7.c();
            float r4 = 40;
            HgImageLoader.t(r14).l(r3).y(com.yy.base.utils.w0.d(r4), com.yy.base.utils.w0.d(r4)).m();
            k6.f0(this.a).h.setText(r7.a().name);
            YYTextView r15 = k6.f0(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r15, "binding.memberInfo");
            com.yy.weight.extensions.k.H(r15);
            YYTextView r16 = k6.f0(this.a).k;
            StringBuilder r5 = new StringBuilder();
            r5.append(r7.k());
            r5.append('/');
            r5.append(r7.g());
            r16.setText(r5.toString());
            k6.f0(this.a).d.setSource("7");
            FamilyBadgeView r17 = k6.f0(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r17, "binding.familyBadge");
            FamilyBadgeView.k(r17, r7, false, 2, null);
            com.yy.hiyo.channel.plugins.family.base.n r18 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
            Integer r0 = r7.a().first_type;
            Intrinsics.checkNotNullExpressionValue(r0, "familyInfo.cInfo.first_type");
            int r1 = r0.intValue();
            Integer r2 = r7.a().second_type;
            Intrinsics.checkNotNullExpressionValue(r2, "familyInfo.cInfo.second_type");
            r18.i6(r1, r2.intValue(), new a(this.a));
            YYTextView r19 = k6.f0(this.a).b;
            final ShareFamilyMsg r6 = this.b;
            final k6 r20 = this.a;
            r19.setOnClickListener(new l6(r6, r7, r20));
            return;
        L14:
            if (this.b.getJoined() == true) goto L12;
            this.b.getJoinChannelState().setState(0);
        L9:
            r13 = null;
            goto L11
        }
    }

    public static final class c implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        c(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(String r0) {
            b(r0);
        }

        private static final void b(String r8) {
            Intrinsics.checkNotNullParameter(r8, "$familyCid");
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.d.f;
            r0.obj = EnterParam.of(r8).Z(56).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "7", null, 4, null)).V();
            com.yy.framework.core.v.r().v(r0);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, this.a);
            final String r0 = this.b;
            com.yy.base.taskexecutor.u.X(new m6(r0), 300);
        }
    }

    static {
        t = new a(null);
    }

    public k6(@NotNull com.yy.hiyo.component.publicscreen.databinding.l r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
        YYTextView r4 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.btnJoin");
        this.s = new com.yy.hiyo.component.publicscreen.helper.d(r4);
    }

    public static /* synthetic */ void e0(ShareFamilyMsg r0, k6 r1, View r2) {
        h0(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.databinding.l f0(k6 r0) {
        return r0.r;
    }

    private static final void h0(ShareFamilyMsg r6, k6 r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$data");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6.getCid());
        boolean r0 = r9.R2().yf().isVideoMode();
        boolean r10 = r9.t3().N();
        String r1 = "";
        if (r0 == false) goto L10;
        if (r10 == false) goto L10;
        String r11 = r6.getCid();
        Intrinsics.checkNotNullExpressionValue(r11, "data.cid");
        String r12 = r6.getChannelId();
        if (r12 == null) goto L9;
        r1 = r12;
    L9:
        r7.i0(r11, r1);
        return;
    L10:
        Message r13 = Message.obtain();
        r13.what = com.yy.appbase.a.d.f;
        String r14 = r6.getChannelId();
        if (r14 == null) goto L14;
        r1 = r14;
    L14:
        r13.obj = EnterParam.of(r1).Z(56).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "7", null, 4, null)).V();
        com.yy.framework.core.v.r().v(r13);
    }

    private final void i0(String r9, String r10) {
        new com.yy.framework.core.ui.dialog.frame.h(this.r.b().getContext()).x(new com.yy.appbase.ui.dialog.f0(com.yy.base.utils.x0.k(R.string.tips_radio_video_back_dialog), com.yy.base.utils.x0.k(R.string.btn_radio_video_back_dialog_ok), com.yy.base.utils.x0.k(R.string.btn_radio_video_back_dialog_cancel), true, new c(r9, r10)));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        g0((ShareFamilyMsg) r1);
    }

    public void g0(@NotNull final ShareFamilyMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.P(r4);
        com.yy.hiyo.component.publicscreen.helper.d r0 = this.s;
        if (r0 == null) goto L5;
        r0.a(r4.getJoinChannelState());
    L5:
        this.r.b().setOnClickListener(new j6(r4, this));
        com.yy.hiyo.channel.plugins.family.base.n r1 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
        String r2 = r4.getChannelId();
        Intrinsics.e(r2);
        r1.H0(r2, new b(this, r4));
    }
}
