package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.matchpoint.EPointStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public abstract class PkPointStatus {

    @NotNull
    public static final a Companion = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.point.PkPointStatus$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2373a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[EPointStatus.values().length];
                r0[EPointStatus.EPointStatus_Overtake.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
            L31:
                r0[EPointStatus.EPointStatus_Finish_Overtake.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
            L47:
                r0[EPointStatus.EPointStatus_End_Overtake.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            L35:
                r0[EPointStatus.EPointStatus_End_Overtake_By_Limit.ordinal()] = 4;     // Catch: NoSuchFieldError -> L19
            L39:
                r0[EPointStatus.EPointStatus_End_Overtake_By_Random.ordinal()] = 5;     // Catch: NoSuchFieldError -> L20
            L27:
                r0[EPointStatus.EPointStatus_Defend.ordinal()] = 6;     // Catch: NoSuchFieldError -> L21
            L41:
                r0[EPointStatus.EPointStatus_Finish_Defend.ordinal()] = 7;     // Catch: NoSuchFieldError -> L22
            L43:
                r0[EPointStatus.EPointStatus_End_Defend.ordinal()] = 8;     // Catch: NoSuchFieldError -> L23
            L33:
                r0[EPointStatus.EPointStatus_End_Defend_By_Limit.ordinal()] = 9;     // Catch: NoSuchFieldError -> L24
            L37:
                r0[EPointStatus.EPointStatus_Trigger_Spoil.ordinal()] = 10;     // Catch: NoSuchFieldError -> L25
            L29:
                r0[EPointStatus.EPointStatus_Trigger_Room_Spoil.ordinal()] = 11;     // Catch: NoSuchFieldError -> L26
            L14:
                a = r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final PkPointStatus a(int r2) {
            EPointStatus r3 = EPointStatus.fromValue(r2);
            if (r3 != null) goto L5;
            int r4 = -1;
        L6:
            switch(r4) {
                case 1: goto L15;
                case 2: goto L22;
                case 3: goto L21;
                case 4: goto L21;
                case 5: goto L21;
                case 6: goto L20;
                case 7: goto L19;
                case 8: goto L18;
                case 9: goto L18;
                case 10: goto L17;
                case 11: goto L17;
                default: goto L16;
            };
        L16:
            return PKNone.INSTANCE;
        L17:
            return PkSpoil.INSTANCE;
        L18:
            return PkDefendEnd.INSTANCE;
        L19:
            return PkDefendFinish.INSTANCE;
        L20:
            return PkDefend.INSTANCE;
        L21:
            return PkOvertakeEnd.INSTANCE;
        L22:
            return PkOvertakeFinish.INSTANCE;
        L15:
            return PkOvertake.INSTANCE;
        L5:
            r4 = C2373a.a[r3.ordinal()];
            goto L6
        }
    }

    static {
        Companion = new a(null);
    }

    private PkPointStatus() {
    }

    public /* synthetic */ PkPointStatus(DefaultConstructorMarker r1) {
        this();
    }
}
