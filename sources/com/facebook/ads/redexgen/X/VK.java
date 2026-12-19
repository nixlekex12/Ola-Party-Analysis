package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VK implements QI {
    public static String[] A01;
    public final /* synthetic */ VE A00;

    static {
        A01 = new String[]{"T9VzL8fHxpfySiwwlXedeY7mX", "guyVlBlOMcVDAIfN1wPFopCO0r0Zk0gq", "ttKJ4peW2WPtu1OROjgTykJGR", "A5J8ePX4fIk14ZpUSfaCkLGHXqqMAYt6", "kQp8myZeu", "7L0NbJj9RoUIRUZ", "UhNplE17b8XX", "zMftdbZDucx4tcPG97oOAYZ8vQU5TBbw"};
    }

    public VK(VE r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.QI
    public final void ADZ() {
        VE.A07(this.A00).set(true);
        if (VE.A03(this.A00) == null) goto L10;
        JK r4 = VE.A03(this.A00);
        boolean r3 = VE.A08(this.A00).get();
        if (A01[1].charAt(3) == 'h') goto L9;
        A01[3] = "0cRb1Hjpfivo5OpVdykyl3dtou8RqpBl";
        r4.ACX(r3);
        return;
    L9:
        throw new RuntimeException();
    }
}
