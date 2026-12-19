package com.yy.hiyo.newhome.homgdialog.birthupdate;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import com.facebook.ads.AdError;
import com.live.party.R;
import com.yy.appbase.ui.dialog.HDatePicker;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BirthUpdatePage extends YYFrameLayout {

    @NotNull
    public static final b g = null;

    @NotNull
    private HDatePicker a;

    @NotNull
    private YYTextView b;

    @NotNull
    private YYTextView c;
    private List<NumberPicker> d;

    @Nullable
    private c f;

    public static final class a implements DatePicker.OnDateChangedListener {
        final /* synthetic */ BirthUpdatePage a;

        a(BirthUpdatePage r1) {
            this.a = r1;
        }

        @Override // android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(@Nullable DatePicker r1, int r2, int r3, int r4) {
            BirthUpdatePage.mc(this.a, r2, r3 + 1, r4);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface c {
        void a(@NotNull String r1);
    }

    static {
        g = new b(null);
    }

    @JvmOverloads
    public BirthUpdatePage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BirthUpdatePage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        pc(null);
        findViewById(R.id.root_view_birth).setOnClickListener(new com.yy.hiyo.newhome.homgdialog.birthupdate.b());
        View r6 = findViewById(R.id.date_picker);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.date_picker)");
        this.a = (HDatePicker) r6;
        View r7 = findViewById(R.id.tv_age_restriction_tip);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tv_age_restriction_tip)");
        this.b = (YYTextView) r7;
        View r8 = findViewById(R.id.btn_done);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.btn_done)");
        this.c = (YYTextView) r8;
        this.a.init(AdError.SERVER_ERROR_CODE, 0, 1, new a(this));
        this.c.setOnClickListener(new com.yy.hiyo.newhome.homgdialog.birthupdate.c(this));
        qc();
        setDividerColor(x0.b(R.color.date_packer_ok));
    }

    public /* synthetic */ BirthUpdatePage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(BirthUpdatePage r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(View r0) {
        jc(r0);
    }

    private static final void jc(View r0) {
    }

    private static final void lc(BirthUpdatePage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r5 = com.yy.appbase.util.a.b(r3.a.getYear(), r3.a.getMonth() + 1, r3.a.getDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(r5, "getBirthdayString(mDateP…, mDatePicker.dayOfMonth)");
        m.l("BirthUpdatePage", "current = " + r5, new Object[0]);
        if (com.yy.appbase.util.a.a(r5) >= com.yy.appbase.data.c.b()) goto L6;
        r3.b.setText(x0.k(R.string.profile_birth_restriction));
        return;
    L6:
        c r6 = r3.f;
        if (r6 == null) goto L10;
        r6.a(r5);
        return;
    }

    public static final /* synthetic */ void mc(BirthUpdatePage r0, int r1, int r2, int r3) {
        r0.uc(r1, r2, r3);
    }

    private final void qc() {
        this.d = new ArrayList();
        int r2 = 0;
        View r1 = this.a.getChildAt(0);     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.LinearLayout");     // Catch: Exception -> L11
        View r3 = ((LinearLayout) r1).getChildAt(0);     // Catch: Exception -> L11
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.LinearLayout");     // Catch: Exception -> L11
        LinearLayout r4 = (LinearLayout) r3;     // Catch: Exception -> L11
        int r0 = r4.getChildCount();     // Catch: Exception -> L11
    L4:
        if (r2 >= r0) goto L15;
        View r5 = r4.getChildAt(r2);     // Catch: Exception -> L11
        Intrinsics.f(r5, "null cannot be cast to non-null type android.widget.NumberPicker");     // Catch: Exception -> L11
        NumberPicker r6 = (NumberPicker) r5;     // Catch: Exception -> L11
        List<NumberPicker> r7 = this.d;     // Catch: Exception -> L11
        if (r7 != null) goto L8;
        Intrinsics.x("mPickers");     // Catch: Exception -> L11
        r7 = null;
    L8:
        r7.add(r2, r6);     // Catch: Exception -> L11
        r2 = r2 + 1;
        goto L4
    L15:
        return;
    }

    private final void uc(int r1, int r2, int r3) {
        String r4 = com.yy.appbase.util.a.b(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getBirthdayString(year, month, day)");
        if (com.yy.appbase.util.a.a(r4) < com.yy.appbase.data.c.b()) goto L6;
        this.b.setText("");
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void pc(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.layout_update_birth, this);
    }

    public final void setBirthCallback(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "birthCallback");
        this.f = r2;
    }

    public final void setDividerColor(int r8) {
        int r0 = 0;
        List<NumberPicker> r1 = this.d;     // Catch: IllegalAccessException -> L14 Throwable -> L16
        if (r1 != null) goto L7;
        Intrinsics.x("mPickers");     // Catch: IllegalAccessException -> L14 Throwable -> L16
        r1 = null;
    L7:
        int r2 = r1.size();     // Catch: IllegalAccessException -> L14 Throwable -> L16
    L8:
        if (r0 >= r2) goto L22;
        List<NumberPicker> r4 = this.d;     // Catch: IllegalAccessException -> L14 Throwable -> L16
        if (r4 != null) goto L12;
        Intrinsics.x("mPickers");     // Catch: IllegalAccessException -> L14 Throwable -> L16
        r4 = null;
    L12:
        NumberPicker r5 = r4.get(r0);     // Catch: IllegalAccessException -> L14 Throwable -> L16
        Field r6 = NumberPicker.class.getDeclaredField("mSelectionDivider");     // Catch: IllegalAccessException -> L14 Throwable -> L16
        r6.setAccessible(true);     // Catch: IllegalAccessException -> L14 Throwable -> L16
        r6.set(r5, new ColorDrawable(r8));     // Catch: IllegalAccessException -> L14 Throwable -> L16
        r0 = r0 + 1;
        goto L8
    L22:
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
    }
}
