package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private g a;

    @Nullable
    private CommonStatusLayout b;

    public i() {
        this.a = new g();
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        b(r0, r1);
    }

    private static final void b(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void c(@Nullable List<? extends UserInfoKS> r2) {
        CommonStatusLayout r0 = this.b;
        if (r0 == null) goto L5;
        r0.hideLoading();
    L5:
        if (r2 != null) goto L7;
    L16:
        CommonStatusLayout r3 = this.b;
        if (r3 == null) goto L21;
        r3.showNoData();
        return;
    L21:
        return;
    L7:
        if (r2.size() == 0) goto L16;
        g r1 = this.a;
        if (r1 == null) goto L12;
        r1.setData(r2);
    L12:
        g r4 = this.a;
        if (r4 == null) goto L20;
        r4.notifyDataSetChanged();
        return;
    }

    public final void d() {
        CommonStatusLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.showLoading();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r7) {
        Window r0 = null;
        if (r7 == null) goto L5;
        Context r1 = r7.getContext();
    L6:
        View r2 = LayoutInflater.from(r1).inflate(R.layout.layout_room_member, null);
        RecyclerView r3 = (RecyclerView) r2.findViewById(R.id.rv_room_member);
        RecycleImageView r4 = (RecycleImageView) r2.findViewById(R.id.rv_room_member_close);
        this.b = (CommonStatusLayout) r2.findViewById(R.id.csl_room_member);
        if (r7 == null) goto L9;
        Context r5 = r7.getContext();
    L10:
        r3.setLayoutManager(new LinearLayoutManager(r5));
        r3.setAdapter(this.a);
        if (r7 == null) goto L13;
        r7.setContentView(r2);
    L13:
        if (r7 == null) goto L17;
        Window r6 = r7.getWindow();
        if (r6 == null) goto L17;
        WindowManager.LayoutParams r8 = r6.getAttributes();
    L18:
        if (r8 == null) goto L21;
        r8.alpha = 0.9f;
    L21:
        if (r8 == null) goto L24;
        r8.gravity = 80;
    L24:
        if (r7 == null) goto L26;
        Context r9 = r7.getContext();
    L27:
        Display r10 = q1.r(r9).getDefaultDisplay();
        if (r8 == null) goto L31;
        r8.width = r10.getWidth();
    L31:
        if (r8 == null) goto L34;
        r8.height = w0.d(500.0f);
    L34:
        if (r7 == null) goto L36;
        r0 = r7.getWindow();
    L36:
        if (r0 == null) goto L39;
        r0.setAttributes(r8);
    L39:
        r4.setOnClickListener(new h(r7));
        return;
    L26:
        r9 = null;
    L17:
        r8 = null;
        goto L18
    L9:
        r5 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }
}
