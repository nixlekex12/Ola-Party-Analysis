package com.hago.android.discover.modules.match.matchtool.mask;

import android.os.Message;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.matchlistbase.MatchInfoData;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.card.MatchType;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.hago.android.discover.modules.match.matchtool.a<f> {

    @NotNull
    public static final a h = null;
    private boolean f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.hago.android.discover.modules.match.callback.a {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.hago.android.discover.modules.match.callback.a
        public void onClick() {
            e.o(this.a);
            e.m(this.a).a();
        }
    }

    static {
        h = new a(null);
    }

    public static final /* synthetic */ h m(e r0) {
        return r0.p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ f n(e r0) {
        return (f) r0.a();
    }

    public static final /* synthetic */ void o(e r0) {
        r0.q();
    }

    private final h p() {
        return (h) this.g.getValue();
    }

    private final void q() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.o.c;
        v.r().v(r0);
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a
    @NotNull
    public MatchModuleCard b() {
        return c().getData().getMaskMatchCard();
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a
    public void e() {
        super.e();
        if (d1.g("key_has_show_mask_match_info_dialog", false) == false) goto L5;
        q();
        return;
    L5:
        d r1 = new d(new b(this));
        p().x(r1);
        d1.u("key_has_show_mask_match_info_dialog", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hago.android.discover.modules.match.matchtool.a
    public void k() {
        f r0 = (f) a();
        if (r0 != null) goto L6;
        return;
    L6:
        if (c().getData().getCurShowMatchCard() != MatchType.MATCH_TYPE_MASK.getType()) goto L8;
        int r1 = 0;
    L9:
        r0.setVisibility(r1);
        return;
    L8:
        r1 = 4;
        goto L9
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a
    public void l() {
    }

    @Override // com.hago.android.discover.modules.match.matchtool.a, com.hago.android.discover.modules.match.callback.a
    public void onClick() {
        super.onClick();
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_has_update_display_match_card", sourceClass = MatchInfoData.class)
    public final void onHasUpdateDisplayMatchCard(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (this.f == false) goto L13;
        f r3 = (f) a();
        if (r3 != null) goto L7;
    L9:
        boolean r4 = false;
    L10:
        if (r4 == false) goto L14;
        this.f = false;
        int r5 = b().getCardType().getType();
        com.hago.android.discover.modules.match.report.a.a.d(String.valueOf(f(r5)));
        return;
    L14:
        return;
    L7:
        if (r3.getVisibility() != 0) goto L9;
        r4 = true;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_mask_soul_switch_visible", sourceClass = MatchInfoData.class)
    public final void onUpdateSwitch(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        f r3 = (f) a();
        if (r3 == null) goto L6;
        r3.u3();
        return;
    }
}
