package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.component.setting.page.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelPermissionSettingWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final u a;

    @Nullable
    private a b;

    @Nullable
    private LinearLayout c;

    @Nullable
    private com.yy.hiyo.im.base.f d;

    public interface a {
        void FE(@NotNull FromType r1, @Nullable TagBean r2);

        void L0();

        void bl(int r1);

        void up(int r1, @Nullable String r2);
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ ChannelPermissionSettingWindow a;

        b(ChannelPermissionSettingWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            com.yy.hiyo.im.base.f r0 = ChannelPermissionSettingWindow.wc(this.a);
            if (r0 == null) goto L6;
            r0.Ud(r2);
            return;
        }
    }

    public ChannelPermissionSettingWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull com.yy.hiyo.im.base.f r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r2, r3, "ChannelPermissionSettingWindow");
        this.d = r4;
        setBackgroundColor(x0.b(R.color.white));
        YYLinearLayout r5 = new YYLinearLayout(r2);
        this.c = r5;
        r5.setOrientation(1);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout r7 = this.c;
        if (r7 == null) goto L6;
        r7.setLayoutParams(r6);
    L6:
        xc();
        u r8 = new u(r2);
        this.a = r8;
        LinearLayout r9 = this.c;
        if (r9 == null) goto L9;
        r9.addView(r8);
    L9:
        getBaseLayer().addView(this.c);
    }

    private static final void Ac(ChannelPermissionSettingWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.L0();
        return;
    }

    public static /* synthetic */ void uc(ChannelPermissionSettingWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.im.base.f wc(ChannelPermissionSettingWindow r0) {
        return r0.d;
    }

    private final void xc() {
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(48.0f)));
        r0.C3(R.drawable.icon_nav_back, new j(this));
        r0.setBottomLineVisibility(true);
        r0.setLeftTitle(x0.k(R.string.short_tips_permission_setting));
        r0.setRightBtn(x0.k(R.string.btn_voice_room_history_sure));
        r0.setRightBtnPadding(w0.d(15.0f));
        r0.setRightBtnColor(Color.parseColor("#ffc102"));
        r0.setOnClickListener(new b(this));
        LinearLayout r1 = this.c;
        if (r1 == null) goto L6;
        r1.addView(r0);
        return;
    }

    public final void Bc(@Nullable FromType r2, @Nullable TagBean r3) {
        u r0 = this.a;
        if (r0 == null) goto L6;
        r0.O3(r2, r3);
        return;
    }

    @NotNull
    public final u getPage() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setUiCallback(@Nullable a r2) {
        this.b = r2;
        u r0 = this.a;
        if (r0 == null) goto L6;
        r0.setUiCallback(r2);
        return;
    }
}
