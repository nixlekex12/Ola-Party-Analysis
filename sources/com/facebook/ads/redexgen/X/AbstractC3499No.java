package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3499No extends LinearLayout {
    public static byte[] A06;
    public static String[] A07;
    public static final LinearLayout.LayoutParams A08 = null;
    public final int A00;
    public final View.OnClickListener A01;
    public final RelativeLayout A02;
    public final C3780Yn A03;
    public final ViewOnClickListenerC3652Tl A04;
    public final O3 A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 49);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {9, 12, 12, 13, 28, 9, 17, 20, 27};
        if (A07[1].length() != 25) goto L5;
        A07[2] = "W8PIFEgMaUlhByfzvyeLgAFdtcDk8ZOz";
        A06 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public abstract void A0A(int r1);

    public abstract View getExpandableLayout();

    public abstract void setTitleMaxLines(int r1);

    static {
        A07 = new String[]{"cmzsI0MqV", "rmZj6bXGr2Mc3k6GGfUNTI8ab", "Oqa2BQOYUIgPEQnUKqUaSgjmS1hAy2aw", "VbR8t651F3u5xAC0yd", "KwIIB1PdAD0xOvkamO3Meu", "6KEr", "QBka00Gf2XeExLF7IYa6e3", ""};
        A01();
        A08 = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC3499No(C3780Yn r15, int r16, C1P r17, boolean r18, String r19, J2 r20, MC r21, RE r22, C3439Lg r23, C1U r24) {
        super(r15);
        AbstractC3447Lo.A0K(this);
        this.A03 = r15;
        this.A00 = r16;
        O3 r1 = new O3(r15);
        this.A05 = r1;
        AbstractC3447Lo.A0M(r1, 0);
        AbstractC3447Lo.A0K(r1);
        ViewOnClickListenerC3652Tl r4 = new ViewOnClickListenerC3652Tl(r15, r19, r17, r18, r20, r21, r22, r23, r24);
        this.A04 = r4;
        AbstractC3447Lo.A0G(1001, r4);
        this.A01 = OI.A03(r4, A00(0, 9, 119));
        RelativeLayout r2 = new RelativeLayout(r15);
        this.A02 = r2;
        r2.setLayoutParams(A08);
        AbstractC3447Lo.A0K(r2);
    }

    public void A09() {
        this.A05.setOnClickListener(this.A01);
    }

    public final ViewOnClickListenerC3652Tl getCTAButton() {
        return this.A04;
    }

    public final ImageView getIconView() {
        return this.A05;
    }

    public void setInfo(C1N r4, C1Q r5, String r6, String r7, InterfaceC3501Nq r8) {
        this.A04.setCta(r5, r6, new HashMap(), r8);
        AsyncTaskC3657Tq r1 = new AsyncTaskC3657Tq(this.A05, this.A03);
        int r0 = this.A00;
        r1.A05(r0, r0).A07(r7);
    }
}
