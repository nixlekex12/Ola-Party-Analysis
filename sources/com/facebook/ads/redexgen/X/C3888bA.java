package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.ads.MediaView;
import com.google.android.gms.location.LocationRequest;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3888bA extends AbstractC29460r {
    public static byte[] A0E;
    public static String[] A0F;
    public View A00;
    public View A01;
    public AnonymousClass12 A02;
    public AnonymousClass13 A03;
    public JS A04;
    public String A05;
    public List<View> A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C3898bK A0D;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 15);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A0E = new byte[]{-57, -16, -20, -21, -99, -30, -11, -32, -30, -19, -15, -26, -20, -21, -30, -11, -12, -12, -17, -18, -27, -18, -29, -11, -11, -53, -44, -47, -53, -45, -55, -54, -44, -51, -42, -23, -27, -29, -46, -48, -39, -38, -33, -27, -28, -53, -58, -80, -76, -88, -82, -84, -35, -38, -28, -27, -21, -29, -30, -25, -33, -12, -25, -29, -11, -97, -110, -98, -103, -86, -99, -87, -77, -44, -57, -40, -57, -40, -23, -35, -14, -28, -15, -36, -42, -31, -26, -31, -18, -19, -20, -11, -86, -87, -78, -99, -84, -10, -4, -15, -18, -15, -24, -26, -24, -19, -96, -94, -107, -109, -111, -109, -104, -107, -113, -99, -107, -108, -103, -111, -120, 126, -113, 122, -38, -43, -56, -41, -38, -49, -42, -37, -2, -17, 2, -2, -114, -109, -118, 127, -44, -62, -43, -47, -36, -43, -46, -43, -42, -34, -43, -103, -116, -120, -102, -114, -127, 125, -113, 127, -118, -121, -115, -120, -77, -96, 114, 93, -100, 100, 88, -81, 114, 93, -100, -75, -2, -5, -67, -88, -25, -81, -93, -4, -67, -88, -25, 0};
    }

    static {
        A0F = new String[]{"AssHqLhhTyxVt8qn53NKh99glOkg76Zu", "x1ztYNG5B8Yh1fFD9IH28HNLftAJV3DA", "znnjTlsCkULP275jnLAB9UeCHu0mwbQ7", "ZnygQwUKP9vcdRc0ZykdXWpZHZyK4mhg", "TpC7jOiqrQiocH3FafzZC3NFqv5kOY4I", "3gx5dg94KuTf2YQxiOsayTUTecU9lJlq", "0JsvRjae8Zudzo37ubyWjxcMew8uJTBn", "UifaSDkpcUGfPYHJ0LY2wgaMbKOuGMMh"};
        A05();
    }

    public C3888bA(C3780Yn r2, AbstractC29470s r3, RE r4, C3898bK r5) {
        super(r2, r3, r4);
        this.A02 = AnonymousClass12.A03;
        this.A03 = null;
        this.A0D = r5;
    }

    private String A02(View r4) {
        JSONObject json = A04(r4);     // Catch: JSONException -> L4
        return json.toString();
    L5:
        return A01(0, 14, 110);
    }

    private String A03(View r6) {
        int r3 = r6.getWidth();
        String r4 = A01(0, 0, 124);
        if (r3 > 0) goto L5;
    L6:
        return r4;
    L5:
        if (r6.getHeight() <= 0) goto L6;
        Bitmap r5 = Bitmap.createBitmap(r6.getWidth(), r6.getHeight(), Bitmap.Config.ARGB_8888);     // Catch: Exception -> L9
        r5.setDensity(r6.getResources().getDisplayMetrics().densityDpi);     // Catch: Exception -> L9
        r6.draw(new Canvas(r5));     // Catch: Exception -> L9
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: Exception -> L9
        r5.compress(Bitmap.CompressFormat.JPEG, this.A0D.A0A(), r2);     // Catch: Exception -> L9
        return Base64.encodeToString(r2.toByteArray(), 0);
    L9:
        return r4;
    }

    private JSONObject A04(View r10) throws JSONException {
        JSONObject r3 = new JSONObject();
        r3.putOpt(A01(45, 2, 83), Integer.valueOf(r10.getId()));
        r3.putOpt(A01(20, 5, 115), r10.getClass());
        boolean r8 = false;
        r3.putOpt(A01(100, 6, 112), String.format(Locale.US, A01(176, 12, 116), new Object[]{Integer.valueOf(r10.getTop()), Integer.valueOf(r10.getLeft())}));
        r3.putOpt(A01(120, 4, 6), String.format(Locale.US, A01(164, 12, 41), new Object[]{Integer.valueOf(r10.getHeight()), Integer.valueOf(r10.getWidth())}));
        List<View> r0 = this.A06;
        if (r0 != null) goto L5;
    L7:
        r3.putOpt(A01(25, 9, 89), Boolean.valueOf(r8));
        String r4 = A01(144, 7, 88);
        if ((r10 instanceof Button) == false) goto L16;
        r4 = A01(14, 6, 113);
    L10:
        r3.putOpt(A01(136, 4, 11), r4);
        if ((r10 instanceof ViewGroup) == false) goto L37;
        ViewGroup r11 = (ViewGroup) r10;
        JSONArray list = new JSONArray();
        int r1 = 0;
    L14:
        if (r1 >= r11.getChildCount()) goto L36;
        JSONObject data = A04(r11.getChildAt(r1));
        list.put(data);
        r1 = r1 + 1;
        goto L14
    L36:
        r3.putOpt(A01(52, 4, 98), list);
    L37:
        return r3;
    L16:
        boolean r5 = r10 instanceof TextView;
        String[] r2 = A0F;
        String r6 = r2[7];
        String type = r2[1];
        if (r6.charAt(8) == type.charAt(8)) goto L39;
        A0F[4] = "a1U0qc751PlbEJJxfXyB6O6M8jnkJmpE";
        if (r5 == true) goto L21;
        boolean r7 = r10 instanceof ImageView;
        String[] r9 = A0F;
        String r12 = r9[3];
        String type2 = r9[2];
        if (r12.charAt(11) == type2.charAt(11)) goto L28;
        String[] r13 = A0F;
        r13[7] = "4Gk3naybi5dFEHdfNJUEACWbr8WBlccD";
        r13[1] = "aD4fSpDvJi0UhN8txhrN3IJ83C3CHKuE";
        if (r7 == false) goto L31;
    L27:
        r4 = A01(47, 5, 56);
    L31:
        if ((r10 instanceof MediaView) == false) goto L34;
        r4 = A01(56, 9, 111);
        goto L10
    L34:
        if ((r10 instanceof ViewGroup) == false) goto L10;
        r4 = A01(155, 9, 9);
        goto L10
    L28:
        if (r7 == false) goto L31;
    L21:
        if (A0F[0].charAt(27) == 'G') goto L39;
        A0F[4] = "nZrAcFVvb29oE4Mlbld53maAIoqkDe3s";
        r4 = A01(132, 4, 123);
    L39:
        throw new RuntimeException();
    L5:
        if (r0.contains(r10) == false) goto L7;
        r8 = true;
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29460r
    public final void A06(Map<String, String> r5) {
        if (this.A0D != null) goto L5;
        return;
    L5:
        JS r0 = this.A04;
        if (r0 == null) goto L9;
        r5.put(A01(97, 3, 121), String.valueOf(r0.A04()));
    L9:
        if (this.A07 == false) goto L12;
        r5.put(A01(83, 3, 95), Boolean.TRUE.toString());
    L12:
        if (this.A0B == false) goto L15;
        r5.put(A01(89, 3, 112), Boolean.TRUE.toString());
    L15:
        if (this.A08 == false) goto L18;
        r5.put(A01(92, 5, 45), Boolean.TRUE.toString());
    L18:
        if (this.A00 == null) goto L23;
        if (this.A0D.A0T() == false) goto L23;
        r5.put(A01(151, 4, 20), A02(this.A00));
    L23:
        if (this.A00 == null) goto L28;
        if (this.A0D.A0U() == false) goto L28;
        r5.put(A01(124, 8, 88), A03(this.A00));
    L28:
        if (this.A0A == false) goto L30;
        r5.put(A01(86, 3, LocationRequest.PRIORITY_NO_POWER), Boolean.TRUE.toString());
    L30:
        AnonymousClass12 r3 = this.A02;
        if (r3 == null) goto L34;
        r5.put(A01(106, 14, 33), r3.toString());
    L34:
        if (this.A09 == false) goto L36;
        r5.put(A01(140, 4, 80), Boolean.TRUE.toString());
    L36:
        View r4 = this.A01;
        if (A0F[0].charAt(27) == 'G') goto L53;
        A0F[0] = "P6MGDEoKncCrYirOOQ1jmq4l0Ss52l96";
        if (r4 == null) goto L41;
        r5.put(A01(69, 4, 45), String.valueOf((int) (r4.getWidth() / LD.A02)));
        r5.put(A01(65, 4, 34), String.valueOf((int) (this.A01.getHeight() / LD.A02)));
    L41:
        AnonymousClass13 r1 = this.A03;
        if (r1 == null) goto L44;
        r5.put(A01(73, 5, 87), r1.toString());
    L44:
        String r6 = this.A05;
        if (r6 == null) goto L48;
        r5.put(A01(34, 11, 98), r6);
    L48:
        if (this.A0C == false) goto L50;
        r5.put(A01(78, 5, 108), Boolean.TRUE.toString());
    L50:
        this.A0D.A0O(r5);
        return;
    L53:
        throw new RuntimeException();
    }

    public final void A07(View r1) {
        this.A01 = r1;
    }

    public final void A08(View r1) {
        this.A00 = r1;
    }

    public final void A09(AnonymousClass12 r1) {
        this.A02 = r1;
    }

    public final void A0A(AnonymousClass13 r1) {
        this.A03 = r1;
    }

    public final void A0B(JS r1) {
        this.A04 = r1;
    }

    public final void A0C(String r1) {
        this.A05 = r1;
    }

    public final void A0D(List<View> clickableViews) {
        this.A06 = clickableViews;
    }

    public final void A0E(boolean r1) {
        this.A07 = r1;
    }

    public final void A0F(boolean r1) {
        this.A08 = r1;
    }

    public final void A0G(boolean r1) {
        this.A09 = r1;
    }

    public final void A0H(boolean r1) {
        this.A0A = r1;
    }

    public final void A0I(boolean r1) {
        this.A0B = r1;
    }

    public final void A0J(boolean r1) {
        this.A0C = r1;
    }
}
