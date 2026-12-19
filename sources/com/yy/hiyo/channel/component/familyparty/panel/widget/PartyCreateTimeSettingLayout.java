package com.yy.hiyo.channel.component.familyparty.panel.widget;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TimePicker;
import com.live.party.R;
import com.yy.appbase.ui.dialog.j0;
import com.yy.appbase.ui.dialog.q;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.e0;
import com.yy.weight.extensions.k;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PartyCreateTimeSettingLayout extends YYLinearLayout {

    @NotNull
    private static final a i = null;

    @NotNull
    private final e0 a;
    private int b;

    @Nullable
    private Function2<? super Long, ? super Long, Unit> c;

    @NotNull
    private String d;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private SimpleDateFormat h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements j0.a {
        final /* synthetic */ PartyCreateTimeSettingLayout a;
        final /* synthetic */ int b;

        b(PartyCreateTimeSettingLayout r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.j0.a
        public void onCancel() {
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(@Nullable DatePicker r5, int r6, int r7, int r8) {
            PartyCreateTimeSettingLayout r9 = this.a;
            int r0 = this.b;
            d0 r1 = d0.a;
            String r10 = String.format(r6 + "%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r7), Integer.valueOf(r8)}, 2));
            Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
            PartyCreateTimeSettingLayout.D(r9, r0, r10);
        }
    }

    static {
        i = new a(null);
    }

    public PartyCreateTimeSettingLayout(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        e0 r7 = e0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r7;
        this.b = -1;
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = new SimpleDateFormat("MM-dd-yyyy HH:mm");
        setGravity(1);
        setOrientation(0);
        r7.c.setOnClickListener(new f(this));
        r7.b.setOnClickListener(new g(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e0.b(r8, this);
        goto L7
    }

    public PartyCreateTimeSettingLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        e0 r7 = e0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r7;
        this.b = -1;
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = new SimpleDateFormat("MM-dd-yyyy HH:mm");
        setGravity(1);
        setOrientation(0);
        r7.c.setOnClickListener(new f(this));
        r7.b.setOnClickListener(new g(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = e0.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void A(DialogInterface r0, int r1) {
        N(r0, r1);
    }

    private static final void B(PartyCreateTimeSettingLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H(0);
    }

    private static final void C(PartyCreateTimeSettingLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H(1);
    }

    public static final /* synthetic */ void D(PartyCreateTimeSettingLayout r0, int r1, String r2) {
        r0.O(r1, r2);
    }

    private final void E() {
        boolean r1 = true;
        if (this.f.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        if (this.g.length() == 0) goto L11;
        r1 = false;
    L11:
        if (r1 == true) goto L19;
        long r2 = J(this.f);
        long r3 = J(this.g);
        Function2<? super Long, ? super Long, Unit> r4 = this.c;
        if (r4 == null) goto L18;
        r4.invoke(Long.valueOf(r2), Long.valueOf(r3));
        return;
    L18:
        return;
    L19:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final boolean F() {
        if (TextUtils.isEmpty(this.f) == false) goto L5;
        return true;
    L5:
        if (TextUtils.isEmpty(this.g) == true) goto L16;
        long r0 = J(this.f);
        long r2 = J(this.g);
        if (r2 > 0) goto L9;
        return true;
    L9:
        if (r0 > 0) goto L11;
        return true;
    L11:
        if (r2 > r0) goto L19;
        ToastUtils.l(getContext(), R.string.tips_family_party_time_invalid);
        return false;
    L19:
        return true;
    L16:
        return true;
    }

    private final void H(int r3) {
        if (this.d.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        L(r3);
        return;
    L8:
        P(this, r3, null, 2, null);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final long J(String r3) {
        Date r4 = this.h.parse(r3);
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.getTime();
    }

    private final void L(final int r7) {
        this.b = r7;
        boolean r0 = com.yy.appbase.util.g.a().b();
        Calendar r1 = Calendar.getInstance();
        int r3 = r1.get(1);
        int r4 = r1.get(2) + 1;
        int r2 = r1.get(5);
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        r5.append('-');
        r5.append(r4);
        r5.append('-');
        r5.append(r2);
        String r6 = r5.toString();
        if (r0 == false) goto L5;
        final q.a r8 = new q.a(k.n(this));
        r8.h(r6);
        r8.k(new h(this, r7, r8));
        r8.i(new i());
        r8.d().show();
        return;
    L5:
        j0 r9 = new j0(getContext(), 3, new b(this, r7));
        r9.g(true);
        r9.j(r6);
        r9.show();
    }

    private static final void M(PartyCreateTimeSettingLayout r6, int r7, q.a r8, DialogInterface r9, int r10) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$builder");
        r9.dismiss();
        String r0 = r8.f();
        Intrinsics.checkNotNullExpressionValue(r0, "builder.str");
        r6.O(r7, kotlin.text.h.J(r0, "-", "", false, 4, null));
    }

    private static final void N(DialogInterface r0, int r1) {
        r0.dismiss();
    }

    private final void O(final int r7, String r8) {
        if (r8.length() != 8) goto L5;
        String r0 = r8.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        String r1 = r8.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");
        String r9 = r8.substring(6);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).substring(startIndex)");
        this.d = r1 + '-' + r9 + '-' + r0;
    L5:
        new TimePickerDialog(getContext(), new j(this, r7), 0, 0, true).show();
    }

    static /* synthetic */ void P(PartyCreateTimeSettingLayout r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.O(r1, r2);
    }

    private static final void T(PartyCreateTimeSettingLayout r3, int r4, TimePicker r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        d0 r8 = d0.a;
        String r9 = String.format("%s %02d:%02d", Arrays.copyOf(new Object[]{r3.d, Integer.valueOf(r6), Integer.valueOf(r7)}, 3));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        if (r4 == 0) goto L9;
        if (r4 != 1) goto L16;
        r3.g = r9;
        if (r3.F() == false) goto L14;
        YYTextView r10 = r3.a.b;
    L12:
        r10.setText(r9);
        r3.E();
        return;
    L14:
        return;
    L16:
        return;
    L9:
        r3.f = r9;
        if (r3.F() == false) goto L15;
        r10 = r3.a.c;
        goto L12
    }

    public static /* synthetic */ void r(PartyCreateTimeSettingLayout r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void s(PartyCreateTimeSettingLayout r0, int r1, TimePicker r2, int r3, int r4) {
        T(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void u(PartyCreateTimeSettingLayout r0, int r1, q.a r2, DialogInterface r3, int r4) {
        M(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void z(PartyCreateTimeSettingLayout r0, View r1) {
        B(r0, r1);
    }

    public final void K() {
        this.d = "";
        this.f = "";
        this.g = "";
        this.a.c.setText(x0.k(R.string.family_party_activity_start_time));
        this.a.b.setText(x0.k(R.string.family_party_activity_end_time));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTimeSettingListener(@NotNull Function2<? super Long, ? super Long, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = r2;
    }
}
