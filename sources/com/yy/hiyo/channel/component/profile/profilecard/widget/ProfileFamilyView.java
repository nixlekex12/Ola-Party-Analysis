package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.databinding.v1;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ProfileFamilyView extends YYLinearLayout {

    @NotNull
    private final v1 a;

    @Nullable
    private String b;

    @Nullable
    private ChannelInfo c;

    @Nullable
    private z d;

    @Nullable
    private a f;

    public interface a {
        void a();

        void onJump(@Nullable String r1);
    }

    public ProfileFamilyView(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        v1 r6 = v1.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ilyGroupBinding::inflate)");
        this.a = r6;
        setBackgroundResource(R.drawable.bg_profile_family);
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(60.0f)));
        setVisibility(8);
        YYTextView r0 = r6.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvMember");
        k.H(r0);
        YYTextView r7 = r6.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvScore");
        k.H(r7);
        setOnClickListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = v1.b(r8, this);
        goto L7
    }

    private final void A(String r3, z r4) {
        ((n) ServiceManagerProxy.getService(n.class)).H0(r3, new ProfileFamilyView$setBadge$1(this, r4));
    }

    public static /* synthetic */ void r(ProfileFamilyView r0, View r1) {
        s(r0, r1);
    }

    private static final void s(ProfileFamilyView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "mini_family_name_click"));
        a r4 = r2.f;
        if (r4 == null) goto L10;
        z r5 = r2.d;
        if (r5 == null) goto L7;
        String r6 = r5.d();
    L8:
        r4.onJump(r6);
        return;
    L7:
        r6 = null;
        goto L8
    }

    public static final /* synthetic */ v1 u(ProfileFamilyView r0) {
        return r0.a;
    }

    public static final /* synthetic */ a z(ProfileFamilyView r0) {
        return r0.f;
    }

    public final void B(@NotNull ChannelInfo r7, @Nullable z r8) {
        Intrinsics.checkNotNullParameter(r7, "channelItem");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "mini_family_name_show"));
        this.c = r7;
        this.d = r8;
        setVisibility(0);
        RoundImageView r1 = this.a.b;
        Long r2 = null;
        if (r8 == null) goto L5;
        String r3 = r8.a();
    L6:
        com.yy.base.imageloader.g.R(r1, r3, R.drawable.ico_default_channel_cover);
        YYTextView r4 = this.a.f;
        if (r8 == null) goto L9;
        String r5 = r8.h();
    L10:
        r4.setText(r5);
        YYTextView r6 = this.a.d;
        d0 r9 = d0.a;
        Object[] r10 = new Object[2];
        if (r8 == null) goto L13;
        Integer r11 = Integer.valueOf(r8.f());
    L14:
        r10[0] = r11;
        if (r8 == null) goto L17;
        Integer r12 = Integer.valueOf(r8.g());
    L18:
        r10[1] = r12;
        String r0 = String.format("%d/%d", Arrays.copyOf(r10, 2));
        Intrinsics.checkNotNullExpressionValue(r0, "format(format, *args)");
        r6.setText(r0);
        this.b = r7.getChannelId();
        this.a.d.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        YYTextView r13 = this.a.g;
        if (r8 == null) goto L21;
        r2 = Long.valueOf(r8.c());
    L21:
        r13.setText(String.valueOf(r2));
        if (r8 == null) goto L25;
        String r14 = r8.d();
        if (r14 == null) goto L25;
    L26:
        A(r14, r8);
        return;
    L25:
        r14 = "";
        goto L26
    L17:
        r12 = null;
        goto L18
    L13:
        r11 = null;
        goto L14
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setListener(@Nullable a r1) {
        this.f = r1;
    }
}
