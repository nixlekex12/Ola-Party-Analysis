package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.hiyo.plugintools.databinding.b0;
import com.yy.hiyo.plugintools.voter.ui.creator.vh.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VoteCreatorSearchDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final c a;

    @NotNull
    private final b0 b;

    @NotNull
    private final List<s> c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final List<s> f;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.plugintools.voter.ui.creator.vh.b {
        final /* synthetic */ VoteCreatorSearchDialog a;

        a(VoteCreatorSearchDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.b
        public void a(@NotNull s r10, boolean r11) {
            Intrinsics.checkNotNullParameter(r10, "user");
            Object r2 = null;
            if (r11 == false) goto L15;
            Iterator r12 = VoteCreatorSearchDialog.z(this.a).iterator();
        L6:
            if (r12.hasNext() == false) goto L13;
            Object r3 = r12.next();
            if (((s) r3).b().a().uid != r10.b().a().uid) goto L10;
            boolean r4 = true;
        L11:
            if (r4 == false) goto L6;
            r2 = r3;
            goto L13
        L10:
            r4 = false;
        L13:
            if (r2 != null) goto L38;
            VoteCreatorSearchDialog.z(this.a).add(r10);
            return;
        L38:
            return;
        L15:
            Iterator r13 = VoteCreatorSearchDialog.z(this.a).iterator();
        L17:
            if (r13.hasNext() == false) goto L24;
            Object r5 = r13.next();
            if (((s) r5).b().a().uid != r10.b().a().uid) goto L21;
            boolean r6 = true;
        L22:
            if (r6 == false) goto L17;
            r2 = r5;
            goto L24
        L21:
            r6 = false;
        L24:
            s r7 = (s) r2;
            if (r7 == null) goto L40;
            VoteCreatorSearchDialog.z(this.a).remove(r7);
            return;
        }

        @Override // com.yy.hiyo.plugintools.voter.ui.creator.vh.b
        public boolean b(long r8) {
            if (VoteCreatorSearchDialog.C(this.a).b(r8) == true) goto L15;
            Iterator r0 = VoteCreatorSearchDialog.z(this.a).iterator();
        L6:
            if (r0.hasNext() == false) goto L13;
            Object r3 = r0.next();
            if (((s) r3).b().a().uid != r8) goto L10;
            boolean r4 = true;
        L11:
            if (r4 == false) goto L6;
        L14:
            if (r3 != null) goto L15;
            return false;
        L10:
            r4 = false;
            goto L11
        L13:
            r3 = null;
        L15:
            return true;
        }
    }

    public VoteCreatorSearchDialog(@NotNull Context r14, @NotNull c r15) {
        Intrinsics.checkNotNullParameter(r14, "context");
        Intrinsics.checkNotNullParameter(r15, "listener");
        super(r14, R.style.normal_yydialog);
        this.a = r15;
        b0 r16 = b0.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r16, "inflate(layoutInflater)");
        this.b = r16;
        this.c = new ArrayList();
        this.d = kotlin.k.b(new VoteCreatorSearchDialog$adapter$2(this));
        this.f = new ArrayList();
        setContentView(r16.b());
        F(this);
        com.yy.weight.extensions.k.k(r16.b, 0, new AnonymousClass1(this), 1, null);
        E().w(s.class, com.yy.hiyo.plugintools.voter.ui.creator.vh.n.a.e(new a(this)));
        r16.j.setAdapter(E());
        r16.h.setOnEditorActionListener(new h(this));
        r16.h.setInputType(3);
        com.yy.weight.extensions.k.k(r16.f, 0, new AnonymousClass4(this), 1, null);
        com.yy.weight.extensions.k.k(r16.d, 0, new AnonymousClass5(this), 1, null);
    }

    public static final /* synthetic */ List B(VoteCreatorSearchDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ c C(VoteCreatorSearchDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ void D(VoteCreatorSearchDialog r0, boolean r1) {
        r0.I(r1);
    }

    private final me.drakeet.multitype.f E() {
        return (me.drakeet.multitype.f) this.d.getValue();
    }

    private final void F(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void H(final String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        I(true);
        return;
    L12:
        this.a.q(p1.P(r5), new VoteCreatorSearchDialog$searchUser$1(this, r5));
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    private final void I(boolean r3) {
        if (r3 == false) goto L5;
        YYRecyclerView r4 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.searchResultLv");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.searchEmptyTv");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        YYRecyclerView r6 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.searchResultLv");
        com.yy.weight.extensions.k.Y(r6);
        YYTextView r7 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.searchEmptyTv");
        com.yy.weight.extensions.k.E(r7);
    }

    public static /* synthetic */ boolean p(VoteCreatorSearchDialog r0, TextView r1, int r2, KeyEvent r3) {
        return r(r0, r1, r2, r3);
    }

    private static final boolean r(VoteCreatorSearchDialog r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 == 3) goto L10;
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getKeyCode() == 66) goto L10;
        return false;
    L10:
        a0.b(r0.getContext(), r0.b.h);
        r0.H(r0.b.h.getText().toString());
        return true;
    }

    public static final /* synthetic */ me.drakeet.multitype.f s(VoteCreatorSearchDialog r0) {
        return r0.E();
    }

    public static final /* synthetic */ b0 v(VoteCreatorSearchDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ List z(VoteCreatorSearchDialog r0) {
        return r0.f;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f.clear();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        YYEditText r0 = this.b.h;
        r0.requestFocus();
        a0.d(r0.getContext(), r0);
    }
}
