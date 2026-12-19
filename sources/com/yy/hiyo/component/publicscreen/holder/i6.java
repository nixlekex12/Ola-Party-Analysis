package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.hiyo.component.publicscreen.msg.ShareChannelMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i6 extends d<ShareChannelMsg> {

    @Nullable
    private CircleImageView r;

    @Nullable
    private RoundImageView s;

    @Nullable
    private YYThemeTextView t;

    @Nullable
    private YYThemeTextView u;

    @Nullable
    private YYThemeTextView v;

    @Nullable
    private YYThemeTextView w;

    @Nullable
    private com.yy.hiyo.component.publicscreen.helper.c x;

    @Nullable
    private UserInfoKS y;

    public static final class a implements com.yy.hiyo.channel.base.service.d1.i {
        final /* synthetic */ i6 a;

        a(i6 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3, long r4, @Nullable List<ChannelUser> r6) {
            YYThemeTextView r5 = i6.j0(this.a);
            if (r5 == null) goto L7;
            r5.setText(com.yy.base.utils.x0.l(R.string.title_member_num, new Object[]{Long.valueOf(r4)}));
            return;
        }
    }

    public i6(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.r = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        this.s = (RoundImageView) r2.findViewById(R.id.iv_avatar_big);
        this.t = (YYThemeTextView) r2.findViewById(R.id.tv_nick);
        this.u = (YYThemeTextView) r2.findViewById(R.id.tv_join);
        this.v = (YYThemeTextView) r2.findViewById(R.id.tv_title);
        this.w = (YYThemeTextView) r2.findViewById(R.id.tv_desc);
        r2.setOnClickListener(new f6(this));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E2("10");
        YYThemeTextView r4 = this.u;
        if (r4 == null) goto L5;
        r4.setOnClickListener(new g6(this));
    L5:
        this.x = new com.yy.hiyo.component.publicscreen.helper.c(this.u);
    }

    public static /* synthetic */ void e0(i6 r0, View r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void f0(i6 r0, String r1, ChannelInfo r2) {
        l0(r0, r1, r2);
    }

    public static /* synthetic */ void g0(i6 r0, View r1) {
        i0(r0, r1);
    }

    private static final void h0(i6 r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        ShareChannelMsg r8 = r6.E();
        if (r8 == null) goto L6;
        String r9 = r8.getChannelId();
        if (r9 == null) goto L6;
    L7:
        EnterParam r10 = EnterParam.of(r9).Z(56).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "7", null, 4, null)).h0("60").V();
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.d();
        Intrinsics.e(r11);
        ((com.yy.hiyo.channel.base.t) r11.U(com.yy.hiyo.channel.base.t.class)).zd(r10);
        return;
    L6:
        r9 = "";
        goto L7
    }

    private static final void i0(i6 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.g;
        JoinChannelState r0 = r2.E().getJoinChannelState();
        r0.setJoinChannelFrom("60");
        r4.obj = r0;
        com.yy.hiyo.component.publicscreen.callback.e r5 = r2.d;
        Intrinsics.e(r5);
        r5.b(r4);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C2("10");
        return;
    }

    public static final /* synthetic */ YYThemeTextView j0(i6 r0) {
        return r0.w;
    }

    private static final void l0(i6 r1, String r2, ChannelInfo r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYThemeTextView r4 = r1.v;
        if (r4 == null) goto L6;
        r4.setText(r3.name);
    L6:
        com.yy.base.imageloader.g.R(r1.s, r3.avatar, R.drawable.icon_avatar_default_male);
    }

    private final void m0(UserInfoKS r2) {
        if (r2 == null) goto L5;
        com.yy.base.event.kvo.a.h(r2, this, "onNickChange");
        com.yy.base.event.kvo.a.h(r2, this, "onAvatarChange");
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((ShareChannelMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        m0(this.y);
    }

    public void k0(@Nullable ShareChannelMsg r4, int r5) {
        super.A(r4, r5);
        com.yy.hiyo.component.publicscreen.helper.c r6 = this.x;
        com.yy.hiyo.channel.base.service.j r0 = null;
        String r1 = null;
        if (r6 == null) goto L9;
        com.yy.hiyo.component.publicscreen.theme.c r2 = this.f;
        if (r4 == null) goto L7;
        JoinChannelState r3 = r4.getJoinChannelState();
    L8:
        r6.a(r2, r3);
        goto L9
    L7:
        r3 = null;
    L9:
        com.yy.appbase.service.g0 r7 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r4 == null) goto L12;
        long r8 = r4.getFrom();
    L13:
        UserInfoKS r9 = r7.u3(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "serviceOf<IUserInfoServi…rInfo(newData?.from ?: 0)");
        UserInfoKS r10 = this.y;
        if (r10 == null) goto L19;
        if (Intrinsics.c(r9, r10) == true) goto L19;
        m0(this.y);
        this.y = null;
    L19:
        if (Intrinsics.c(r9, this.y) == true) goto L23;
        this.y = r9;
        if (r9 == null) goto L23;
        com.yy.base.event.kvo.a.a(r9, this, "onNickChange");
        com.yy.base.event.kvo.a.a(r9, this, "onAvatarChange");
    L23:
        com.yy.hiyo.channel.base.l r11 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r11 == null) goto L28;
        if (r4 == null) goto L27;
        r1 = r4.getChannelId();
    L27:
        r0 = r11.tm(r1);
    L28:
        if (r0 == null) goto L32;
        com.yy.hiyo.channel.base.service.y r12 = r0.x();
        if (r12 == null) goto L32;
        r12.qa(new h6(this));
    L32:
        if (r0 == null) goto L36;
        com.yy.hiyo.channel.base.service.d1 r13 = r0.t3();
        if (r13 == null) goto L36;
        r13.Ha(1, 0, new a(this));
    L36:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "member_card_show"));
        return;
    L12:
        r8 = 0;
        goto L13
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void onAvatarChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        CircleImageView r4 = this.r;
        UserInfoKS r0 = this.y;
        if (r0 == null) goto L5;
        String r1 = r0.avatar;
    L6:
        com.yy.base.imageloader.g.R(r4, r1, R.drawable.icon_avatar_default_male);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public final void onNickChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        YYThemeTextView r3 = this.t;
        if (r3 == null) goto L11;
        UserInfoKS r0 = this.y;
        if (r0 == null) goto L8;
        String r1 = r0.nick;
    L9:
        r3.setText(r1);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
