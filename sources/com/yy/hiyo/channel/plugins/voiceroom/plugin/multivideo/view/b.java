package com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements f {

    @Nullable
    private a a;

    public interface a {
        void n();
    }

    public b() {
    }

    public static /* synthetic */ void a(b r0, View r1) {
        b(r0, r1);
    }

    private static final void b(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public final void c(@Nullable a r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.d0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Window r0 = r3.getWindow();
        r3.setCanceledOnTouchOutside(true);
        r3.setCancelable(true);
        if (r0 != null) goto L7;
        return;
    L7:
        r0.setContentView(R.layout.dialog_force_leave);
        ((TextView) r0.findViewById(R.id.joinTv)).setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo.view.a(this));
    }
}
