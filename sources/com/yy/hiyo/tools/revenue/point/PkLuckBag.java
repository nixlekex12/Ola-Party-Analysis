package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.matchpoint.ERainType;
import net.ihago.money.api.matchpoint.RainNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public abstract class PkLuckBag {

    @NotNull
    public static final a Companion = null;
    private final int duration;
    private final int rainType;

    @NotNull
    private final PkLuckBagVipUser vip;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final PkLuckBag a(@NotNull RainNotify r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            Integer r0 = r8.rain_type;
            int r1 = ERainType.RAIN_LUCKY_BAG_SURPASS.getValue();
            String r2 = "";
            if (r0 != null) goto L6;
        L18:
            int r3 = ERainType.RAIN_LUCKY_BAG_DEFEND.getValue();
            if (r0 != null) goto L22;
        L34:
            ERainType r4 = ERainType.RAIN_SPOIL;
            int r5 = r4.getValue();
            if (r0 != null) goto L38;
        L50:
            ERainType r6 = ERainType.ROOM_RAIN_SPOIL;
            int r7 = r6.getValue();
            if (r0 == null) goto L67;
            if (r0.intValue() != r7) goto L67;
            int r9 = r8.duration.intValue() * 1000;
            String r10 = r8.uid;
            if (r10 != null) goto L58;
            r10 = "";
        L58:
            String r11 = r8.avatar;
            if (r11 != null) goto L61;
            r11 = "";
        L61:
            String r12 = r8.nick;
            if (r12 == null) goto L71;
            r2 = r12;
        L71:
            return new PkLuckBagSpoil(r9, new PkLuckBagVipUser(r10, r11, r2), r6.getValue());
        L67:
            return PkLuckBagNone.INSTANCE;
        L38:
            if (r0.intValue() != r5) goto L50;
            int r13 = r8.duration.intValue() * 1000;
            String r14 = r8.uid;
            if (r14 != null) goto L42;
            r14 = "";
        L42:
            String r15 = r8.avatar;
            if (r15 != null) goto L45;
            r15 = "";
        L45:
            String r16 = r8.nick;
            if (r16 == null) goto L70;
            r2 = r16;
        L70:
            return new PkLuckBagSpoil(r13, new PkLuckBagVipUser(r14, r15, r2), r4.getValue());
        L22:
            if (r0.intValue() != r3) goto L34;
            int r17 = r8.duration.intValue() * 1000;
            String r18 = r8.uid;
            if (r18 != null) goto L26;
            r18 = "";
        L26:
            String r19 = r8.avatar;
            if (r19 != null) goto L29;
            r19 = "";
        L29:
            String r20 = r8.nick;
            if (r20 == null) goto L69;
            r2 = r20;
        L69:
            return new PkLuckBagDefend(r17, new PkLuckBagVipUser(r18, r19, r2));
        L6:
            if (r0.intValue() != r1) goto L18;
            int r21 = r8.duration.intValue() * 1000;
            String r22 = r8.uid;
            if (r22 != null) goto L10;
            r22 = "";
        L10:
            String r23 = r8.avatar;
            if (r23 != null) goto L13;
            r23 = "";
        L13:
            String r24 = r8.nick;
            if (r24 == null) goto L68;
            r2 = r24;
        L68:
            return new PkLuckBagSurpass(r21, new PkLuckBagVipUser(r22, r23, r2));
        }
    }

    static {
        Companion = new a(null);
    }

    private PkLuckBag(int r1, int r2, PkLuckBagVipUser r3) {
        this.duration = r1;
        this.rainType = r2;
        this.vip = r3;
    }

    public /* synthetic */ PkLuckBag(int r1, int r2, PkLuckBagVipUser r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public int getDuration() {
        return this.duration;
    }

    public int getRainType() {
        return this.rainType;
    }

    @NotNull
    public PkLuckBagVipUser getVip() {
        return this.vip;
    }
}
