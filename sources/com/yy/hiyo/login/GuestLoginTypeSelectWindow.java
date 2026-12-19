package com.yy.hiyo.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.service.apppolicy.AppPolicyModuleData;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public final class GuestLoginTypeSelectWindow extends LoginTypeSelectWindow {
    public GuestLoginTypeSelectWindow(@Nullable Context r2, @NotNull JLoginTypeInfo r3, @NotNull AppPolicyModuleData r4, @NotNull f r5) {
        Intrinsics.checkNotNullParameter(r3, "loginTypeInfo");
        Intrinsics.checkNotNullParameter(r4, "appPolicyModuleData");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        super(r2, r3, r4, r5);
        setSingleTop(false);
        setTransparent(true);
    }

    public static /* synthetic */ void Kd(View r0) {
        Ld(r0);
    }

    private static final void Ld(View r0) {
    }

    @Override // com.yy.hiyo.login.LoginTypeSelectWindow
    protected void cd() {
        super.cd();
        this.d.setText(com.yy.base.utils.x0.k(R.string.login_game_tip));
        this.d.setCompoundDrawablesRelative(null, null, null, null);
        findViewById(R.id.bgImageView).setVisibility(8);
        setOnClickListener(new d());
        RecycleImageView r0 = new RecycleImageView(getContext());
        com.yy.weight.extensions.k.r(r0, R.drawable.game_newuser_login_logo);
        r0.setId(View.generateViewId());
        this.k.addView(r0);
        androidx.constraintlayout.widget.b r2 = new androidx.constraintlayout.widget.b();
        ConstraintLayout r3 = this.k;
        if (r3 == null) goto L6;
        r2.l(r3);
        r2.o(r0.getId(), 3, 0, 3, com.yy.base.utils.w0.d(169.0f));
        r2.i(r0.getId(), 0);
        r2.d(this.k);
    L6:
        if (kotlin.text.h.A(Uri.parse(com.yy.base.utils.d1.p("facebook_deeplink", "")).getQueryParameter("sex"), "2", false, 2, null) == false) goto L8;
        this.d.setText(com.yy.base.utils.x0.k(R.string.login_game_female_tip));
    L8:
        ((YYImageView) this.k.findViewById(R.id.close)).setImageResource(R.drawable.login_close_1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.g;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    protected void onWindowStateChange(byte r2) {
        super.onWindowStateChange(r2);
        if (r2 != 1) goto L6;
        setBackgroundResource(R.color.color_white_95);
        return;
    }
}
