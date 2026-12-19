package com.yy.hiyo.channel.module.secretcall;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends YYFrameLayout {

    @NotNull
    private YYEditText a;

    @NotNull
    private View b;

    @NotNull
    private YYTextView c;

    @NotNull
    private YYTextView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private YYTextView i;

    @NotNull
    private YYTextView j;

    @NotNull
    private YYTextView k;

    @NotNull
    private YYEditText l;

    public n(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2);
        View r3 = LayoutInflater.from(getContext()).inflate(R.layout.secret_call_test_layout, this);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context).inflate(R.…t_call_test_layout, this)");
        this.b = r3;
        View r4 = r3.findViewById(R.id.otherUidView);
        Intrinsics.checkNotNullExpressionValue(r4, "page.findViewById(R.id.otherUidView)");
        this.a = (YYEditText) r4;
        View r5 = this.b.findViewById(R.id.startMatchBtn);
        Intrinsics.checkNotNullExpressionValue(r5, "page.findViewById(R.id.startMatchBtn)");
        this.c = (YYTextView) r5;
        View r6 = this.b.findViewById(R.id.cancelMatchBtn);
        Intrinsics.checkNotNullExpressionValue(r6, "page.findViewById(R.id.cancelMatchBtn)");
        this.d = (YYTextView) r6;
        View r7 = this.b.findViewById(R.id.openMicBtn);
        Intrinsics.checkNotNullExpressionValue(r7, "page.findViewById(R.id.openMicBtn)");
        this.f = (YYTextView) r7;
        View r8 = this.b.findViewById(R.id.closeMicBtn);
        Intrinsics.checkNotNullExpressionValue(r8, "page.findViewById(R.id.closeMicBtn)");
        this.g = (YYTextView) r8;
        View r9 = this.b.findViewById(R.id.openSpeakerBtn);
        Intrinsics.checkNotNullExpressionValue(r9, "page.findViewById(R.id.openSpeakerBtn)");
        this.h = (YYTextView) r9;
        View r10 = this.b.findViewById(R.id.closeSpeakerBtn);
        Intrinsics.checkNotNullExpressionValue(r10, "page.findViewById(R.id.closeSpeakerBtn)");
        this.i = (YYTextView) r10;
        View r11 = this.b.findViewById(R.id.mockShowDialogBtn);
        Intrinsics.checkNotNullExpressionValue(r11, "page.findViewById(R.id.mockShowDialogBtn)");
        this.j = (YYTextView) r11;
        View r12 = this.b.findViewById(R.id.playSoundBtn);
        Intrinsics.checkNotNullExpressionValue(r12, "page.findViewById(R.id.playSoundBtn)");
        this.k = (YYTextView) r12;
        View r13 = this.b.findViewById(R.id.soundTypeView);
        Intrinsics.checkNotNullExpressionValue(r13, "page.findViewById(R.id.soundTypeView)");
        this.l = (YYEditText) r13;
        wc();
    }

    private static final void Ac(View r4) {
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.d.Q0;
        Bundle r0 = new Bundle();
        r0.putLong("targetUid", 0);
        r0.putBoolean("open", false);
        r5.setData(r0);
        v.r().v(r5);
    }

    private static final void Bc(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.R0;
        Bundle r0 = new Bundle();
        r0.putBoolean("open", true);
        r4.setData(r0);
        v.r().v(r4);
    }

    private static final void Cc(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.R0;
        Bundle r0 = new Bundle();
        r0.putBoolean("open", false);
        r4.setData(r0);
        v.r().v(r4);
    }

    private static final void Ec(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.S0;
        Bundle r0 = new Bundle();
        r0.putBoolean("open", true);
        r4.setData(r0);
        v.r().v(r4);
    }

    private static final void Fc(View r3) {
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.S0;
        Bundle r0 = new Bundle();
        r0.putBoolean("open", false);
        r4.setData(r0);
        v.r().v(r4);
    }

    private static final void Ic(n r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Editable r6 = r4.a.getText();
        if (r6 != null) goto L5;
    L8:
        boolean r7 = true;
    L9:
        if (r7 == false) goto L12;
        ToastUtils.q(com.yy.base.g.b, "请填写uid", 0);
        return;
    L12:
        long r0 = Long.parseLong(r4.a.getText().toString());
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.p.d;
        Bundle r2 = new Bundle();
        r2.putInt("inviteType", -1);
        r2.putString("inviteMatchId", "");
        r2.putString("mathId", "");
        r2.putLong("otherUid", r0);
        r8.setData(r2);
        v.r().v(r8);
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r7 = false;
        goto L9
    }

    private static final void Jc(n r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Editable r4 = r2.l.getText();
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L12;
        ToastUtils.q(com.yy.base.g.b, "请填写type", 0);
        return;
    L12:
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.T0;
        Bundle r0 = new Bundle();
        r0.putString("soundType", r2.l.getText().toString());
        r6.setData(r0);
        v.r().v(r6);
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r5 = false;
        goto L9
    }

    public static /* synthetic */ void gc(View r0) {
        Cc(r0);
    }

    public static /* synthetic */ void hc(n r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void jc(View r0) {
        Ec(r0);
    }

    public static /* synthetic */ void lc(n r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void mc(View r0) {
        Bc(r0);
    }

    public static /* synthetic */ void pc(View r0) {
        Fc(r0);
    }

    public static /* synthetic */ void qc(View r0) {
        Ac(r0);
    }

    public static /* synthetic */ void uc(n r0, View r1) {
        xc(r0, r1);
    }

    private static final void xc(n r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Editable r6 = r4.a.getText();
        if (r6 != null) goto L5;
    L8:
        boolean r7 = true;
    L9:
        if (r7 == false) goto L12;
        ToastUtils.q(com.yy.base.g.b, "请填写uid", 0);
        return;
    L12:
        String r8 = r4.a.getText().toString();
        Message r9 = Message.obtain();
        r9.what = com.yy.appbase.a.d.Q0;
        Bundle r0 = new Bundle();
        r0.putLong("targetUid", Long.parseLong(r8));
        r0.putBoolean("open", true);
        r9.setData(r0);
        v.r().v(r9);
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r7 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void wc() {
        this.c.setOnClickListener(new f(this));
        this.d.setOnClickListener(new g());
        this.f.setOnClickListener(new h());
        this.g.setOnClickListener(new i());
        this.h.setOnClickListener(new j());
        this.i.setOnClickListener(new k());
        this.j.setOnClickListener(new l(this));
        this.k.setOnClickListener(new m(this));
    }
}
