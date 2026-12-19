package com.yy.hiyo.channel.base.utils;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.utils.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1221a implements t {
        final /* synthetic */ RecycleImageView a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.utils.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1222a implements Runnable {
            final /* synthetic */ RecycleImageView a;

            public RunnableC1222a(RecycleImageView r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                RecycleImageView r0 = this.a;
                if (r0 == null) goto L6;
                r0.setImageResource(R.drawable.ico_default_channel_cover);
                return;
            }
        }

        C1221a(RecycleImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            com.yy.base.logger.m.l(a.a.a(), "getUserInfo code: " + r5 + ", exception: " + r4, new Object[0]);
            u.X(new RunnableC1222a(this.a), 0);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            if ((!r4.isEmpty()) == false) goto L5;
            com.yy.base.imageloader.g.Q(this.a, r4.get(0).avatar + x1.s(75));
            return;
        L5:
            com.yy.base.logger.m.l(a.a.a(), "getUserInfo empty", new Object[0]);
            RecycleImageView r5 = this.a;
            if (r5 == null) goto L10;
            r5.setImageResource(R.drawable.ico_default_channel_cover);
            return;
        }
    }

    static {
        a = new a();
        b = "ChannelCoverUtils";
    }

    private a() {
    }

    @NotNull
    public final String a() {
        return b;
    }

    public final void b(int r3, @Nullable String r4, long r5, @Nullable RecycleImageView r7) {
        if (r3 != 0) goto L10;
        if (r5 >= 0) goto L8;
        if (r7 == null) goto L8;
        r7.setImageResource(R.drawable.ico_default_channel_cover);
    L8:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r5, new C1221a(r7));
        return;
    L10:
        if (r.e(r4) == false) goto L14;
        com.yy.base.logger.m.l(b, "channelCover empty", new Object[0]);
        if (r7 == null) goto L17;
        r7.setImageResource(R.drawable.ico_default_channel_cover);
        return;
    L17:
        return;
    L14:
        com.yy.base.imageloader.g.Q(r7, r4 + x1.s(75));
    }

    public final void c(int r4, @Nullable String r5, @NotNull String r6, @Nullable RecycleImageView r7) {
        Intrinsics.checkNotNullParameter(r6, "ownerAvatar");
        String r0 = r6 + x1.s(75);
        boolean r1 = false;
        if (r4 != 1) goto L15;
        if (r5 != null) goto L6;
    L9:
        boolean r8 = true;
    L10:
        if (r8 == false) goto L12;
        String r9 = "";
    L13:
        r0 = r9;
        goto L15
    L12:
        r9 = r5 + x1.s(75);
        goto L13
    L6:
        if (r5.length() == 0) goto L9;
        r8 = false;
    L15:
        if (r0.length() != 0) goto L18;
        r1 = true;
    L18:
        if (r1 == false) goto L21;
        if (r7 == null) goto L23;
        r7.setImageResource(R.drawable.ico_default_channel_cover);
        return;
    L23:
        return;
    L21:
        com.yy.base.imageloader.g.K(r7, r0, R.drawable.ico_default_channel_cover);
    }
}
