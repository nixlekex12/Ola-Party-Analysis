package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: name */
/* JADX WARN: Method from annotation default annotation not found: orders */
/* JADX WARN: Method from annotation default annotation not found: unique */
/* JADX INFO: loaded from: classes.dex */
@Target({})
@Retention(RetentionPolicy.CLASS)
public @interface Index {

    public static final enum Order extends Enum<Order> {
        private static final /* synthetic */ Order[] $VALUES = null;
        public static final Order ASC = null;
        public static final Order DESC = null;

        static {
            Order r0 = new Order("ASC", 0);
            ASC = r0;
            Order r1 = new Order("DESC", 1);
            DESC = r1;
            $VALUES = new Order[]{r0, r1};
        }

        private Order(String r1, int r2) {
            super(r1, r2);
        }

        public static Order valueOf(String r1) {
            return (Order) Enum.valueOf(Order.class, r1);
        }

        public static Order[] values() {
            return (Order[]) $VALUES.clone();
        }
    }
}
