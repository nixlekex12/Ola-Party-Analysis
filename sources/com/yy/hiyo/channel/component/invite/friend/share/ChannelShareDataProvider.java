package com.yy.hiyo.channel.component.invite.friend.share;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.ChannelShareConfig;
import com.yy.appbase.unifyconfig.config.x1;
import com.yy.base.logger.m;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelShareDataProvider extends com.yy.hiyo.channel.base.share.a {

    @NotNull
    private static final a j = null;

    @NotNull
    private final kotlin.j h;

    @Nullable
    private String i;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function2<String, String, Unit> {
        final /* synthetic */ ChannelShareDataProvider a;
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a<String> b;

        b(ChannelShareDataProvider r1, com.yy.hiyo.share.base.dataprovider.a<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable String r4, @Nullable String r5) {
            m.l("ChannelShareDataProvider", "buildImage=" + r4 + ", imgUrl=" + r5, new Object[0]);
            ChannelShareDataProvider.W(this.a, r5);
            com.yy.hiyo.share.base.dataprovider.a<String> r6 = this.b;
            if (r6 == null) goto L8;
            if (r4 != null) goto L6;
            r4 = "";
        L6:
            r6.a(r4);
            return;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String r1, String r2) {
            a(r1, r2);
            return Unit.a;
        }
    }

    static {
        j = new a(null);
    }

    public ChannelShareDataProvider() {
        this.h = kotlin.k.b(ChannelShareDataProvider$mShareImageHelper$2.INSTANCE);
        this.i = "";
    }

    public static final /* synthetic */ void W(ChannelShareDataProvider r0, String r1) {
        r0.i = r1;
    }

    private final g X() {
        return (g) this.h.getValue();
    }

    private final String Y(InviteData r17) {
        List<x1> r2 = ChannelShareConfig.b.a();
        String r3 = X().e(r17);
        if (r2 == null) goto L14;
        Iterator<T> r4 = r2.iterator();
    L5:
        String r5 = "";
    L7:
        if (r4.hasNext() == false) goto L13;
        x1 r6 = (x1) r4.next();
        if (Intrinsics.c(r6.a(), r3) == false) goto L7;
        r5 = r6.b();
        if (r5 != null) goto L7;
    L13:
        String r7 = r5;
    L15:
        if (r17 != null) goto L17;
        return r7;
    L17:
        if (kotlin.text.h.U(r7, "%1%", false, 2, null) == true) goto L19;
    L21:
        String r8 = r7;
        if (kotlin.text.h.U(r8, "%2%", false, 2, null) == false) goto L30;
        long r9 = r17.h;
        g0 r10 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r10 == null) goto L30;
        UserInfoKS r11 = r10.u3(r9);
        if (r11 == null) goto L30;
        String r12 = r11.nick;
        if (r12 == null) goto L30;
        r8 = kotlin.text.h.J(r8, "%2%", r12, false, 4, null);
    L30:
        String r13 = r8;
        if (kotlin.text.h.U(r13, "%3%", false, 2, null) == false) goto L39;
        long r14 = r17.g;
        g0 r1 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r1 == null) goto L39;
        UserInfoKS r15 = r1.u3(r14);
        if (r15 == null) goto L39;
        String r16 = r15.nick;
        if (r16 == null) goto L39;
        r13 = kotlin.text.h.J(r13, "%3%", r16, false, 4, null);
    L39:
        String r18 = r13;
        if (kotlin.text.h.U(r18, "%4%", false, 2, null) == true) goto L42;
    L44:
        String r19 = r18;
        if (kotlin.text.h.U(r19, "%5%", false, 2, null) == false) goto L50;
        if (CommonExtensionsKt.k(r17.x) == false) goto L50;
        String r110 = r17.x;
        Intrinsics.e(r110);
        return kotlin.text.h.J(r19, "%5%", r110, false, 4, null);
    L50:
        return r19;
    L42:
        if (CommonExtensionsKt.k(r17.w) == false) goto L44;
        String r111 = r17.w;
        Intrinsics.e(r111);
        r18 = kotlin.text.h.J(r18, "%4%", r111, false, 4, null);
        goto L44
    L19:
        if (CommonExtensionsKt.k(r17.d) == false) goto L21;
        String r20 = r17.d;
        Intrinsics.checkNotNullExpressionValue(r20, "inviteData.channelName");
        r7 = kotlin.text.h.J(r7, "%1%", r20, false, 4, null);
        goto L21
    L14:
        r7 = "";
        goto L15
    }

    private final String Z(InviteData r3) {
        String r0 = Y(r3);
        if ((!kotlin.text.h.C(r0)) == false) goto L5;
        return r0;
    L5:
        g r1 = X();
        com.yy.hiyo.channel.base.bean.invite.c r2 = this.g;
        if (r2 == null) goto L8;
        InviteData r4 = r2.c();
    L9:
        String r5 = r1.e(r4);
        switch(r5.hashCode()) {
            case -1439287363: goto L29;
            case 106541: goto L25;
            case 3076014: goto L21;
            case 3165170: goto L17;
            case 3322092: goto L13;
            default: goto L32;
        };
    L32:
        String r6 = x0.k(R.string.channel_share_other);
    L33:
        Intrinsics.checkNotNullExpressionValue(r6, "shareTitle");
        return r6;
    L13:
        if (r5.equals("live") == false) goto L32;
        r6 = d0();
        goto L33
    L17:
        if (r5.equals("game") == false) goto L32;
        r6 = b0(r3);
        goto L33
    L21:
        if (r5.equals("date") == false) goto L32;
        r6 = a0();
        goto L33
    L25:
        if (r5.equals("ktv") == false) goto L32;
        r6 = c0(r3);
        goto L33
    L29:
        if (r5.equals("team_up") == false) goto L32;
        r6 = e0(r3);
        goto L33
    L8:
        r4 = null;
        goto L9
    }

    private final String a0() {
        String r0 = x0.k(R.string.channel_share_date);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.channel_share_date)");
        return r0;
    }

    private final String b0(InviteData r4) {
        if (r4 == null) goto L5;
        String r5 = r4.x;
        if (r5 == null) goto L5;
    L7:
        if (r5.length() != 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        String r6 = x0.l(R.string.channel_share_game_game_empty, new Object[]{r5});
        String r1 = "{\n            ResourceUt…me_empty, game)\n        }";
    L13:
        Intrinsics.checkNotNullExpressionValue(r6, r1);
        return r6;
    L12:
        r6 = x0.l(R.string.channel_share_game, new Object[]{r5});
        r1 = "{\n            ResourceUt…are_game, game)\n        }";
        goto L13
    L9:
        r0 = false;
    L5:
        r5 = "";
        goto L7
    }

    private final String c0(InviteData r4) {
        if (r4 == null) goto L5;
        String r5 = r4.w;
        if (r5 == null) goto L5;
    L7:
        if (r5.length() != 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        String r6 = x0.k(R.string.channel_share_ktv_song_empty);
        String r1 = "{\n            ResourceUt…ktv_song_empty)\n        }";
    L13:
        Intrinsics.checkNotNullExpressionValue(r6, r1);
        return r6;
    L12:
        r6 = x0.l(R.string.channel_share_ktv, new Object[]{r5});
        r1 = "{\n            ResourceUt…hare_ktv, song)\n        }";
        goto L13
    L9:
        r0 = false;
    L5:
        r5 = "";
        goto L7
    }

    private final String d0() {
        String r0 = x0.k(R.string.channel_share_live);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.channel_share_live)");
        return r0;
    }

    private final String e0(InviteData r4) {
        if (r4 == null) goto L5;
        String r5 = r4.x;
        if (r5 == null) goto L5;
    L7:
        if (r5.length() != 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        String r6 = x0.l(R.string.channel_share_team_up_game_empty, new Object[]{r5});
        String r1 = "{\n            ResourceUt…me_empty, game)\n        }";
    L13:
        Intrinsics.checkNotNullExpressionValue(r6, r1);
        return r6;
    L12:
        r6 = x0.l(R.string.channel_share_team_up, new Object[]{r5});
        r1 = "{\n            ResourceUt…_team_up, game)\n        }";
        goto L13
    L9:
        r0 = false;
    L5:
        r5 = "";
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.share.a
    @Nullable
    protected String R() {
        if (CommonExtensionsKt.k(this.i) == false) goto L6;
        return t1.t(this.i);
    L6:
        return this.i;
    }

    @Override // com.yy.hiyo.channel.base.share.a
    @NotNull
    protected String S() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.g;
        if (r0 == null) goto L5;
        InviteData r1 = r0.c();
    L7:
        return Z(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.base.share.a
    @Nullable
    protected String T() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.g;
        if (r0 == null) goto L7;
        InviteData r1 = r0.c();
        if (r1 == null) goto L7;
        Integer r2 = Integer.valueOf(r1.q);
    L9:
        if (r2 != null) goto L12;
    L14:
        int r3 = R.string.channel_share_url_title_show;
    L16:
        return x0.k(r3);
    L12:
        if (r2.intValue() != 1) goto L14;
        r3 = R.string.channel_share_url_title_party;
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.share.a, com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(@Nullable com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        InviteData r0 = null;
        this.i = null;
        com.yy.hiyo.channel.base.bean.invite.c r1 = this.g;
        if (r1 == null) goto L5;
        InviteData r2 = r1.c();
    L6:
        if (r2 != null) goto L8;
    L7:
        super.u(r4);
        return;
    L8:
        g r3 = X();
        com.yy.hiyo.channel.base.bean.invite.c r5 = this.g;
        if (r5 == null) goto L11;
        r0 = r5.c();
    L11:
        Intrinsics.e(r0);
        if (r3.d(r0, new b(this, r4)) == false) goto L7;
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.share.a, com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void w(@Nullable com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.g;
        if (r0 == null) goto L5;
        InviteData r1 = r0.c();
    L6:
        String r3 = Z(r1);
        if (r2 == null) goto L10;
        r2.a(r3);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
