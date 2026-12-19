package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class CursorAck {

    @SerializedName("data_type")
    public String dataType;

    @SerializedName("data_key")
    public String key;

    @SerializedName("type")
    public String type;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ACK = null;
        public static final Type NACK = null;

        static {
            Type r0 = new Type("ACK", 0);
            ACK = r0;
            Type r1 = new Type("NACK", 1);
            NACK = r1;
            $VALUES = new Type[]{r0, r1};
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public CursorAck(String r2, Type r3) {
        this.dataType = "mouse";
        this.key = r2;
        this.type = r3.toString();
    }
}
