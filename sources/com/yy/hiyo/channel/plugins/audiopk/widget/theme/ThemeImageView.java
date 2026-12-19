package com.yy.hiyo.channel.plugins.audiopk.widget.theme;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.e0;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ThemeImageView extends RecycleImageView {

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.widget.theme.a m;
    private int n;

    public static final class a implements f {
        final /* synthetic */ ThemeImageView a;

        a(ThemeImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r2, boolean r3, @Nullable com.yy.hiyo.dyres.inner.d r4, @Nullable Integer r5) {
            if (r2 != ThemeImageView.n(this.a)) goto L5;
            return;
        L5:
            ThemeImageView.p(this.a, r2);
            ThemeImageView.o(this.a, r3, r5, r4);
        }
    }

    @JvmOverloads
    public ThemeImageView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ThemeImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.n = TeamTheme.TEAM_THEME_NONE.getValue();
    }

    public /* synthetic */ ThemeImageView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ int n(ThemeImageView r0) {
        return r0.n;
    }

    public static final /* synthetic */ void o(ThemeImageView r0, boolean r1, Integer r2, com.yy.hiyo.dyres.inner.d r3) {
        r0.q(r1, r2, r3);
    }

    public static final /* synthetic */ void p(ThemeImageView r0, int r1) {
        r0.n = r1;
    }

    private final void q(boolean r2, Integer r3, com.yy.hiyo.dyres.inner.d r4) {
        if (e0.i() == false) goto L7;
        if (r2 == true) goto L6;
        r2 = true;
        goto L7
    L6:
        r2 = false;
    L7:
        if (r2 == false) goto L9;
        float r5 = -1.0f;
    L10:
        setScaleX(r5);
        if (r3 != null) goto L13;
    L22:
        if (r4 == null) goto L27;
        DyResLoader.a.f(this, r4);
        return;
    L27:
        return;
    L13:
        if (r3.intValue() <= 0) goto L22;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.a r6 = this.m;
        if (r6 == null) goto L17;
        Boolean r7 = Boolean.valueOf(r6.b());
    L19:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L21;
        setBackgroundResource(r3.intValue());
        return;
    L21:
        setImageResource(r3.intValue());
        return;
    L17:
        r7 = null;
        goto L19
    L9:
        r5 = 1.0f;
        goto L10
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setThemeBuilder(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.a r3 = r2.a();
        this.m = r3;
        Intrinsics.e(r3);
        r3.a(new a(this));
    }
}
