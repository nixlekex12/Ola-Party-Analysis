package com.yy.hiyo.component.publicscreen.holder;

import android.os.CountDownTimer;
import android.os.Message;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends e<FamilyCallMsg> {

    @Nullable
    private final YYThemeTextView A;

    @Nullable
    private final YYThemeTextView B;
    private final boolean s;

    @Nullable
    private CountDownTimer t;

    @Nullable
    private FamilyCallMsg u;

    @NotNull
    private final String v;
    private final int w;
    private final int x;

    @Nullable
    private final YYThemeTextView y;

    @Nullable
    private final CircleImageView z;

    public static final class a extends CountDownTimer {
        final /* synthetic */ YYThemeTextView a;
        final /* synthetic */ a1 b;

        a(long r1, YYThemeTextView r3, a1 r4) {
            this.a = r3;
            this.b = r4;
            super(r1, 1000);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            a1.k0(this.b, this.a);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r4) {
            String r5 = com.yy.base.utils.s1.g(r4, "min:sec");
            YYThemeTextView r6 = this.a;
            if (r6 == null) goto L7;
            r6.setText(com.yy.base.utils.x0.l(R.string.btn_family_call_join_room, new Object[]{r5}));
            return;
        }
    }

    public a1(@NotNull View r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        super(r2, r3);
        this.s = r4;
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        this.v = r5;
        this.x = 1;
        YYThemeTextView r6 = (YYThemeTextView) r2.findViewById(R.id.actionView);
        this.y = r6;
        this.z = (CircleImageView) r2.findViewById(R.id.ownerAvatarView);
        this.A = (YYThemeTextView) r2.findViewById(R.id.descriptionView);
        this.B = (YYThemeTextView) r2.findViewById(R.id.ownerNameView);
        if (r6 == null) goto L10;
        r6.setOnClickListener(new z0(this));
        return;
    L10:
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public static /* synthetic */ void i0(a1 r0, View r1) {
        j0(r0, r1);
    }

    private static final void j0(a1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n0();
    }

    public static final /* synthetic */ void k0(a1 r0, YYThemeTextView r1) {
        r0.m0(r1);
    }

    private final void m0(YYThemeTextView r2) {
        if (r2 == null) goto L5;
        r2.setEnabled(false);
        r2.setText(com.yy.base.utils.x0.k(R.string.tips_channel_notice_status_expired));
        r2.setBackgroundResource(R.drawable.shape_chat_mora_pk_gray);
        return;
    }

    private final void n0() {
        FamilyCallMsg r0 = this.u;
        if (r0 != null) goto L5;
        return;
    L5:
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.channel.base.bean.a.W;
        if (this.s == false) goto L8;
        int r2 = this.x;
    L9:
        r1.arg1 = r2;
        r1.obj = r0;
        com.yy.hiyo.component.publicscreen.callback.e r3 = this.d;
        if (r3 == null) goto L12;
        r3.b(r1);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "call_news_click").p("pg_location", this.v));
        return;
    L8:
        r2 = this.w;
        goto L9
    }

    private final void o0(long r2, YYThemeTextView r4) {
        CountDownTimer r0 = this.t;
        if (r0 == null) goto L7;
        if (r0 == null) goto L6;
        r0.cancel();
    L6:
        this.t = null;
    L7:
        a r1 = new a(r2, r4, this);
        this.t = r1;
        r1.start();
    }

    private final void r0() {
        long r0 = com.yy.base.utils.s1.k();
        FamilyCallMsg r2 = this.u;
        if (r2 == null) goto L11;
        long r3 = (r2.getEndTime() * 1000) - r0;
        YYThemeTextView r1 = this.y;
        if (r3 <= 0) goto L9;
        if (r1 == null) goto L8;
        r1.setEnabled(true);
        r1.setBackgroundResource(R.drawable.shape_family_get_lucky_bag_btn);
    L8:
        o0(r3, this.y);
        return;
    L9:
        m0(r1);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        l0((FamilyCallMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        r0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        CountDownTimer r0 = this.t;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.t = null;
    }

    public void l0(@NotNull FamilyCallMsg r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "newData");
        super.A(r4, r5);
        this.u = r4;
        com.yy.base.imageloader.g.Q(this.z, r4.getOwnerAvatar());
        YYThemeTextView r6 = this.A;
        if (r6 == null) goto L6;
        r6.setText(r4.getDesc());
    L6:
        YYThemeTextView r7 = this.B;
        if (r7 == null) goto L10;
        r7.setText(com.yy.base.utils.x0.l(R.string.tips_channel_owner, new Object[]{r4.getOwnerNick()}));
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "call_news_show").p("pg_location", this.v));
    }
}
