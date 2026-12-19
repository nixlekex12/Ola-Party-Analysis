package com.yy.hiyo.mixmodule.shortcut;

import android.app.Dialog;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f, View.OnClickListener {

    @Nullable
    private Dialog a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private RoundImageView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private InterfaceC2106a h;

    @Nullable
    private String i;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.shortcut.a$a, reason: collision with other inner class name */
    public interface InterfaceC2106a {
        void a();

        void b();

        void c();
    }

    public a(@NotNull String r2, @Nullable InterfaceC2106a r3) {
        Intrinsics.checkNotNullParameter(r2, "iconUrl");
        this.h = r3;
        this.i = r2;
    }

    public final void a(boolean r2) {
        RecycleImageView r0 = this.b;
        if (r0 == null) goto L10;
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public final void b(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r3, "create");
        Intrinsics.checkNotNullParameter(r4, "other");
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        YYTextView r5 = this.f;
        if (r5 == null) goto L11;
        r5.setText(r3);
    L11:
        if (p1.E(r4) == false) goto L15;
        YYTextView r6 = this.g;
        if (r6 == null) goto L23;
        k.E(r6);
        return;
    L23:
        return;
    L15:
        YYTextView r7 = this.g;
        if (r7 == null) goto L18;
        k.Y(r7);
    L18:
        YYTextView r8 = this.g;
        if (r8 == null) goto L25;
        r8.setText(r4);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.c0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a = r2;
        r2.setContentView(R.layout.dialog_create_short_cut);
        r2.setCancelable(false);
        r2.setCanceledOnTouchOutside(false);
        this.b = (RecycleImageView) r2.findViewById(R.id.btn_close);
        this.c = (RoundImageView) r2.findViewById(R.id.game_icon);
        this.d = (YYTextView) r2.findViewById(R.id.content);
        this.f = (YYTextView) r2.findViewById(R.id.btn_create);
        this.g = (YYTextView) r2.findViewById(R.id.btn_other);
        com.yy.base.imageloader.g.Q(this.c, this.i);
        RecycleImageView r3 = this.b;
        if (r3 == null) goto L7;
        r3.setOnClickListener(this);
    L7:
        YYTextView r4 = this.f;
        if (r4 == null) goto L10;
        r4.setOnClickListener(this);
    L10:
        YYTextView r5 = this.g;
        if (r5 == null) goto L14;
        r5.setOnClickListener(this);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        if (Intrinsics.c(r2, this.b) == false) goto L11;
        Dialog r3 = this.a;
        if (r3 == null) goto L7;
        r3.dismiss();
    L7:
        InterfaceC2106a r4 = this.h;
        if (r4 == null) goto L27;
        r4.c();
        return;
    L27:
        return;
    L11:
        if (Intrinsics.c(r2, this.f) == false) goto L19;
        Dialog r5 = this.a;
        if (r5 == null) goto L15;
        r5.dismiss();
    L15:
        InterfaceC2106a r6 = this.h;
        if (r6 == null) goto L29;
        r6.a();
        return;
    L29:
        return;
    L19:
        if (Intrinsics.c(r2, this.g) == false) goto L31;
        Dialog r7 = this.a;
        if (r7 == null) goto L23;
        r7.dismiss();
    L23:
        InterfaceC2106a r8 = this.h;
        if (r8 == null) goto L32;
        r8.b();
        return;
    L32:
        return;
    }
}
