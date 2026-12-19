package com.yy.hiyo.channel.component.theme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.r;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.Background;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class ThemeAvatarView extends IThemeAvatarView {

    @NotNull
    private final r a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    public static final class a implements g.d {
        final /* synthetic */ ThemeAvatarView a;

        a(ThemeAvatarView r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r4) {
            if (r4 == null) goto L5;
            ThemeAvatarView r0 = this.a;
            ThemeAvatarView.b(r0).g.setBackground(new BitmapDrawable(r0.getResources(), r4));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    @JvmOverloads
    public ThemeAvatarView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        r r7 = r.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…meAvatarBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = r.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ThemeAvatarView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ r b(ThemeAvatarView r0) {
        return r0.a;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    private final void onAvatarChanged(com.yy.base.event.kvo.b r3) {
        String r4 = (String) r3.o();
        RoundImageView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.avatar");
        com.yy.weight.extensions.k.q(r0, r4, 80, 80);
        m.l("ThemeAvatarView", "avatar " + r4, new Object[0]);
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    private final void onNickChanged(com.yy.base.event.kvo.b r3) {
        String r4 = (String) r3.o();
        this.a.g.setText(r4);
        m.l("ThemeAvatarView", "nick " + r4, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.component.theme.IThemeAvatarView
    public void a(@NotNull f r4, @NotNull Background r5, float r6) {
        Intrinsics.checkNotNullParameter(r4, "useAt");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        m.l("ThemeAvatarView", "setData " + ThemeAvatarViewKt.a(r5), new Object[0]);
        com.yy.base.event.kvo.helper.a r7 = this.b;
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r1 = r5.expand.user_info.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "data.expand.user_info.uid");
        r7.d(r0.u3(r1.longValue()));
        RecycleImageView r8 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.avatarBg");
        com.yy.weight.extensions.k.q(r8, r5.expand.user_info.frame_avatar, 100, 100);
        g.I(getContext(), r5.expand.user_info.frame_nick, new a(this), w0.d(170), w0.d(28));
        this.a.g.setTextSize(r6);
    }
}
