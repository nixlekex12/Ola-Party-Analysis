package com.yy.hiyo.plugintools.bomb.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.hitbymouth.PlayType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BombRuleDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a j = null;

    @NotNull
    private final BombModuleData a;

    @NotNull
    private final DialogInterface.OnDismissListener b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private RecycleImageView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public BombRuleDialog(@NotNull BombModuleData r2, @NotNull DialogInterface.OnDismissListener r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new BombRuleDialog$binder$2(this));
    }

    public static /* synthetic */ void a(View r0) {
        d(r0);
    }

    public static /* synthetic */ void b(BombRuleDialog r0, DialogInterface r1) {
        e(r0, r1);
    }

    private final com.yy.base.event.kvo.helper.a c() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private static final void d(View r0) {
    }

    private static final void e(BombRuleDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f();
        r1.b.onDismiss(r2);
    }

    private final void f() {
        c().a();
    }

    private final void g() {
        if (this.a.getType() != PlayType.PT_NUMBER.getValue()) goto L22;
        if (this.a.getNumber() >= 0) goto L7;
        return;
    L7:
        if (this.a.isManager() == false) goto L16;
        YYTextView r0 = this.f;
        if (r0 == null) goto L12;
        StringBuilder r2 = new StringBuilder();
        r2.append(this.a.getNumberMin());
        r2.append('-');
        r2.append(this.a.getNumberMax());
        r0.setText(r2.toString());
    L12:
        YYTextView r1 = this.h;
        if (r1 == null) goto L46;
        String r3 = String.valueOf(this.a.getNumber());
    L20:
        r1.setText(r3);
        return;
    L46:
        return;
    L16:
        r1 = this.h;
        if (r1 == null) goto L47;
        StringBuilder r4 = new StringBuilder();
        r4.append(this.a.getNumberMin());
        r4.append('-');
        r4.append(this.a.getNumberMax());
        r3 = r4.toString();
        goto L20
    L47:
        return;
    L22:
        if (this.a.getType() == PlayType.PT_WORD.getValue()) goto L24;
        return;
    L24:
        if (this.a.getWord().length() <= 0) goto L26;
        boolean r5 = true;
    L27:
        if (r5 == true) goto L29;
        return;
    L29:
        if (this.a.isManager() == false) goto L38;
        YYTextView r6 = this.f;
        if (r6 == null) goto L34;
        r6.setText(this.a.getGroupText());
    L34:
        r1 = this.h;
        if (r1 == null) goto L48;
        r3 = this.a.getWord();
        goto L20
    L48:
        return;
    L38:
        r1 = this.h;
        if (r1 == null) goto L49;
        r3 = this.a.getGroupText();
        goto L20
    L49:
        return;
    L26:
        r5 = false;
        goto L27
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.u2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r8) {
        if (r8 == null) goto L23;
        WindowManager.LayoutParams r2 = null;
        View r0 = View.inflate(r8.getContext(), R.layout.layout_bomb_rule_dialog, null);
        r8.setContentView(r0);
        Window r1 = r8.getWindow();
        if (r1 == null) goto L6;
        r2 = r1.getAttributes();
    L6:
        if (r2 == null) goto L9;
        r2.width = (int) (((double) a1.f().m()) * 0.834d);
    L9:
        if (r2 == null) goto L12;
        r2.height = -2;
    L12:
        this.d = (YYTextView) r8.findViewById(R.id.resultTitleTv);
        this.f = (YYTextView) r8.findViewById(R.id.groupTv);
        this.h = (YYTextView) r8.findViewById(R.id.wordTv);
        this.i = (RecycleImageView) r8.findViewById(R.id.bgImg);
        this.g = (YYTextView) r8.findViewById(R.id.groupTitleTv);
        FontUtils.d(this.f, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(this.h, FontUtils.b(FontUtils.FontType.HagoTitle));
        r8.setContentView(r0);
        Window r3 = r8.getWindow();
        if (r3 == null) goto L15;
        r3.setGravity(17);
    L15:
        Window r4 = r8.getWindow();
        if (r4 == null) goto L19;
        r4.setAttributes(r2);
    L19:
        View r5 = r8.findViewById(R.id.closeImg);
        if (r5 == null) goto L22;
        r5.setOnClickListener(new m());
    L22:
        r8.setOnDismissListener(new n(this));
        DyResLoader r9 = DyResLoader.a;
        RecycleImageView r6 = this.i;
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.plugintools.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "bg_bombo_dialog");
        r9.f(r6, r7);
    L23:
        c().d(this.a);
    }

    @KvoMethodAnnotation(name = "key_bomb_manger", sourceClass = BombModuleData.class)
    public final void onManagerUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Boolean r4 = (Boolean) r3.o();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.booleanValue() == false) goto L21;
        if (this.a.getType() != PLAYTYPE.WORD.getValue()) goto L9;
        int r5 = R.string.sub_tittle_word_bomb_playing_manager_panel;
    L10:
        String r6 = x0.k(r5);
        YYTextView r0 = this.f;
        if (r0 == null) goto L13;
        com.yy.weight.extensions.k.Y(r0);
    L13:
        YYTextView r1 = this.g;
        if (r1 == null) goto L17;
        r1.setText(x0.k(R.string.tips_bomb_round_manager));
    L17:
        YYTextView r2 = this.d;
        if (r2 == null) goto L35;
    L34:
        r2.setText(r6);
    L35:
        g();
        return;
    L9:
        r5 = R.string.sub_tittle_num_bomb_playing_manager_panel;
        goto L10
    L21:
        if (this.a.getType() != PLAYTYPE.WORD.getValue()) goto L23;
        int r7 = R.string.tips_bomb_rule_member_word;
    L24:
        r6 = x0.k(r7);
        YYTextView r8 = this.f;
        if (r8 == null) goto L27;
        com.yy.weight.extensions.k.E(r8);
    L27:
        YYTextView r9 = this.g;
        if (r9 == null) goto L31;
        r9.setText(x0.k(R.string.tips_bomb_round_member));
    L31:
        r2 = this.d;
        if (r2 != null) goto L34;
    L23:
        r7 = R.string.tips_bomb_rule_member_num;
        goto L24
    }

    @KvoMethodAnnotation(name = "key_bomb_number", sourceClass = BombModuleData.class)
    public final void onNumUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        g();
    }

    @KvoMethodAnnotation(name = "key_bomb_word", sourceClass = BombModuleData.class)
    public final void onWordUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        g();
    }
}
