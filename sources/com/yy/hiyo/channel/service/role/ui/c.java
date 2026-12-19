package com.yy.hiyo.channel.service.role.ui;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a c = null;

    @Nullable
    private final ChannelInfo a;

    @Nullable
    private final b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void onClick();
    }

    static {
        c = new a(null);
    }

    public c(@Nullable ChannelInfo r1, @Nullable b r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, c r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(Dialog r0, c r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        b r3 = r1.b;
        if (r3 == null) goto L6;
        r3.onClick();
        return;
    }

    private static final void d(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.k0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r4) {
        Intrinsics.checkNotNullParameter(r4, "dialog");
        r4.setContentView(R.layout.layout_family_apply_dialog);
        View.OnClickListener r0 = new com.yy.hiyo.channel.service.role.ui.a(r4, this);
        View.OnClickListener r1 = new com.yy.hiyo.channel.service.role.ui.b(r4);
        ((RecycleImageView) r4.findViewById(R.id.imClose)).setOnClickListener(r1);
        r4.findViewById(R.id.bgFamily).setOnClickListener(r0);
        RoundImageView r2 = (RoundImageView) r4.findViewById(R.id.imAvatar);
        YYTextView r3 = (YYTextView) r4.findViewById(R.id.tvFamilyName);
        ChannelInfo r5 = this.a;
        if (r5 == null) goto L5;
        com.yy.base.imageloader.g.Q(r2, r5.avatar);
        r3.setText(this.a.name);
    L5:
        r4.setCancelable(true);
    }
}
