package com.yy.hiyo.channel.module.recommend.growth;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.module.recommend.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.service.i;
import com.yy.weight.extensions.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MlbbUserGuideDialog implements f {

    @NotNull
    public static final a d = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.growth.a b;

    @NotNull
    private final b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void onDismiss();
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(i.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(t.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        d = new a(null);
    }

    public MlbbUserGuideDialog(@NotNull Context r2, @NotNull com.yy.hiyo.channel.module.recommend.growth.a r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(Dialog r0, MlbbUserGuideDialog r1, View r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, MlbbUserGuideDialog r1, View r2) {
        h(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.growth.a c(MlbbUserGuideDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean d(MlbbUserGuideDialog r0) {
        return r0.j();
    }

    private final int e() {
        if (this.b.k() != 1) goto L5;
        return R.drawable.icon_avatar_default_male;
    L5:
        return R.drawable.icon_avatar_default_female;
    }

    private final void f() {
        if (i() == false) goto L13;
        String r0 = this.b.e();
        if (r0 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == true) goto L13;
        com.yy.base.callback.a r2 = new c(new MlbbUserGuideDialog$handleJump$1(this));
    L14:
        ServiceManagerProxy.b(r2);
        return;
    L7:
        if (r0.length() == 0) goto L10;
        r1 = false;
    L13:
        r2 = new d(new MlbbUserGuideDialog$handleJump$2(this));
        goto L14
    }

    private static final void g(Dialog r1, MlbbUserGuideDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.dismiss();
        r2.c.onDismiss();
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recommend_popup_close");
        if (r2.j() == false) goto L5;
        String r5 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("popup_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    private static final void h(Dialog r1, MlbbUserGuideDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.dismiss();
        r2.c.onDismiss();
        r2.f();
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recommend_popup_click");
        if (r2.j() == false) goto L5;
        String r5 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("popup_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    private final boolean i() {
        int r0 = this.b.d();
        if (r0 != ECategory.ERadio.getValue()) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
    L10:
        boolean r2 = true;
    L15:
        if (r2 == false) goto L18;
    L16:
        boolean r3 = true;
    L21:
        if (r3 == false) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
    L28:
        boolean r5 = true;
    L33:
        if (r5 == false) goto L36;
    L34:
        boolean r6 = true;
    L39:
        if (r6 == false) goto L41;
        return false;
    L41:
        return true;
    L36:
        if (r0 == ECategory.EChat.getValue()) goto L34;
        r6 = false;
        goto L39
    L30:
        if (r0 == ECategory.EMicup.getValue()) goto L28;
        r5 = false;
        goto L33
    L24:
        if (r0 == ECategory.EPickMe.getValue()) goto L22;
        r4 = false;
        goto L27
    L18:
        if (r0 == ECategory.EKTV.getValue()) goto L16;
        r3 = false;
        goto L21
    L12:
        if (r0 == ECategory.ERadioVideo.getValue()) goto L10;
        r2 = false;
        goto L15
    L6:
        if (r0 == ECategory.EMultiVideo.getValue()) goto L4;
        r1 = false;
        goto L9
    }

    private final boolean j() {
        if (this.b.d() != ECategory.ERadio.getValue()) goto L5;
    L10:
        return true;
    L5:
        if (this.b.d() == ECategory.ERadioVideo.getValue()) goto L10;
        if (this.b.d() == ECategory.EMultiVideo.getValue()) goto L10;
        return false;
    }

    private final void k(TextView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = this.b.d();
        if (r0 != ECategory.EChat.getValue()) goto L9;
        String r1 = "#38CC42";
    L7:
        r5.setBackgroundColor(com.yy.base.utils.i.e(r1));
        return;
    L9:
        if (r0 != ECategory.EKTV.getValue()) goto L11;
        r1 = "#42BCFF";
        goto L7
    L11:
        boolean r2 = false;
        if (r0 != ECategory.EPickMe.getValue()) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r1 = "#FF85A5";
        goto L7
    L21:
        if (r0 != ECategory.ERadio.getValue()) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
    L28:
        r2 = true;
    L32:
        if (r2 == false) goto L34;
        r1 = "#AD71FF";
        goto L7
    L34:
        r1 = "#FFC102";
        goto L7
    L30:
        if (r0 != ECategory.ERadioVideo.getValue()) goto L32;
    L24:
        if (r0 == ECategory.EMultiVideo.getValue()) goto L22;
        r4 = false;
        goto L27
    L15:
        if (r0 == ECategory.EMicup.getValue()) goto L13;
        r3 = false;
        goto L18
    }

    private final void l(RecycleImageView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = this.b.d();
        boolean r2 = false;
        if (r0 != ECategory.ERadio.getValue()) goto L8;
    L6:
        boolean r1 = true;
    L11:
        if (r1 == false) goto L14;
    L12:
        boolean r3 = true;
    L17:
        if (r3 == false) goto L20;
        g.R(r5, this.b.g(), e());
        return;
    L20:
        if (r0 != ECategory.EKTV.getValue()) goto L23;
        DyResLoader r4 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r6 = v.d;
        Intrinsics.checkNotNullExpressionValue(r6, "bg_mlbb_user_guide_ktv");
        r4.f(r5, r6);
        return;
    L23:
        if (r0 != ECategory.EPickMe.getValue()) goto L26;
    L24:
        r2 = true;
    L28:
        if (r2 == false) goto L32;
        int r7 = R.drawable.bg_mlbb_user_guide_date;
    L30:
        r5.setImageResource(r7);
        return;
    L32:
        if (r0 != ECategory.EChat.getValue()) goto L34;
        r7 = R.drawable.bg_mlbb_user_guide_chat;
        goto L30
    L34:
        r7 = R.drawable.bg_mlbb_user_guide_game;
        goto L30
    L26:
        if (r0 != ECategory.EMicup.getValue()) goto L28;
    L14:
        if (r0 == ECategory.ERadioVideo.getValue()) goto L12;
        r3 = false;
        goto L17
    L8:
        if (r0 == ECategory.EMultiVideo.getValue()) goto L6;
        r1 = false;
        goto L11
    }

    private final void m(TextView r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        int r0 = w0.d(15);
        int r1 = this.b.d();
        if (r1 != ECategory.EChat.getValue()) goto L9;
        r7.setBackgroundResource(R.drawable.bg_tab_chat);
        Drawable r2 = x0.e(R.drawable.ic_channel_type_chat);
        r2.setBounds(0, 0, r0, r0);
        r7.setCompoundDrawablesRelative(r2, null, null, null);
        Context r3 = this.a;
        int r4 = R.string.title_channel_plugin_type_chat;
    L7:
        r7.setText(r3.getString(r4));
        return;
    L9:
        if (r1 != ECategory.EKTV.getValue()) goto L11;
        r7.setBackgroundResource(R.drawable.bg_tab_ktv);
        Drawable r5 = x0.e(R.drawable.ic_channel_type_ktv);
        r5.setBounds(0, 0, r0, r0);
        r7.setCompoundDrawablesRelative(r5, null, null, null);
        r3 = this.a;
        r4 = R.string.title_channel_plugin_type_ktv;
        goto L7
    L11:
        boolean r6 = true;
        if (r1 != ECategory.EPickMe.getValue()) goto L15;
    L13:
        boolean r8 = true;
    L18:
        if (r8 == false) goto L21;
        r7.setBackgroundResource(R.drawable.bg_tab_date);
        Drawable r9 = x0.e(R.drawable.ic_channel_type_date);
        r9.setBounds(0, 0, r0, r0);
        r7.setCompoundDrawablesRelative(r9, null, null, null);
        r3 = this.a;
        r4 = R.string.title_party_card_date;
        goto L7
    L21:
        if (r1 != ECategory.ERadio.getValue()) goto L24;
    L22:
        boolean r10 = true;
    L27:
        if (r10 == false) goto L30;
    L33:
        if (r6 == false) goto L35;
        r7.setBackgroundResource(R.drawable.bg_mlbb_user_guide_live_tag);
        Drawable r11 = x0.e(R.drawable.ic_channel_type_live);
        r11.setBounds(0, 0, r0, r0);
        r7.setCompoundDrawablesRelative(r11, null, null, null);
        r3 = this.a;
        r4 = R.string.title_channel_plugin_type_radio;
        goto L7
    L35:
        r7.setBackgroundResource(R.drawable.bg_tab_game);
        Drawable r12 = x0.e(R.drawable.ic_channel_type_game);
        r12.setBounds(0, 0, r0, r0);
        r7.setCompoundDrawablesRelative(r12, null, null, null);
        r3 = this.a;
        r4 = R.string.title_party_card_game;
        goto L7
    L30:
        if (r1 == ECategory.ERadioVideo.getValue()) goto L33;
        r6 = false;
        goto L33
    L24:
        if (r1 == ECategory.EMultiVideo.getValue()) goto L22;
        r10 = false;
        goto L27
    L15:
        if (r1 == ECategory.EMicup.getValue()) goto L13;
        r8 = false;
        goto L18
    }

    private final void n(TextView r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (j() == false) goto L8;
        k.Y(r2);
        k.H(r2);
        r2.setText(String.valueOf(this.b.c()));
        return;
    }

    private final void o(RecycleImageView r3, TextView r4, TextView r5) {
        if (j() == false) goto L15;
        if (r5 == null) goto L6;
        k.Y(r5);
    L6:
        if (r3 == null) goto L8;
        k.E(r3);
    L8:
        if (r4 == null) goto L10;
        k.Y(r4);
    L10:
        if (r4 == null) goto L12;
        r4.setTextColor(-1);
    L12:
        if (r4 == null) goto L59;
        r4.setText(this.b.b());
        return;
    L59:
        return;
    L15:
        if (r3 == null) goto L17;
        k.Y(r3);
    L17:
        if (r3 == null) goto L19;
        g.R(r3, this.b.g(), e());
    L19:
        if (r4 == null) goto L21;
        k.Y(r4);
    L21:
        if (r4 == null) goto L24;
        r4.setText(this.b.j());
    L24:
        String r6 = this.b.h();
        if (r6 != null) goto L27;
    L30:
        boolean r7 = true;
    L31:
        if (r7 == true) goto L53;
        String r8 = this.b.i();
        if (r8 != null) goto L35;
    L38:
        boolean r9 = true;
    L39:
        if (r9 == true) goto L53;
        if (r5 == null) goto L43;
        k.Y(r5);
    L43:
        if (r5 == null) goto L45;
        r5.setTextColor(x0.b(R.color.color_FF0B0505));
    L45:
        int r10 = R.drawable.icon_profile_card_female;
        if (this.b.k() != 1) goto L48;
        r10 = R.drawable.icon_profile_card_male;
    L48:
        if (r5 == null) goto L50;
        r5.setCompoundDrawablesWithIntrinsicBounds(r10, 0, 0, 0);
    L50:
        if (r5 == null) goto L60;
        r5.setText(m.e(this.b.h()) + " • " + this.b.i());
        return;
    L60:
        return;
    L35:
        if (r8.length() == 0) goto L38;
        r9 = false;
    L53:
        if (r5 == null) goto L58;
        k.E(r5);
        return;
    L58:
        return;
    L27:
        if (r6.length() == 0) goto L30;
        r7 = false;
        goto L31
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.O0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        Context r0 = r11.getContext();
        if (j() == false) goto L7;
        int r1 = R.layout.live_mlbb_user_guide_dialog_layout;
    L8:
        WindowManager.LayoutParams r2 = null;
        View r3 = View.inflate(r0, r1, null);
        RecycleImageView r4 = (RecycleImageView) r3.findViewById(R.id.ivAvatar);
        RecycleImageView r5 = (RecycleImageView) r3.findViewById(R.id.ivGuideBg);
        TextView r6 = (TextView) r3.findViewById(R.id.tvOnline);
        TextView r7 = (TextView) r3.findViewById(R.id.tvType);
        TextView r8 = (TextView) r3.findViewById(R.id.tvName);
        TextView r9 = (TextView) r3.findViewById(R.id.tvDesc);
        TextView r10 = (TextView) r3.findViewById(R.id.tvGuideWelcome);
        TextView r12 = (TextView) r3.findViewById(R.id.tvAction);
        l(r5);
        m(r7);
        o(r4, r8, r9);
        n(r6);
        k(r12);
        if (r10 == null) goto L12;
        r10.setText(this.b.f());
    L12:
        ((ImageView) r3.findViewById(R.id.ivClose)).setOnClickListener(new com.yy.hiyo.channel.module.recommend.growth.b(r11, this));
        if (r12 == null) goto L15;
        r12.setOnClickListener(new com.yy.hiyo.channel.module.recommend.growth.c(r11, this));
    L15:
        r11.setCancelable(false);
        r11.setCanceledOnTouchOutside(false);
        r11.setContentView(r3, new ViewGroup.LayoutParams(-2, -2));
        Window r13 = r11.getWindow();
        if (r13 == null) goto L18;
        r2 = r13.getAttributes();
    L18:
        if (r2 == null) goto L21;
        r2.width = -2;
    L21:
        if (r2 == null) goto L24;
        r2.height = -2;
    L24:
        Window r14 = r11.getWindow();
        if (r14 == null) goto L28;
        r14.setAttributes(r2);
    L28:
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recommend_popup_show");
        if (j() == false) goto L31;
        String r16 = "2";
    L32:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("popup_type", r16));
        return;
    L31:
        r16 = "1";
        goto L32
    L7:
        r1 = R.layout.party_mlbb_user_guide_dialog_layout;
        goto L8
    }
}
