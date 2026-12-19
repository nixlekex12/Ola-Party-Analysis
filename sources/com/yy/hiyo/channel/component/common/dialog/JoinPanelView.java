package com.yy.hiyo.channel.component.common.dialog;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.hiyo.channel.databinding.x1;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class JoinPanelView extends YYConstraintLayout {

    @Nullable
    private Function1<? super String, Unit> d;

    @NotNull
    private final x1 f;

    @SourceDebugExtension
    public static final class a implements TextWatcher {
        final /* synthetic */ JoinPanelView a;

        public a(JoinPanelView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r3) {
            int r4 = kotlin.text.h.f1(JoinPanelView.t3(this.a).b.getText().toString()).toString().length();
            YYTextView r0 = JoinPanelView.t3(this.a).c;
            StringBuilder r1 = new StringBuilder();
            r1.append(r4);
            r1.append('/');
            r1.append(150);
            r0.setText(r1.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @JvmOverloads
    public JoinPanelView(@NotNull final Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        x1 r7 = x1.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…anelViewBinding::inflate)");
        this.f = r7;
        setBackgroundResource(R.drawable.shape_join_panel_view_bg);
        r7.d.setOnClickListener(new f(r4, this));
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = x1.b(r8, this);
        goto L7
    }

    public /* synthetic */ JoinPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(Context r0, JoinPanelView r1, View r2) {
        s3(r0, r1, r2);
    }

    private static final void s3(Context r0, JoinPanelView r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a0.b(r0, r1.f.b);
        Function1<? super String, Unit> r3 = r1.d;
        if (r3 == null) goto L6;
        r3.invoke(kotlin.text.h.f1(r1.f.b.getText().toString()).toString());
        return;
    }

    public static final /* synthetic */ x1 t3(JoinPanelView r0) {
        return r0.f;
    }

    private final void u3() {
        YYEditText r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvEdit");
        r0.addTextChangedListener(new a(this));
    }

    @Nullable
    public final Function1<String, Unit> getOnJoinRequest() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnJoinRequest(@Nullable Function1<? super String, Unit> r1) {
        this.d = r1;
    }
}
