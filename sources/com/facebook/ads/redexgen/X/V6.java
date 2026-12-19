package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class V6 extends RD {
    public static String[] A04;
    public final /* synthetic */ View A00;
    public final /* synthetic */ C3898bK A01;
    public final /* synthetic */ V2 A02;
    public final /* synthetic */ boolean A03;

    static {
        A04 = new String[]{"oSoBkaWeyKsp", "KBeBF", "kSDces9j50gwfjS4QfNYnWgLw2iPkymV", "EJmszBWYtRUz1Vdq", "qn5qycmxyPd80aqzWiKeSrAoNfum3VnE", "21Cce2q6wYIDkABj", "e4Lw2G3U", "jRNkDTlKn5mABl6KQSYrYYCrXHx6B19g"};
    }

    public V6(V2 r1, View r2, boolean r3, C3898bK r4) {
        this.A02 = r1;
        this.A00 = r2;
        this.A03 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A00() {
        V2.A0Q(this.A02).A06();
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A02() {
        V2.A0Q(this.A02).A0A();
    }

    @Override // com.facebook.ads.redexgen.X.RD
    public final void A03() {
        V2.A0Q(this.A02).A0B();
        if (C3369Ih.A1o(this.A02.A11()) == false) goto L13;
        View r1 = this.A00;
        if ((r1 instanceof AdNativeComponentView) == false) goto L13;
        View r2 = ((AdNativeComponentView) r1).getAdContentsView();
        if ((r2 instanceof QJ) == false) goto L13;
        if (((QJ) r2).A02() == true) goto L13;
        V2.A0V(this.A02).A0T();
        V2.A0Q(this.A02).A08();
        return;
    L13:
        if (this.A03 == false) goto L21;
        ImageView r3 = (ImageView) this.A00;
        if (A04[6].length() != 8) goto L17;
        A04[4] = "kV1RqodiW8kqR1rQOQ4NCiAB35VpASKe";
        Drawable r0 = V2.A06(this.A02);
        if (r0 == null) goto L41;
        V2.A0e(r0, r3);
        goto L21
    L41:
        V2.A0V(this.A02).A0T();
        V2.A0Q(this.A02).A07();
        return;
    L17:
        throw new RuntimeException();
    L21:
        V2.A0Q(this.A02).A0C(V2.A0I(this.A02), this.A01.A0G());
        if (V2.A0V(this.A02) == null) goto L25;
        V2.A0V(this.A02).A0V();
    L25:
        if (V2.A0Y(this.A02) == null) goto L30;
        if (V2.A0Y(this.A02).get() == null) goto L30;
        ((RD) V2.A0Y(this.A02).get()).A03();
    L30:
        if (V2.A0S(this.A02).A07() == true) goto L39;
        V2.A0k(this.A02);
        if (V2.A0E(this.A02) != null) goto L34;
        return;
    L34:
        if (V2.A08(this.A02) != null) goto L36;
        return;
    L36:
        if (V2.A09(this.A02) == null) goto L44;
        V2.A0E(this.A02).A08(V2.A08(this.A02));
        V2.A0E(this.A02).A07(V2.A09(this.A02));
        V2.A0E(this.A02).A0B(V2.A0P(this.A02));
        V2.A0E(this.A02).A0E(V2.A0r(this.A02));
        V2.A0E(this.A02).A0I(V2.A0s(this.A02));
        V2.A0E(this.A02).A0H(V2.A0t(this.A02));
        V2.A0E(this.A02).A0F(V2.A0u(this.A02));
        V2.A0E(this.A02).A09(V2.A0D(this.A02));
        V2.A0E(this.A02).A0G(V2.A0v(this.A02));
        V2.A0E(this.A02).A0A(AbstractC3474Mp.A00(V2.A0B(this.A02)));
        V2.A0E(this.A02).A0C(V2.A0X(this.A02));
        V2.A0E(this.A02).A0J(this.A03);
        V2.A0E(this.A02).A02();
        return;
    L44:
        return;
    L39:
        V2.A0Q(this.A02).A04();
    }
}
