package com.yy.hiyo.channel.plugins.audiopk.pk.join;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class JoinAnimView extends YYLinearLayout {

    @NotNull
    private final CircleImageView a;

    @NotNull
    private final YYTextView b;

    @JvmOverloads
    public JoinAnimView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public JoinAnimView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View.inflate(r2, getLayoutId(), this);
        View r5 = findViewById(R.id.pk_join_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.pk_join_avatar_iv)");
        CircleImageView r6 = (CircleImageView) r5;
        this.a = r6;
        View r7 = findViewById(R.id.pk_join_num_tv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.pk_join_num_tv)");
        this.b = (YYTextView) r7;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(20.0f)));
        setLayoutDirection(3);
        setOrientation(0);
        r6.setBorderWidth(w0.d(1.0f));
    }

    public /* synthetic */ JoinAnimView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public int getLayoutId() {
        return R.layout.layout_channel_audio_pk_join_anim_v;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public final void r(int r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        CircleImageView r0 = this.a;
        if (r3 != TeamTheme.TEAM_THEME_ICE.getValue()) goto L5;
        int r6 = R.color.color_0AF4FE;
    L6:
        r0.setBorderColor(x0.b(r6));
        YYTextView r7 = this.b;
        StringBuilder r1 = new StringBuilder();
        r1.append('+');
        r1.append(r5);
        r7.setText(r1.toString());
        g.Q(this.a, r4 + x1.t(75, true));
        return;
    L5:
        r6 = R.color.color_FF6464;
        goto L6
    }

    public final void setTextVisibility(int r2) {
        this.b.setVisibility(r2);
    }
}
