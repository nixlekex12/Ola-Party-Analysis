package com.yy.hiyo.bbs.home.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.home.bean.b;
import com.yy.hiyo.channel.base.h;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BaseItemBinder.ViewHolder<b> {

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final SVGAImageView h;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.home.viewholder.a$a, reason: collision with other inner class name */
    public static final class C1177a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        C1177a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            a.s(this.a).setVisibility(0);
            a.s(this.a).A();
        }
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.avatar)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.status);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.status)");
        this.c = (RecycleImageView) r1;
        View r2 = r3.findViewById(R.id.nick);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.nick)");
        this.d = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.content)");
        this.f = (YYTextView) r4;
        View r5 = r3.findViewById(R.id.peopleTv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.peopleTv)");
        this.g = (YYTextView) r5;
        View r6 = r3.findViewById(R.id.svgaFollowWave);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.svgaFollowWave)");
        this.h = (SVGAImageView) r6;
    }

    public static final /* synthetic */ SVGAImageView s(a r0) {
        return r0.h;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.h.A();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.h.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        t(r1);
    }

    public void t(@NotNull b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        g.R(this.b, r6.b().a() + x1.s(75), R.drawable.icon_avatar_default_female);
        k.J(this.g);
        k.E(this.c);
        this.d.setText(r6.b().b());
        this.h.I();
        k.E(this.h);
        if (CommonExtensionsKt.k(r6.c()) == false) goto L7;
        this.f.setText(x0.l(R.string.title_playing_game, new Object[]{r6.c()}));
        k.Y(this.c);
        RecycleImageView r7 = this.c;
        int r0 = R.drawable.icon_tag_game;
    L5:
        r7.setImageResource(r0);
        d r8 = null;
    L14:
        if (r8 == null) goto L17;
        DyResLoader.a.k(this.h, r8, new C1177a(this));
        return;
    L17:
        return;
    L7:
        if (r6.a().isRadio() == false) goto L10;
        this.f.setText(x0.l(R.string.title_live_name, new Object[]{r6.a().getName()}));
        k.Y(this.g);
        this.g.setText(String.valueOf(r6.a().getPlayerNum()));
        r8 = h.d;
        goto L14
    L10:
        if (CommonExtensionsKt.k(r6.a().getName()) == false) goto L12;
        this.f.setText(x0.l(R.string.title_party_name, new Object[]{r6.a().getName()}));
        k.Y(this.g);
        this.g.setText(String.valueOf(r6.a().getPlayerNum()));
        r8 = h.c;
        goto L14
    L12:
        this.f.setText(x0.k(R.string.title_online_for_chatting));
        k.Y(this.c);
        r7 = this.c;
        r0 = R.drawable.drawable_online;
        goto L5
    }
}
