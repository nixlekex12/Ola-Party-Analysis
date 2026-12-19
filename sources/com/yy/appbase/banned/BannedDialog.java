package com.yy.appbase.banned;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.GlobalBanInterface;
import com.yy.weight.extensions.k;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class BannedDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a p = null;
    private final boolean a;

    @Nullable
    private final String b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;
    private long i;
    private int j;

    @NotNull
    private String k;
    private long l;
    private long m;

    @Nullable
    private b n;

    @NotNull
    private final c o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1);

        void b(@NotNull GlobalBanInterface.b r1);

        void c();

        void d();

        void onCancel();
    }

    public static final class c implements Runnable {
        final /* synthetic */ BannedDialog a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        c(BannedDialog r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = BannedDialog.H(this.a);
            BannedDialog r1 = this.a;
            if (r0 != 0) goto L5;
            r1.dismiss();
            return;
        L5:
            long r2 = BannedDialog.H(r1);
            BannedDialog r3 = this.a;
            if (r2 <= 0) goto L13;
            BannedDialog.I(r3, BannedDialog.H(r3) - 1);
            YYTextView r4 = BannedDialog.F(this.a);
            if (r4 == null) goto L11;
            r4.setText(BannedDialog.E(this.a, this.b, this.c));
        L11:
            u.X(this, 990);
            return;
        L13:
            if (BannedDialog.H(r3) >= 0) goto L21;
            YYTextView r5 = BannedDialog.F(this.a);
            if (r5 == null) goto L22;
            r5.setText(BannedDialog.E(this.a, this.b, this.c));
            return;
        L22:
            return;
        }
    }

    static {
        p = new a(null);
    }

    public BannedDialog(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6, long r8, int r10, boolean r11, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "bannedTittle");
        Intrinsics.checkNotNullParameter(r4, "bannedContent");
        Intrinsics.checkNotNullParameter(r5, "bannedReason");
        super(r2, R.style.normal_yydialog);
        this.a = r11;
        this.b = r12;
        this.i = r6;
        this.j = r10;
        this.k = "";
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        View r7 = LayoutInflater.from(r2).inflate(P(), null);
        setContentView(r7);
        this.l = r8;
        this.c = (YYTextView) r7.findViewById(R.id.tv_banned_tittle);
        this.d = (YYTextView) r7.findViewById(R.id.tv_banned_content);
        this.f = (YYTextView) r7.findViewById(R.id.tv_cancel);
        this.g = (YYTextView) r7.findViewById(R.id.tv_appeal);
        YYTextView r9 = (YYTextView) r7.findViewById(R.id.tv_vip);
        this.h = r9;
        if (r11 == false) goto L6;
        if (r9 == null) goto L6;
        k.Y(r9);
    L6:
        YYTextView r13 = this.c;
        if (r13 == null) goto L10;
        r13.setText(r3);
    L10:
        YYTextView r14 = this.d;
        if (r14 == null) goto L14;
        r14.setMovementMethod(LinkMovementMethod.getInstance());
    L14:
        YYTextView r15 = this.d;
        if (r15 == null) goto L18;
        r15.setText(L(r4, r5));
    L18:
        YYTextView r16 = this.g;
        if (r16 == null) goto L21;
        r16.setOnClickListener(new com.yy.appbase.banned.a(this));
    L21:
        YYTextView r17 = this.h;
        if (r17 == null) goto L24;
        r17.setOnClickListener(new com.yy.appbase.banned.b(this));
    L24:
        YYTextView r18 = this.f;
        if (r18 == null) goto L27;
        r18.setOnClickListener(new com.yy.appbase.banned.c(this));
    L27:
        setOnDismissListener(new d(this));
        this.o = new c(this, r4, r5);
    }

    public /* synthetic */ BannedDialog(Context r15, String r16, String r17, String r18, long r19, long r21, int r23, boolean r24, String r25, int r26, DefaultConstructorMarker r27) {
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r12 = false;
    L7:
        if ((r26 & 256) == 0) goto L9;
        String r13 = null;
    L10:
        this(r15, r16, r17, r18, r19, r21, r23, r12, r13);
        return;
    L9:
        r13 = r25;
        goto L10
    L5:
        r12 = r24;
        goto L7
    }

    private static final void B(BannedDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.V();
    }

    private static final void C(BannedDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
        b r2 = r0.n;
        if (r2 == null) goto L6;
        r2.onCancel();
        return;
    }

    private static final void D(BannedDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        u.Z(r0.o);
    }

    public static final /* synthetic */ CharSequence E(BannedDialog r0, String r1, String r2) {
        return r0.L(r1, r2);
    }

    public static final /* synthetic */ YYTextView F(BannedDialog r0) {
        return r0.d;
    }

    public static final /* synthetic */ long H(BannedDialog r2) {
        return r2.l;
    }

    public static final /* synthetic */ void I(BannedDialog r0, long r1) {
        r0.l = r1;
    }

    private final CharSequence K(CharSequence r8, String r9) {
        String r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return r8;
    L11:
        int r2 = h.n0(r8, r9, 0, false, 6, null);
        if (r2 >= 0) goto L15;
        return r8;
    L15:
        if ((r8 instanceof SpannableStringBuilder) == false) goto L17;
        SpannableStringBuilder r10 = (SpannableStringBuilder) r8;
    L18:
        r10.setSpan(new f(i.e("#ffc102"), new BannedDialog$genBannedDetailUrl$clickableSpan$1(this)), r2, r9.length() + r2, 17);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "ban_details_show"));
        return r10;
    L17:
        r10 = new SpannableStringBuilder(r8);
        goto L18
    L5:
        if (h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    private final CharSequence L(String r7, String r8) {
        int r0 = this.j;
        if (r0 != 1) goto L5;
        CharSequence r9 = p1.v(R.string.short_tips_app_banned_new, new Object[]{T(this.l), r8});
    L14:
        if (r9 != null) goto L16;
        return r9;
    L16:
        return K(r9, r8);
    L5:
        if (r0 == 2) goto L12;
        if (r0 != 3) goto L8;
        r9 = x0.l(R.string.title_ban_content, new Object[]{T(this.l), r8});
        goto L14
    L8:
        if (r0 == 4) goto L10;
        r9 = null;
        goto L14
    L10:
        r9 = p1.v(R.string.tips_banned_reason_new, new Object[]{r8, T(this.l)});
        goto L14
    L12:
        r9 = p1.v(R.string.tips_unseal_time, new Object[]{r7, S(), U()});
        goto L14
    }

    private final String S() {
        long r0 = this.l / ((long) 86400);
        this.m = r0;
        if (r0 > 0) goto L7;
        return "0";
    L7:
        return String.valueOf(r0);
    }

    private final String T(long r9) {
        if (r9 != (-1)) goto L6;
        String r10 = x0.k(R.string.tips_short_forever);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_short_forever)");
        return r10;
    L6:
        long r3 = TimeUnit.HOURS.toSeconds(1);
        long r0 = TimeUnit.MINUTES.toSeconds(1);
        long r5 = r9 / r3;
        long r2 = (r9 % r3) / r0;
        long r11 = r9 % r0;
        if (r5 <= 0) goto L11;
        StringBuilder r1 = new StringBuilder();
        r1.append(r5);
        r1.append(':');
    L9:
        r1.append(r2);
        r1.append(':');
        r1.append(r11);
        return r1.toString();
    L11:
        if (r2 <= 0) goto L14;
        r1 = new StringBuilder();
        goto L9
    L14:
        return String.valueOf(r11);
    }

    private final String U() {
        long r0 = this.l;
        if (r0 <= 0) goto L7;
        return com.yy.base.utils.d.a.d((r0 * ((long) 1000)) - ((long) TimeZone.getDefault().getRawOffset()), "HHmmss");
    L7:
        if (r0 < 0) goto L14;
        if (this.i < 0) goto L14;
        return "";
    L14:
        return x0.k(R.string.tips_short_forever);
    }

    public static /* synthetic */ void p(BannedDialog r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void r(BannedDialog r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void s(BannedDialog r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void v(BannedDialog r0, DialogInterface r1) {
        D(r0, r1);
    }

    private static final void z(BannedDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
        b r2 = r0.n;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    @Nullable
    public final String N() {
        return this.b;
    }

    public int P() {
        return R.layout.layout_banned_dialog;
    }

    @Nullable
    public final b R() {
        return this.n;
    }

    public void V() {
        dismiss();
        b r0 = this.n;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public final void W(int r2) {
        YYTextView r0 = this.g;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    public final void X(@Nullable b r1) {
        this.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L9;
        r1.width = -1;
    L9:
        if (r1 == null) goto L13;
        r1.height = -2;
    L13:
        if (this.j == 3) goto L16;
        u.X(this.o, 990);
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
