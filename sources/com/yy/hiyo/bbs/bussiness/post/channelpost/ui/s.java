package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RadioGroup;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class s implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a d = null;

    @NotNull
    private final b a;
    private final int b;
    private final int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(int r1, int r2);
    }

    static {
        d = new a(null);
    }

    public s(@NotNull ChannelDetailInfo r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "channelInfo");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        this.a = r3;
        ChannelInfo r4 = r2.baseInfo;
        this.b = r4.postSyncRole;
        this.c = r4.postOperRole;
    }

    public static /* synthetic */ void a(s r0, com.yy.hiyo.bbs.databinding.p r1, View r2) {
        d(r0, r1, r2);
    }

    private final int b(RadioGroup r4) {
        if (r4.getCheckedRadioButtonId() != R.id.post_p_0) goto L6;
        return 1;
    L6:
        if (r4.getCheckedRadioButtonId() != R.id.post_p_1) goto L10;
        return 2;
    L10:
        if (r4.getCheckedRadioButtonId() != R.id.post_p_2) goto L13;
        return 3;
    L13:
        return 1;
    }

    private final int c(RadioGroup r4) {
        if (r4.getCheckedRadioButtonId() != R.id.top_p_0) goto L6;
        return 2;
    L6:
        if (r4.getCheckedRadioButtonId() != R.id.top_p_1) goto L9;
        return 1;
    L9:
        return 2;
    }

    private static final void d(s r1, com.yy.hiyo.bbs.databinding.p r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$binding");
        RadioGroup r4 = r2.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.whoCanPostView");
        int r5 = r1.b(r4);
        RadioGroup r6 = r2.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.whoCanTopView");
        int r7 = r1.c(r6);
        r1.a.a(r5, r7);
    }

    private final void e(Dialog r4) {
        Window r0 = r4.getWindow();
        WindowManager.LayoutParams r1 = null;
        if (r0 == null) goto L7;
        WindowManager r2 = r0.getWindowManager();
        if (r2 == null) goto L7;
        Display r3 = r2.getDefaultDisplay();
    L8:
        Window r5 = r4.getWindow();
        if (r5 == null) goto L11;
        r1 = r5.getAttributes();
    L11:
        Intrinsics.e(r1);
        r1.gravity = 80;
        if (r3 == null) goto L14;
        r1.width = r3.getWidth() * 1;
    L14:
        Window r6 = r4.getWindow();
        Intrinsics.e(r6);
        r6.setAttributes(r1);
        Window r7 = r4.getWindow();
        Intrinsics.e(r7);
        r7.clearFlags(131072);
        Window r8 = r4.getWindow();
        Intrinsics.e(r8);
        r8.setSoftInputMode(4);
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void f(RadioGroup r6, RadioGroup r7) {
        com.yy.base.logger.m.l("PostPermissionSettingDialog", "updatePermissionInfo postPerm: %s, topPerm: %s", new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)});
        int r1 = this.b;
        if (r1 != 1) goto L6;
        int r2 = R.id.post_p_0;
    L5:
        r6.check(r2);
    L11:
        int r8 = this.c;
        if (r8 != 2) goto L14;
    L13:
        r7.check(R.id.top_p_0);
        return;
    L14:
        if (r8 != 1) goto L13;
        r7.check(R.id.top_p_1);
        return;
    L6:
        if (r1 != 2) goto L9;
        r2 = R.id.post_p_1;
        goto L5
    L9:
        if (r1 != 3) goto L11;
        r2 = R.id.post_p_2;
        goto L5
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.z0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r7) {
        if (r7 == null) goto L13;
        Context r1 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L7
        final com.yy.hiyo.bbs.databinding.p r0 = com.yy.hiyo.bbs.databinding.p.c(r4, null, false);     // Catch: Exception -> L7
    L9:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(context, …nSettingBinding::inflate)");
        r7.setContentView(r0.b());
        e(r7);
        RadioGroup r8 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.whoCanPostView");
        RadioGroup r2 = r0.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.whoCanTopView");
        f(r8, r2);
        r0.f.setOnClickListener(new r(this, r0));
        return;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = com.yy.hiyo.bbs.databinding.p.c(r3, null, false);
        goto L9
    }
}
