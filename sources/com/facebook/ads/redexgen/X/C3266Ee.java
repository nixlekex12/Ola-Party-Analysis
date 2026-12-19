package com.facebook.ads.redexgen.X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3266Ee extends AbstractC3793Za {
    public static TimeInterpolator A0B;
    public static String[] A0C;
    public ArrayList<AnonymousClass56> A00;
    public ArrayList<ArrayList<AnonymousClass56>> A01;
    public ArrayList<AnonymousClass56> A02;
    public ArrayList<ArrayList<C4L>> A03;
    public ArrayList<AnonymousClass56> A04;
    public ArrayList<ArrayList<C4M>> A05;
    public ArrayList<AnonymousClass56> A06;
    public ArrayList<AnonymousClass56> A07;
    public ArrayList<C4L> A08;
    public ArrayList<C4M> A09;
    public ArrayList<AnonymousClass56> A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final void A0I() {
        int r2 = this.A09.size() - 1;
    L4:
        if (r2 < 0) goto L6;
        C4M r1 = this.A09.get(r2);
        View r0 = r1.A04.A0H;
        r0.setTranslationY(0.0f);
        r0.setTranslationX(0.0f);
        A0O(r1.A04);
        this.A09.remove(r2);
        r2 = r2 - 1;
        goto L4
    L6:
        int r3 = this.A0A.size() - 1;
    L7:
        if (r3 < 0) goto L9;
        A0P(this.A0A.get(r3));
        this.A0A.remove(r3);
        r3 = r3 - 1;
        goto L7
    L9:
        int r4 = this.A07.size() - 1;
    L11:
        if (r4 < 0) goto L13;
        AnonymousClass56 r5 = this.A07.get(r4);
        r5.A0H.setAlpha(1.0f);
        A0N(r5);
        this.A07.remove(r4);
        r4 = r4 - 1;
        goto L11
    L13:
        int r6 = this.A08.size() - 1;
    L14:
        if (r6 < 0) goto L16;
        A01(this.A08.get(r6));
        r6 = r6 - 1;
        goto L14
    L16:
        this.A08.clear();
        if (A0L() == true) goto L19;
        return;
    L19:
        int r7 = this.A05.size() - 1;
    L20:
        if (r7 < 0) goto L28;
        ArrayList<C4M> r8 = this.A05.get(r7);
        int r9 = r8.size() - 1;
    L22:
        if (r9 < 0) goto L27;
        C4M r10 = r8.get(r9);
        View r11 = r10.A04.A0H;
        r11.setTranslationY(0.0f);
        r11.setTranslationX(0.0f);
        A0O(r10.A04);
        r8.remove(r9);
        if (r8.isEmpty() == false) goto L26;
        this.A05.remove(r8);
    L26:
        r9 = r9 - 1;
        goto L22
    L27:
        r7 = r7 - 1;
        goto L20
    L28:
        int r12 = this.A01.size() - 1;
    L29:
        if (r12 < 0) goto L37;
        ArrayList<AnonymousClass56> r13 = this.A01.get(r12);
        int r14 = r13.size() - 1;
    L31:
        if (r14 < 0) goto L36;
        AnonymousClass56 r15 = r13.get(r14);
        r15.A0H.setAlpha(1.0f);
        A0N(r15);
        r13.remove(r14);
        if (r13.isEmpty() == false) goto L35;
        this.A01.remove(r13);
    L35:
        r14 = r14 - 1;
        goto L31
    L36:
        r12 = r12 - 1;
        goto L29
    L37:
        int r16 = this.A03.size() - 1;
    L38:
        if (r16 < 0) goto L46;
        ArrayList<C4L> r17 = this.A03.get(r16);
        int r18 = r17.size() - 1;
    L40:
        if (r18 < 0) goto L45;
        A01(r17.get(r18));
        if (r17.isEmpty() == false) goto L44;
        this.A03.remove(r17);
    L44:
        r18 = r18 - 1;
        goto L40
    L45:
        r16 = r16 - 1;
        goto L38
    L46:
        A05(this.A06);
        A05(this.A04);
        A05(this.A00);
        A05(this.A02);
        A0A();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final void A0J() {
        boolean r8 = !this.A0A.isEmpty();
        boolean r11 = !this.A09.isEmpty();
        boolean r10 = !this.A08.isEmpty();
        boolean r4 = !this.A07.isEmpty();
        if (r8 == true) goto L8;
        if (r11 == true) goto L8;
        if (r4 == true) goto L8;
        if (r10 == true) goto L8;
        return;
    L8:
        Iterator<AnonymousClass56> r1 = this.A0A.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        A03(r1.next());
        goto L10
    L12:
        this.A0A.clear();
        if (r11 == false) goto L17;
        final ArrayList<C4M> r2 = new ArrayList();
        r2.addAll(this.A09);
        this.A05.add(r2);
        this.A09.clear();
        Runnable r3 = new C4D(this, r2);
        if (r8 == false) goto L41;
        C3T.A0E(r2.get(0).A04.A0H, r3, A07());
        goto L17
    L41:
        r3.run();
    L17:
        if (r10 == false) goto L21;
        final ArrayList<C4L> r5 = new ArrayList();
        r5.addAll(this.A08);
        this.A03.add(r5);
        this.A08.clear();
        Runnable r6 = new C4E(this, r5);
        if (r8 == false) goto L40;
        C3T.A0E(r5.get(0).A05.A0H, r6, A07());
        goto L21
    L40:
        r6.run();
    L21:
        if (r4 == false) goto L45;
        final ArrayList<AnonymousClass56> r7 = new ArrayList();
        r7.addAll(this.A07);
        this.A01.add(r7);
        this.A07.clear();
        Runnable r9 = new C4F(this, r7);
        if (r8 == true) goto L26;
        if (r11 == true) goto L26;
        if (r10 == true) goto L26;
        r9.run();
        return;
    L26:
        long r12 = 0;
        if (A0C[0].charAt(3) == 'S') goto L43;
        String[] r13 = A0C;
        r13[4] = "oGS3g0YSOogxL8fDiPQ9wWzcLRV8E0qu";
        r13[3] = "UwBhVdK7HoWqzQqehBBKiWd5H5AJwN9O";
        if (r8 == false) goto L38;
        long r14 = A07();
    L31:
        if (r11 == false) goto L37;
        long r0 = A06();
    L33:
        if (r10 == false) goto L35;
        r12 = A05();
    L35:
        C3T.A0E(r7.get(0).A0H, r9, Math.max(r0, r12) + r14);
        return;
    L37:
        r0 = 0;
        goto L33
    L38:
        r14 = 0;
        goto L31
    L43:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC3793Za
    public final boolean A0T(AnonymousClass56 r9, int r10, int r11, int r12, int r13) {
        View r2 = r9.A0H;
        int r4 = r10 + ((int) r9.A0H.getTranslationX());
        int r5 = r11 + ((int) r9.A0H.getTranslationY());
        A04(r9);
        int r0 = r12 - r4;
        int r1 = r13 - r5;
        if (r0 != 0) goto L7;
        if (r1 != 0) goto L7;
        A0O(r9);
        return false;
    L7:
        if (r0 == 0) goto L9;
        r2.setTranslationX(-r0);
    L9:
        if (r1 == 0) goto L11;
        r2.setTranslationY(-r1);
    L11:
        this.A09.add(new C4M(r9, r4, r5, r12, r13));
        return true;
    }

    static {
        A0C = new String[]{"K3xavpXOVVnTPS8V8FmisIpuez1NdmFn", "QjoCrUVtXYT15qNhmppxWCsnlOvXMRWn", "HVYav4KnfeU3lAWSFDiSVAYelCZD7hW1", "SKhwmHHGUoQzTLK2kw5WKB1efbL3jYLm", "aZpNXGptJoOcjVlsPlgA0RFw1bcc4fI1", "y8DDj9eTKGlZyxtiH83YwnquX80t2qUq", "Eqht3urb", "PkOCx2w9GPXTa0iGANdHxOJetOGxrMw0"};
    }

    public C3266Ee() {
        this.A0A = new ArrayList();
        this.A07 = new ArrayList();
        this.A09 = new ArrayList();
        this.A08 = new ArrayList();
        this.A01 = new ArrayList();
        this.A05 = new ArrayList();
        this.A03 = new ArrayList();
        this.A00 = new ArrayList();
        this.A04 = new ArrayList();
        this.A06 = new ArrayList();
        this.A02 = new ArrayList();
    }

    private void A01(C4L r2) {
        if (r2.A05 == null) goto L6;
        A07(r2, r2.A05);
    L6:
        if (r2.A04 == null) goto L9;
        A07(r2, r2.A04);
        return;
    }

    private void A03(final AnonymousClass56 r5) {
        final View r3 = r5.A0H;
        final ViewPropertyAnimator r2 = r3.animate();
        this.A06.add(r5);
        ViewPropertyAnimator animation = r2.setDuration(A07());
        animation.alpha(0.0f).setListener(new C4G(this, r5, r2, r3)).start();
    }

    private void A04(AnonymousClass56 r3) {
        if (A0B != null) goto L5;
        A0B = new ValueAnimator().getInterpolator();
    L5:
        r3.A0H.animate().setInterpolator(A0B);
        A0K(r3);
    }

    private final void A05(List<AnonymousClass56> r3) {
        int r1 = r3.size() - 1;
    L3:
        if (r1 < 0) goto L5;
        r3.get(r1).A0H.animate().cancel();
        r1 = r1 - 1;
        goto L3
    }

    private void A06(List<C4L> r4, AnonymousClass56 r5) {
        int r2 = r4.size() - 1;
    L3:
        if (r2 < 0) goto L12;
        C4L changeInfo = r4.get(r2);
        if (A07(changeInfo, r5) == false) goto L11;
        if (changeInfo.A05 != null) goto L11;
        if (changeInfo.A04 != null) goto L11;
        r4.remove(changeInfo);
    L11:
        r2 = r2 - 1;
        goto L3
    }

    private boolean A07(C4L r4, AnonymousClass56 r5) {
        boolean r2 = false;
        if (r4.A04 != r5) goto L8;
        r4.A04 = null;
    L5:
        r5.A0H.setAlpha(1.0f);
        r5.A0H.setTranslationX(0.0f);
        r5.A0H.setTranslationY(0.0f);
        A0Q(r5, r2);
        return true;
    L8:
        if (r4.A05 != r5) goto L10;
        r4.A05 = null;
        r2 = true;
        goto L5
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final void A0K(AnonymousClass56 r10) {
        View r4 = r10.A0H;
        r4.animate().cancel();
        int i = this.A09.size() - 1;
    L4:
        if (i < 0) goto L9;
        if (this.A09.get(i).A04 != r10) goto L8;
        r4.setTranslationY(0.0f);
        r4.setTranslationX(0.0f);
        A0O(r10);
        this.A09.remove(i);
    L8:
        i = i - 1;
        goto L4
    L9:
        A06(this.A08, r10);
        if (this.A0A.remove(r10) == false) goto L13;
        r4.setAlpha(1.0f);
        A0P(r10);
    L13:
        if (this.A07.remove(r10) == false) goto L15;
        r4.setAlpha(1.0f);
        A0N(r10);
    L15:
        int i2 = this.A03.size() - 1;
    L16:
        if (i2 < 0) goto L21;
        ArrayList<C4L> r0 = this.A03.get(i2);
        A06(r0, r10);
        if (r0.isEmpty() == false) goto L20;
        this.A03.remove(i2);
    L20:
        i2 = i2 - 1;
        goto L16
    L21:
        int j = this.A05.size() - 1;
    L22:
        if (j < 0) goto L36;
        ArrayList<C4M> r8 = this.A05.get(j);
        int r7 = r8.size() - 1;
    L24:
        if (r7 < 0) goto L35;
        if (r8.get(r7).A04 == r10) goto L27;
        r7 = r7 - 1;
        goto L24
    L27:
        r4.setTranslationY(0.0f);
        r4.setTranslationX(0.0f);
        String[] r2 = A0C;
        String r1 = r2[4];
        String r3 = r2[3];
        int i3 = r1.charAt(9);
        if (i3 != r3.charAt(9)) goto L30;
        A0C[1] = "ZnQkkSK02m4qlFQsfXGc8k1uWyp7aRL1";
        A0O(r10);
        r8.remove(r7);
        if (r8.isEmpty() == false) goto L35;
        this.A05.remove(j);
        goto L35
    L30:
        throw new RuntimeException();
    L35:
        j = j - 1;
        goto L22
    L36:
        int r5 = this.A01.size();
        if (A0C[0].charAt(3) == 'S') goto L49;
        A0C[7] = "NHib0yCpDtVNZGbvtAXjIsv6RzrfBwwf";
        int r6 = r5 - 1;
    L39:
        if (r6 < 0) goto L46;
        ArrayList<AnonymousClass56> r9 = this.A01.get(r6);
        if (r9.remove(r10) == false) goto L45;
        r4.setAlpha(1.0f);
        A0N(r10);
        if (r9.isEmpty() == false) goto L45;
        this.A01.remove(r6);
    L45:
        r6 = r6 - 1;
        goto L39
    L46:
        this.A06.remove(r10);
        this.A00.remove(r10);
        this.A02.remove(r10);
        this.A04.remove(r10);
        A0V();
        return;
    L49:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0L() {
        if (this.A07.isEmpty() == true) goto L5;
    L36:
        return true;
    L5:
        if (this.A08.isEmpty() == false) goto L36;
        if (this.A09.isEmpty() == false) goto L36;
        if (this.A0A.isEmpty() == false) goto L36;
        boolean r3 = this.A04.isEmpty();
        String[] r2 = A0C;
        String r1 = r2[2];
        String r4 = r2[5];
        if (r1.charAt(18) == r4.charAt(18)) goto L33;
        String[] r5 = A0C;
        r5[4] = "HATKbuX1ioRbKjbJza4uRkbMkwnilInw";
        r5[3] = "55W5G9gSwoJRpeM2nuMk9rdzPBhIsXI5";
        if (r3 == false) goto L36;
        if (this.A06.isEmpty() == false) goto L36;
        boolean r6 = this.A00.isEmpty();
        String[] r7 = A0C;
        String r8 = r7[2];
        String r9 = r7[5];
        if (r8.charAt(18) == r9.charAt(18)) goto L30;
        A0C[7] = "PBqWGImhwZdo7IXQpaNFK9QlBHxMp4wk";
        if (r6 == false) goto L36;
    L21:
        if (this.A02.isEmpty() == false) goto L36;
        if (this.A05.isEmpty() == false) goto L36;
        if (this.A01.isEmpty() == false) goto L36;
        ArrayList<ArrayList<C4L>> r10 = this.A03;
        if (A0C[7].charAt(30) != 'w') goto L29;
        A0C[7] = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK";
        if (r10.isEmpty() == false) goto L36;
        return false;
    L29:
        throw new RuntimeException();
    L30:
        if (r6 == false) goto L36;
    L33:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0M(AnonymousClass56 r2, List<Object> payloads) {
        if (payloads.isEmpty() == true) goto L5;
    L6:
        return true;
    L5:
        if (super.A0M(r2, payloads) == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3793Za
    public final boolean A0R(AnonymousClass56 r3) {
        A04(r3);
        r3.A0H.setAlpha(0.0f);
        this.A07.add(r3);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3793Za
    public final boolean A0S(AnonymousClass56 r2) {
        A04(r2);
        this.A0A.add(r2);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3793Za
    public final boolean A0U(AnonymousClass56 r14, AnonymousClass56 r15, int r16, int r17, int r18, int r19) {
        if (r14 == r15) goto L5;
        float r6 = r14.A0H.getTranslationX();
        float r5 = r14.A0H.getTranslationY();
        float prevTranslationY = r14.A0H.getAlpha();
        A04(r14);
        float prevTranslationX = r18 - r16;
        int deltaY = (int) (prevTranslationX - r6);
        float prevTranslationX2 = r19 - r17;
        int deltaX = (int) (prevTranslationX2 - r5);
        r14.A0H.setTranslationX(r6);
        r14.A0H.setTranslationY(r5);
        r14.A0H.setAlpha(prevTranslationY);
        if (r15 == null) goto L9;
        A04(r15);
        float prevTranslationX3 = -deltaY;
        r15.A0H.setTranslationX(prevTranslationX3);
        float prevTranslationX4 = -deltaX;
        r15.A0H.setTranslationY(prevTranslationX4);
        r15.A0H.setAlpha(0.0f);
    L9:
        this.A08.add(new C4L(r14, r15, r16, r17, r18, r19));
        return true;
    L5:
        return A0T(r14, r16, r17, r18, r19);
    }

    public final void A0V() {
        if (A0L() == true) goto L6;
        A0A();
        return;
    }

    public final void A0W(final C4L r7) {
        AnonymousClass56 holder = r7.A05;
        final View r4 = null;
        if (holder != null) goto L14;
        final View r3 = null;
    L5:
        AnonymousClass56 holder2 = r7.A04;
        if (holder2 == null) goto L9;
        r4 = holder2.A0H;
    L9:
        if (r3 == null) goto L11;
        final ViewPropertyAnimator oldViewAnim = r3.animate().setDuration(A05());
        this.A02.add(r7.A05);
        oldViewAnim.translationX(r7.A02 - r7.A00);
        oldViewAnim.translationY(r7.A03 - r7.A01);
        oldViewAnim.alpha(0.0f).setListener(new C4J(this, r7, oldViewAnim, r3)).start();
    L11:
        if (r4 == null) goto L15;
        final ViewPropertyAnimator r5 = r4.animate();
        this.A02.add(r7.A04);
        r5.translationX(0.0f).translationY(0.0f).setDuration(A05()).alpha(1.0f).setListener(new C4K(this, r7, r5, r4)).start();
        return;
    L15:
        return;
    L14:
        r3 = holder.A0H;
        goto L5
    }

    public final void A0X(final AnonymousClass56 r6) {
        final View r4 = r6.A0H;
        final ViewPropertyAnimator r3 = r4.animate();
        this.A00.add(r6);
        ViewPropertyAnimator animation = r3.alpha(1.0f).setDuration(A04());
        animation.setListener(new C4H(this, r6, r4, r3)).start();
    }

    public final void A0Y(final AnonymousClass56 r9, int r10, int r11, int r12, int r13) {
        final View r5 = r9.A0H;
        final int r4 = r12 - r10;
        final int r6 = r13 - r11;
        if (r4 == 0) goto L5;
        r5.animate().translationX(0.0f);
    L5:
        if (r6 == 0) goto L7;
        r5.animate().translationY(0.0f);
    L7:
        final ViewPropertyAnimator r7 = r5.animate();
        this.A04.add(r9);
        r7.setDuration(A06()).setListener(new C4I(this, r9, r4, r5, r6, r7)).start();
    }
}
