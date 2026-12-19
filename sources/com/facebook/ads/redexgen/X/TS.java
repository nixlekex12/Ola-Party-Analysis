package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class TS extends OL {
    public static byte[] A00;
    public static String[] A01;

    public static String A0C(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 94);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A00 = new byte[]{43, 46, 46, 47, 62, 43, 51, 54, 61};
    }

    public abstract void A14();

    public abstract void A15();

    public abstract void A16();

    public abstract boolean A17();

    public abstract boolean A18();

    static {
        A01 = new String[]{"tJRtfPKHoy7gQ0Hrrag4OkVDHQvHpM6e", "ntrk62ddU7J9c8B2GtO4dhepCrAVPpDV", "iQ54QNqjdD5kyZO2OLG", "4R7BJQoUCBFINf313UyvxR7fWPUp11Dk", "Ad2P", "mQFjJcGEaXO3GAoxmnr0yBCCZwtlhd6p", "65xONPI2i6gPpcf6kW2ve41HMoO1k057", "z69fhWo2iasYfVs3h6jnYZwontL4UpVs"};
        A0D();
    }

    public TS(OP r3, boolean r4) {
        super(r3, r4);
        if (C3369Ih.A0y(r3.A05()) == true) goto L5;
        return;
    L5:
        if (r3.A08() == null) goto L7;
        r3.A08().setCTAClickListener(getCtaButton());
    L7:
        getTitleDescContainer().setCTAClickListener(getCtaButton());
    }

    public final void A13() {
        if (C3369Ih.A0y(this.A06.A05()) == true) goto L5;
        return;
    L5:
        if (this.A06.A08() == null) goto L9;
        this.A06.A08().setCTAClickListener(getCtaButton());
        return;
    }

    public void setAdDetailsClickListener(AbstractC3499No r6) {
        if (C3369Ih.A0y(this.A06.A05()) == false) goto L11;
        if (r6 == null) goto L12;
        ViewOnClickListenerC3652Tl r4 = getCtaButton();
        if (A01[1].charAt(21) != 'h') goto L8;
        A01[3] = "am5A0dIgunRuJRLaM18rzwVTPisxqXDR";
        r6.setOnClickListener(OI.A03(r4, A0C(0, 9, 108)));
        return;
    L8:
        throw new RuntimeException();
    L12:
        return;
    }

    public void setupNativeCtaExtension(C3552Pp r1) {
    }
}
