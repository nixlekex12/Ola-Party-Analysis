package com.yy.hiyo.channel.component.invite.friend.share;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends YYConstraintLayout implements j {

    @NotNull
    private static final C1299a l = null;

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private final CircleImageView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.share.a$a, reason: collision with other inner class name */
    private static final class C1299a {
        private C1299a() {
        }

        public /* synthetic */ C1299a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.f {
        final /* synthetic */ a a;
        final /* synthetic */ Function0<Unit> b;

        b(a r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            this.a.setMBgDone(true);
            a.r3(this.a, this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            this.a.setMBgDone(true);
            m.l("ChannelGameShareImageLayout", "channel share image, load bg failed", new Object[0]);
            a.r3(this.a, this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public static final class c implements com.yy.base.imageloader.g.f {
        final /* synthetic */ a a;
        final /* synthetic */ Function0<Unit> b;

        c(a r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            this.a.setMIconDone(true);
            a.r3(this.a, this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            this.a.setMIconDone(true);
            m.l("ChannelGameShareImageLayout", "channel share image, load avatar failed", new Object[0]);
            a.r3(this.a, this.b);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    static {
        l = new C1299a(null);
    }

    public a(@Nullable Context r2) {
        super(r2);
        View.inflate(r2, R.layout.channel_share_image_layout_game, this);
        View r3 = findViewById(R.id.riv_bg);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.riv_bg)");
        this.d = (RecycleImageView) r3;
        View r4 = findViewById(R.id.civ_avatar);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.civ_avatar)");
        this.f = (CircleImageView) r4;
        View r5 = findViewById(R.id.tv_nickname);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tv_nickname)");
        this.g = (YYTextView) r5;
        View r6 = findViewById(R.id.tv_channel_name);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_channel_name)");
        this.h = (YYTextView) r6;
        View r7 = findViewById(R.id.tv_user_num);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_user_num)");
        this.i = (YYTextView) r7;
    }

    public static final /* synthetic */ void r3(a r0, Function0 r1) {
        r0.s3(r1);
    }

    private final void s3(Function0<Unit> r2) {
        if (this.j == true) goto L5;
        return;
    L5:
        if (this.k == false) goto L9;
        r2.invoke();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.share.j
    @NotNull
    public View getLayout() {
        return this;
    }

    public final boolean getMBgDone() {
        return this.j;
    }

    @NotNull
    public final CircleImageView getMCivAvatar() {
        return this.f;
    }

    public final boolean getMIconDone() {
        return this.k;
    }

    @NotNull
    public final RecycleImageView getMRivBg() {
        return this.d;
    }

    @NotNull
    public final YYTextView getMTvChannelName() {
        return this.h;
    }

    @NotNull
    public final YYTextView getMTvNickname() {
        return this.g;
    }

    @NotNull
    public final YYTextView getMTvUserNum() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.share.j
    public void p(@NotNull InviteData r19, @NotNull Function0<Unit> r20) {
        Intrinsics.checkNotNullParameter(r19, "inviteData");
        Intrinsics.checkNotNullParameter(r20, "callback");
        g0 r3 = (g0) ServiceManagerProxy.getService(g0.class);
        String r4 = null;
        if (r3 == null) goto L5;
        UserInfoKS r5 = r3.u3(r19.g);
    L6:
        if (r5 == null) goto L10;
        String r6 = r5.nick;
        if (r6 == null) goto L10;
        this.g.setText(r6);
    L10:
        this.h.setText(r19.d);
        boolean r10 = false;
        this.i.setText(x0.l(R.string.channel_share_image_layout_game_online, new Object[]{Integer.valueOf(r19.v)}));
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        if (r7 != null) goto L13;
        String r12 = null;
    L18:
        if (r12 != null) goto L20;
    L21:
        r10 = true;
    L22:
        if (r10 == false) goto L24;
        this.j = true;
    L25:
        CircleImageView r8 = this.f;
        if (r5 == null) goto L28;
        r4 = r5.avatar;
    L28:
        com.yy.base.imageloader.g.E(r8, r4, 64, 64, R.drawable.shape_channel_share_image_layout_avatar_default_bg, new c(this, r20));
        return;
    L24:
        com.yy.base.imageloader.g.G(this.d, r12, 360, 360, null, null, new b(this, r20));
        goto L25
    L20:
        if (kotlin.text.h.C(r12) == false) goto L22;
    L13:
        if ((r7 instanceof na) == false) goto L15;
        String r1 = ((na) r7).a(r19.y);
    L16:
        r12 = r1;
        goto L18
    L15:
        r1 = null;
        goto L16
    L5:
        r5 = null;
        goto L6
    }

    public final void setMBgDone(boolean r1) {
        this.j = r1;
    }

    public final void setMIconDone(boolean r1) {
        this.k = r1;
    }
}
