package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y4 implements InterfaceC3365Id, InterfaceC3183Aj, InterfaceC3303Fr, DZ, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01;
    public final /* synthetic */ EH A00;

    static {
        A01 = new String[]{"nMHZhEZSp5EcTMzj890UQSIKsf7nOssk", "WLzxKTE2vNTMCpqDs", "SfczCGFglH", "X5aT15p3N3rGxVL5g", "GbnJfxrb9aQYK7s9S1Y8QTSWgx7P8ZxV", "tLWa3XxeFvyx8wOT4", "wILb6N7ReXeeP8cmU", "dyBLf42uqj"};
    }

    public Y4(EH r1) {
        this.A00 = r1;
    }

    public /* synthetic */ Y4(EH r1, AE r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAo(String r9, long r10, long r12) {
        Iterator r1 = EH.A0D(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3183Aj) r1.next()).AAo(r9, r10, r12);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAp(BC r6) {
        Iterator r4 = EH.A0D(this.A00).iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        InterfaceC3183Aj r3 = (InterfaceC3183Aj) r4.next();
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L8;
        A01[4] = "5uZ3F86UAJ67QZD2oUJwcWpEFJTFqeup";
        r3.AAp(r6);
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        EH.A04(this.A00, null);
        EH.A06(this.A00, null);
        EH.A00(this.A00, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAq(BC r3) {
        EH.A06(this.A00, r3);
        Iterator r1 = EH.A0D(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3183Aj) r1.next()).AAq(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAr(Format r3) {
        EH.A04(this.A00, r3);
        Iterator r1 = EH.A0D(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3183Aj) r1.next()).AAr(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAs(int r3) {
        EH.A00(this.A00, r3);
        Iterator r1 = EH.A0D(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3183Aj) r1.next()).AAs(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3183Aj
    public final void AAt(int r9, long r10, long r12) {
        Iterator r1 = EH.A0D(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3183Aj) r1.next()).AAt(r9, r10, r12);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3303Fr
    public final void ABF(List<C3299Fn> r3) {
        EH.A08(this.A00, r3);
        Iterator r1 = EH.A09(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3303Fr) r1.next()).ABF(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ABN(int r3, long r4) {
        Iterator r1 = EH.A0B(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3365Id) r1.next()).ABN(r3, r4);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.DZ
    public final void ACK(Metadata r3) {
        Iterator r1 = EH.A0A(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((DZ) r1.next()).ACK(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ACt(Surface r3) {
        if (EH.A01(this.A00) != r3) goto L8;
        Iterator r1 = EH.A0C(this.A00).iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next();
    L8:
        Iterator r2 = EH.A0B(this.A00).iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        ((InterfaceC3365Id) r2.next()).ACt(r3);
        goto L10
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADU(String r9, long r10, long r12) {
        Iterator r1 = EH.A0B(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3365Id) r1.next()).ADU(r9, r10, r12);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADV(BC r5) {
        Iterator r1 = EH.A0B(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3365Id) r1.next()).ADV(r5);
        goto L4
    L6:
        EH.A03(this.A00, null);
        String[] r2 = A01;
        String r3 = r2[1];
        String r0 = r2[6];
        if (r3.length() != r0.length()) goto L9;
        A01[0] = "zG8NefRqMKYqbgzRufdCrC4W5rqrDhRZ";
        EH.A05(this.A00, null);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADW(BC r6) {
        EH.A05(this.A00, r6);
        Iterator r4 = EH.A0B(this.A00).iterator();
    L3:
        boolean r3 = r4.hasNext();
        if (A01[0].charAt(5) == '7') goto L10;
        A01[4] = "B3QwduSxUwudXX0SLqqw26pCzLpqq2sU";
        if (r3 == false) goto L8;
        ((InterfaceC3365Id) r4.next()).ADW(r6);
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADa(Format r3) {
        EH.A03(this.A00, r3);
        Iterator r1 = EH.A0B(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((InterfaceC3365Id) r1.next()).ADa(r3);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3365Id
    public final void ADf(int r6, int r7, int r8, float r9) {
        Iterator r1 = EH.A0C(this.A00).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((IU) r1.next()).ADf(r6, r7, r8, r9);
        goto L4
    L6:
        Iterator r4 = EH.A0B(this.A00).iterator();
    L7:
        boolean r3 = r4.hasNext();
        String[] r2 = A01;
        String r5 = r2[3];
        String r0 = r2[5];
        if (r5.length() != r0.length()) goto L10;
        A01[4] = "2vUTxC8fdDWhhRkArIujhTo4qLvFXYNt";
        if (r3 == false) goto L14;
        ((InterfaceC3365Id) r4.next()).ADf(r6, r7, r8, r9);
        goto L7
    L14:
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r4, int r5, int r6) {
        EH.A0H(this.A00, new Surface(r4), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r4) {
        EH.A0H(this.A00, null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder r4) {
        EH.A0H(this.A00, r4.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder r4) {
        EH.A0H(this.A00, null, false);
    }
}
