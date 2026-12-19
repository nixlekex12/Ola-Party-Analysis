package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelIntroWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.controller.k a;

    @Nullable
    private SimpleTitleBar b;

    @Nullable
    private YYEditText c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;
    private boolean g;

    @NotNull
    private InputFilter h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ ChannelIntroWindow a;

        b(ChannelIntroWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            ChannelIntroWindow.Ac(this.a);
        }
    }

    static {
        i = new a(null);
    }

    public ChannelIntroWindow(@NotNull Context r3, @NotNull com.yy.hiyo.channel.component.setting.controller.k r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "DiscoveryWindow");
        this.a = r4;
        this.h = new g();
        LayoutInflater.from(r3).inflate(R.layout.layout_channel_intro_window, getBaseLayer(), true);
        initView();
        Bc();
        Fc();
    }

    public static final /* synthetic */ void Ac(ChannelIntroWindow r0) {
        r0.Kc();
    }

    private final void Bc() {
        SimpleTitleBar r0 = this.b;
        if (r0 == null) goto L5;
        r0.setNavOnClickListener(new h(this));
    L5:
        YYTextView r1 = this.f;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new i(this));
        return;
    }

    private static final void Cc(ChannelIntroWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void Ec(ChannelIntroWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Jc();
    }

    private static final CharSequence Ic(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        if (r0.toString().contentEquals("\n") == false) goto L5;
        return "";
    L5:
        return null;
    }

    private final void Jc() {
        if (this.g == true) goto L6;
        com.yy.base.logger.m.l("ChannelIntroWindow", "saveIntro enable:" + this.g, new Object[0]);
        return;
    L6:
        Context r0 = getContext();
        YYEditText r3 = this.c;
        if (r3 == null) goto L9;
        Editable r4 = r3.getText();
    L10:
        String r1 = p1.c(r0, String.valueOf(r4));
        com.yy.base.logger.m.l("ChannelIntroWindow", "saveIntro:" + r1, new Object[0]);
        com.yy.hiyo.channel.component.setting.controller.k r2 = this.a;
        Intrinsics.checkNotNullExpressionValue(r1, "info");
        r2.wO(r1);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D4(this.a.tO());
        return;
    L9:
        r4 = null;
        goto L10
    }

    private final void Kc() {
        YYEditText r0 = this.c;
        if (r0 == null) goto L5;
        Editable r1 = r0.getText();
    L6:
        String r2 = String.valueOf(r1);
        int r3 = 100;
        if (com.yy.base.utils.r.e(r2) == false) goto L10;
        r3 = 0;
    L13:
        YYTextView r4 = this.d;
        if (r4 == null) goto L17;
        r4.setText(r3 + "/100");
    L17:
        YYTextView r5 = this.f;
        if (r3 <= 0) goto L23;
        if (r5 == null) goto L22;
        r5.setBackground(x0.e(R.drawable.bg_ffc102_24dp_match));
    L22:
        this.g = true;
        return;
    L23:
        if (r5 == null) goto L26;
        r5.setBackground(x0.e(R.drawable.bg_ffc102_24dp_match_uncompleted));
    L26:
        this.g = false;
        return;
    L10:
        if (r2.length() >= 100) goto L13;
        r3 = r2.length();
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private final void initView() {
        this.b = (SimpleTitleBar) findViewById(R.id.title_bar);
        this.c = (YYEditText) findViewById(R.id.etView);
        YYTextView r0 = (YYTextView) findViewById(R.id.textNumTip);
        this.d = r0;
        int r1 = 0;
        if (r0 != null) goto L6;
    L10:
        YYTextView r2 = (YYTextView) findViewById(R.id.saveBtn);
        this.f = r2;
        if (r2 != null) goto L14;
        return;
    L14:
        if (this.a.uO() == true) goto L17;
        r1 = 8;
    L17:
        r2.setVisibility(r1);
        return;
    L6:
        if (this.a.uO() == false) goto L8;
        int r3 = 0;
    L9:
        r0.setVisibility(r3);
        goto L10
    L8:
        r3 = 8;
        goto L9
    }

    public static /* synthetic */ void uc(ChannelIntroWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(ChannelIntroWindow r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ CharSequence xc(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return Ic(r0, r1, r2, r3, r4, r5);
    }

    public final void Fc() {
        YYEditText r0 = this.c;
        if (r0 == null) goto L6;
        r0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100), this.h});
    L6:
        YYEditText r1 = this.c;
        if (r1 == null) goto L9;
        r1.addTextChangedListener(new b(this));
    L9:
        YYEditText r2 = this.c;
        if (r2 == null) goto L14;
        r2.setEnabled(this.a.uO());
    L14:
        if (this.a.uO() == true) goto L20;
        YYEditText r3 = this.c;
        if (r3 == null) goto L21;
        r3.setHint("");
        return;
    L21:
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.controller.k getController() {
        return this.a;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setIntroInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "intro");
        YYEditText r0 = this.c;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        YYEditText r1 = this.c;
        if (r1 == null) goto L8;
        r1.setSelection(r2.length());
    L8:
        Kc();
    }
}
