package com.yy.hiyo.channel.component.invite.friend.share;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.na;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Function0<Unit> {
        final /* synthetic */ g a;
        final /* synthetic */ j b;
        final /* synthetic */ Function2<String, String, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        b(g r1, j r2, Function2<? super String, ? super String, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(g r0, j r1, Function2 r2) {
            c(r0, r1, r2);
        }

        private static final void c(g r6, j r7, Function2 r8) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Intrinsics.checkNotNullParameter(r7, "$imageLayout");
            Intrinsics.checkNotNullParameter(r8, "$callback");
            Bitmap r9 = g.a(r6, r7);
            File r0 = w1.b0(com.yy.base.g.b, "share_" + System.currentTimeMillis() + ".jpg");
            if (r0 != null) goto L15;
            m.l("ChannelShareHelper", "getTempFile null", new Object[0]);
            r8.invoke(null, null);
            return;
        L15:
            boolean r10 = x1.F(r9, r0.getAbsolutePath());     // Catch: Exception -> L8
        L10:
            m.l("ChannelShareHelper", "saveBitmapToFile " + r10, new Object[0]);
            if (r10 == false) goto L13;
            g.b(r6, r0, r8);
            return;
        L13:
            m.l("ChannelShareHelper", "generate bitmap from view failed", new Object[0]);
            r8.invoke(null, null);
            return;
        L8:
            e = move-exception;
            m.e("ChannelShareHelper", e);
            r10 = false;
            goto L10
        }

        public void b() {
            final g r0 = this.a;
            final j r1 = this.b;
            final Function2<String, String, Unit> r2 = this.c;
            u.q(new h(r0, r1, r2));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            b();
            return Unit.a;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ Function2<String, String, Unit> a;
        final /* synthetic */ File b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super String, ? super String, Unit> r1, File r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            m.l("ChannelShareHelper", "upload image file failed", new Object[0]);
            this.a.invoke(this.b.getAbsolutePath(), null);
        }

        @Override // com.yy.appbase.service.oos.b
        public boolean c() {
            return false;
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("upload image file success, ");
            String r1 = null;
            if (r5 == null) goto L5;
            String r2 = r5.mUrl;
        L6:
            r0.append(r2);
            m.l("ChannelShareHelper", r0.toString(), new Object[0]);
            Function2<String, String, Unit> r3 = this.a;
            String r4 = this.b.getAbsolutePath();
            if (r5 == null) goto L9;
            r1 = r5.mUrl;
        L9:
            r3.invoke(r4, r1);
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        a = new a(null);
    }

    public g() {
    }

    public static final /* synthetic */ Bitmap a(g r0, j r1) {
        return r0.c(r1);
    }

    public static final /* synthetic */ void b(g r0, File r1, Function2 r2) {
        r0.f(r1, r2);
    }

    private final Bitmap c(j r5) {
        View r6 = r5.getLayout();     // Catch: Throwable -> L4
        float r0 = 360;
        r6.measure(View.MeasureSpec.makeMeasureSpec(w0.d(r0), 1073741824), View.MeasureSpec.makeMeasureSpec(w0.d(r0), 1073741824));     // Catch: Throwable -> L4
        r6.layout(0, 0, w0.d(r0), w0.d(r0));     // Catch: Throwable -> L4
        Bitmap r1 = com.yy.base.memoryrecycle.b.a(w0.d(r0), w0.d(r0), Bitmap.Config.RGB_565);     // Catch: Throwable -> L4
        Canvas r2 = new Canvas(r1);     // Catch: Throwable -> L4
        r2.drawColor(-1);     // Catch: Throwable -> L4
        r6.draw(r2);     // Catch: Throwable -> L4
        return r1;
    L4:
        th = move-exception;
        if (com.yy.appbase.envsetting.a.j().m() == true) goto L9;
        return null;
    L9:
        throw th;
    }

    private final void f(File r5, Function2<? super String, ? super String, Unit> r6) {
        y r0 = (y) ServiceManagerProxy.c().U(y.class);
        if (r0 == null) goto L6;
        r0.bf(r5.getName(), r5.getAbsolutePath(), new c(r6, r5));
        return;
    }

    public final boolean d(@NotNull InviteData r4, @NotNull Function2<? super String, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "inviteData");
        Intrinsics.checkNotNullParameter(r5, "callback");
        String r0 = e(r4);
        switch(r0.hashCode()) {
            case -1439287363: goto L25;
            case 106541: goto L21;
            case 3052376: goto L17;
            case 3076014: goto L13;
            case 3165170: goto L10;
            case 3322092: goto L6;
            default: goto L38;
        };
    L38:
        return false;
    L6:
        if (r0.equals("live") == false) goto L40;
        j r1 = new i(R.layout.channel_share_image_layout_live, com.yy.base.g.b);
    L36:
        r1.p(r4, new b(this, r1, r5));
        return true;
    L40:
        return false;
    L10:
        if (r0.equals("game") == false) goto L41;
    L27:
        String r2 = null;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
        if (r3 == null) goto L33;
        if ((r3 instanceof na) == false) goto L33;
        r2 = ((na) r3).a(r4.y);
    L33:
        if (CommonExtensionsKt.k(r2) == false) goto L35;
        r1 = new com.yy.hiyo.channel.component.invite.friend.share.a(com.yy.base.g.b);
        goto L36
    L35:
        r1 = new i(R.layout.channel_share_image_layout_game_without_bg, com.yy.base.g.b);
        goto L36
    L41:
        return false;
    L13:
        if (r0.equals("date") == false) goto L42;
        r1 = new i(R.layout.channel_share_image_layout_date, com.yy.base.g.b);
        goto L36
    L42:
        return false;
    L17:
        if (r0.equals("chat") == false) goto L43;
        r1 = new i(R.layout.channel_share_image_layout_chat, com.yy.base.g.b);
        goto L36
    L43:
        return false;
    L21:
        if (r0.equals("ktv") == false) goto L44;
        r1 = new i(R.layout.channel_share_image_layout_ktv, com.yy.base.g.b);
        goto L36
    L44:
        return false;
    L25:
        if (r0.equals("team_up") == true) goto L27;
        return false;
    }

    @NotNull
    public final String e(@Nullable InviteData r5) {
        Integer r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.q);
    L7:
        if (r1 == null) goto L13;
        if (r1.intValue() != 2) goto L13;
        return "live";
    L13:
        if (r1 != null) goto L16;
    L18:
        if (r5 == null) goto L21;
        r0 = Integer.valueOf(r5.r);
    L21:
        if (r0 != null) goto L24;
    L26:
        if (r0 != null) goto L29;
    L31:
        if (r0 == null) goto L37;
        if (r0.intValue() != 4) goto L37;
        return "date";
    L37:
        if (r0 != null) goto L40;
    L42:
        return "other";
    L40:
        if (r0.intValue() != 1) goto L42;
        return "chat";
    L29:
        if (r0.intValue() != 2) goto L31;
        return "game";
    L24:
        if (r0.intValue() != 3) goto L26;
        return "ktv";
    L16:
        if (r1.intValue() != 4) goto L18;
        return "team_up";
    L5:
        r1 = null;
        goto L7
    }
}
