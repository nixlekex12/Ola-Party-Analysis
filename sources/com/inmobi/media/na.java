package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.PlayerState;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class na implements k0 {

    @NotNull
    public final String a;

    @NotNull
    public final ImpressionType b;

    @Nullable
    public AdSessionContext c;
    public final boolean d;
    public byte e;

    @Nullable
    public AdSession f;

    @Nullable
    public j g;

    public na(@NotNull String r2, @NotNull ImpressionType r3, @Nullable AdSessionContext r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "mAdSessionType");
        Intrinsics.checkNotNullParameter(r3, "impressionType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Override // com.inmobi.media.k0
    public void a() {
        AdSession r0 = this.f;
        if (r0 != null) goto L5;
        String r1 = null;
    L6:
        Intrinsics.o("Unregistered WebView to Omid AdSession. ", r1);
        if (a(this.e, (byte) 2) == false) goto L14;
        AdSession r2 = this.f;
        if (r2 == null) goto L12;
        r2.finish();
    L12:
        this.f = null;
        this.e = 3;
        return;
    L14:
        return;
    L5:
        r1 = r0.getAdSessionId();
        goto L6
    }

    @Override // com.inmobi.media.k0
    public void a(int r3) {
        if (a(this.e, (byte) 2) == false) goto L23;
        byte r4 = (byte) r3;
        if (r4 != 0) goto L14;
        j r5 = this.g;
        if (r5 == null) goto L26;
        AdEvents r6 = r5.a;
        if (r6 == null) goto L27;
        r6.impressionOccurred();
        return;
    L27:
        return;
    L26:
        return;
    L14:
        if (r4 != 19) goto L25;
        j r7 = this.g;
        if (r7 == null) goto L28;
        AdEvents r8 = r7.a;
        if (r8 == null) goto L29;
        r8.loaded();
        return;
    L29:
        return;
    L28:
        return;
    L25:
        return;
    }

    @Override // com.inmobi.media.k0
    public void a(int r5, int r6, float r7, @NotNull VastProperties r8) {
        Intrinsics.checkNotNullParameter(r8, "vastProperties");
        if (a(this.e, (byte) 2) == false) goto L80;
        byte r9 = (byte) r5;
        if (r9 != 17) goto L12;
        ErrorType r0 = ErrorType.VIDEO;
        Intrinsics.checkNotNullParameter(r0, "errorType");
        Intrinsics.checkNotNullParameter("Unknown Player error", "errorMsg");
        if (a(this.e, (byte) 2) == false) goto L20;
        AdSession r3 = this.f;
        if (r3 == null) goto L20;
        r3.error(r0, "Unknown Player error");
    L20:
        j r1 = this.g;
        if (r1 == null) goto L95;
        Intrinsics.checkNotNullParameter(r8, "vastProps");
        MediaEvents r2 = r1.b;
        if (r2 != null) goto L27;
        return;
    L27:
        if (r9 != 7) goto L30;
        r2.pause();
        return;
    L30:
        if (r9 != 5) goto L36;
        AdEvents r10 = r1.a;
        if (r10 == null) goto L97;
        r10.loaded(r8);
        return;
    L97:
        return;
    L36:
        if (r9 != 6) goto L39;
        r2.start(r6, r7);
        return;
    L39:
        if (r9 != 8) goto L42;
    L43:
        boolean r11 = true;
    L45:
        if (r11 == false) goto L48;
        r2.resume();
        return;
    L48:
        if (r9 != 15) goto L51;
        r2.skipped();
        return;
    L51:
        if (r9 != 9) goto L54;
        r2.firstQuartile();
        return;
    L54:
        if (r9 != 10) goto L57;
        r2.midpoint();
        return;
    L57:
        if (r9 != 11) goto L60;
        r2.thirdQuartile();
        return;
    L60:
        if (r9 != 12) goto L63;
        r2.complete();
        return;
    L63:
        if (r9 != 13) goto L66;
        r2.volumeChange(0.0f);
        return;
    L66:
        if (r9 != 14) goto L68;
        r2.volumeChange(r7);
        return;
    L68:
        if (r9 != 1) goto L71;
        PlayerState r12 = PlayerState.FULLSCREEN;
    L70:
        r2.playerStateChange(r12);
        return;
    L71:
        if (r9 != 2) goto L74;
        r12 = PlayerState.NORMAL;
        goto L70
    L74:
        if (r9 != 4) goto L78;
        InteractionType r13 = InteractionType.CLICK;
    L76:
        r2.adUserInteraction(r13);
        return;
    L78:
        if (r9 != 18) goto L94;
        r13 = InteractionType.INVITATION_ACCEPTED;
        goto L76
    L94:
        return;
    L42:
        if (r9 == 16) goto L43;
        r11 = false;
        goto L45
    L95:
        return;
    L12:
        if (r9 != 0) goto L20;
        j r4 = this.g;
        if (r4 == null) goto L20;
        AdEvents r14 = r4.a;
        if (r14 == null) goto L20;
        r14.impressionOccurred();
        goto L20
    }

    @Override // com.inmobi.media.k0
    public void a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "childView");
        if (a(this.e) == false) goto L9;
        AdSession r0 = this.f;
        if (r0 == null) goto L10;
        r0.removeFriendlyObstruction(r2);
        return;
    L10:
        return;
    }

    @Override // com.inmobi.media.k0
    public void a(@NotNull View r3, @NotNull FriendlyObstructionPurpose r4) {
        Intrinsics.checkNotNullParameter(r3, "childView");
        Intrinsics.checkNotNullParameter(r4, "obstructionCode");
        if (a(this.e) == false) goto L9;
        AdSession r0 = this.f;
        if (r0 == null) goto L10;
        r0.addFriendlyObstruction(r3, r4, null);
        return;
    L10:
        return;
    }

    @Override // com.inmobi.media.k0
    public void a(@NotNull View r8, @Nullable Map<View, ? extends FriendlyObstructionPurpose> r9, @Nullable View r10) {
        Intrinsics.checkNotNullParameter(r8, "trackingView");
        if (this.f != null) goto L33;
        boolean r0 = this.d;
        Owner r2 = Owner.JAVASCRIPT;
        Owner r3 = null;
        CreativeType r4 = CreativeType.DEFINED_BY_JAVASCRIPT;
        String r5 = this.a;
        switch(r5.hashCode()) {
            case -2139264536: goto L26;
            case -1329992236: goto L22;
            case -1191784049: goto L16;
            case 363190080: goto L12;
            case 538665083: goto L9;
            default: goto L29;
        };
    L29:
        AdSession r1 = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(r4, this.b, r2, r3, r0), this.c);
        Intrinsics.checkNotNullExpressionValue(r1, "createAdSession(adSessio…ation, mAdSessionContext)");
        this.f = r1;
        if (r1 == null) goto L33;
        this.g = new j(r1, this.a);
        this.e = 1;
        goto L33
    L9:
        if (r5.equals("html_video_ad") == false) goto L29;
    L19:
        r4 = CreativeType.VIDEO;
    L20:
        r3 = r2;
        goto L29
    L12:
        if (r5.equals("html_audio_ad") == false) goto L29;
        r4 = CreativeType.AUDIO;
        goto L20
    L16:
        if (r5.equals("native_video_ad") == false) goto L29;
        r2 = Owner.NATIVE;
        goto L19
    L22:
        if (r5.equals("html_display_ad") == false) goto L29;
        r3 = Owner.NONE;
        r4 = CreativeType.HTML_DISPLAY;
        goto L29
    L26:
        if (r5.equals("native_display_ad") == false) goto L29;
        r2 = Owner.NATIVE;
        r3 = Owner.NONE;
        r4 = CreativeType.NATIVE_DISPLAY;
    L33:
        Intrinsics.checkNotNullParameter(r8, "view");
        if (a(this.e, (byte) 1) == false) goto L39;
        AdSession r6 = this.f;
        if (r6 == null) goto L39;
        r6.registerAdView(r8);
    L39:
        if (r9 == null) goto L45;
        Iterator<Map.Entry<View, ? extends FriendlyObstructionPurpose>> r7 = r9.entrySet().iterator();
    L43:
        if (r7.hasNext() == false) goto L45;
        Map.Entry<View, ? extends FriendlyObstructionPurpose> r11 = r7.next();
        a(r11.getKey(), r11.getValue());
    L45:
        if (r10 == null) goto L51;
        if ((r10 instanceof ViewGroup) == false) goto L51;
        a(r8, r9, (ViewGroup) r10);
    L51:
        if (a(this.e, (byte) 1) == false) goto L57;
        AdSession r12 = this.f;
        if (r12 == null) goto L56;
        r12.start();
    L56:
        this.e = 2;
    L57:
        AdSession r13 = this.f;
        Intrinsics.e(r13);
        Intrinsics.o("Registered ad view with OMID HTML ad session ", r13.getAdSessionId());
    }

    public final void a(View r5, Map<View, ? extends FriendlyObstructionPurpose> r6, ViewGroup r7) {
        int r0 = r7.getChildCount();
        if (r0 <= 0) goto L19;
        int r1 = 0;
    L5:
        int r2 = r1 + 1;
        View r3 = r7.getChildAt(r1);
        if (Intrinsics.c(r3, r5) == true) goto L16;
        if (r6 != null) goto L9;
    L10:
        Intrinsics.checkNotNullExpressionValue(r3, "childView");
        a(r3, FriendlyObstructionPurpose.OTHER);
    L12:
        if ((r3 instanceof ViewGroup) == false) goto L16;
        ViewGroup r4 = (ViewGroup) r3;
        if (r4.getChildCount() <= 0) goto L16;
        a(r5, r6, r4);
        goto L16
    L9:
        if (r6.containsKey(r3) == true) goto L12;
    L16:
        if (r2 >= r0) goto L21;
        r1 = r2;
        goto L5
    L21:
        return;
    }

    @Override // com.inmobi.media.k0
    public void a(@Nullable AdSessionContext r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        this.c = r1;
    }

    public final boolean a(byte r6) {
        if (r6 <= 0) goto L4;
        return true;
    L4:
        w5.a.a(new g2(new Exception("Omid AdSession State Error currentState :: " + r6 + ", expectedState :: 1")));
        return false;
    }

    public final boolean a(byte r6, byte r7) {
        if (r6 != r7) goto L5;
        return true;
    L5:
        w5.a.a(new g2(new Exception("Omid AdSession State Error currentState :: " + r6 + ", expectedState :: " + r7)));
        return false;
    }
}
