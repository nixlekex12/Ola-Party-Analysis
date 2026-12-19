package com.yy.hiyo.channel.component.invite.friend.share;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.LayoutRes;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends YYConstraintLayout implements j {

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ Function0<Unit> a;

        a(Function0<Unit> r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            this.a.invoke();
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("ChannelShareImageLayout", "channel share image, load avatar failed", new Object[0]);
            this.a.invoke();
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public i(@LayoutRes int r1, @Nullable Context r2) {
        super(r2);
        View.inflate(r2, r1, this);
        View r3 = findViewById(R.id.civ_avatar);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.civ_avatar)");
        this.d = (CircleImageView) r3;
        View r4 = findViewById(R.id.tv_nickname);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.tv_nickname)");
        this.f = (YYTextView) r4;
        View r5 = findViewById(R.id.tv_channel_name);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_channel_name)");
        this.g = (YYTextView) r5;
        View r6 = findViewById(R.id.tv_user_num);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_user_num)");
        this.h = (YYTextView) r6;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.share.j
    @NotNull
    public View getLayout() {
        return this;
    }

    @NotNull
    public final CircleImageView getMCivAvatar() {
        return this.d;
    }

    @NotNull
    public final YYTextView getMTvChannelName() {
        return this.g;
    }

    @NotNull
    public final YYTextView getMTvNickname() {
        return this.f;
    }

    @NotNull
    public final YYTextView getMTvUserNum() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.share.j
    public void p(@NotNull InviteData r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "inviteData");
        Intrinsics.checkNotNullParameter(r6, "callback");
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L5;
        UserInfoKS r1 = r0.u3(r5.g);
    L6:
        if (r1 == null) goto L10;
        String r2 = r1.nick;
        if (r2 == null) goto L10;
        this.f.setText(r2);
    L10:
        this.g.setText(r5.d);
        this.h.setText(String.valueOf(r5.v));
        com.yy.base.imageloader.g.P(this.d, R.drawable.shape_channel_share_image_layout_avatar_default_bg);
        CircleImageView r7 = this.d;
        if (r1 == null) goto L13;
        String r3 = r1.avatar;
    L14:
        com.yy.base.imageloader.g.V(r7, r3, null, null, new a(r6));
        return;
    L13:
        r3 = null;
        goto L14
    L5:
        r1 = null;
        goto L6
    }
}
