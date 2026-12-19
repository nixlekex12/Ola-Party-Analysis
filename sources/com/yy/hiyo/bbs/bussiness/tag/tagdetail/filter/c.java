package com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.util.p;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.weight.rangebar.RangeSeekBar;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    @NotNull
    public static final a i = null;

    @Nullable
    private RangeSeekBar a;

    @Nullable
    private RadioGroup b;

    @Nullable
    private YYTextView c;

    @Nullable
    private Switch d;

    @Nullable
    private PostFilterParam f;

    @Nullable
    private Function1<? super PostFilterParam, Unit> g;

    @Nullable
    private Function1<? super Boolean, Unit> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SexOption.values().length];
            r0[SexOption.ALL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SexOption.MALE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SexOption.FEMALE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.c$c, reason: collision with other inner class name */
    public static final class C1129c implements RangeSeekBar.a {
        final /* synthetic */ c a;

        C1129c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void a(@Nullable RangeSeekBar r1) {
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void b(@Nullable RangeSeekBar r1) {
        }

        @Override // com.yy.weight.rangebar.RangeSeekBar.a
        public void c(@Nullable RangeSeekBar r1, int r2, int r3, boolean r4) {
            c.c(this.a, r2 + d.b(), r3 + d.b());
        }
    }

    static {
        i = new a(null);
    }

    public c() {
    }

    public static /* synthetic */ void a(c r0, Dialog r1, View r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void b(c r0, CompoundButton r1, boolean r2) {
        d(r0, r1, r2);
    }

    public static final /* synthetic */ void c(c r0, int r1, int r2) {
        r0.g(r1, r2);
    }

    private static final void d(c r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super Boolean, Unit> r3 = r0.h;
        if (r3 == null) goto L6;
        r3.invoke(Boolean.valueOf(r2));
        return;
    }

    private static final void e(c r5, Dialog r6, View r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Function1<? super PostFilterParam, Unit> r8 = r5.g;
        if (r8 == null) goto L38;
        RangeSeekBar r1 = r5.a;
        boolean r2 = false;
        if (r1 == null) goto L7;
        int r3 = r1.getProgressStart();
    L8:
        Integer r4 = Integer.valueOf(r3 + d.b());
        RangeSeekBar r9 = r5.a;
        if (r9 == null) goto L11;
        int r10 = r9.getProgressEnd();
    L12:
        p r0 = new p(r4, Integer.valueOf(r10 + d.b()));
        RadioGroup r11 = r5.b;
        if (r11 == null) goto L15;
        Integer r12 = Integer.valueOf(r11.getCheckedRadioButtonId());
    L17:
        if (r12 == null) goto L23;
        if (r12.intValue() != R.id.genderAllRb) goto L23;
    L21:
        SexOption r13 = SexOption.ALL;
    L34:
        Switch r14 = r5.d;
        if (r14 == null) goto L37;
        r2 = r14.isChecked();
    L37:
        r8.invoke(new PostFilterParam(r0, r13, r2));
    L23:
        if (r12 == null) goto L29;
        if (r12.intValue() != R.id.genderMaleRb) goto L29;
        r13 = SexOption.MALE;
    L29:
        if (r12 == null) goto L21;
        if (r12.intValue() != R.id.genderFemaleRb) goto L21;
        r13 = SexOption.FEMALE;
        goto L34
    L15:
        r12 = null;
        goto L17
    L11:
        r10 = 0;
        goto L12
    L7:
        r3 = 0;
    L38:
        r6.dismiss();
    }

    private final Drawable f(Context r5, Drawable r6) {
        if (r6 != null) goto L4;
    L14:
        return r6;
    L4:
        if ((r6 instanceof BitmapDrawable) == false) goto L14;
        if (((BitmapDrawable) r6).getBitmap() != null) goto L15;
        return null;
    L15:
        Bitmap r7 = com.yy.base.memoryrecycle.b.f(((BitmapDrawable) r6).getBitmap(), w0.d(28.0f), w0.d(28.0f), false);     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r7, "createScaledBitmap(image…Utils.dip2Px(28f), false)");     // Catch: Throwable -> L11
        return new BitmapDrawable(r5.getResources(), r7);
    L11:
        th = move-exception;
        m.e("TagDetailFilterDialog", th);
        return null;
    }

    private final void g(int r2, int r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append('-');
        r0.append(r3);
        String r4 = r0.toString();
        YYTextView r5 = this.c;
        if (r5 == null) goto L7;
        r5.setText(r4);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    public final void h(@Nullable Function1<? super PostFilterParam, Unit> r1) {
        this.g = r1;
    }

    public final void i(@NotNull PostFilterParam r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        this.f = r5;
        SexOption r0 = r5.c();
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        RadioGroup r2 = this.b;
        if (r2 == null) goto L19;
        int r3 = R.id.genderAllRb;
    L18:
        r2.check(r3);
    L19:
        p r4 = new p(Integer.valueOf(d.b()), Integer.valueOf(d.a()));
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L22
        Object r7 = Result.m826constructorimpl(r4.e(r5.b()));     // Catch: Throwable -> L22
    L24:
        Object r8 = r4;
        if (Result.m829exceptionOrNullimpl(r7) != null) goto L27;
        r8 = r7;
    L27:
        p r9 = (p) r8;
        RangeSeekBar r10 = this.a;
        if (r10 == null) goto L30;
        r10.u(((Number) r9.c()).intValue() - d.b(), ((Number) r9.d()).intValue() - d.b());
    L30:
        Object r11 = r5.b().c();
        Intrinsics.checkNotNullExpressionValue(r11, "param.ageRangeOption.lower");
        int r12 = ((Number) r11).intValue();
        Object r13 = r5.b().d();
        Intrinsics.checkNotNullExpressionValue(r13, "param.ageRangeOption.upper");
        g(r12, ((Number) r13).intValue());
        Switch r14 = this.d;
        if (r14 == null) goto L37;
        r14.setChecked(r5.d());
        return;
    L37:
        return;
    L22:
        th = move-exception;
        Result.a r15 = Result.Companion;
        r7 = Result.m826constructorimpl(n.a(th));
        goto L24
    L5:
        if (r1 != 2) goto L7;
        r2 = this.b;
        if (r2 == null) goto L19;
        r3 = R.id.genderMaleRb;
        goto L18
    L7:
        if (r1 != 3) goto L19;
        r2 = this.b;
        if (r2 == null) goto L19;
        r3 = R.id.genderFemaleRb;
        goto L18
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Window r0 = r6.getWindow();
        if (r0 != null) goto L7;
        return;
    L7:
        r6.setContentView(R.layout.layout_bbs_tag_detail_post_filter);
        r6.setCancelable(true);
        r6.setCanceledOnTouchOutside(true);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.height = -2;
        r1.width = -1;
        r0.setAttributes(r1);
        r0.setWindowAnimations(R.style.DialogAnimation);
        this.b = (RadioGroup) r0.findViewById(R.id.genderRg);
        this.a = (RangeSeekBar) r0.findViewById(R.id.ageRangeSb);
        this.d = (Switch) r0.findViewById(R.id.sameCitySb);
        this.c = (YYTextView) r0.findViewById(R.id.ageRangeTv);
        PostFilterParam r2 = this.f;
        if (r2 == null) goto L10;
        i(r2);
    L10:
        RangeSeekBar r3 = this.a;
        if (r3 == null) goto L18;
        Context r4 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.context");
        Drawable r5 = f(r4, r3.getThumbStart());
        Context r7 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "dialog.context");
        Drawable r8 = f(r7, r3.getThumbEnd());
        if (r5 == null) goto L15;
        r3.P(r5, RangeSeekBar.WhichThumb.Start);
    L15:
        if (r8 == null) goto L17;
        r3.P(r8, RangeSeekBar.WhichThumb.End);
    L17:
        r3.setMax(d.a() - d.b());
        r3.setOnRangeSeekBarChangeListener(new C1129c(this));
        g(r3.getProgressStart() + d.b(), r3.getProgressEnd() + d.b());
    L18:
        Switch r9 = this.d;
        if (r9 == null) goto L21;
        r9.setOnCheckedChangeListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.a(this));
    L21:
        ((YYTextView) r0.findViewById(R.id.confirmTv)).setOnClickListener(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.b(this, r6));
    }

    public final void j(boolean r2) {
        Switch r0 = this.d;
        if (r0 == null) goto L7;
        r0.setChecked(r2);
        return;
    }

    public final void k(@Nullable Function1<? super Boolean, Unit> r1) {
        this.h = r1;
    }
}
