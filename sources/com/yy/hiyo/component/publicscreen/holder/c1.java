package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.publicscreen.FamilyChannelRecDiamondMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends d<FamilyChannelRecDiamondMsg> {

    @NotNull
    public static final a t = null;

    @Nullable
    private RecycleImageView r;

    @Nullable
    private YYTextView s;

    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.c1$a$a, reason: collision with other inner class name */
        public static final class C1786a implements com.yy.appbase.service.callback.a0 {
            final /* synthetic */ RecycleImageView a;

            C1786a(RecycleImageView r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r1, @Nullable String r2, @Nullable String r3) {
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r1, @Nullable List<UserInfoKS> r2) {
                RecycleImageView r3 = this.a;
                if (r2 == null) goto L7;
                UserInfoKS r4 = (UserInfoKS) kotlin.collections.r.h0(r2);
                if (r4 == null) goto L7;
                String r5 = r4.avatar;
            L8:
                com.yy.base.imageloader.g.Q(r3, r5);
                return;
            L7:
                r5 = null;
                goto L8
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return com.yy.appbase.service.callback.z.a(this);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final CharSequence b(String r11, String... r12) {
            SpannableString r0 = new SpannableString(r11);
            int r1 = r12.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L10;
            String r9 = r12[r2];
            if (com.yy.base.utils.p1.G(r9) == false) goto L9;
            int r3 = kotlin.text.h.h0(r11, r9, 0, false, 6, null);
            if (r3 < 0) goto L9;
            r0.setSpan(new ForegroundColorSpan(Color.parseColor("#F5A623")), r3, r9.length() + r3, 17);
        L9:
            r2 = r2 + 1;
            goto L3
        L10:
            return r0;
        }

        private final String c(String r4) {
            if (r4 == null) goto L5;
            int r1 = r4.length();
        L7:
            if (r1 <= 15) goto L14;
            StringBuilder r2 = new StringBuilder();
            if (r4 == null) goto L11;
            String r5 = r4.substring(0, 15);
            Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        L12:
            r2.append(r5);
            r2.append("...");
            return r2.toString();
        L11:
            r5 = null;
            goto L12
        L14:
            if (r4 != null) goto L17;
            return "";
        L17:
            return r4;
        L5:
            r1 = 0;
            goto L7
        }

        public final void a(long r4, @Nullable RecycleImageView r6) {
            if (r4 > 0) goto L5;
            return;
        L5:
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, new C1786a(r6));
        }

        @NotNull
        public final CharSequence d(@Nullable FamilyChannelRecDiamondMsg r14) {
            if (r14 == null) goto L12;
            com.yy.hiyo.channel.cbase.publicscreen.f r3 = r14.getSendDiamondContent();
            if (r3 == null) goto L12;
            a r15 = c1.t;
            String r4 = r15.c(r3.e());
            String r5 = r15.c(r3.c());
            if (r3.g() == false) goto L10;
            String r6 = com.yy.base.utils.x0.l(R.string.tips_family_send_dimond2, new Object[]{r4, String.valueOf(r3.d()), String.valueOf(r3.b())});
            Intrinsics.checkNotNullExpressionValue(r6, "getString(\n             …                        )");
            return r15.b(r6, new String[]{r4, String.valueOf(r3.d()), String.valueOf(r3.b())});
        L10:
            String r7 = com.yy.base.utils.x0.l(R.string.tips_send_dimond, new Object[]{r4, String.valueOf(r3.d()), r5, String.valueOf(r3.b())});
            Intrinsics.checkNotNullExpressionValue(r7, "getString(\n             …                        )");
            return r15.b(r7, new String[]{r4, String.valueOf(r3.d()), r5, String.valueOf(r3.b())});
        L12:
            if (r14 == null) goto L17;
            com.yy.hiyo.channel.cbase.publicscreen.e r16 = r14.getReceDiamondContent();
            if (r16 == null) goto L19;
            a r8 = c1.t;
            String r9 = r8.c(r16.c());
            String r10 = com.yy.base.utils.x0.l(R.string.tips_receive_dimond, new Object[]{r9, String.valueOf(r16.b())});
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_…          \"$recvDiamond\")");
            return r8.b(r10, new String[]{r9, String.valueOf(r16.b())});
        L19:
            return "";
        L17:
            return "";
        }
    }

    static {
        t = new a(null);
    }

    public c1(@NotNull View r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "view");
        super(r1, false);
        this.r = (RecycleImageView) r1.findViewById(R.id.iv_avatar);
        this.s = (YYTextView) r1.findViewById(R.id.tv_content);
        r1.setOnClickListener(new b1(this));
    }

    public static /* synthetic */ void e0(c1 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(c1 r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        EnterParam r8 = EnterParam.obtain(r6.h0(), 103);
        r8.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "15", null, 4, null);
        Message r9 = Message.obtain();
        r9.what = com.yy.appbase.a.d.f;
        r9.obj = r8;
        com.yy.framework.core.v.r().v(r9);
    }

    private final String h0() {
        FamilyChannelRecDiamondMsg r0 = E();
        com.yy.hiyo.channel.cbase.publicscreen.e r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.cbase.publicscreen.f r2 = r0.getSendDiamondContent();
    L7:
        if (r2 == null) goto L17;
        FamilyChannelRecDiamondMsg r3 = E();
        if (r3 == null) goto L26;
        com.yy.hiyo.channel.cbase.publicscreen.f r4 = r3.getSendDiamondContent();
        if (r4 == null) goto L27;
        String r5 = r4.a();
        if (r5 != null) goto L16;
        return "";
    L16:
        return r5;
    L27:
        return "";
    L26:
        return "";
    L17:
        FamilyChannelRecDiamondMsg r6 = E();
        if (r6 == null) goto L20;
        r1 = r6.getReceDiamondContent();
    L20:
        if (r1 == null) goto L29;
        com.yy.hiyo.channel.cbase.publicscreen.e r7 = E().getReceDiamondContent();
        Intrinsics.e(r7);
        String r8 = r7.a();
        if (r8 != null) goto L25;
        return "";
    L25:
        return r8;
    L29:
        return "";
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((FamilyChannelRecDiamondMsg) r1, r2);
    }

    public void g0(@Nullable FamilyChannelRecDiamondMsg r3, int r4) {
        super.A(r3, r4);
        YYTextView r5 = this.s;
        if (r5 == null) goto L6;
        r5.setText(t.d(r3));
    L6:
        com.yy.hiyo.channel.cbase.publicscreen.e r6 = null;
        if (r3 == null) goto L9;
        com.yy.hiyo.channel.cbase.publicscreen.f r0 = r3.getSendDiamondContent();
    L10:
        if (r0 == null) goto L13;
        a r7 = t;
        com.yy.hiyo.channel.cbase.publicscreen.f r8 = r3.getSendDiamondContent();
        Intrinsics.e(r8);
        long r1 = r8.f();
    L12:
        r7.a(r1, this.r);
        return;
    L13:
        if (r3 == null) goto L15;
        r6 = r3.getReceDiamondContent();
    L15:
        if (r6 == null) goto L18;
        r7 = t;
        com.yy.hiyo.channel.cbase.publicscreen.e r9 = r3.getReceDiamondContent();
        Intrinsics.e(r9);
        r1 = r9.d();
        goto L12
    L18:
        return;
    L9:
        r0 = null;
        goto L10
    }
}
