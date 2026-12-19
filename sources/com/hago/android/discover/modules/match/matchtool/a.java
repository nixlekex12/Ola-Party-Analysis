package com.hago.android.discover.modules.match.matchtool;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import com.hago.android.discover.modules.match.matchtool.b;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.matchlistbase.MatchInfoData;
import com.yy.hiyo.matchlistbase.card.MatchAuthTime;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.card.MatchType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public abstract class a<K extends b> extends com.hago.android.discover.modules.match.a<K> {

    @NotNull
    public static final C0397a e = null;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private com.yy.hiyo.matchlistbase.b d;

    /* JADX INFO: renamed from: com.hago.android.discover.modules.match.matchtool.a$a, reason: collision with other inner class name */
    public static final class C0397a {
        private C0397a() {
        }

        public /* synthetic */ C0397a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C0397a(null);
    }

    private final Spannable d(int r9, String r10) {
        String r11 = x0.l(r9, new Object[]{r10});
        int r0 = r10.length();
        Intrinsics.checkNotNullExpressionValue(r11, "text");
        int r12 = h.h0(r11, r10, 0, false, 6, null);
        SpannableStringBuilder r13 = new SpannableStringBuilder().append(r11);
        TextAppearanceSpan r1 = new TextAppearanceSpan(g.b, R.style.style_match_module_text_count_color);
        if (r12 <= 0) goto L5;
        r13.setSpan(r1, r12, r0 + r12, 33);
    L5:
        Intrinsics.checkNotNullExpressionValue(r13, "spanBuilder");
        return r13;
    }

    private final int g(int r2) {
        if (r2 != MatchType.MATCH_TYPE_SOUL.getType()) goto L7;
        return 1;
    L7:
        if (r2 != MatchType.MATCH_TYPE_NEARBY.getType()) goto L11;
        return 2;
    L11:
        if (r2 != MatchType.MATCH_TYPE_VOICE.getType()) goto L15;
        return 3;
    L15:
        if (r2 != MatchType.MATCH_TYPE_DRIFT.getType()) goto L19;
        return 7;
    L19:
        if (r2 != MatchType.MATCH_TYPE_MASK.getType()) goto L22;
        return 8;
    L22:
        return 0;
    }

    @Nullable
    public abstract MatchModuleCard b();

    @NotNull
    protected final com.yy.hiyo.matchlistbase.b c() {
        return this.d;
    }

    @KvoMethodAnnotation(name = "kvo_cur_display_match_card", sourceClass = MatchInfoData.class)
    public final void curShowChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        k();
    }

    public void e() {
    }

    public final int f(int r2) {
        if (r2 != MatchType.MATCH_TYPE_SOUL.getType()) goto L7;
        return 1;
    L7:
        if (r2 != MatchType.MATCH_TYPE_NEARBY.getType()) goto L11;
        return 2;
    L11:
        if (r2 != MatchType.MATCH_TYPE_VOICE.getType()) goto L15;
        return 3;
    L15:
        if (r2 != MatchType.MATCH_TYPE_DRIFT.getType()) goto L19;
        return 4;
    L19:
        if (r2 != MatchType.MATCH_TYPE_MASK.getType()) goto L22;
        return 5;
    L22:
        return 0;
    }

    protected final void h(int r4, int r5) {
        m.l("AbsMatchPresenter", "openFeePanel", new Object[0]);
        i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
        if (r0 == null) goto L6;
        r0.nO(UriProvider.w(r4, r5));
        return;
    }

    public final void i() {
        MatchModuleCard r0 = b();
        if (r0 == null) goto L9;
        String r1 = String.valueOf(r0.getCardType().getType());
        if (Intrinsics.c(r1, "4") == false) goto L7;
        r1 = "5";
    L7:
        com.hago.android.discover.modules.match.report.a.a.e(r1, this.b, this.c);
        return;
    }

    public void j(@NotNull MatchAuthTime r2) {
        Intrinsics.checkNotNullParameter(r2, "auth");
    }

    public void k() {
    }

    public void l() {
    }

    @Override // com.hago.android.discover.modules.match.callback.a
    public void onClick() {
        MatchModuleCard r0 = b();
        MatchType r1 = null;
        if (r0 == null) goto L5;
        MatchType r2 = r0.getCardType();
    L7:
        if (r2 == MatchType.MATCH_RECOMMEND) goto L31;
        MatchModuleCard r3 = b();
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.getAuth() == true) goto L15;
        ToastUtils.q(g.b, x0.k(R.string.new_discover_match_card_model_not_auth), 0);
        com.hago.android.discover.modules.match.report.a r4 = com.hago.android.discover.modules.match.report.a.a;
        String r5 = String.valueOf(f(r3.getCardType().getType()));
        String r6 = "3";
    L13:
        r4.c(r5, r6);
        return;
    L15:
        MatchModuleCard r7 = b();
        if (r7 == null) goto L19;
        r1 = r7.getCardType();
    L19:
        if (r1 != MatchType.MATCH_TYPE_DRIFT) goto L22;
        e();
        r4 = com.hago.android.discover.modules.match.report.a.a;
        r5 = String.valueOf(f(r3.getCardType().getType()));
        r6 = "";
        goto L13
    L22:
        if ((r3.getAuthTime().getFreeTime() + r3.getAuthTime().getPackageTimes()) > 0) goto L29;
        MatchModuleCard r8 = b();
        if (r8 == null) goto L28;
        MatchType r9 = r8.getCardType();
        if (r9 == null) goto L28;
        int r10 = Integer.valueOf(r9.getType()).intValue();
        h(r10, g(r10));
    L28:
        r4 = com.hago.android.discover.modules.match.report.a.a;
        r5 = String.valueOf(f(r3.getCardType().getType()));
        r6 = "2";
        goto L13
    L29:
        com.hago.android.discover.modules.match.report.a.a.c(String.valueOf(f(r3.getCardType().getType())), "1");
        e();
        return;
    L31:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_auth_times", sourceClass = MatchModuleCard.class)
    public final void updateAuthTimes(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        MatchModuleCard r9 = b();
        if (r9 == null) goto L49;
        MatchAuthTime r10 = r9.getAuthTime();
        if (r10 == null) goto L50;
        j(r10);
        MatchModuleCard r0 = b();
        if (r0 == null) goto L9;
        MatchType r1 = r0.getCardType();
    L11:
        if (r1 != MatchType.MATCH_RECOMMEND) goto L13;
        return;
    L13:
        K r2 = a();
        boolean r3 = true;
        if (r2 == null) goto L23;
        MatchModuleCard r4 = b();
        if (r4 != null) goto L18;
    L20:
        boolean r5 = false;
    L21:
        r2.setSubTitleVisible(r5);
        goto L23
    L18:
        if (r4.getAuth() != true) goto L20;
        r5 = true;
    L23:
        if (r10.getAboutToExpireTimes() <= 0) goto L28;
        this.b = "3";
        this.c = "1";
        Spannable r11 = d(R.string.new_discover_match_about_t_expire_times, String.valueOf(r10.getAboutToExpireTimes()));
        K r6 = a();
        b r7 = r6;
        Spannable r12 = r11;
        if (r6 == null) goto L40;
    L26:
        r7.s3(r12);
    L40:
        MatchModuleCard r13 = b();
        if (r13 != null) goto L43;
    L45:
        r3 = false;
    L46:
        if (r3 == false) goto L51;
        this.c = "0";
        return;
    L51:
        return;
    L43:
        if (r13.getAuth() == true) goto L45;
    L28:
        if (r10.getPackageTimes() <= 0) goto L33;
        this.b = "2";
        this.c = "1";
        Spannable r14 = d(R.string.new_discover_match_package_times, String.valueOf(r10.getFreeTime() + r10.getPackageTimes()));
        K r15 = a();
        r7 = r15;
        r12 = r14;
        if (r15 == null) goto L40;
    L33:
        if (r10.getFreeTime() <= 0) goto L37;
        this.b = "1";
        this.c = "1";
        Spannable r16 = d(R.string.new_discover_match_free_times, String.valueOf(r10.getFreeTime()));
        K r17 = a();
        r7 = r17;
        r12 = r16;
        if (r17 == null) goto L40;
    L37:
        this.b = "4";
        this.c = "0";
        Drawable r18 = x0.e(R.drawable.icon_match_price_berg_crystal);
        r18.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        com.yy.weight.span.h r19 = new com.yy.weight.span.h(r18, 2, 0.0f);
        SpannableStringBuilder r20 = new SpannableStringBuilder().append('1' + x0.l(R.string.new_discover_match_price, new Object[]{String.valueOf(r10.getPrice())}));
        r20.setSpan(r19, 0, 1, 1);
        K r21 = a();
        if (r21 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue(r20, "spanBuilder");
        r7 = r21;
        r12 = r20;
        goto L26
    L9:
        r1 = null;
        goto L11
    L50:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_background", sourceClass = MatchModuleCard.class)
    public final void updateBg(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        MatchModuleCard r3 = b();
        if (r3 == null) goto L12;
        String r4 = r3.getBg();
        if (r4 != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        K r0 = a();
        if (r0 == null) goto L15;
        r0.r3(r4);
        return;
    L15:
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_icon", sourceClass = MatchModuleCard.class)
    public final void updateIcon(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        MatchModuleCard r3 = b();
        if (r3 == null) goto L12;
        String r4 = r3.getIcon();
        if (r4 != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        K r0 = a();
        if (r0 == null) goto L15;
        r0.t3(r4);
        return;
    L15:
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_match_list", sourceClass = MatchModuleCard.class)
    public final void updateMatchUsers(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        l();
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_text_bg_color", sourceClass = MatchModuleCard.class)
    public final void updateTextBgColor(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        MatchModuleCard r3 = b();
        if (r3 == null) goto L12;
        String r4 = r3.getTextBgColor();
        if (r4 != null) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        K r0 = a();
        if (r0 == null) goto L15;
        r0.v3(r4);
        return;
    L15:
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_match_card_module_card_title", sourceClass = MatchModuleCard.class)
    public final void updateTitle(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        MatchModuleCard r3 = b();
        if (r3 == null) goto L10;
        String r4 = r3.getCardTitle();
        if (r4 == null) goto L11;
        K r0 = a();
        if (r0 == null) goto L12;
        r0.w3(r4);
        return;
    L12:
        return;
    L11:
        return;
    }
}
