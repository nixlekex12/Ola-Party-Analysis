package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.component.setting.window.ChannelPermissionSettingWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends YYConstraintLayout {

    @Nullable
    private RecycleImageView d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private ConstraintLayout g;

    @Nullable
    private ConstraintLayout h;

    @Nullable
    private ConstraintLayout i;

    @Nullable
    private ConstraintLayout j;

    @Nullable
    private ChannelPermissionSettingWindow.a k;

    @Nullable
    private TagBean l;

    @Nullable
    private ConstraintLayout m;

    @Nullable
    private RecycleImageView n;

    @Nullable
    private RecycleImageView o;

    @Nullable
    private TextView p;

    @Nullable
    private RecycleImageView q;

    @Nullable
    private TextView r;

    @Nullable
    private RecycleImageView s;

    @Nullable
    private RecycleImageView t;

    @Nullable
    private RecycleImageView u;

    @Nullable
    private RecycleImageView v;

    public static final class a implements View.OnClickListener {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r4) {
            RecycleImageView r5 = u.y3(this.a);
            Object r0 = null;
            if (r5 == null) goto L5;
            Object r6 = r5.getTag();
        L7:
            if (r6 != null) goto L27;
            RecycleImageView r7 = u.y3(this.a);
            if (r7 == null) goto L11;
            r7.setBackgroundResource(R.drawable.icon_arrow_up);
        L11:
            RecycleImageView r8 = u.y3(this.a);
            if (r8 == null) goto L14;
            r8.setTag(Boolean.FALSE);
        L14:
            ConstraintLayout r9 = u.s3(this.a);
            if (r9 == null) goto L18;
            r9.setVisibility(0);
        L18:
            ConstraintLayout r10 = u.r3(this.a);
            if (r10 == null) goto L22;
            r10.setVisibility(0);
        L22:
            ConstraintLayout r11 = u.u3(this.a);
            if (r11 == null) goto L69;
            r11.setVisibility(0);
            return;
        L69:
            return;
        L27:
            RecycleImageView r12 = u.y3(this.a);
            if (r12 == null) goto L30;
            r0 = r12.getTag();
        L30:
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) r0).booleanValue() == false) goto L50;
            RecycleImageView r13 = u.y3(this.a);
            if (r13 == null) goto L35;
            r13.setBackgroundResource(R.drawable.icon_arrow_up);
        L35:
            RecycleImageView r14 = u.y3(this.a);
            if (r14 == null) goto L38;
            r14.setTag(Boolean.FALSE);
        L38:
            ConstraintLayout r15 = u.s3(this.a);
            if (r15 == null) goto L42;
            r15.setVisibility(0);
        L42:
            ConstraintLayout r16 = u.r3(this.a);
            if (r16 == null) goto L46;
            r16.setVisibility(0);
        L46:
            ConstraintLayout r17 = u.u3(this.a);
            if (r17 == null) goto L71;
            r17.setVisibility(0);
            return;
        L71:
            return;
        L50:
            RecycleImageView r18 = u.y3(this.a);
            if (r18 == null) goto L53;
            r18.setBackgroundResource(R.drawable.icon_reply_view_down);
        L53:
            RecycleImageView r19 = u.y3(this.a);
            if (r19 == null) goto L56;
            r19.setTag(Boolean.TRUE);
        L56:
            ConstraintLayout r20 = u.s3(this.a);
            if (r20 == null) goto L60;
            r20.setVisibility(8);
        L60:
            ConstraintLayout r21 = u.r3(this.a);
            if (r21 == null) goto L64;
            r21.setVisibility(8);
        L64:
            ConstraintLayout r22 = u.u3(this.a);
            if (r22 == null) goto L72;
            r22.setVisibility(8);
            return;
        L72:
            return;
        L5:
            r6 = null;
            goto L7
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ u a;

        b(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r4) {
            RecycleImageView r5 = u.D3(this.a);
            Object r0 = null;
            if (r5 == null) goto L5;
            Object r6 = r5.getTag();
        L7:
            if (r6 != null) goto L23;
            RecycleImageView r7 = u.D3(this.a);
            if (r7 == null) goto L11;
            r7.setBackgroundResource(R.drawable.icon_arrow_up);
        L11:
            RecycleImageView r8 = u.D3(this.a);
            if (r8 == null) goto L14;
            r8.setTag(Boolean.FALSE);
        L14:
            ConstraintLayout r9 = u.t3(this.a);
            if (r9 == null) goto L18;
            r9.setVisibility(0);
        L18:
            ConstraintLayout r10 = u.v3(this.a);
            if (r10 == null) goto L57;
            r10.setVisibility(0);
            return;
        L57:
            return;
        L23:
            RecycleImageView r11 = u.D3(this.a);
            if (r11 == null) goto L26;
            r0 = r11.getTag();
        L26:
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) r0).booleanValue() == false) goto L42;
            RecycleImageView r12 = u.D3(this.a);
            if (r12 == null) goto L31;
            r12.setBackgroundResource(R.drawable.icon_arrow_up);
        L31:
            RecycleImageView r13 = u.D3(this.a);
            if (r13 == null) goto L34;
            r13.setTag(Boolean.FALSE);
        L34:
            ConstraintLayout r14 = u.t3(this.a);
            if (r14 == null) goto L38;
            r14.setVisibility(0);
        L38:
            ConstraintLayout r15 = u.v3(this.a);
            if (r15 == null) goto L59;
            r15.setVisibility(0);
            return;
        L59:
            return;
        L42:
            RecycleImageView r16 = u.D3(this.a);
            if (r16 == null) goto L45;
            r16.setBackgroundResource(R.drawable.icon_reply_view_down);
        L45:
            RecycleImageView r17 = u.D3(this.a);
            if (r17 == null) goto L48;
            r17.setTag(Boolean.TRUE);
        L48:
            ConstraintLayout r18 = u.t3(this.a);
            if (r18 == null) goto L52;
            r18.setVisibility(8);
        L52:
            ConstraintLayout r19 = u.v3(this.a);
            if (r19 == null) goto L60;
            r19.setVisibility(8);
            return;
        L60:
            return;
        L5:
            r6 = null;
            goto L7
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ u a;

        c(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            TextView r3 = u.K3(this.a);
            if (r3 == null) goto L5;
            r3.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_all));
        L5:
            RecycleImageView r4 = u.w3(this.a);
            if (r4 == null) goto L8;
            r4.setBackgroundResource(R.drawable.bg_channel_setting);
        L8:
            RecycleImageView r5 = u.B3(this.a);
            if (r5 == null) goto L11;
            r5.setBackgroundResource(R.drawable.bg_channel_setting);
        L11:
            RecycleImageView r6 = u.z3(this.a);
            if (r6 == null) goto L14;
            r6.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        L14:
            ChannelPermissionSettingWindow.a r7 = u.M3(this.a);
            if (r7 == null) goto L18;
            r7.bl(1);
            return;
        }
    }

    public static final class d implements View.OnClickListener {
        final /* synthetic */ u a;

        d(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            TextView r3 = u.K3(this.a);
            if (r3 == null) goto L5;
            r3.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_admin));
        L5:
            RecycleImageView r4 = u.z3(this.a);
            if (r4 == null) goto L8;
            r4.setBackgroundResource(R.drawable.bg_channel_setting);
        L8:
            RecycleImageView r5 = u.B3(this.a);
            if (r5 == null) goto L11;
            r5.setBackgroundResource(R.drawable.bg_channel_setting);
        L11:
            RecycleImageView r6 = u.w3(this.a);
            if (r6 == null) goto L14;
            r6.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        L14:
            ChannelPermissionSettingWindow.a r7 = u.M3(this.a);
            if (r7 == null) goto L18;
            r7.bl(2);
            return;
        }
    }

    public static final class e implements View.OnClickListener {
        final /* synthetic */ u a;

        e(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            TextView r3 = u.K3(this.a);
            if (r3 == null) goto L5;
            r3.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_me));
        L5:
            RecycleImageView r4 = u.z3(this.a);
            if (r4 == null) goto L8;
            r4.setBackgroundResource(R.drawable.bg_channel_setting);
        L8:
            RecycleImageView r5 = u.w3(this.a);
            if (r5 == null) goto L11;
            r5.setBackgroundResource(R.drawable.bg_channel_setting);
        L11:
            RecycleImageView r6 = u.B3(this.a);
            if (r6 == null) goto L14;
            r6.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        L14:
            ChannelPermissionSettingWindow.a r7 = u.M3(this.a);
            if (r7 == null) goto L18;
            r7.bl(3);
            return;
        }
    }

    public static final class f implements View.OnClickListener {
        final /* synthetic */ u a;

        f(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r3) {
            TextView r4 = u.L3(this.a);
            if (r4 == null) goto L5;
            r4.setText(com.yy.base.utils.x0.k(R.string.short_tips_all_tag));
        L5:
            RecycleImageView r5 = u.C3(this.a);
            if (r5 == null) goto L8;
            r5.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        L8:
            RecycleImageView r6 = u.H3(this.a);
            if (r6 == null) goto L11;
            r6.setBackgroundResource(R.drawable.bg_channel_setting);
        L11:
            ChannelPermissionSettingWindow.a r7 = u.M3(this.a);
            if (r7 == null) goto L15;
            r7.up(1, null);
            return;
        }
    }

    public static final class g implements View.OnClickListener {
        final /* synthetic */ u a;

        g(u r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r3) {
            RecycleImageView r4 = u.H3(this.a);
            if (r4 == null) goto L5;
            r4.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        L5:
            RecycleImageView r5 = u.C3(this.a);
            if (r5 == null) goto L8;
            r5.setBackgroundResource(R.drawable.bg_channel_setting);
        L8:
            ChannelPermissionSettingWindow.a r6 = u.M3(this.a);
            if (r6 == null) goto L12;
            r6.FE(FromType.CHANNEL_SETTING, u.J3(this.a));
            return;
        }
    }

    public u(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        LayoutInflater.from(r2).inflate(R.layout.layout_channel_permission_setting, this);
        this.d = (RecycleImageView) findViewById(R.id.rv_permission_role_arrow);
        this.f = (RecycleImageView) findViewById(R.id.rv_tag_setting_arrow);
        this.g = (ConstraintLayout) findViewById(R.id.layout_permission_setting_role_all);
        this.h = (ConstraintLayout) findViewById(R.id.layout_permission_setting_admin);
        this.i = (ConstraintLayout) findViewById(R.id.layout_permission_setting_me);
        this.j = (ConstraintLayout) findViewById(R.id.layout_permission_setting_tag_any);
        this.m = (ConstraintLayout) findViewById(R.id.layout_tag_select);
        this.n = (RecycleImageView) findViewById(R.id.rv_permission_setting_select_tag_any);
        this.o = (RecycleImageView) findViewById(R.id.rv_tag_setting_select);
        this.p = (TextView) findViewById(R.id.tv_tag_setting_select_content);
        this.q = (RecycleImageView) findViewById(R.id.rv_permission_role_select);
        this.r = (TextView) findViewById(R.id.tv_permission_setting_role_select);
        this.s = (RecycleImageView) findViewById(R.id.rv_permission_setting_select_role_all);
        this.t = (RecycleImageView) findViewById(R.id.rv_permission_setting_select_admin_select);
        this.u = (RecycleImageView) findViewById(R.id.rv_permission_setting_select_me);
        this.v = (RecycleImageView) findViewById(R.id.rv_permission_setting_select_tag);
        RecycleImageView r3 = this.d;
        if (r3 == null) goto L5;
        r3.setOnClickListener(new a(this));
    L5:
        RecycleImageView r4 = this.f;
        if (r4 == null) goto L8;
        r4.setOnClickListener(new b(this));
    L8:
        RecycleImageView r5 = this.d;
        if (r5 == null) goto L11;
        r5.performClick();
    L11:
        ConstraintLayout r6 = this.g;
        if (r6 == null) goto L14;
        r6.setOnClickListener(new c(this));
    L14:
        ConstraintLayout r7 = this.h;
        if (r7 == null) goto L17;
        r7.setOnClickListener(new d(this));
    L17:
        ConstraintLayout r8 = this.i;
        if (r8 == null) goto L20;
        r8.setOnClickListener(new e(this));
    L20:
        ConstraintLayout r9 = this.j;
        if (r9 == null) goto L23;
        r9.setOnClickListener(new f(this));
    L23:
        ConstraintLayout r10 = this.m;
        if (r10 == null) goto L27;
        r10.setOnClickListener(new g(this));
        return;
    }

    public static final /* synthetic */ RecycleImageView B3(u r0) {
        return r0.u;
    }

    public static final /* synthetic */ RecycleImageView C3(u r0) {
        return r0.n;
    }

    public static final /* synthetic */ RecycleImageView D3(u r0) {
        return r0.f;
    }

    public static final /* synthetic */ RecycleImageView H3(u r0) {
        return r0.o;
    }

    public static final /* synthetic */ TagBean J3(u r0) {
        return r0.l;
    }

    public static final /* synthetic */ TextView K3(u r0) {
        return r0.r;
    }

    public static final /* synthetic */ TextView L3(u r0) {
        return r0.p;
    }

    public static final /* synthetic */ ChannelPermissionSettingWindow.a M3(u r0) {
        return r0.k;
    }

    public static final /* synthetic */ ConstraintLayout r3(u r0) {
        return r0.h;
    }

    public static final /* synthetic */ ConstraintLayout s3(u r0) {
        return r0.g;
    }

    public static final /* synthetic */ ConstraintLayout t3(u r0) {
        return r0.j;
    }

    public static final /* synthetic */ ConstraintLayout u3(u r0) {
        return r0.i;
    }

    public static final /* synthetic */ ConstraintLayout v3(u r0) {
        return r0.m;
    }

    public static final /* synthetic */ RecycleImageView w3(u r0) {
        return r0.t;
    }

    public static final /* synthetic */ RecycleImageView y3(u r0) {
        return r0.d;
    }

    public static final /* synthetic */ RecycleImageView z3(u r0) {
        return r0.s;
    }

    public final void N3(int r2, int r3, @Nullable ChannelTagItem r4) {
        if (r2 != 1) goto L5;
        RecycleImageView r5 = this.q;
        if (r5 == null) goto L42;
        r5.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
    L42:
        TextView r6 = this.r;
        if (r6 == null) goto L45;
        r6.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_all));
    L45:
        RecycleImageView r7 = this.t;
        if (r7 == null) goto L48;
        r7.setBackgroundResource(R.drawable.bg_channel_setting);
    L48:
        RecycleImageView r8 = this.u;
        if (r8 == null) goto L51;
        r8.setBackgroundResource(R.drawable.bg_channel_setting);
    L51:
        RecycleImageView r9 = this.s;
        if (r9 == null) goto L57;
    L53:
        r9.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        return;
    L57:
        return;
    L5:
        if (r2 != 2) goto L7;
        RecycleImageView r10 = this.q;
        if (r10 == null) goto L27;
        r10.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
    L27:
        TextView r11 = this.r;
        if (r11 == null) goto L30;
        r11.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_admin));
    L30:
        RecycleImageView r12 = this.s;
        if (r12 == null) goto L33;
        r12.setBackgroundResource(R.drawable.bg_channel_setting);
    L33:
        RecycleImageView r13 = this.u;
        if (r13 == null) goto L36;
        r13.setBackgroundResource(R.drawable.bg_channel_setting);
    L36:
        r9 = this.t;
        if (r9 != null) goto L53;
        return;
    L7:
        if (r2 != 3) goto L58;
        RecycleImageView r14 = this.q;
        if (r14 == null) goto L12;
        r14.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
    L12:
        TextView r15 = this.r;
        if (r15 == null) goto L15;
        r15.setText(com.yy.base.utils.x0.k(R.string.short_tips_permission_me));
    L15:
        RecycleImageView r16 = this.s;
        if (r16 == null) goto L18;
        r16.setBackgroundResource(R.drawable.bg_channel_setting);
    L18:
        RecycleImageView r17 = this.t;
        if (r17 == null) goto L21;
        r17.setBackgroundResource(R.drawable.bg_channel_setting);
    L21:
        r9 = this.u;
        if (r9 != null) goto L53;
        return;
    }

    public final void O3(@Nullable FromType r5, @Nullable TagBean r6) {
        if (r6 != null) goto L5;
    L19:
        ChannelPermissionSettingWindow.a r7 = this.k;
        if (r7 == null) goto L22;
        r7.up(1, null);
    L22:
        RecycleImageView r8 = this.n;
        if (r8 == null) goto L25;
        r8.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
    L25:
        RecycleImageView r9 = this.o;
        if (r9 == null) goto L28;
        r9.setBackgroundResource(R.drawable.bg_channel_setting);
    L28:
        TextView r10 = this.p;
        if (r10 == null) goto L34;
        String r11 = com.yy.base.utils.x0.k(R.string.short_tips_all_tag);
    L31:
        r10.setText(r11);
        return;
    L34:
        return;
    L5:
        if (com.yy.base.utils.r.e(r6.getMId()) == true) goto L19;
        ChannelPermissionSettingWindow.a r1 = this.k;
        if (r1 == null) goto L10;
        r1.up(2, r6.getMId());
    L10:
        RecycleImageView r2 = this.o;
        if (r2 == null) goto L13;
        r2.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
    L13:
        RecycleImageView r0 = this.n;
        if (r0 == null) goto L16;
        r0.setBackgroundResource(R.drawable.bg_channel_setting);
    L16:
        r10 = this.p;
        if (r10 == null) goto L33;
        r11 = r6.getMText();
        goto L31
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setUiCallback(@Nullable ChannelPermissionSettingWindow.a r1) {
        this.k = r1;
    }
}
