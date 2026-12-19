package com.yy.hiyo.channel.cbase.module.radio.mask;

import android.content.SharedPreferences;
import com.yy.appbase.data.EffectMaskDBBean;
import com.yy.appbase.data.LocalEffectMaskBDBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.s1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.ExpressionClassify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class e implements com.yy.hiyo.channel.cbase.module.radio.mask.b, t {

    @NotNull
    private final ChannelMode a;

    @NotNull
    private final com.yy.hiyo.videoeffect.orangefilter.a b;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.c c;

    @NotNull
    private final List<Object> d;
    private int f;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.mask.a g;
    private int h;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ e a;
        final /* synthetic */ com.yy.hiyo.videoeffect.orangefilter.data.b b;

        a(e r1, com.yy.hiyo.videoeffect.orangefilter.data.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            e.e(this.a, this.b);
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            e.c(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.videoeffect.core.b<LocalEffectMaskBDBean> {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.videoeffect.core.b
        public void a(@NotNull List<LocalEffectMaskBDBean> r10, boolean r11, int r12) {
            Intrinsics.checkNotNullParameter(r10, "list");
            if (r12 != 0) goto L62;
            ArrayList r13 = new ArrayList();
            Iterator<LocalEffectMaskBDBean> r14 = r10.iterator();
        L6:
            if (r14.hasNext() == false) goto L54;
            LocalEffectMaskBDBean r2 = r14.next();
            if (r2.a() == null) goto L6;
            com.yy.hiyo.videoeffect.orangefilter.data.b r3 = new com.yy.hiyo.videoeffect.orangefilter.data.b();
            r3.k(r2.id);
            EffectMaskDBBean r4 = r2.a();
            Boolean r5 = null;
            if (r4 != null) goto L12;
            r3 = null;
        L52:
            if (r3 == null) goto L6;
            r13.add(r3);
            goto L6
        L12:
            Intrinsics.checkNotNullExpressionValue(r4, "this.item ?: return null");
            String r6 = r4.expandJson;
            boolean r7 = true;
            if (r6 != null) goto L15;
        L19:
            String r8 = "";
            if (com.yy.appbase.extension.a.a(r5) == false) goto L26;
            String r9 = com.yy.base.utils.json.a.f(r6).getJSONObject("name").optString(SystemUtils.n(), "");     // Catch: Exception -> L23
            Intrinsics.checkNotNullExpressionValue(r9, "nameListContent.optStrin….getSystemLanguage(), \"\")");     // Catch: Exception -> L23
            r8 = r9;
        L23:
            e = move-exception;
            e.printStackTrace();
        L26:
            if (r8.length() <= 0) goto L28;
            boolean r15 = true;
        L29:
            if (r15 == false) goto L31;
            r3.l(r8);
        L32:
            r3.o(r4.thumb);
            String r16 = r2.effectPath;
            if (r16 != null) goto L35;
        L38:
            boolean r17 = true;
        L39:
            if (r17 == false) goto L41;
            boolean r18 = false;
        L42:
            if (r16 != null) goto L44;
        L47:
            if (r7 == true) goto L50;
            if (r18 == false) goto L50;
            int r19 = 2;
        L51:
            r3.i(r19);
            r3.j(r4.expireTime);
            r3.m(r2.isNew);
        L50:
            r19 = 0;
            goto L51
        L44:
            if (r16.length() == 0) goto L47;
            r7 = false;
            goto L47
        L41:
            r18 = new File(r16).exists();
            goto L42
        L35:
            if (r16.length() == 0) goto L38;
            r17 = false;
            goto L39
        L31:
            r3.l(r4.name);
            goto L32
        L28:
            r15 = false;
            goto L29
        L15:
            if (r6.length() <= 0) goto L17;
            boolean r20 = true;
        L18:
            r5 = Boolean.valueOf(r20);
            goto L19
        L17:
            r20 = false;
            goto L18
        L54:
            this.a.h().clear();
            this.a.h().add(new com.yy.hiyo.videoeffect.orangefilter.data.a());
            this.a.h().addAll(r13);
            e.f(this.a);
            m.l("MaskPanelPresenter", "hasNew " + r11, new Object[0]);
            if (r11 == false) goto L59;
            com.yy.hiyo.channel.cbase.module.radio.mask.a r110 = e.d(this.a);
            if (r110 == null) goto L59;
            r110.a();
        L59:
            com.yy.hiyo.channel.cbase.module.radio.mask.a r111 = e.d(this.a);
            if (r111 == null) goto L73;
            r111.d();
            return;
        L73:
            return;
        L62:
            m.l("MaskPanelPresenter", "onResult,[list, code:" + r12 + "] mask list is empty ", new Object[0]);
        }
    }

    public e(@NotNull ChannelMode r2) {
        Intrinsics.checkNotNullParameter(r2, "channelMode");
        this.a = r2;
        com.hgrouter.service.b r3 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IOrangeFilterService::class.java)");
        this.b = (com.yy.hiyo.videoeffect.orangefilter.a) r3;
        this.d = new ArrayList();
        this.h = ExpressionClassify.ClassifyNone.getValue();
    }

    public static final /* synthetic */ void c(e r0) {
        r0.g();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.mask.a d(e r0) {
        return r0.g;
    }

    public static final /* synthetic */ void e(e r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ void f(e r0) {
        r0.p();
    }

    private final void g() {
        this.f = -1;
        int r2 = 1;
        if ((this.d.get(0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.a) == false) goto L5;
        Object r0 = this.d.get(0);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.CloseMaskItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.a) r0).a = true;
    L5:
        this.b.jM();
        com.yy.hiyo.channel.cbase.module.radio.mask.a r1 = this.g;
        if (r1 == null) goto L8;
        r1.b(this.f, this.a);
    L8:
        com.yy.hiyo.channel.cbase.module.radio.mask.c r3 = this.c;
        if (r3 == null) goto L11;
        r3.u2(0);
    L11:
        int r4 = this.d.size();
    L12:
        if (r2 >= r4) goto L19;
        Object r5 = this.d.get(r2);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.b) r5).e() == false) goto L18;
        Object r6 = this.d.get(r2);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.b) r6).n(false);
        com.yy.hiyo.channel.cbase.module.radio.mask.c r7 = this.c;
        if (r7 == null) goto L18;
        r7.u2(r2);
    L18:
        r2 = r2 + 1;
        goto L12
    L19:
        q(this.f, this.a);
    }

    private final void i() {
        List<Object> r0 = this.d;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L15;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L12;
        com.yy.hiyo.videoeffect.orangefilter.data.b r4 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r3;
        if (r4.b() <= 0) goto L12;
        if (r4.b() > s1.k()) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == true) goto L4;
        r1.add(r3);
    L12:
        r5 = false;
        goto L13
    L15:
        this.d.clear();
        this.d.addAll(r1);
    }

    private final void l(com.yy.hiyo.videoeffect.orangefilter.data.b r7) {
        this.f = r7.c();
        int r0 = this.d.size();
        int r2 = 1;
    L4:
        if (r2 >= r0) goto L17;
        if (Intrinsics.c(this.d.get(r2), r7) == false) goto L10;
        Object r4 = this.d.get(r2);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        com.yy.hiyo.videoeffect.orangefilter.data.b r5 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r4;
        r5.n(true);
        r5.m(false);
        com.yy.hiyo.channel.cbase.module.radio.mask.c r3 = this.c;
        if (r3 == null) goto L15;
    L9:
        r3.u2(r2);
    L15:
        r2 = r2 + 1;
        goto L4
    L10:
        Object r6 = this.d.get(r2);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.b) r6).e() == false) goto L15;
        Object r8 = this.d.get(r2);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        com.yy.hiyo.videoeffect.orangefilter.data.b r9 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r8;
        r9.n(false);
        r9.m(false);
        r3 = this.c;
        if (r3 == null) goto L15;
    L17:
        if ((this.d.get(0) instanceof com.yy.hiyo.videoeffect.orangefilter.data.a) == false) goto L19;
        Object r10 = this.d.get(0);
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.CloseMaskItemData");
        ((com.yy.hiyo.videoeffect.orangefilter.data.a) r10).a = false;
    L19:
        com.yy.hiyo.channel.cbase.module.radio.mask.a r11 = this.g;
        if (r11 == null) goto L23;
        r11.b(this.f, this.a);
    L23:
        if (this.g != null) goto L25;
        q(this.f, this.a);
    L25:
        com.yy.hiyo.channel.cbase.module.radio.mask.c r12 = this.c;
        if (r12 == null) goto L34;
        r12.u2(0);
        return;
    }

    private final void p() {
        com.yy.hiyo.channel.cbase.module.radio.mask.c r0 = this.c;
        if (r0 == null) goto L6;
        i();
        r0.n4(this.d);
        f.a.T(this.f);
        return;
    }

    private final void q(int r3, ChannelMode r4) {
        if (r4 != ChannelMode.MULTIVIDEO_MODE) goto L5;
        SharedPreferences.Editor r5 = com.yy.hiyo.voice.base.channelvoice.c.a.a().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        String r0 = "mask_id";
    L6:
        r5.putInt(r0, r3);
        r5.apply();
        return;
    L5:
        r5 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r5, "editor");
        r0 = "radio_mask_id";
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.b
    public void a(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        if (this.f == r7.c()) goto L5;
    L7:
        this.b.tH(r7.c());
        f r0 = f.a;
        int r1 = r7.c();
        if (r7.a() != 2) goto L10;
        boolean r3 = true;
    L11:
        r0.S(r1, r3);
        if (r7.a() != 2) goto L15;
        this.b.dl(r7.c(), new a(this, r7));
        return;
    L15:
        if (r7.a() != 0) goto L29;
        z r2 = z.i();
        com.yy.hiyo.videoeffect.core.c r4 = com.yy.hiyo.videoeffect.core.c.a;
        r2.t(r4.c(), this);
        z.i().p(r4.c(), this);
        this.b.cH(r7.c());
        int r5 = this.d.size();
        int r6 = 1;
    L17:
        if (r6 >= r5) goto L30;
        if (Intrinsics.c(this.d.get(r6), r7) == false) goto L23;
        Object r8 = this.d.get(r6);
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        com.yy.hiyo.videoeffect.orangefilter.data.b r9 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r8;
        r9.i(1);
        r9.m(false);
        com.yy.hiyo.channel.cbase.module.radio.mask.c r10 = this.c;
        if (r10 == null) goto L23;
        r10.u2(r6);
    L23:
        r6 = r6 + 1;
        goto L17
    L30:
        return;
    L29:
        return;
    L10:
        r3 = false;
        goto L11
    L5:
        if (r7.a() != 2) goto L7;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.mask.b
    public void b() {
        this.b.uF(this.f, new b(this));
    }

    @NotNull
    public final List<Object> h() {
        return this.d;
    }

    public void j(int r3) {
        this.h = r3;
        if (this.d.isEmpty() == false) goto L5;
        this.b.gB(r3, new c(this));
        return;
    L5:
        com.yy.hiyo.channel.cbase.module.radio.mask.a r4 = this.g;
        if (r4 == null) goto L10;
        r4.d();
        return;
    }

    public final void k(int r1) {
        this.f = r1;
    }

    public final void m(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.g = r2;
    }

    public void n(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.c r2) {
        Intrinsics.checkNotNullParameter(r2, "maskView");
        this.c = r2;
        r2.setPresenter(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r6) {
        boolean r0 = false;
        int r1 = 1;
        if (r6 != null) goto L5;
    L7:
        if (r0 == false) goto L25;
        int r2 = this.d.size();
    L9:
        if (r1 >= r2) goto L19;
        Object r3 = r6.b;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        int r4 = ((Integer) r3).intValue();
        if ((this.d.get(r1) instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L18;
        Object r5 = this.d.get(r1);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        if (((com.yy.hiyo.videoeffect.orangefilter.data.b) r5).c() != r4) goto L18;
        Object r7 = this.d.get(r1);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.videoeffect.orangefilter.data.MaskItemData");
        com.yy.hiyo.videoeffect.orangefilter.data.b r8 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r7;
        r8.i(2);
        com.yy.hiyo.channel.cbase.module.radio.mask.c r9 = this.c;
        if (r9 == null) goto L17;
        r9.u2(r1);
    L17:
        a(r8);
    L18:
        r1 = r1 + 1;
        goto L9
    L19:
        z.i().t(com.yy.hiyo.videoeffect.core.c.a.c(), this);
        return;
    L25:
        return;
    L5:
        if (r6.a != com.yy.hiyo.videoeffect.core.c.a.c()) goto L7;
        r0 = true;
        goto L7
    }

    public final void o(int r2) {
        this.h = r2;
        if (this.d.isEmpty() == false) goto L5;
        j(r2);
        return;
    L5:
        p();
    }
}
