package com.yy.base.event.kvo.list;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.e;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class KvoListHelper {

    public static final enum KvoListChangeType extends Enum<KvoListChangeType> {
        private static final /* synthetic */ KvoListChangeType[] $VALUES = null;
        public static final KvoListChangeType KvoEventArg_Type_Insert = null;
        public static final KvoListChangeType KvoEventArg_Type_Move = null;
        public static final KvoListChangeType KvoEventArg_Type_Reload = null;
        public static final KvoListChangeType KvoEventArg_Type_Remove = null;
        public static final KvoListChangeType KvoEventArg_Type_Replace = null;

        static {
            KvoListChangeType r0 = new KvoListChangeType("KvoEventArg_Type_Insert", 0);
            KvoEventArg_Type_Insert = r0;
            KvoListChangeType r1 = new KvoListChangeType("KvoEventArg_Type_Remove", 1);
            KvoEventArg_Type_Remove = r1;
            KvoListChangeType r3 = new KvoListChangeType("KvoEventArg_Type_Replace", 2);
            KvoEventArg_Type_Replace = r3;
            KvoListChangeType r5 = new KvoListChangeType("KvoEventArg_Type_Move", 3);
            KvoEventArg_Type_Move = r5;
            KvoListChangeType r7 = new KvoListChangeType("KvoEventArg_Type_Reload", 4);
            KvoEventArg_Type_Reload = r7;
            $VALUES = new KvoListChangeType[]{r0, r1, r3, r5, r7};
        }

        private KvoListChangeType(String r1, int r2) {
            super(r1, r2);
        }

        public static KvoListChangeType valueOf(String r1) {
            return (KvoListChangeType) Enum.valueOf(KvoListChangeType.class, r1);
        }

        public static KvoListChangeType[] values() {
            return (KvoListChangeType[]) $VALUES.clone();
        }
    }

    public static class a {
        public int a;
        public int b;

        public a(int r1, int r2) {
            this.b = r2;
            this.a = r1;
        }

        public boolean equals(@Nullable Object r4) {
            if ((r4 instanceof a) == true) goto L5;
            return false;
        L5:
            a r5 = (a) r4;
            if (r5.a == this.a) goto L8;
            return false;
        L8:
            if (r5.b != this.b) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            return toString().hashCode();
        }

        @NonNull
        public String toString() {
            return "NSRange : " + this.a + "_" + this.b;
        }
    }

    public static a a(com.yy.base.event.kvo.b r1) {
        a r2 = (a) r1.g("KvoList_EventArg_Key_Range");
        if (r2 == null) goto L5;
        return r2;
    L5:
        return new a(0, 0);
    }

    @NonNull
    public static KvoListChangeType b(com.yy.base.event.kvo.b r1) {
        KvoListChangeType r2 = (KvoListChangeType) r1.g("KvoList_EventArg_Key_Type");
        if (r2 == null) goto L5;
        return r2;
    L5:
        return KvoListChangeType.KvoEventArg_Type_Reload;
    }

    public static <T> void c(e r2, String r3, List<T> r4, int r5, int r6) {
        d(r2, r3, r4, KvoListChangeType.KvoEventArg_Type_Insert, new a(r5, r6));
    }

    private static <T> void d(e r0, String r1, List<T> r2, KvoListChangeType r3, a r4) {
        com.yy.base.event.kvo.b r5 = com.yy.base.event.kvo.b.l(r0, r1);
        r5.s(r2);
        r5.r(r2);
        r5.j("KvoList_EventArg_Key_Range", r4);
        r5.j("KvoList_EventArg_Key_Type", r3);
        r0.notifyEvent(r5);
    }

    public static <T> void e(e r2, String r3, List<T> r4, int r5, int r6) {
        d(r2, r3, r4, KvoListChangeType.KvoEventArg_Type_Move, new a(r5, r6 - r5));
    }

    public static <T> void f(e r2, String r3, List<T> r4, int r5, int r6) {
        d(r2, r3, r4, KvoListChangeType.KvoEventArg_Type_Remove, new a(r5, r6));
    }

    public static <T> void g(e r2, String r3, List<T> r4, int r5, int r6) {
        d(r2, r3, r4, KvoListChangeType.KvoEventArg_Type_Replace, new a(r5, r6));
    }

    public static <T> void h(e r4, String r5, List<T> r6) {
        d(r4, r5, r6, KvoListChangeType.KvoEventArg_Type_Reload, new a(0, r6.size()));
    }
}
