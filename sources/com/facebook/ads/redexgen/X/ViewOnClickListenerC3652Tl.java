package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC3652Tl extends AbstractC3506Nv implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E;
    public static final int A0F = 0;
    public int A00;
    public int A01;
    public Bitmap A02;
    public Paint A03;
    public Rect A04;
    public C3780Yn A05;
    public L9 A06;
    public C3654Tn A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final C3502Nr A0B;
    public final Map<String, String> A0C;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0D, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A0E[2].length() != 4) goto L8;
        A0E[3] = "DG";
        r7[r8] = (byte) (r3 ^ 83);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A07() {
        A0D = new byte[]{3, 12, 9, 3, 11, Utf8.REPLACEMENT_BYTE, 19, 15, 21, 18, 3, 5, 8, 12, 67, 3, 11, 29, 29, 11, 0, 9, 11, 28, 127, 121, 111, 120, 105, 102, 99, 105, 97};
    }

    static {
        A0E = new String[]{"idQnrwKrPQs0c3zYYHT6WTvW1aXoRMqQ", "Gekt1WHQiHnIJqxdwB9j8FzDtIJy1cfJ", "sF2V", "CdtBVDHmuEaNC9R8", "jtmNaJ8NDkAfiILRFeCM3WK", "aXO2Ks7stxeTyHMnCxwSATKtkmhK3bmt", "xmLEl9t0StR", ""};
        A07();
        A0F = (int) (LD.A02 * 24.0f);
    }

    public ViewOnClickListenerC3652Tl(C3780Yn r11, AbstractC3883b5 r12, C1P r13, J2 r14, MC r15, RE r16, C3439Lg r17) {
        this(r11, r12.A0L(), r13, r12.A0x().A0F().A06(), r14, r15, r16, r17, r12.A0y());
        this.A0B.A04(r12);
    }

    public ViewOnClickListenerC3652Tl(C3780Yn r11, String r12, C1P r13, J2 r14, MC r15, RE r16, C3439Lg r17, C1U r18) {
        this(r11, r12, r13, false, r14, r15, r16, r17, r18);
    }

    public ViewOnClickListenerC3652Tl(C3780Yn r11, String r12, C1P r13, boolean r14, J2 r15, MC r16, RE r17, C3439Lg r18, C1U r19) {
        super(r11, r13);
        this.A0C = new HashMap();
        this.A05 = r11;
        this.A0A = r14;
        this.A0B = new C3502Nr(r11, r12, r17, r18, r15, r19, r16);
        setOnClickListener(this);
        AbstractC3447Lo.A0G(1001, this);
    }

    public static Bitmap A03(Drawable r5) {
        if ((r5 instanceof BitmapDrawable) == true) goto L5;
        Bitmap r4 = Bitmap.createBitmap(r5.getIntrinsicWidth(), r5.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r4);
        r5.setBounds(0, 0, r3.getWidth(), r3.getHeight());
        r5.draw(r3);
        return r4;
    L5:
        return ((BitmapDrawable) r5).getBitmap();
    }

    private void A05() {
        if (this.A0A == false) goto L12;
        String r3 = this.A09;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.contains(A04(12, 12, 61)) == false) goto L11;
        EnumC3455Lw r1 = EnumC3455Lw.A0N;
    L9:
        this.A02 = A03(AbstractC3456Lx.A03(this.A05, r1));
        this.A03 = new Paint();
        int r2 = A0F;
        setPadding(r2, 0, r2, 0);
        return;
    L11:
        r1 = EnumC3455Lw.A0b;
        goto L9
    }

    private void A06() {
        L9 r0 = this.A06;
        if (r0 == null) goto L5;
        r0.A06();
    L5:
        C3654Tn r1 = this.A07;
        if (r1 == null) goto L9;
        r1.A04();
        return;
    }

    public static boolean A08(AbstractC3883b5 r5) {
        if (r5.A0u() > 0) goto L5;
    L8:
        return false;
    L5:
        if (r5.A0s() < 0) goto L8;
        return true;
    }

    public final void A09(String r5) {
        if (TextUtils.isEmpty(this.A08) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.A09) == true) goto L9;
        A06();
        this.A0C.put(A04(0, 12, 51), r5);
        this.A0B.A07(this.A08, this.A09, this.A0C);
        return;
    }

    public final boolean A0A(AbstractC3883b5 r10, MB r11) {
        if (this.A06 == null) goto L5;
    L13:
        return false;
    L5:
        if (A08(r10) == false) goto L13;
        if (r10.A11().A01() != null) goto L9;
    L10:
        return false;
    L9:
        if (r10.A11().A00() == null) goto L10;
        this.A07 = new C3654Tn(r10.A0s(), r10.A0u(), r10.A0t(), r10.A11().A01(), r10.A11().A00(), r11, this);
        L9 r0 = new L9(r10.A0u(), this.A07);
        this.A06 = r0;
        r0.A07();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r5) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        A09(A04(24, 9, 89));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A06();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas r6) {
        if (this.A02 == null) goto L5;
        this.A04 = new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight());
        int r1 = this.A02.getWidth();
        this.A01 = r1;
        this.A00 = 12;
        int shift = (r1 + 12) / 2;
        r6.save();
        r6.translate(shift, 0.0f);
    L5:
        super.onDraw(r6);
        if (this.A02 == null) goto L9;
        float r2 = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
        float textWidth = this.A01;
        float r3 = r2 - textWidth;
        float textWidth2 = this.A00;
        int r4 = (int) (r3 - textWidth2);
        int top = (getHeight() / 2) - (this.A01 / 2);
        int left = this.A01;
        Rect destRect = new Rect(r4, top, r4 + left, left + top);
        r6.drawBitmap(this.A02, this.A04, destRect, this.A03);
        r6.restore();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 == 0) goto L6;
        A06();
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean r1) {
        super.onWindowFocusChanged(r1);
        if (r1 == true) goto L6;
        A06();
        return;
    }

    public void setCreativeAsCtaLoggingHelper(OG r2) {
        this.A0B.A06(r2);
    }

    public void setCta(C1Q r2, String r3, Map<String, String> extraData) {
        setCta(r2, r3, extraData, null);
    }

    public void setCta(C1Q r3, String r4, Map<String, String> extraData, InterfaceC3501Nq r6) {
        this.A08 = r4;
        this.A09 = r3.A05();
        this.A0C.putAll(extraData);
        this.A0B.A05(r6);
        String r1 = r3.A04();
        if (TextUtils.isEmpty(r1) == true) goto L6;
        String buttonText = this.A09;
        if (TextUtils.isEmpty(buttonText) == true) goto L6;
        setText(r1);
        A05();
        return;
    L6:
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean r2) {
        this.A0B.A08(r2);
    }
}
